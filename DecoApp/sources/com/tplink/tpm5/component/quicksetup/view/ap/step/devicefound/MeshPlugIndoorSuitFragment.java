package com.tplink.tpm5.component.quicksetup.view.ap.step.devicefound;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.gb;
import sb.c;

public class MeshPlugIndoorSuitFragment extends MeshOnboardingBaseFragment<gb, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76749r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f76749r == null) {
            this.f76749r = new c();
        }
        if (!this.f76749r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/devicefound/MeshPlugIndoorSuitFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.y(Integer.valueOf(MeshOnboardingActivity.f76508v1), (Intent) null);
        }
    }

    @NonNull
    public static MeshPlugIndoorSuitFragment F1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.l(bundle, bVar);
        MeshPlugIndoorSuitFragment meshPlugIndoorSuitFragment = new MeshPlugIndoorSuitFragment();
        meshPlugIndoorSuitFragment.setArguments(bundle);
        return meshPlugIndoorSuitFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: D1 */
    public gb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return gb.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return a.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((gb) this.f21616j).f82090g.f22378b);
        ((gb) this.f21616j).f82090g.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((gb) this.f21616j).f82090g.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((gb) this.f21616j).f82089f.setText(R.string.onboarding_plug_in_indoor_decos_title);
        ((gb) this.f21616j).f82086c.setVisibility(8);
        ((gb) this.f21616j).f82087d.setVisibility(8);
        ((gb) this.f21616j).f82088e.setImageResource(R.mipmap.ill_onboarding_replug_indoor);
        ((gb) this.f21616j).f82085b.setText(R.string.onboarding_the_led_is_pulsing_blue);
        ((gb) this.f21616j).f82085b.setOnClickListener(new j(this));
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
