package com.tplink.tpm5.component.quicksetup.view.ap.step.comboguide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.fd;
import sb.c;

public class MeshComboGuideFragment extends MeshOnboardingBaseFragment<fd, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f76646r;

    private void E1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.l();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f76646r == null) {
            this.f76646r = new c();
        }
        if (!this.f76646r.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/comboguide/MeshComboGuideFragment", "lambda$initView$0", new Object[]{view}))) {
            E1();
        }
    }

    @NonNull
    public static MeshComboGuideFragment G1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        MeshComboGuideFragment meshComboGuideFragment = new MeshComboGuideFragment();
        meshComboGuideFragment.setArguments(bundle);
        return meshComboGuideFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public fd q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return fd.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((fd) this.f21616j).f81887f.f22378b);
        ((fd) this.f21616j).f81887f.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((fd) this.f21616j).f81887f.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((fd) this.f21616j).f81884c.setImageResource(this.f77873m.getComboPortImageResource());
        ((fd) this.f21616j).f81883b.setOnClickListener(new a(this));
        ((fd) this.f21616j).f81884c.setImageResource(this.f77873m.getComboPortImageResource());
        T t10 = this.f21616j;
        g.x(((fd) t10).f81887f.f22378b, ((fd) t10).f81886e);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
