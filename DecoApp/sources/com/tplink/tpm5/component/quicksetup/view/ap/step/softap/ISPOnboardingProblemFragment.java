package com.tplink.tpm5.component.quicksetup.view.ap.step.softap;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.a;
import gk.da;
import sb.c;
import sb.d;

public class ISPOnboardingProblemFragment extends MeshOnboardingBaseFragment<da, a> {

    /* renamed from: r  reason: collision with root package name */
    private boolean f77159r;

    /* renamed from: s  reason: collision with root package name */
    private View.OnClickListener f77160s;

    /* renamed from: t  reason: collision with root package name */
    private c f77161t;

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(View view) {
        if (this.f77161t == null) {
            this.f77161t = new c();
        }
        if (!this.f77161t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/softap/ISPOnboardingProblemFragment", "lambda$initView$0", new Object[]{view}))) {
            m();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        View.OnClickListener onClickListener;
        if (this.f77161t == null) {
            this.f77161t = new c();
        }
        if (!this.f77161t.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/softap/ISPOnboardingProblemFragment", "lambda$initView$1", new Object[]{view})) && (onClickListener = this.f77160s) != null) {
            onClickListener.onClick(view);
        }
    }

    @NonNull
    public static ISPOnboardingProblemFragment H1(b<MeshOnboardingCriteria> bVar, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.T, z10);
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        ISPOnboardingProblemFragment iSPOnboardingProblemFragment = new ISPOnboardingProblemFragment();
        iSPOnboardingProblemFragment.setArguments(bundle);
        return iSPOnboardingProblemFragment;
    }

    /* access modifiers changed from: protected */
    /* renamed from: E1 */
    public da q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return da.d(layoutInflater, viewGroup, false);
    }

    public void I1(View.OnClickListener onClickListener) {
        this.f77160s = onClickListener;
    }

    public void onResume() {
        super.onResume();
        sk.c.k().y(this.f77159r ? a.d.f59613v0 : a.d.f59619w0);
    }

    /* access modifiers changed from: protected */
    public Class<com.tplink.tpm5.component.quicksetup.viewmodel.common.a> r1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null && getArguments().containsKey(com.tplink.tpm5.component.quicksetup.view.common.c.T)) {
            this.f77159r = getArguments().getBoolean(com.tplink.tpm5.component.quicksetup.view.common.c.T, true);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        int i10;
        Button button;
        ((da) this.f21616j).f81276h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((da) this.f21616j).f81276h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((da) this.f21616j).f81276h.f22378b.setNavigationOnClickListener(new a(this));
        if (this.f77159r) {
            ((da) this.f21616j).f81271c.setText(R.string.isp_network_bind_failed_tip);
            button = ((da) this.f21616j).f81270b;
            i10 = R.string.common_try_again;
        } else {
            ((da) this.f21616j).f81271c.setText(R.string.isp_onboarding_restart_tip);
            button = ((da) this.f21616j).f81270b;
            i10 = R.string.quicksetup_create_network_category_nor_right_ap_start;
        }
        button.setText(i10);
        ((da) this.f21616j).f81274f.setImageResource(this.f77873m.getCategoryImageResource());
        ((da) this.f21616j).f81270b.setOnClickListener(new b(this));
        T t10 = this.f21616j;
        g.x(((da) t10).f81276h.f22378b, ((da) t10).f81272d);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
