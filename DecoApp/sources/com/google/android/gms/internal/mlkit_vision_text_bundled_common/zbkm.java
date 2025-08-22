package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import javax.annotation.CheckForNull;

final class zbkm extends zbkk {
    private final Object zba;

    zbkm(Object obj) {
        this.zba = obj;
    }

    public final boolean equals(@CheckForNull Object obj) {
        if (obj instanceof zbkm) {
            return this.zba.equals(((zbkm) obj).zba);
        }
        return false;
    }

    public final int hashCode() {
        return this.zba.hashCode() + 1502476572;
    }

    public final String toString() {
        String obj = this.zba.toString();
        return "Optional.of(" + obj + ")";
    }

    public final Object zba() {
        return this.zba;
    }

    public final Object zbb(Object obj) {
        return this.zba;
    }

    public final boolean zbc() {
        return true;
    }
}
