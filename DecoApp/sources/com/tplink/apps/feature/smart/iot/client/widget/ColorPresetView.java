package com.tplink.apps.feature.smart.iot.client.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.apps.feature.smart.iot.client.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\t¢\u0006\u0004\b#\u0010$J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\tR\u0014\u0010\u000f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\u0013\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018¨\u0006%"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/ColorPresetView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "onDraw", "", "isColorSelect", "setColorSelect", "", "getColor", "color", "setColor", "a", "I", "mOutRingRadius", "b", "mInCircleRadius", "c", "mColor", "d", "Z", "Landroid/graphics/Paint;", "e", "Landroid/graphics/Paint;", "mOutRingPaint", "f", "mInCirclePaint", "g", "mInCircleShadowPaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public final class ColorPresetView extends View {

    /* renamed from: a  reason: collision with root package name */
    private final int f40044a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40045b;

    /* renamed from: c  reason: collision with root package name */
    private int f40046c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public boolean f40047d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Paint f40048e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final Paint f40049f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final Paint f40050g;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPresetView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPresetView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPresetView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f40044a = a.b(context, 19.0f);
        this.f40045b = a.b(context, 15.0f);
        this.f40046c = -1;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(-14888730);
        paint.setAntiAlias(true);
        paint.setStrokeWidth((float) a.b(context, 1.0f));
        this.f40048e = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint2.setColor(this.f40046c);
        this.f40049f = paint2;
        Paint paint3 = new Paint();
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setAntiAlias(true);
        paint3.setColor(689775913);
        paint3.setStrokeWidth((float) a.b(context, 1.0f));
        this.f40050g = paint3;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c.h.ColorPresetView);
            f0.o(obtainStyledAttributes, "context.obtainStyledAttr…tyleable.ColorPresetView)");
            int color = obtainStyledAttributes.getColor(c.h.ColorPresetView_presetColor, -1);
            this.f40046c = color;
            paint2.setColor(color);
            obtainStyledAttributes.recycle();
        }
        g.g(this).g().f(new gm.a<Boolean>(this) {
            final /* synthetic */ ColorPresetView this$0;

            {
                this.this$0 = r1;
            }

            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.f40047d);
            }
        });
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ColorPresetView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final int getColor() {
        return this.f40046c;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        this.f40049f.setColor(this.f40046c);
        if (this.f40047d) {
            canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) this.f40044a, this.f40048e);
        }
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) this.f40045b, this.f40050g);
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) this.f40045b, this.f40049f);
    }

    public final void setColor(int i10) {
        this.f40046c = i10;
    }

    public final void setColorSelect(boolean z10) {
        this.f40047d = z10;
        invalidate();
    }
}
