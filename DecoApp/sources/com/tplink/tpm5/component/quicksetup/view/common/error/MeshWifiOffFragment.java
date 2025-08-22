package com.tplink.tpm5.component.quicksetup.view.common.error;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpwifi.l;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.net.wifi.j;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingNetBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.bb;
import sb.c;
import sb.d;

public class MeshWifiOffFragment extends MeshOnboardingNetBaseFragment<bb, a> {

    /* renamed from: t  reason: collision with root package name */
    private c f77967t;

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(View view) {
        if (this.f77967t == null) {
            this.f77967t = new c();
        }
        if (!this.f77967t.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshWifiOffFragment", "lambda$initView$1", new Object[]{view}))) {
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        if (this.f77967t == null) {
            this.f77967t = new c();
        }
        if (!this.f77967t.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/error/MeshWifiOffFragment", "lambda$initView$2", new Object[]{view}))) {
            if (l.s().B()) {
                e2();
            } else {
                N2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(String str) {
        if (j.f75281c.equals(str)) {
            p1();
            e2();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: R2 */
    public bb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return bb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((bb) this.f21616j).F.f22378b);
        ((bb) this.f21616j).F.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((bb) this.f21616j).F.f22378b.setContentDescription(getString(R.string.talkback_close));
        ((bb) this.f21616j).F.f22378b.setNavigationOnClickListener(new x(this));
        ((bb) this.f21616j).C.setText(R.string.onboarding_turn_on_wifi_title);
        ((bb) this.f21616j).f80727m.setText(R.string.quicksetup_turn_on_wifi_connect_to_deco);
        ((bb) this.f21616j).f80728n.setVisibility(8);
        ((bb) this.f21616j).f80729o.setVisibility(8);
        ((bb) this.f21616j).f80730p.setVisibility(8);
        ((bb) this.f21616j).f80731q.setVisibility(8);
        ((bb) this.f21616j).f80732r.setVisibility(8);
        ((bb) this.f21616j).f80733s.setVisibility(8);
        ((bb) this.f21616j).f80734t.setVisibility(8);
        ((bb) this.f21616j).f80735u.setVisibility(8);
        ((bb) this.f21616j).f80736v.setVisibility(8);
        ((bb) this.f21616j).f80737w.setVisibility(8);
        ((bb) this.f21616j).f80738x.setVisibility(8);
        ((bb) this.f21616j).f80739y.setVisibility(8);
        ((bb) this.f21616j).f80740z.setVisibility(8);
        ((bb) this.f21616j).f80725k.setVisibility(8);
        ((bb) this.f21616j).f80722h.setVisibility(8);
        ((bb) this.f21616j).f80723i.setVisibility(8);
        ((bb) this.f21616j).f80724j.setImageResource(R.drawable.svg_turn_on_wifi);
        ((bb) this.f21616j).D.setText(R.string.onboarding_optimize_turn_wifi_on);
        ((bb) this.f21616j).D.setOnClickListener(new y(this));
        ((bb) this.f21616j).E.setVisibility(8);
        g.x(((bb) this.f28066b).F.f22378b, ((bb) this.f21616j).C);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        this.f77875o.Q2(false);
        this.f77875o.p0().j(getViewLifecycleOwner(), new z(this));
    }
}
