package com.tplink.apps.feature.smart.management.client.view;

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
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.text.TPTextField;
import dagger.hilt.android.AndroidEntryPoint;
import org.jetbrains.annotations.Nullable;
import v8.c;

@AndroidEntryPoint
public class SmartClientNameSettingActivity extends h<c> {
    /* access modifiers changed from: private */
    public MenuItem S;
    /* access modifiers changed from: private */
    public IotClientBean W;
    /* access modifiers changed from: private */
    public String X;
    /* access modifiers changed from: private */
    public SmartClientViewModel Y;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            String str;
            TPTextField tPTextField;
            String obj = editable.toString();
            int G = SmartClientNameSettingActivity.this.Y.G(SmartClientNameSettingActivity.this.W);
            boolean z10 = false;
            if (obj.length() > G) {
                tPTextField = ((c) SmartClientNameSettingActivity.this.J).f52140c;
                str = SmartClientNameSettingActivity.this.getString(c.k.please_enter_from_to_characters, new Object[]{1, Integer.valueOf(G)});
            } else {
                tPTextField = ((v8.c) SmartClientNameSettingActivity.this.J).f52140c;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            if (SmartClientNameSettingActivity.this.S != null) {
                if (!TextUtils.isEmpty(obj) && obj.length() <= G && (TextUtils.isEmpty(SmartClientNameSettingActivity.this.X) || !SmartClientNameSettingActivity.this.X.equals(obj))) {
                    z10 = true;
                }
                SmartClientNameSettingActivity.this.S.setEnabled(z10);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void t2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    /* access modifiers changed from: private */
    public void u2(Boolean bool) {
        w8.a.l(this.S, false);
        ((v8.c) this.J).f52140c.setEnabled(true);
        if (Boolean.TRUE.equals(bool)) {
            String text = ((v8.c) this.J).f52140c.getText();
            Intent intent = new Intent();
            intent.putExtra("device_device_name", text);
            setResult(-1, intent);
            finish();
            return;
        }
        TPSnackBar.u(getString(c.k.common_save_failed), ((v8.c) this.J).getRoot());
    }

    private void v2() {
        y2(c.h.mp_iot_device_clients_name_title);
        ((v8.c) this.J).f52140c.addTextChangedListener(new a());
        if (((v8.c) this.J).f52140c.getEditText() != null) {
            ((v8.c) this.J).f52140c.getEditText().setImeOptions(6);
            ((v8.c) this.J).f52140c.getEditText().setImeActionLabel(getString(c.k.common_save), 6);
            ((v8.c) this.J).f52140c.getEditText().setOnEditorActionListener(new q1(this));
        }
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            this.X = iotClientBean.getName();
        }
        if (!TextUtils.isEmpty(this.X)) {
            ((v8.c) this.J).f52140c.setText(this.X);
            if (((v8.c) this.J).f52140c.getEditText() != null) {
                ((v8.c) this.J).f52140c.getEditText().setSelection(((v8.c) this.J).f52140c.getEditText().length());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean w2(TextView textView, int i10, KeyEvent keyEvent) {
        MenuItem menuItem;
        if (6 != i10 || (menuItem = this.S) == null || !menuItem.isEnabled()) {
            return false;
        }
        x2();
        return false;
    }

    private void x2() {
        String text = ((v8.c) this.J).f52140c.getText();
        IotClientBean iotClientBean = this.W;
        if (iotClientBean != null) {
            IotClientBean clone = iotClientBean.clone();
            this.W.setName(text);
            this.Y.L0(clone, this.W);
            w8.a.l(this.S, true);
            com.tplink.libtputility.platform.a.m(this);
            ((v8.c) this.J).f52140c.setEnabled(false);
        }
    }

    private void y2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    /* access modifiers changed from: protected */
    public String B1() {
        return "ScreenSubPageDeviceName";
    }

    public boolean O1() {
        return ((v8.c) this.J).f52140c.isEnabled() && !TextUtils.isEmpty(this.X) && !this.X.equals(((v8.c) this.J).f52140c.getText());
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable @androidx.annotation.Nullable Bundle bundle) {
        this.Y = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        t2();
        v2();
        this.Y.M().j(this, new p1(this));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(c.i.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(c.g.common_save);
        this.S = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == c.g.common_save) {
            x2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @androidx.annotation.Nullable
    /* renamed from: s2 */
    public v8.c t1(@androidx.annotation.Nullable Bundle bundle) {
        return v8.c.c(getLayoutInflater());
    }
}
