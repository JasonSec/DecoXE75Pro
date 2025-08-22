package com.tplink.tpm5.component.quicksetup.view.tss.step.network;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.wifisetting.MeshWifiCreateFragment;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.pc;
import sb.c;
import sb.d;

public class MeshTssUnplugRouterFragment extends MeshOnboardingBaseFragment<pc, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78496r;

    private void E1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshWifiCreateFragment.K3(this.f77876p), MeshWifiCreateFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f78496r == null) {
            this.f78496r = new c();
        }
        if (!this.f78496r.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/network/MeshTssUnplugRouterFragment", "lambda$initView$0", new Object[]{view}))) {
            E1();
        }
    }

    @NonNull
    public static MeshTssUnplugRouterFragment G1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshTssUnplugRouterFragment meshTssUnplugRouterFragment = new MeshTssUnplugRouterFragment();
        meshTssUnplugRouterFragment.setArguments(bundle);
        return meshTssUnplugRouterFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public pc q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return pc.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f77875o.z3();
        this.f77875o.a3(true);
    }

    /* access modifiers changed from: protected */
    public void u1() {
        TextView textView;
        String str;
        j1(((pc) this.f21616j).f84423d.f22378b);
        ((pc) this.f21616j).f84423d.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((pc) this.f21616j).f84423d.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        OnboardingDeviceModel fromModelOrDefault = OnboardingDeviceModel.fromModelOrDefault(this.f77876p.b().getTssApDevice().getDeviceModel());
        if (this.f77876p.b().getTssReDeviceList() == null || this.f77876p.b().getTssReDeviceList().isEmpty()) {
            textView = ((pc) this.f21616j).f84424e;
            str = getString(R.string.tss_v2_mesh_unplug_router_tip1, fromModelOrDefault.getFullModelDisplay());
        } else {
            textView = ((pc) this.f21616j).f84424e;
            str = getString(R.string.tss_v2_mesh_unplug_router_tip2, fromModelOrDefault.getFullModelDisplay());
        }
        textView.setText(str);
        ((pc) this.f21616j).f84421b.setOnClickListener(new a(this));
        T t10 = this.f21616j;
        g.x(((pc) t10).f84423d.f22378b, ((pc) t10).f84425f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
