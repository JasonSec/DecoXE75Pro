package com.tplink.tpm5.component.account.security.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.alibaba.android.arouter.utils.f;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.network.manager.exception.LoginErrResult;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.login.view.AccountPasswordResetActivity;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.viewmodel.v0;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.util.spannable.d;
import gk.et;
import java.util.regex.Pattern;
import nk.b;
import sb.c;

public class VerifyAccountFragment extends BaseMvvmModalSheet<et> {
    private static final int O2 = 32;

    /* renamed from: w2  reason: collision with root package name */
    private static final String f58832w2 = "operation_type";

    /* renamed from: x2  reason: collision with root package name */
    private static final int f58833x2 = 3;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f58834y2 = 6;
    private final Pattern V1 = Pattern.compile("^(?=[^ ]+$)[\\x00-\\x7f]*$");

    /* renamed from: b2  reason: collision with root package name */
    private String f58835b2;

    /* renamed from: i2  reason: collision with root package name */
    private v0 f58836i2;

    /* renamed from: v2  reason: collision with root package name */
    private c f58837v2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((et) VerifyAccountFragment.this.Y).f81738b.setVisibility(8);
            if (editable.length() > 32) {
                ((et) VerifyAccountFragment.this.Y).f81741e.setError((CharSequence) VerifyAccountFragment.this.getString(R.string.common_invalid_params_exceed_limit, 32));
                ((et) VerifyAccountFragment.this.Y).f81744h.setEnabled(false);
                return;
            }
            ((et) VerifyAccountFragment.this.Y).f81741e.setError((CharSequence) null);
            ((et) VerifyAccountFragment.this.Y).f81744h.setEnabled(!f.d(editable.toString()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private SpannableString J3() {
        return d.H().p(requireContext(), R.string.mfa_incorrect_password_tip, getString(R.string.login_forget_psw_notice), true, b.t(this), b.w(this), new u2(this));
    }

    private void K3() {
        Intent intent = new Intent(requireActivity(), AccountPasswordResetActivity.class);
        intent.putExtra(AccountPasswordResetActivity.Y, this.f58836i2.I());
        startActivity(intent);
        dismiss();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0034, code lost:
        if (r5.equals(com.tplink.tpm5.component.account.security.bean.OperationType.TURN_ON_2FA) == false) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void L3(@androidx.annotation.Nullable java.lang.Integer r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != 0) goto L_0x000d
            T r5 = r4.Y
            gk.et r5 = (gk.et) r5
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f81744h
            r5.setInProgress(r0)
            goto L_0x0069
        L_0x000d:
            int r5 = r5.intValue()
            r1 = 0
            if (r5 != 0) goto L_0x0057
            java.lang.String r5 = r4.f58835b2
            r5.hashCode()
            int r2 = r5.hashCode()
            r3 = -1
            switch(r2) {
                case 237256269: goto L_0x0037;
                case 729834511: goto L_0x002e;
                case 928755675: goto L_0x0023;
                default: goto L_0x0021;
            }
        L_0x0021:
            r0 = r3
            goto L_0x0041
        L_0x0023:
            java.lang.String r0 = "turn_off_2fa"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x002c
            goto L_0x0021
        L_0x002c:
            r0 = 2
            goto L_0x0041
        L_0x002e:
            java.lang.String r1 = "turn_on_2fa"
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L_0x0041
            goto L_0x0021
        L_0x0037:
            java.lang.String r0 = "change_email"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L_0x0040
            goto L_0x0021
        L_0x0040:
            r0 = r1
        L_0x0041:
            switch(r0) {
                case 0: goto L_0x0051;
                case 1: goto L_0x004b;
                case 2: goto L_0x0045;
                default: goto L_0x0044;
            }
        L_0x0044:
            goto L_0x0069
        L_0x0045:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r5 = r4.f58836i2
            r5.K()
            goto L_0x0069
        L_0x004b:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r5 = r4.f58836i2
            r5.L()
            goto L_0x0069
        L_0x0051:
            com.tplink.tpm5.component.account.security.viewmodel.v0 r5 = r4.f58836i2
            r5.R()
            goto L_0x0069
        L_0x0057:
            T r5 = r4.Y
            gk.et r5 = (gk.et) r5
            com.tplink.design.button.TPIndeterminateProgressButton r5 = r5.f81744h
            r5.setInProgress(r1)
            com.tplink.tpm5.component.account.security.viewmodel.v0 r5 = r4.f58836i2
            com.tplink.apps.network.manager.exception.LoginErrResult r5 = r5.O()
            r4.b4(r5)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.security.view.VerifyAccountFragment.L3(java.lang.Integer):void");
    }

    /* access modifiers changed from: private */
    public void M3(@NonNull Integer num) {
        int i10;
        int i11 = 0;
        ((et) this.Y).f81744h.setInProgress(false);
        int intValue = num.intValue();
        if (intValue == -21001) {
            i10 = 1;
        } else if (intValue == -20681) {
            f4();
            return;
        } else if (intValue == -20662) {
            i10 = 24;
        } else if (intValue != 0) {
            Dialog dialog = getDialog();
            String string = getString(R.string.common_failed);
            if (W0() != null) {
                i11 = W0().getMeasuredHeight();
            }
            b.B(dialog, string, i11);
            return;
        } else {
            g4();
            dismiss();
            return;
        }
        c4(i10);
    }

    private void N3() {
        int i10 = 0;
        if (!P3()) {
            ((et) this.Y).f81744h.setInProgress(false);
            ((et) this.Y).f81744h.setEnabled(false);
        } else if (PlatformUtils.t(requireContext())) {
            this.f58836i2.D(((et) this.Y).f81743g.getText(), ((et) this.Y).f81741e.getText());
        } else {
            ((et) this.Y).f81744h.setInProgress(false);
            Dialog dialog = getDialog();
            String string = getString(R.string.internet_unavailable_notice);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            b.B(dialog, string, i10);
        }
    }

    private void O3() {
        int i10;
        TextView textView;
        if (getArguments() != null) {
            this.f58835b2 = getArguments().getString(f58832w2, "");
        }
        String str = this.f58835b2;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 237256269:
                if (str.equals(OperationType.CHANGE_EMAIL)) {
                    c10 = 0;
                    break;
                }
                break;
            case 729834511:
                if (str.equals(OperationType.TURN_ON_2FA)) {
                    c10 = 1;
                    break;
                }
                break;
            case 928755675:
                if (str.equals(OperationType.TURN_OFF_2FA)) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                ((et) this.Y).f81742f.setText(R.string.mfa_verify_your_account);
                textView = ((et) this.Y).f81740d;
                i10 = R.string.mfa_verify_your_account_email_description;
                break;
            case 1:
                ((et) this.Y).f81742f.setText(R.string.mfa_verify_your_account);
                textView = ((et) this.Y).f81740d;
                i10 = R.string.mfa_verify_your_account_turn_on_description;
                break;
            case 2:
                ((et) this.Y).f81742f.setText(R.string.mfa_turn_off);
                ((et) this.Y).f81740d.setText(R.string.mfa_verify_your_account_turn_off_description);
                ((et) this.Y).f81744h.setDefaultText((int) R.string.mfa_verify);
                break;
        }
        textView.setText(i10);
        ((et) this.Y).f81744h.setDefaultText((int) R.string.common_confirm);
        ((et) this.Y).f81743g.setText(this.f58836i2.I());
        ((et) this.Y).f81741e.addTextChangedListener(new a());
        if (((et) this.Y).f81741e.getEditText() != null) {
            ((et) this.Y).f81741e.getEditText().setImeOptions(6);
            ((et) this.Y).f81741e.getEditText().setOnEditorActionListener(new s2(this));
        }
        ((et) this.Y).f81744h.setOnClickListener(new t2(this));
        ((et) this.Y).f81738b.setText(J3());
        ((et) this.Y).f81738b.setMovementMethod(d.H().I());
        ((et) this.Y).f81744h.setEnabled(false);
        if (g.q(requireContext())) {
            g.g(((et) this.Y).f81742f).t();
            g.g(((et) this.Y).f81744h).g();
            g.x(W0(), ((et) this.Y).f81742f);
        } else if (((et) this.Y).f81741e.getEditText() != null) {
            ((et) this.Y).f81741e.getEditText().requestFocus();
            b.A(requireActivity(), requireDialog(), ((et) this.Y).f81741e.getEditText());
        }
        ((et) this.Y).f81744h.setProgressLabelText((int) R.string.ada_2fa_password_verification_in_process);
    }

    private boolean P3() {
        TPTextField tPTextField;
        String string;
        String text = ((et) this.Y).f81741e.getText();
        if (text.length() > 32) {
            tPTextField = ((et) this.Y).f81741e;
            string = getString(R.string.common_invalid_params_exceed_limit, 32);
        } else if (text.length() < 6 || !this.V1.matcher(text).matches()) {
            tPTextField = ((et) this.Y).f81741e;
            string = getString(R.string.wireless_psw_invalid);
        } else {
            ((et) this.Y).f81741e.setError(false);
            return true;
        }
        tPTextField.setError((CharSequence) string);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(TPModalBottomSheet tPModalBottomSheet) {
        if ((requireActivity() instanceof LoginGuideContainerActivity) || (requireActivity() instanceof MainActivity)) {
            d4();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean S3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !((et) this.Y).f81744h.isEnabled()) {
            return false;
        }
        N3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(View view) {
        if (this.f58837v2 == null) {
            this.f58837v2 = new c();
        }
        if (!this.f58837v2.b(sb.d.b("com/tplink/tpm5/component/account/security/view/VerifyAccountFragment", "lambda$initView$2", new Object[]{view}))) {
            N3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(DialogInterface dialogInterface, int i10) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W3(DialogInterface dialogInterface, int i10) {
        if (requireActivity() instanceof LoginGuideContainerActivity) {
            this.f58836i2.F();
            dialogInterface.dismiss();
            return;
        }
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y3(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    @NonNull
    public static VerifyAccountFragment Z3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(f58832w2, str);
        VerifyAccountFragment verifyAccountFragment = new VerifyAccountFragment();
        verifyAccountFragment.setArguments(bundle);
        return verifyAccountFragment;
    }

    private void a4(int i10) {
        new x2.b(requireContext()).n(getString(R.string.login_cloud_v2_account_lock_tip, Integer.valueOf(i10))).B(R.string.login_forget_psw_notice, new y2(this)).r(R.string.common_ok, new p2()).d(false).O();
    }

    private void b4(LoginErrResult loginErrResult) {
        if (loginErrResult != null) {
            if (loginErrResult.getRemainAttempts() == 0) {
                a4(loginErrResult.getLockedMinute());
            } else if (loginErrResult.getFailedAttempts() > 3) {
                e4(loginErrResult);
            } else {
                ((et) this.Y).f81741e.setError(true);
                ((et) this.Y).f81738b.setVisibility(0);
            }
        }
    }

    private void c4(int i10) {
        CannotRequestCodeFragment.x3(i10).show(getParentFragmentManager(), CannotRequestCodeFragment.class.getName());
    }

    private void d4() {
        new x2.b(requireContext()).m(R.string.mfa_maybe_later_dialog).B(R.string.common_ok, new w2(this)).O();
    }

    private void e4(@NonNull LoginErrResult loginErrResult) {
        x2.b bVar = new x2.b(requireContext());
        bVar.n(getString(R.string.login_cloud_password_input_attempts_remaining_tip, Integer.valueOf(loginErrResult.getRemainAttempts())) + "\n" + getString(R.string.login_cloud_password_input_attempts_tip, Integer.valueOf(loginErrResult.getFailedAttempts() + loginErrResult.getRemainAttempts()), Integer.valueOf(loginErrResult.getLockedMinute()))).B(R.string.common_ok, new x2()).d(false).O();
    }

    private void f4() {
        new x2.b(requireContext()).m(R.string.mfa_session_time_out).d(false).B(R.string.common_ok, new r2(this)).O();
    }

    private void g4() {
        VerificationCodeFragment.v4(this.f58835b2, this.f58836i2.P()).show(getParentFragmentManager(), VerificationCodeFragment.class.getName());
    }

    private void h4() {
        this.f58836i2.H().j(getViewLifecycleOwner(), new o2(this));
        this.f58836i2.J().j(getViewLifecycleOwner(), new q2(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: I3 */
    public et G2(@NonNull View view, @Nullable Bundle bundle) {
        return et.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_verify_account));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        b2(new v2(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f58836i2 = (v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(v0.class);
        O3();
        h4();
    }
}
