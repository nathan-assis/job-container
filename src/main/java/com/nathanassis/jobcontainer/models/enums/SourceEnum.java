package com.nathanassis.jobcontainer.models.enums;

public enum SourceEnum {
    LINKEDIN(0, "LINKEDIN"),
    GLASSDOOR(1, "GLASSDOOR");

    private final Integer code;
    private final String name;

    SourceEnum(int code, String name) {
        this.code = code;
        this.name = name;
    }

    public Integer getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
