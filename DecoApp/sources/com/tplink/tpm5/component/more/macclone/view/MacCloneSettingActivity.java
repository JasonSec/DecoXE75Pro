package com.tplink.tpm5.component.more.macclone.view;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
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
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListItemViewHelper;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.libtpnetwork.resource.lifecycle.d;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.macclone.repository.bo.EnumMacCloneMode;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.macclone.viewmodel.h;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.r;
import org.jetbrains.annotations.NotNull;
import sb.c;

public class MacCloneSettingActivity extends BaseActivity<r> implements com.tplink.design.extentions.b {

    /* renamed from: x1  reason: collision with root package name */
    public static final String f63777x1 = "select_client_mac";
    private MenuItem Q;
    /* access modifiers changed from: private */
    public h S;
    /* access modifiers changed from: private */
    public r W;
    private b X;
    private boolean Y;
    private String Z = null;

    /* renamed from: b1  reason: collision with root package name */
    private EnumMacCloneMode f63778b1 = null;

    /* renamed from: i1  reason: collision with root package name */
    private MacCloneBean f63779i1;

    /* renamed from: v1  reason: collision with root package name */
    private c f63780v1;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f63781a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f63781a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.SUCCESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f63781a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.macclone.view.MacCloneSettingActivity.a.<clinit>():void");
        }
    }

    private class b extends mk.b {
        b(EditText editText) {
            super(editText);
        }

        public void afterTextChanged(Editable editable) {
            super.afterTextChanged(editable);
            MacCloneSettingActivity.this.W.f84876e.setError((CharSequence) null);
            MacCloneSettingActivity.this.D2(!TextUtils.isEmpty(editable) && MacCloneSettingActivity.this.S.n(editable.toString()));
        }
    }

    /* access modifiers changed from: private */
    public void D2(boolean z10) {
        MenuItem menuItem = this.Q;
        if (menuItem != null) {
            menuItem.setEnabled(z10);
        }
    }

    private void E2() {
        D2(J2());
    }

    private void F2() {
        this.f63779i1 = (MacCloneBean) d.c(getIntent(), MacCloneBean.class);
    }

    private void G2(g<Intent> gVar) {
        Intent intent = new Intent(this, MacCloneClientsActivity.class);
        if (vd.b.o(this.W.f84874c.getContent().getText().toString())) {
            intent.putExtra(f63777x1, this.W.f84874c.getContent().getText().toString());
        }
        gVar.b(intent);
    }

    private void H2() {
        int i10;
        TextView textView;
        boolean p10 = this.S.q() ? !this.S.m() && !this.S.p() : this.S.p();
        this.W.f84879h.setEnabled(p10);
        this.W.f84879h.setEnabled(p10);
        this.W.f84873b.getActionRadio().setEnabled(p10);
        this.W.f84874c.setEnabled(p10);
        this.W.f84875d.getActionRadio().setEnabled(p10);
        this.W.f84876e.setEnabled(p10);
        if (p10) {
            this.W.f84880i.setVisibility(8);
            if (this.S.q()) {
                this.W.f84883l.getRoot().setVisibility(8);
                return;
            }
            this.W.f84876e.setEnabled(false);
            this.W.f84883l.getRoot().setVisibility(0);
            return;
        }
        this.W.f84880i.setVisibility(0);
        if (this.S.o()) {
            this.W.f84880i.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, nk.b.r(this), nk.b.u(this), new n(this)));
            this.W.f84880i.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
            return;
        }
        if (this.S.q()) {
            textView = this.W.f84880i;
            i10 = R.string.advanced_feature_disable_hint;
        } else {
            textView = this.W.f84880i;
            i10 = R.string.advanced_feature_manager_disable_hint;
        }
        textView.setText(i10);
    }

    private void I2() {
        l2(R.string.advanced_mac_clone_title);
        this.W.f84879h.getActionSwitch().setClickable(false);
        this.W.f84879h.setActionCheckedChangeListener(new c(this));
        this.W.f84873b.setOnClickListener(new f(this));
        this.W.f84873b.getActionRadio().setClickable(false);
        this.W.f84873b.setActionCheckedChangeListener(new g(this));
        this.W.f84875d.setOnClickListener(new h(this));
        this.W.f84875d.getActionRadio().setClickable(false);
        this.W.f84875d.setActionCheckedChangeListener(new i(this));
        this.W.f84874c.setOnClickListener(new k(this, registerForActivityResult(new b.n(), new j(this))));
        if (this.X == null) {
            b bVar = new b(this.W.f84876e.getEditText());
            this.X = bVar;
            this.W.f84876e.addTextChangedListener(bVar);
            if (this.W.f84876e.getEditText() != null) {
                this.W.f84876e.getEditText().setImeOptions(6);
                this.W.f84876e.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
                this.W.f84876e.getEditText().setOnEditorActionListener(new l(this));
                this.W.f84876e.getEditText().setOnFocusChangeListener(new m(this));
            }
        }
        H2();
    }

    private boolean J2() {
        if (this.W.f84879h.getActionSwitch().isChecked()) {
            V2();
            if (!vd.b.o(this.Z)) {
                return false;
            }
        }
        return O1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(View view) {
        ExtensionsKt.w(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(CompoundButton compoundButton, boolean z10, boolean z11) {
        int i10 = 0;
        if (!z11 || !this.S.p()) {
            this.W.f84882k.setText(z10 ? R.string.advanced_mac_clone_address_tip : R.string.advanced_mac_clone_feature_tip);
            this.W.f84881j.setVisibility(z10 ? 0 : 8);
            TPConstraintCardView tPConstraintCardView = this.W.f84877f;
            if (!z10) {
                i10 = 8;
            }
            tPConstraintCardView.setVisibility(i10);
            j(compoundButton, z10, z11);
            return;
        }
        onPageReadOnly(this.W.getRoot());
        this.W.f84879h.F(false);
        this.W.f84879h.setActionChecked(!z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.f63780v1 == null) {
            this.f63780v1 = new c();
        }
        if (!this.f63780v1.b(sb.d.b("com/tplink/tpm5/component/more/macclone/view/MacCloneSettingActivity", "lambda$initView$1", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                this.W.f84873b.setActionChecked(true);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z10) {
            com.tplink.libtputility.platform.a.m(this);
        }
        this.W.f84875d.getActionRadio().setChecked(!z10);
        int i10 = 0;
        this.W.f84874c.setVisibility(z10 ? 0 : 8);
        TPTextField tPTextField = this.W.f84876e;
        if (z10) {
            i10 = 8;
        }
        tPTextField.setVisibility(i10);
        j(compoundButton, z10, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O2(View view) {
        if (this.f63780v1 == null) {
            this.f63780v1 = new c();
        }
        if (!this.f63780v1.b(sb.d.b("com/tplink/tpm5/component/more/macclone/view/MacCloneSettingActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
                return;
            }
            this.W.f84875d.setActionChecked(true);
            this.W.f84876e.requestFocus();
            com.tplink.libtputility.platform.a.v(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(CompoundButton compoundButton, boolean z10, boolean z11) {
        this.W.f84873b.getActionRadio().setChecked(!z10);
        int i10 = 0;
        this.W.f84876e.setVisibility(z10 ? 0 : 8);
        TPTwoLineItemView tPTwoLineItemView = this.W.f84874c;
        if (z10) {
            i10 = 8;
        }
        tPTwoLineItemView.setVisibility(i10);
        if (z11 && z10) {
            this.W.f84876e.requestFocus();
            com.tplink.libtputility.platform.a.v(this);
        }
        j(compoundButton, z10, z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q2(ActivityResult activityResult) {
        if (activityResult.c() == -1 && activityResult.b() != null) {
            this.W.f84874c.setContentText(activityResult.b().getStringExtra(f63777x1));
            E2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R2(g gVar, View view) {
        if (this.f63780v1 == null) {
            this.f63780v1 = new c();
        }
        if (!this.f63780v1.b(sb.d.b("com/tplink/tpm5/component/more/macclone/view/MacCloneSettingActivity", "lambda$initView$6", new Object[]{view}))) {
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                G2(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean S2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        com.tplink.libtputility.platform.a.m(this);
        if (TextUtils.isEmpty(this.W.f84876e.getText()) || !O1()) {
            return false;
        }
        W2();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view, boolean z10) {
        String text = this.W.f84876e.getText();
        boolean z11 = false;
        if (z10) {
            if (this.W.f84876e.getError() == null && !TextUtils.isEmpty(text) && this.S.n(text)) {
                z11 = true;
            }
            D2(z11);
        } else if (!TextUtils.isEmpty(text) && !vd.b.n(text)) {
            D2(false);
            this.W.f84876e.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mac_invalid));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U2(Void voidR) {
        if (this.W.f84876e.getEditText() != null) {
            this.W.f84876e.getEditText().setFocusable(true);
            this.W.f84876e.getEditText().setFocusableInTouchMode(true);
        }
        nk.b.D(getString(R.string.common_save_failed), this.W.getRoot());
    }

    private void V2() {
        String str;
        boolean isChecked = this.W.f84879h.getActionSwitch().isChecked();
        this.Y = isChecked;
        if (isChecked) {
            if (this.W.f84873b.getActionRadio().isChecked()) {
                this.f63778b1 = EnumMacCloneMode.CONNECTED_DEVICE;
                str = this.W.f84874c.getContent().getText().toString();
            } else {
                this.f63778b1 = EnumMacCloneMode.CUSTOM;
                str = this.W.f84876e.getText();
            }
            this.Z = str;
        }
    }

    private void W2() {
        V2();
        if (vd.b.n(this.Z) || this.f63778b1 != EnumMacCloneMode.CUSTOM) {
            MacCloneBean macCloneBean = new MacCloneBean(this.Y, this.f63778b1, this.Z);
            if (this.W.f84876e.getEditText() != null) {
                this.W.f84876e.getEditText().setFocusable(true);
                this.W.f84876e.getEditText().setFocusableInTouchMode(false);
            }
            this.S.v(macCloneBean, this.f63778b1);
            return;
        }
        D2(false);
        if (this.W.f84876e.getEditText() != null) {
            this.W.f84876e.getEditText().clearFocus();
        }
        this.W.f84876e.setError((CharSequence) getString(R.string.quicksetup_ip_setting_mac_invalid));
        this.W.f84876e.requestAccessibilityFocus();
    }

    private void X2() {
        this.S.j().j(this, new d(this));
        this.S.k().j(this, new e(this));
    }

    private void Y2(boolean z10, boolean z11) {
        boolean z12 = true;
        int i10 = 0;
        boolean z13 = this.S.q() && this.S.m();
        this.W.f84879h.setEnabled(!z11 && !z13);
        this.W.f84873b.getActionRadio().setEnabled(!z11 && !z13);
        this.W.f84875d.getActionRadio().setEnabled(!z11 && !z13);
        this.W.f84874c.setEnabled(!z11 && !z13);
        TPTextField tPTextField = this.W.f84876e;
        if (z11 || z13) {
            z12 = false;
        }
        tPTextField.setEnabled(z12);
        if (z10) {
            ExtensionsKt.a0(this.Q, z11);
            return;
        }
        a3(z11);
        TPListItemViewHelper itemViewHelper = this.W.f84874c.getItemViewHelper();
        if (z11) {
            i10 = 4;
        }
        itemViewHelper.v(i10);
    }

    private void Z2(boolean z10) {
        this.W.f84879h.getActionSwitch().setLoadingEnable(z10);
        this.W.f84879h.getActionSwitch().setClickable(false);
        this.W.f84873b.getActionSwitch().setLoadingEnable(z10);
        this.W.f84873b.getActionSwitch().setClickable(false);
        this.W.f84875d.getActionSwitch().setLoadingEnable(z10);
        this.W.f84875d.getActionSwitch().setClickable(false);
    }

    private void a3(boolean z10) {
        this.W.f84879h.getActionSwitch().setStateLoading(z10);
        this.W.f84879h.getActionSwitch().setClickable(false);
        this.W.f84873b.getActionRadio().setStateLoading(z10);
        this.W.f84873b.getActionRadio().setClickable(false);
        this.W.f84875d.getActionRadio().setStateLoading(z10);
        this.W.f84875d.getActionRadio().setClickable(false);
    }

    /* access modifiers changed from: private */
    public void b3(k<MacCloneBean> kVar) {
        if (kVar != null) {
            Z2(true);
            this.W.f84874c.F(true);
            MacCloneBean c10 = kVar.c();
            MacCloneBean macCloneBean = this.f63779i1;
            if (macCloneBean != null) {
                MenuItem menuItem = this.Q;
                if (menuItem != null) {
                    menuItem.setEnabled(true);
                }
                c10 = macCloneBean;
            }
            c3(c10);
            int i10 = a.f63781a[kVar.e().ordinal()];
            if (i10 != 1) {
                boolean i11 = kVar.i();
                if (i10 != 2) {
                    Y2(i11, false);
                    return;
                }
                Y2(i11, true);
                MenuItem menuItem2 = this.Q;
                if (menuItem2 != null) {
                    menuItem2.setEnabled(false);
                    return;
                }
                return;
            }
            Y2(kVar.i(), false);
            if (kVar.i()) {
                finish();
            }
        }
    }

    private void c3(MacCloneBean macCloneBean) {
        if (macCloneBean == null) {
            this.W.f84879h.getActionSwitch().setChecked(false);
        } else {
            this.W.f84879h.getActionSwitch().setChecked(macCloneBean.isEnable());
            if (macCloneBean.getMac() == null || macCloneBean.getMode() == EnumMacCloneMode.CONNECTED_DEVICE) {
                this.W.f84873b.getActionRadio().setChecked(true);
                this.W.f84875d.getActionRadio().setChecked(false);
            } else {
                this.W.f84873b.getActionRadio().setChecked(false);
                this.W.f84875d.getActionRadio().setChecked(true);
            }
            if (this.W.f84873b.getActionRadio().isChecked()) {
                if (vd.b.o(macCloneBean.getMac())) {
                    this.W.f84874c.setContentText(macCloneBean.getMac().toUpperCase());
                } else {
                    this.W.f84874c.setContentText((int) R.string.advanced_mac_clone_client_please_select);
                }
            }
            if (this.W.f84875d.getActionRadio().isChecked() && vd.b.o(macCloneBean.getMac())) {
                this.W.f84876e.setText(macCloneBean.getMac().toUpperCase());
                if (this.W.f84876e.getEditText() != null) {
                    this.W.f84876e.getEditText().setSelection(macCloneBean.getMac().length());
                }
                D2(false);
            }
        }
        V2();
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: C2 */
    public r t1(@Nullable Bundle bundle) {
        r c10 = r.c(getLayoutInflater());
        this.W = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        V2();
        return this.S.r(this.Y, this.f63778b1, this.Z);
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.S = (h) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(h.class);
        F2();
        I2();
        X2();
        this.S.i();
        this.S.h();
    }

    public void finish() {
        super.finish();
        com.tplink.libtputility.platform.a.m(this);
    }

    public void j(@NotNull CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11) {
            this.W.f84879h.F(false);
            this.W.f84873b.F(false);
            this.W.f84875d.F(false);
            this.W.f84874c.F(false);
        }
        E2();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mp_menu_save, menu);
        MenuItem findItem = menu.findItem(R.id.common_save);
        this.Q = findItem;
        findItem.setEnabled(false);
        return super.onCreateOptionsMenu(menu);
    }

    public boolean onOptionsItemSelected(@NonNull MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.common_save) {
            com.tplink.libtputility.platform.a.m(this);
            if (this.S.p()) {
                onPageReadOnly(this.W.getRoot());
            } else {
                W2();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
