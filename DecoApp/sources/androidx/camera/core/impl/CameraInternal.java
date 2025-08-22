package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.CameraControl;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.UseCase;
import androidx.camera.core.m;
import e3.a;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;

@RequiresApi(21)
public interface CameraInternal extends m, UseCase.c {

    public enum State {
        PENDING_OPEN(false),
        OPENING(true),
        OPEN(true),
        CLOSING(true),
        CLOSED(false),
        RELEASING(true),
        RELEASED(false);
        
        private final boolean mHoldsCameraSlot;

        private State(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        /* access modifiers changed from: package-private */
        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    @NonNull
    CameraControl b() {
        return i();
    }

    @NonNull
    CameraConfig c() {
        return u.a();
    }

    void close();

    @NonNull
    CameraInfo d() {
        return m();
    }

    void e(@Nullable CameraConfig cameraConfig) {
    }

    @NonNull
    u1<State> f();

    @NonNull
    LinkedHashSet<CameraInternal> g() {
        return new LinkedHashSet<>(Collections.singleton(this));
    }

    @NonNull
    CameraControlInternal i();

    void j(boolean z10) {
    }

    void k(@NonNull Collection<UseCase> collection);

    void l(@NonNull Collection<UseCase> collection);

    @NonNull
    b0 m();

    void open();

    @NonNull
    a<Void> release();
}
