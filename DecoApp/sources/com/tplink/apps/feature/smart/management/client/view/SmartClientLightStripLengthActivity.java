package com.tplink.apps.feature.smart.management.client.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.w0;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel;
import com.tplink.design.snackbar.TPSnackBar;
import dagger.hilt.android.AndroidEntryPoint;
import java.text.DecimalFormat;
import v8.j;

@AndroidEntryPoint
public class SmartClientLightStripLengthActivity extends e<j> {
    private static final String Y = "SmartClientLightStripLengthActivity";
    private static final float Z = 5.0f;

    /* renamed from: b1  reason: collision with root package name */
    private static final float f40176b1 = 0.1f;

    /* renamed from: i1  reason: collision with root package name */
    private static final float f40177i1 = 0.1f;
    private MenuItem S;
    private IotClientBean W;
    private SmartClientViewModel X;

    class a implements InputFilter {

        /* renamed from: b  reason: collision with root package name */
        private static final String f40178b = ".";

        /* renamed from: c  reason: collision with root package name */
        private static final int f40179c = 1;

        a() {
        }

        public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
            CharSequence subSequence = spanned.subSequence(0, i12);
            String str = subSequence.toString() + charSequence + spanned.subSequence(i13, spanned.length());
            CharSequence subSequence2 = spanned.subSequence(i12, i13);
            if (str.indexOf(".") == 0) {
                return subSequence2;
            }
            int indexOf = str.indexOf(".");
            return (indexOf < 0 || (indexOf + 1) + 1 >= str.length()) ? charSequence : subSequence2;
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            float f10;
            String obj = editable.toString();
            try {
                f10 = Float.valueOf(obj).floatValue();
            } catch (Throwable unused) {
                f10 = -1.0f;
            }
            ((j) SmartClientLightStripLengthActivity.this.J).f52302b.setError((CharSequence) null);
            SmartClientLightStripLengthActivity smartClientLightStripLengthActivity = SmartClientLightStripLengthActivity.this;
            smartClientLightStripLengthActivity.C2(f10 >= 0.1f && f10 <= 5.0f && !obj.equals(smartClientLightStripLengthActivity.v2()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private int A2(float f10) {
        return Math.round(f10 / 0.1f);
    }

    private void B2() {
        float f10;
        IotClientBean iotClientBean;
        try {
            f10 = Float.valueOf(((j) this.J).f52302b.getText()).floatValue();
        } catch (Throwable unused) {
            f10 = -1.0f;
        }
        if ((f10 > 0.0f && f10 <= 5.0f) && (iotClientBean = this.W) != null && (iotClientBean instanceof IotLightStripBean)) {
            IotClientBean clone = iotClientBean.clone();
            ((IotLightStripBean) this.W).setLightStripLength(A2(f10));
            this.X.K0(clone, this.W);
            w8.a.l(this.S, true);
            com.tplink.libtputility.platform.a.m(this);
            ((j) this.J).f52302b.setEnabled(false);
        }
    }

    /* access modifiers changed from: private */
    public void C2(boolean z10) {
        MenuItem menuItem = this.S;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void D2(int i10) {
        View findViewById = findViewById(c.e.toolbar);
        if (findViewById instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.k.talkback_back);
        }
    }

    private void E2(Activity activity) {
        InputMethodManager inputMethodManager;
        if (!(activity == null || activity.getWindow() == null)) {
            activity.getWindow().clearFlags(131080);
            activity.getWindow().setSoftInputMode(37);
        }
        if (activity != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.showSoftInput(activity.getCurrentFocus(), 0);
        }
    }

    private void r2() {
        float f10;
        com.tplink.libtputility.platform.a.m(this);
        ((j) this.J).f52302b.getEditText().clearFocus();
        String text = ((j) this.J).f52302b.getText();
        if (TextUtils.isEmpty(text) || text.equals(v2())) {
            ((j) this.J).f52302b.setError((CharSequence) null);
            C2(false);
            return;
        }
        try {
            f10 = Float.valueOf(text).floatValue();
        } catch (Throwable unused) {
            f10 = -1.0f;
        }
        if (f10 >= 0.1f && f10 <= 5.0f) {
            ((j) this.J).f52302b.setError((CharSequence) null);
            C2(true);
            return;
        }
        ((j) this.J).f52302b.setError((CharSequence) getString(c.h.mp_iot_iot_set_light_strip_length_error, new Object[]{Float.valueOf(0.1f), Float.valueOf(5.0f)}));
        C2(false);
    }

    private void s2() {
        Bundle extras;
        if (getIntent() != null && (extras = getIntent().getExtras()) != null) {
            this.W = (IotClientBean) extras.getSerializable("iot_device");
        }
    }

    private String t2() {
        return String.format(getString(c.h.mp_iot_light_strip_length_place_holder), new Object[]{Float.valueOf(0.1f), Float.valueOf(5.0f)});
    }

    private String u2() {
        return String.format(getString(c.h.mp_iot_iot_set_light_strip_length_tips), new Object[]{Float.valueOf(5.0f)});
    }

    /* access modifiers changed from: private */
    public String v2() {
        if (this.W instanceof IotLightStripBean) {
            try {
                return new DecimalFormat(IdManager.DEFAULT_VERSION_NAME).format((double) (((float) ((IotLightStripBean) this.W).getLightStripLength()) / 10.0f));
            } catch (Throwable unused) {
                td.a.g(Y, "getShowLength : parse length fail");
            }
        }
        return "";
    }

    /* access modifiers changed from: private */
    public void w2(Boolean bool) {
        w8.a.l(this.S, false);
        ((j) this.J).f52302b.setEnabled(true);
        if (Boolean.TRUE.equals(bool)) {
            setResult(-1, new Intent());
            finish();
            return;
        }
        TPSnackBar.u(getString(c.k.common_save_failed), ((j) this.J).getRoot());
    }

    private void x2() {
        D2(c.h.mp_iot_iot_light_strip_length);
        ((j) this.J).f52303c.setText(u2());
        ((j) this.J).f52302b.setPlaceholderText(t2());
        ((j) this.J).f52302b.setText(v2());
        ((j) this.J).f52302b.getEditText().setFilters(new InputFilter[]{new a()});
        ((j) this.J).f52302b.addTextChangedListener(new b());
        ((j) this.J).getRoot().setOnTouchListener(new e1(this));
        EditText editText = ((j) this.J).f52302b.getEditText();
        if (editText != null) {
            editText.clearFocus();
            editText.requestFocus();
            E2(this);
            editText.setImeOptions(6);
            editText.setOnEditorActionListener(new f1(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean y2(View view, MotionEvent motionEvent) {
        r2();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z2(TextView textView, int i10, KeyEvent keyEvent) {
        r2();
        MenuItem menuItem = this.S;
        if (menuItem == null || !menuItem.isEnabled()) {
            return false;
        }
        B2();
        return false;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        this.X = (SmartClientViewModel) new w0(this).a(SmartClientViewModel.class);
        s2();
        x2();
        this.X.K().j(this, new g1(this));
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
            B2();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: q2 */
    public j t1(@Nullable Bundle bundle) {
        return j.c(getLayoutInflater());
    }
}
