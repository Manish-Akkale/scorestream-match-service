package com.scorestream.match.external.impl;

import com.scorestream.match.client.SeriesClient;
import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.SeriesClientResponse;
import com.scorestream.match.constant.message.ExternalServiceMessages;
import com.scorestream.match.exception.BadRequestException;
import com.scorestream.match.external.SeriesLookupService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SeriesLookupServiceImpl implements SeriesLookupService {

    private final SeriesClient seriesClient;

    @Override
    public SeriesClientResponse getActiveSeries(Long seriesId) {
        try {
            ClientApiResponse<SeriesClientResponse> response =
                    seriesClient.getSeriesById(seriesId);

            SeriesClientResponse series = extractSeries(response);

            if (!series.active()) {
                throw new BadRequestException(ExternalServiceMessages.SERIES_NOT_ACTIVE);
            }

            return series;

        } catch (FeignException.NotFound exception) {
            throw new BadRequestException(ExternalServiceMessages.SERIES_NOT_FOUND);
        } catch (FeignException exception) {
            throw new BadRequestException(ExternalServiceMessages.SERIES_SERVICE_UNAVAILABLE);
        }
    }

    private SeriesClientResponse extractSeries(
            ClientApiResponse<SeriesClientResponse> response
    ) {
        if (response == null || !response.success() || response.data() == null) {
            throw new BadRequestException(ExternalServiceMessages.SERIES_NOT_FOUND);
        }

        return response.data();
    }
}