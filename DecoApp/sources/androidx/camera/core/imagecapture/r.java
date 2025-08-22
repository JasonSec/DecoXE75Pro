package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.impl.utils.m;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.processing.s;
import androidx.camera.core.processing.t;
import java.io.IOException;
import java.util.Objects;

@RequiresApi(api = 21)
final class r implements s<t<byte[]>, t<Bitmap>> {
    r() {
    }

    @NonNull
    private Bitmap b(@NonNull byte[] bArr, @NonNull Rect rect) throws ImageCaptureException {
        try {
            return BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false).decodeRegion(rect, new BitmapFactory.Options());
        } catch (IOException e10) {
            throw new ImageCaptureException(1, "Failed to decode JPEG.", e10);
        }
    }

    @NonNull
    /* renamed from: a */
    public t<Bitmap> apply(@NonNull t<byte[]> tVar) throws ImageCaptureException {
        Rect b10 = tVar.b();
        Bitmap b11 = b(tVar.c(), b10);
        m d10 = tVar.d();
        Objects.requireNonNull(d10);
        return t.j(b11, d10, new Rect(0, 0, b11.getWidth(), b11.getHeight()), tVar.f(), u.u(tVar.g(), b10), tVar.a());
    }
}
