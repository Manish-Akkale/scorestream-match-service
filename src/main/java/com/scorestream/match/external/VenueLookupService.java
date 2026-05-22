package com.scorestream.match.external;

import com.scorestream.match.client.response.VenueClientResponse;

public interface VenueLookupService {

    VenueClientResponse getActiveVenue(Long venueId);
}