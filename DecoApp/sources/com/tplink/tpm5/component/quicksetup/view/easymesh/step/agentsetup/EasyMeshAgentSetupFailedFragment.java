package com.tplink.tpm5.component.quicksetup.view.easymesh.step.agentsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.o;
import gk.n9;
import sb.c;

public class EasyMeshAgentSetupFailedFragment extends MeshOnboardingBaseFragment<n9, o> {

    /* renamed from: t  reason: collision with root package name */
    public static final int f78040t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f78041u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f78042v = 3;

    /* renamed from: w  reason: collision with root package name */
    private static final String f78043w = "EXTRA_ERROR_CODE";

    /* renamed from: r  reason: collision with root package name */
    private int f78044r = 1;

    /* renamed from: s  reason: collision with root package name */
    private c f78045s;

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78045s == null) {
            this.f78045s = new c();
        }
        if (!this.f78045s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/agentsetup/EasyMeshAgentSetupFailedFragment", "lambda$initView$0", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.e();
            ((o) this.f77872l).U();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f78045s == null) {
            this.f78045s = new c();
        }
        if (!this.f78045s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/agentsetup/EasyMeshAgentSetupFailedFragment", "lambda$initView$1", new Object[]{view}))) {
            FeedBackWebActivity.g4(getActivity());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        d<MeshOnboardingCriteria> dVar;
        if (this.f78045s == null) {
            this.f78045s = new c();
        }
        if (!this.f78045s.b(sb.d.b("com/tplink/tpm5/component/quicksetup/view/easymesh/step/agentsetup/EasyMeshAgentSetupFailedFragment", "lambda$initView$2", new Object[]{view})) && (dVar = this.f77877q) != null) {
            dVar.s();
        }
    }

    @NonNull
    public static EasyMeshAgentSetupFailedFragment J1(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f78043w, i10);
        EasyMeshAgentSetupFailedFragment easyMeshAgentSetupFailedFragment = new EasyMeshAgentSetupFailedFragment();
        easyMeshAgentSetupFailedFragment.setArguments(bundle);
        return easyMeshAgentSetupFailedFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: F1 */
    public n9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return n9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public String L0() {
        int i10 = this.f78044r;
        return i10 == 1 ? a.d.G1 : i10 == 2 ? a.d.H1 : i10 == 3 ? a.d.I1 : super.L0();
    }

    /* access modifiers changed from: protected */
    public Class<o> r1() {
        return o.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f78044r = getArguments().getInt(f78043w, 1);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((n9) this.f21616j).f83871h.f22378b);
        ((n9) this.f21616j).f83871h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((n9) this.f21616j).f83871h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((n9) this.f21616j).f83872i.setOnClickListener(new a(this));
        ((n9) this.f21616j).f83870g.setOnClickListener(new b(this));
        int i10 = this.f78044r;
        if (i10 == 3) {
            ((n9) this.f21616j).f83869f.setText(R.string.easy_mesh_agent_controller_not_support);
            ((n9) this.f21616j).f83865b.setText(R.string.easy_mesh_agent_failed_tip5);
            ((n9) this.f21616j).f83866c.setVisibility(8);
            ((n9) this.f21616j).f83867d.setVisibility(8);
            ((n9) this.f21616j).f83868e.setVisibility(8);
            ((n9) this.f21616j).f83872i.setText(R.string.quicksetup_device_inherit_exit_setup);
            ((n9) this.f21616j).f83872i.setOnClickListener(new c(this));
            ((n9) this.f21616j).f83870g.setVisibility(8);
        } else {
            if (i10 == 2) {
                ((n9) this.f21616j).f83869f.setText(R.string.easy_mesh_agent_setup_add_failed_title);
                ((n9) this.f21616j).f83865b.setText(R.string.trouble_shooting_do_the_following);
                ((n9) this.f21616j).f83866c.setText(R.string.easy_mesh_agent_failed_tip2);
                ((n9) this.f21616j).f83867d.setText(R.string.easy_mesh_agent_failed_tip3);
            } else {
                ((n9) this.f21616j).f83869f.setText(R.string.easy_mesh_agent_setup_not_found_title);
                ((n9) this.f21616j).f83865b.setText(R.string.trouble_shooting_do_the_following);
                ((n9) this.f21616j).f83866c.setText(R.string.easy_mesh_agent_failed_tip1);
                ((n9) this.f21616j).f83867d.setText(R.string.easy_mesh_agent_failed_tip2);
            }
            ((n9) this.f21616j).f83868e.setText(R.string.easy_mesh_agent_failed_tip4);
        }
        T t10 = this.f21616j;
        g.x(((n9) t10).f83871h.f22378b, ((n9) t10).f83869f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
