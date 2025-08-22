package com.tplink.apps.feature.smart.iot.client.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.tplink.libtputility.platform.a;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010\t\u001a\u00020\u0006R\u0016\u0010\f\u001a\u00020\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/feature/smart/iot/client/widget/ColorPointView;", "Landroid/view/View;", "Landroid/graphics/Canvas;", "canvas", "Lkotlin/d1;", "onDraw", "", "color", "setColor", "getColor", "a", "I", "mColor", "b", "mOutRingColor", "c", "mStroke", "Landroid/graphics/Paint;", "d", "Landroid/graphics/Paint;", "mCirclePaint", "e", "mOutCirclePaint", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "iot-client_release"}, k = 1, mv = {1, 7, 1})
public final class ColorPointView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f40039a;

    /* renamed from: b  reason: collision with root package name */
    private final int f40040b;

    /* renamed from: c  reason: collision with root package name */
    private final int f40041c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Paint f40042d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Paint f40043e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPointView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPointView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ColorPointView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f40039a = -1;
        int parseColor = Color.parseColor("#1A000000");
        this.f40040b = parseColor;
        int b10 = a.b(context, 1.0f);
        this.f40041c = b10;
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(this.f40039a);
        this.f40042d = paint;
        Paint paint2 = new Paint();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        paint2.setColor(parseColor);
        paint2.setStrokeWidth((float) b10);
        this.f40043e = paint2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ColorPointView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final int getColor() {
        return this.f40039a;
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        int B = u.B(getWidth() / 2, getHeight() / 2);
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) (B - this.f40041c), this.f40043e);
        canvas.drawCircle((float) (getWidth() / 2), (float) (getHeight() / 2), (float) (B - this.f40041c), this.f40042d);
    }

    public final void setColor(int i10) {
        this.f40039a = i10;
        this.f40042d.setColor(i10);
        invalidate();
    }
}
