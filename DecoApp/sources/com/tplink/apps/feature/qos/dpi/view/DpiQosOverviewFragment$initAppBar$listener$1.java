package com.tplink.apps.feature.qos.dpi.view;

import androidx.core.content.ContextCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.apps.design.c;
import com.tplink.design.layout.AppBarStateChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosOverviewFragment$initAppBar$listener$1", "Lcom/tplink/design/layout/AppBarStateChangeListener;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "state", "", "verticalOffset", "Lkotlin/d1;", "onStateChanged", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosOverviewFragment$initAppBar$listener$1 extends AppBarStateChangeListener {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ DpiQosOverviewFragment f38495b;

    DpiQosOverviewFragment$initAppBar$listener$1(DpiQosOverviewFragment dpiQosOverviewFragment) {
        this.f38495b = dpiQosOverviewFragment;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state, int i10) {
        f0.p(appBarLayout, "appBarLayout");
        f0.p(state, "state");
        if (this.f38495b.isResumed() && DpiQosOverviewFragment.P1(this.f38495b).V1.isNestedScrollingEnabled()) {
            float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
            this.f38495b.f38488r = !(abs == 0.0f);
            if (this.f38495b.f38488r) {
                DpiQosOverviewFragment.P1(this.f38495b).f48485b2.setTitleTextColor(ContextCompat.getColor(this.f38495b.requireContext(), b.e.tpds_white));
                DpiQosOverviewFragment.P1(this.f38495b).f48485b2.setNavigationIcon(c.f.mp_svg_nav_arrow_start_surface);
            } else {
                DpiQosOverviewFragment.P1(this.f38495b).f48485b2.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
                DpiQosOverviewFragment.P1(this.f38495b).f48485b2.setTitleTextColor(ContextCompat.getColor(this.f38495b.requireContext(), b.e.tpds_color_text_color_primary));
            }
            this.f38495b.D2();
            DpiQosOverviewFragment.P1(this.f38495b).Q.setAlpha(abs);
            DpiQosOverviewFragment.P1(this.f38495b).P.setAlpha(abs);
        }
    }
}
