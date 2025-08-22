package androidx.camera.core.processing;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.q1;
import androidx.core.util.r;
import com.google.auto.value.AutoValue;

@RequiresApi(api = 21)
@AutoValue
public abstract class t<T> {
    @NonNull
    public static t<Bitmap> j(@NonNull Bitmap bitmap, @NonNull m mVar, @NonNull Rect rect, int i10, @NonNull Matrix matrix, @NonNull q qVar) {
        return new b(bitmap, mVar, 42, new Size(bitmap.getWidth(), bitmap.getHeight()), rect, i10, matrix, qVar);
    }

    @NonNull
    public static t<q1> k(@NonNull q1 q1Var, @Nullable m mVar, @NonNull Rect rect, int i10, @NonNull Matrix matrix, @NonNull q qVar) {
        if (q1Var.getFormat() == 256) {
            r.m(mVar, "JPEG image must have Exif.");
        }
        return new b(q1Var, mVar, q1Var.getFormat(), new Size(q1Var.getWidth(), q1Var.getHeight()), rect, i10, matrix, qVar);
    }

    @NonNull
    public static t<byte[]> l(@NonNull byte[] bArr, @NonNull m mVar, int i10, @NonNull Size size, @NonNull Rect rect, int i11, @NonNull Matrix matrix, @NonNull q qVar) {
        return new b(bArr, mVar, i10, size, rect, i11, matrix, qVar);
    }

    @NonNull
    public abstract q a();

    @NonNull
    public abstract Rect b();

    @NonNull
    public abstract T c();

    @Nullable
    public abstract m d();

    public abstract int e();

    public abstract int f();

    @NonNull
    public abstract Matrix g();

    @NonNull
    public abstract Size h();

    public boolean i() {
        return u.f(b(), h());
    }
}
