package androidx.core.os;

import androidx.annotation.Nullable;
import androidx.core.util.m;

public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this((String) null);
    }

    public OperationCanceledException(@Nullable String str) {
        super(m.f(str, "The operation has been canceled."));
    }
}
