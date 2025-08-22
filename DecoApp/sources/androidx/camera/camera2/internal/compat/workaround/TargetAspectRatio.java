package androidx.camera.camera2.internal.compat.workaround;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.camera2.internal.compat.b0;
import androidx.camera.camera2.internal.compat.quirk.c;
import androidx.camera.camera2.internal.compat.quirk.g;
import androidx.camera.camera2.internal.compat.quirk.l;
import androidx.camera.camera2.internal.compat.quirk.y;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@RequiresApi(21)
public class TargetAspectRatio {

    /* renamed from: a  reason: collision with root package name */
    public static final int f3101a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final int f3102b = 1;

    /* renamed from: c  reason: collision with root package name */
    public static final int f3103c = 2;

    /* renamed from: d  reason: collision with root package name */
    public static final int f3104d = 3;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Ratio {
    }

    public int a(@NonNull String str, @NonNull b0 b0Var) {
        y yVar = (y) l.a(y.class);
        if (yVar != null) {
            return yVar.a();
        }
        c cVar = (c) g.a(str, b0Var).b(c.class);
        if (cVar != null) {
            return cVar.a();
        }
        return 3;
    }
}
