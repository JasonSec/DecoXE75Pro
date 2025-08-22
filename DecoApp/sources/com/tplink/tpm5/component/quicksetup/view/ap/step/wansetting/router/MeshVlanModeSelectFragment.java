package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.router;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.quicksetup.adapter.d1;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.fq;

public class MeshVlanModeSelectFragment extends BaseMvvmModalSheet<fq> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f77498v2 = "selected_mode";
    private String V1 = "";

    /* renamed from: b2  reason: collision with root package name */
    private v f77499b2;

    /* renamed from: i2  reason: collision with root package name */
    private d1 f77500i2;

    private void A3() {
        this.f77499b2.I().j(getViewLifecycleOwner(), new v1(this));
    }

    private void v3() {
        if (getArguments() != null) {
            this.V1 = getArguments().getString("selected_mode");
        }
    }

    private void w3() {
        d1 d1Var = new d1(this.f77499b2.L());
        this.f77500i2 = d1Var;
        d1Var.j(this.V1);
        this.f77500i2.setHasStableIds(true);
        ((fq) this.Y).f81951b.setAdapter(this.f77500i2);
        ((fq) this.Y).f81951b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(TPModalBottomSheet tPModalBottomSheet) {
        this.f77499b2.C0(this.f77500i2.f());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(Integer num) {
        dismiss();
    }

    @NonNull
    public static MeshVlanModeSelectFragment z3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("selected_mode", str);
        MeshVlanModeSelectFragment meshVlanModeSelectFragment = new MeshVlanModeSelectFragment();
        meshVlanModeSelectFragment.setArguments(bundle);
        return meshVlanModeSelectFragment;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.vlan_iptv_profile_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        b2(new w1(this));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_vlan_mode_select));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        this.f77499b2.C0(this.f77500i2.f());
        return true;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77499b2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        v3();
        w3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: u3 */
    public fq G2(@NonNull View view, @Nullable Bundle bundle) {
        return fq.a(view);
    }
}
