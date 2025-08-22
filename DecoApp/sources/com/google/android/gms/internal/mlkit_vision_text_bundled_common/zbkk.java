package com.google.android.gms.internal.mlkit_vision_text_bundled_common;

import java.io.Serializable;
import javax.annotation.CheckForNull;

public abstract class zbkk<T> implements Serializable {
    zbkk() {
    }

    public static zbkk zbd() {
        return zbka.zba;
    }

    public static zbkk zbe(Object obj) {
        obj.getClass();
        return new zbkm(obj);
    }

    public abstract boolean equals(@CheckForNull Object obj);

    public abstract int hashCode();

    public abstract Object zba();

    public abstract Object zbb(Object obj);

    public abstract boolean zbc();
}
