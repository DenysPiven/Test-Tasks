package com.sysaid.assignment.domain;

public enum TaskType {
    BUSYWORK,
    EDUCATION,
    MUSIC,
    SOCIAL,
    DIY,
    CHARITY,
    RELAXATION,
    RECREATIONAL,
    COOKING;

    public static boolean exists(String name) {
        try {
            TaskType.valueOf(name.toUpperCase());
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
