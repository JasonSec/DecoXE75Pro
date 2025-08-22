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

@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/apps/feature/security/norton/view/NortonTabFragment$initAppBarStateListener$listener$1", "Lcom/tplink/design/layout/AppBarStateChangeListener;", "Lcom/google/android/material/appbar/AppBarLayout;", "appBarLayout", "Lcom/tplink/design/layout/AppBarStateChangeListener$State;", "state", "", "verticalOffset", "Lkotlin/d1;", "onStateChanged", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class NortonTabFragment$initAppBarStateListener$listener$1 extends AppBarStateChangeListener {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ NortonTabFragment f39800b;

    NortonTabFragment$initAppBarStateListener$listener$1(NortonTabFragment nortonTabFragment) {
        this.f39800b = nortonTabFragment;
    }

    public void onStateChanged(@NotNull AppBarLayout appBarLayout, @NotNull AppBarStateChangeListener.State state, int i10) {
        f0.p(appBarLayout, "appBarLayout");
        f0.p(state, "state");
        if (this.f39800b.isResumed() && NortonTabFragment.D1(this.f39800b).f51699f.isNestedScrollingEnabled()) {
            float abs = 1.0f - (((float) Math.abs(i10)) / ((float) appBarLayout.getTotalScrollRange()));
            if (abs == 0.0f) {
                NortonTabFragment.D1(this.f39800b).B.setNavigationIcon(c.f.mp_svg_nav_drawer);
                MaterialToolbar materialToolbar = NortonTabFragment.D1(this.f39800b).B;
                NortonTabFragment nortonTabFragment = this.f39800b;
                materialToolbar.setTitleTextColor(nortonTabFragment.E0(nortonTabFragment.B0(16842806)));
                NortonTabFragment.D1(this.f39800b).B.setTitle(c.g.mp_hs_security_norton_tab_security);
            } else {
                NortonTabFragment.D1(this.f39800b).B.setTitle((CharSequence) "");
                MaterialToolbar materialToolbar2 = NortonTabFragment.D1(this.f39800b).B;
                NortonTabFragment nortonTabFragment2 = this.f39800b;
                materialToolbar2.setTitleTextColor(nortonTabFragment2.E0(nortonTabFragment2.B0(b.c.colorSurface)));
                NortonTabFragment.D1(this.f39800b).B.setNavigationIcon(c.f.mp_svg_nav_drawer);
            }
            NortonTabFragment.D1(this.f39800b).f51702i.setAlpha(abs);
            NortonTabFragment.D1(this.f39800b).f51701h.setAlpha(abs);
        }
    }
}
