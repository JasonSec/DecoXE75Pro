package com.tplink.tpm5.component.quicksetup.view.re.step.tss;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasSettingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.re.s0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.yb;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class MeshReTssAliasSettingFragment extends MeshDeviceAliasSettingBaseFragment<s0> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f78378s = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    private void K1() {
        if (this.f77877q != null) {
            this.f77877q.g(MeshReTssAliasFailedFragment.O1(this.f77876p), MeshReTssAliasFailedFragment.class.getName());
        }
    }

    private void L1() {
        this.f77876p.b().setHasPoeDevice(((s0) this.f77872l).t());
        this.f77876p.b().setHasOutdoorDevice(((s0) this.f77872l).s());
        this.f77876p.b().setDeviceAliasList(((s0) this.f77872l).q());
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.Z(this.f77876p);
            this.f77877q.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            L1();
        } else {
            K1();
        }
    }

    @NonNull
    public static MeshReTssAliasSettingFragment O1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshReTssAliasSettingFragment meshReTssAliasSettingFragment = new MeshReTssAliasSettingFragment();
        meshReTssAliasSettingFragment.setArguments(bundle);
        return meshReTssAliasSettingFragment;
    }

    /* access modifiers changed from: protected */
    public int E1() {
        return ((s0) this.f77872l).p().size() == 1 ? OnboardingDeviceModel.fromModelOrDefault(((s0) this.f77872l).p().get(0).getDeviceModel()).getCategoryImageResource() : R.mipmap.ill_general_deco_style;
    }

    /* access modifiers changed from: protected */
    public void G1() {
        ((yb) this.f21616j).f86657b.setText(R.string.deco_tss_sync_settings);
    }

    /* access modifiers changed from: protected */
    public void H1() {
        ((s0) this.f77872l).j();
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        PAGFile R = ExtensionsKt.R(requireContext(), f78378s);
        if (((s0) this.f77872l).p() == null || ((s0) this.f77872l).p().size() != 1 || ((s0) this.f77872l).p().get(0) == null) {
            R.replaceImage(0, PAGImage.FromBitmap(D1()));
        } else {
            TPResUpdateUtils.c(requireContext(), com.tplink.tpm5.util.extensions.b.f(((s0) this.f77872l).p().get(0)), new b(R));
        }
        ((yb) this.f21616j).f86660e.setComposition(R);
        ((yb) this.f21616j).f86660e.setRepeatCount(0);
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView);
        bVar.post(new a(pAGView));
        H1();
        G1();
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((s0) this.f77872l).n().j(getViewLifecycleOwner(), new a(this));
    }
}
