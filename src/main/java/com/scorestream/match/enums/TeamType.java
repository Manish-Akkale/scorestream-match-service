package com.scorestream.match.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum TeamType {
    INTERNATIONAL("International"),
    DOMESTIC("Domestic"),
    FRANCHISE("Franchise"),
    CLUB("Club"),
    YOUTH("Youth");

    private final String displayName;
}