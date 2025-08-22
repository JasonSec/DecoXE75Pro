package com.tplink.libtpinappmessaging.view.banner.indicator;

import android.content.Context;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpinappmessaging.view.banner.config.IndicatorConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0010B1\b\u0007\u0012\b\u0010*\u001a\u0004\u0018\u00010)\u0012\u0006\u0010+\u001a\u00020\u0013\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,\u0012\b\b\u0002\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J\b\u0010\u0003\u001a\u00020\u0001H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J \u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\"\u0010\u001b\u001a\u00020\u00048\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\"\u001a\u00020\u001c8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010(\u001a\u00020\f8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u00061"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator;", "Landroid/view/View;", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/a;", "getIndicatorView", "Lcom/tplink/libtpinappmessaging/view/banner/config/IndicatorConfig;", "getIndicatorConfig", "", "count", "currentPosition", "Lkotlin/d1;", "d", "position", "", "positionOffset", "positionOffsetPixels", "b", "a", "state", "c", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;", "indicatorListener", "Lcom/tplink/libtpinappmessaging/view/banner/config/IndicatorConfig;", "getConfig", "()Lcom/tplink/libtpinappmessaging/view/banner/config/IndicatorConfig;", "setConfig", "(Lcom/tplink/libtpinappmessaging/view/banner/config/IndicatorConfig;)V", "config", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "getMPaint", "()Landroid/graphics/Paint;", "setMPaint", "(Landroid/graphics/Paint;)V", "mPaint", "F", "getOffset", "()F", "setOffset", "(F)V", "offset", "Landroid/content/Context;", "context", "listener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;Landroid/util/AttributeSet;I)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public class BaseIndicator extends View implements a {

    /* renamed from: a  reason: collision with root package name */
    private a f55865a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private IndicatorConfig f55866b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private Paint f55867c;

    /* renamed from: d  reason: collision with root package name */
    private float f55868d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public Map<Integer, View> f55869e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0004H&¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;", "", "Landroid/view/View;", "view", "Lkotlin/d1;", "b", "c", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
    public interface a {
        void b(@NotNull View view);

        void c();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseIndicator(@Nullable Context context, @NotNull a aVar) {
        this(context, aVar, (AttributeSet) null, 0, 12, (u) null);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseIndicator(@Nullable Context context, @NotNull a aVar, @Nullable AttributeSet attributeSet) {
        this(context, aVar, attributeSet, 0, 8, (u) null);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BaseIndicator(@Nullable Context context, @NotNull a aVar, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55869e = new LinkedHashMap();
        this.f55866b = new IndicatorConfig();
        Paint paint = new Paint();
        this.f55867c = paint;
        paint.setAntiAlias(true);
        this.f55867c.setColor(this.f55866b.g());
        this.f55865a = aVar;
        if (aVar == null) {
            f0.S("indicatorListener");
            aVar = null;
        }
        aVar.b(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BaseIndicator(Context context, a aVar, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, aVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    public void a(int i10) {
        this.f55866b.n(i10);
        a aVar = this.f55865a;
        if (aVar == null) {
            f0.S("indicatorListener");
            aVar = null;
        }
        aVar.c();
        invalidate();
    }

    public void b(int i10, float f10, int i11) {
        this.f55868d = f10;
        invalidate();
    }

    public void c(int i10) {
    }

    public void d(int i10, int i11) {
        this.f55866b.q(i10);
        this.f55866b.n(i11);
        requestLayout();
    }

    public void e() {
        this.f55869e.clear();
    }

    @Nullable
    public View f(int i10) {
        Map<Integer, View> map = this.f55869e;
        View view = map.get(Integer.valueOf(i10));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i10);
        if (findViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i10), findViewById);
        return findViewById;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final IndicatorConfig getConfig() {
        return this.f55866b;
    }

    @NotNull
    public IndicatorConfig getIndicatorConfig() {
        return this.f55866b;
    }

    @NotNull
    public View getIndicatorView() {
        int i10;
        if (this.f55866b.l()) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            int b10 = this.f55866b.b();
            if (b10 == 0) {
                i10 = 8388691;
            } else if (b10 != 1) {
                if (b10 == 2) {
                    i10 = 8388693;
                }
                layoutParams.leftMargin = this.f55866b.f().f55861a;
                layoutParams.rightMargin = this.f55866b.f().f55863c;
                layoutParams.topMargin = this.f55866b.f().f55862b;
                layoutParams.bottomMargin = this.f55866b.f().f55864d;
                setLayoutParams(layoutParams);
            } else {
                i10 = 81;
            }
            layoutParams.gravity = i10;
            layoutParams.leftMargin = this.f55866b.f().f55861a;
            layoutParams.rightMargin = this.f55866b.f().f55863c;
            layoutParams.topMargin = this.f55866b.f().f55862b;
            layoutParams.bottomMargin = this.f55866b.f().f55864d;
            setLayoutParams(layoutParams);
        }
        return this;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Paint getMPaint() {
        return this.f55867c;
    }

    /* access modifiers changed from: protected */
    public final float getOffset() {
        return this.f55868d;
    }

    /* access modifiers changed from: protected */
    public final void setConfig(@NotNull IndicatorConfig indicatorConfig) {
        f0.p(indicatorConfig, "<set-?>");
        this.f55866b = indicatorConfig;
    }

    /* access modifiers changed from: protected */
    public final void setMPaint(@NotNull Paint paint) {
        f0.p(paint, "<set-?>");
        this.f55867c = paint;
    }

    /* access modifiers changed from: protected */
    public final void setOffset(float f10) {
        this.f55868d = f10;
    }
}
