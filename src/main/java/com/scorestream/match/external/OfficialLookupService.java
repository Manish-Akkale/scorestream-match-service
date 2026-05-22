package com.scorestream.match.external;

import com.scorestream.match.client.response.OfficialClientResponse;

public interface OfficialLookupService {

    OfficialClientResponse getActiveOfficial(Long officialId);
}