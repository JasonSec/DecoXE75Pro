package com.tplink.tpm5.component.account.security.view;

import android.os.Bundle;
import android.text.Editable;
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
import com.tplink.design.text.TPTextField;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.security.bean.OperationType;
import com.tplink.tpm5.component.account.security.viewmodel.v0;
import gk.qo;
import java.util.regex.Pattern;
import nk.b;
import sb.c;
import sb.d;

public class SetNewEmailFragment extends BaseMvvmModalSheet<qo> {

    /* renamed from: i2  reason: collision with root package name */
    private static final int f58815i2 = 64;

    /* renamed from: v2  reason: collision with root package name */
    private static final Pattern f58816v2 = Pattern.compile("^[a-zA-Z0-9.!#$%&'*+/=?^_`{|}~-]+@[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)+$");
    private v0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private c f58817b2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ((qo) SetNewEmailFragment.this.Y).f84812e.setError((CharSequence) null);
            ((qo) SetNewEmailFragment.this.Y).f84813f.setEnabled(!f.d(editable.toString()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(View view) {
        if (this.f58817b2 == null) {
            this.f58817b2 = new c();
        }
        if (!this.f58817b2.b(d.b("com/tplink/tpm5/component/account/security/view/SetNewEmailFragment", "lambda$initView$1", new Object[]{view}))) {
            B3();
        }
    }

    private void B3() {
        String text = ((qo) this.Y).f84812e.getText();
        if (y3(text)) {
            this.V1.Q(text);
            C3(text);
            dismiss();
            return;
        }
        ((qo) this.Y).f84813f.setEnabled(false);
    }

    private void C3(String str) {
        VerificationCodeFragment.v4(OperationType.SET_NEW_EMAIL, str).show(getParentFragmentManager(), VerificationCodeFragment.class.getName());
    }

    private void x3() {
        ((qo) this.Y).f84812e.addTextChangedListener(new a());
        if (((qo) this.Y).f84812e.getEditText() != null) {
            ((qo) this.Y).f84812e.getEditText().setImeOptions(6);
            ((qo) this.Y).f84812e.getEditText().setOnEditorActionListener(new j1(this));
        }
        ((qo) this.Y).f84813f.setOnClickListener(new k1(this));
        if (g.q(requireContext())) {
            g.g(((qo) this.Y).f84810c).t();
            g.x(W0(), ((qo) this.Y).f84810c);
        } else if (((qo) this.Y).f84812e.getEditText() != null) {
            ((qo) this.Y).f84812e.getEditText().requestFocus();
            b.A(requireActivity(), requireDialog(), ((qo) this.Y).f84812e.getEditText());
        }
    }

    private boolean y3(String str) {
        TPTextField tPTextField;
        int i10;
        String string;
        if (f.d(str)) {
            ((qo) this.Y).f84812e.setError((CharSequence) null);
        } else {
            if (str.length() > 64) {
                tPTextField = ((qo) this.Y).f84812e;
                string = getString(R.string.common_invalid_params_exceed_limit, 64);
            } else {
                if (!f58816v2.matcher(str).matches()) {
                    tPTextField = ((qo) this.Y).f84812e;
                    i10 = R.string.account_signup_email_invalid;
                } else if (str.equals(this.V1.P())) {
                    tPTextField = ((qo) this.Y).f84812e;
                    i10 = R.string.mfa_same_email_error;
                } else {
                    ((qo) this.Y).f84812e.setError((CharSequence) null);
                    return true;
                }
                string = getString(i10);
            }
            tPTextField.setError((CharSequence) string);
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !((qo) this.Y).f84813f.isEnabled()) {
            return false;
        }
        B3();
        return false;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_enter_new_email));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (v0) new w0((a1) requireActivity(), (w0.b) new com.tplink.tpm5.component.core.b(requireActivity())).a(v0.class);
        x3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public qo G2(@NonNull View view, @Nullable Bundle bundle) {
        return qo.a(view);
    }
}
