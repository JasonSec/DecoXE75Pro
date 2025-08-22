package com.google.firebase.platforminfo;

import androidx.annotation.Nullable;
import kotlin.m;

public final class KotlinDetector {
    private KotlinDetector() {
    }

    @Nullable
    public static String detectVersion() {
        try {
            return m.f92608g.toString();
        } catch (NoClassDefFoundError unused) {
            return null;
        }
    }
}
