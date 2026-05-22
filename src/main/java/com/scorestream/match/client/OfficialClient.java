package com.scorestream.match.client;

import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.OfficialClientResponse;
import com.scorestream.match.constant.client.ExternalApiPaths;
import com.scorestream.match.constant.client.ExternalServiceNames;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = ExternalServiceNames.OFFICIAL_SERVICE)
public interface OfficialClient {

    @GetMapping(ExternalApiPaths.OFFICIAL_BY_ID)
    ClientApiResponse<OfficialClientResponse> getOfficialById(
            @PathVariable("id") Long id
    );
}