package com.tplink.tpm5.component.quicksetup.view.easymesh.step.controlleralias;

import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.s0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import g7.b;
import gk.p9;
import java.util.Objects;
import org.libpag.PAGFile;
import org.libpag.PAGImage;
import org.libpag.PAGView;
import sb.c;

public class EasyMeshAliasSettingFragment extends MeshOnboardingBaseFragment<p9, s0> {

    /* renamed from: s  reason: collision with root package name */
    private static final String f78058s = "pag/onboarding/softap/mesh_onboarding_device_communication.pag";

    /* renamed from: r  reason: collision with root package name */
    private c f78059r;

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78059r == null) {
            this.f78059r = new c();
        }
        if (!this.f78059r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasSettingFragment", "lambda$initView$1", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(Integer num) {
        if (num.intValue() == 0) {
            M1();
        } else {
            L1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78059r == null) {
            this.f78059r = new c();
        }
        if (!this.f78059r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasSettingFragment", "lambda$showFailedView$3", new Object[]{view}))) {
            ((s0) this.f77872l).C();
            ((p9) this.f21616j).f84402i.setVisibility(8);
            ((p9) this.f21616j).f84397d.setVisibility(0);
            g.b(((p9) this.f21616j).f84395b);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78059r == null) {
            this.f78059r = new c();
        }
        if (!this.f78059r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/controlleralias/EasyMeshAliasSettingFragment", "lambda$showSuccessView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.l();
        }
    }

    private void L1() {
        ((p9) this.f21616j).f84397d.setVisibility(8);
        ((p9) this.f21616j).f84402i.setVisibility(0);
        ((p9) this.f21616j).f84405l.getRoot().setVisibility(0);
        ((p9) this.f21616j).f84401h.setText(R.string.easy_mesh_setup_failed_set_location);
        ((p9) this.f21616j).f84404k.setImageResource(R.drawable.svg_cross_circle_error_40_40);
        ((p9) this.f21616j).f84400g.setVisibility(8);
        ((p9) this.f21616j).f84396c.setText(R.string.common_try_again);
        ((p9) this.f21616j).f84396c.setOnClickListener(new g(this));
        ((p9) this.f21616j).f84403j.setVisibility(0);
        g.b(((p9) this.f21616j).f84401h);
    }

    private void M1() {
        ((p9) this.f21616j).f84397d.setVisibility(8);
        ((p9) this.f21616j).f84402i.setVisibility(0);
        ((p9) this.f21616j).f84405l.getRoot().setVisibility(4);
        ((p9) this.f21616j).f84401h.setText(R.string.smart_iot_device_onboarding_success_title);
        ((p9) this.f21616j).f84404k.setImageResource(R.mipmap.ic_iot_onboarding_success);
        ((p9) this.f21616j).f84400g.setVisibility(0);
        ((p9) this.f21616j).f84396c.setText(R.string.common_next);
        ((p9) this.f21616j).f84396c.setOnClickListener(new e(this));
        ((p9) this.f21616j).f84403j.setVisibility(8);
        ((p9) this.f21616j).f84398e.setVisibility(4);
        ((p9) this.f21616j).f84398e.freeCache();
        ((p9) this.f21616j).f84398e.stop();
        g.b(((p9) this.f21616j).f84401h);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G1 */
    public p9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return p9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        return a.d.f59626x1;
    }

    /* access modifiers changed from: protected */
    public void h1() {
        super.h1();
        if (getContext() != null) {
            PAGFile R = ExtensionsKt.R(getContext(), f78058s);
            R.replaceImage(0, PAGImage.FromBitmap(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_device_router)));
            ((p9) this.f21616j).f84398e.setComposition(R);
            ((p9) this.f21616j).f84398e.setRepeatCount(0);
            b bVar = this.f21617k;
            PAGView pAGView = ((p9) this.f21616j).f84398e;
            Objects.requireNonNull(pAGView);
            bVar.post(new com.tplink.apps.feature.smart.onboarding.view.step.deviceconnect.a(pAGView));
            ((s0) this.f77872l).C();
        }
    }

    /* access modifiers changed from: protected */
    public Class<s0> r1() {
        return s0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((p9) this.f21616j).f84405l.f22378b);
        ((p9) this.f21616j).f84405l.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((p9) this.f21616j).f84405l.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((p9) this.f21616j).f84395b.setText(R.string.mesh_onboarding_apply_settings);
        ((p9) this.f21616j).f84403j.setOnClickListener(new h(this));
        T t10 = this.f21616j;
        g.x(((p9) t10).f84405l.f22378b, ((p9) t10).f84395b);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        ((s0) this.f77872l).m().j(getViewLifecycleOwner(), new f(this));
    }
}
