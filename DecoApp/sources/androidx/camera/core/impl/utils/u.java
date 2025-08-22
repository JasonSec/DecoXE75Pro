package androidx.camera.core.impl.utils;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.util.r;
import java.util.Locale;

@RequiresApi(21)
public class u {

    /* renamed from: a  reason: collision with root package name */
    public static final RectF f4536a = new RectF(-1.0f, -1.0f, 1.0f, 1.0f);

    private u() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003d, code lost:
        if (r6 == false) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x003f, code lost:
        r1 = new android.graphics.RectF(0.0f, 0.0f, r11, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        r9 = new android.graphics.Matrix();
        r9.setRectToRect(r3, r1, android.graphics.Matrix.ScaleToFit.FILL);
        r0.postConcat(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0051, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0024, code lost:
        r0.postRotate(90.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x002b, code lost:
        r0.postRotate(270.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003c, code lost:
        r6 = false;
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Matrix a(int r9, int r10, int r11) {
        /*
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            android.graphics.RectF r1 = new android.graphics.RectF
            float r10 = (float) r10
            float r11 = (float) r11
            r2 = 0
            r1.<init>(r2, r2, r10, r11)
            android.graphics.RectF r3 = f4536a
            android.graphics.Matrix$ScaleToFit r4 = android.graphics.Matrix.ScaleToFit.FILL
            r0.setRectToRect(r1, r3, r4)
            r4 = 1119092736(0x42b40000, float:90.0)
            r5 = 1132920832(0x43870000, float:270.0)
            r6 = 1
            r7 = 1065353216(0x3f800000, float:1.0)
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            switch(r9) {
                case 2: goto L_0x0039;
                case 3: goto L_0x0033;
                case 4: goto L_0x002f;
                case 5: goto L_0x0028;
                case 6: goto L_0x0024;
                case 7: goto L_0x0021;
                case 8: goto L_0x002b;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x003c
        L_0x0021:
            r0.postScale(r8, r7)
        L_0x0024:
            r0.postRotate(r4)
            goto L_0x003d
        L_0x0028:
            r0.postScale(r8, r7)
        L_0x002b:
            r0.postRotate(r5)
            goto L_0x003d
        L_0x002f:
            r0.postScale(r7, r8)
            goto L_0x003c
        L_0x0033:
            r9 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r9)
            goto L_0x003c
        L_0x0039:
            r0.postScale(r8, r7)
        L_0x003c:
            r6 = 0
        L_0x003d:
            if (r6 == 0) goto L_0x0044
            android.graphics.RectF r1 = new android.graphics.RectF
            r1.<init>(r2, r2, r11, r10)
        L_0x0044:
            android.graphics.Matrix r9 = new android.graphics.Matrix
            r9.<init>()
            android.graphics.Matrix$ScaleToFit r10 = android.graphics.Matrix.ScaleToFit.FILL
            r9.setRectToRect(r3, r1, r10)
            r0.postConcat(r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.u.a(int, int, int):android.graphics.Matrix");
    }

    @NonNull
    public static Matrix b(@NonNull Rect rect) {
        return c(new RectF(rect));
    }

    @NonNull
    public static Matrix c(@NonNull RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(f4536a, rectF, Matrix.ScaleToFit.FILL);
        return matrix;
    }

    @NonNull
    public static Matrix d(@NonNull RectF rectF, @NonNull RectF rectF2, int i10) {
        return e(rectF, rectF2, i10, false);
    }

    @NonNull
    public static Matrix e(@NonNull RectF rectF, @NonNull RectF rectF2, int i10, boolean z10) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(rectF, f4536a, Matrix.ScaleToFit.FILL);
        matrix.postRotate((float) i10);
        if (z10) {
            matrix.postScale(-1.0f, 1.0f);
        }
        matrix.postConcat(c(rectF2));
        return matrix;
    }

    public static boolean f(@NonNull Rect rect, @NonNull Size size) {
        return (rect.left == 0 && rect.top == 0 && rect.width() == size.getWidth() && rect.height() == size.getHeight()) ? false : true;
    }

    public static boolean g(int i10) {
        if (i10 == 90 || i10 == 270) {
            return true;
        }
        if (i10 == 0 || i10 == 180) {
            return false;
        }
        throw new IllegalArgumentException("Invalid rotation degrees: " + i10);
    }

    public static boolean h(@NonNull Size size, boolean z10, @NonNull Size size2, boolean z11) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (z10) {
            f10 = ((float) size.getWidth()) / ((float) size.getHeight());
            f11 = f10;
        } else {
            f10 = (((float) size.getWidth()) + 1.0f) / (((float) size.getHeight()) - 1.0f);
            f11 = (((float) size.getWidth()) - 1.0f) / (((float) size.getHeight()) + 1.0f);
        }
        if (z11) {
            f12 = ((float) size2.getWidth()) / ((float) size2.getHeight());
            f13 = f12;
        } else {
            float width = (((float) size2.getWidth()) + 1.0f) / (((float) size2.getHeight()) - 1.0f);
            f12 = (((float) size2.getWidth()) - 1.0f) / (((float) size2.getHeight()) + 1.0f);
            f13 = width;
        }
        return f10 >= f12 && f13 >= f11;
    }

    public static float i(float f10, float f11, float f12, float f13) {
        return Math.max(Math.max(f10, f11), Math.max(f12, f13));
    }

    public static float j(float f10, float f11, float f12, float f13) {
        return Math.min(Math.min(f10, f11), Math.min(f12, f13));
    }

    @NonNull
    public static Size k(@NonNull Rect rect) {
        return new Size(rect.width(), rect.height());
    }

    @NonNull
    public static String l(@NonNull Rect rect) {
        return String.format(Locale.US, "%s(%dx%d)", new Object[]{rect, Integer.valueOf(rect.width()), Integer.valueOf(rect.height())});
    }

    @NonNull
    public static float[] m(@NonNull RectF rectF) {
        float f10 = rectF.left;
        float f11 = rectF.top;
        float f12 = rectF.right;
        float f13 = rectF.bottom;
        return new float[]{f10, f11, f12, f11, f12, f13, f10, f13};
    }

    @NonNull
    public static Size n(@NonNull Size size) {
        return new Size(size.getHeight(), size.getWidth());
    }

    @NonNull
    public static Size o(@NonNull Size size, int i10) {
        boolean z10 = i10 % 90 == 0;
        r.b(z10, "Invalid rotation degrees: " + i10);
        return g(w(i10)) ? n(size) : size;
    }

    @NonNull
    public static Rect p(@NonNull Size size) {
        return q(size, 0, 0);
    }

    @NonNull
    public static Rect q(@NonNull Size size, int i10, int i11) {
        return new Rect(i10, i11, size.getWidth() + i10, size.getHeight() + i11);
    }

    @NonNull
    public static RectF r(@NonNull Size size) {
        return s(size, 0, 0);
    }

    @NonNull
    public static RectF s(@NonNull Size size, int i10, int i11) {
        return new RectF((float) i10, (float) i11, (float) (i10 + size.getWidth()), (float) (i11 + size.getHeight()));
    }

    @NonNull
    public static float[] t(@NonNull Size size) {
        return new float[]{0.0f, 0.0f, (float) size.getWidth(), 0.0f, (float) size.getWidth(), (float) size.getHeight(), 0.0f, (float) size.getHeight()};
    }

    @NonNull
    public static Matrix u(@NonNull Matrix matrix, @NonNull Rect rect) {
        Matrix matrix2 = new Matrix(matrix);
        matrix2.postTranslate((float) (-rect.left), (float) (-rect.top));
        return matrix2;
    }

    @NonNull
    public static RectF v(@NonNull float[] fArr) {
        return new RectF(j(fArr[0], fArr[2], fArr[4], fArr[6]), j(fArr[1], fArr[3], fArr[5], fArr[7]), i(fArr[0], fArr[2], fArr[4], fArr[6]), i(fArr[1], fArr[3], fArr[5], fArr[7]));
    }

    public static int w(int i10) {
        return ((i10 % 360) + 360) % 360;
    }
}
