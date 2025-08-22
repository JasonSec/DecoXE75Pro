package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public class CameraCaptureFailure {

    /* renamed from: a  reason: collision with root package name */
    private final Reason f4126a;

    public enum Reason {
        ERROR
    }

    public CameraCaptureFailure(@NonNull Reason reason) {
        this.f4126a = reason;
    }

    @NonNull
    public Reason a() {
        return this.f4126a;
    }
}
