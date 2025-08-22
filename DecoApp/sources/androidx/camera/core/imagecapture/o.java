package androidx.camera.core.imagecapture;

import android.graphics.Rect;
import android.graphics.YuvImage;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.internal.b;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;
import com.google.auto.value.AutoValue;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Objects;

@RequiresApi(api = 21)
final class o implements s<a, t<byte[]>> {

    @AutoValue
    static abstract class a {
        a() {
        }

        @NonNull
        static a c(@NonNull t<q1> tVar, int i10) {
            return new d(tVar, i10);
        }

        /* access modifiers changed from: package-private */
        public abstract int a();

        /* access modifiers changed from: package-private */
        public abstract t<q1> b();
    }

    o() {
    }

    private static byte[] b(@NonNull ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        byte[] bArr = new byte[position];
        byteBuffer.rewind();
        byteBuffer.get(bArr, 0, position);
        return bArr;
    }

    private static m c(@NonNull byte[] bArr) throws ImageCaptureException {
        try {
            return m.l(new ByteArrayInputStream(bArr));
        } catch (IOException e10) {
            throw new ImageCaptureException(0, "Failed to extract Exif from YUV-generated JPEG", e10);
        }
    }

    private t<byte[]> d(@NonNull a aVar) {
        t<q1> b10 = aVar.b();
        byte[] k10 = ImageUtil.k(b10.c());
        m d10 = b10.d();
        Objects.requireNonNull(d10);
        return t.l(k10, d10, 256, b10.h(), b10.b(), b10.f(), b10.g(), b10.a());
    }

    private t<byte[]> e(@NonNull a aVar) throws ImageCaptureException {
        t<q1> b10 = aVar.b();
        q1 c10 = b10.c();
        Rect b11 = b10.b();
        YuvImage yuvImage = new YuvImage(ImageUtil.s(c10), 17, c10.getWidth(), c10.getHeight(), (int[]) null);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(b11.width() * b11.height() * 2);
        yuvImage.compressToJpeg(b11, aVar.a(), new androidx.camera.core.impl.utils.o(new b(allocateDirect), ExifData.b(c10, b10.f())));
        byte[] b12 = b(allocateDirect);
        return t.l(b12, c(b12), 256, new Size(b11.width(), b11.height()), new Rect(0, 0, b11.width(), b11.height()), b10.f(), u.u(b10.g(), b11), b10.a());
    }

    @NonNull
    /* renamed from: a */
    public t<byte[]> apply(@NonNull a aVar) throws ImageCaptureException {
        t<byte[]> e10;
        try {
            int e11 = aVar.b().e();
            if (e11 == 35) {
                e10 = e(aVar);
            } else if (e11 == 256) {
                e10 = d(aVar);
            } else {
                throw new IllegalArgumentException("Unexpected format: " + e11);
            }
            return e10;
        } finally {
            aVar.b().c().close();
        }
    }
}
