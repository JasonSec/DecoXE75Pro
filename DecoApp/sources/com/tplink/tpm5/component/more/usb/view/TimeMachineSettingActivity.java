package com.tplink.tpm5.component.more.usb.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.more.usb.adapter.d;
import com.tplink.tpm5.component.more.usb.bean.TimeMachineDeviceBean;
import gk.p6;
import java.util.Objects;
import sb.c;

public class TimeMachineSettingActivity extends BaseActivity {

    /* renamed from: b1  reason: collision with root package name */
    private static final int f65685b1 = 500;
    /* access modifiers changed from: private */
    public p6 Q;
    /* access modifiers changed from: private */
    public MenuItem S;
    private String W;
    /* access modifiers changed from: private */
    public long X = 0;
    /* access modifiers changed from: private */
    public TimeMachineDeviceBean Y;
    private c Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            TimeMachineSettingActivity timeMachineSettingActivity = TimeMachineSettingActivity.this;
            long unused = timeMachineSettingActivity.X = timeMachineSettingActivity.y2(timeMachineSettingActivity.Q.f84373h.getText().trim());
            boolean z10 = false;
            if (!TimeMachineSettingActivity.this.H2()) {
                tPTextField = TimeMachineSettingActivity.this.Q.f84373h;
                str = TimeMachineSettingActivity.this.getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{1, 999999});
            } else {
                tPTextField = TimeMachineSettingActivity.this.Q.f84373h;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            if (TimeMachineSettingActivity.this.S != null) {
                MenuItem w22 = TimeMachineSettingActivity.this.S;
                if (TimeMachineSettingActivity.this.H2() && TimeMachineSettingActivity.this.X != TimeMachineSettingActivity.this.Y.getStorageLimit()) {
                    z10 = true;
                }
                w22.setEnabled(z10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A2() {
        l2(R.string.usb_disk);
        d dVar = new d(this, this.Y);
        this.Q.f84368c.setVisibility(0);
        this.Q.f84368c.setAdapter(dVar);
        dVar.i(new u(this, dVar));
    }

    private void B2() {
        String str;
        TPTextField tPTextField;
        l2(R.string.usb_storage_limit);
        this.Q.f84369d.setVisibility(0);
        this.Q.f84369d.setEndIcon((int) R.drawable.svg_hook);
        this.Q.f84369d.setTitleText((int) R.string.parent_control_time_limit_no_limit);
        this.Q.f84370e.setVisibility(0);
        this.Q.f84370e.setEndIcon((int) R.drawable.svg_hook);
        this.Q.f84370e.setTitleText((int) R.string.usb_time_machine_set_storage_limit);
        if (this.Y.getStorageLimit() == 0) {
            this.Q.f84369d.getEndIcon().setVisibility(0);
            this.Q.f84370e.getEndIcon().setVisibility(8);
            this.Q.f84371f.setVisibility(8);
            tPTextField = this.Q.f84373h;
            str = String.valueOf(500);
        } else {
            this.Q.f84369d.getEndIcon().setVisibility(8);
            this.Q.f84370e.getEndIcon().setVisibility(0);
            this.Q.f84371f.setVisibility(0);
            tPTextField = this.Q.f84373h;
            str = String.valueOf(this.Y.getStorageLimit() / 1024);
        }
        tPTextField.setText(str);
        this.Q.f84369d.setOnClickListener(new v(this));
        this.Q.f84370e.setOnClickListener(new w(this));
        this.Q.f84373h.setSuffixText(getString(R.string.common_gb_no_blank, new Object[]{""}));
        this.Q.f84373h.setHelperText(getString(R.string.advanced_vlan_error_range_hint_format, new Object[]{1, 999999}));
        this.Q.f84373h.addTextChangedListener(new a());
        EditText editText = this.Q.f84373h.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = this.Q.f84373h.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = this.Q.f84373h.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new x(this));
    }

    private void C2() {
        String str = this.W;
        str.hashCode();
        if (str.equals(TimeMachineActivity.f65671b1)) {
            A2();
        } else if (str.equals(TimeMachineActivity.f65672i1)) {
            B2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D2(d dVar, View view, String str, String str2) {
        TimeMachineDeviceBean timeMachineDeviceBean = this.Y;
        timeMachineDeviceBean.selectUsbPartition(str, str2, timeMachineDeviceBean.getStorageLimit());
        dVar.j(this.Y);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        boolean z10 = true;
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineSettingActivity", "lambda$initTimeMachineStorageView$1", new Object[]{view}))) {
            this.Q.f84369d.getEndIcon().setVisibility(0);
            this.Q.f84370e.getEndIcon().setVisibility(8);
            this.Q.f84371f.setVisibility(8);
            this.X = 0;
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                if (0 == this.Y.getStorageLimit()) {
                    z10 = false;
                }
                menuItem.setEnabled(z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F2(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        boolean z10 = true;
        if (!this.Z.b(sb.d.b("com/tplink/tpm5/component/more/usb/view/TimeMachineSettingActivity", "lambda$initTimeMachineStorageView$2", new Object[]{view}))) {
            this.Q.f84369d.getEndIcon().setVisibility(8);
            this.Q.f84370e.getEndIcon().setVisibility(0);
            this.Q.f84371f.setVisibility(0);
            long y22 = y2(this.Q.f84373h.getText().trim());
            this.X = y22;
            MenuItem menuItem = this.S;
            if (menuItem != null) {
                if (y22 == this.Y.getStorageLimit()) {
                    z10 = false;
                }
                menuItem.setEnabled(z10);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean G2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f84373h.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public boolean H2() {
        long j10 = this.X;
        return j10 >= 1 && j10 <= 999999;
    }

    /* access modifiers changed from: private */
    public long y2(String str) {
        try {
            return (long) Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private void z2() {
        this.Y.selectUsbPartition((String) null, (String) null, this.X * 1024);
        finish();
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            return menuItem.isEnabled();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
    }

    public void finish() {
        Intent intent = new Intent();
        intent.putExtra(TimeMachineActivity.f65673v1, this.Y);
        setResult(-1, intent);
        super.finish();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        if (this.W.equals(TimeMachineActivity.f65672i1)) {
            getMenuInflater().inflate(R.menu.mp_menu_save, menu);
            MenuItem findItem = menu.findItem(R.id.common_save);
            this.S = findItem;
            findItem.setEnabled(false);
        }
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        z2();
        return true;
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable Bundle bundle) {
        p6 c10 = p6.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        if (getIntent() != null) {
            this.W = getIntent().getStringExtra(UsbSettingActivity.Y);
            this.Y = (TimeMachineDeviceBean) getIntent().getSerializableExtra(TimeMachineActivity.f65673v1);
        }
        C2();
    }
}
