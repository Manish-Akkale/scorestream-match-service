package com.scorestream.match.exception;

import com.scorestream.match.constant.message.ErrorMessages;

public final class ExceptionFactory {

    private ExceptionFactory() {
    }

    /*
     * =========================================
     * NOT FOUND
     * =========================================
     */

    public static ResourceNotFoundException matchNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_NOT_FOUND);
    }

    public static ResourceNotFoundException matchPlayerNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_PLAYER_NOT_FOUND);
    }

    public static ResourceNotFoundException matchOfficialNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_OFFICIAL_NOT_FOUND);
    }

    public static ResourceNotFoundException inningsNotFound() {
        return new ResourceNotFoundException(ErrorMessages.INNINGS_NOT_FOUND);
    }

    public static ResourceNotFoundException matchStateNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_STATE_NOT_FOUND);
    }

    public static ResourceNotFoundException matchResultNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_RESULT_NOT_FOUND);
    }

    public static ResourceNotFoundException tossResultNotFound() {
        return new ResourceNotFoundException(ErrorMessages.TOSS_RESULT_NOT_FOUND);
    }


    public static ResourceNotFoundException partnershipNotFound() {
        return new ResourceNotFoundException(ErrorMessages.PARTNERSHIP_NOT_FOUND);
    }

    public static ResourceNotFoundException ballEventNotFound() {
        return new ResourceNotFoundException(ErrorMessages.BALL_EVENT_NOT_FOUND);
    }

    public static ResourceNotFoundException commentaryEventNotFound() {
        return new ResourceNotFoundException(ErrorMessages.COMMENTARY_EVENT_NOT_FOUND);
    }

    public static ResourceNotFoundException battingScorecardNotFound() {
        return new ResourceNotFoundException(ErrorMessages.BATTING_SCORECARD_NOT_FOUND);
    }

    public static ResourceNotFoundException bowlingScorecardNotFound() {
        return new ResourceNotFoundException(ErrorMessages.BOWLING_SCORECARD_NOT_FOUND);
    }

    /*
     * =========================================
     * CONFLICT
     * =========================================
     */

    public static ConflictException duplicateMatchPlayer() {
        return new ConflictException(ErrorMessages.DUPLICATE_MATCH_PLAYER);
    }

    public static ConflictException duplicateMatchOfficial() {
        return new ConflictException(ErrorMessages.DUPLICATE_MATCH_OFFICIAL);
    }

    public static ConflictException duplicateMatchInnings() {
        return new ConflictException(ErrorMessages.DUPLICATE_MATCH_INNINGS);
    }

    public static ConflictException duplicateBallSequence() {
        return new ConflictException(ErrorMessages.DUPLICATE_BALL_SEQUENCE);
    }

    public static ConflictException duplicateBattingScorecard() {
        return new ConflictException(ErrorMessages.DUPLICATE_BATTING_SCORECARD);
    }

    public static ConflictException duplicateBowlingScorecard() {
        return new ConflictException(ErrorMessages.DUPLICATE_BOWLING_SCORECARD);
    }

    /*
     * =========================================
     * BAD REQUEST
     * =========================================
     */

    public static BadRequestException invalidStatusTransition() {
        return new BadRequestException(ErrorMessages.INVALID_STATUS_TRANSITION);
    }

    public static BadRequestException teamDoesNotBelongToMatch() {
        return new BadRequestException(ErrorMessages.TEAM_DOES_NOT_BELONG_TO_MATCH);
    }

    public static BadRequestException playerDoesNotBelongToMatch() {
        return new BadRequestException(ErrorMessages.PLAYER_DOES_NOT_BELONG_TO_MATCH);
    }

    public static BadRequestException officialRoleRequired() {
        return new BadRequestException(ErrorMessages.OFFICIAL_ROLE_REQUIRED);
    }

    public static BadRequestException tossDecisionRequired() {
        return new BadRequestException(ErrorMessages.TOSS_DECISION_REQUIRED);
    }

    public static BadRequestException resultTypeRequired() {
        return new BadRequestException(ErrorMessages.RESULT_TYPE_REQUIRED);
    }

    public static BadRequestException inningsAlreadyInProgress() {
        return new BadRequestException(ErrorMessages.INNINGS_ALREADY_IN_PROGRESS);
    }

    public static BadRequestException inningsAlreadyCompleted() {
        return new BadRequestException(ErrorMessages.INNINGS_ALREADY_COMPLETED);
    }

    public static BadRequestException matchStateAlreadyInitialized() {
        return new BadRequestException(ErrorMessages.MATCH_STATE_ALREADY_INITIALIZED);
    }

    public static ResourceNotFoundException powerplayNotFound() {
        return new ResourceNotFoundException(ErrorMessages.POWERPLAY_NOT_FOUND);
    }

    public static ConflictException duplicatePowerplay() {
        return new ConflictException(ErrorMessages.DUPLICATE_POWERPLAY);
    }

    public static ResourceNotFoundException reviewEventNotFound() {
        return new ResourceNotFoundException(ErrorMessages.REVIEW_EVENT_NOT_FOUND);
    }

    public static ResourceNotFoundException penaltyEventNotFound() {
        return new ResourceNotFoundException(ErrorMessages.PENALTY_EVENT_NOT_FOUND);
    }

    public static ResourceNotFoundException superOverNotFound() {
        return new ResourceNotFoundException(ErrorMessages.SUPER_OVER_NOT_FOUND);
    }

    public static ConflictException duplicateSuperOver() {
        return new ConflictException(ErrorMessages.DUPLICATE_SUPER_OVER);
    }

    public static ResourceNotFoundException matchAwardNotFound() {
        return new ResourceNotFoundException(ErrorMessages.MATCH_AWARD_NOT_FOUND);
    }

    public static ConflictException duplicateMatchAward() {
        return new ConflictException(ErrorMessages.DUPLICATE_MATCH_AWARD);
    }
}