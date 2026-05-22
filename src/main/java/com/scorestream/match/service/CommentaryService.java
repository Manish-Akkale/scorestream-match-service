package com.scorestream.match.service;

import com.scorestream.match.dto.response.CommentaryEventResponse;

import java.util.List;

public interface CommentaryService {

    CommentaryEventResponse createManualCommentary(Long matchId, String text, String shortText);

    List<CommentaryEventResponse> getMatchCommentary(Long matchId);

    List<CommentaryEventResponse> getInningsCommentary(Long inningsId);

    List<CommentaryEventResponse> getPinnedCommentary(Long matchId);

    void pinCommentary(Long commentaryId);

    void unpinCommentary(Long commentaryId);

    void deactivateCommentary(Long commentaryId);
}