package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
public class u {

    /* renamed from: a  reason: collision with root package name */
    private static final CameraConfig f4343a = new a();

    static final class a implements CameraConfig {
        private final y0 E = y0.a(new Object());

        a() {
        }

        @NonNull
        public y0 Z() {
            return this.E;
        }

        @NonNull
        public Config b() {
            return w1.h0();
        }
    }

    private u() {
    }

    @NonNull
    public static CameraConfig a() {
        return f4343a;
    }
}
