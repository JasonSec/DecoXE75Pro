package com.tplink.tpm5.component.quicksetup.view.ap.step.connectguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.entrance.ocr.OcrAnalyzeResult;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.jb;
import sb.c;

public class MeshOcrResultFragment extends MeshOnboardingBaseFragment<jb, a> {

    /* renamed from: r  reason: collision with root package name */
    private OcrAnalyzeResult f76715r;

    /* renamed from: s  reason: collision with root package name */
    private c f76716s;

    private void F1() {
        this.f77875o.L3(this.f76715r.getDeviceModelAbbr(), this.f76715r.getSsid(), this.f76715r.getPassword());
        OcrAnalyzeResult ocrAnalyzeResult = this.f76715r;
        if (!(ocrAnalyzeResult == null || ocrAnalyzeResult.getOnboardingDeviceModel() == null || this.f76715r.getOnboardingDeviceModel().isWifiOnboardingPreferred())) {
            this.f77876p.b().setSwitchBle();
            d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.Z(this.f77876p);
            }
        }
        d<MeshOnboardingCriteria> dVar2 = this.f77877q;
        if (dVar2 != null) {
            dVar2.l();
        }
    }

    private void G1() {
        g.g(((jb) this.f21616j).f82899b).r(new m(this));
        T t10 = this.f21616j;
        g.x(((jb) t10).f82905h.f22378b, ((jb) t10).f82904g);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H1() {
        return g.s((String) ((jb) this.f21616j).f82901d.getText(), (String) ((jb) this.f21616j).f82903f.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f76716s == null) {
            this.f76716s = new c();
        }
        if (!this.f76716s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/connectguide/MeshOcrResultFragment", "lambda$initView$0", new Object[]{view}))) {
            p.t().e1(a.C0470a.R3, this.f76715r.getDeviceModelAbbr(), this.f76715r, true);
            F1();
        }
    }

    @NonNull
    public static MeshOcrResultFragment J1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshOcrResultFragment meshOcrResultFragment = new MeshOcrResultFragment();
        meshOcrResultFragment.setArguments(bundle);
        return meshOcrResultFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: E1 */
    public jb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return jb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        j1(((jb) this.f21616j).f82905h.f22378b);
        if (S0()) {
            G1();
        }
        super.g1();
    }

    public boolean m() {
        p.t().e1(a.C0470a.T3, this.f76715r.getDeviceModelAbbr(), this.f76715r, true);
        return super.m();
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return com.tplink.tpm5.component.quicksetup.viewmodel.common.a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        this.f76715r = this.f77876p.b().getOcrAnalyzeResult();
    }

    /* access modifiers changed from: protected */
    public void u1() {
        ((jb) this.f21616j).f82905h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((jb) this.f21616j).f82905h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        OcrAnalyzeResult ocrAnalyzeResult = this.f76715r;
        OnboardingDeviceModel onboardingDeviceModel = ocrAnalyzeResult != null ? ocrAnalyzeResult.getOnboardingDeviceModel() : null;
        if (onboardingDeviceModel != null) {
            ((jb) this.f21616j).f82904g.setText(getString(R.string.ocr_result_title, onboardingDeviceModel.getFullModelDisplay()));
            ((jb) this.f21616j).f82900c.setImageResource(onboardingDeviceModel.getDeviceLargeImageResource());
            ((jb) this.f21616j).f82901d.setText(onboardingDeviceModel.getFullModelDisplay());
            if (xd.b.i(this.f76715r.getDeviceMac())) {
                ((jb) this.f21616j).f82903f.setText(getString(R.string.common_deco_ssid_format, this.f76715r.getSsid()));
            } else {
                String replace = this.f76715r.getDeviceMac().replace("-", "");
                ((jb) this.f21616j).f82903f.setText(getString(R.string.common_deco_ssid_format, String.format("Deco_%s", new Object[]{replace.substring(replace.length() - 4)})));
            }
            ((jb) this.f21616j).f82902e.setOnClickListener(new n(this));
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
