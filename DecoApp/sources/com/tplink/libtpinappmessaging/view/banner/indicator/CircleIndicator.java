package com.tplink.libtpinappmessaging.view.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.libtpinappmessaging.view.banner.indicator.BaseIndicator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0014J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0014R\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u000e\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/indicator/CircleIndicator;", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator;", "", "widthMeasureSpec", "heightMeasureSpec", "Lkotlin/d1;", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "f", "I", "mNormalRadius", "g", "mSelectedRadius", "h", "maxRadius", "Landroid/content/Context;", "context", "Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;", "listener", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Lcom/tplink/libtpinappmessaging/view/banner/indicator/BaseIndicator$a;Landroid/util/AttributeSet;I)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class CircleIndicator extends BaseIndicator {

    /* renamed from: f  reason: collision with root package name */
    private int f55870f;

    /* renamed from: g  reason: collision with root package name */
    private int f55871g;

    /* renamed from: h  reason: collision with root package name */
    private int f55872h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public Map<Integer, View> f55873i;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleIndicator(@Nullable Context context, @NotNull BaseIndicator.a aVar) {
        this(context, aVar, (AttributeSet) null, 0, 12, (u) null);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleIndicator(@Nullable Context context, @NotNull BaseIndicator.a aVar, @Nullable AttributeSet attributeSet) {
        this(context, aVar, attributeSet, 0, 8, (u) null);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleIndicator(@Nullable Context context, @NotNull BaseIndicator.a aVar, @Nullable AttributeSet attributeSet, int i10) {
        super(context, aVar, attributeSet, i10);
        f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f55873i = new LinkedHashMap();
        this.f55870f = getConfig().h() / 2;
        this.f55871g = getConfig().k() / 2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CircleIndicator(Context context, BaseIndicator.a aVar, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, aVar, (i11 & 4) != 0 ? null : attributeSet, (i11 & 8) != 0 ? 0 : i10);
    }

    public void e() {
        this.f55873i.clear();
    }

    @Nullable
    public View f(int i10) {
        Map<Integer, View> map = this.f55873i;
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
    public void onDraw(@NotNull Canvas canvas) {
        f0.p(canvas, "canvas");
        super.onDraw(canvas);
        int d10 = getConfig().d();
        if (d10 > 1) {
            float f10 = 0.0f;
            int i10 = 0;
            while (i10 < d10) {
                getMPaint().setColor(getConfig().a() == i10 ? getConfig().j() : getConfig().g());
                int k10 = getConfig().a() == i10 ? getConfig().k() : getConfig().h();
                float f11 = (float) (getConfig().a() == i10 ? this.f55871g : this.f55870f);
                canvas.drawCircle(f10 + f11, (float) this.f55872h, f11, getMPaint());
                f10 += (float) (k10 + getConfig().e());
                i10++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int d10 = getConfig().d();
        if (d10 > 1) {
            this.f55870f = getConfig().h() / 2;
            int k10 = getConfig().k() / 2;
            this.f55871g = k10;
            this.f55872h = u.u(k10, this.f55870f);
            int i12 = d10 - 1;
            setMeasuredDimension((getConfig().e() * i12) + getConfig().k() + (getConfig().h() * i12), u.u(getConfig().h(), getConfig().k()));
        }
    }
}
