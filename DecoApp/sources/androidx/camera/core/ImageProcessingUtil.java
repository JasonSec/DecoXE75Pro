package androidx.camera.core;

import android.media.Image;
import android.media.ImageWriter;
import android.util.Log;
import android.view.Surface;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.f1;
import androidx.camera.core.internal.compat.a;
import androidx.core.util.r;
import java.nio.ByteBuffer;
import java.util.Locale;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class ImageProcessingUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3746a = "ImageProcessingUtil";

    /* renamed from: b  reason: collision with root package name */
    private static int f3747b;

    enum Result {
        UNKNOWN,
        SUCCESS,
        ERROR_CONVERSION
    }

    static {
        System.loadLibrary("image_processing_util_jni");
    }

    private ImageProcessingUtil() {
    }

    public static boolean c(@NonNull q1 q1Var) {
        String str;
        if (!i(q1Var)) {
            str = "Unsupported format for YUV to RGB";
        } else if (d(q1Var) != Result.ERROR_CONVERSION) {
            return true;
        } else {
            str = "One pixel shift for YUV failure";
        }
        y1.c(f3746a, str);
        return false;
    }

    @NonNull
    private static Result d(@NonNull q1 q1Var) {
        int width = q1Var.getWidth();
        int height = q1Var.getHeight();
        int g10 = q1Var.U1()[0].g();
        int g11 = q1Var.U1()[1].g();
        int g12 = q1Var.U1()[2].g();
        int h10 = q1Var.U1()[0].h();
        int h11 = q1Var.U1()[1].h();
        return nativeShiftPixel(q1Var.U1()[0].f(), g10, q1Var.U1()[1].f(), g11, q1Var.U1()[2].f(), g12, h10, h11, width, height, h10, h11, h11) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    @Nullable
    public static q1 e(@NonNull f1 f1Var, @NonNull byte[] bArr) {
        r.a(f1Var.d() == 256);
        r.l(bArr);
        Surface c10 = f1Var.c();
        r.l(c10);
        if (nativeWriteJpegToSurface(bArr, c10) != 0) {
            y1.c(f3746a, "Failed to enqueue JPEG image.");
            return null;
        }
        q1 b10 = f1Var.b();
        if (b10 == null) {
            y1.c(f3746a, "Failed to get acquire JPEG image.");
        }
        return b10;
    }

    @Nullable
    public static q1 f(@NonNull q1 q1Var, @NonNull f1 f1Var, @Nullable ByteBuffer byteBuffer, @IntRange(from = 0, to = 359) int i10, boolean z10) {
        String str;
        if (!i(q1Var)) {
            str = "Unsupported format for YUV to RGB";
        } else {
            long currentTimeMillis = System.currentTimeMillis();
            if (!h(i10)) {
                str = "Unsupported rotation degrees for rotate RGB";
            } else if (g(q1Var, f1Var.c(), byteBuffer, i10, z10) == Result.ERROR_CONVERSION) {
                str = "YUV to RGB conversion failure";
            } else {
                if (Log.isLoggable("MH", 3)) {
                    y1.a(f3746a, String.format(Locale.US, "Image processing performance profiling, duration: [%d], image count: %d", new Object[]{Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Integer.valueOf(f3747b)}));
                    f3747b++;
                }
                q1 b10 = f1Var.b();
                if (b10 == null) {
                    str = "YUV to RGB acquireLatestImage failure";
                } else {
                    a3 a3Var = new a3(b10);
                    a3Var.a(new n1(b10, q1Var));
                    return a3Var;
                }
            }
        }
        y1.c(f3746a, str);
        return null;
    }

    @NonNull
    private static Result g(@NonNull q1 q1Var, @NonNull Surface surface, @Nullable ByteBuffer byteBuffer, int i10, boolean z10) {
        int width = q1Var.getWidth();
        int height = q1Var.getHeight();
        int g10 = q1Var.U1()[0].g();
        int g11 = q1Var.U1()[1].g();
        int g12 = q1Var.U1()[2].g();
        int h10 = q1Var.U1()[0].h();
        int h11 = q1Var.U1()[1].h();
        return nativeConvertAndroid420ToABGR(q1Var.U1()[0].f(), g10, q1Var.U1()[1].f(), g11, q1Var.U1()[2].f(), g12, h10, h11, surface, byteBuffer, width, height, z10 ? h10 : 0, z10 ? h11 : 0, z10 ? h11 : 0, i10) != 0 ? Result.ERROR_CONVERSION : Result.SUCCESS;
    }

    private static boolean h(@IntRange(from = 0, to = 359) int i10) {
        return i10 == 0 || i10 == 90 || i10 == 180 || i10 == 270;
    }

    private static boolean i(@NonNull q1 q1Var) {
        return q1Var.getFormat() == 35 && q1Var.U1().length == 3;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j(q1 q1Var, q1 q1Var2, q1 q1Var3) {
        if (q1Var != null && q1Var2 != null) {
            q1Var2.close();
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void k(q1 q1Var, q1 q1Var2, q1 q1Var3) {
        if (q1Var != null && q1Var2 != null) {
            q1Var2.close();
        }
    }

    @Nullable
    public static q1 l(@NonNull q1 q1Var, @NonNull f1 f1Var, @NonNull ImageWriter imageWriter, @NonNull ByteBuffer byteBuffer, @NonNull ByteBuffer byteBuffer2, @NonNull ByteBuffer byteBuffer3, @IntRange(from = 0, to = 359) int i10) {
        String str;
        if (!i(q1Var)) {
            str = "Unsupported format for rotate YUV";
        } else if (!h(i10)) {
            str = "Unsupported rotation degrees for rotate YUV";
        } else {
            Result result = Result.ERROR_CONVERSION;
            if ((i10 > 0 ? m(q1Var, imageWriter, byteBuffer, byteBuffer2, byteBuffer3, i10) : result) == result) {
                str = "rotate YUV failure";
            } else {
                q1 b10 = f1Var.b();
                if (b10 == null) {
                    str = "YUV rotation acquireLatestImage failure";
                } else {
                    a3 a3Var = new a3(b10);
                    a3Var.a(new o1(b10, q1Var));
                    return a3Var;
                }
            }
        }
        y1.c(f3746a, str);
        return null;
    }

    @RequiresApi(23)
    @Nullable
    private static Result m(@NonNull q1 q1Var, @NonNull ImageWriter imageWriter, @NonNull ByteBuffer byteBuffer, @NonNull ByteBuffer byteBuffer2, @NonNull ByteBuffer byteBuffer3, int i10) {
        int width = q1Var.getWidth();
        int height = q1Var.getHeight();
        int g10 = q1Var.U1()[0].g();
        int g11 = q1Var.U1()[1].g();
        int g12 = q1Var.U1()[2].g();
        int h10 = q1Var.U1()[1].h();
        Image b10 = a.b(imageWriter);
        if (b10 == null) {
            return Result.ERROR_CONVERSION;
        }
        Image image = b10;
        Image image2 = image;
        if (nativeRotateYUV(q1Var.U1()[0].f(), g10, q1Var.U1()[1].f(), g11, q1Var.U1()[2].f(), g12, h10, b10.getPlanes()[0].getBuffer(), b10.getPlanes()[0].getRowStride(), b10.getPlanes()[0].getPixelStride(), b10.getPlanes()[1].getBuffer(), b10.getPlanes()[1].getRowStride(), b10.getPlanes()[1].getPixelStride(), b10.getPlanes()[2].getBuffer(), b10.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride(), byteBuffer, byteBuffer2, byteBuffer3, width, height, i10) != 0) {
            return Result.ERROR_CONVERSION;
        }
        a.e(imageWriter, image2);
        return Result.SUCCESS;
    }

    private static native int nativeConvertAndroid420ToABGR(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, int i14, @NonNull Surface surface, @Nullable ByteBuffer byteBuffer4, int i15, int i16, int i17, int i18, int i19, int i20);

    private static native int nativeRotateYUV(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, @NonNull ByteBuffer byteBuffer4, int i14, int i15, @NonNull ByteBuffer byteBuffer5, int i16, int i17, @NonNull ByteBuffer byteBuffer6, int i18, int i19, @NonNull ByteBuffer byteBuffer7, @NonNull ByteBuffer byteBuffer8, @NonNull ByteBuffer byteBuffer9, int i20, int i21, int i22);

    private static native int nativeShiftPixel(@NonNull ByteBuffer byteBuffer, int i10, @NonNull ByteBuffer byteBuffer2, int i11, @NonNull ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19);

    private static native int nativeWriteJpegToSurface(@NonNull byte[] bArr, @NonNull Surface surface);
}
