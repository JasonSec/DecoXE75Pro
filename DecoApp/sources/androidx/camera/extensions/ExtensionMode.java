package androidx.camera.extensions;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public final class ExtensionMode {

    /* renamed from: a  reason: collision with root package name */
    public static final int f4975a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f4976b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f4977c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f4978d = 3;

    /* renamed from: e  reason: collision with root package name */
    public static final int f4979e = 4;

    /* renamed from: f  reason: collision with root package name */
    public static final int f4980f = 5;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    private ExtensionMode() {
    }
}
