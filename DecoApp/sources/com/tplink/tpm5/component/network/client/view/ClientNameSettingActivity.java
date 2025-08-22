package com.tplink.tpm5.component.network.client.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.viewmodel.h4;
import gk.k1;
import org.jetbrains.annotations.Nullable;

public class ClientNameSettingActivity extends BaseActivity {
    /* access modifiers changed from: private */
    public k1 Q;
    /* access modifiers changed from: private */
    public MenuItem S;
    private ClientBean W;
    /* access modifiers changed from: private */
    public String X;
    private h4 Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String str;
            TPTextField tPTextField;
            String obj = editable.toString();
            boolean z10 = false;
            if (obj.length() > 128) {
                tPTextField = ClientNameSettingActivity.this.Q.f83082c;
                str = ClientNameSettingActivity.this.getString(R.string.please_enter_from_to_characters, new Object[]{1, 128});
            } else {
                tPTextField = ClientNameSettingActivity.this.Q.f83082c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            if (ClientNameSettingActivity.this.S != null) {
                if (!TextUtils.isEmpty(obj) && obj.length() <= 128 && (TextUtils.isEmpty(ClientNameSettingActivity.this.X) || !ClientNameSettingActivity.this.X.equals(obj))) {
                    z10 = true;
                }
                ClientNameSettingActivity.this.S.setEnabled(z10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void r2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (ClientBean) extras.getSerializable("client");
        }
    }

    private void s2() {
        l2(R.string.device_clients_name_title);
        this.Q.f83082c.addTextChangedListener(new a());
        if (this.Q.f83082c.getEditText() != null) {
            this.Q.f83082c.getEditText().setImeOptions(6);
            this.Q.f83082c.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.Q.f83082c.getEditText().setOnEditorActionListener(new b6(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean t2(TextView textView, int i10, KeyEvent keyEvent) {
        MenuItem menuItem;
        if (6 != i10 || (menuItem = this.S) == null || !menuItem.isEnabled()) {
            return false;
        }
        u2();
        return false;
    }

    private void u2() {
        String str;
        String text = this.Q.f83082c.getText();
        ClientBean clientBean = this.W;
        if (clientBean != null) {
            clientBean.setName(text);
            this.W.setUserSetNameType(true);
            str = this.W.getClientType();
            ClientBean clientBean2 = new ClientBean();
            clientBean2.setName(text);
            clientBean2.setUserSetNameType(true);
            clientBean2.setEnablePriority(this.W.isEnablePriority());
            clientBean2.setRemainTime(this.W.getRemainTime());
            clientBean2.setMac(this.W.getMac());
            clientBean2.setSpaceId(this.W.getSpaceId());
            if (!this.Y.t() || TextUtils.isEmpty(this.W.getClientTypeBackup())) {
                clientBean2.setClientType(str);
            } else {
                clientBean2.setClientType(this.W.getClientTypeBackup());
                clientBean2.setCustomClientType(this.W.getCustomClientType());
                clientBean2.setHasSetClientType(this.W.getHasSetClientType());
            }
            this.Y.H(clientBean2, this.W.getInterfaceType(), false);
        } else {
            str = "";
        }
        Intent intent = new Intent();
        intent.putExtra("device_device_name", text);
        intent.putExtra("device_type", str);
        setResult(-1, intent);
        finish();
    }

    private void v2() {
        ClientBean clientBean = this.W;
        if (clientBean != null) {
            this.X = clientBean.getName();
        }
        if (!TextUtils.isEmpty(this.X)) {
            this.Q.f83082c.setText(this.X);
            if (this.Q.f83082c.getEditText() != null) {
                this.Q.f83082c.getEditText().setSelection(this.Q.f83082c.getEditText().length());
            }
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return "ScreenSubPageDeviceName";
    }

    public boolean O1() {
        return !TextUtils.isEmpty(this.X) && !this.X.equals(this.Q.f83082c.getText());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        h4 h4Var = (h4) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h4.class);
        this.Y = h4Var;
        this.W = h4Var.k(this.W.getMac());
        v2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.S = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            u2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public void u1(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        k1 c10 = k1.c(getLayoutInflater());
        this.Q = c10;
        setContentView((View) c10.getRoot());
        r2();
        s2();
    }
}
