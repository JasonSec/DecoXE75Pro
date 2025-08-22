package androidx.camera.core;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public class AspectRatio {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3588a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3589b = 1;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Ratio {
    }

    private AspectRatio() {
    }
}
