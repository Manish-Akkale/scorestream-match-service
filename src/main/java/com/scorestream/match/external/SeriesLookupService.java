package com.scorestream.match.external;

import com.scorestream.match.client.response.SeriesClientResponse;

public interface SeriesLookupService {

    SeriesClientResponse getActiveSeries(Long seriesId);
}