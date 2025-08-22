package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.j2;
import androidx.camera.core.q1;
import java.nio.ByteBuffer;

@RequiresApi(21)
final class a implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private final Image f3881a;

    /* renamed from: b  reason: collision with root package name */
    private final C0032a[] f3882b;

    /* renamed from: c  reason: collision with root package name */
    private final m1 f3883c;

    /* renamed from: androidx.camera.core.a$a  reason: collision with other inner class name */
    private static final class C0032a implements q1.a {

        /* renamed from: a  reason: collision with root package name */
        private final Image.Plane f3884a;

        C0032a(Image.Plane plane) {
            this.f3884a = plane;
        }

        @NonNull
        public ByteBuffer f() {
            return this.f3884a.getBuffer();
        }

        public int g() {
            return this.f3884a.getRowStride();
        }

        public int h() {
            return this.f3884a.getPixelStride();
        }
    }

    a(@NonNull Image image) {
        this.f3881a = image;
        Image.Plane[] planes = image.getPlanes();
        if (planes != null) {
            this.f3882b = new C0032a[planes.length];
            for (int i10 = 0; i10 < planes.length; i10++) {
                this.f3882b[i10] = new C0032a(planes[i10]);
            }
        } else {
            this.f3882b = new C0032a[0];
        }
        this.f3883c = x1.f(j2.b(), image.getTimestamp(), 0, new Matrix());
    }

    @NonNull
    public q1.a[] U1() {
        return this.f3882b;
    }

    public void V0(@Nullable Rect rect) {
        this.f3881a.setCropRect(rect);
    }

    public void close() {
        this.f3881a.close();
    }

    @NonNull
    public m1 e3() {
        return this.f3883c;
    }

    public int getFormat() {
        return this.f3881a.getFormat();
    }

    public int getHeight() {
        return this.f3881a.getHeight();
    }

    public int getWidth() {
        return this.f3881a.getWidth();
    }

    @NonNull
    public Rect t2() {
        return this.f3881a.getCropRect();
    }

    @ExperimentalGetImage
    public Image v3() {
        return this.f3881a;
    }
}
