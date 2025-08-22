package com.tplink.apps.feature.security.norton.view;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.layout.AppBarStateChangeListener;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import pb.b;

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/security/norton/view/NortonSecurityActivity$initAppBarStateListener$listener$1", "Lcom/tplink/design/layout/AppBarStateChangeListener;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "state", "", "verticalOffset", "Lkotlin/d1;", "onStateChanged", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonSecurityActivity$initAppBarStateListener$listener$1 extends AppBarStateChangeListener {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ NortonSecurityActivity f39785b;

    NortonSecurityActivity$initAppBarStateListener$listener$1(NortonSecurityActivity nortonSecurityActivity) {
        this.f39785b = nortonSecurityActivity;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state, int i10) {
        f0.p(appBarLayout, "appBarLayout");
        f0.p(state, "state");
        if (NortonSecurityActivity.u2(this.f39785b).f51624d.isNestedScrollingEnabled()) {
            float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
            if (abs == 0.0f) {
                NortonSecurityActivity.u2(this.f39785b).f51641u.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
                MaterialToolbar materialToolbar = NortonSecurityActivity.u2(this.f39785b).f51641u;
                NortonSecurityActivity nortonSecurityActivity = this.f39785b;
                materialToolbar.setTitleTextColor(nortonSecurityActivity.D1(nortonSecurityActivity.C1(16842806)));
                NortonSecurityActivity.u2(this.f39785b).f51641u.setTitle(c.g.mp_hs_security_norton_tab_security_scan);
            } else {
                NortonSecurityActivity.u2(this.f39785b).f51641u.setTitle((CharSequence) "");
                MaterialToolbar materialToolbar2 = NortonSecurityActivity.u2(this.f39785b).f51641u;
                NortonSecurityActivity nortonSecurityActivity2 = this.f39785b;
                materialToolbar2.setTitleTextColor(nortonSecurityActivity2.D1(nortonSecurityActivity2.C1(b.c.colorSurface)));
                NortonSecurityActivity.u2(this.f39785b).f51641u.setNavigationIcon(c.f.mp_svg_nav_arrow_start);
            }
            NortonSecurityActivity.u2(this.f39785b).f51635o.setAlpha(abs);
            NortonSecurityActivity.u2(this.f39785b).f51634n.setAlpha(abs);
        }
    }
}
