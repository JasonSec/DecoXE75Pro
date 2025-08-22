package com.tplink.tpm5.component.more.wireless.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.wireless.adapter.p;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import gk.q0;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Objects;
import sb.c;
import sb.d;

public class CaptivePortalDetailActivity extends BaseActivity {

    /* renamed from: i1  reason: collision with root package name */
    public static final String f71080i1 = "pageMode";

    /* renamed from: v1  reason: collision with root package name */
    public static final int f71081v1 = 1;

    /* renamed from: x1  reason: collision with root package name */
    public static final int f71082x1 = 2;

    /* renamed from: y1  reason: collision with root package name */
    public static final int f71083y1 = 3;
    private int Q = 1;
    /* access modifiers changed from: private */
    public q0 S;
    private Integer W = null;
    /* access modifiers changed from: private */
    public CaptivePortalBean.AuthenticationBean X = null;
    private CaptivePortalBean.RedirectUrlBean Y = null;
    /* access modifiers changed from: private */
    public MenuItem Z;

    /* renamed from: b1  reason: collision with root package name */
    private c f71084b1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            boolean z10 = false;
            boolean z11 = CaptivePortalDetailActivity.this.S.f84585c.getActionRadio().isChecked() || CaptivePortalDetailActivity.this.B2(editable.toString(), true);
            if (z11) {
                CaptivePortalDetailActivity.this.S.f84589g.setErrorEnabled(false);
            }
            if (CaptivePortalDetailActivity.this.Z != null) {
                MenuItem x22 = CaptivePortalDetailActivity.this.Z;
                if (CaptivePortalDetailActivity.this.O1() && z11) {
                    z10 = true;
                }
                x22.setEnabled(z10);
            }
            if (editable.toString().equals(CaptivePortalDetailActivity.this.X == null ? "" : CaptivePortalDetailActivity.this.X.getPassword())) {
                CaptivePortalDetailActivity.this.S.f84589g.setSelectionEnd();
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        /* JADX WARNING: Removed duplicated region for block: B:10:0x003d  */
        /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
        /* JADX WARNING: Removed duplicated region for block: B:7:0x0028  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void afterTextChanged(android.text.Editable r5) {
            /*
                r4 = this;
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r5 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                gk.q0 r5 = r5.S
                com.tplink.design.list.TPSingleLineItemView r5 = r5.f84593k
                boolean r5 = r5.I()
                r0 = 0
                r1 = 1
                if (r5 == 0) goto L_0x0025
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r5 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                gk.q0 r2 = r5.S
                com.tplink.design.text.TPTextField r2 = r2.f84595m
                java.lang.String r2 = r2.getText()
                boolean r5 = r5.D2(r2)
                if (r5 == 0) goto L_0x0023
                goto L_0x0025
            L_0x0023:
                r5 = r0
                goto L_0x0026
            L_0x0025:
                r5 = r1
            L_0x0026:
                if (r5 == 0) goto L_0x0035
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r2 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                gk.q0 r2 = r2.S
                com.tplink.design.text.TPTextField r2 = r2.f84595m
                java.lang.String r3 = ""
                r2.setError((java.lang.CharSequence) r3)
            L_0x0035:
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r2 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                android.view.MenuItem r2 = r2.Z
                if (r2 == 0) goto L_0x0051
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r2 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                android.view.MenuItem r2 = r2.Z
                com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity r3 = com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.this
                boolean r3 = r3.O1()
                if (r3 == 0) goto L_0x004e
                if (r5 == 0) goto L_0x004e
                r0 = r1
            L_0x004e:
                r2.setEnabled(r0)
            L_0x0051:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.b.afterTextChanged(android.text.Editable):void");
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean A2(String str, boolean z10) {
        if (str.length() >= 8) {
            return true;
        }
        if (!z10) {
            return false;
        }
        this.S.f84589g.setError((CharSequence) getString(R.string.captive_portal_auth_type_passwd_error));
        return false;
    }

    /* access modifiers changed from: private */
    public boolean B2(String str, boolean z10) {
        if (str.contains(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)) {
            if (z10) {
                this.S.f84589g.setError((CharSequence) getString(R.string.usb_access_account_error_with_blank));
            }
            return false;
        } else if (str.length() > 16) {
            if (z10) {
                this.S.f84589g.setError((CharSequence) getString(R.string.captive_portal_auth_type_passwd_error));
            }
            return false;
        } else if (str.isEmpty() || str.matches("^([A-Za-z0-9`~!@#$\\\\%^&*()-=_+\\[\\]{};:'\"|/?.,<> ])+$")) {
            return true;
        } else {
            if (z10) {
                this.S.f84589g.setError((CharSequence) getString(R.string.wireless_psw_invalid));
            }
            return false;
        }
    }

    private boolean C2(String str) {
        TPTextField tPTextField;
        String string;
        if (str.length() < 1) {
            tPTextField = this.S.f84595m;
            string = getString(R.string.common_input_length_limit, new Object[]{1, 128});
        } else if (str.contains(com.alibaba.android.arouter.utils.b.f17338h) && !str.startsWith(com.alibaba.android.arouter.utils.b.f17338h) && !str.endsWith(com.alibaba.android.arouter.utils.b.f17338h)) {
            return true;
        } else {
            tPTextField = this.S.f84595m;
            string = getString(R.string.captive_portal_invalid_url);
        }
        tPTextField.setError((CharSequence) string);
        return false;
    }

    /* access modifiers changed from: private */
    public boolean D2(String str) {
        if (str.length() <= 128) {
            return true;
        }
        this.S.f84595m.setError((CharSequence) getString(R.string.common_input_length_limit, new Object[]{1, 128}));
        return false;
    }

    private void E2(String str, String[] strArr) {
        Integer num;
        int i10;
        if (this.Q == 2) {
            if (strArr[0].equals(str)) {
                i10 = -1;
            } else if (strArr[1].equals(str)) {
                i10 = 3600;
            } else if (strArr[2].equals(str)) {
                i10 = 7200;
            } else if (strArr[3].equals(str)) {
                i10 = 14400;
            } else if (strArr[4].equals(str)) {
                i10 = 28800;
            } else {
                num = null;
                this.W = num;
            }
            num = Integer.valueOf(i10);
            this.W = num;
        }
    }

    private void F2() {
        l2(R.string.cpe_profile_authentication_type);
        this.S.f84590h.setVisibility(0);
        this.S.f84585c.getActionRadio().setImportantForAccessibility(2);
        this.S.f84587e.getActionRadio().setImportantForAccessibility(2);
        this.S.f84585c.getActionRadio().setClickable(false);
        this.S.f84587e.getActionRadio().setClickable(false);
        this.S.f84587e.setOnClickListener(new o0(this));
        this.S.f84585c.setOnClickListener(new p0(this));
        this.S.f84589g.V(new a());
        this.S.f84589g.T(new q0(this));
        if (this.S.f84589g.getEditText() != null) {
            this.S.f84589g.getEditText().setImeOptions(6);
            this.S.f84589g.getEditText().setOnEditorActionListener(new r0(this));
        }
        CaptivePortalBean.AuthenticationBean authenticationBean = this.X;
        if (authenticationBean != null) {
            R2(!"none".equals(authenticationBean.getEncryptionType()));
            this.S.f84589g.setText(this.X.getPassword() == null ? "" : this.X.getPassword());
            this.S.f84589g.setSelectionEnd();
        }
    }

    private void G2() {
        l2(R.string.captive_portal_redirect);
        int i10 = 0;
        this.S.f84591i.setVisibility(0);
        this.S.f84593k.setActionCheckedChangeListener(new s0(this));
        this.S.f84595m.addTextChangedListener(new b());
        if (this.S.f84595m.getEditText() != null) {
            this.S.f84595m.getEditText().setOnFocusChangeListener(new t0(this));
            this.S.f84595m.getEditText().setImeOptions(6);
            this.S.f84595m.getEditText().setOnEditorActionListener(new u0(this));
        }
        CaptivePortalBean.RedirectUrlBean redirectUrlBean = this.Y;
        if (redirectUrlBean != null) {
            boolean equals = Boolean.TRUE.equals(redirectUrlBean.getEnable());
            this.S.f84593k.setActionChecked(equals);
            TPConstraintCardView tPConstraintCardView = this.S.f84594l;
            if (!equals) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
            if (this.S.f84595m.getEditText() != null) {
                this.S.f84595m.setText(this.Y.getUrl() == null ? "" : this.Y.getUrl());
                this.S.f84595m.getEditText().setSelection(this.S.f84595m.getText().length());
            }
        }
    }

    private void H2() {
        String str;
        l2(R.string.captive_portal_time_limit);
        this.S.f84592j.setVisibility(0);
        String[] strArr = {getString(R.string.client_duration_always), getString(R.string.thermostat_fan_time_hour, new Object[]{1}), getString(R.string.thermostat_fan_time_hours, new Object[]{2}), getString(R.string.thermostat_fan_time_hours, new Object[]{4}), getString(R.string.thermostat_fan_time_hours, new Object[]{8})};
        p pVar = new p(this, Arrays.asList(strArr));
        this.S.f84600r.setAdapter(pVar);
        Integer num = this.W;
        if (num == null || num.intValue() == -1) {
            str = getString(R.string.client_duration_always);
        } else if (this.W.intValue() / 3600 == 1) {
            str = getString(R.string.thermostat_fan_time_hour, new Object[]{1});
        } else {
            str = getString(R.string.thermostat_fan_time_hours, new Object[]{Integer.valueOf(this.W.intValue() / 3600)});
        }
        pVar.m(str);
        pVar.n(new n0(this, strArr));
    }

    private void I2() {
        int i10 = this.Q;
        if (i10 == 1) {
            F2();
        } else if (i10 == 2) {
            H2();
        } else if (i10 == 3) {
            G2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(View view) {
        if (this.f71084b1 == null) {
            this.f71084b1 = new c();
        }
        if (!this.f71084b1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalDetailActivity", "lambda$initAuthenticationType$0", new Object[]{view})) && !this.S.f84587e.getActionRadio().isChecked()) {
            R2(true);
            MenuItem menuItem = this.Z;
            if (menuItem != null) {
                menuItem.setEnabled(O1());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        if (this.f71084b1 == null) {
            this.f71084b1 = new c();
        }
        if (!this.f71084b1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalDetailActivity", "lambda$initAuthenticationType$1", new Object[]{view})) && !this.S.f84585c.getActionRadio().isChecked()) {
            R2(false);
            MenuItem menuItem = this.Z;
            if (menuItem != null) {
                menuItem.setEnabled(O1());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view, boolean z10) {
        q0 q0Var = this.S;
        if (z10) {
            q0Var.f84589g.setSelectionEnd();
            return;
        }
        boolean z11 = true;
        boolean z12 = q0Var.f84585c.getActionRadio().isChecked() || (A2(this.S.f84589g.getText(), true) && B2(this.S.f84589g.getText(), false));
        if (z12) {
            this.S.f84589g.setErrorEnabled(false);
        }
        MenuItem menuItem = this.Z;
        if (menuItem != null) {
            if (!O1() || !z12) {
                z11 = false;
            }
            menuItem.setEnabled(z11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean M2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.S.f84589g.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            if (!z10) {
                com.tplink.libtputility.platform.a.m(this);
            }
            this.S.f84594l.setVisibility(z10 ? 0 : 8);
            MenuItem menuItem = this.Z;
            if (menuItem != null) {
                menuItem.setEnabled(O1());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view, boolean z10) {
        q0 q0Var = this.S;
        if (z10) {
            q0Var.f84595m.getEditText().setSelection(this.S.f84595m.getText().length());
            return;
        }
        boolean z11 = true;
        boolean z12 = !q0Var.f84593k.I() || (C2(this.S.f84595m.getText()) && D2(this.S.f84595m.getText()));
        if (z12) {
            this.S.f84595m.setErrorEnabled(false);
        }
        MenuItem menuItem = this.Z;
        if (menuItem != null) {
            if (!O1() || !z12) {
                z11 = false;
            }
            menuItem.setEnabled(z11);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean P2(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        this.S.f84595m.getEditText().clearFocus();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(String[] strArr, View view) {
        if (this.f71084b1 == null) {
            this.f71084b1 = new c();
        }
        if (!this.f71084b1.b(d.b("com/tplink/tpm5/component/more/wireless/view/CaptivePortalDetailActivity", "lambda$initTimeLimit$4", new Object[]{view}))) {
            E2((String) view.getTag(), strArr);
        }
    }

    private void R2(boolean z10) {
        Window window = getWindow();
        if (z10) {
            window.addFlags(8192);
        } else {
            window.clearFlags(8192);
        }
        if (!z10) {
            com.tplink.libtputility.platform.a.m(this);
        }
        this.S.f84585c.getActionRadio().setChecked(!z10);
        this.S.f84587e.getActionRadio().setChecked(z10);
        int i10 = 0;
        this.S.f84586d.setVisibility(z10 ? 0 : 4);
        TextView textView = this.S.f84588f;
        if (!z10) {
            i10 = 8;
        }
        textView.setVisibility(i10);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        int i10 = this.Q;
        if (i10 == 1) {
            String str = this.S.f84585c.getActionRadio().isChecked() ? "none" : "normal";
            String text = this.S.f84589g.getText();
            if (this.X != null) {
                return "normal".equals(str) ? !Objects.equals(this.X.getEncryptionType(), str) || !Objects.equals(this.X.getPassword(), text) : !"none".equals(this.X.getEncryptionType());
            }
            return false;
        } else if (i10 != 3) {
            return super.O1();
        } else {
            boolean I = this.S.f84593k.I();
            String text2 = this.S.f84595m.getText();
            CaptivePortalBean.RedirectUrlBean redirectUrlBean = this.Y;
            if (redirectUrlBean != null) {
                return I ? !Objects.equals(redirectUrlBean.getEnable(), Boolean.TRUE) || !Objects.equals(this.Y.getUrl(), text2) : Boolean.TRUE.equals(redirectUrlBean.getEnable());
            }
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        I2();
    }

    public void onBackPressed() {
        String str;
        Serializable serializable;
        Intent intent = new Intent();
        int i10 = this.Q;
        if (i10 == 2) {
            str = CaptivePortalActivity.f71072v1;
            serializable = this.W;
        } else if (i10 == 1) {
            str = CaptivePortalActivity.f71073x1;
            serializable = this.X;
        } else {
            if (i10 == 3) {
                str = CaptivePortalActivity.f71074y1;
                serializable = this.Y;
            }
            setResult(-1, intent);
            finish();
        }
        intent.putExtra(str, serializable);
        setResult(-1, intent);
        finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_done, menu);
        MenuItem findItem = menu.findItem(R.id.common_done);
        this.Z = findItem;
        boolean z10 = false;
        findItem.setEnabled(false);
        MenuItem menuItem = this.Z;
        int i10 = this.Q;
        if (i10 == 1 || i10 == 3) {
            z10 = true;
        }
        menuItem.setVisible(z10);
        return true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0066, code lost:
        if (r6 != null) goto L_0x00a9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00a7, code lost:
        if (r6 != null) goto L_0x00a9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onOptionsItemSelected(android.view.MenuItem r6) {
        /*
            r5 = this;
            int r0 = r6.getItemId()
            r1 = 16908332(0x102002c, float:2.3877352E-38)
            r2 = 1
            if (r0 != r1) goto L_0x000e
            r5.onBackPressed()
            return r2
        L_0x000e:
            int r0 = r6.getItemId()
            r1 = 2131297776(0x7f0905f0, float:1.8213506E38)
            if (r0 != r1) goto L_0x00b4
            com.tplink.libtputility.platform.a.m(r5)
            int r6 = r5.Q
            r0 = 0
            if (r6 != r2) goto L_0x0069
            gk.q0 r6 = r5.S
            com.tplink.design.list.TPTwoLineItemView r6 = r6.f84585c
            com.tplink.design.radio.TPRadioButton r6 = r6.getActionRadio()
            boolean r6 = r6.isChecked()
            java.lang.String r1 = "normal"
            if (r6 == 0) goto L_0x0032
            java.lang.String r6 = "none"
            goto L_0x0033
        L_0x0032:
            r6 = r1
        L_0x0033:
            gk.q0 r3 = r5.S
            com.tplink.design.text.TPInnerErrorTextField r3 = r3.f84589g
            java.lang.String r3 = r3.getText()
            boolean r4 = r5.A2(r3, r2)
            if (r4 != 0) goto L_0x0049
            android.view.MenuItem r6 = r5.Z
            if (r6 == 0) goto L_0x0048
            r6.setEnabled(r0)
        L_0x0048:
            return r2
        L_0x0049:
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$AuthenticationBean r0 = r5.X
            if (r0 != 0) goto L_0x0054
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$AuthenticationBean r0 = new com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$AuthenticationBean
            r0.<init>()
            r5.X = r0
        L_0x0054:
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$AuthenticationBean r0 = r5.X
            r0.setEncryptionType(r6)
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x0064
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$AuthenticationBean r6 = r5.X
            r6.setPassword(r3)
        L_0x0064:
            android.view.MenuItem r6 = r5.Z
            if (r6 == 0) goto L_0x00b0
            goto L_0x00a9
        L_0x0069:
            r1 = 3
            if (r6 != r1) goto L_0x00b3
            gk.q0 r6 = r5.S
            com.tplink.design.list.TPSingleLineItemView r6 = r6.f84593k
            boolean r6 = r6.I()
            gk.q0 r1 = r5.S
            com.tplink.design.text.TPTextField r1 = r1.f84595m
            java.lang.String r1 = r1.getText()
            boolean r3 = r5.C2(r1)
            if (r3 != 0) goto L_0x008a
            android.view.MenuItem r6 = r5.Z
            if (r6 == 0) goto L_0x0089
            r6.setEnabled(r0)
        L_0x0089:
            return r2
        L_0x008a:
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$RedirectUrlBean r0 = r5.Y
            if (r0 != 0) goto L_0x0095
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$RedirectUrlBean r0 = new com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$RedirectUrlBean
            r0.<init>()
            r5.Y = r0
        L_0x0095:
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$RedirectUrlBean r0 = r5.Y
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r6)
            r0.setEnable(r3)
            if (r6 == 0) goto L_0x00a5
            com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean$RedirectUrlBean r6 = r5.Y
            r6.setUrl(r1)
        L_0x00a5:
            android.view.MenuItem r6 = r5.Z
            if (r6 == 0) goto L_0x00b0
        L_0x00a9:
            boolean r0 = r5.O1()
            r6.setEnabled(r0)
        L_0x00b0:
            r5.onBackPressed()
        L_0x00b3:
            return r2
        L_0x00b4:
            boolean r6 = super.onOptionsItemSelected(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.CaptivePortalDetailActivity.onOptionsItemSelected(android.view.MenuItem):boolean");
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        q0 c10 = q0.c(getLayoutInflater());
        this.S = c10;
        setContentView((View) c10.getRoot());
        int intExtra = getIntent().getIntExtra(f71080i1, 1);
        this.Q = intExtra;
        if (intExtra == 2) {
            this.W = Integer.valueOf(getIntent().getIntExtra(CaptivePortalActivity.f71072v1, -1));
        } else if (intExtra == 1) {
            this.X = (CaptivePortalBean.AuthenticationBean) getIntent().getSerializableExtra(CaptivePortalActivity.f71073x1);
        } else if (intExtra == 3) {
            this.Y = (CaptivePortalBean.RedirectUrlBean) getIntent().getSerializableExtra(CaptivePortalActivity.f71074y1);
        }
    }
}
