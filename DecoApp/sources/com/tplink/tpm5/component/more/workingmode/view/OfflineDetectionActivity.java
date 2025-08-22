package com.tplink.tpm5.component.more.workingmode.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.BaseActivity;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.workingmode.repository.bo.OfflineDetectionBean;
import com.tplink.tpm5.component.more.workingmode.viewmodel.z;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.lo;
import gk.v4;
import nk.b;
import sb.c;
import sb.d;

public class OfflineDetectionActivity extends BaseActivity<v4> implements View.OnClickListener {
    private static final int V1 = 1;
    private static final String Z = "0.0.0.0";

    /* renamed from: b1  reason: collision with root package name */
    private static final String f71975b1 = "::";

    /* renamed from: b2  reason: collision with root package name */
    private static final int f71976b2 = 2;

    /* renamed from: i1  reason: collision with root package name */
    private static final String f71977i1 = "TPBottomSheetDialogFragment";

    /* renamed from: v1  reason: collision with root package name */
    private static final int f71978v1 = 0;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f71979x1 = 1;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f71980y1 = 0;
    private z Q;
    private v4 S;
    /* access modifiers changed from: private */
    public lo W;
    private int X = 0;
    private c Y;

    class a implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TPModalBottomSheet.Builder f71981a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f71982b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f71983c;

        a(TPModalBottomSheet.Builder builder, String str, int i10) {
            this.f71981a = builder;
            this.f71982b = str;
            this.f71983c = i10;
        }

        public void afterTextChanged(Editable editable) {
            OfflineDetectionActivity.this.W.f83559b.setError((CharSequence) null);
            this.f71981a.l(!TextUtils.equals(this.f71982b, editable.toString()) && (this.f71983c != 0 || !editable.toString().isEmpty()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    @NonNull
    private OfflineDetectionBean B2(String str, String str2, int i10) {
        OfflineDetectionBean offlineDetectionBean = new OfflineDetectionBean(str2);
        OfflineDetectionBean.PingBean pingBean = new OfflineDetectionBean.PingBean();
        if (1 == i10) {
            if (TextUtils.isEmpty(str)) {
                str = Z;
            }
            pingBean.setIpv4(str);
        } else if (2 == i10) {
            if (TextUtils.isEmpty(str)) {
                str = f71975b1;
            }
            pingBean.setIpv6(str);
        } else {
            offlineDetectionBean.setDns(str);
            return offlineDetectionBean;
        }
        offlineDetectionBean.setPing(pingBean);
        return offlineDetectionBean;
    }

    private boolean C2(int i10) {
        TPTextField tPTextField;
        int i11;
        if (H2(this.W.f83559b.getText(), i10)) {
            tPTextField = this.W.f83559b;
            i11 = R.string.advanced_offline_dns_website_error_tips;
        } else if (I2(this.W.f83559b.getText(), i10) || J2(this.W.f83559b.getText(), i10)) {
            tPTextField = this.W.f83559b;
            i11 = R.string.advanced_ip_invalid;
        } else {
            this.W.f83559b.setError((CharSequence) null);
            return true;
        }
        tPTextField.setError((CharSequence) getString(i11));
        return false;
    }

    /* access modifiers changed from: private */
    /* renamed from: D2 */
    public void O2(TPModalBottomSheet.Builder builder, int i10, String str, String str2) {
        String text = !this.W.f83559b.getText().isEmpty() ? this.W.f83559b.getText() : null;
        if (!C2(i10)) {
            builder.l(false);
            return;
        }
        if (!str.equals(text)) {
            this.Q.w(B2(text, str2, i10));
        }
        Fragment s02 = B0().s0(f71977i1);
        if (s02 != null) {
            B0().u().B(s02).q();
        }
    }

    /* access modifiers changed from: private */
    public void F2(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.S.f85838c.getActionRadio().setStateLoading(false);
            this.S.f85838c.getActionRadio().setClickable(false);
            this.S.f85837b.getActionRadio().setStateLoading(false);
            this.S.f85837b.getActionRadio().setClickable(false);
            return;
        }
        b.D(getString(R.string.common_failed), this.S.getRoot());
    }

    private void G2() {
        l2(R.string.advanced_offline_detection);
        this.S.f85839d.setOnClickListener(this);
        this.S.f85845j.setOnClickListener(this);
        this.S.f85846k.setOnClickListener(this);
        this.S.f85838c.setActionCheckedChangeListener(new a0(this));
        this.S.f85837b.setActionCheckedChangeListener(new b0(this));
        this.S.f85838c.setOnClickListener(new c0(this));
        this.S.f85837b.setOnClickListener(new d0(this));
    }

    private boolean H2(String str, int i10) {
        return i10 == 0 && (TextUtils.isEmpty(str) || !vd.b.g(str));
    }

    private boolean I2(String str, int i10) {
        return 1 == i10 && !TextUtils.isEmpty(str) && !vd.b.j(str);
    }

    private boolean J2(String str, int i10) {
        return 2 == i10 && !TextUtils.isEmpty(str) && !f71975b1.equals(str) && !vd.b.l(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11 && this.Q.o()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f85838c.setActionChecked(true ^ z10);
        } else if (z10 && z11 && this.X == 1) {
            this.S.f85838c.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L2(CompoundButton compoundButton, boolean z10, boolean z11) {
        if (z11 && this.Q.o()) {
            onPageReadOnly(this.S.getRoot());
            this.S.f85838c.setActionChecked(!z10);
        } else if (z10 && z11 && this.X == 0) {
            this.S.f85837b.performClick();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/workingmode/view/OfflineDetectionActivity", "lambda$initView$3", new Object[]{view}))) {
            if (this.Q.o()) {
                onPageReadOnly(this.S.getRoot());
            } else if (this.X == 1) {
                this.S.f85837b.setActionChecked(false);
                this.S.f85837b.getActionRadio().setStateLoading(false);
                this.S.f85837b.getActionRadio().setClickable(false);
                this.S.f85838c.getActionRadio().setStateLoading(true);
                this.S.f85838c.getActionRadio().setClickable(false);
                this.X = 0;
                this.Q.w(new OfflineDetectionBean("single"));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N2(View view) {
        if (this.Y == null) {
            this.Y = new c();
        }
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/workingmode/view/OfflineDetectionActivity", "lambda$initView$4", new Object[]{view}))) {
            if (this.Q.o()) {
                onPageReadOnly(this.S.getRoot());
            } else if (this.X == 0) {
                this.S.f85838c.setActionChecked(false);
                this.S.f85838c.getActionRadio().setStateLoading(false);
                this.S.f85838c.getActionRadio().setClickable(false);
                this.S.f85837b.getActionRadio().setStateLoading(true);
                this.S.f85837b.getActionRadio().setClickable(false);
                this.X = 1;
                this.Q.w(new OfflineDetectionBean("dual"));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P2(TPModalBottomSheet.Builder builder, int i10, String str, View view, boolean z10) {
        if (!z10) {
            builder.l(C2(i10) && !TextUtils.equals(str, this.W.f83559b.getText()) && (i10 != 0 || !this.W.f83559b.getText().isEmpty()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean Q2(String str, int i10, TPModalBottomSheet.Builder builder, String str2, TextView textView, int i11, KeyEvent keyEvent) {
        if (6 != i11 || TextUtils.equals(str, this.W.f83559b.getText())) {
            return false;
        }
        if (i10 == 0 && this.W.f83559b.getText().isEmpty()) {
            return false;
        }
        O2(builder, i10, str, str2);
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x00c2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void R2(com.tplink.design.bottomsheet.TPModalBottomSheet.Builder r8, java.lang.String r9, int r10, java.lang.String r11, com.tplink.design.bottomsheet.TPModalBottomSheet r12, android.view.View r13) {
        /*
            r7 = this;
            gk.lo r13 = gk.lo.a(r13)
            r7.W = r13
            com.tplink.design.text.TPTextField r13 = r13.f83559b
            com.tplink.tpm5.component.more.workingmode.view.OfflineDetectionActivity$a r0 = new com.tplink.tpm5.component.more.workingmode.view.OfflineDetectionActivity$a
            r0.<init>(r8, r9, r10)
            r13.addTextChangedListener(r0)
            gk.lo r13 = r7.W
            com.tplink.design.text.TPTextField r13 = r13.f83559b
            android.widget.EditText r13 = r13.getEditText()
            java.util.Objects.requireNonNull(r13)
            com.tplink.tpm5.component.more.workingmode.view.t r0 = new com.tplink.tpm5.component.more.workingmode.view.t
            r0.<init>(r7, r8, r10, r9)
            r13.setOnFocusChangeListener(r0)
            gk.lo r13 = r7.W
            com.tplink.design.text.TPTextField r13 = r13.f83559b
            android.widget.EditText r13 = r13.getEditText()
            java.util.Objects.requireNonNull(r13)
            com.tplink.tpm5.component.more.workingmode.view.w r6 = new com.tplink.tpm5.component.more.workingmode.view.w
            r0 = r6
            r1 = r7
            r2 = r9
            r3 = r10
            r4 = r8
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r13.setOnEditorActionListener(r6)
            gk.lo r11 = r7.W
            com.tplink.design.text.TPTextField r11 = r11.f83559b
            r11.setText(r9)
            r9 = 1
            r11 = 2131952104(0x7f1301e8, float:1.9540641E38)
            if (r9 != r10) goto L_0x0065
            r9 = 2131952105(0x7f1301e9, float:1.9540643E38)
            r8.G(r9)
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            r8.setHint((int) r11)
            gk.lo r8 = r7.W
            android.widget.TextView r8 = r8.f83560c
            r9 = 2131952106(0x7f1301ea, float:1.9540645E38)
        L_0x005d:
            java.lang.String r9 = r7.getString(r9)
        L_0x0061:
            r8.setText(r9)
            goto L_0x0094
        L_0x0065:
            r9 = 2
            if (r9 != r10) goto L_0x007d
            r9 = 2131952107(0x7f1301eb, float:1.9540647E38)
            r8.G(r9)
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            r8.setHint((int) r11)
            gk.lo r8 = r7.W
            android.widget.TextView r8 = r8.f83560c
            r9 = 2131952108(0x7f1301ec, float:1.954065E38)
            goto L_0x005d
        L_0x007d:
            r9 = 2131958787(0x7f131c03, float:1.9554196E38)
            r8.G(r9)
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            r9 = 2131952101(0x7f1301e5, float:1.9540635E38)
            r8.setHint((int) r9)
            gk.lo r8 = r7.W
            android.widget.TextView r8 = r8.f83560c
            java.lang.String r9 = ""
            goto L_0x0061
        L_0x0094:
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            android.widget.EditText r8 = r8.getEditText()
            java.util.Objects.requireNonNull(r8)
            r9 = 6
            r8.setImeOptions(r9)
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            android.widget.EditText r8 = r8.getEditText()
            java.util.Objects.requireNonNull(r8)
            r10 = 2131953246(0x7f13065e, float:1.9542958E38)
            java.lang.String r10 = r7.getString(r10)
            r8.setImeActionLabel(r10, r9)
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            android.widget.EditText r8 = r8.getEditText()
            if (r8 == 0) goto L_0x00e4
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            android.widget.EditText r8 = r8.getEditText()
            r8.requestFocus()
            gk.lo r8 = r7.W
            com.tplink.design.text.TPTextField r8 = r8.f83559b
            android.widget.EditText r8 = r8.getEditText()
            gk.lo r9 = r7.W
            com.tplink.design.text.TPTextField r9 = r9.f83559b
            java.lang.String r9 = r9.getText()
            int r9 = r9.length()
            r8.setSelection(r9)
        L_0x00e4:
            androidx.fragment.app.FragmentActivity r8 = r12.requireActivity()
            android.app.Dialog r9 = r12.requireDialog()
            gk.lo r10 = r7.W
            com.tplink.design.text.TPTextField r10 = r10.f83559b
            android.widget.EditText r10 = r10.getEditText()
            nk.b.A(r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.workingmode.view.OfflineDetectionActivity.R2(com.tplink.design.bottomsheet.TPModalBottomSheet$Builder, java.lang.String, int, java.lang.String, com.tplink.design.bottomsheet.TPModalBottomSheet, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S2(Boolean bool) {
        X2(bool != null && bool.booleanValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T2(View view) {
        ExtensionsKt.w(this);
    }

    private void U2(int i10, String str) {
        String str2 = this.S.f85838c.getActionRadio().isChecked() ? "single" : "dual";
        TPModalBottomSheet.Builder builder = new TPModalBottomSheet.Builder();
        TPModalBottomSheet.Builder builder2 = builder;
        String str3 = str2;
        builder.u(TPModalBottomSheet.ScreenType.FULL_SCREEN).p(R.string.common_save).l(false).f(R.layout.sheet_dns_ping).i(new x(this, builder2, i10, str, str3)).g(new y(this, builder2, str, i10, str3)).L(B0(), f71977i1);
    }

    private void V2() {
        this.Q.j().j(this, new e0(this));
        this.Q.k().j(this, new u(this));
        this.Q.i().j(this, new v(this));
    }

    private void W2(OfflineDetectionBean.PingBean pingBean) {
        this.S.f85838c.setActionChecked(false);
        this.S.f85837b.setActionChecked(true);
        this.X = 1;
        this.S.f85844i.setText(R.string.advanced_offline_dual_detection_tips);
        if (pingBean != null) {
            this.S.f85845j.setContentText(pingBean.getIpv4());
            this.S.f85846k.setContentText(pingBean.getIpv6());
        }
        this.S.f85839d.K(true);
        this.S.f85845j.setVisibility(0);
        this.S.f85846k.setVisibility(0);
    }

    private void X2(boolean z10) {
        int i10;
        TextView textView;
        int i11 = 0;
        if (this.Q.o()) {
            this.S.f85840e.getRoot().setVisibility(0);
            this.S.f85842g.setVisibility(8);
            return;
        }
        this.S.f85840e.getRoot().setVisibility(8);
        if (this.Q.n()) {
            this.S.f85842g.setText(com.tplink.tpm5.util.spannable.d.H().p(this, R.string.advanced_feature_local_connection_un_support_tdp_ver_hint, getString(R.string.common_update_now), true, b.r(this), b.u(this), new z(this)));
            this.S.f85842g.setMovementMethod(com.tplink.tpm5.util.spannable.d.H().I());
        } else {
            if (this.Q.p()) {
                textView = this.S.f85842g;
                i10 = R.string.advanced_feature_disable_hint;
            } else {
                textView = this.S.f85842g;
                i10 = R.string.advanced_feature_manager_disable_hint;
            }
            textView.setText(i10);
        }
        TextView textView2 = this.S.f85842g;
        if (z10) {
            i11 = 8;
        }
        textView2.setVisibility(i11);
        this.S.f85838c.getActionRadio().setEnabled(z10);
        this.S.f85837b.getActionRadio().setEnabled(z10);
        this.S.f85838c.setEnabled(z10);
        this.S.f85837b.setEnabled(z10);
        this.S.f85839d.setEnabled(z10);
        this.S.f85845j.setEnabled(z10);
        this.S.f85846k.setEnabled(z10);
    }

    /* access modifiers changed from: private */
    public void Y2(OfflineDetectionBean offlineDetectionBean) {
        if (offlineDetectionBean != null) {
            this.S.f85839d.setContentText(offlineDetectionBean.getDns());
            if (!"single".equals(offlineDetectionBean.getDetectMode())) {
                W2(offlineDetectionBean.getPing());
                return;
            }
        }
        Z2();
    }

    private void Z2() {
        this.S.f85838c.setActionChecked(true);
        this.X = 0;
        this.S.f85837b.setActionChecked(false);
        this.S.f85844i.setText(R.string.advanced_offline_single_detection_tips);
        this.S.f85839d.K(false);
        this.S.f85845j.setVisibility(8);
        this.S.f85846k.setVisibility(8);
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: A2 */
    public v4 t1(@Nullable Bundle bundle) {
        v4 c10 = v4.c(getLayoutInflater());
        this.S = c10;
        return c10;
    }

    /* access modifiers changed from: protected */
    public Class<? extends z> E2() {
        return z.class;
    }

    /* access modifiers changed from: protected */
    public void e2(@org.jetbrains.annotations.Nullable @Nullable Bundle bundle) {
        this.Q = (z) new w0((a1) this, (w0.b) new i((FragmentActivity) this)).a(E2());
        V2();
        G2();
        this.Q.l();
    }

    public void onClick(View view) {
        String str;
        if (this.Y == null) {
            this.Y = new c();
        }
        int i10 = 1;
        if (!this.Y.b(d.b("com/tplink/tpm5/component/more/workingmode/view/OfflineDetectionActivity", "onClick", new Object[]{view}))) {
            if (this.Q.o()) {
                onPageReadOnly(this.S.getRoot());
                return;
            }
            switch (view.getId()) {
                case R.id.dns_item:
                    U2(0, this.S.f85839d.getContent().getText().toString());
                    return;
                case R.id.ping_ipv4_item:
                    str = this.S.f85845j.getContent().getText().toString();
                    break;
                case R.id.ping_ipv6_item:
                    str = this.S.f85846k.getContent().getText().toString();
                    i10 = 2;
                    break;
                default:
                    return;
            }
            U2(i10, str);
        }
    }
}
