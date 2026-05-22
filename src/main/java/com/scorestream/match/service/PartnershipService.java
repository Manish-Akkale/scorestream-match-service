package com.scorestream.match.service;

import com.scorestream.match.dto.response.PartnershipResponse;

import java.util.List;

public interface PartnershipService {

    List<PartnershipResponse> getMatchPartnerships(Long matchId);

    List<PartnershipResponse> getInningsPartnerships(Long inningsId);

    PartnershipResponse getCurrentPartnership(Long inningsId);
}