package com.scorestream.match.external.impl;

import com.scorestream.match.client.OfficialClient;
import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.OfficialClientResponse;
import com.scorestream.match.constant.message.ExternalServiceMessages;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.external.OfficialLookupService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OfficialLookupServiceImpl implements OfficialLookupService {

    private final OfficialClient officialClient;

    @Override
    public OfficialClientResponse getActiveOfficial(Long officialId) {
        try {
            ClientApiResponse<OfficialClientResponse> response =
                    officialClient.getOfficialById(officialId);

            OfficialClientResponse official = extractOfficial(response);

            if (!official.active()) {
                throw new BadRequestException(ExternalServiceMessages.OFFICIAL_NOT_ACTIVE);
            }

            return official;

        } catch (FeignException.NotFound exception) {
            throw new BadRequestException(ExternalServiceMessages.OFFICIAL_NOT_FOUND);
        } catch (FeignException exception) {
            throw new BadRequestException(ExternalServiceMessages.OFFICIAL_SERVICE_UNAVAILABLE);
        }
    }

    private OfficialClientResponse extractOfficial(
            ClientApiResponse<OfficialClientResponse> response
    ) {
        if (response == null || !response.success() || response.data() == null) {
            throw new BadRequestException(ExternalServiceMessages.OFFICIAL_NOT_FOUND);
        }

        return response.data();
    }
}