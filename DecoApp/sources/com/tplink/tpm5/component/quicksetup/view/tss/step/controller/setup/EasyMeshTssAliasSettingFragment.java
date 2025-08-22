package com.tplink.tpm5.component.quicksetup.view.tss.step.controller.setup;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.i0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.b;
import gk.yb;
import java.util.List;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;

public class EasyMeshTssAliasSettingFragment extends MeshOnboardingBaseFragment<yb, i0> {

    /* renamed from: r  reason: collision with root package name */
    private static final String f78443r = "pag/onboarding/easymesh/easy_mesh_agent_setup.pag";

    /* renamed from: s  reason: collision with root package name */
    private static final int f78444s = 3;

    /* renamed from: t  reason: collision with root package name */
    private static final int f78445t = 0;

    private Bitmap E1() {
        return BitmapFactory.decodeResource(getResources(), this.f77875o.u0());
    }

    private Bitmap F1() {
        return (((i0) this.f77872l).o().size() == 1 || I1()) ? TPResUpdateUtils.e(requireContext(), b.f(((i0) this.f77872l).o().get(0))) : BitmapFactory.decodeResource(getResources(), R.mipmap.ic_device_router);
    }

    private void G1() {
        if (this.f77877q != null) {
            this.f77877q.g(EasyMeshTssAliasFailedFragment.Q1(this.f77876p), EasyMeshTssAliasFailedFragment.class.getName());
        }
    }

    private void H1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    private boolean I1() {
        List<DiscoveredDeviceAliasBean> o10 = ((i0) this.f77872l).o();
        if (o10.size() <= 1) {
            return false;
        }
        String deviceModel = o10.get(0).getDeviceModel();
        for (DiscoveredDeviceAliasBean deviceModel2 : o10) {
            if (!Objects.equals(deviceModel, deviceModel2.getDeviceModel())) {
                return false;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            H1();
        } else {
            G1();
        }
    }

    @NonNull
    public static EasyMeshTssAliasSettingFragment K1(com.tplink.tpm5.component.onboarding.flow.b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAliasSettingFragment easyMeshTssAliasSettingFragment = new EasyMeshTssAliasSettingFragment();
        easyMeshTssAliasSettingFragment.setArguments(bundle);
        return easyMeshTssAliasSettingFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public yb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return yb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<i0> r1() {
        return i0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((yb) this.f21616j).f86662g.f22378b);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((yb) this.f21616j).f86662g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        PAGFile R = ExtensionsKt.R(requireContext(), f78443r);
        R.replaceImage(3, PAGImage.FromBitmap(E1()));
        R.replaceImage(0, PAGImage.FromBitmap(F1()));
        ((yb) this.f21616j).f86660e.setComposition(R);
        ((yb) this.f21616j).f86660e.setRepeatCount(0);
        g7.b bVar = this.f21617k;
        PAGView pAGView = ((yb) this.f21616j).f86660e;
        Objects.requireNonNull(pAGView);
        bVar.post(new a(pAGView));
        ((yb) this.f21616j).f86659d.setVisibility(0);
        ((yb) this.f21616j).f86657b.setText(R.string.easy_mesh_setup_look_for_device);
        ((yb) this.f21616j).f86659d.setText(R.string.easy_mesh_setup_look_for_device_tip1);
        ((i0) this.f77872l).j();
        T t10 = this.f21616j;
        g.x(((yb) t10).f86662g.f22378b, ((yb) t10).f86657b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((i0) this.f77872l).n().j(getViewLifecycleOwner(), new e(this));
    }
}
