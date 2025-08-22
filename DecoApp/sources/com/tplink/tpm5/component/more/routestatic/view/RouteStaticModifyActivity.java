package com.tplink.tpm5.component.more.routestatic.view;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.g;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import b.b;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import ei.l;
import gk.es;
import gk.v5;
import java.util.Objects;

public class RouteStaticModifyActivity extends BaseActivity<v5> {
    /* access modifiers changed from: private */
    public v5 Q;
    private l S;
    private MenuItem W = null;
    private RouteStaticBean X;
    private String Y = "wan";
    private final g<Intent> Z = N2();

    /* renamed from: b1  reason: collision with root package name */
    private sb.c f64670b1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(RouteStaticModifyActivity.this.Q.f85852e.getError())) {
                RouteStaticModifyActivity.this.Q.f85852e.setError((CharSequence) null);
            }
            RouteStaticModifyActivity.this.H2();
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
            if (!TextUtils.isEmpty(RouteStaticModifyActivity.this.Q.f85856i.getError())) {
                RouteStaticModifyActivity.this.Q.f85856i.setError((CharSequence) null);
            }
            RouteStaticModifyActivity.this.H2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            if (!TextUtils.isEmpty(RouteStaticModifyActivity.this.Q.f85859l.getError())) {
                RouteStaticModifyActivity.this.Q.f85859l.setError((CharSequence) null);
            }
            RouteStaticModifyActivity.this.H2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class d implements TextWatcher {
        d() {
        }

        public void afterTextChanged(Editable editable) {
            RouteStaticModifyActivity.this.Q.f85849b.setError((CharSequence) null);
            RouteStaticModifyActivity.this.H2();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void H2() {
        MenuItem menuItem = this.W;
        if (menuItem != null) {
            menuItem.setEnabled(M2());
        }
    }

    private boolean I2() {
        if (this.S.z(this.Q.f85849b.getText())) {
            this.Q.f85849b.setError((CharSequence) null);
            return true;
        }
        this.Q.f85849b.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private boolean J2() {
        if (this.S.B(this.Q.f85856i.getText())) {
            this.Q.f85856i.setError((CharSequence) null);
            return true;
        }
        this.Q.f85856i.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private boolean K2() {
        TPTextField tPTextField;
        boolean J2 = J2();
        boolean L2 = L2();
        boolean I2 = I2();
        if (!J2) {
            tPTextField = ((v5) this.J).f85856i;
        } else if (!L2) {
            tPTextField = ((v5) this.J).f85859l;
        } else {
            if (!I2) {
                tPTextField = ((v5) this.J).f85849b;
            }
            return !J2 && L2 && I2;
        }
        tPTextField.requestAccessibilityFocus();
        if (!J2) {
        }
    }

    private boolean L2() {
        if (this.S.A(this.Q.f85859l.getText())) {
            this.Q.f85859l.setError((CharSequence) null);
            return true;
        }
        this.Q.f85859l.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    private boolean M2() {
        return !TextUtils.isEmpty(this.Q.f85856i.getText()) && !TextUtils.isEmpty(this.Q.f85859l.getText()) && TextUtils.isEmpty(this.Q.f85856i.getError()) && TextUtils.isEmpty(this.Q.f85859l.getError()) && TextUtils.isEmpty(this.Q.f85849b.getError()) && R2();
    }

    @NonNull
    private g<Intent> N2() {
        return registerForActivityResult(new b.n(), new i0(this));
    }

    private void O2() {
        Intent intent = new Intent(this, RouteStaticModifyInterfaceActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("interfaceType", this.Y);
        intent.putExtras(bundle);
        this.Z.b(intent);
    }

    private void P2(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra("interfaceType");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.Y = stringExtra;
            this.Q.f85854g.setContentText(di.a.a(stringExtra));
            H2();
        }
    }

    private void Q2() {
        l2(R.string.route_static_modify_static_route);
        RouteStaticBean routeStaticBean = (RouteStaticBean) getIntent().getSerializableExtra("RouteStaticBean");
        this.X = routeStaticBean;
        if (routeStaticBean != null) {
            this.Q.f85852e.setText(routeStaticBean.getName());
            if (this.Q.f85852e.getEditText() != null) {
                this.Q.f85852e.getEditText().setSelection(this.Q.f85852e.getEditText().length());
            }
            this.Q.f85856i.setText(this.X.getIp());
            if (this.Q.f85856i.getEditText() != null) {
                this.Q.f85856i.getEditText().setSelection(this.Q.f85856i.getEditText().length());
            }
            this.Q.f85859l.setText(this.X.getMask());
            if (this.Q.f85859l.getEditText() != null) {
                this.Q.f85859l.getEditText().setSelection(this.Q.f85859l.getEditText().length());
            }
            this.Q.f85849b.setText(TextUtils.isEmpty(this.X.getGateway()) ? getString(R.string.route_static_empty_gateway) : this.X.getGateway());
            if (this.Q.f85849b.getEditText() != null) {
                this.Q.f85849b.getEditText().setSelection(this.Q.f85849b.getEditText().length());
            }
            String interfaceType = this.X.getInterfaceType();
            this.Y = interfaceType;
            this.Q.f85854g.setContentText(di.a.a(interfaceType));
        }
        EditText editText = this.Q.f85852e.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new o0(this));
        this.Q.f85852e.addTextChangedListener(new a());
        EditText editText2 = this.Q.f85856i.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new p0(this));
        this.Q.f85856i.addTextChangedListener(new b());
        EditText editText3 = this.Q.f85859l.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new q0(this));
        this.Q.f85859l.addTextChangedListener(new c());
        EditText editText4 = this.Q.f85849b.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new r0(this));
        this.Q.f85849b.addTextChangedListener(new d());
        EditText editText5 = this.Q.f85849b.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setImeOptions(6);
        EditText editText6 = this.Q.f85849b.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText7 = this.Q.f85849b.getEditText();
        Objects.requireNonNull(editText7);
        editText7.setOnEditorActionListener(new c0(this));
        this.Q.f85854g.setOnClickListener(new d0(this));
        this.Q.f85857j.setOnClickListener(new e0(this));
        this.Q.f85850c.setOnClickListener(new f0(this));
        com.tplink.design.util.accessibility.g.g(this.Q.f85858k).t();
    }

    private boolean R2() {
        if (this.X == null) {
            this.X = new RouteStaticBean();
        }
        if (TextUtils.equals(this.Q.f85852e.getText(), this.X.getName()) && TextUtils.equals(this.Q.f85856i.getText(), this.X.getIp()) && TextUtils.equals(this.Q.f85859l.getText(), this.X.getMask())) {
            return !TextUtils.equals(TextUtils.isEmpty(this.Q.f85849b.getText()) ? getString(R.string.route_static_empty_gateway) : this.Q.f85849b.getText(), TextUtils.isEmpty(this.X.getGateway()) ? getString(R.string.route_static_empty_gateway) : this.X.getGateway()) || !TextUtils.equals(this.Y, this.X.getInterfaceType());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(ActivityResult activityResult) {
        Intent b10 = activityResult.b();
        if (activityResult.c() == -1 && b10 != null) {
            P2(b10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        if (!z10) {
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(View view, boolean z10) {
        if (!z10) {
            J2();
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V2(View view, boolean z10) {
        if (!z10) {
            L2();
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view, boolean z10) {
        if (!z10) {
            I2();
            H2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean X2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        this.Q.f85849b.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(View view) {
        if (this.f64670b1 == null) {
            this.f64670b1 = new sb.c();
        }
        if (!this.f64670b1.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticModifyActivity", "lambda$initView$5", new Object[]{view}))) {
            O2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(View view) {
        if (this.f64670b1 == null) {
            this.f64670b1 = new sb.c();
        }
        if (!this.f64670b1.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticModifyActivity", "lambda$initView$6", new Object[]{view}))) {
            o3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3(View view) {
        RouteStaticBean routeStaticBean;
        if (this.f64670b1 == null) {
            this.f64670b1 = new sb.c();
        }
        if (!this.f64670b1.b(sb.d.b("com/tplink/tpm5/component/more/routestatic/view/RouteStaticModifyActivity", "lambda$initView$7", new Object[]{view})) && (routeStaticBean = this.X) != null) {
            l3(routeStaticBean);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(Integer num) {
        if (num == null) {
            com.tplink.design.dialog.b.n(this, (Integer) null, (CharSequence) null);
        } else if (num.intValue() == 0) {
            com.tplink.design.dialog.b.d();
            finish();
        } else if (num.intValue() == -5302) {
            com.tplink.design.dialog.b.d();
            m3();
        } else {
            int intValue = num.intValue();
            com.tplink.design.dialog.b.d();
            if (intValue == 22) {
                n3();
            } else {
                nk.b.D(getString(R.string.common_failed), this.Q.getRoot());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(RouteStaticBean routeStaticBean, DialogInterface dialogInterface, int i10) {
        this.S.T(routeStaticBean);
        finish();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void i3(TPModalBottomSheet tPModalBottomSheet, View view) {
        es a10 = es.a(view);
        com.tplink.design.util.accessibility.g.g(a10.f81721b).r(new b0(a10));
        com.tplink.design.util.accessibility.g.g(a10.f81724e).r(new j0(a10));
        com.tplink.design.util.accessibility.g.g(a10.f81733n).r(new k0(a10));
        com.tplink.design.util.accessibility.g.g(a10.f81727h).r(new l0(a10));
        com.tplink.design.util.accessibility.g.g(a10.f81730k).r(new m0(a10));
        tPModalBottomSheet.C0(a10.f81736q);
    }

    private void j3() {
        if (!K2() || this.S.E(this.X.getId(), this.Q.f85852e.getText(), this.Q.f85856i.getText(), this.Q.f85859l.getText())) {
            MenuItem menuItem = this.W;
            if (menuItem != null) {
                menuItem.setEnabled(false);
                return;
            }
            return;
        }
        this.X.setName(TextUtils.isEmpty(this.Q.f85852e.getText()) ? this.S.p() : this.Q.f85852e.getText());
        this.X.setIp(this.Q.f85856i.getText());
        this.X.setMask(this.Q.f85859l.getText());
        this.X.setGateway(TextUtils.isEmpty(this.Q.f85849b.getText()) ? getString(R.string.route_static_empty_gateway) : this.Q.f85849b.getText());
        this.X.setInterfaceType(this.Y);
        this.S.S(this.X);
    }

    private void k3() {
        l lVar = (l) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(l.class);
        this.S = lVar;
        lVar.w().j(this, new h0(this));
    }

    private void l3(@NonNull RouteStaticBean routeStaticBean) {
        new x2.b(this).K(getString(R.string.family_care_delete_title, new Object[]{routeStaticBean.getName()})).m(R.string.route_static_delete_route_confirm).B(R.string.common_delete, new n0(this, routeStaticBean)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
    }

    private void m3() {
        new x2.b(this).J(R.string.route_static_already_exists_title).m(R.string.route_static_already_exists_content).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void n3() {
        new x2.b(this).J(R.string.route_static_name_already_exists_title).m(R.string.route_static_already_exists_content).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void o3() {
        new TPModalBottomSheet.Builder().u(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN).A(R.drawable.svg_nav_help_highlight).K(true).z(false).m(R.drawable.mp_svg_cross_circle_surface).j(R.string.talkback_close).f(R.layout.sheet_route_static_help).g(new g0()).L(B0(), "TPModalBottomSheet");
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: G2 */
    public v5 t1(@Nullable Bundle bundle) {
        v5 c10 = v5.c(getLayoutInflater());
        this.Q = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public void e2(@Nullable Bundle bundle) {
        Q2();
        k3();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.W = findItem;
        findItem.setEnabled(M2());
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.common_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        j3();
        return true;
    }
}
