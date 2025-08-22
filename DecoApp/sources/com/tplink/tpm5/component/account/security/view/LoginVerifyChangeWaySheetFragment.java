package com.tplink.tpm5.component.account.security.view;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.feedback.view.FeedBackWebActivity;
import com.tplink.tpm5.component.account.security.viewmodel.p;
import gk.zm;
import nk.b;
import sb.c;
import sb.d;

public class LoginVerifyChangeWaySheetFragment extends BaseMvvmModalSheet<zm> {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f58806x2 = "ALTERNATIVE_METHOD";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f58807y2 = "VERIFY_EMAIL";
    private int V1 = 1;

    /* renamed from: b2  reason: collision with root package name */
    private String f58808b2 = "";

    /* renamed from: i2  reason: collision with root package name */
    private p f58809i2;

    /* renamed from: v2  reason: collision with root package name */
    private a f58810v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f58811w2;

    public interface a {
        void a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        FeedBackWebActivity.g4(requireActivity());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String B3() {
        return g.s(((zm) this.Y).f86934g.getContent().getText().toString(), this.f58808b2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String C3() {
        return g.s(((zm) this.Y).f86934g.getTitle().getText().toString(), ((zm) this.Y).f86934g.getContent().getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f58811w2 == null) {
            this.f58811w2 = new c();
        }
        if (!this.f58811w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginVerifyChangeWaySheetFragment", "lambda$initView$2", new Object[]{view}))) {
            a aVar = this.f58810v2;
            if (aVar != null) {
                aVar.a();
            }
            dismiss();
        }
    }

    @NonNull
    public static LoginVerifyChangeWaySheetFragment E3(String str, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString(f58807y2, str);
        bundle.putInt(f58806x2, i10);
        LoginVerifyChangeWaySheetFragment loginVerifyChangeWaySheetFragment = new LoginVerifyChangeWaySheetFragment();
        loginVerifyChangeWaySheetFragment.setArguments(bundle);
        return loginVerifyChangeWaySheetFragment;
    }

    private SpannableString x3() {
        return com.tplink.tpm5.util.spannable.d.H().p(requireContext(), R.string.mfa_technical_support_description, getString(R.string.common_technical_support), true, b.t(this), b.w(this), new z0(this));
    }

    private void y3() {
        g.g(((zm) this.Y).f86933f).t();
        g.x(W0(), ((zm) this.Y).f86933f);
    }

    private void z3() {
        gm.a aVar;
        com.tplink.design.util.accessibility.d dVar;
        if (this.V1 == 1) {
            ((zm) this.Y).f86934g.setTitleText(this.f58809i2.p(this.f58808b2));
            ((zm) this.Y).f86934g.setContentText((int) R.string.mfa_alternative_method_via);
            dVar = g.g(((zm) this.Y).f86934g);
            aVar = new a1(this);
        } else {
            ((zm) this.Y).f86934g.setTitleText((int) R.string.mfa_default_method_via);
            ((zm) this.Y).f86934g.setContentText((int) R.string.mfa_push_code_via_trusted_device);
            dVar = g.g(((zm) this.Y).f86934g);
            aVar = new b1(this);
        }
        dVar.r(aVar);
        ((zm) this.Y).f86932e.setText(x3());
        ((zm) this.Y).f86932e.setMovementMethod(LinkMovementMethod.getInstance());
        ((zm) this.Y).f86929b.setOnClickListener(new c1(this));
    }

    public void F3(a aVar) {
        this.f58810v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Z1(2132017965);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_request));
        z2(true);
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_change_alternative_method));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f58809i2 = (p) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(p.class);
        if (getArguments() != null) {
            this.f58808b2 = getArguments().getString(f58807y2, "");
            this.V1 = getArguments().getInt(f58806x2, 1);
        }
        z3();
        y3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public zm G2(@NonNull View view, @Nullable Bundle bundle) {
        return zm.a(view);
    }
}
