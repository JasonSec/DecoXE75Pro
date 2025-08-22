package com.tplink.design.button;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yb.b;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u00103\u001a\u000202\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104\u0012\b\b\u0002\u00106\u001a\u00020\n\u0012\b\b\u0002\u00107\u001a\u00020\n¢\u0006\u0004\b8\u00109J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006J%\u0010\r\u001a\u00020\u00042\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\f\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u001e\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0019R\u001b\u0010%\u001a\u00020 8BX\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010/\u001a\u00020&8\u0002X\u0004¢\u0006\u0006\n\u0004\b.\u0010(R\u0014\u00101\u001a\u00020*8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u0010,¨\u0006:"}, d2 = {"Lcom/tplink/design/button/TPGradientProgress;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "draw", "", "progress", "setProgress", "getProgress", "", "startColor", "endColor", "setGradientColor", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "a", "I", "getStartColor", "()I", "setStartColor", "(I)V", "b", "getEndColor", "setEndColor", "c", "F", "getRadius", "()F", "setRadius", "(F)V", "radius", "d", "Landroid/graphics/Paint;", "e", "Lkotlin/p;", "getProgressPaint", "()Landroid/graphics/Paint;", "progressPaint", "Landroid/graphics/Path;", "f", "Landroid/graphics/Path;", "mPath", "Landroid/graphics/RectF;", "g", "Landroid/graphics/RectF;", "mRectF", "h", "mPath2", "i", "mRectF2", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPGradientProgress extends View {
    @ColorInt

    /* renamed from: a  reason: collision with root package name */
    private int f46130a;
    @ColorInt

    /* renamed from: b  reason: collision with root package name */
    private int f46131b;

    /* renamed from: c  reason: collision with root package name */
    private float f46132c;

    /* renamed from: d  reason: collision with root package name */
    private float f46133d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f46134e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Path f46135f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final RectF f46136g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final Path f46137h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final RectF f46138i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPGradientProgress(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 0, 14, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPGradientProgress(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPGradientProgress(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TPGradientProgress(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        super(b.a(context, attributeSet, i10, i11), attributeSet, i10, i11);
        f0.p(context, "context");
        this.f46130a = -1;
        this.f46131b = -16777216;
        this.f46133d = 1.0f;
        this.f46134e = r.a(new TPGradientProgress$progressPaint$2(this));
        this.f46135f = new Path();
        this.f46136g = new RectF();
        this.f46137h = new Path();
        this.f46138i = new RectF();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TPGradientProgress(Context context, AttributeSet attributeSet, int i10, int i11, int i12, u uVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    private final Paint getProgressPaint() {
        return (Paint) this.f46134e.getValue();
    }

    public void draw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.draw(canvas);
        float width = ((float) getWidth()) * this.f46133d;
        this.f46135f.reset();
        RectF rectF = this.f46136g;
        rectF.left = 0.0f;
        rectF.right = (float) getWidth();
        RectF rectF2 = this.f46136g;
        rectF2.top = 0.0f;
        rectF2.bottom = (float) getHeight();
        Path path = this.f46135f;
        RectF rectF3 = this.f46136g;
        float f10 = this.f46132c;
        path.addRoundRect(rectF3, f10, f10, Path.Direction.CCW);
        this.f46137h.reset();
        RectF rectF4 = this.f46138i;
        rectF4.left = 0.0f;
        rectF4.right = width;
        rectF4.top = 0.0f;
        rectF4.bottom = (float) getHeight();
        this.f46137h.addRect(this.f46138i, Path.Direction.CCW);
        this.f46135f.op(this.f46137h, Path.Op.INTERSECT);
        canvas.drawPath(this.f46135f, getProgressPaint());
    }

    public final int getEndColor() {
        return this.f46131b;
    }

    public final float getProgress() {
        return this.f46133d;
    }

    public final float getRadius() {
        return this.f46132c;
    }

    public final int getStartColor() {
        return this.f46130a;
    }

    public final void setEndColor(int i10) {
        this.f46131b = i10;
    }

    public final void setGradientColor(@Nullable @ColorInt Integer num, @Nullable @ColorInt Integer num2) {
        if (num != null || num2 != null) {
            if (num != null) {
                this.f46130a = num.intValue();
            }
            if (num2 != null) {
                this.f46131b = num2.intValue();
            }
            getProgressPaint().setShader(new LinearGradient(0.0f, 0.0f, (float) getWidth(), 0.0f, this.f46130a, this.f46131b, Shader.TileMode.CLAMP));
            postInvalidate();
        }
    }

    public final void setProgress(float f10) {
        this.f46133d = f10;
        postInvalidate();
    }

    public final void setRadius(float f10) {
        this.f46132c = f10;
    }

    public final void setStartColor(int i10) {
        this.f46130a = i10;
    }
}
