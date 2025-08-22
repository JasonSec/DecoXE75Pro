package com.google.android.material.circularreveal;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.circularreveal.b;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public class CircularRevealHelper {

    /* renamed from: k  reason: collision with root package name */
    private static final boolean f23256k = false;

    /* renamed from: l  reason: collision with root package name */
    public static final int f23257l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f23258m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f23259n = 2;

    /* renamed from: o  reason: collision with root package name */
    public static final int f23260o = 2;

    /* renamed from: a  reason: collision with root package name */
    private final a f23261a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final View f23262b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Path f23263c = new Path();
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Paint f23264d = new Paint(7);
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Paint f23265e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private b.e f23266f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Drawable f23267g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f23268h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f23269i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f23270j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Strategy {
    }

    public interface a {
        void c(Canvas canvas);

        boolean d();
    }

    public CircularRevealHelper(a aVar) {
        this.f23261a = aVar;
        View view = (View) aVar;
        this.f23262b = view;
        view.setWillNotDraw(false);
        Paint paint = new Paint(1);
        this.f23265e = paint;
        paint.setColor(0);
    }

    private void d(@NonNull Canvas canvas, int i10, float f10) {
        this.f23268h.setColor(i10);
        this.f23268h.setStrokeWidth(f10);
        b.e eVar = this.f23266f;
        canvas.drawCircle(eVar.f23279a, eVar.f23280b, eVar.f23281c - (f10 / 2.0f), this.f23268h);
    }

    private void e(@NonNull Canvas canvas) {
        this.f23261a.c(canvas);
        if (r()) {
            b.e eVar = this.f23266f;
            canvas.drawCircle(eVar.f23279a, eVar.f23280b, eVar.f23281c, this.f23265e);
        }
        if (p()) {
            d(canvas, -16777216, 10.0f);
            d(canvas, v.a.f16446c, 5.0f);
        }
        f(canvas);
    }

    private void f(@NonNull Canvas canvas) {
        if (q()) {
            Rect bounds = this.f23267g.getBounds();
            float width = this.f23266f.f23279a - (((float) bounds.width()) / 2.0f);
            float height = this.f23266f.f23280b - (((float) bounds.height()) / 2.0f);
            canvas.translate(width, height);
            this.f23267g.draw(canvas);
            canvas.translate(-width, -height);
        }
    }

    private float i(@NonNull b.e eVar) {
        return b3.a.b(eVar.f23279a, eVar.f23280b, 0.0f, 0.0f, (float) this.f23262b.getWidth(), (float) this.f23262b.getHeight());
    }

    private void k() {
        if (f23260o == 1) {
            this.f23263c.rewind();
            b.e eVar = this.f23266f;
            if (eVar != null) {
                this.f23263c.addCircle(eVar.f23279a, eVar.f23280b, eVar.f23281c, Path.Direction.CW);
            }
        }
        this.f23262b.invalidate();
    }

    private boolean p() {
        b.e eVar = this.f23266f;
        boolean z10 = eVar == null || eVar.a();
        return f23260o == 0 ? !z10 && this.f23270j : !z10;
    }

    private boolean q() {
        return (this.f23269i || this.f23267g == null || this.f23266f == null) ? false : true;
    }

    private boolean r() {
        return !this.f23269i && Color.alpha(this.f23265e.getColor()) != 0;
    }

    public void a() {
        if (f23260o == 0) {
            this.f23269i = true;
            this.f23270j = false;
            this.f23262b.buildDrawingCache();
            Bitmap drawingCache = this.f23262b.getDrawingCache();
            if (!(drawingCache != null || this.f23262b.getWidth() == 0 || this.f23262b.getHeight() == 0)) {
                drawingCache = Bitmap.createBitmap(this.f23262b.getWidth(), this.f23262b.getHeight(), Bitmap.Config.ARGB_8888);
                this.f23262b.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                Paint paint = this.f23264d;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                paint.setShader(new BitmapShader(drawingCache, tileMode, tileMode));
            }
            this.f23269i = false;
            this.f23270j = true;
        }
    }

    public void b() {
        if (f23260o == 0) {
            this.f23270j = false;
            this.f23262b.destroyDrawingCache();
            this.f23264d.setShader((Shader) null);
            this.f23262b.invalidate();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x008b, code lost:
        if (r() != false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0019, code lost:
        if (r() != false) goto L_0x008d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void c(@androidx.annotation.NonNull android.graphics.Canvas r9) {
        /*
            r8 = this;
            boolean r0 = r8.p()
            if (r0 == 0) goto L_0x0082
            int r0 = f23260o
            if (r0 == 0) goto L_0x0061
            r1 = 1
            if (r0 == r1) goto L_0x0033
            r1 = 2
            if (r0 != r1) goto L_0x001c
            com.google.android.material.circularreveal.CircularRevealHelper$a r0 = r8.f23261a
            r0.c(r9)
            boolean r0 = r8.r()
            if (r0 == 0) goto L_0x00a3
            goto L_0x008d
        L_0x001c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unsupported strategy "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r9.<init>(r0)
            throw r9
        L_0x0033:
            int r0 = r9.save()
            android.graphics.Path r1 = r8.f23263c
            r9.clipPath(r1)
            com.google.android.material.circularreveal.CircularRevealHelper$a r1 = r8.f23261a
            r1.c(r9)
            boolean r1 = r8.r()
            if (r1 == 0) goto L_0x005d
            r3 = 0
            r4 = 0
            android.view.View r1 = r8.f23262b
            int r1 = r1.getWidth()
            float r5 = (float) r1
            android.view.View r1 = r8.f23262b
            int r1 = r1.getHeight()
            float r6 = (float) r1
            android.graphics.Paint r7 = r8.f23265e
            r2 = r9
            r2.drawRect(r3, r4, r5, r6, r7)
        L_0x005d:
            r9.restoreToCount(r0)
            goto L_0x00a3
        L_0x0061:
            com.google.android.material.circularreveal.b$e r0 = r8.f23266f
            float r1 = r0.f23279a
            float r2 = r0.f23280b
            float r0 = r0.f23281c
            android.graphics.Paint r3 = r8.f23264d
            r9.drawCircle(r1, r2, r0, r3)
            boolean r0 = r8.r()
            if (r0 == 0) goto L_0x00a3
            com.google.android.material.circularreveal.b$e r0 = r8.f23266f
            float r1 = r0.f23279a
            float r2 = r0.f23280b
            float r0 = r0.f23281c
            android.graphics.Paint r3 = r8.f23265e
            r9.drawCircle(r1, r2, r0, r3)
            goto L_0x00a3
        L_0x0082:
            com.google.android.material.circularreveal.CircularRevealHelper$a r0 = r8.f23261a
            r0.c(r9)
            boolean r0 = r8.r()
            if (r0 == 0) goto L_0x00a3
        L_0x008d:
            r2 = 0
            r3 = 0
            android.view.View r0 = r8.f23262b
            int r0 = r0.getWidth()
            float r4 = (float) r0
            android.view.View r0 = r8.f23262b
            int r0 = r0.getHeight()
            float r5 = (float) r0
            android.graphics.Paint r6 = r8.f23265e
            r1 = r9
            r1.drawRect(r2, r3, r4, r5, r6)
        L_0x00a3:
            r8.f(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.circularreveal.CircularRevealHelper.c(android.graphics.Canvas):void");
    }

    @Nullable
    public Drawable g() {
        return this.f23267g;
    }

    @ColorInt
    public int h() {
        return this.f23265e.getColor();
    }

    @Nullable
    public b.e j() {
        b.e eVar = this.f23266f;
        if (eVar == null) {
            return null;
        }
        b.e eVar2 = new b.e(eVar);
        if (eVar2.a()) {
            eVar2.f23281c = i(eVar2);
        }
        return eVar2;
    }

    public boolean l() {
        return this.f23261a.d() && !p();
    }

    public void m(@Nullable Drawable drawable) {
        this.f23267g = drawable;
        this.f23262b.invalidate();
    }

    public void n(@ColorInt int i10) {
        this.f23265e.setColor(i10);
        this.f23262b.invalidate();
    }

    public void o(@Nullable b.e eVar) {
        if (eVar == null) {
            this.f23266f = null;
        } else {
            b.e eVar2 = this.f23266f;
            if (eVar2 == null) {
                this.f23266f = new b.e(eVar);
            } else {
                eVar2.c(eVar);
            }
            if (b3.a.e(eVar.f23281c, i(eVar), 1.0E-4f)) {
                this.f23266f.f23281c = Float.MAX_VALUE;
            }
        }
        k();
    }
}
