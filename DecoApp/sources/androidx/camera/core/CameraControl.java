package androidx.camera.core;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import e3.a;

@RequiresApi(21)
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str) {
            super(str);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public OperationCanceledException(@NonNull String str, @NonNull Throwable th2) {
            super(str, th2);
        }
    }

    @NonNull
    a<Void> d(@FloatRange(from = 0.0d, to = 1.0d) float f10);

    @NonNull
    a<Void> f();

    @NonNull
    a<Void> g(float f10);

    @NonNull
    a<Void> j(boolean z10);

    @NonNull
    a<i0> l(@NonNull FocusMeteringAction focusMeteringAction);

    @NonNull
    a<Integer> o(int i10);
}
