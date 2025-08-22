package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.airbnb.lottie.animation.a;
import com.airbnb.lottie.animation.content.t;
import com.airbnb.lottie.animation.keyframe.c;
import com.airbnb.lottie.e;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final int f17219a = 1000000000;

    /* renamed from: b  reason: collision with root package name */
    private static final PathMeasure f17220b = new PathMeasure();

    /* renamed from: c  reason: collision with root package name */
    private static final Path f17221c = new Path();

    /* renamed from: d  reason: collision with root package name */
    private static final Path f17222d = new Path();

    /* renamed from: e  reason: collision with root package name */
    private static final float[] f17223e = new float[4];

    /* renamed from: f  reason: collision with root package name */
    private static final float f17224f = ((float) (Math.sqrt(2.0d) / 2.0d));

    /* renamed from: g  reason: collision with root package name */
    private static float f17225g = -1.0f;

    private j() {
    }

    public static void a(Path path, float f10, float f11, float f12) {
        e.a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f17220b;
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            e.b("applyTrimPathIfNeeded");
        } else if (length < 1.0f || ((double) Math.abs((f11 - f10) - 1.0f)) < 0.01d) {
            e.b("applyTrimPathIfNeeded");
        } else {
            float f13 = f10 * length;
            float f14 = f11 * length;
            float f15 = f12 * length;
            float min = Math.min(f13, f14) + f15;
            float max = Math.max(f13, f14) + f15;
            if (min >= length && max >= length) {
                min = (float) i.f(min, length);
                max = (float) i.f(max, length);
            }
            if (min < 0.0f) {
                min = (float) i.f(min, length);
            }
            if (max < 0.0f) {
                max = (float) i.f(max, length);
            }
            int i10 = (min > max ? 1 : (min == max ? 0 : -1));
            if (i10 == 0) {
                path.reset();
            } else {
                if (i10 >= 0) {
                    min -= length;
                }
                Path path2 = f17221c;
                path2.reset();
                pathMeasure.getSegment(min, max, path2, true);
                if (max > length) {
                    Path path3 = f17222d;
                    path3.reset();
                    pathMeasure.getSegment(0.0f, max % length, path3, true);
                    path2.addPath(path3);
                } else if (min < 0.0f) {
                    Path path4 = f17222d;
                    path4.reset();
                    pathMeasure.getSegment(min + length, length, path4, true);
                    path2.addPath(path4);
                }
                path.set(path2);
            }
            e.b("applyTrimPathIfNeeded");
        }
    }

    public static void b(Path path, @Nullable t tVar) {
        if (tVar != null && !tVar.j()) {
            a(path, ((c) tVar.h()).o() / 100.0f, ((c) tVar.d()).o() / 100.0f, ((c) tVar.f()).o() / 360.0f);
        }
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    public static Path d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF.x;
            float f11 = pointF2.x;
            float f12 = pointF2.y;
            path.cubicTo(pointF3.x + f10, pointF.y + pointF3.y, f11 + pointF4.x, f12 + pointF4.y, f11, f12);
        }
        return path;
    }

    public static float e() {
        if (f17225g == -1.0f) {
            f17225g = Resources.getSystem().getDisplayMetrics().density;
        }
        return f17225g;
    }

    public static float f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static float g(Matrix matrix) {
        float[] fArr = f17223e;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f17224f;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot((double) (fArr[2] - fArr[0]), (double) (fArr[3] - fArr[1]));
    }

    public static boolean h(Matrix matrix) {
        float[] fArr = f17223e;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static int i(float f10, float f11, float f12, float f13) {
        int i10 = f10 != 0.0f ? (int) (((float) 527) * f10) : 17;
        if (f11 != 0.0f) {
            i10 = (int) (((float) (i10 * 31)) * f11);
        }
        if (f12 != 0.0f) {
            i10 = (int) (((float) (i10 * 31)) * f12);
        }
        return f13 != 0.0f ? (int) (((float) (i10 * 31)) * f13) : i10;
    }

    public static boolean j(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 < i13) {
            return false;
        }
        if (i10 > i13) {
            return true;
        }
        if (i11 < i14) {
            return false;
        }
        if (i11 > i14) {
            return true;
        }
        return i12 >= i15;
    }

    public static boolean k(Throwable th2) {
        return (th2 instanceof SocketException) || (th2 instanceof ClosedChannelException) || (th2 instanceof InterruptedIOException) || (th2 instanceof ProtocolException) || (th2 instanceof SSLException) || (th2 instanceof UnknownHostException) || (th2 instanceof UnknownServiceException);
    }

    public static Bitmap l(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, false);
        Bitmap createBitmap = Bitmap.createBitmap((int) rectF.right, (int) rectF.bottom, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        a aVar = new a();
        aVar.setAntiAlias(true);
        aVar.setColor(-16776961);
        canvas.drawPath(path, aVar);
        return createBitmap;
    }

    public static Bitmap m(Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static void n(Canvas canvas, RectF rectF, Paint paint) {
        o(canvas, rectF, paint, 31);
    }

    public static void o(Canvas canvas, RectF rectF, Paint paint, int i10) {
        e.a("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        e.b("Utils#saveLayer");
    }
}
