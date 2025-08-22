package com.tplink.tpm5.component.account.login.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.text.TPIndicatorTextField;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.quicksetup.view.common.d;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import java.util.Objects;

public class z {

    /* renamed from: l  reason: collision with root package name */
    private static final int f58720l = 8;

    /* renamed from: m  reason: collision with root package name */
    private static final int f58721m = 10;

    /* renamed from: n  reason: collision with root package name */
    private static final int f58722n = 32;

    /* renamed from: a  reason: collision with root package name */
    private TPIndicatorTextField f58723a;

    /* renamed from: b  reason: collision with root package name */
    private TPTextField f58724b;

    /* renamed from: c  reason: collision with root package name */
    private String f58725c;

    /* renamed from: d  reason: collision with root package name */
    private Context f58726d;

    /* renamed from: e  reason: collision with root package name */
    private int f58727e = 8;

    /* renamed from: f  reason: collision with root package name */
    private int f58728f = 32;

    /* renamed from: g  reason: collision with root package name */
    private boolean f58729g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f58730h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f58731i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f58732j = false;

    /* renamed from: k  reason: collision with root package name */
    private c f58733k;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            z.this.t(editable.toString());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            z.this.g(editable.toString());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a(boolean z10, boolean z11);

        void b();

        void c(boolean z10);
    }

    private boolean A(String str, boolean z10) {
        if (xd.b.n(str)) {
            return true;
        }
        s(this.f58726d.getString(R.string.sign_up_cloud_password_error, new Object[]{Integer.valueOf(this.f58727e), Integer.valueOf(this.f58728f)}), z10);
        return false;
    }

    private boolean B(String str, boolean z10) {
        return this.f58729g ? A(str, z10) : this.f58730h ? y(str, z10) : z(str, z10);
    }

    private void f() {
        c cVar;
        this.f58724b.clearFocus();
        if (this.f58732j && this.f58724b.getText().equals(this.f58723a.getText()) && (cVar = this.f58733k) != null) {
            cVar.b();
        }
    }

    /* access modifiers changed from: private */
    public void g(String str) {
        if (TextUtils.isEmpty(str) || str.equals(this.f58723a.getText())) {
            this.f58724b.setError((CharSequence) null);
        }
        c cVar = this.f58733k;
        if (cVar != null) {
            cVar.c(TextUtils.isEmpty(this.f58723a.getError()) && TextUtils.isEmpty(this.f58724b.getError()));
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h() {
        /*
            r3 = this;
            com.tplink.design.text.TPTextField r0 = r3.f58724b
            java.lang.String r0 = r0.getText()
            com.tplink.design.text.TPIndicatorTextField r1 = r3.f58723a
            java.lang.String r1 = r1.getText()
            boolean r0 = r0.equals(r1)
            com.tplink.design.text.TPTextField r1 = r3.f58724b
            java.lang.String r1 = r1.getText()
            boolean r1 = xd.b.i(r1)
            if (r1 == 0) goto L_0x0023
            com.tplink.design.text.TPTextField r0 = r3.f58724b
            r1 = 0
        L_0x001f:
            r0.setError((java.lang.CharSequence) r1)
            goto L_0x0031
        L_0x0023:
            if (r0 != 0) goto L_0x0031
            com.tplink.design.text.TPTextField r0 = r3.f58724b
            android.content.Context r1 = r3.f58726d
            r2 = 2131951706(0x7f13005a, float:1.9539834E38)
            java.lang.String r1 = r1.getString(r2)
            goto L_0x001f
        L_0x0031:
            com.tplink.tpm5.component.account.login.view.z$c r0 = r3.f58733k
            if (r0 == 0) goto L_0x0053
            com.tplink.design.text.TPIndicatorTextField r1 = r3.f58723a
            java.lang.CharSequence r1 = r1.getError()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x004f
            com.tplink.design.text.TPTextField r1 = r3.f58724b
            java.lang.CharSequence r1 = r1.getError()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L_0x004f
            r1 = 1
            goto L_0x0050
        L_0x004f:
            r1 = 0
        L_0x0050:
            r0.c(r1)
        L_0x0053:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.account.login.view.z.h():void");
    }

    private void i() {
        if (this.f58730h) {
            this.f58723a.h(this.f58731i);
            this.f58723a.setPasswordTextIndicator(this.f58726d.getString(R.string.common_password_tip, new Object[]{Integer.valueOf(this.f58727e)}), this.f58726d.getString(R.string.common_password_uppercase_letter), this.f58726d.getString(R.string.common_password_lowercase_letter), this.f58726d.getString(R.string.common_password_number), (String) null);
            return;
        }
        this.f58723a.g(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j(View view, boolean z10) {
        if (!z10) {
            h();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean k(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        f();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l(View view, boolean z10) {
        if (!z10) {
            v(this.f58723a.getText());
        }
        r(z10);
    }

    private void n() {
        TPTextField tPTextField;
        TPIndicatorTextField tPIndicatorTextField = this.f58723a;
        if (tPIndicatorTextField != null && tPIndicatorTextField.getEditText() != null && (tPTextField = this.f58724b) != null && tPTextField.getEditText() != null) {
            this.f58724b.getEditText().setImeOptions(6);
            this.f58724b.addTextChangedListener(new b());
            this.f58724b.getEditText().setOnFocusChangeListener(new w(this));
            this.f58724b.getEditText().setOnEditorActionListener(new x(this));
        }
    }

    private void p() {
        TPIndicatorTextField tPIndicatorTextField = this.f58723a;
        if (tPIndicatorTextField != null && tPIndicatorTextField.getEditText() != null) {
            this.f58723a.getEditText().setImeOptions(5);
            this.f58723a.addTextChangedListener(new a());
            this.f58723a.getEditText().setOnFocusChangeListener(new y(this));
            i();
        }
    }

    private void q(String str, boolean z10) {
        if (this.f58730h) {
            return;
        }
        if (str.length() >= this.f58727e && TextUtils.isEmpty(this.f58723a.getError())) {
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(str);
            this.f58723a.setIndicator(this.f58726d.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
            this.f58723a.g(z10);
            return;
        }
        this.f58723a.g(false);
    }

    private void r(boolean z10) {
        if (this.f58730h && !this.f58731i) {
            this.f58723a.h(z10);
        }
    }

    private void s(String str, boolean z10) {
        if (z10) {
            this.f58723a.setError(str);
        }
    }

    /* access modifiers changed from: private */
    public void t(String str) {
        TPTextField tPTextField;
        String str2;
        if (this.f58726d != null) {
            boolean z10 = true;
            boolean u10 = u(str, true);
            boolean w10 = w(str, false);
            if (!u10 || !w10) {
                z10 = false;
            }
            this.f58732j = z10;
            q(str, u10);
            String text = this.f58723a.getText();
            String text2 = this.f58724b.getText();
            if (TextUtils.isEmpty(text2) || text.equals(text2)) {
                tPTextField = this.f58724b;
                str2 = null;
            } else {
                tPTextField = this.f58724b;
                str2 = this.f58726d.getString(R.string.account_check_pwd_passwords_not_match);
            }
            tPTextField.setError((CharSequence) str2);
            c cVar = this.f58733k;
            if (cVar != null) {
                cVar.a(u10, w10);
            }
        }
    }

    private boolean u(String str, boolean z10) {
        Context context;
        int i10;
        String string;
        if (str.length() > this.f58728f) {
            string = this.f58726d.getString(R.string.please_enter_from_to_characters, new Object[]{Integer.valueOf(this.f58727e), Integer.valueOf(this.f58728f)});
        } else if (!xd.b.k(str)) {
            x(str, z10);
            return false;
        } else {
            if (this.f58729g) {
                if (xd.b.b(str)) {
                    context = this.f58726d;
                    i10 = R.string.password_char_repeat_error_for_singapore;
                } else if (str.equals(this.f58725c)) {
                    context = this.f58726d;
                    i10 = R.string.account_password_same_as_username;
                }
                string = context.getString(i10);
            }
            s((String) null, z10);
            return true;
        }
        s(string, z10);
        return false;
    }

    private void v(String str) {
        String str2;
        TPTextField tPTextField;
        if (this.f58726d != null) {
            boolean z10 = false;
            boolean u10 = u(str, false);
            boolean w10 = w(str, true);
            if (u10 && w10) {
                z10 = true;
            }
            this.f58732j = z10;
            String text = this.f58723a.getText();
            String text2 = this.f58724b.getText();
            if (TextUtils.isEmpty(text2) || text.equals(text2)) {
                tPTextField = this.f58724b;
                str2 = null;
            } else {
                tPTextField = this.f58724b;
                str2 = this.f58726d.getString(R.string.account_check_pwd_passwords_not_match);
            }
            tPTextField.setError((CharSequence) str2);
            c cVar = this.f58733k;
            if (cVar != null) {
                cVar.a(u10, w10);
            }
        }
    }

    private boolean w(String str, boolean z10) {
        String string;
        Context context;
        int i10;
        if (TextUtils.isEmpty(str)) {
            string = this.f58726d.getString(R.string.wireless_psw_length_isp_too_short_tip_strong, new Object[]{Integer.valueOf(this.f58727e)});
        } else if (str.length() > this.f58728f) {
            string = this.f58726d.getString(R.string.please_enter_from_to_characters, new Object[]{Integer.valueOf(this.f58727e), Integer.valueOf(this.f58728f)});
        } else if (!xd.b.k(str)) {
            x(str, z10);
            return false;
        } else {
            if (this.f58729g) {
                if (xd.b.b(str)) {
                    context = this.f58726d;
                    i10 = R.string.password_char_repeat_error_for_singapore;
                } else if (str.equals(this.f58725c)) {
                    context = this.f58726d;
                    i10 = R.string.account_password_same_as_username;
                }
                string = context.getString(i10);
            }
            int length = str.length();
            int i11 = this.f58727e;
            if (length < i11) {
                string = this.f58726d.getString(R.string.wireless_psw_length_isp_too_short_tip_strong, new Object[]{Integer.valueOf(i11)});
            } else if (!B(str, z10)) {
                return false;
            } else {
                s((String) null, z10);
                return true;
            }
        }
        s(string, z10);
        return false;
    }

    private void x(String str, boolean z10) {
        s((!str.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR) || !xd.b.k(str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, ""))) ? this.f58726d.getString(R.string.wireless_psw_invalid) : this.f58726d.getString(R.string.usb_access_account_error_with_blank), z10);
    }

    private boolean y(String str, boolean z10) {
        if (d.i(str)) {
            return true;
        }
        s(this.f58726d.getString(R.string.password_account_brazil_tip_no_symbol, new Object[]{String.valueOf(this.f58727e), String.valueOf(this.f58728f)}), z10);
        return false;
    }

    private boolean z(String str, boolean z10) {
        if (xd.b.g(str)) {
            return true;
        }
        s(this.f58726d.getString(R.string.sign_up_cloud_password_error, new Object[]{Integer.valueOf(this.f58727e), Integer.valueOf(this.f58728f)}), z10);
        return false;
    }

    public z C(TPTextField tPTextField) {
        this.f58724b = tPTextField;
        return this;
    }

    public z D(int i10) {
        this.f58728f = i10;
        return this;
    }

    public z E(int i10) {
        this.f58727e = i10;
        return this;
    }

    public z F(String str, String str2, boolean z10) {
        int i10;
        if (Objects.equals(str, RegionCode.SG.getRegionCode())) {
            this.f58729g = true;
            i10 = 10;
        } else {
            if (Objects.equals(str, RegionCode.BR.getRegionCode())) {
                this.f58730h = true;
                i10 = 8;
            }
            this.f58731i = z10;
            this.f58725c = str2;
            return this;
        }
        this.f58727e = i10;
        this.f58731i = z10;
        this.f58725c = str2;
        return this;
    }

    public z G(c cVar) {
        this.f58733k = cVar;
        return this;
    }

    public void m() {
        p();
        n();
    }

    public z o(TPIndicatorTextField tPIndicatorTextField) {
        this.f58723a = tPIndicatorTextField;
        this.f58726d = tPIndicatorTextField.getContext();
        return this;
    }
}
