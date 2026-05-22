package com.scorestream.match.client;

import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.TeamClientResponse;
import com.scorestream.match.constant.client.ExternalApiPaths;
import com.scorestream.match.constant.client.ExternalServiceNames;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = ExternalServiceNames.TEAM_SERVICE)
public interface TeamClient {

    @GetMapping(ExternalApiPaths.TEAM_BY_ID)
    ClientApiResponse<TeamClientResponse> getTeamById(@PathVariable Long id);
}