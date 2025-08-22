package androidx.camera.core;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.LiveData;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public interface CameraInfo {
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    public static final String f3601a = "<unknown>";
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    public static final String f3602b = "androidx.camera.camera2";
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c  reason: collision with root package name */
    public static final String f3603c = "androidx.camera.camera2.legacy";
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d  reason: collision with root package name */
    public static final String f3604d = "androidx.camera.fake";

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface ImplementationType {
    }

    @NonNull
    CameraSelector a();

    @NonNull
    LiveData<CameraState> f();

    int g();

    boolean h(@NonNull FocusMeteringAction focusMeteringAction) {
        return false;
    }

    boolean i();

    @NonNull
    LiveData<Integer> m();

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    boolean n() {
        return false;
    }

    @NonNull
    g0 o();

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    String r();

    int s(int i10);

    @ExperimentalZeroShutterLag
    boolean t() {
        return false;
    }

    @NonNull
    LiveData<x3> u();
}
