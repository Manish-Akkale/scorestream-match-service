package com.scorestream.match.client;

import com.scorestream.match.client.response.ClientApiResponse;
import com.scorestream.match.client.response.PlayerClientResponse;
import com.scorestream.match.constant.client.ExternalApiPaths;
import com.scorestream.match.constant.client.ExternalServiceNames;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(ExternalServiceNames.PLAYER_SERVICE)
public interface PlayerClient {

    @GetMapping(ExternalApiPaths.PLAYER_BY_ID)
    ClientApiResponse<PlayerClientResponse> getPlayerById(@PathVariable Long id);


}
