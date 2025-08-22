package com.tplink.lib.networktoolsbox.common.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.lib.networktoolsbox.c;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010)\u001a\u00020\u001d\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\b\b\u0002\u0010,\u001a\u00020\u0006¢\u0006\u0004\b-\u0010.J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u0016\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0018\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0010R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006/"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/widget/ArcView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "onDraw", "", "color", "endColor", "a", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "fraction", "b", "I", "mWidth", "mHeight", "c", "mArcHeight", "d", "mBgColorStart", "e", "mBgColorEnd", "Landroid/graphics/Paint;", "f", "Landroid/graphics/Paint;", "mPaint", "Landroid/content/Context;", "g", "Landroid/content/Context;", "mContext", "", "h", "[F", "leftPos", "", "i", "[I", "leftColors", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class ArcView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f54226a;

    /* renamed from: b  reason: collision with root package name */
    private int f54227b;

    /* renamed from: c  reason: collision with root package name */
    private final int f54228c;

    /* renamed from: d  reason: collision with root package name */
    private int f54229d;

    /* renamed from: e  reason: collision with root package name */
    private int f54230e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Paint f54231f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Context f54232g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final float[] f54233h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final int[] f54234i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ArcView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f54233h = new float[]{0.0f, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f};
        int i11 = c.f.tools_arc_left_1;
        this.f54234i = new int[]{i11, c.f.tools_arc_left_2, c.f.tools_arc_left_3, c.f.tools_arc_left_4, c.f.tools_arc_left_5, c.f.tools_arc_left_6};
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.t.toolsArcView);
        f0.o(obtainStyledAttributes, "context.obtainStyledAttr…R.styleable.toolsArcView)");
        this.f54228c = obtainStyledAttributes.getDimensionPixelSize(c.t.toolsArcView_tools_arcHeight, 0);
        this.f54229d = obtainStyledAttributes.getColor(c.t.toolsArcView_tools_bgColorStart, getResources().getColor(i11));
        this.f54230e = obtainStyledAttributes.getColor(c.t.toolsArcView_tools_bgColorEnd, getResources().getColor(c.f.tools_arc_right_1));
        this.f54232g = context;
        this.f54231f = new Paint();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ArcView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void a(int i10, int i11) {
        this.f54229d = i10;
        this.f54230e = i11;
        invalidate();
    }

    public final void b(float f10) {
        ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        int i10 = c.f.tools_arc_left_2;
        int i11 = c.f.tools_arc_left_5;
        Object evaluate = argbEvaluator.evaluate(Math.abs(f10), Integer.valueOf(getResources().getColor(i10)), Integer.valueOf(getResources().getColor(i11)));
        f0.n(evaluate, "null cannot be cast to non-null type kotlin.Int");
        this.f54229d = ((Integer) evaluate).intValue();
        Object evaluate2 = argbEvaluator.evaluate(Math.abs(f10), Integer.valueOf(getResources().getColor(c.f.tools_arc_right_2)), Integer.valueOf(getResources().getColor(i11)));
        f0.n(evaluate2, "null cannot be cast to non-null type kotlin.Int");
        this.f54230e = ((Integer) evaluate2).intValue();
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        int[] iArr = {this.f54229d, this.f54230e};
        this.f54231f.setStyle(Paint.Style.FILL);
        this.f54231f.setShader(new LinearGradient(0.0f, 0.0f, (float) this.f54226a, 0.0f, iArr, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(new Rect(0, 0, this.f54226a, this.f54227b - this.f54228c), this.f54231f);
        int i10 = this.f54227b - this.f54228c;
        Path path = new Path();
        float f10 = (float) i10;
        path.moveTo(0.0f, f10);
        path.quadTo(((float) getWidth()) / 2.0f, (float) this.f54227b, (float) getWidth(), f10);
        path.close();
        canvas.drawPath(path, this.f54231f);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        int mode = View.MeasureSpec.getMode(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode == 1073741824) {
            this.f54226a = size;
        }
        if (mode2 == 1073741824) {
            this.f54227b = size2;
        }
        setMeasuredDimension(this.f54226a, this.f54227b);
    }
}
