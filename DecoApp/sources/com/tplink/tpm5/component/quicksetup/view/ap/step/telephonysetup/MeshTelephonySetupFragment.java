package com.tplink.tpm5.component.quicksetup.view.ap.step.telephonysetup;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.PhoneNumberSettingBean;
import com.tplink.tpm5.component.more.voip.telephonenumber.adapter.h;
import com.tplink.tpm5.component.more.voip.telephonenumber.view.TelephoneNumberFragment;
import com.tplink.tpm5.component.more.voip.telephonenumber.view.l;
import com.tplink.tpm5.component.more.voip.telephonenumber.viewmodel.p;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.kc;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import nk.b;
import sb.c;
import sb.d;

public class MeshTelephonySetupFragment extends MeshOnboardingBaseFragment<kc, a> {

    /* renamed from: r  reason: collision with root package name */
    private p f77229r;

    /* renamed from: s  reason: collision with root package name */
    private h f77230s;

    /* renamed from: t  reason: collision with root package name */
    private c f77231t;

    /* access modifiers changed from: private */
    public void L1(Integer num) {
        if (num != null && num.intValue() != 0) {
            b.D(getString(R.string.common_failed), ((kc) this.f21616j).getRoot());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(View view) {
        if (this.f77231t == null) {
            this.f77231t = new c();
        }
        if (!this.f77231t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/telephonysetup/MeshTelephonySetupFragment", "lambda$initView$0", new Object[]{view}))) {
            U1((PhoneNumberBean) null);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(View view) {
        if (this.f77231t == null) {
            this.f77231t = new c();
        }
        if (!this.f77231t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/telephonysetup/MeshTelephonySetupFragment", "lambda$initView$1", new Object[]{view}))) {
            U1((PhoneNumberBean) view.getTag());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean O1(View view) {
        T1((PhoneNumberBean) view.getTag());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f77231t == null) {
            this.f77231t = new c();
        }
        if (!this.f77231t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/telephonysetup/MeshTelephonySetupFragment", "lambda$initView$3", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(View view) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar;
        if (this.f77231t == null) {
            this.f77231t = new c();
        }
        if (!this.f77231t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/telephonysetup/MeshTelephonySetupFragment", "lambda$initView$4", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(PhoneNumberBean phoneNumberBean, DialogInterface dialogInterface, int i10) {
        this.f77229r.V(phoneNumberBean.getId());
        dialogInterface.dismiss();
    }

    @NonNull
    public static MeshTelephonySetupFragment S1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTelephonySetupFragment meshTelephonySetupFragment = new MeshTelephonySetupFragment();
        meshTelephonySetupFragment.setArguments(bundle);
        return meshTelephonySetupFragment;
    }

    private void T1(PhoneNumberBean phoneNumberBean) {
        new x2.b(requireContext()).J(R.string.telephone_number_delete_content).B(R.string.common_delete, new f(this, phoneNumberBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void U1(PhoneNumberBean phoneNumberBean) {
        this.f77229r.Y();
        k f10 = this.f77229r.z().f();
        String str = null;
        PhoneNumberSettingBean phoneNumberSettingBean = f10 != null ? (PhoneNumberSettingBean) f10.c() : null;
        if (phoneNumberSettingBean != null) {
            str = phoneNumberSettingBean.getCountry();
        }
        TelephoneNumberFragment R5 = TelephoneNumberFragment.R5(true, phoneNumberBean, str, this.f77229r, (phoneNumberSettingBean == null || phoneNumberSettingBean.getSecRegAddress() == null || !phoneNumberSettingBean.getSecRegAddress().booleanValue()) ? false : true);
        p pVar = this.f77229r;
        Objects.requireNonNull(pVar);
        R5.W5(new l(pVar));
        R5.show(getChildFragmentManager(), TelephoneNumberFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public void V1(List<PhoneNumberBean> list) {
        if (list != null) {
            this.f77230s.z(this.f77229r.w(), list);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: K1 */
    public kc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return kc.d(layoutInflater, viewGroup, false);
    }

    public void onPause() {
        p pVar = this.f77229r;
        if (pVar != null) {
            pVar.Y();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77229r.u();
        this.f77229r.y();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((kc) this.f21616j).f83198d.f22378b);
        ((kc) this.f21616j).f83198d.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((kc) this.f21616j).f83198d.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        h hVar = new h(true, this.f77229r.w(), new ArrayList());
        this.f77230s = hVar;
        ((kc) this.f21616j).f83199e.setAdapter(hVar);
        this.f77230s.v(new a(this));
        this.f77230s.x(new b(this));
        this.f77230s.y(new c(this));
        ((kc) this.f21616j).f83196b.setOnClickListener(new d(this));
        ((kc) this.f21616j).f83197c.setOnClickListener(new e(this));
        T t10 = this.f21616j;
        g.x(((kc) t10).f83198d.f22378b, ((kc) t10).f83200f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        p pVar = (p) new w0((a1) this, (w0.b) new i((Fragment) this)).a(p.class);
        this.f77229r = pVar;
        pVar.v().j(getViewLifecycleOwner(), new g(this));
        this.f77229r.x().j(getViewLifecycleOwner(), new h(this));
    }
}
