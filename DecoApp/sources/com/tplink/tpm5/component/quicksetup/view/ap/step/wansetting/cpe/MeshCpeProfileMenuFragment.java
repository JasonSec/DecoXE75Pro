package com.tplink.tpm5.component.quicksetup.view.ap.step.wansetting.cpe;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import com.tplink.tpm5.component.quicksetup.adapter.r;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetBean;
import com.tplink.tpm5.component.quicksetup.repository.bo.InternetCpeBean;
import com.tplink.tpm5.component.quicksetup.viewmodel.ap.v;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.t0;
import com.tplink.tpm5.component.quicksetup.viewmodel.common.u0;
import gk.xp;
import sb.c;
import sb.d;

public class MeshCpeProfileMenuFragment extends BaseMvvmModalSheet<xp> {
    private t0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private v f77248b2;

    /* renamed from: i2  reason: collision with root package name */
    private View.OnClickListener f77249i2;

    /* renamed from: v2  reason: collision with root package name */
    private CpeProfileBean f77250v2;

    /* renamed from: w2  reason: collision with root package name */
    private r f77251w2;

    /* renamed from: x2  reason: collision with root package name */
    private c f77252x2;

    private void A3() {
        int i10 = 0;
        if (this.f77248b2.s().f() != null && this.f77248b2.s().f().booleanValue()) {
            ((xp) this.Y).f86484b.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
            ((xp) this.Y).f86484b.setEnabled(false);
        }
        TPUnderlineButton tPUnderlineButton = ((xp) this.Y).f86484b;
        if (this.f77248b2.a0()) {
            i10 = 4;
        }
        tPUnderlineButton.setVisibility(i10);
        ((xp) this.Y).f86484b.setOnClickListener(new a(this));
        r rVar = new r(this.f77250v2.getId(), this.f77248b2.j());
        this.f77251w2 = rVar;
        rVar.setHasStableIds(true);
        ((xp) this.Y).f86486d.setAdapter(this.f77251w2);
        ((xp) this.Y).f86486d.setItemAnimator((RecyclerView.ItemAnimator) null);
        this.f77251w2.i(new b(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(boolean z10) {
        if (z10) {
            this.f77248b2.O0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f77252x2 == null) {
            this.f77252x2 = new c();
        }
        if (!this.f77252x2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeProfileMenuFragment", "lambda$initView$0", new Object[]{view}))) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f77252x2 == null) {
            this.f77252x2 = new c();
        }
        if (!this.f77252x2.b(d.b("com/tplink/tpm5/component/quicksetup/view/ap/step/wansetting/cpe/MeshCpeProfileMenuFragment", "lambda$initView$1", new Object[]{view}))) {
            dismiss();
            View.OnClickListener onClickListener = this.f77249i2;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(k kVar) {
        if (kVar != null && kVar.j() && kVar.c() != null && ((InternetBean) kVar.c()).getCpeWan() != null) {
            InternetCpeBean cpeWan = ((InternetBean) kVar.c()).getCpeWan();
            Integer valueOf = Integer.valueOf(cpeWan.getAutoDetectProfileId() == null ? -1 : cpeWan.getAutoDetectProfileId().intValue());
            this.f77248b2.M0(cpeWan.getProfiles());
            this.f77248b2.T(valueOf, true, cpeWan.getDefaultPdpType());
            this.f77251w2.j(this.f77248b2.j());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            ((xp) this.Y).f86484b.setText(R.string.quicksetup_isp_profile_no_need_update_tips);
            ((xp) this.Y).f86484b.setEnabled(false);
        }
    }

    @NonNull
    public static MeshCpeProfileMenuFragment G3() {
        Bundle bundle = new Bundle();
        MeshCpeProfileMenuFragment meshCpeProfileMenuFragment = new MeshCpeProfileMenuFragment();
        meshCpeProfileMenuFragment.setArguments(bundle);
        return meshCpeProfileMenuFragment;
    }

    private void I3() {
        this.f77248b2.q().j(getViewLifecycleOwner(), new d(this));
        this.f77248b2.s().j(getViewLifecycleOwner(), new e(this));
    }

    private void y3() {
        MeshIspProfileUpdateFragment F3 = MeshIspProfileUpdateFragment.F3(this.f77248b2.v().d(), 0, this.V1.U0(), this.V1.B0());
        F3.H3(new c(this));
        F3.show(getParentFragmentManager(), MeshIspProfileUpdateFragment.class.getName());
    }

    private void z3() {
        this.f77248b2.V(this.V1.B0());
        this.f77250v2 = this.f77248b2.k();
    }

    public void H3(View.OnClickListener onClickListener) {
        this.f77249i2 = onClickListener;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        C2(Integer.valueOf(R.string.cpe_profile_carrier));
        o2(Integer.valueOf(R.string.common_done));
        S1(Integer.valueOf(R.layout.sheet_mesh_ap_onboarding_cpe_profile_menu));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f77248b2 = (v) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(v.class);
        this.V1 = (t0) new w0((a1) requireActivity(), (w0.b) new u0(requireActivity())).a(t0.class);
        z3();
        A3();
        I3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public xp G2(@NonNull View view, @Nullable Bundle bundle) {
        return xp.a(view);
    }
}
