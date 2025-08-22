package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.auto.value.AutoValue;

@RequiresApi(21)
@AutoValue
public abstract class CameraState {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3611a = 1;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3612b = 2;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3613c = 3;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3614d = 4;

    /* renamed from: e  reason: collision with root package name */
    public static final int f3615e = 5;

    /* renamed from: f  reason: collision with root package name */
    public static final int f3616f = 6;

    /* renamed from: g  reason: collision with root package name */
    public static final int f3617g = 7;

    public enum ErrorType {
        RECOVERABLE,
        CRITICAL
    }

    public enum Type {
        PENDING_OPEN,
        OPENING,
        OPEN,
        CLOSING,
        CLOSED
    }

    @AutoValue
    public static abstract class a {
        @NonNull
        public static a a(int i10) {
            return b(i10, (Throwable) null);
        }

        @NonNull
        public static a b(int i10, @Nullable Throwable th2) {
            return new f(i10, th2);
        }

        @Nullable
        public abstract Throwable c();

        public abstract int d();

        @NonNull
        public ErrorType e() {
            int d10 = d();
            return (d10 == 2 || d10 == 1 || d10 == 3) ? ErrorType.RECOVERABLE : ErrorType.CRITICAL;
        }
    }

    @NonNull
    public static CameraState a(@NonNull Type type) {
        return b(type, (a) null);
    }

    @NonNull
    public static CameraState b(@NonNull Type type, @Nullable a aVar) {
        return new e(type, aVar);
    }

    @Nullable
    public abstract a c();

    @NonNull
    public abstract Type d();
}
