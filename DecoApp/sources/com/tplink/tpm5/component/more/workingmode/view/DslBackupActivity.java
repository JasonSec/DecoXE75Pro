package com.tplink.tpm5.component.more.workingmode.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.dialog.b;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.workingmode.repository.bo.BackupBean;
import com.tplink.tpm5.component.more.workingmode.repository.bo.DslBackupBean;
import com.tplink.tpm5.component.more.workingmode.viewmodel.s;
import gk.q2;
import java.util.Objects;
import java.util.regex.Pattern;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

public class DslBackupActivity extends BaseActivity<q2> {
    private static final int Z = 63;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f71973b1 = 118;
    /* access modifiers changed from: private */
    public q2 Q;
    private s S;
    /* access modifiers changed from: private */
    public boolean W = false;
    private final TextWatcher X = new a();
    private c Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            DslBackupActivity dslBackupActivity = DslBackupActivity.this;
            boolean unused = dslBackupActivity.W = dslBackupActivity.O1();
            DslBackupActivity.this.Q.f84620m.setEnabled(DslBackupActivity.this.B2() && DslBackupActivity.this.W);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean A2(@NonNull TPTextField tPTextField, int i10) {
        String string;
        boolean z10 = true;
        if (I2(tPTextField.getText(), i10)) {
            string = null;
        } else {
            z10 = false;
            string = getString(R.string.common_invalid_params_exceed_limit, new Object[]{Integer.valueOf(i10)});
        }
        tPTextField.setError((CharSequence) string);
        return z10;
    }

    /* access modifiers changed from: private */
    public boolean B2() {
        if (this.Q.f84617j.I()) {
            return z2() && A2(this.Q.f84609b, 63) && A2(this.Q.f84622o, 118) && A2(this.Q.f84619l, 118);
        }
        return true;
    }

    private int C2(String str) {
        return DslBackupBean.ModemStatus.IDENTIFYING.equals(str) ? R.string.backup_modem_detecting : "connecting".equals(str) ? R.string.common_connecting : "connected".equals(str) ? R.string.m6_automation_add_new_task_trigger_complete_connected : "disconnected".equals(str) ? R.string.common_no_service : R.string.backup_modem_unplugged;
    }

    /* access modifiers changed from: private */
    public void D2(Boolean bool) {
        if (bool != null) {
            b.d();
            if (!bool.booleanValue()) {
                nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
                this.Q.f84620m.setEnabled(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public void E2(DslBackupBean dslBackupBean) {
        if (dslBackupBean != null) {
            this.Q.f84611d.setContentText(C2(dslBackupBean.getStatus()));
            if (!this.W) {
                this.Q.f84617j.setVisibility(0);
                if ("manual".equals(dslBackupBean.getConnectionType())) {
                    this.Q.f84617j.setActionChecked(true);
                    this.Q.f84616i.setVisibility(0);
                } else {
                    this.Q.f84617j.setActionChecked(false);
                    this.Q.f84616i.setVisibility(8);
                }
                DslBackupBean.DialConfig dialConfig = dslBackupBean.getDialConfig();
                if (dialConfig == null || dialConfig.getNumber() == null) {
                    this.Q.f84615h.setText("");
                } else {
                    this.Q.f84615h.setText(dialConfig.getNumber());
                }
                if (dialConfig == null || dialConfig.getApn() == null) {
                    this.Q.f84609b.setText("");
                } else {
                    this.Q.f84609b.setText(dialConfig.getApn());
                }
                if (dialConfig == null || dialConfig.getUsername() == null) {
                    this.Q.f84622o.setText("");
                } else {
                    this.Q.f84622o.setText(dialConfig.getUsername());
                }
                if (dialConfig == null || dialConfig.getPassword() == null) {
                    this.Q.f84619l.setText("");
                } else {
                    this.Q.f84619l.setText(dialConfig.getPassword());
                }
            } else {
                return;
            }
        } else {
            this.Q.f84611d.setContentText((int) R.string.backup_modem_unplugged);
            this.Q.f84617j.setVisibility(0);
            this.Q.f84616i.setVisibility(0);
        }
        this.Q.f84620m.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public void F2(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            b.d();
            nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
            this.Q.f84612e.getActionSwitch().toggle();
            q2 q2Var = this.Q;
            int i10 = 0;
            q2Var.f84610c.setVisibility(q2Var.f84612e.I() ? 0 : 8);
            q2 q2Var2 = this.Q;
            Button button = q2Var2.f84620m;
            if (!q2Var2.f84612e.I()) {
                i10 = 8;
            }
            button.setVisibility(i10);
        }
    }

    private void G2() {
        l2(R.string.working_mode_backup_lte);
        if (this.S.L()) {
            this.Q.f84618k.getRoot().setVisibility(0);
        }
        this.Q.f84612e.setActionCheckedChangeListener(new q(this));
        this.Q.f84617j.setActionCheckedChangeListener(new r(this));
        this.Q.f84620m.setOnClickListener(new s(this));
        if (this.Q.f84615h.getEditText() != null) {
            this.Q.f84615h.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(63)});
        }
        if (this.Q.f84609b.getEditText() != null) {
            this.Q.f84609b.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(63)});
        }
        if (this.Q.f84622o.getEditText() != null) {
            this.Q.f84622o.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(118)});
        }
        if (this.Q.f84619l.getEditText() != null) {
            this.Q.f84619l.getEditText().setFilters(new InputFilter[]{new InputFilter.LengthFilter(118)});
        }
        this.Q.f84615h.addTextChangedListener(this.X);
        this.Q.f84609b.addTextChangedListener(this.X);
        this.Q.f84622o.addTextChangedListener(this.X);
        this.Q.f84619l.addTextChangedListener(this.X);
    }

    private boolean H2(String str) {
        return Pattern.compile("[0-9*#]{0,63}").matcher(str).matches();
    }

    private boolean I2(String str, int i10) {
        return TextUtils.isEmpty(str) || str.length() <= i10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (!z11) {
            return;
        }
        if (this.S.L()) {
            onPageReadOnly(this.Q.getRoot());
            this.Q.f84612e.setActionChecked(!z10);
            return;
        }
        this.S.g0(new BackupBean(this.S.F(), BackupBean.BackupType.DSL_LTE, z10));
        int i10 = 0;
        this.Q.f84610c.setVisibility(z10 ? 0 : 8);
        Button button = this.Q.f84620m;
        if (!z10) {
            i10 = 8;
        }
        button.setVisibility(i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            boolean z12 = true;
            if (this.S.L()) {
                onPageReadOnly(this.Q.getRoot());
                this.Q.f84617j.setActionChecked(!z10);
                return;
            }
            this.W = O1();
            Group group = this.Q.f84616i;
            if (z10) {
                group.setVisibility(0);
                Button button = this.Q.f84620m;
                if (!B2() || !this.W) {
                    z12 = false;
                }
                button.setEnabled(z12);
                return;
            }
            group.setVisibility(8);
            this.Q.f84620m.setEnabled(this.W);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/workingmode/view/DslBackupActivity", "lambda$initView$2", new Object[]{view}))) {
            if (this.S.L()) {
                onPageReadOnly(this.Q.getRoot());
                return;
            }
            b.o(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            M2();
        }
    }

    private void M2() {
        String str = this.Q.f84617j.I() ? "manual" : "auto";
        String str2 = "";
        String text = TextUtils.isEmpty(this.Q.f84615h.getText()) ? str2 : this.Q.f84615h.getText();
        String text2 = TextUtils.isEmpty(this.Q.f84609b.getText()) ? str2 : this.Q.f84609b.getText();
        String text3 = TextUtils.isEmpty(this.Q.f84622o.getText()) ? str2 : this.Q.f84622o.getText();
        if (!TextUtils.isEmpty(this.Q.f84619l.getText())) {
            str2 = this.Q.f84619l.getText();
        }
        DslBackupBean dslBackupBean = new DslBackupBean(str, new DslBackupBean.DialConfig(text, text2, text3, str2));
        b.o(this, Integer.valueOf(R.string.common_waiting), (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        this.Q.f84620m.setEnabled(false);
        this.S.f0(dslBackupBean);
    }

    private void N2() {
        this.S.t().j(this, new m(this));
        this.S.H().j(this, new n(this));
        this.S.v().j(this, new o(this));
        this.S.w().j(this, new p(this));
    }

    /* access modifiers changed from: private */
    public void O2(BackupBean backupBean) {
        if (backupBean != null) {
            this.Q.f84612e.setActionChecked(backupBean.isEnable());
            int i10 = 0;
            this.Q.f84610c.setVisibility(backupBean.isEnable() ? 0 : 8);
            Button button = this.Q.f84620m;
            if (!backupBean.isEnable()) {
                i10 = 8;
            }
            button.setVisibility(i10);
        }
    }

    private boolean z2() {
        if (H2(this.Q.f84615h.getText())) {
            this.Q.f84615h.setError((CharSequence) null);
            return true;
        }
        this.Q.f84615h.setError((CharSequence) getString(R.string.common_invalid_params_dial_number, new Object[]{0, 63, "*#"}));
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        DslBackupBean f10 = this.S.v().f();
        if (f10 == null || "manual".equals(f10.getConnectionType()) != this.Q.f84617j.I()) {
            return true;
        }
        String str = "";
        String number = f10.getDialConfig() == null ? str : f10.getDialConfig().getNumber();
        String apn = f10.getDialConfig() == null ? str : f10.getDialConfig().getApn();
        String username = f10.getDialConfig() == null ? str : f10.getDialConfig().getUsername();
        if (f10.getDialConfig() != null) {
            str = f10.getDialConfig().getPassword();
        }
        return !Objects.equals(number, this.Q.f84615h.getText()) || !Objects.equals(apn, this.Q.f84609b.getText()) || !Objects.equals(username, this.Q.f84622o.getText()) || !Objects.equals(str, this.Q.f84619l.getText());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.S = (s) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(s.class);
        G2();
        N2();
    }

    /* access modifiers changed from: protected */
    public void onCreate(@androidx.annotation.Nullable Bundle bundle) {
        getWindow().addFlags(8192);
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        s sVar = this.S;
        if (sVar != null) {
            sVar.i0();
        }
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        s sVar = this.S;
        if (sVar != null) {
            sVar.h0();
        }
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: y2 */
    public q2 t1(@androidx.annotation.Nullable Bundle bundle) {
        q2 c10 = q2.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }
}
