package com.tplink.tpm5.component.quicksetup.view.tss.step.controller.setup;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.onboarding.flow.b;
import com.tplink.tpm5.component.onboarding.template.d;
import com.tplink.tpm5.component.quicksetup.bean.DiscoveredDeviceAliasBean;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingCriteria;
import com.tplink.tpm5.component.quicksetup.view.common.alias.MeshDeviceAliasFailedBaseFragment;
import com.tplink.tpm5.component.quicksetup.viewmodel.easymesh.i0;
import com.tplink.tpm5.component.smart.tss.utils.TPResUpdateUtils;
import gk.vb;
import java.util.List;
import kotlin.d1;
import x9.a;

public class EasyMeshTssAliasFailedFragment extends MeshDeviceAliasFailedBaseFragment<i0> {
    /* access modifiers changed from: private */
    public /* synthetic */ d1 P1(Drawable drawable) {
        ((vb) this.f21616j).f85925o.setImageDrawable(drawable);
        return null;
    }

    @NonNull
    public static EasyMeshTssAliasFailedFragment Q1(b<MeshOnboardingCriteria> bVar) {
        Bundle bundle = new Bundle();
        com.tplink.tpm5.component.onboarding.content.b.n(bundle, bVar);
        EasyMeshTssAliasFailedFragment easyMeshTssAliasFailedFragment = new EasyMeshTssAliasFailedFragment();
        easyMeshTssAliasFailedFragment.setArguments(bundle);
        return easyMeshTssAliasFailedFragment;
    }

    /* access modifiers changed from: protected */
    public List<DiscoveredDeviceAliasBean> F1() {
        return ((i0) this.f77872l).p();
    }

    /* access modifiers changed from: protected */
    public List<DiscoveredDeviceAliasBean> G1() {
        return ((i0) this.f77872l).q();
    }

    /* access modifiers changed from: protected */
    public void H1() {
        FeedBackWebActivity.g4(getActivity());
    }

    /* access modifiers changed from: protected */
    public void I1() {
        d<MeshOnboardingCriteria> dVar = this.f77877q;
        if (dVar != null) {
            dVar.e();
        }
        ((i0) this.f77872l).j();
    }

    /* access modifiers changed from: protected */
    public void K1() {
        String str;
        TPTextView tPTextView;
        int i10;
        TextView textView;
        super.K1();
        int size = F1().size();
        if (size == this.f77839r) {
            tPTextView = ((vb) this.f21616j).f85923m;
            str = getString(R.string.tss_v2_easy_mesh_controller_alias_all_failed, Integer.valueOf(size));
        } else {
            tPTextView = ((vb) this.f21616j).f85923m;
            str = getString(R.string.tss_v2_easy_mesh_controller_alias_some_failed, Integer.valueOf(size), Integer.valueOf(this.f77839r));
        }
        tPTextView.setText(str);
        if (size > 1) {
            textView = ((vb) this.f21616j).f85915e;
            i10 = R.string.tss_v2_easy_mesh_controller_alias_failed_tip_2;
        } else {
            textView = ((vb) this.f21616j).f85915e;
            i10 = R.string.tss_v2_easy_mesh_controller_alias_failed_tip_1;
        }
        textView.setText(i10);
    }

    /* access modifiers changed from: protected */
    public void L1() {
        super.L1();
        if (a.c(this.f77876p.b().getTssDeviceList())) {
            TPResUpdateUtils.d(((vb) this.f21616j).f85925o.getContext(), com.tplink.tpm5.util.extensions.b.b(this.f77876p.b().getTssDeviceList().get(0)), new a(this));
        } else {
            ((vb) this.f21616j).f85925o.setImageResource(R.mipmap.ic_device_router);
        }
    }

    /* access modifiers changed from: protected */
    public Class<i0> r1() {
        return i0.class;
    }
}
