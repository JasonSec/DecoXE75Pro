package com.tplink.libtpinappmessaging.view.banner;

import android.content.Context;
import android.content.res.Configuration;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import bd.e;
import com.tplink.libtpinappmessaging.accessibility.IACAccessibilityUtilsKt;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.BannerMaterial;
import com.tplink.libtpinappmessaging.view.banner.adapter.MyBannerAdapter;
import com.tplink.libtpinappmessaging.view.banner.indicator.CircleIndicator;
import gd.a;
import gd.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u00102\u001a\u000201\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000103\u0012\b\b\u0002\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0014J0\u0010\u0012\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0014J\u0010\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0014J%\u0010\u001a\u001a\u00020\u00042\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\bH\u0016J\u0010\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u001fR\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010)\u001a\u00020&8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b'\u0010(R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00168\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u00100¨\u00068"}, d2 = {"Lcom/tplink/libtpinappmessaging/view/banner/BannerView;", "Landroid/widget/FrameLayout;", "Lgd/b;", "Lcom/tplink/libtpinappmessaging/cloud/nbu/bean/iam/BannerMaterial;", "Lkotlin/d1;", "e", "i", "h", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "", "changed", "left", "top", "right", "bottom", "onLayout", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "", "dataList", "", "loopDuration", "j", "(Ljava/util/List;Ljava/lang/Long;)V", "data", "position", "g", "Lgd/a;", "bannerListener", "setBannerListener", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "a", "Lcom/tplink/libtpinappmessaging/view/banner/adapter/MyBannerAdapter;", "bannerAdapter", "Lbd/e;", "b", "Lbd/e;", "binding", "c", "Ljava/util/List;", "mDataList", "d", "Ljava/lang/Long;", "mLoopDuration", "Lgd/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libtpinappmessaging_release"}, k = 1, mv = {1, 6, 0})
public final class BannerView extends FrameLayout implements b<BannerMaterial> {

    /* renamed from: g  reason: collision with root package name */
    private static c f55830g;

    /* renamed from: a  reason: collision with root package name */
    private MyBannerAdapter f55831a;

    /* renamed from: b  reason: collision with root package name */
    private e f55832b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<? extends BannerMaterial> f55833c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Long f55834d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private a f55835e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public Map<Integer, View> f55836f;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BannerView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (u) null);
        f0.p(context, "context");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        f0.p(context, "context");
        this.f55836f = new LinkedHashMap();
        e();
        i();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BannerView(Context context, AttributeSet attributeSet, int i10, int i11, u uVar) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    private final void e() {
        e d10 = e.d(LayoutInflater.from(getContext()), this, true);
        f0.o(d10, "inflate(LayoutInflater.from(context), this, true)");
        this.f55832b = d10;
        if (d10 == null) {
            f0.S("binding");
            d10 = null;
        }
        d10.f53622c.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: private */
    public static final void f(BannerView bannerView, View view) {
        if (f55830g == null) {
            f55830g = new c();
        }
        if (!f55830g.b(d.b("com/tplink/libtpinappmessaging/view/banner/BannerView", "initView$lambda-0", new Object[]{view}))) {
            f0.p(bannerView, "this$0");
            MyBannerAdapter myBannerAdapter = bannerView.f55831a;
            e eVar = null;
            if (myBannerAdapter == null) {
                f0.S("bannerAdapter");
                myBannerAdapter = null;
            }
            e eVar2 = bannerView.f55832b;
            if (eVar2 == null) {
                f0.S("binding");
            } else {
                eVar = eVar2;
            }
            int h10 = myBannerAdapter.h(eVar.f53623d.getCurrentItem());
            a aVar = bannerView.f55835e;
            if (aVar != null) {
                aVar.b(h10);
            }
        }
    }

    private final void h() {
        List<? extends BannerMaterial> list = this.f55833c;
        if (list != null) {
            MyBannerAdapter myBannerAdapter = this.f55831a;
            e eVar = null;
            if (myBannerAdapter == null) {
                f0.S("bannerAdapter");
                myBannerAdapter = null;
            }
            e eVar2 = this.f55832b;
            if (eVar2 == null) {
                f0.S("binding");
                eVar2 = null;
            }
            int h10 = myBannerAdapter.h(eVar2.f53623d.getCurrentItem()) + 1;
            j(list, this.f55834d);
            e eVar3 = this.f55832b;
            if (eVar3 == null) {
                f0.S("binding");
                eVar3 = null;
            }
            eVar3.f53623d.T(h10, false);
            e eVar4 = this.f55832b;
            if (eVar4 == null) {
                f0.S("binding");
            } else {
                eVar = eVar4;
            }
            eVar.f53623d.d0();
        }
    }

    private final void i() {
        e eVar = this.f55832b;
        if (eVar == null) {
            f0.S("binding");
            eVar = null;
        }
        FrameLayout frameLayout = eVar.f53622c;
        f0.o(frameLayout, "binding.layoutDelete");
        com.tplink.libtpinappmessaging.accessibility.b d10 = IACAccessibilityUtilsKt.d(frameLayout);
        String name = Button.class.getName();
        f0.o(name, "Button::class.java.name");
        d10.n(name).r(new BannerView$setUpAccessibility$1(this));
    }

    public void c() {
        this.f55836f.clear();
    }

    @Nullable
    public View d(int i10) {
        Map<Integer, View> map = this.f55836f;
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

    /* renamed from: g */
    public void a(@NotNull BannerMaterial bannerMaterial, int i10) {
        f0.p(bannerMaterial, "data");
        a aVar = this.f55835e;
        if (aVar != null) {
            aVar.a(bannerMaterial, i10);
        }
    }

    public final void j(@NotNull List<? extends BannerMaterial> list, @Nullable Long l10) {
        f0.p(list, "dataList");
        e eVar = this.f55832b;
        MyBannerAdapter myBannerAdapter = null;
        if (eVar == null) {
            f0.S("binding");
            eVar = null;
        }
        Banner banner = eVar.f53623d;
        Context context = banner.getContext();
        f0.o(context, "context");
        MyBannerAdapter myBannerAdapter2 = new MyBannerAdapter(context, list);
        this.f55831a = myBannerAdapter2;
        this.f55833c = list;
        this.f55834d = l10;
        myBannerAdapter2.m(this);
        MyBannerAdapter myBannerAdapter3 = this.f55831a;
        if (myBannerAdapter3 == null) {
            f0.S("bannerAdapter");
        } else {
            myBannerAdapter = myBannerAdapter3;
        }
        banner.I(myBannerAdapter);
        Context context2 = banner.getContext();
        f0.o(context2, "context");
        banner.B(!IACAccessibilityUtilsKt.i(context2));
        banner.m0(l10 != null ? l10.longValue() : 3000);
        Context context3 = banner.getContext();
        f0.o(banner, "this");
        CircleIndicator circleIndicator = new CircleIndicator(context3, banner, (AttributeSet) null, 0, 12, (u) null);
        List<? extends BannerMaterial> list2 = this.f55833c;
        if (list2 != null) {
            if (list2.size() <= 1) {
                circleIndicator.setImportantForAccessibility(2);
            } else {
                circleIndicator.setImportantForAccessibility(1);
                IACAccessibilityUtilsKt.d(circleIndicator).s().r(new BannerView$showBanner$1$1$1(banner, list));
            }
        }
        banner.V(circleIndicator);
    }

    /* access modifiers changed from: protected */
    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        h();
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        e eVar = this.f55832b;
        if (eVar == null) {
            f0.S("binding");
            eVar = null;
        }
        eVar.f53623d.getLayoutParams().height = getMeasuredHeight();
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int size = View.MeasureSpec.getSize(i10);
        setMeasuredDimension(size, (int) (((((double) size) * 1.0d) / ((double) 1040)) * ((double) 330)));
    }

    public final void setBannerListener(@Nullable a aVar) {
        this.f55835e = aVar;
    }
}
