package com.tplink.tpm5.component.account.security.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.accessibility.f0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.media.z;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.guide.view.LoginGuideContainerActivity;
import com.tplink.tpm5.component.account.login.view.RegionCodeConfirmFragment;
import com.tplink.tpm5.component.account.security.viewmodel.p;
import gk.qp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.d1;
import of.i;
import sb.c;
import sb.d;

public class LoginVerificationCodeFragment extends BaseMvvmModalSheet<qp> {
    private static final String G5 = "processId";
    private static final String G6 = "providerLogin";
    private static final String M4 = "username";
    private static final String M5 = "mfaEmail";
    private static final int P7 = 60;
    private static final int P9 = 6;
    private static final String S4 = "password";
    private static final long S7 = 1000;

    /* renamed from: sa  reason: collision with root package name */
    private static final int f58794sa = 24;
    private p E3;
    private c E4;
    private i M3;
    private String O2;
    private Runnable V1;
    private String V2;

    /* renamed from: b2  reason: collision with root package name */
    private int f58795b2 = 60;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public final List<TextView> f58796i2 = new ArrayList();

    /* renamed from: v2  reason: collision with root package name */
    private int f58797v2 = 1;

    /* renamed from: w2  reason: collision with root package name */
    private boolean f58798w2 = true;

    /* renamed from: w3  reason: collision with root package name */
    private String f58799w3;

    /* renamed from: x2  reason: collision with root package name */
    private boolean f58800x2;

    /* renamed from: y2  reason: collision with root package name */
    private String f58801y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String str;
            TextView textView;
            char[] charArray = editable.toString().toCharArray();
            for (int i10 = 0; i10 < LoginVerificationCodeFragment.this.f58796i2.size(); i10++) {
                if (i10 < charArray.length) {
                    textView = (TextView) LoginVerificationCodeFragment.this.f58796i2.get(i10);
                    str = String.valueOf(charArray[i10]);
                } else {
                    textView = (TextView) LoginVerificationCodeFragment.this.f58796i2.get(i10);
                    str = null;
                }
                textView.setText(str);
            }
            LoginVerificationCodeFragment.this.M4(true);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ EditText f58803a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ EditText f58804b;

        b(EditText editText, EditText editText2) {
            this.f58803a = editText;
            this.f58804b = editText2;
        }

        public void afterTextChanged(Editable editable) {
            if (!LoginVerificationCodeFragment.this.k4()) {
                if (this.f58804b == null) {
                    EditText editText = this.f58803a;
                    editText.setSelection(editText.length());
                } else if (!TextUtils.isEmpty(this.f58803a.getText())) {
                    this.f58804b.requestFocus();
                }
                LoginVerificationCodeFragment.this.G4(false);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            EditText editText;
            CharSequence charSequence2;
            if (i12 == 1 && charSequence.length() == 2) {
                if (i10 == 1) {
                    editText = this.f58803a;
                    charSequence2 = charSequence.subSequence(1, 2);
                } else {
                    editText = this.f58803a;
                    charSequence2 = charSequence.subSequence(0, 1);
                }
                editText.setText(charSequence2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A4(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            new z.a(requireActivity()).b(new h0(this)).c(new i0(this)).a();
        } else {
            X3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B4(Boolean bool) {
        if (!Boolean.TRUE.equals(bool)) {
            return;
        }
        if (this.E3.w()) {
            V3();
        } else {
            T3();
        }
    }

    @NonNull
    public static LoginVerificationCodeFragment C4(String str, String str2, String str3, String str4, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putString(M4, str);
        bundle.putString("password", str2);
        bundle.putString(G5, str3);
        bundle.putString(M5, str4);
        bundle.putBoolean(G6, z10);
        LoginVerificationCodeFragment loginVerificationCodeFragment = new LoginVerificationCodeFragment();
        loginVerificationCodeFragment.setArguments(bundle);
        return loginVerificationCodeFragment;
    }

    @NonNull
    private String D4() {
        return g.s(getString(R.string.mfa_resend_code), getString(R.string.ada_2fa_available_in_seconds, Integer.valueOf(this.f58795b2)));
    }

    private void E4() {
        if (k4()) {
            ((qp) this.Y).f84817d.setVisibility(0);
            for (TextView next : this.f58796i2) {
                next.setFocusable(false);
                next.setFocusableInTouchMode(false);
                next.setImportantForAccessibility(2);
            }
        } else {
            ((qp) this.Y).f84817d.setVisibility(8);
            for (TextView next2 : this.f58796i2) {
                next2.setFocusable(true);
                next2.setFocusableInTouchMode(true);
                next2.setImportantForAccessibility(1);
            }
        }
        ((qp) this.Y).f84817d.setImeOptions(6);
        ((qp) this.Y).f84817d.setOnEditorActionListener(new e0(this));
        ((qp) this.Y).f84817d.setOnFocusChangeListener(new p0(this));
        ((qp) this.Y).f84817d.addTextChangedListener(new a());
    }

    private void F4() {
        for (TextView activated : this.f58796i2) {
            activated.setActivated(true);
        }
        ((qp) this.Y).f84824k.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public void G4(boolean z10) {
        ((qp) this.Y).f84825l.setVisibility(8);
        Iterator<TextView> it2 = this.f58796i2.iterator();
        TextView textView = null;
        while (true) {
            boolean z11 = false;
            if (!it2.hasNext()) {
                break;
            }
            TextView next = it2.next();
            if (z10) {
                next.setText((CharSequence) null);
                next.clearFocus();
            }
            next.setActivated(false);
            if (!z10 && next.hasFocus()) {
                z11 = true;
            }
            next.setSelected(z11);
            if (next.hasFocus()) {
                textView = next;
            }
        }
        ((qp) this.Y).f84824k.setEnabled(h4());
        if (this.f58798w2 && !z10 && textView != null && ((qp) this.Y).f84824k.isEnabled()) {
            this.f58798w2 = false;
            c4(textView);
        }
        if (z10) {
            ((qp) this.Y).f84818e.requestFocus();
            nk.b.A(requireActivity(), requireDialog(), ((qp) this.Y).f84818e);
        }
    }

    private void H4(@NonNull EditText editText, EditText editText2, EditText editText3) {
        editText.setImeOptions(6);
        editText.setOnEditorActionListener(new y0(this, editText));
        editText.setOnFocusChangeListener(new f0(editText));
        editText.addTextChangedListener(new b(editText, editText3));
        if (editText2 != null && !k4()) {
            editText.setOnKeyListener(new g0(editText, editText2));
        }
    }

    private void I4(int i10) {
        String str;
        x2.b bVar = new x2.b(requireContext());
        if (i10 == 1) {
            str = getString(R.string.mfa_request_limit_description_1);
        } else {
            str = getString(R.string.mfa_request_limit_description, 24);
        }
        bVar.n(str).d(false).B(R.string.common_ok, new l0(this)).O();
    }

    private void J4() {
        new x2.b(requireContext()).m(R.string.mfa_session_time_out).d(false).B(R.string.common_ok, new j0(this)).O();
    }

    private void K4() {
        ((qp) this.Y).f84826m.setText(String.format(Locale.getDefault(), "%s (%ds)", new Object[]{getString(R.string.mfa_resend_code), 60}));
        ((qp) this.Y).f84826m.setVisibility(0);
        ((qp) this.Y).f84827n.setVisibility(8);
        U2().postDelayed(this.V1, 1000);
    }

    private void L4() {
        this.E3.q().j(getViewLifecycleOwner(), new m0(this));
        this.E3.u().j(getViewLifecycleOwner(), new n0(this));
        this.E3.t().j(getViewLifecycleOwner(), new o0(this));
        this.E3.n().j(getViewLifecycleOwner(), new q0(this));
    }

    /* access modifiers changed from: private */
    public void M4(boolean z10) {
        int length = S3().length();
        boolean z11 = length == 6;
        if (z11) {
            length--;
        }
        int i10 = 0;
        while (i10 < this.f58796i2.size()) {
            TextView textView = this.f58796i2.get(i10);
            textView.setActivated(false);
            textView.setSelected(i10 == length && z10);
            i10++;
        }
        ((qp) this.Y).f84824k.setEnabled(h4());
        if (z11 && this.f58798w2 && ((qp) this.Y).f84824k.isEnabled()) {
            this.f58798w2 = false;
            c4(((qp) this.Y).f84817d);
        }
    }

    private void N4(@NonNull Intent intent) {
        intent.addFlags(32768);
        Intent intent2 = requireActivity().getIntent();
        Bundle extras = (intent2 == null || intent2.getExtras() == null) ? null : intent2.getExtras();
        if (this.M3.y() != null) {
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putBoolean(this.M3.y(), true);
        }
        if (j4()) {
            if (extras == null) {
                extras = new Bundle();
            }
            extras.putBoolean("is_go_to_network_list", true);
        }
        if (extras != null) {
            intent.putExtras(extras);
        }
        if (intent2 != null && intent2.getData() != null) {
            intent.setData(intent2.getData());
        }
    }

    @NonNull
    private String S3() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((qp) this.Y).f84818e.getText());
        sb2.append(((qp) this.Y).f84819f.getText());
        sb2.append(((qp) this.Y).f84820g.getText());
        sb2.append(((qp) this.Y).f84821h.getText());
        sb2.append(((qp) this.Y).f84822i.getText());
        sb2.append(((qp) this.Y).f84823j.getText());
        return new String(sb2);
    }

    private void T3() {
        RegionCodeConfirmFragment regionCodeConfirmFragment = new RegionCodeConfirmFragment();
        regionCodeConfirmFragment.show(getChildFragmentManager(), RegionCodeConfirmFragment.class.getName());
        regionCodeConfirmFragment.C3(new w0(this));
    }

    private void U3() {
        LoginVerifyChangeWaySheetFragment E32 = LoginVerifyChangeWaySheetFragment.E3(this.f58799w3, this.f58797v2);
        E32.F3(new k0(this));
        E32.show(getChildFragmentManager(), LoginVerifyChangeWaySheetFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public void V3() {
        if (z.B(requireContext())) {
            X3();
        } else {
            this.E3.m();
        }
    }

    private void W3() {
        this.E3.G();
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.E3.j());
        arrayList.add(this.M3.z(this.f58801y2));
        this.E3.k(arrayList);
    }

    /* access modifiers changed from: private */
    public void X3() {
        Intent intent = new Intent(requireActivity(), LoginGuideContainerActivity.class);
        N4(intent);
        startActivity(intent);
    }

    /* access modifiers changed from: private */
    public void Y3(Integer num) {
        int i10;
        TextView textView;
        if (num == null) {
            ((qp) this.Y).f84824k.setInProgress(true);
            return;
        }
        int intValue = num.intValue();
        if (intValue != -20681) {
            if (intValue == -20676) {
                textView = ((qp) this.Y).f84825l;
                i10 = R.string.mfa_request_new_code;
            } else if (intValue == -20607) {
                textView = ((qp) this.Y).f84825l;
                i10 = R.string.mfa_incorrect_code;
            } else if (intValue == 0 || intValue == 13 || intValue == 4 || intValue == 5) {
                W3();
            } else {
                nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
            }
            textView.setText(i10);
            ((qp) this.Y).f84825l.setVisibility(0);
            F4();
        } else {
            J4();
        }
        if (i4(num.intValue())) {
            ((qp) this.Y).f84824k.setInProgress(false);
        }
    }

    private void Z3() {
        if (k4()) {
            ((qp) this.Y).f84817d.setText("");
            ((qp) this.Y).f84825l.setVisibility(8);
            g.b(((qp) this.Y).f84817d);
        } else {
            G4(true);
        }
        if (PlatformUtils.t(requireContext())) {
            if (this.f58797v2 == 1) {
                this.E3.s(this.f58801y2, this.O2);
            } else {
                this.E3.o(this.f58801y2, this.O2);
            }
            K4();
            return;
        }
        nk.b.B(getDialog(), getString(R.string.internet_unavailable_notice), W0() != null ? W0().getMeasuredHeight() : 0);
    }

    /* access modifiers changed from: private */
    public void a4(@NonNull Integer num) {
        int i10;
        int intValue = num.intValue();
        if (intValue == -21001) {
            i10 = 1;
        } else if (intValue == -20681) {
            J4();
            return;
        } else if (intValue == -20662) {
            i10 = 24;
        } else if (intValue != 0) {
            nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
            return;
        } else {
            return;
        }
        I4(i10);
    }

    private void b4() {
        if (PlatformUtils.t(requireContext())) {
            ((qp) this.Y).f84824k.setInProgress(true);
            this.E3.l(this.f58801y2, this.O2, this.V2, this.f58797v2, S3(), this.f58800x2);
            return;
        }
        int i10 = 0;
        ((qp) this.Y).f84824k.setInProgress(false);
        Dialog dialog = getDialog();
        String string = getString(R.string.internet_unavailable_notice);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        nk.b.B(dialog, string, i10);
    }

    private void c4(View view) {
        nk.b.y(requireActivity(), view);
        view.clearFocus();
        b4();
        g.b(((qp) this.Y).f84824k);
    }

    private void d4() {
        g.g(((qp) this.Y).f84829p).t();
        g.g(((qp) this.Y).f84817d).n(View.class.getName()).r(new u0(this));
        g.g(((qp) this.Y).f84827n).g();
        g.g(((qp) this.Y).f84826m).o(new v0(this));
        E4();
        ((qp) this.Y).f84824k.setProgressLabelText((int) R.string.ada_2fa_code_verification_in_process);
    }

    private void e4() {
        if (getArguments() != null) {
            this.f58801y2 = getArguments().getString(M4, "");
            this.O2 = getArguments().getString("password", "");
            this.V2 = getArguments().getString(G5, "");
            this.f58799w3 = getArguments().getString(M5, "");
            this.f58800x2 = getArguments().getBoolean(G6, false);
        }
    }

    private void f4() {
        this.f58795b2 = 60;
        this.V1 = new x0(this);
    }

    private void g4() {
        EditText editText;
        Dialog dialog;
        FragmentActivity fragmentActivity;
        if (this.f58797v2 == 1) {
            ((qp) this.Y).f84828o.setText(R.string.mfa_login_description);
        } else {
            ((qp) this.Y).f84828o.setText(getString(R.string.mfa_enter_verification_description, this.E3.p(this.f58799w3)));
        }
        ((qp) this.Y).f84827n.setOnClickListener(new r0(this));
        ((qp) this.Y).f84816c.setOnClickListener(new s0(this));
        ((qp) this.Y).f84824k.setOnClickListener(new t0(this));
        ((qp) this.Y).f84824k.setEnabled(false);
        this.f58796i2.add(((qp) this.Y).f84818e);
        T t10 = this.Y;
        H4(((qp) t10).f84818e, (EditText) null, ((qp) t10).f84819f);
        this.f58796i2.add(((qp) this.Y).f84819f);
        T t11 = this.Y;
        H4(((qp) t11).f84819f, ((qp) t11).f84818e, ((qp) t11).f84820g);
        this.f58796i2.add(((qp) this.Y).f84820g);
        T t12 = this.Y;
        H4(((qp) t12).f84820g, ((qp) t12).f84819f, ((qp) t12).f84821h);
        this.f58796i2.add(((qp) this.Y).f84821h);
        T t13 = this.Y;
        H4(((qp) t13).f84821h, ((qp) t13).f84820g, ((qp) t13).f84822i);
        this.f58796i2.add(((qp) this.Y).f84822i);
        T t14 = this.Y;
        H4(((qp) t14).f84822i, ((qp) t14).f84821h, ((qp) t14).f84823j);
        this.f58796i2.add(((qp) this.Y).f84823j);
        T t15 = this.Y;
        H4(((qp) t15).f84823j, ((qp) t15).f84822i, (EditText) null);
        d4();
        if (k4()) {
            ((qp) this.Y).f84817d.requestFocus();
            fragmentActivity = requireActivity();
            dialog = requireDialog();
            editText = ((qp) this.Y).f84817d;
        } else {
            ((qp) this.Y).f84818e.requestFocus();
            fragmentActivity = requireActivity();
            dialog = requireDialog();
            editText = ((qp) this.Y).f84818e;
        }
        nk.b.A(fragmentActivity, dialog, editText);
    }

    private boolean h4() {
        if (!TextUtils.isEmpty(((qp) this.Y).f84818e.getText()) && !TextUtils.isEmpty(((qp) this.Y).f84819f.getText()) && !TextUtils.isEmpty(((qp) this.Y).f84820g.getText()) && !TextUtils.isEmpty(((qp) this.Y).f84821h.getText()) && !TextUtils.isEmpty(((qp) this.Y).f84822i.getText())) {
            return !TextUtils.isEmpty(((qp) this.Y).f84823j.getText());
        }
        return false;
    }

    private boolean i4(int i10) {
        return (i10 == 13 || i10 == 4 || i10 == 5 || i10 == 0) ? false : true;
    }

    private boolean j4() {
        Integer f10 = this.E3.q().f();
        return f10 != null && f10.intValue() == 4;
    }

    /* access modifiers changed from: private */
    public boolean k4() {
        return g.q(((qp) this.Y).f84829p.getContext());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l4() {
        G4(true);
        if (this.f58797v2 == 1) {
            this.f58797v2 = 2;
            ((qp) this.Y).f84828o.setText(getString(R.string.mfa_enter_verification_description, this.E3.p(this.f58799w3)));
        } else {
            this.f58797v2 = 1;
            ((qp) this.Y).f84828o.setText(R.string.mfa_login_description);
        }
        ((qp) this.Y).f84826m.setVisibility(8);
        U2().removeCallbacks(this.V1);
        this.f58795b2 = 60;
        Z3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String m4() {
        String S3 = S3();
        if (TextUtils.isEmpty(S3)) {
            return g.s(getString(R.string.ada_2fa_verification_code_entry), getString(R.string.ada_2fa_enter_your_verification_code));
        }
        return g.s(getString(R.string.ada_2fa_verification_code_entry), S3, getString(R.string.ada_2fa_verification_code_index, Integer.valueOf(S3.length()), 6));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ d1 n4(View view, f0 f0Var) {
        f0Var.Z0(Button.class.getName());
        f0Var.O1(D4());
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o4() {
        int i10 = this.f58795b2 - 1;
        this.f58795b2 = i10;
        if (i10 < 1) {
            this.f58795b2 = 60;
            ((qp) this.Y).f84827n.setVisibility(0);
            ((qp) this.Y).f84826m.setVisibility(8);
            U2().removeCallbacks(this.V1);
            return;
        }
        ((qp) this.Y).f84826m.setText(String.format(Locale.getDefault(), "%s (%ds)", new Object[]{getString(R.string.mfa_resend_code), Integer.valueOf(this.f58795b2)}));
        ((qp) this.Y).f84826m.setVisibility(0);
        ((qp) this.Y).f84827n.setVisibility(8);
        U2().postDelayed(this.V1, 1000);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/account/security/view/LoginVerificationCodeFragment", "lambda$initView$1", new Object[]{view}))) {
            Z3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/account/security/view/LoginVerificationCodeFragment", "lambda$initView$2", new Object[]{view}))) {
            U3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r4(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/account/security/view/LoginVerificationCodeFragment", "lambda$initView$3", new Object[]{view}))) {
            b4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean s4(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !h4()) {
            return false;
        }
        ((qp) this.Y).f84824k.setEnabled(true);
        c4(((qp) this.Y).f84817d);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t4(View view, boolean z10) {
        if (z10) {
            T t10 = this.Y;
            ((qp) t10).f84817d.setSelection(((qp) t10).f84817d.length());
        }
        M4(z10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean u4(EditText editText, EditText editText2, View view, int i10, KeyEvent keyEvent) {
        if (!TextUtils.isEmpty(editText.getText()) || i10 != 67 || keyEvent.getAction() != 0) {
            return false;
        }
        editText2.requestFocus();
        editText2.setText((CharSequence) null);
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean v4(EditText editText, TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !h4()) {
            return false;
        }
        ((qp) this.Y).f84824k.setEnabled(true);
        c4(editText);
        return false;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void w4(EditText editText, View view, boolean z10) {
        if (z10) {
            editText.setSelection(editText.length());
        }
        editText.setSelected(z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y4(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z4() {
        this.E3.F();
        X3();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        S1(Integer.valueOf(R.layout.sheet_login_verification_code));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: R3 */
    public qp G2(@NonNull View view, @Nullable Bundle bundle) {
        return qp.a(view);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.E3 = (p) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.b((Fragment) this)).a(p.class);
        this.M3 = (i) new w0(requireActivity()).a(i.class);
        e4();
        g4();
        f4();
        K4();
        L4();
    }
}
