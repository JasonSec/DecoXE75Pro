package com.tplink.tpm5.component.quicksetup.view.easymesh.step.prepare;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshInfoBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.s9;
import nk.b;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import sb.c;
import sb.d;

public class EasyMeshPreparingSetupFragment extends MeshOnboardingBaseFragment<s9, o> {

    /* renamed from: s  reason: collision with root package name */
    private static final long f78097s = 120000;

    /* renamed from: t  reason: collision with root package name */
    private static final String f78098t = "pag/onboarding/easymesh/easy_mesh_agent_guide.pag";

    /* renamed from: u  reason: collision with root package name */
    private static final int f78099u = 5;

    /* renamed from: v  reason: collision with root package name */
    private static final int f78100v = 13;

    /* renamed from: w  reason: collision with root package name */
    private static final String f78101w = "pag/onboarding/wifisetting/mesh_onboarding_creating_network.pag";

    /* renamed from: r  reason: collision with root package name */
    private c f78102r;

    /* access modifiers changed from: private */
    public void H1(Boolean bool) {
        if (bool == null) {
            ((s9) this.f21616j).f85234b.setEnabled(false);
            ((s9) this.f21616j).f85234b.setInProgress(true);
            return;
        }
        ((s9) this.f21616j).f85234b.setEnabled(true);
        ((s9) this.f21616j).f85234b.O();
        if (bool.booleanValue()) {
            I1();
        } else {
            b.D(getString(R.string.dashboard_delete_this_network_failed), ((s9) this.f21616j).getRoot().getRootView());
        }
    }

    private void I1() {
        ((s9) this.f21616j).f85244l.f22378b.setNavigationIcon((Drawable) null);
        ((s9) this.f21616j).f85239g.setVisibility(8);
        ((s9) this.f21616j).f85234b.setVisibility(8);
        ((s9) this.f21616j).f85243k.setVisibility(0);
        N1(f78101w);
        this.f21617k.postDelayed(new c(this), f78097s);
        g.b(((s9) this.f21616j).f85242j);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshDeviceLedGuideFragment.H1(this.f77876p), MeshDeviceLedGuideFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        if (this.f78102r == null) {
            this.f78102r = new c();
        }
        if (!this.f78102r.b(d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/prepare/EasyMeshPreparingSetupFragment", "lambda$initView$0", new Object[]{view}))) {
            GenericDevice C = ((o) this.f77872l).C();
            MeshInfoBean A0 = this.f77875o.A0();
            A0.setSsidWifiOnBoarding(com.tplink.tpm5.component.quicksetup.view.common.d.c(C.getDeviceMac()));
            A0.setPasswordWifiOnBoarding(ld.b.f(C));
            ((o) this.f77872l).S();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L1(DialogInterface dialogInterface, int i10) {
        com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76510x1), (Intent) null);
        }
        dialogInterface.dismiss();
    }

    @NonNull
    public static EasyMeshPreparingSetupFragment M1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshPreparingSetupFragment easyMeshPreparingSetupFragment = new EasyMeshPreparingSetupFragment();
        easyMeshPreparingSetupFragment.setArguments(bundle);
        return easyMeshPreparingSetupFragment;
    }

    private void N1(String str) {
        PAGFile R = ExtensionsKt.R(requireContext(), str);
        PAGImage FromBitmap = PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), q1()));
        R.replaceImage(5, FromBitmap);
        R.replaceImage(13, FromBitmap);
        ((s9) this.f21616j).f85240h.setComposition(R);
        ((s9) this.f21616j).f85240h.setRepeatCount(0);
        ((s9) this.f21616j).f85240h.play();
    }

    /* access modifiers changed from: protected */
    public void B1() {
        new x2.b(requireContext()).m(R.string.quicksetup_quit_message).B(R.string.common_yes, new d(this)).r(R.string.common_no, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: G1 */
    public s9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return s9.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        if (((s9) this.f21616j).f85234b.getVisibility() != 0) {
            return super.m();
        }
        B1();
        return true;
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((s9) this.f21616j).f85244l.f22378b);
        N1(f78098t);
        ((s9) this.f21616j).f85234b.setOnClickListener(new b(this));
        g.g(((s9) this.f21616j).f85238f).t();
        T t10 = this.f21616j;
        g.x(((s9) t10).f85244l.f22378b, ((s9) t10).f85238f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((o) this.f77872l).w().j(getViewLifecycleOwner(), new a(this));
    }
}
