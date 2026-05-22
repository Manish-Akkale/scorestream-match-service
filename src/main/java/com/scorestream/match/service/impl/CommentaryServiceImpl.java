package com.scorestream.match.service.impl;

import com.scorestream.match.dto.response.CommentaryEventResponse;
import com.scorestream.match.entity.CommentaryEvent;
import com.scorestream.match.entity.Match;
import com.scorestream.match.exception.ExceptionFactory;
import com.scorestream.match.mapper.CommentaryEventMapper;
import com.scorestream.match.repository.CommentaryEventRepository;
import com.scorestream.match.repository.InningsRepository;
import com.scorestream.match.repository.MatchRepository;
import com.scorestream.match.service.CommentaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CommentaryServiceImpl implements CommentaryService {

    private final MatchRepository matchRepository;
    private final InningsRepository inningsRepository;
    private final CommentaryEventRepository commentaryEventRepository;
    private final CommentaryEventMapper commentaryEventMapper;

    @Override
    @Transactional
    public CommentaryEventResponse createManualCommentary(
            Long matchId,
            String text,
            String shortText
    ) {
        Match match = findMatchById(matchId);

        CommentaryEvent commentaryEvent = CommentaryEvent.builder()
                .match(match)
                .text(text)
                .shortText(shortText)
                .build();

        CommentaryEvent savedCommentary =
                commentaryEventRepository.save(commentaryEvent);

        return commentaryEventMapper.toResponse(savedCommentary);
    }

    @Override
    public List<CommentaryEventResponse> getMatchCommentary(Long matchId) {
        validateMatchExists(matchId);

        return commentaryEventRepository
                .findByMatch_IdAndActiveTrueOrderByBallSequenceDesc(matchId)
                .stream()
                .map(commentaryEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<CommentaryEventResponse> getInningsCommentary(Long inningsId) {
        validateInningsExists(inningsId);

        return commentaryEventRepository
                .findByInnings_IdOrderByBallSequenceDesc(inningsId)
                .stream()
                .map(commentaryEventMapper::toResponse)
                .toList();
    }

    @Override
    public List<CommentaryEventResponse> getPinnedCommentary(Long matchId) {
        validateMatchExists(matchId);

        return commentaryEventRepository
                .findByMatch_IdAndPinnedTrueOrderByBallSequenceDesc(matchId)
                .stream()
                .map(commentaryEventMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void pinCommentary(Long commentaryId) {
        CommentaryEvent commentaryEvent = findCommentaryById(commentaryId);
        commentaryEvent.pin();
        commentaryEventRepository.save(commentaryEvent);
    }

    @Override
    @Transactional
    public void unpinCommentary(Long commentaryId) {
        CommentaryEvent commentaryEvent = findCommentaryById(commentaryId);
        commentaryEvent.unpin();
        commentaryEventRepository.save(commentaryEvent);
    }

    @Override
    @Transactional
    public void deactivateCommentary(Long commentaryId) {
        CommentaryEvent commentaryEvent = findCommentaryById(commentaryId);
        commentaryEvent.deactivate();
        commentaryEventRepository.save(commentaryEvent);
    }

    private Match findMatchById(Long matchId) {
        return matchRepository.findById(matchId)
                .orElseThrow(ExceptionFactory::matchNotFound);
    }

    private CommentaryEvent findCommentaryById(Long commentaryId) {
        return commentaryEventRepository.findById(commentaryId)
                .orElseThrow(ExceptionFactory::commentaryEventNotFound);
    }

    private void validateMatchExists(Long matchId) {
        if (!matchRepository.existsById(matchId)) {
            throw ExceptionFactory.matchNotFound();
        }
    }

    private void validateInningsExists(Long inningsId) {
        if (!inningsRepository.existsById(inningsId)) {
            throw ExceptionFactory.inningsNotFound();
        }
    }
}