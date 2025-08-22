package com.tplink.tpm5.component.quicksetup.view.re.step.tss;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.adapter.v0;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.DeviceTssBean;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.c0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gk.mc;
import java.util.Collections;
import java.util.List;
import kotlin.d1;
import sb.c;
import sb.d;

public class MeshTssOnboardingNotFoundFragment extends MeshOnboardingBaseFragment<mc, c0> {

    /* renamed from: r  reason: collision with root package name */
    private List<DiscoveredDeviceAliasBean> f78379r;

    /* renamed from: s  reason: collision with root package name */
    private c f78380s;

    /* access modifiers changed from: private */
    public /* synthetic */ d1 I1(Drawable drawable) {
        ((mc) this.f21616j).f83688b.setImageDrawable(drawable);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78380s == null) {
            this.f78380s = new c();
        }
        if (!this.f78380s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/tss/MeshTssOnboardingNotFoundFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f78379r = Collections.singletonList((DiscoveredDeviceAliasBean) view.getTag());
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78380s == null) {
            this.f78380s = new c();
        }
        if (!this.f78380s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/tss/MeshTssOnboardingNotFoundFragment", "lambda$initView$2", new Object[]{view}))) {
            O1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(View view) {
        if (this.f78380s == null) {
            this.f78380s = new c();
        }
        if (!this.f78380s.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/tss/MeshTssOnboardingNotFoundFragment", "lambda$initView$3", new Object[]{view})) && this.f77877q != null) {
            ((c0) this.f77872l).s(5);
            this.f77877q.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String M1() {
        return g.s((String) ((mc) this.f21616j).f83690d.getText(), (String) ((mc) this.f21616j).f83689c.getText());
    }

    @NonNull
    public static MeshTssOnboardingNotFoundFragment N1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssOnboardingNotFoundFragment meshTssOnboardingNotFoundFragment = new MeshTssOnboardingNotFoundFragment();
        meshTssOnboardingNotFoundFragment.setArguments(bundle);
        return meshTssOnboardingNotFoundFragment;
    }

    private void O1() {
        if (this.f77877q != null) {
            this.f77876p.b().setDeviceTssResult((List<DeviceTssBean>) null);
            this.f77876p.b().setDeviceAliasList(this.f78379r);
            this.f77876p.b().setIptvIncompatible(((c0) this.f77872l).U());
            this.f77877q.Z(this.f77876p);
            this.f77877q.G(new com.tplink.tpm5.component.quicksetup.view.re.flow.b());
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: H1 */
    public mc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return mc.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<c0> r1() {
        return c0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f78379r = ((c0) this.f77872l).x();
        ((c0) this.f77872l).q0(this.f77876p.b().getDeviceTssResult());
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((mc) this.f21616j).f83696j.f22378b);
        ((mc) this.f21616j).f83696j.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((mc) this.f21616j).f83696j.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f78379r.size() == 1) {
            DiscoveredDeviceAliasBean discoveredDeviceAliasBean = this.f78379r.get(0);
            ((mc) this.f21616j).f83694h.setVisibility(0);
            TPResUpdateUtils.d(((mc) this.f21616j).f83688b.getContext(), com.tplink.tpm5.util.extensions.b.f(discoveredDeviceAliasBean), new c(this));
            String displayDeviceModel = OnboardingDeviceModel.getDisplayDeviceModel(discoveredDeviceAliasBean.getDeviceModel());
            ((mc) this.f21616j).f83690d.setText(displayDeviceModel);
            ((mc) this.f21616j).f83689c.setText(discoveredDeviceAliasBean.getMac());
            ((mc) this.f21616j).f83692f.setText(getString(R.string.tss_found_single_device, displayDeviceModel));
            ((mc) this.f21616j).f83691e.setText(R.string.tss_find_other_deco_tip);
            ((mc) this.f21616j).f83695i.setText(R.string.ocr_set_up_deco);
        } else {
            ((mc) this.f21616j).f83693g.setVisibility(0);
            ((mc) this.f21616j).f83695i.setText(R.string.tss_setup_these_devices);
            ((mc) this.f21616j).f83692f.setText(R.string.tss_found_multi_device);
            ((mc) this.f21616j).f83691e.setText(R.string.tss_find_other_decos_tip);
            ((mc) this.f21616j).f83693g.setAdapter(new v0(this.f78379r, new d(this)));
        }
        ((mc) this.f21616j).f83695i.setOnClickListener(new e(this));
        ((mc) this.f21616j).f83697k.setOnClickListener(new f(this));
        g.g(((mc) this.f21616j).f83694h).r(new g(this));
        T t10 = this.f21616j;
        g.x(((mc) t10).f83696j.f22378b, ((mc) t10).f83692f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
