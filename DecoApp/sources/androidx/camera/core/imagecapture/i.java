package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import com.google.auto.value.AutoValue;
import java.io.ByteArrayOutputStream;
import java.util.Objects;

@RequiresApi(api = 21)
class i implements s<a, t<byte[]>> {

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a c(@NonNull t<Bitmap> tVar, int i10) {
            return new a(tVar, i10);
        }

        /* access modifiers changed from: package-private */
        public abstract int a();

        /* access modifiers changed from: package-private */
        public abstract t<Bitmap> b();
    }

    i() {
    }

    @NonNull
    /* renamed from: a */
    public t<byte[]> apply(@NonNull a aVar) throws ImageCaptureException {
        t<Bitmap> b10 = aVar.b();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        b10.c().compress(Bitmap.CompressFormat.JPEG, aVar.a(), byteArrayOutputStream);
        b10.c().recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        m d10 = b10.d();
        Objects.requireNonNull(d10);
        return t.l(byteArray, d10, 256, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }
}
