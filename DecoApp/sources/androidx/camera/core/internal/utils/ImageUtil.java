package androidx.camera.core.internal.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.YuvImage;
import android.util.Rational;
import android.util.Size;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.camera.core.q1;
import androidx.camera.core.y1;
import androidx.core.util.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

@RequiresApi(21)
public final class ImageUtil {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4591a = "ImageUtil";

    /* renamed from: b  reason: collision with root package name */
    public static final int f4592b = 4;

    public static final class CodecFailedException extends Exception {
        private FailureType mFailureType;

        public enum FailureType {
            ENCODE_FAILED,
            DECODE_FAILED,
            UNKNOWN
        }

        CodecFailedException(@NonNull String str) {
            super(str);
            this.mFailureType = FailureType.UNKNOWN;
        }

        CodecFailedException(@NonNull String str, @NonNull FailureType failureType) {
            super(str);
            this.mFailureType = failureType;
        }

        @NonNull
        public FailureType getFailureType() {
            return this.mFailureType;
        }
    }

    private ImageUtil() {
    }

    @Nullable
    public static Rect a(@NonNull Size size, @NonNull Rational rational) {
        int i10;
        if (!h(rational)) {
            y1.p(f4591a, "Invalid view ratio.");
            return null;
        }
        int width = size.getWidth();
        int height = size.getHeight();
        float f10 = (float) width;
        float f11 = (float) height;
        int numerator = rational.getNumerator();
        int denominator = rational.getDenominator();
        int i11 = 0;
        if (rational.floatValue() > f10 / f11) {
            int round = Math.round((f10 / ((float) numerator)) * ((float) denominator));
            int i12 = round;
            i10 = (height - round) / 2;
            height = i12;
        } else {
            int round2 = Math.round((f11 / ((float) denominator)) * ((float) numerator));
            int i13 = (width - round2) / 2;
            width = round2;
            i10 = 0;
            i11 = i13;
        }
        return new Rect(i11, i10, width + i11, height + i10);
    }

    @NonNull
    public static Rect b(@NonNull Rect rect, int i10, @NonNull Size size, int i11) {
        Matrix matrix = new Matrix();
        matrix.setRotate((float) (i11 - i10));
        float[] q10 = q(size);
        matrix.mapPoints(q10);
        matrix.postTranslate(-m(q10[0], q10[2], q10[4], q10[6]), -m(q10[1], q10[3], q10[5], q10[7]));
        matrix.invert(matrix);
        RectF rectF = new RectF();
        matrix.mapRect(rectF, new RectF(rect));
        rectF.sort();
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    @NonNull
    public static Bitmap c(@NonNull q1.a[] aVarArr, int i10, int i11) {
        boolean z10 = true;
        r.b(aVarArr.length == 1, "Expect a single plane");
        r.b(aVarArr[0].h() == 4, "Expect pixelStride=4");
        if (aVarArr[0].g() != i10 * 4) {
            z10 = false;
        }
        r.b(z10, "Expect rowStride=width*4");
        Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
        createBitmap.copyPixelsFromBuffer(aVarArr[0].f());
        return createBitmap;
    }

    @NonNull
    public static ByteBuffer d(@NonNull Bitmap bitmap) {
        r.b(bitmap.getConfig() == Bitmap.Config.ARGB_8888, "Only accept Bitmap with ARGB_8888 format for now.");
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bitmap.getAllocationByteCount());
        bitmap.copyPixelsToBuffer(allocateDirect);
        allocateDirect.rewind();
        return allocateDirect;
    }

    @NonNull
    private static byte[] e(@NonNull byte[] bArr, @NonNull Rect rect, @IntRange(from = 1, to = 100) int i10) throws CodecFailedException {
        try {
            BitmapRegionDecoder newInstance = BitmapRegionDecoder.newInstance(bArr, 0, bArr.length, false);
            Bitmap decodeRegion = newInstance.decodeRegion(rect, new BitmapFactory.Options());
            newInstance.recycle();
            if (decodeRegion != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (decodeRegion.compress(Bitmap.CompressFormat.JPEG, i10, byteArrayOutputStream)) {
                    decodeRegion.recycle();
                    return byteArrayOutputStream.toByteArray();
                }
                throw new CodecFailedException("Encode bitmap failed.", CodecFailedException.FailureType.ENCODE_FAILED);
            }
            throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
        } catch (IllegalArgumentException e10) {
            throw new CodecFailedException("Decode byte array failed with illegal argument." + e10, CodecFailedException.FailureType.DECODE_FAILED);
        } catch (IOException unused) {
            throw new CodecFailedException("Decode byte array failed.", CodecFailedException.FailureType.DECODE_FAILED);
        }
    }

    @NonNull
    public static Rational f(@IntRange(from = 0, to = 359) int i10, @NonNull Rational rational) {
        return (i10 == 90 || i10 == 270) ? g(rational) : new Rational(rational.getNumerator(), rational.getDenominator());
    }

    private static Rational g(@Nullable Rational rational) {
        return rational == null ? rational : new Rational(rational.getDenominator(), rational.getNumerator());
    }

    public static boolean h(@Nullable Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && !rational.isNaN();
    }

    public static boolean i(@NonNull Size size, @Nullable Rational rational) {
        return rational != null && rational.floatValue() > 0.0f && j(size, rational) && !rational.isNaN();
    }

    private static boolean j(@NonNull Size size, @NonNull Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        float numerator = (float) rational.getNumerator();
        float denominator = (float) rational.getDenominator();
        return (height == Math.round((((float) width) / numerator) * denominator) && width == Math.round((((float) height) / denominator) * numerator)) ? false : true;
    }

    @NonNull
    public static byte[] k(@NonNull q1 q1Var) {
        if (q1Var.getFormat() == 256) {
            ByteBuffer f10 = q1Var.U1()[0].f();
            byte[] bArr = new byte[f10.capacity()];
            f10.rewind();
            f10.get(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + q1Var.getFormat());
    }

    @NonNull
    public static byte[] l(@NonNull q1 q1Var, @NonNull Rect rect, @IntRange(from = 1, to = 100) int i10) throws CodecFailedException {
        if (q1Var.getFormat() == 256) {
            return e(k(q1Var), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + q1Var.getFormat());
    }

    public static float m(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    private static byte[] n(@NonNull byte[] bArr, int i10, int i11, @Nullable Rect rect, @IntRange(from = 1, to = 100) int i12) throws CodecFailedException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        YuvImage yuvImage = new YuvImage(bArr, 17, i10, i11, (int[]) null);
        if (rect == null) {
            rect = new Rect(0, 0, i10, i11);
        }
        if (yuvImage.compressToJpeg(rect, i12, byteArrayOutputStream)) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new CodecFailedException("YuvImage failed to encode jpeg.", CodecFailedException.FailureType.ENCODE_FAILED);
    }

    public static boolean o(int i10, int i11, int i12, int i13) {
        return (i10 == i12 && i11 == i13) ? false : true;
    }

    public static boolean p(@NonNull q1 q1Var) {
        return o(q1Var.getWidth(), q1Var.getHeight(), q1Var.t2().width(), q1Var.t2().height());
    }

    @NonNull
    public static float[] q(@NonNull Size size) {
        return new float[]{0.0f, 0.0f, (float) size.getWidth(), 0.0f, (float) size.getWidth(), (float) size.getHeight(), 0.0f, (float) size.getHeight()};
    }

    @NonNull
    public static byte[] r(@NonNull q1 q1Var, @Nullable Rect rect, @IntRange(from = 1, to = 100) int i10) throws CodecFailedException {
        if (q1Var.getFormat() == 35) {
            return n(s(q1Var), q1Var.getWidth(), q1Var.getHeight(), rect, i10);
        }
        throw new IllegalArgumentException("Incorrect image format of the input image proxy: " + q1Var.getFormat());
    }

    @NonNull
    public static byte[] s(@NonNull q1 q1Var) {
        q1.a aVar = q1Var.U1()[0];
        q1.a aVar2 = q1Var.U1()[1];
        q1.a aVar3 = q1Var.U1()[2];
        ByteBuffer f10 = aVar.f();
        ByteBuffer f11 = aVar2.f();
        ByteBuffer f12 = aVar3.f();
        f10.rewind();
        f11.rewind();
        f12.rewind();
        int remaining = f10.remaining();
        byte[] bArr = new byte[(((q1Var.getWidth() * q1Var.getHeight()) / 2) + remaining)];
        int i10 = 0;
        for (int i11 = 0; i11 < q1Var.getHeight(); i11++) {
            f10.get(bArr, i10, q1Var.getWidth());
            i10 += q1Var.getWidth();
            f10.position(Math.min(remaining, (f10.position() - q1Var.getWidth()) + aVar.g()));
        }
        int height = q1Var.getHeight() / 2;
        int width = q1Var.getWidth() / 2;
        int g10 = aVar3.g();
        int g11 = aVar2.g();
        int h10 = aVar3.h();
        int h11 = aVar2.h();
        byte[] bArr2 = new byte[g10];
        byte[] bArr3 = new byte[g11];
        for (int i12 = 0; i12 < height; i12++) {
            f12.get(bArr2, 0, Math.min(g10, f12.remaining()));
            f11.get(bArr3, 0, Math.min(g11, f11.remaining()));
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < width; i15++) {
                int i16 = i10 + 1;
                bArr[i10] = bArr2[i13];
                i10 = i16 + 1;
                bArr[i16] = bArr3[i14];
                i13 += h10;
                i14 += h11;
            }
        }
        return bArr;
    }
}
