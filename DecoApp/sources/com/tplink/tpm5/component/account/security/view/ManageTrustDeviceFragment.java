package com.tplink.tpm5.component.account.security.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.cloud.bean.mfa.result.CandidateTerminalInfo;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.security.viewmodel.f;
import com.tplink.tpm5.component.account.security.viewmodel.v0;
import gk.rp;
import java.util.List;
import qf.h;
import sb.c;
import sb.d;
import x2.b;

public class ManageTrustDeviceFragment extends BaseMvvmModalSheet<rp> {
    private v0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private f f58812b2;

    /* renamed from: i2  reason: collision with root package name */
    private final List<CandidateTerminalInfo> f58813i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f58814v2;

    public ManageTrustDeviceFragment(List<CandidateTerminalInfo> list) {
        this.f58813i2 = list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(h hVar, View view) {
        if (this.f58814v2 == null) {
            this.f58814v2 = new c();
        }
        if (!this.f58814v2.b(d.b("com/tplink/tpm5/component/account/security/view/ManageTrustDeviceFragment", "lambda$initView$1", new Object[]{view}))) {
            this.V1.w0(hVar.h());
            this.f58812b2.A(hVar.h().size() + 1);
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f58814v2 == null) {
            this.f58814v2 = new c();
        }
        if (!this.f58814v2.b(d.b("com/tplink/tpm5/component/account/security/view/ManageTrustDeviceFragment", "lambda$initView$2", new Object[]{view}))) {
            D3(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(boolean z10, DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        if (z10) {
            dismiss();
        }
    }

    private void D3(boolean z10) {
        new b(requireContext()).d(false).m(R.string.mfa_manage_trusted_device_message).B(R.string.common_ok, new g1(this, z10)).O();
    }

    private void x3() {
        if (W0() != null) {
            W0().setFocusable(false);
            W0().setFocusableInTouchMode(false);
            W0().setImportantForAccessibility(4);
        }
        g.g(((rp) this.Y).f85075f).t();
        T t10 = this.Y;
        g.x(((rp) t10).f85073d, ((rp) t10).f85075f);
    }

    private void y3() {
        h hVar = new h(this.f58813i2);
        hVar.n(new d1(this));
        hVar.setHasStableIds(true);
        ((rp) this.Y).f85074e.setAdapter(hVar);
        ((rp) this.Y).f85074e.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((rp) this.Y).f85071b.setOnClickListener(new e1(this, hVar));
        ((rp) this.Y).f85076g.setOnClickListener(new f1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3() {
        D3(false);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_manage_trusted_device));
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (requireActivity() instanceof LoginGuideContainerActivity) {
            this.V1.F();
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f58812b2 = (f) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(f.class);
        this.V1 = (v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(v0.class);
        y3();
        x3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public rp G2(@NonNull View view, @Nullable Bundle bundle) {
        return rp.a(view);
    }
}
