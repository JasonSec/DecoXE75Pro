package com.tplink.tpm5.component.quicksetup.view.common.alias;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.n;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.vb;
import java.util.List;
import sb.c;
import sb.d;

public abstract class MeshDeviceAliasFailedBaseFragment<V extends a> extends MeshOnboardingBaseFragment<vb, V> {

    /* renamed from: r  reason: collision with root package name */
    protected int f77839r;

    /* renamed from: s  reason: collision with root package name */
    private c f77840s;

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77840s == null) {
            this.f77840s = new c();
        }
        if (!this.f77840s.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasFailedBaseFragment", "lambda$initView$0", new Object[]{view}))) {
            I1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f77840s == null) {
            this.f77840s = new c();
        }
        if (!this.f77840s.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/alias/MeshDeviceAliasFailedBaseFragment", "lambda$initView$1", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public vb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return vb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public abstract List<DiscoveredDeviceAliasBean> F1();

    /* access modifiers changed from: protected */
    public abstract List<DiscoveredDeviceAliasBean> G1();

    /* access modifiers changed from: protected */
    public abstract void H1();

    /* access modifiers changed from: protected */
    public abstract void I1();

    /* access modifiers changed from: protected */
    public void J1() {
        T t10 = this.f28066b;
        g.x(((vb) t10).f85927q.f22378b, ((vb) t10).f85923m);
    }

    /* access modifiers changed from: protected */
    public void K1() {
        String str;
        TPTextView tPTextView;
        if (F1().size() == this.f77839r) {
            tPTextView = ((vb) this.f21616j).f85923m;
            str = getString(R.string.mesh_onboarding_add_multi_all_device_fail, Integer.valueOf(F1().size()));
        } else {
            tPTextView = ((vb) this.f21616j).f85923m;
            str = getString(R.string.mesh_onboarding_add_multi_some_device_fail, Integer.valueOf(F1().size()), Integer.valueOf(this.f77839r));
        }
        tPTextView.setText(str);
        ((vb) this.f21616j).f85916f.setVisibility(0);
        ((vb) this.f21616j).f85920j.setVisibility(8);
        ((vb) this.f21616j).f85922l.setAdapter(new n(true, getContext(), G1()));
        ((vb) this.f21616j).f85914d.setAdapter(new n(false, getContext(), F1()));
    }

    /* access modifiers changed from: protected */
    public void L1() {
        ((vb) this.f21616j).f85923m.setText(R.string.mesh_onboarding_add_single_device_fail);
        ((vb) this.f21616j).f85920j.setVisibility(0);
        ((vb) this.f21616j).f85916f.setVisibility(8);
        OnboardingDeviceModel fromModel = OnboardingDeviceModel.fromModel(F1().get(0).getDeviceModel());
        if (fromModel != null) {
            ((vb) this.f21616j).f85925o.setImageResource(fromModel.getCategoryImageResource(F1().get(0).getDeviceColor()));
        } else {
            ((vb) this.f21616j).f85925o.setImageResource(this.f77873m.getCategoryImageResource());
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77839r = G1().size() + F1().size();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((vb) this.f21616j).f85927q.f22378b);
        ((vb) this.f21616j).f85927q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((vb) this.f21616j).f85927q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f77839r == 1) {
            L1();
        } else {
            K1();
        }
        ((vb) this.f21616j).f85928r.setOnClickListener(new a(this));
        ((vb) this.f21616j).f85926p.setOnClickListener(new b(this));
        J1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
