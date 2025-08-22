package com.tplink.tpm5.component.quicksetup.view.re.step.aliassetting;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.CommonWebActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.adapter.n;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.k;
import gk.vb;
import sb.c;

public class MeshReOnboardingAddFailFragment extends MeshOnboardingBaseFragment<vb, k> {

    /* renamed from: r  reason: collision with root package name */
    private c f78206r;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78206r == null) {
            this.f78206r = new c();
        }
        if (!this.f78206r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAddFailFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((k) this.f77872l).v0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        if (this.f78206r == null) {
            this.f78206r = new c();
        }
        if (!this.f78206r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/re/step/aliassetting/MeshReOnboardingAddFailFragment", "lambda$initView$1", new Object[]{view}))) {
            Intent intent = new Intent(requireActivity(), CommonWebActivity.class);
            intent.putExtra("url", "https://www.tp-link.com/en/support/faq/1447/?app=deco");
            startActivity(intent);
        }
    }

    @NonNull
    public static MeshReOnboardingAddFailFragment H1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReOnboardingAddFailFragment meshReOnboardingAddFailFragment = new MeshReOnboardingAddFailFragment();
        meshReOnboardingAddFailFragment.setArguments(bundle);
        return meshReOnboardingAddFailFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public vb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return vb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<k> r1() {
        return k.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        String str;
        TPTextView tPTextView;
        j1(((vb) this.f21616j).f85927q.f22378b);
        ((vb) this.f21616j).f85927q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((vb) this.f21616j).f85927q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (((k) this.f77872l).e0()) {
            if (((k) this.f77872l).K().size() == 1) {
                DiscoveredDeviceAliasBean discoveredDeviceAliasBean = ((k) this.f77872l).K().get(0);
                OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(discoveredDeviceAliasBean.getDeviceModel());
                if (fromModelOrDefault != null) {
                    ((vb) this.f21616j).f85925o.setImageResource(fromModelOrDefault.getCategoryImageResource(discoveredDeviceAliasBean.getDeviceColor()));
                    ((vb) this.f21616j).f85916f.setVisibility(8);
                    ((vb) this.f21616j).f85920j.setVisibility(0);
                    ((vb) this.f21616j).f85923m.setText(R.string.mesh_onboarding_add_single_device_fail);
                    n nVar = new n(true, getContext(), ((k) this.f77872l).v());
                    n nVar2 = new n(false, getContext(), ((k) this.f77872l).u());
                    ((vb) this.f21616j).f85922l.setAdapter(nVar);
                    ((vb) this.f21616j).f85914d.setAdapter(nVar2);
                    ((vb) this.f21616j).f85928r.setOnClickListener(new a(this));
                    ((vb) this.f21616j).f85926p.setOnClickListener(new b(this));
                    T t10 = this.f21616j;
                    g.x(((vb) t10).f85927q.f22378b, ((vb) t10).f85923m);
                }
            } else {
                ((vb) this.f21616j).f85916f.setVisibility(0);
                ((vb) this.f21616j).f85920j.setVisibility(8);
                if (((k) this.f77872l).K().size() == ((k) this.f77872l).u().size()) {
                    tPTextView = ((vb) this.f21616j).f85923m;
                    str = getString(R.string.mesh_onboarding_add_multi_all_device_fail, Integer.valueOf(((k) this.f77872l).u().size()));
                } else {
                    tPTextView = ((vb) this.f21616j).f85923m;
                    str = getString(R.string.mesh_onboarding_add_multi_some_device_fail, Integer.valueOf(((k) this.f77872l).u().size()), Integer.valueOf(((k) this.f77872l).K().size()));
                }
                tPTextView.setText(str);
                n nVar3 = new n(true, getContext(), ((k) this.f77872l).v());
                n nVar22 = new n(false, getContext(), ((k) this.f77872l).u());
                ((vb) this.f21616j).f85922l.setAdapter(nVar3);
                ((vb) this.f21616j).f85914d.setAdapter(nVar22);
                ((vb) this.f21616j).f85928r.setOnClickListener(new a(this));
                ((vb) this.f21616j).f85926p.setOnClickListener(new b(this));
                T t102 = this.f21616j;
                g.x(((vb) t102).f85927q.f22378b, ((vb) t102).f85923m);
            }
        }
        ((vb) this.f21616j).f85925o.setImageResource(this.f77873m.getCategoryImageResource());
        ((vb) this.f21616j).f85916f.setVisibility(8);
        ((vb) this.f21616j).f85920j.setVisibility(0);
        ((vb) this.f21616j).f85923m.setText(R.string.mesh_onboarding_add_single_device_fail);
        n nVar32 = new n(true, getContext(), ((k) this.f77872l).v());
        n nVar222 = new n(false, getContext(), ((k) this.f77872l).u());
        ((vb) this.f21616j).f85922l.setAdapter(nVar32);
        ((vb) this.f21616j).f85914d.setAdapter(nVar222);
        ((vb) this.f21616j).f85928r.setOnClickListener(new a(this));
        ((vb) this.f21616j).f85926p.setOnClickListener(new b(this));
        T t1022 = this.f21616j;
        g.x(((vb) t1022).f85927q.f22378b, ((vb) t1022).f85923m);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
