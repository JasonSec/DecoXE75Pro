package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.engine.bitmap_recycle.e;
import com.bumptech.glide.util.m;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class j0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f19375a = "TransformationUtils";

    /* renamed from: b  reason: collision with root package name */
    public static final int f19376b = 6;

    /* renamed from: c  reason: collision with root package name */
    private static final Paint f19377c = new Paint(6);

    /* renamed from: d  reason: collision with root package name */
    private static final int f19378d = 7;

    /* renamed from: e  reason: collision with root package name */
    private static final Paint f19379e = new Paint(7);

    /* renamed from: f  reason: collision with root package name */
    private static final Paint f19380f;

    /* renamed from: g  reason: collision with root package name */
    private static final Set<String> f19381g;

    /* renamed from: h  reason: collision with root package name */
    private static final Lock f19382h;

    class a implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f19383a;

        a(int i10) {
            this.f19383a = i10;
        }

        public void a(Canvas canvas, Paint paint, RectF rectF) {
            int i10 = this.f19383a;
            canvas.drawRoundRect(rectF, (float) i10, (float) i10, paint);
        }
    }

    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f19384a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f19385b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ float f19386c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ float f19387d;

        b(float f10, float f11, float f12, float f13) {
            this.f19384a = f10;
            this.f19385b = f11;
            this.f19386c = f12;
            this.f19387d = f13;
        }

        public void a(Canvas canvas, Paint paint, RectF rectF) {
            Path path = new Path();
            float f10 = this.f19384a;
            float f11 = this.f19385b;
            float f12 = this.f19386c;
            float f13 = this.f19387d;
            path.addRoundRect(rectF, new float[]{f10, f10, f11, f11, f12, f12, f13, f13}, Path.Direction.CW);
            canvas.drawPath(path, paint);
        }
    }

    private interface c {
        void a(Canvas canvas, Paint paint, RectF rectF);
    }

    private static final class d implements Lock {
        d() {
        }

        public void lock() {
        }

        public void lockInterruptibly() throws InterruptedException {
        }

        @NonNull
        public Condition newCondition() {
            throw new UnsupportedOperationException("Should not be called");
        }

        public boolean tryLock() {
            return true;
        }

        public boolean tryLock(long j10, @NonNull TimeUnit timeUnit) throws InterruptedException {
            return true;
        }

        public void unlock() {
        }
    }

    static {
        HashSet hashSet = new HashSet(Arrays.asList(new String[]{"XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079"}));
        f19381g = hashSet;
        f19382h = hashSet.contains(Build.MODEL) ? new ReentrantLock() : new d();
        Paint paint = new Paint(7);
        f19380f = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    private j0() {
    }

    private static void a(@NonNull Bitmap bitmap, @NonNull Bitmap bitmap2, Matrix matrix) {
        Lock lock = f19382h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, f19377c);
            e(canvas);
            lock.unlock();
        } catch (Throwable th2) {
            f19382h.unlock();
            throw th2;
        }
    }

    public static Bitmap b(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        float f10;
        float f11;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float f12 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            f11 = ((float) i11) / ((float) bitmap.getHeight());
            f12 = (((float) i10) - (((float) bitmap.getWidth()) * f11)) * 0.5f;
            f10 = 0.0f;
        } else {
            f11 = ((float) i10) / ((float) bitmap.getWidth());
            f10 = (((float) i11) - (((float) bitmap.getHeight()) * f11)) * 0.5f;
        }
        matrix.setScale(f11, f11);
        matrix.postTranslate((float) ((int) (f12 + 0.5f)), (float) ((int) (f10 + 0.5f)));
        Bitmap e10 = eVar.e(i10, i11, k(bitmap));
        t(bitmap, e10);
        a(bitmap, e10, matrix);
        return e10;
    }

    public static Bitmap c(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            if (Log.isLoggable(f19375a, 2)) {
                Log.v(f19375a, "requested target size too big for input, fit centering instead");
            }
            return f(eVar, bitmap, i10, i11);
        }
        if (Log.isLoggable(f19375a, 2)) {
            Log.v(f19375a, "requested target size larger or equal to input, returning input");
        }
        return bitmap;
    }

    public static Bitmap d(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        int min = Math.min(i10, i11);
        float f10 = (float) min;
        float f11 = f10 / 2.0f;
        float width = (float) bitmap.getWidth();
        float height = (float) bitmap.getHeight();
        float max = Math.max(f10 / width, f10 / height);
        float f12 = width * max;
        float f13 = max * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap g10 = g(eVar, bitmap);
        Bitmap e10 = eVar.e(min, min, h(bitmap));
        e10.setHasAlpha(true);
        Lock lock = f19382h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(e10);
            canvas.drawCircle(f11, f11, f11, f19379e);
            canvas.drawBitmap(g10, (Rect) null, rectF, f19380f);
            e(canvas);
            lock.unlock();
            if (!g10.equals(bitmap)) {
                eVar.d(g10);
            }
            return e10;
        } catch (Throwable th2) {
            f19382h.unlock();
            throw th2;
        }
    }

    private static void e(Canvas canvas) {
        canvas.setBitmap((Bitmap) null);
    }

    public static Bitmap f(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            if (Log.isLoggable(f19375a, 2)) {
                Log.v(f19375a, "requested target size matches input, returning input");
            }
            return bitmap;
        }
        float min = Math.min(((float) i10) / ((float) bitmap.getWidth()), ((float) i11) / ((float) bitmap.getHeight()));
        int round = Math.round(((float) bitmap.getWidth()) * min);
        int round2 = Math.round(((float) bitmap.getHeight()) * min);
        if (bitmap.getWidth() == round && bitmap.getHeight() == round2) {
            if (Log.isLoggable(f19375a, 2)) {
                Log.v(f19375a, "adjusted target size matches input, returning input");
            }
            return bitmap;
        }
        Bitmap e10 = eVar.e((int) (((float) bitmap.getWidth()) * min), (int) (((float) bitmap.getHeight()) * min), k(bitmap));
        t(bitmap, e10);
        if (Log.isLoggable(f19375a, 2)) {
            Log.v(f19375a, "request: " + i10 + "x" + i11);
            Log.v(f19375a, "toFit:   " + bitmap.getWidth() + "x" + bitmap.getHeight());
            Log.v(f19375a, "toReuse: " + e10.getWidth() + "x" + e10.getHeight());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("minPct:   ");
            sb2.append(min);
            Log.v(f19375a, sb2.toString());
        }
        Matrix matrix = new Matrix();
        matrix.setScale(min, min);
        a(bitmap, e10, matrix);
        return e10;
    }

    private static Bitmap g(@NonNull e eVar, @NonNull Bitmap bitmap) {
        Bitmap.Config h10 = h(bitmap);
        if (h10.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap e10 = eVar.e(bitmap.getWidth(), bitmap.getHeight(), h10);
        new Canvas(e10).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return e10;
    }

    @NonNull
    private static Bitmap.Config h(@NonNull Bitmap bitmap) {
        return (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(bitmap.getConfig())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGBA_F16;
    }

    public static Lock i() {
        return f19382h;
    }

    public static int j(int i10) {
        switch (i10) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 6:
                return 90;
            case 7:
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    @NonNull
    private static Bitmap.Config k(@NonNull Bitmap bitmap) {
        return bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888;
    }

    @VisibleForTesting
    static void l(int i10, Matrix matrix) {
        switch (i10) {
            case 2:
                matrix.setScale(-1.0f, 1.0f);
                return;
            case 3:
                matrix.setRotate(180.0f);
                return;
            case 4:
                matrix.setRotate(180.0f);
                break;
            case 5:
                matrix.setRotate(90.0f);
                break;
            case 6:
                matrix.setRotate(90.0f);
                return;
            case 7:
                matrix.setRotate(-90.0f);
                break;
            case 8:
                matrix.setRotate(-90.0f);
                return;
            default:
                return;
        }
        matrix.postScale(-1.0f, 1.0f);
    }

    public static boolean m(int i10) {
        switch (i10) {
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static Bitmap n(@NonNull Bitmap bitmap, int i10) {
        if (i10 == 0) {
            return bitmap;
        }
        try {
            Matrix matrix = new Matrix();
            matrix.setRotate((float) i10);
            return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (Exception e10) {
            if (!Log.isLoggable(f19375a, 6)) {
                return bitmap;
            }
            Log.e(f19375a, "Exception when trying to orient image", e10);
            return bitmap;
        }
    }

    public static Bitmap o(@NonNull e eVar, @NonNull Bitmap bitmap, int i10) {
        if (!m(i10)) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        l(i10, matrix);
        RectF rectF = new RectF(0.0f, 0.0f, (float) bitmap.getWidth(), (float) bitmap.getHeight());
        matrix.mapRect(rectF);
        Bitmap e10 = eVar.e(Math.round(rectF.width()), Math.round(rectF.height()), k(bitmap));
        matrix.postTranslate(-rectF.left, -rectF.top);
        e10.setHasAlpha(bitmap.hasAlpha());
        a(bitmap, e10, matrix);
        return e10;
    }

    public static Bitmap p(@NonNull e eVar, @NonNull Bitmap bitmap, float f10, float f11, float f12, float f13) {
        return s(eVar, bitmap, new b(f10, f11, f12, f13));
    }

    public static Bitmap q(@NonNull e eVar, @NonNull Bitmap bitmap, int i10) {
        m.a(i10 > 0, "roundingRadius must be greater than 0.");
        return s(eVar, bitmap, new a(i10));
    }

    @Deprecated
    public static Bitmap r(@NonNull e eVar, @NonNull Bitmap bitmap, int i10, int i11, int i12) {
        return q(eVar, bitmap, i12);
    }

    private static Bitmap s(@NonNull e eVar, @NonNull Bitmap bitmap, c cVar) {
        Bitmap.Config h10 = h(bitmap);
        Bitmap g10 = g(eVar, bitmap);
        Bitmap e10 = eVar.e(g10.getWidth(), g10.getHeight(), h10);
        e10.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(g10, tileMode, tileMode);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, (float) e10.getWidth(), (float) e10.getHeight());
        Lock lock = f19382h;
        lock.lock();
        try {
            Canvas canvas = new Canvas(e10);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            cVar.a(canvas, paint, rectF);
            e(canvas);
            lock.unlock();
            if (!g10.equals(bitmap)) {
                eVar.d(g10);
            }
            return e10;
        } catch (Throwable th2) {
            f19382h.unlock();
            throw th2;
        }
    }

    public static void t(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setHasAlpha(bitmap.hasAlpha());
    }
}
