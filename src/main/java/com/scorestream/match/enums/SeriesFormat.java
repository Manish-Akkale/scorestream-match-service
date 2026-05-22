package com.scorestream.match.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum SeriesFormat {

    /*
     * =========================================
     * INTERNATIONAL
     * =========================================
     */

    TEST("Test"),

    ODI("ODI"),

    T20("T20"),

    T10("T10"),

    THE_HUNDRED("The Hundred"),

    /*
     * =========================================
     * DOMESTIC
     * =========================================
     */

    FIRST_CLASS("First Class"),

    LIST_A("List A"),

    /*
     * =========================================
     * WOMEN
     * =========================================
     */

    WOMENS_TEST("Women's Test"),

    WOMENS_ODI("Women's ODI"),

    WOMENS_T20("Women's T20"),

    /*
     * =========================================
     * YOUTH
     * =========================================
     */

    YOUTH_ODI("Youth ODI"),

    YOUTH_T20("Youth T20"),

    /*
     * =========================================
     * SPECIAL
     * =========================================
     */

    PRACTICE("Practice"),

    EXHIBITION("Exhibition"),

    OTHER("Other");

    /*
     * =========================================
     * DISPLAY VALUE
     * =========================================
     */

    private final String displayName;
}