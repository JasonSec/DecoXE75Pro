package com.tplink.apps.feature.security.homeshield.view;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.github.mikephil.charting.buffer.b;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.highlight.j;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;
import com.tplink.apps.design.chart.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J(\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002J(\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J \u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u000e\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011J \u0010\u0015\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\fH\u0014J%\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001b¨\u0006$"}, d2 = {"Lcom/tplink/apps/feature/security/homeshield/view/u;", "Lcom/tplink/apps/design/chart/a;", "Lcom/github/mikephil/charting/buffer/b;", "buffer", "Landroid/graphics/Canvas;", "c", "Lm2/a;", "dataSet", "", "isSingleColor", "Lkotlin/d1;", "r", "", "j", "t", "s", "u", "", "mRadius", "v", "index", "n", "", "Lcom/github/mikephil/charting/highlight/d;", "indices", "d", "(Landroid/graphics/Canvas;[Lcom/github/mikephil/charting/highlight/d;)V", "F", "Ll2/a;", "chart", "Lcom/github/mikephil/charting/animation/a;", "animator", "Lcom/github/mikephil/charting/utils/l;", "viewPortHandler", "<init>", "(Ll2/a;Lcom/github/mikephil/charting/animation/a;Lcom/github/mikephil/charting/utils/l;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class u extends a {

    /* renamed from: n  reason: collision with root package name */
    private float f39455n = 5.0f;

    public u(@Nullable l2.a aVar, @Nullable com.github.mikephil.charting.animation.a aVar2, @Nullable l lVar) {
        super(aVar, aVar2, lVar);
    }

    private final void r(b bVar, Canvas canvas, m2.a aVar, boolean z10) {
        b bVar2 = bVar;
        Canvas canvas2 = canvas;
        m2.a aVar2 = aVar;
        for (int i10 = 0; i10 < bVar.f(); i10 += 4) {
            int i11 = i10 + 2;
            if (this.f20800a.I(bVar2.f20383b[i11])) {
                if (this.f20800a.J(bVar2.f20383b[i10])) {
                    if (this.f20721h.e()) {
                        if (this.f39455n > 0.0f) {
                            RectF rectF = new RectF(bVar2.f20383b[i10], this.f20800a.j(), bVar2.f20383b[i11], this.f20800a.f());
                            float f10 = this.f39455n;
                            canvas2.drawRoundRect(rectF, f10, f10, this.f20724k);
                        } else {
                            float[] fArr = bVar2.f20383b;
                            canvas.drawRect(fArr[i10], fArr[i10 + 1], fArr[i11], fArr[i10 + 3], this.f20747c);
                        }
                    }
                    if (!z10) {
                        this.f20747c.setColor(aVar2.E0(i10 / 4));
                    }
                    if (aVar.u0() != null) {
                        o2.a u02 = aVar.u0();
                        Paint paint = this.f20747c;
                        float[] fArr2 = bVar2.f20383b;
                        float f11 = fArr2[i10];
                        paint.setShader(new LinearGradient(f11, fArr2[i10 + 3], f11, fArr2[i10 + 1], u02.b(), u02.a(), Shader.TileMode.MIRROR));
                    }
                    t(aVar2, bVar2, i10, canvas2);
                } else {
                    return;
                }
            }
        }
    }

    private final void s(Canvas canvas) {
        if (this.f39455n > 0.0f) {
            RectF rectF = this.f20722i;
            RectF rectF2 = new RectF(rectF.left, rectF.top, rectF.right, rectF.bottom + this.f39455n);
            canvas.save();
            canvas.clipRect(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom - this.f39455n);
            float f10 = this.f39455n;
            canvas.drawRoundRect(rectF2, f10, f10, this.f20748d);
            canvas.restore();
            return;
        }
        canvas.drawRect(this.f20722i, this.f20748d);
    }

    private final void t(m2.a aVar, b bVar, int i10, Canvas canvas) {
        if (aVar.P() != null) {
            Paint paint = this.f20747c;
            float[] fArr = bVar.f20383b;
            float f10 = fArr[i10];
            float f11 = fArr[i10 + 3];
            float f12 = fArr[i10 + 1];
            int i11 = i10 / 4;
            paint.setShader(new LinearGradient(f10, f11, f10, f12, aVar.l1(i11).b(), aVar.l1(i11).a(), Shader.TileMode.MIRROR));
        }
        if (this.f39455n <= 0.0f) {
            float[] fArr2 = bVar.f20383b;
            canvas.drawRect(fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i10 + 3], this.f20747c);
        } else if (aVar.b1()) {
            u(i10, bVar, canvas);
        } else {
            float[] fArr3 = bVar.f20383b;
            RectF rectF = new RectF(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3] + this.f39455n);
            canvas.save();
            canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom - this.f39455n);
            float f13 = this.f39455n;
            canvas.drawRoundRect(rectF, f13, f13, this.f20747c);
            canvas.restore();
        }
    }

    private final void u(int i10, b bVar, Canvas canvas) {
        float f10;
        float f11;
        float f12;
        float f13;
        RectF rectF;
        int i11 = i10 % 12;
        if (i11 == 8) {
            float[] fArr = bVar.f20383b;
            rectF = new RectF(fArr[i10], fArr[i10 + 1], fArr[i10 + 2], fArr[i10 + 3] + this.f39455n);
        } else {
            boolean z10 = false;
            if (i11 == 4) {
                float[] fArr2 = bVar.f20383b;
                if (fArr2[i10 + 5] == fArr2[i10 + 7]) {
                    z10 = true;
                }
                if (z10) {
                    float[] fArr3 = bVar.f20383b;
                    rectF = new RectF(fArr3[i10], fArr3[i10 + 1], fArr3[i10 + 2], fArr3[i10 + 3] + this.f39455n);
                } else {
                    f13 = fArr2[i10];
                    f12 = fArr2[i10 + 1];
                    f11 = fArr2[i10 + 2];
                    f10 = fArr2[i10 + 3];
                }
            } else {
                float[] fArr4 = bVar.f20383b;
                if (fArr4[i10 + 5] == fArr4[i10 + 7]) {
                    if (fArr4[i10 + 9] == fArr4[i10 + 11]) {
                        z10 = true;
                    }
                    if (z10) {
                        float[] fArr5 = bVar.f20383b;
                        rectF = new RectF(fArr5[i10], fArr5[i10 + 1], fArr5[i10 + 2], fArr5[i10 + 3] + this.f39455n);
                    }
                }
                f13 = fArr4[i10];
                f12 = fArr4[i10 + 1];
                f11 = fArr4[i10 + 2];
                f10 = fArr4[i10 + 3];
            }
            canvas.drawRect(f13, f12, f11, f10, this.f20747c);
            return;
        }
        canvas.save();
        canvas.clipRect(rectF.left, rectF.top, rectF.right, rectF.bottom - this.f39455n);
        float f14 = this.f39455n;
        canvas.drawRoundRect(rectF, f14, f14, this.f20747c);
        canvas.restore();
    }

    public void d(@NotNull Canvas canvas, @NotNull d[] dVarArr) {
        float f10;
        float f11;
        float f12;
        float f13;
        d[] dVarArr2 = dVarArr;
        Canvas canvas2 = canvas;
        f0.p(canvas, "c");
        f0.p(dVarArr2, "indices");
        com.github.mikephil.charting.data.a barData = this.f20721h.getBarData();
        for (d dVar : dVarArr2) {
            m2.a aVar = (m2.a) barData.k(dVar.d());
            if (aVar != null && aVar.i1()) {
                BarEntry barEntry = (BarEntry) aVar.n0(dVar.h(), dVar.j());
                if (l(barEntry, aVar)) {
                    i a10 = this.f20721h.a(aVar.U());
                    this.f20748d.setColor(aVar.d1());
                    this.f20748d.setAlpha(aVar.W0());
                    if (!(dVar.g() >= 0 && barEntry.L())) {
                        f13 = barEntry.d();
                        f12 = 0.0f;
                    } else if (this.f20721h.c()) {
                        f13 = barEntry.G();
                        f12 = -barEntry.E();
                    } else {
                        j jVar = barEntry.H()[dVar.g()];
                        f11 = jVar.f20654a;
                        f10 = jVar.f20655b;
                        o(barEntry.o(), f11, f10, barData.Q() / 2.0f, a10);
                        p(dVar, this.f20722i);
                        s(canvas);
                    }
                    f10 = f12;
                    f11 = f13;
                    o(barEntry.o(), f11, f10, barData.Q() / 2.0f, a10);
                    p(dVar, this.f20722i);
                    s(canvas);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void n(@NotNull Canvas canvas, @NotNull m2.a aVar, int i10) {
        f0.p(canvas, "c");
        f0.p(aVar, "dataSet");
        i a10 = this.f20721h.a(aVar.U());
        this.f20724k.setColor(aVar.I0());
        float h10 = this.f20746b.h();
        float i11 = this.f20746b.i();
        b bVar = this.f20723j[i10];
        bVar.e(h10, i11);
        bVar.j(i10);
        bVar.i(this.f20721h.getBarData().Q());
        bVar.k(this.f20721h.d(aVar.U()));
        bVar.a(aVar);
        a10.o(bVar.f20383b);
        boolean z10 = true;
        if (aVar.I().size() != 1) {
            z10 = false;
        }
        if (z10) {
            this.f20747c.setColor(aVar.getColor());
        }
        this.f20747c.setShader((Shader) null);
        f0.o(bVar, "buffer");
        r(bVar, canvas, aVar, z10);
    }

    public final void v(float f10) {
        this.f39455n = f10;
    }
}
