package androidx.camera.core.imagecapture;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.imagecapture.b0;
import androidx.camera.core.impl.q;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.internal.c;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;
import androidx.core.util.r;
import java.io.IOException;

@RequiresApi(api = 21)
final class v implements s<b0.b, t<q1>> {
    v() {
    }

    @NonNull
    private static Matrix b(@IntRange(from = 0, to = 359) int i10, @NonNull Size size, @IntRange(from = 0, to = 359) int i11) {
        int i12 = i10 - i11;
        Size size2 = u.g(u.w(i12)) ? new Size(size.getHeight(), size.getWidth()) : size;
        return u.d(new RectF(0.0f, 0.0f, (float) size2.getWidth(), (float) size2.getHeight()), new RectF(0.0f, 0.0f, (float) size.getWidth(), (float) size.getHeight()), i12);
    }

    @NonNull
    private static Rect c(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @NonNull
    private static Matrix d(@NonNull Matrix matrix, @NonNull Matrix matrix2) {
        Matrix matrix3 = new Matrix(matrix);
        matrix3.postConcat(matrix2);
        return matrix3;
    }

    private static boolean e(@NonNull m mVar, @NonNull q1 q1Var) {
        return mVar.x() == q1Var.getWidth() && mVar.r() == q1Var.getHeight();
    }

    @NonNull
    /* renamed from: a */
    public t<q1> apply(@NonNull b0.b bVar) throws ImageCaptureException {
        m mVar;
        Matrix matrix;
        int i10;
        q1 a10 = bVar.a();
        c0 b10 = bVar.b();
        if (a10.getFormat() == 256) {
            try {
                mVar = m.k(a10);
                a10.U1()[0].f().rewind();
            } catch (IOException e10) {
                throw new ImageCaptureException(1, "Failed to extract EXIF data.", e10);
            }
        } else {
            mVar = null;
        }
        q f10 = ((c) a10.e3()).f();
        Rect a11 = b10.a();
        Matrix e11 = b10.e();
        int d10 = b10.d();
        if (q.f4104i.b(a10)) {
            r.m(mVar, "The image must have JPEG exif.");
            r.o(e(mVar, a10), "Exif size does not match image size.");
            Matrix b11 = b(b10.d(), new Size(mVar.x(), mVar.r()), mVar.v());
            Rect c10 = c(b10.a(), b11);
            matrix = d(b10.e(), b11);
            Rect rect = c10;
            i10 = mVar.v();
            a11 = rect;
        } else {
            int i11 = d10;
            matrix = e11;
            i10 = i11;
        }
        return t.k(a10, mVar, a11, i10, matrix, f10);
    }
}
