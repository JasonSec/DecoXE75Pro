package androidx.camera.view.video;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
@ExperimentalVideo
public interface OnVideoSavedCallback {

    /* renamed from: a  reason: collision with root package name */
    public static final int f5347a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f5348b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f5349c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f5350d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f5351e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f5352f = 5;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface VideoCaptureError {
    }

    void a(int i10, @NonNull String str, @Nullable Throwable th2);

    void b(@NonNull f fVar);
}
