package com.scorestream.match.controller;

import com.scorestream.match.constant.api.ApiPaths;
import com.scorestream.match.constant.message.SuccessMessages;
import com.scorestream.match.dto.request.CreateCommentaryRequest;
import com.scorestream.match.dto.response.ApiResponse;
import com.scorestream.match.dto.response.CommentaryEventResponse;
import com.scorestream.match.service.CommentaryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(ApiPaths.MATCH_COMMENTARY)
@RequiredArgsConstructor
public class CommentaryController {

    private final CommentaryService commentaryService;

    @PostMapping
    public ApiResponse<CommentaryEventResponse> createManualCommentary(@PathVariable Long matchId, @Valid @RequestBody CreateCommentaryRequest request) {
        return ApiResponse.success(commentaryService.createManualCommentary(matchId, request.text(), request.shortText()), SuccessMessages.COMMENTARY_CREATED);
    }

    @GetMapping
    public ApiResponse<List<CommentaryEventResponse>> getMatchCommentary(@PathVariable Long matchId) {
        return ApiResponse.success(commentaryService.getMatchCommentary(matchId));
    }

    @GetMapping("/innings/{inningsId}")
    public ApiResponse<List<CommentaryEventResponse>> getInningsCommentary(@PathVariable Long inningsId) {
        return ApiResponse.success(commentaryService.getInningsCommentary(inningsId));
    }

    @GetMapping("/pinned")
    public ApiResponse<List<CommentaryEventResponse>> getPinnedCommentary(@PathVariable Long matchId) {
        return ApiResponse.success(commentaryService.getPinnedCommentary(matchId));
    }

    @PatchMapping("/{commentaryId}/pin")
    public ApiResponse<Void> pinCommentary(@PathVariable Long commentaryId) {
        commentaryService.pinCommentary(commentaryId);

        return ApiResponse.success(null, SuccessMessages.COMMENTARY_PINNED);
    }

    @PatchMapping("/{commentaryId}/unpin")
    public ApiResponse<Void> unpinCommentary(@PathVariable Long commentaryId) {
        commentaryService.unpinCommentary(commentaryId);

        return ApiResponse.success(null, SuccessMessages.COMMENTARY_UNPINNED);
    }

    @PatchMapping("/{commentaryId}/deactivate")
    public ApiResponse<Void> deactivateCommentary(@PathVariable Long commentaryId) {
        commentaryService.deactivateCommentary(commentaryId);

        return ApiResponse.success(null, SuccessMessages.COMMENTARY_DEACTIVATED);
    }
}