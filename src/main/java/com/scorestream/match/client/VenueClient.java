package com.scorestream.match.client;

import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.VenueClientResponse;
import com.scorestream.match.constant.client.ExternalApiPaths;
import com.scorestream.match.constant.client.ExternalServiceNames;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = ExternalServiceNames.VENUE_SERVICE)
public interface VenueClient {

    @GetMapping(ExternalApiPaths.VENUE_BY_ID)
    ClientApiResponse<VenueClientResponse> getVenueById(
            @PathVariable("id") Long id
    );
}