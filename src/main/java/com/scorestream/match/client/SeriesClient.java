package com.scorestream.match.client;

import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.SeriesClientResponse;
import com.scorestream.match.constant.client.ExternalApiPaths;
import com.scorestream.match.constant.client.ExternalServiceNames;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = ExternalServiceNames.SERIES_SERVICE)
public interface SeriesClient {

    @GetMapping(ExternalApiPaths.SERIES_BY_ID)
    ClientApiResponse<SeriesClientResponse> getSeriesById(
            @PathVariable("id") Long id
    );
}