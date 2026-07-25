package com.travelPortal.enums;

public enum ReferenceType {

    PACKAGE(0),

    TREK(1),

    DESTINATION(2);

    private final int value;

    ReferenceType(int value) {

        this.value = value;
    }

    public int getValue() {

        return value;
    }

    public static ReferenceType fromValue(
            int value) {

        for (ReferenceType type : values()) {

            if (type.value == value) {

                return type;
            }
        }

        throw new IllegalArgumentException(

                "Invalid ReferenceType: "
                        + value
        );
    }
}