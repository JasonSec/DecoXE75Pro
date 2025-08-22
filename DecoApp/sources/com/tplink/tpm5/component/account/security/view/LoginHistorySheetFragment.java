package com.tplink.tpm5.component.account.security.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.detail.view.AccountChangePasswordActivity;
import gk.oq;
import sb.c;
import sb.d;

public class LoginHistorySheetFragment extends BaseMvvmModalSheet<oq> {
    private static final String O2 = "TITLE_TEXT";

    /* renamed from: x2  reason: collision with root package name */
    private static final String f58788x2 = "MFA_FEATURE_ENABLED";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f58789y2 = "IS_TERMINAL_BOUND";
    private boolean V1 = true;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f58790b2 = true;

    /* renamed from: i2  reason: collision with root package name */
    private String f58791i2 = "";

    /* renamed from: v2  reason: collision with root package name */
    private a f58792v2;

    /* renamed from: w2  reason: collision with root package name */
    private c f58793w2;

    public interface a {
        void a();

        void b();
    }

    private void A3() {
        View view;
        View.OnClickListener mVar;
        ((oq) this.Y).f84263e.setText(this.f58791i2);
        if (!this.V1) {
            ((oq) this.Y).f84262d.setText(R.string.mfa_operation_description_off);
            ((oq) this.Y).f84264f.setText(R.string.mfa_turn_on);
            ((oq) this.Y).f84264f.setVisibility(0);
            ((oq) this.Y).f84264f.setOnClickListener(new i(this));
            ((oq) this.Y).f84261c.setVisibility(0);
            view = ((oq) this.Y).f84261c;
            mVar = new j(this);
        } else if (this.f58790b2) {
            ((oq) this.Y).f84262d.setText(R.string.mfa_operation_description_trusted);
            ((oq) this.Y).f84264f.setVisibility(0);
            ((oq) this.Y).f84264f.setOnClickListener(new k(this));
            ((oq) this.Y).f84261c.setVisibility(0);
            view = ((oq) this.Y).f84261c;
            mVar = new l(this);
        } else {
            ((oq) this.Y).f84262d.setText(R.string.mfa_operation_description_untrusted);
            ((oq) this.Y).f84260b.setVisibility(0);
            view = ((oq) this.Y).f84260b;
            mVar = new m(this);
        }
        view.setOnClickListener(mVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(View view) {
        if (this.f58793w2 == null) {
            this.f58793w2 = new c();
        }
        if (!this.f58793w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginHistorySheetFragment", "lambda$initView$0", new Object[]{view}))) {
            a aVar = this.f58792v2;
            if (aVar != null) {
                aVar.a();
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(View view) {
        if (this.f58793w2 == null) {
            this.f58793w2 = new c();
        }
        if (!this.f58793w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginHistorySheetFragment", "lambda$initView$1", new Object[]{view}))) {
            y3();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view) {
        if (this.f58793w2 == null) {
            this.f58793w2 = new c();
        }
        if (!this.f58793w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginHistorySheetFragment", "lambda$initView$2", new Object[]{view}))) {
            a aVar = this.f58792v2;
            if (aVar != null) {
                aVar.b();
            }
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(View view) {
        if (this.f58793w2 == null) {
            this.f58793w2 = new c();
        }
        if (!this.f58793w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginHistorySheetFragment", "lambda$initView$3", new Object[]{view}))) {
            y3();
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(View view) {
        if (this.f58793w2 == null) {
            this.f58793w2 = new c();
        }
        if (!this.f58793w2.b(d.b("com/tplink/tpm5/component/account/security/view/LoginHistorySheetFragment", "lambda$initView$4", new Object[]{view}))) {
            y3();
            dismiss();
        }
    }

    @NonNull
    public static LoginHistorySheetFragment G3(boolean z10, boolean z11, String str) {
        Bundle bundle = new Bundle();
        bundle.putString(O2, str);
        bundle.putBoolean(f58789y2, z11);
        bundle.putBoolean(f58788x2, z10);
        LoginHistorySheetFragment loginHistorySheetFragment = new LoginHistorySheetFragment();
        loginHistorySheetFragment.setArguments(bundle);
        return loginHistorySheetFragment;
    }

    private void y3() {
        if (getActivity() != null) {
            getActivity().startActivity(new Intent(getActivity(), AccountChangePasswordActivity.class));
        }
    }

    private void z3() {
        g.g(((oq) this.Y).f84263e).t();
        g.x(W0(), ((oq) this.Y).f84263e);
    }

    public void H3(a aVar) {
        this.f58792v2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        u2(Integer.valueOf(R.drawable.svg_devices));
        r2(Boolean.FALSE);
        k2(Integer.valueOf(R.drawable.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_mfa_operation));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.V1 = getArguments().getBoolean(f58788x2, true);
            this.f58790b2 = getArguments().getBoolean(f58789y2, true);
            this.f58791i2 = getArguments().getString(O2, "");
        }
        A3();
        z3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public oq G2(@NonNull View view, @Nullable Bundle bundle) {
        return oq.a(view);
    }
}
