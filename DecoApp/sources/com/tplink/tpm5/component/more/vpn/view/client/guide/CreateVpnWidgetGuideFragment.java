package com.tplink.tpm5.component.more.vpn.view.client.guide;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.viewpager2.widget.ViewPager2;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.vpn.adapter.client.s;
import gk.yn;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u001a\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/view/client/guide/CreateVpnWidgetGuideFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lgk/yn;", "Lkotlin/d1;", "x3", "w3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "v3", "q3", "", "", "V1", "Ljava/util/List;", "mGuideSteps", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateVpnWidgetGuideFragment extends BaseMvvmModalSheet<yn> {

    /* renamed from: b2  reason: collision with root package name */
    private static c f69673b2;
    @NotNull
    private final List<Integer> V1 = CollectionsKt__CollectionsKt.Q(Integer.valueOf(R.drawable.svg_vpn_widget_guide_step1), Integer.valueOf(R.drawable.svg_vpn_widget_guide_step2), Integer.valueOf(R.drawable.svg_vpn_widget_guide_step3));

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/tpm5/component/more/vpn/view/client/guide/CreateVpnWidgetGuideFragment$a", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "", "position", "Lkotlin/d1;", "onPageSelected", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends ViewPager2.OnPageChangeCallback {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CreateVpnWidgetGuideFragment f69674a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Runnable f69675b;

        a(CreateVpnWidgetGuideFragment createVpnWidgetGuideFragment, Runnable runnable) {
            this.f69674a = createVpnWidgetGuideFragment;
            this.f69675b = runnable;
        }

        public void onPageSelected(int i10) {
            super.onPageSelected(i10);
            CreateVpnWidgetGuideFragment.u3(this.f69674a).f86740f.removeCallbacks(this.f69675b);
            CreateVpnWidgetGuideFragment.u3(this.f69674a).f86740f.postDelayed(this.f69675b, 3000);
        }
    }

    public static final /* synthetic */ yn u3(CreateVpnWidgetGuideFragment createVpnWidgetGuideFragment) {
        return (yn) createVpnWidgetGuideFragment.Y2();
    }

    private final void w3() {
        TextView textView = ((yn) Y2()).f86739e;
        f0.o(textView, "viewBinding.widgetCreateGuideTitle");
        g.g(textView).t();
        g.x(W0(), ((yn) Y2()).f86739e);
    }

    private final void x3() {
        a aVar = new a(this);
        ((yn) Y2()).f86740f.setAdapter(new s(this.V1));
        ((yn) Y2()).f86737c.setViewPager(((yn) Y2()).f86740f);
        ((yn) Y2()).f86740f.registerOnPageChangeCallback(new a(this, aVar));
        ((yn) Y2()).f86736b.setOnClickListener(new b(this));
    }

    /* access modifiers changed from: private */
    public static final void y3(CreateVpnWidgetGuideFragment createVpnWidgetGuideFragment) {
        f0.p(createVpnWidgetGuideFragment, "this$0");
        ((yn) createVpnWidgetGuideFragment.Y2()).f86740f.setCurrentItem(((yn) createVpnWidgetGuideFragment.Y2()).f86740f.getCurrentItem() == createVpnWidgetGuideFragment.V1.size() + -1 ? 0 : ((yn) createVpnWidgetGuideFragment.Y2()).f86740f.getCurrentItem() + 1);
    }

    /* access modifiers changed from: private */
    public static final void z3(CreateVpnWidgetGuideFragment createVpnWidgetGuideFragment, View view) {
        if (f69673b2 == null) {
            f69673b2 = new c();
        }
        if (!f69673b2.b(d.b("com/tplink/tpm5/component/more/vpn/view/client/guide/CreateVpnWidgetGuideFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(createVpnWidgetGuideFragment, "this$0");
            createVpnWidgetGuideFragment.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.CARD_SCREEN);
        C2(Integer.valueOf(R.string.widget_vpn_client_create_title));
        u2(Integer.valueOf(R.drawable.svg_widget_vpn_create_guide));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle));
        g2(Integer.valueOf(R.string.common_close));
        S1(Integer.valueOf(R.layout.sheet_create_vpn_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        x3();
        w3();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: v3 */
    public yn G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        yn a10 = yn.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }
}
