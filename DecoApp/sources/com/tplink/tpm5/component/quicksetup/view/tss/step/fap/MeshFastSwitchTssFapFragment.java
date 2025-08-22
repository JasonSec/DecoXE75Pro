package com.tplink.tpm5.component.quicksetup.view.tss.step.fap;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.data.tss.model.TssDeviceBean;
import com.tplink.tpm5.component.onboarding.flow.OnboardingStep;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.repository.bo.QsNickNameBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.result.QsMasterResult;
import com.tplink.tpm5.component.quicksetup.view.fastswitch.step.setfap.MeshFastSwitchFapFragment;
import com.tplink.tpm5.component.quicksetup.view.tss.flow.e;
import com.tplink.tpm5.component.quicksetup.viewmodel.fastswitch.v;

public class MeshFastSwitchTssFapFragment extends MeshFastSwitchFapFragment {
    private TssDeviceBean E;

    @NonNull
    private QsNickNameBean w2() {
        String str;
        QsNickNameBean qsNickNameBean = new QsNickNameBean();
        qsNickNameBean.setDeviceId(this.E.getDeviceId());
        if ("custom".equals(((v) this.f77872l).l1())) {
            qsNickNameBean.setNickname("custom");
            str = ((v) this.f77872l).k1();
        } else {
            qsNickNameBean.setNickname(((v) this.f77872l).l1());
            str = null;
        }
        qsNickNameBean.setCustomNickname(str);
        return qsNickNameBean;
    }

    /* access modifiers changed from: private */
    public void y2(int i10) {
        if (i10 != -1001) {
            if (i10 == -1) {
                i10 = 1;
            } else {
                q2();
                ((v) this.f77872l).T1((long) i10, f2());
                return;
            }
        }
        x2(i10);
    }

    @NonNull
    public static MeshFastSwitchTssFapFragment z2(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshFastSwitchTssFapFragment meshFastSwitchTssFapFragment = new MeshFastSwitchTssFapFragment();
        meshFastSwitchTssFapFragment.setArguments(bundle);
        return meshFastSwitchTssFapFragment;
    }

    /* access modifiers changed from: protected */
    public String U1() {
        return this.E.getDeviceModel();
    }

    /* access modifiers changed from: protected */
    public void V1() {
        p2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchTssFapErrorFragment.M1(true, false, false, this.f77876p), MeshFastSwitchTssFapErrorFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void X1(boolean z10, boolean z11, boolean z12) {
        p2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchTssFapErrorFragment.M1(z10, z11, z12, this.f77876p), MeshFastSwitchTssFapErrorFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public boolean e2() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void q2() {
        if (this.f77877q != null) {
            s2();
            QsMasterResult masterResult = this.f77876p.b().getMasterResult();
            masterResult.setMasterDeviceId(this.E.getDeviceId());
            this.f77876p.b().setMasterResult(masterResult);
            this.f77876p.b().setDeviceModel(OnboardingDeviceModel.fromModelOrDefault(this.E.getDeviceModel()));
            this.f77877q.Z(this.f77876p);
            this.f77875o.q3();
            this.f77875o.r3();
            this.f77875o.h3(this.f77876p.b().getMasterResult());
        }
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (this.f77877q != null) {
            e eVar = new e();
            eVar.q(3, OnboardingStep.WIFI_CONNECT);
            this.f77877q.G(eVar);
        }
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.E = this.f77876p.b().getTssApDevice();
        QsNickNameBean w22 = w2();
        this.f77876p.b().setNickNameBean(w22);
        ((v) this.f77872l).u1(this.E.getDeviceId(), w22);
        if (this.f77875o.G1()) {
            ((v) this.f77872l).U1(this.E, this.f77876p.b().getTssDeviceList());
        } else {
            ((v) this.f77872l).S1(this.f77876p.b().getTssDeviceList());
        }
    }

    /* access modifiers changed from: protected */
    public void x2(int i10) {
        p2();
        if (this.f77877q != null) {
            this.f77877q.g(MeshFastSwitchTssFapErrorFragment.L1(i10, this.f77876p), MeshFastSwitchTssFapErrorFragment.class.getName());
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        super.z1();
        ((v) this.f77872l).f1().j(getViewLifecycleOwner(), new a(this));
        ((v) this.f77872l).o1().j(getViewLifecycleOwner(), new b(this));
    }
}
