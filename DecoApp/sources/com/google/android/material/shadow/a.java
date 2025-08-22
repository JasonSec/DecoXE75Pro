package com.google.android.material.shadow;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.graphics.q1;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a {

    /* renamed from: i  reason: collision with root package name */
    private static final int f24651i = 68;

    /* renamed from: j  reason: collision with root package name */
    private static final int f24652j = 20;

    /* renamed from: k  reason: collision with root package name */
    private static final int f24653k = 0;

    /* renamed from: l  reason: collision with root package name */
    private static final int[] f24654l = new int[3];

    /* renamed from: m  reason: collision with root package name */
    private static final float[] f24655m = {0.0f, 0.5f, 1.0f};

    /* renamed from: n  reason: collision with root package name */
    private static final int[] f24656n = new int[4];

    /* renamed from: o  reason: collision with root package name */
    private static final float[] f24657o = {0.0f, 0.0f, 0.5f, 1.0f};
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Paint f24658a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Paint f24659b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f24660c;

    /* renamed from: d  reason: collision with root package name */
    private int f24661d;

    /* renamed from: e  reason: collision with root package name */
    private int f24662e;

    /* renamed from: f  reason: collision with root package name */
    private int f24663f;

    /* renamed from: g  reason: collision with root package name */
    private final Path f24664g;

    /* renamed from: h  reason: collision with root package name */
    private final Paint f24665h;

    public a() {
        this(-16777216);
    }

    public a(int i10) {
        this.f24664g = new Path();
        Paint paint = new Paint();
        this.f24665h = paint;
        this.f24658a = new Paint();
        e(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f24659b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f24660c = new Paint(paint2);
    }

    public void a(@NonNull Canvas canvas, @Nullable Matrix matrix, @NonNull RectF rectF, int i10, float f10, float f11) {
        Canvas canvas2 = canvas;
        RectF rectF2 = rectF;
        int i11 = i10;
        float f12 = f11;
        boolean z10 = f12 < 0.0f;
        Path path = this.f24664g;
        if (z10) {
            int[] iArr = f24656n;
            iArr[0] = 0;
            iArr[1] = this.f24663f;
            iArr[2] = this.f24662e;
            iArr[3] = this.f24661d;
            float f13 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF2, f10, f12);
            path.close();
            float f14 = (float) (-i11);
            rectF2.inset(f14, f14);
            int[] iArr2 = f24656n;
            iArr2[0] = 0;
            iArr2[1] = this.f24661d;
            iArr2[2] = this.f24662e;
            iArr2[3] = this.f24663f;
        }
        float width = rectF.width() / 2.0f;
        if (width > 0.0f) {
            float f15 = 1.0f - (((float) i11) / width);
            float[] fArr = f24657o;
            fArr[1] = f15;
            fArr[2] = ((1.0f - f15) / 2.0f) + f15;
            this.f24659b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), width, f24656n, fArr, Shader.TileMode.CLAMP));
            canvas.save();
            canvas.concat(matrix);
            canvas2.scale(1.0f, rectF.height() / rectF.width());
            if (!z10) {
                canvas2.clipPath(path, Region.Op.DIFFERENCE);
                canvas2.drawPath(path, this.f24665h);
            }
            canvas.drawArc(rectF, f10, f11, true, this.f24659b);
            canvas.restore();
        }
    }

    public void b(@NonNull Canvas canvas, @Nullable Matrix matrix, @NonNull RectF rectF, int i10) {
        rectF.bottom += (float) i10;
        rectF.offset(0.0f, (float) (-i10));
        int[] iArr = f24654l;
        iArr[0] = this.f24663f;
        iArr[1] = this.f24662e;
        iArr[2] = this.f24661d;
        Paint paint = this.f24660c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f24655m, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f24660c);
        canvas.restore();
    }

    public void c(@NonNull Canvas canvas, @Nullable Matrix matrix, @NonNull RectF rectF, int i10, float f10, float f11, @NonNull float[] fArr) {
        if (f11 > 0.0f) {
            f10 += f11;
            f11 = -f11;
        }
        a(canvas, matrix, rectF, i10, f10, f11);
        Path path = this.f24664g;
        path.rewind();
        path.moveTo(fArr[0], fArr[1]);
        path.arcTo(rectF, f10, f11);
        path.close();
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        canvas.drawPath(path, this.f24665h);
        canvas.drawPath(path, this.f24658a);
        canvas.restore();
    }

    @NonNull
    public Paint d() {
        return this.f24658a;
    }

    public void e(int i10) {
        this.f24661d = q1.B(i10, 68);
        this.f24662e = q1.B(i10, 20);
        this.f24663f = q1.B(i10, 0);
        this.f24658a.setColor(this.f24661d);
    }
}
