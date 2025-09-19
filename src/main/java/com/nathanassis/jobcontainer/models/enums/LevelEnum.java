package com.nathanassis.jobcontainer.models.enums;

public enum LevelEnum {
    INTERN(0, "INTERN"),
    JUNIOR(1, "JUNIOR");

    private final Integer code;
    private final String name;

    LevelEnum(int code, String name) {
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
