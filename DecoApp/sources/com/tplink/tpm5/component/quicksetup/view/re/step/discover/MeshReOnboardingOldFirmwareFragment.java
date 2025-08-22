package com.tplink.tpm5.component.quicksetup.view.re.step.discover;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.MeshOnboardingActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.pb;
import sb.c;
import sb.d;

public class MeshReOnboardingOldFirmwareFragment extends MeshOnboardingBaseFragment<pb, a> {

    /* renamed from: r  reason: collision with root package name */
    private c f78321r;

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(View view) {
        if (this.f78321r == null) {
            this.f78321r = new c();
        }
        if (!this.f78321r.b(d.b("com/tplink/tpm5/component/quicksetup/view/re/step/discover/MeshReOnboardingOldFirmwareFragment", "lambda$initView$0", new Object[]{view}))) {
            Intent intent = new Intent();
            intent.putExtra(com.tplink.tpm5.component.quicksetup.view.common.c.f77929g, true);
            com.tplink.tpm5.component.onboarding.template.d<MeshOnboardingCriteria> dVar = this.f77877q;
            if (dVar != null) {
                dVar.y(Integer.valueOf(MeshOnboardingActivity.f76505b2), intent);
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: D1 */
    public pb q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return pb.d(layoutInflater, viewGroup, false);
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
        j1(((pb) this.f21616j).f84418d.f22378b);
        ((pb) this.f21616j).f84418d.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((pb) this.f21616j).f84418d.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((pb) this.f21616j).f84419e.setOnClickListener(new q(this));
        g.g(((pb) this.f21616j).f84417c).t();
        T t10 = this.f21616j;
        g.x(((pb) t10).f84418d.f22378b, ((pb) t10).f84417c);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
