package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.ExperimentalGetImage;
import androidx.camera.core.impl.j2;
import androidx.camera.core.impl.utils.ExifData;
import androidx.camera.core.internal.utils.ImageUtil;
import androidx.camera.core.m1;
import androidx.camera.core.processing.t;
import androidx.camera.core.q1;
import androidx.core.util.r;
import java.nio.ByteBuffer;
import java.util.Objects;

@RequiresApi(api = 21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class f0 implements q1 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f4044a;

    /* renamed from: b  reason: collision with root package name */
    private final int f4045b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4046c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Rect f4047d;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    q1.a[] f4048e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final m1 f4049f;

    class a implements q1.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f4050a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4051b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ByteBuffer f4052c;

        a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f4050a = i10;
            this.f4051b = i11;
            this.f4052c = byteBuffer;
        }

        @NonNull
        public ByteBuffer f() {
            return this.f4052c;
        }

        public int g() {
            return this.f4050a;
        }

        public int h() {
            return this.f4051b;
        }
    }

    class b implements m1 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ long f4053a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f4054b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Matrix f4055c;

        b(long j10, int i10, Matrix matrix) {
            this.f4053a = j10;
            this.f4054b = i10;
            this.f4055c = matrix;
        }

        public void a(@NonNull ExifData.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @NonNull
        public j2 b() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        public int c() {
            return this.f4054b;
        }

        public long d() {
            return this.f4053a;
        }

        @NonNull
        public Matrix e() {
            return new Matrix(this.f4055c);
        }
    }

    @VisibleForTesting
    f0(@NonNull Bitmap bitmap, @NonNull Rect rect, int i10, @NonNull Matrix matrix, long j10) {
        this(ImageUtil.d(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public f0(@NonNull t<Bitmap> tVar) {
        this(tVar.c(), tVar.b(), tVar.f(), tVar.g(), tVar.a().d());
    }

    public f0(@NonNull ByteBuffer byteBuffer, int i10, int i11, int i12, @NonNull Rect rect, int i13, @NonNull Matrix matrix, long j10) {
        this.f4044a = new Object();
        this.f4045b = i11;
        this.f4046c = i12;
        this.f4047d = rect;
        this.f4049f = e(j10, i13, matrix);
        byteBuffer.rewind();
        this.f4048e = new q1.a[]{g(byteBuffer, i11 * i10, i10)};
    }

    private void a() {
        synchronized (this.f4044a) {
            r.o(this.f4048e != null, "The image is closed.");
        }
    }

    private static m1 e(long j10, int i10, @NonNull Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    private static q1.a g(@NonNull ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @NonNull
    public q1.a[] U1() {
        q1.a[] aVarArr;
        synchronized (this.f4044a) {
            a();
            q1.a[] aVarArr2 = this.f4048e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    public void V0(@Nullable Rect rect) {
        synchronized (this.f4044a) {
            a();
            if (rect != null) {
                this.f4047d.set(rect);
            }
        }
    }

    @NonNull
    public Bitmap c() {
        Bitmap c10;
        synchronized (this.f4044a) {
            a();
            c10 = ImageUtil.c(U1(), getWidth(), getHeight());
        }
        return c10;
    }

    public void close() {
        synchronized (this.f4044a) {
            a();
            this.f4048e = null;
        }
    }

    @NonNull
    public m1 e3() {
        m1 m1Var;
        synchronized (this.f4044a) {
            a();
            m1Var = this.f4049f;
        }
        return m1Var;
    }

    public int getFormat() {
        synchronized (this.f4044a) {
            a();
        }
        return 1;
    }

    public int getHeight() {
        int i10;
        synchronized (this.f4044a) {
            a();
            i10 = this.f4046c;
        }
        return i10;
    }

    public int getWidth() {
        int i10;
        synchronized (this.f4044a) {
            a();
            i10 = this.f4045b;
        }
        return i10;
    }

    @NonNull
    public Rect t2() {
        Rect rect;
        synchronized (this.f4044a) {
            a();
            rect = this.f4047d;
        }
        return rect;
    }

    @ExperimentalGetImage
    @Nullable
    public Image v3() {
        synchronized (this.f4044a) {
            a();
        }
        return null;
    }
}
