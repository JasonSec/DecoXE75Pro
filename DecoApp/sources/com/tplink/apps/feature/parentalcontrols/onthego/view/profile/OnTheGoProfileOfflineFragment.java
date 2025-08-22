package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import gm.a;
import i8.a0;
import sb.c;
import sb.d;

public class OnTheGoProfileOfflineFragment extends BaseMvvmModalSheet<a0> {

    /* renamed from: i2  reason: collision with root package name */
    private static final String f37947i2 = "supportIosKidTerminal";
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f37948b2;

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f37948b2 == null) {
            this.f37948b2 = new c();
        }
        if (!this.f37948b2.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/profile/OnTheGoProfileOfflineFragment", "lambda$initView$0", new Object[]{view}))) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B3() {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, 1, 3), ((a0) this.Y).f47994d.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C3() {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, 2, 3), ((a0) this.Y).f47995e.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String D3() {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, 3, 3), ((a0) this.Y).f47996f.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String E3() {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, 1, 2), ((a0) this.Y).f47994d.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String F3() {
        return g.s(getString(c.h.mp_hs_parent_control_random_mac_tip_number, 2, 2), ((a0) this.Y).f47995e.getText().toString());
    }

    public static OnTheGoProfileOfflineFragment G3(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f37947i2, z10);
        OnTheGoProfileOfflineFragment onTheGoProfileOfflineFragment = new OnTheGoProfileOfflineFragment();
        onTheGoProfileOfflineFragment.setArguments(bundle);
        return onTheGoProfileOfflineFragment;
    }

    private void z3() {
        a aVar;
        com.tplink.design.util.accessibility.d dVar;
        if (getArguments() != null && getArguments().containsKey(f37947i2)) {
            this.V1 = getArguments().getBoolean(f37947i2);
        }
        ((a0) this.Y).f47992b.setOnClickListener(new m1(this));
        ((a0) this.Y).f47996f.setVisibility(this.V1 ? 0 : 8);
        if (((a0) this.Y).f47996f.getVisibility() == 0) {
            g.g(((a0) this.Y).f47994d).r(new n1(this));
            g.g(((a0) this.Y).f47995e).r(new o1(this));
            dVar = g.g(((a0) this.Y).f47996f);
            aVar = new p1(this);
        } else {
            g.g(((a0) this.Y).f47994d).r(new q1(this));
            dVar = g.g(((a0) this.Y).f47995e);
            aVar = new r1(this);
        }
        dVar.r(aVar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_nav_info));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.sheet_profile_offline));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        z3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public a0 G2(@NonNull View view, @Nullable Bundle bundle) {
        return a0.a(view);
    }
}
