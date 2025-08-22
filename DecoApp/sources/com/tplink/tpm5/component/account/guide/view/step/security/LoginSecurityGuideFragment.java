package com.tplink.tpm5.component.account.guide.view.step.security;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.BaseLoginGuideFragment;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.view.VerifyAccountFragment;
import com.tplink.tpm5.component.account.security.viewmodel.p;
import com.tplink.tpm5.component.account.security.viewmodel.v0;
import gk.ea;
import sb.c;
import sb.d;
import x2.b;

public class LoginSecurityGuideFragment extends BaseLoginGuideFragment<ea> {

    /* renamed from: k  reason: collision with root package name */
    private c f58505k;

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(View view) {
        if (this.f58505k == null) {
            this.f58505k = new c();
        }
        if (!this.f58505k.b(d.b("com/tplink/tpm5/component/account/guide/view/step/security/LoginSecurityGuideFragment", "lambda$initView$1", new Object[]{view}))) {
            v1(VerifyAccountFragment.Z3(OperationType.TURN_ON_2FA), VerifyAccountFragment.class.getSimpleName());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(View view) {
        if (this.f58505k == null) {
            this.f58505k = new c();
        }
        if (!this.f58505k.b(d.b("com/tplink/tpm5/component/account/guide/view/step/security/LoginSecurityGuideFragment", "lambda$initView$2", new Object[]{view}))) {
            F1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            u1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        u1();
    }

    private void F1() {
        new b(requireContext()).m(R.string.mfa_maybe_later_dialog).B(R.string.common_ok, new d(this)).O();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A1 */
    public ea q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return ea.d(layoutInflater, viewGroup, false);
    }

    public boolean m() {
        F1();
        return true;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        g.g(((ea) this.f28066b).f81608h).t();
        T t10 = this.f28066b;
        g.x(((ea) t10).f81603c.f22378b, ((ea) t10).f81608h);
    }

    /* access modifiers changed from: protected */
    public void r1() {
        j1(((ea) this.f28066b).f81603c.f22378b);
        ((ea) this.f28066b).f81603c.f22378b.setNavigationIcon((int) R.drawable.mp_svg_nav_cross);
        ((ea) this.f28066b).f81603c.f22378b.setNavigationContentDescription((int) R.string.talkback_close);
        ((ea) this.f28066b).f81604d.setOnClickListener(new b(this));
        ((ea) this.f28066b).f81602b.setOnClickListener(new c(this));
    }

    /* access modifiers changed from: protected */
    public void s1() {
        ((v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(v0.class)).M().j(getViewLifecycleOwner(), new a(this));
        ((p) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(p.class)).H();
    }
}
