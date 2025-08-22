package com.tplink.apps.feature.advanced.more.firewall.view;

import com.google.android.material.appbar.AppBarLayout;
import com.tplink.design.layout.AppBarStateChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/advanced/more/firewall/view/FirewallSettingFragment$initView$4", "Lcom/tplink/design/layout/AppBarStateChangeListener;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "state", "", "verticalOffset", "Lkotlin/d1;", "onStateChanged", "more_release"}, k = 1, mv = {1, 7, 1})
public final class FirewallSettingFragment$initView$4 extends AppBarStateChangeListener {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ FirewallSettingFragment f29975b;

    FirewallSettingFragment$initView$4(FirewallSettingFragment firewallSettingFragment) {
        this.f29975b = firewallSettingFragment;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state, int i10) {
        f0.p(appBarLayout, "appBarLayout");
        f0.p(state, "state");
        FirewallSettingFragment.z1(this.f29975b).f33700e.setAlpha(1.0f - (((float) Math.abs((double) i10)) / ((float) appBarLayout.getTotalScrollRange())));
    }
}
