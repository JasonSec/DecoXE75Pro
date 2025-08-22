package com.tplink.tpm5.component.quicksetup.view.tss.step.agent.setup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.quicksetup.view.common.base.MeshOnboardingBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.a0;
import gk.n9;
import sb.c;
import sb.d;

public class EasyMeshTssAgentFailedFragment extends MeshOnboardingBaseFragment<n9, a0> {

    /* renamed from: t  reason: collision with root package name */
    private static final String f78411t = "EXTRA_HELP_GUIDE_PAGE";

    /* renamed from: r  reason: collision with root package name */
    private boolean f78412r;

    /* renamed from: s  reason: collision with root package name */
    private c f78413s;

    @NonNull
    private String G1() {
        return getString("Aginet".equals(((a0) this.f77872l).t()) ? R.string.mp_tss_v2_aginet_app_name : R.string.mp_tss_v2_tether_app_name);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(View view) {
        if (this.f78413s == null) {
            this.f78413s = new c();
        }
        if (!this.f78413s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/agent/setup/EasyMeshTssAgentFailedFragment", "lambda$initView$0", new Object[]{view})) && getActivity() != null) {
            getActivity().finish();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(View view) {
        if (this.f78413s == null) {
            this.f78413s = new c();
        }
        if (!this.f78413s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/agent/setup/EasyMeshTssAgentFailedFragment", "lambda$initView$1", new Object[]{view})) && this.f77877q != null) {
            ((a0) this.f77872l).N();
            this.f77877q.e();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(View view) {
        if (this.f78413s == null) {
            this.f78413s = new c();
        }
        if (!this.f78413s.b(d.b("com/tplink/tpm5/component/quicksetup/view/tss/step/agent/setup/EasyMeshTssAgentFailedFragment", "lambda$initView$2", new Object[]{view}))) {
            FeedBackWebActivity.g4(getActivity());
        }
    }

    @NonNull
    public static EasyMeshTssAgentFailedFragment K1(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(f78411t, z10);
        EasyMeshTssAgentFailedFragment easyMeshTssAgentFailedFragment = new EasyMeshTssAgentFailedFragment();
        easyMeshTssAgentFailedFragment.setArguments(bundle);
        return easyMeshTssAgentFailedFragment;
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: F1 */
    public n9 q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return n9.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public Class<a0> r1() {
        return a0.class;
    }

    /* access modifiers changed from: protected */
    public void t1() {
        if (getArguments() != null) {
            this.f78412r = getArguments().getBoolean(f78411t);
        }
    }

    /* access modifiers changed from: protected */
    public void u1() {
        j1(((n9) this.f21616j).f83871h.f22378b);
        ((n9) this.f21616j).f83871h.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((n9) this.f21616j).f83871h.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        if (this.f78412r) {
            ((n9) this.f21616j).f83869f.setText(getString(R.string.tss_v2_easy_mesh_agent_help_title, ((a0) this.f77872l).v()));
            ((n9) this.f21616j).f83865b.setText(getString(R.string.tss_v2_easy_mesh_agent_help_content, G1()));
            ((n9) this.f21616j).f83866c.setVisibility(8);
            ((n9) this.f21616j).f83867d.setVisibility(8);
            ((n9) this.f21616j).f83868e.setVisibility(8);
            ((n9) this.f21616j).f83872i.setText(R.string.common_done);
            ((n9) this.f21616j).f83872i.setOnClickListener(new a(this));
            ((n9) this.f21616j).f83870g.setVisibility(8);
        } else {
            ((n9) this.f21616j).f83869f.setText(R.string.easy_mesh_agent_setup_add_failed_title);
            ((n9) this.f21616j).f83865b.setText(R.string.trouble_shooting_do_the_following);
            ((n9) this.f21616j).f83866c.setText(R.string.easy_mesh_agent_failed_tip2);
            ((n9) this.f21616j).f83867d.setText(R.string.easy_mesh_agent_failed_tip3);
            ((n9) this.f21616j).f83868e.setText(R.string.easy_mesh_agent_failed_tip4);
            ((n9) this.f21616j).f83872i.setText(R.string.common_try_again);
            ((n9) this.f21616j).f83872i.setOnClickListener(new b(this));
            ((n9) this.f21616j).f83870g.setVisibility(0);
            ((n9) this.f21616j).f83870g.setOnClickListener(new c(this));
        }
        T t10 = this.f21616j;
        g.x(((n9) t10).f83871h.f22378b, ((n9) t10).f83869f);
    }

    /* access modifiers changed from: protected */
    public void z1() {
    }
}
