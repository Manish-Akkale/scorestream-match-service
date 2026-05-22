package com.scorestream.match.external.impl;

import com.scorestream.match.client.VenueClient;
import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.VenueClientResponse;
import com.scorestream.match.constant.message.ExternalServiceMessages;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.external.VenueLookupService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VenueLookupServiceImpl implements VenueLookupService {

    private final VenueClient venueClient;

    @Override
    public VenueClientResponse getActiveVenue(Long venueId) {
        try {
            ClientApiResponse<VenueClientResponse> response = venueClient.getVenueById(venueId);

            VenueClientResponse venue = extractVenue(response);

            if (!venue.active()) {
                throw new BadRequestException(ExternalServiceMessages.VENUE_NOT_ACTIVE);
            }

            return venue;

        } catch (FeignException.NotFound exception) {
            throw new BadRequestException(ExternalServiceMessages.VENUE_NOT_FOUND);
        } catch (FeignException exception) {
            throw new BadRequestException(ExternalServiceMessages.VENUE_SERVICE_UNAVAILABLE);
        }
    }

    private VenueClientResponse extractVenue(ClientApiResponse<VenueClientResponse> response) {
        if (response == null || !response.success() || response.data() == null) {
            throw new BadRequestException(ExternalServiceMessages.VENUE_NOT_FOUND);
        }

        return response.data();
    }
}