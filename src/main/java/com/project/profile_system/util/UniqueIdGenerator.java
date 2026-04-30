package com.project.profile_system.util;

import java.util.UUID;

public class UniqueIdGenerator {
    public static String generate() {
        return "IND-2026-" + UUID.randomUUID().toString().substring(0, 6);
    }
}
