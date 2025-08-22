package com.tplink.tpm5.component.quicksetup.view.easymesh.step.controlleralias;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.h0;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.view.ap.step.devicesetting.MeshCustomLocationFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import gk.kb;
import sb.c;
import sb.d;

public class EasyMeshAliasInfoFragment extends MeshOnboardingBaseFragment<kb, s0> {

    /* renamed from: r  reason: collision with root package name */
    private QsNickNameBean f78055r;

    /* renamed from: s  reason: collision with root package name */
    private h0 f78056s;

    /* renamed from: t  reason: collision with root package name */
    private c f78057t;

    private void H1() {
        ((s0) this.f77872l).D(this.f78055r);
        if (this.f77877q != null) {
            this.f77877q.g(new EasyMeshAliasSettingFragment(), EasyMeshAliasSettingFragment.class.getName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78057t == null) {
            this.f78057t = new c();
        }
        if (!this.f78057t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasInfoFragment", "lambda$initView$0", new Object[]{view}))) {
            com.tplink.tpm5.component.quicksetup.bean.d dVar = (com.tplink.tpm5.component.quicksetup.bean.d) view.getTag();
            if (dVar.a() != R.string.location_custom) {
                P1(dVar.b(), false);
            } else if (dVar.b() == null || dVar.b().isEmpty()) {
                N1(dVar);
            } else {
                P1(dVar.b(), true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78057t == null) {
            this.f78057t = new c();
        }
        if (!this.f78057t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasInfoFragment", "lambda$initView$1", new Object[]{view}))) {
            N1((com.tplink.tpm5.component.quicksetup.bean.d) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78057t == null) {
            this.f78057t = new c();
        }
        if (!this.f78057t.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasInfoFragment", "lambda$initView$2", new Object[]{view}))) {
            H1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(String str) {
        P1(str, true);
        this.f78056s.p(str);
    }

    @NonNull
    public static EasyMeshAliasInfoFragment M1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshAliasInfoFragment easyMeshAliasInfoFragment = new EasyMeshAliasInfoFragment();
        easyMeshAliasInfoFragment.setArguments(bundle);
        return easyMeshAliasInfoFragment;
    }

    private void N1(@NonNull com.tplink.tpm5.component.quicksetup.bean.d dVar) {
        MeshCustomLocationFragment B3 = MeshCustomLocationFragment.B3(dVar.b());
        B3.C3(new d(this));
        B3.show(getChildFragmentManager(), MeshCustomLocationFragment.class.getName());
    }

    private void O1(boolean z10) {
        ((kb) this.f21616j).f83189l.setEnabled(z10);
        ((kb) this.f21616j).f83189l.setAlpha(z10 ? 1.0f : 0.4f);
    }

    private void P1(String str, boolean z10) {
        if (z10) {
            this.f78055r.setNickname("custom");
            this.f78055r.setCustomNickname(str);
        } else {
            this.f78055r.setNickname(str);
            this.f78055r.setCustomNickname((String) null);
        }
        O1(true);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public kb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59620w1;
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f78055r = new QsNickNameBean();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((kb) this.f21616j).f83194q.f22378b);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((kb) this.f21616j).f83194q.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((kb) this.f21616j).f83191n.setText(R.string.easy_mesh_device_alias_info_title);
        ((kb) this.f21616j).f83190m.setText(R.string.easy_mesh_device_alias_info_subtitle);
        ((kb) this.f21616j).f83184g.setVisibility(8);
        ((kb) this.f21616j).f83183f.setVisibility(0);
        ((kb) this.f21616j).f83183f.setText(getString(R.string.easy_mesh_device_mac, ((s0) this.f77872l).n()));
        h0 h0Var = new h0(vj.a.b(requireContext(), false, true, true));
        this.f78056s = h0Var;
        h0Var.n(new a(this));
        this.f78056s.m(new b(this));
        this.f78056s.setHasStableIds(true);
        ((kb) this.f21616j).f83186i.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((kb) this.f21616j).f83186i.setAdapter(this.f78056s);
        ((kb) this.f21616j).f83181d.setVisibility(8);
        ((kb) this.f21616j).f83193p.setVisibility(8);
        ((kb) this.f21616j).f83189l.setOnClickListener(new c(this));
        O1(false);
        T t10 = this.f21616j;
        g.x(((kb) t10).f83194q.f22378b, ((kb) t10).f83191n);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
