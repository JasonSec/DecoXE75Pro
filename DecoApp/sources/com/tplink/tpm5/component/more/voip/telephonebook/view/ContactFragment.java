package com.tplink.tpm5.component.more.voip.telephonebook.view;

import aj.j;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.ContactBean;
import gk.lt;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class ContactFragment extends BaseMvvmModalSheet<lt> {
    private static final String E3 = "saveItemEnable";
    private static final String E4 = "number";
    private static final String M3 = "name";
    private static final String M4 = "dialNumber";
    public static final String O2 = "modify";
    private static final String V2 = "contactBean";

    /* renamed from: w3  reason: collision with root package name */
    private static final String f68925w3 = "modifyType";

    /* renamed from: y2  reason: collision with root package name */
    public static final String f68926y2 = "add";
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private ContactBean f68927b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f68928i2;

    /* renamed from: v2  reason: collision with root package name */
    private j f68929v2;

    /* renamed from: w2  reason: collision with root package name */
    private TPTopBar f68930w2;

    /* renamed from: x2  reason: collision with root package name */
    private sb.c f68931x2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83600d, ContactFragment.M3);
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
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83601e, ContactFragment.M3);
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
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83603g, "number");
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
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83606j, "number");
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class e implements TextWatcher {
        e() {
        }

        public void afterTextChanged(Editable editable) {
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83602f, "number");
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class f implements TextWatcher {
        f() {
        }

        public void afterTextChanged(Editable editable) {
            ContactFragment contactFragment = ContactFragment.this;
            contactFragment.p4(((lt) contactFragment.Y).f83599c, ContactFragment.M4);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void M3() {
        h2(Z3() ? Boolean.valueOf(Y3()) : Boolean.FALSE);
    }

    private boolean N3(String str) {
        return str.isEmpty() || str.matches("^[0-9][1-9]") || str.matches("^[1-9][0-9]");
    }

    private boolean O3(String str) {
        return str.matches("00") || !str.matches("[0-9]{0,2}");
    }

    private boolean P3(TPTextField tPTextField) {
        return !tPTextField.getText().matches("[\\x21-\\x7E && [^\\\\:\"'<@;]]{0,31}");
    }

    private boolean Q3(TPTextField tPTextField) {
        return tPTextField.getText().matches(tPTextField.equals(((lt) this.Y).f83600d) ? "[\\x21-\\x7E && [^\\\\:\"'<@;]]{1,31}" : "[\\x21-\\x7E && [^\\\\:\"'<@;]]{0,31}");
    }

    private boolean R3(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1068855134:
                if (str.equals("mobile")) {
                    c10 = 0;
                    break;
                }
                break;
            case -977423767:
                if (str.equals("public")) {
                    c10 = 1;
                    break;
                }
                break;
            case -314497661:
                if (str.equals("private")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                if (((lt) this.Y).f83602f.getText().trim().isEmpty()) {
                    return true;
                }
                break;
            case 1:
                if (((lt) this.Y).f83606j.getText().trim().isEmpty()) {
                    return true;
                }
                break;
            case 2:
                if (((lt) this.Y).f83603g.getText().trim().isEmpty()) {
                    return true;
                }
                break;
            default:
                return true;
        }
        return false;
    }

    private boolean S3(String str) {
        return !str.matches("[0-9]{0,32}");
    }

    private boolean T3(String str) {
        return str.isEmpty() || str.matches("[0-9]{3,32}");
    }

    private void U3() {
        if (getArguments() != null) {
            this.f68927b2 = (ContactBean) getArguments().getSerializable(V2);
            this.V1 = getArguments().getString(f68925w3);
            this.f68928i2 = getArguments().getBoolean(E3);
        }
    }

    private void X3() {
        r4();
        o4();
        h2(Boolean.valueOf(this.f68928i2));
        ((lt) this.Y).f83604h.setOnClickListener(new a(this));
    }

    private boolean Y3() {
        return this.f68927b2.getFirstName() == null || this.f68927b2.getLastName() == null || this.f68927b2.getPrivateNumber() == null || this.f68927b2.getPublicNumber() == null || this.f68927b2.getMobileNumber() == null || this.f68927b2.getSpeedDialNumber() == null || !this.f68927b2.getFirstName().equals(((lt) this.Y).f83600d.getText().trim()) || !this.f68927b2.getLastName().equals(((lt) this.Y).f83601e.getText().trim()) || !this.f68927b2.getPrivateNumber().equals(((lt) this.Y).f83603g.getText().trim()) || !this.f68927b2.getPublicNumber().equals(((lt) this.Y).f83606j.getText().trim()) || !this.f68927b2.getMobileNumber().equals(((lt) this.Y).f83602f.getText().trim()) || !this.f68927b2.getSpeedDialNumber().equals(((lt) this.Y).f83599c.getText().trim()) || !this.f68927b2.getSpeedDialType().equals(V3(((lt) this.Y).f83604h.getContent().getText().toString().trim()));
    }

    private boolean Z3() {
        return Q3(((lt) this.Y).f83600d) && Q3(((lt) this.Y).f83601e) && T3(((lt) this.Y).f83603g.getText().trim()) && T3(((lt) this.Y).f83606j.getText().trim()) && T3(((lt) this.Y).f83602f.getText().trim()) && N3(((lt) this.Y).f83599c.getText().trim());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a4(View view) {
        if (this.f68931x2 == null) {
            this.f68931x2 = new sb.c();
        }
        if (!this.f68931x2.b(sb.d.b("com/tplink/tpm5/component/more/voip/telephonebook/view/ContactFragment", "lambda$initView$1", new Object[]{view}))) {
            s4();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean b4(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent.getAction() != 1) {
            return false;
        }
        dismiss();
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83600d, M3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83601e, M3);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83603g, "number");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83606j, "number");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83602f, "number");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h4(View view, boolean z10) {
        if (!z10) {
            q4(((lt) this.Y).f83599c, M4);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean i4(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        ((lt) this.Y).f83599c.clearFocus();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j4(CharSequence[] charSequenceArr, DialogInterface dialogInterface, int i10) {
        ((lt) this.Y).f83604h.setContentText(charSequenceArr[i10]);
        M3();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0032, code lost:
        if (W0() != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (W0() != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0071, code lost:
        if (W0() != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x008b, code lost:
        if (W0() != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009d, code lost:
        if (W0() != null) goto L_0x0034;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void k4(java.lang.Integer r5) {
        /*
            r4 = this;
            com.tplink.design.topbar.TPTopBar r0 = r4.f68930w2
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r2
        L_0x0009:
            r0.setEndOptionLoadingIndicatorVisible(r3)
            if (r5 == 0) goto L_0x00a5
            r4.n4(r1)
            int r0 = r5.intValue()
            if (r0 != 0) goto L_0x001b
            r4.dismiss()
            return
        L_0x001b:
            int r0 = r5.intValue()
            r1 = -4811(0xffffffffffffed35, float:NaN)
            if (r0 != r1) goto L_0x0040
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960672(0x7f132360, float:1.955802E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003c
        L_0x0034:
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            int r2 = r1.getMeasuredHeight()
        L_0x003c:
            nk.b.B(r5, r0, r2)
            goto L_0x00a0
        L_0x0040:
            int r0 = r5.intValue()
            r1 = -4812(0xffffffffffffed34, float:NaN)
            if (r0 != r1) goto L_0x005a
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960709(0x7f132385, float:1.9558094E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003c
            goto L_0x0034
        L_0x005a:
            int r0 = r5.intValue()
            r1 = -4813(0xffffffffffffed33, float:NaN)
            if (r0 != r1) goto L_0x0074
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960673(0x7f132361, float:1.9558021E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003c
            goto L_0x0034
        L_0x0074:
            int r5 = r5.intValue()
            r0 = -4814(0xffffffffffffed32, float:NaN)
            if (r5 != r0) goto L_0x008e
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960674(0x7f132362, float:1.9558023E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003c
            goto L_0x0034
        L_0x008e:
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003c
            goto L_0x0034
        L_0x00a0:
            aj.j r5 = r4.f68929v2
            r5.o()
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment.k4(java.lang.Integer):void");
    }

    public static ContactFragment l4(ContactBean contactBean, String str, boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(V2, contactBean);
        bundle.putString(f68925w3, str);
        bundle.putBoolean(E3, z10);
        ContactFragment contactFragment = new ContactFragment();
        contactFragment.setArguments(bundle);
        return contactFragment;
    }

    /* access modifiers changed from: private */
    public void m4() {
        int i10 = 0;
        if (R3(V3(((lt) this.Y).f83604h.getContent().getText().toString()))) {
            Dialog dialog = getDialog();
            String string = getString(R.string.voip_speed_dial_number_empty);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
            return;
        }
        n4(false);
        this.f68927b2.setFirstName(((lt) this.Y).f83600d.getText());
        this.f68927b2.setLastName(((lt) this.Y).f83601e.getText().trim());
        this.f68927b2.setPrivateNumber(((lt) this.Y).f83603g.getText().trim());
        this.f68927b2.setPublicNumber(((lt) this.Y).f83606j.getText().trim());
        this.f68927b2.setMobileNumber(((lt) this.Y).f83602f.getText().trim());
        this.f68927b2.setSpeedDialType(V3(((lt) this.Y).f83604h.getContent().getText().toString()));
        this.f68927b2.setSpeedDialNumber(((lt) this.Y).f83599c.getText());
        if (this.V1.equals(O2)) {
            this.f68929v2.C(this.f68927b2);
        }
        if (this.V1.equals(f68926y2)) {
            this.f68929v2.l(this.f68927b2);
        }
    }

    private void n4(boolean z10) {
        EditText editText = ((lt) this.Y).f83600d.getEditText();
        Objects.requireNonNull(editText);
        editText.setFocusable(z10);
        EditText editText2 = ((lt) this.Y).f83600d.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setFocusableInTouchMode(z10);
        EditText editText3 = ((lt) this.Y).f83601e.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setFocusable(z10);
        EditText editText4 = ((lt) this.Y).f83601e.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setFocusableInTouchMode(z10);
        EditText editText5 = ((lt) this.Y).f83603g.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setFocusable(z10);
        EditText editText6 = ((lt) this.Y).f83603g.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setFocusableInTouchMode(z10);
        EditText editText7 = ((lt) this.Y).f83606j.getEditText();
        Objects.requireNonNull(editText7);
        editText7.setFocusable(z10);
        EditText editText8 = ((lt) this.Y).f83606j.getEditText();
        Objects.requireNonNull(editText8);
        editText8.setFocusableInTouchMode(z10);
        EditText editText9 = ((lt) this.Y).f83602f.getEditText();
        Objects.requireNonNull(editText9);
        editText9.setFocusable(z10);
        EditText editText10 = ((lt) this.Y).f83602f.getEditText();
        Objects.requireNonNull(editText10);
        editText10.setFocusableInTouchMode(z10);
        EditText editText11 = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText11);
        editText11.setFocusable(z10);
        EditText editText12 = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText12);
        editText12.setFocusableInTouchMode(z10);
        ((lt) this.Y).f83604h.setEnabled(z10);
    }

    private void o4() {
        ((lt) this.Y).f83600d.addTextChangedListener(new a());
        EditText editText = ((lt) this.Y).f83600d.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new f(this));
        ((lt) this.Y).f83601e.addTextChangedListener(new b());
        EditText editText2 = ((lt) this.Y).f83601e.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setOnFocusChangeListener(new g(this));
        ((lt) this.Y).f83603g.addTextChangedListener(new c());
        EditText editText3 = ((lt) this.Y).f83603g.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnFocusChangeListener(new h(this));
        ((lt) this.Y).f83606j.addTextChangedListener(new d());
        EditText editText4 = ((lt) this.Y).f83606j.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnFocusChangeListener(new i(this));
        ((lt) this.Y).f83602f.addTextChangedListener(new e());
        EditText editText5 = ((lt) this.Y).f83602f.getEditText();
        Objects.requireNonNull(editText5);
        editText5.setOnFocusChangeListener(new j(this));
        ((lt) this.Y).f83599c.addTextChangedListener(new f());
        EditText editText6 = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText6);
        editText6.setOnFocusChangeListener(new k(this));
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0079, code lost:
        r7 = getString(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p4(com.tplink.design.text.TPTextField r6, java.lang.String r7) {
        /*
            r5 = this;
            r7.hashCode()
            int r0 = r7.hashCode()
            r1 = 2
            r2 = 0
            r3 = 1
            r4 = -1
            switch(r0) {
                case -1034364087: goto L_0x0025;
                case 3373707: goto L_0x001a;
                case 1978826457: goto L_0x000f;
                default: goto L_0x000e;
            }
        L_0x000e:
            goto L_0x002f
        L_0x000f:
            java.lang.String r0 = "dialNumber"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0018
            goto L_0x002f
        L_0x0018:
            r4 = r1
            goto L_0x002f
        L_0x001a:
            java.lang.String r0 = "name"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0023
            goto L_0x002f
        L_0x0023:
            r4 = r3
            goto L_0x002f
        L_0x0025:
            java.lang.String r0 = "number"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r4 = r2
        L_0x002f:
            r7 = 0
            switch(r4) {
                case 0: goto L_0x0068;
                case 1: goto L_0x0042;
                case 2: goto L_0x0034;
                default: goto L_0x0033;
            }
        L_0x0033:
            goto L_0x007e
        L_0x0034:
            java.lang.String r0 = r6.getText()
            boolean r0 = r5.O3(r0)
            if (r0 == 0) goto L_0x0064
            r7 = 2131960666(0x7f13235a, float:1.9558007E38)
            goto L_0x0079
        L_0x0042:
            boolean r0 = r5.P3(r6)
            if (r0 == 0) goto L_0x0064
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r7[r2] = r0
            r0 = 31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7[r3] = r0
            java.lang.String r0 = "\"'\\;:<@"
            r7[r1] = r0
            r0 = 2131953140(0x7f1305f4, float:1.9542743E38)
            java.lang.String r7 = r5.getString(r0, r7)
        L_0x0064:
            r6.setError((java.lang.CharSequence) r7)
            goto L_0x007e
        L_0x0068:
            java.lang.String r0 = r6.getText()
            java.lang.String r0 = r0.trim()
            boolean r0 = r5.S3(r0)
            if (r0 == 0) goto L_0x0064
            r7 = 2131960667(0x7f13235b, float:1.955801E38)
        L_0x0079:
            java.lang.String r7 = r5.getString(r7)
            goto L_0x0064
        L_0x007e:
            boolean r6 = r5.Y3()
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83600d
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83601e
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83603g
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83606j
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83602f
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            T r6 = r5.Y
            gk.lt r6 = (gk.lt) r6
            com.tplink.design.text.TPTextField r6 = r6.f83599c
            java.lang.CharSequence r6 = r6.getError()
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            if (r6 == 0) goto L_0x00e5
            r2 = r3
        L_0x00e5:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            r5.h2(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment.p4(com.tplink.design.text.TPTextField, java.lang.String):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008f, code lost:
        r7 = getString(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q4(com.tplink.design.text.TPTextField r6, java.lang.String r7) {
        /*
            r5 = this;
            boolean r0 = r5.Y3()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x0010
            boolean r0 = r5.Z3()
            if (r0 == 0) goto L_0x0010
            r0 = r2
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r5.h2(r0)
            r7.hashCode()
            int r0 = r7.hashCode()
            r3 = 2
            r4 = -1
            switch(r0) {
                case -1034364087: goto L_0x003b;
                case 3373707: goto L_0x0030;
                case 1978826457: goto L_0x0025;
                default: goto L_0x0024;
            }
        L_0x0024:
            goto L_0x0045
        L_0x0025:
            java.lang.String r0 = "dialNumber"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x002e
            goto L_0x0045
        L_0x002e:
            r4 = r3
            goto L_0x0045
        L_0x0030:
            java.lang.String r0 = "name"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0039
            goto L_0x0045
        L_0x0039:
            r4 = r2
            goto L_0x0045
        L_0x003b:
            java.lang.String r0 = "number"
            boolean r7 = r7.equals(r0)
            if (r7 != 0) goto L_0x0044
            goto L_0x0045
        L_0x0044:
            r4 = r1
        L_0x0045:
            r7 = 0
            switch(r4) {
                case 0: goto L_0x007e;
                case 1: goto L_0x0058;
                case 2: goto L_0x004a;
                default: goto L_0x0049;
            }
        L_0x0049:
            goto L_0x0094
        L_0x004a:
            java.lang.String r0 = r6.getText()
            boolean r0 = r5.N3(r0)
            if (r0 != 0) goto L_0x007a
            r7 = 2131960666(0x7f13235a, float:1.9558007E38)
            goto L_0x008f
        L_0x0058:
            boolean r0 = r5.Q3(r6)
            if (r0 != 0) goto L_0x007a
            r7 = 3
            java.lang.Object[] r7 = new java.lang.Object[r7]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r7[r1] = r0
            r0 = 31
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r7[r2] = r0
            java.lang.String r0 = "\"'\\;:<@"
            r7[r3] = r0
            r0 = 2131953140(0x7f1305f4, float:1.9542743E38)
            java.lang.String r7 = r5.getString(r0, r7)
        L_0x007a:
            r6.setError((java.lang.CharSequence) r7)
            goto L_0x0094
        L_0x007e:
            java.lang.String r0 = r6.getText()
            java.lang.String r0 = r0.trim()
            boolean r0 = r5.T3(r0)
            if (r0 != 0) goto L_0x007a
            r7 = 2131960667(0x7f13235b, float:1.955801E38)
        L_0x008f:
            java.lang.String r7 = r5.getString(r7)
            goto L_0x007a
        L_0x0094:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.telephonebook.view.ContactFragment.q4(com.tplink.design.text.TPTextField, java.lang.String):void");
    }

    private void r4() {
        if (this.f68927b2 == null) {
            this.f68927b2 = new ContactBean();
        }
        String str = "";
        ((lt) this.Y).f83600d.setText(this.f68927b2.getFirstName() == null ? str : this.f68927b2.getFirstName());
        ((lt) this.Y).f83601e.setText(this.f68927b2.getLastName() == null ? str : this.f68927b2.getLastName());
        ((lt) this.Y).f83603g.setText(this.f68927b2.getPrivateNumber() == null ? str : this.f68927b2.getPrivateNumber());
        ((lt) this.Y).f83606j.setText(this.f68927b2.getPublicNumber() == null ? str : this.f68927b2.getPublicNumber());
        ((lt) this.Y).f83602f.setText(this.f68927b2.getMobileNumber() == null ? str : this.f68927b2.getMobileNumber());
        ((lt) this.Y).f83604h.setContentText(W3(this.f68927b2.getSpeedDialType()));
        TPTextField tPTextField = ((lt) this.Y).f83599c;
        if (this.f68927b2.getSpeedDialNumber() != null) {
            str = this.f68927b2.getSpeedDialNumber();
        }
        tPTextField.setText(str);
        if (((lt) this.Y).f83600d.getEditText() != null) {
            ((lt) this.Y).f83600d.getEditText().setSelection(((lt) this.Y).f83600d.getEditText().length());
        }
        if (((lt) this.Y).f83601e.getEditText() != null) {
            ((lt) this.Y).f83601e.getEditText().setSelection(((lt) this.Y).f83601e.getEditText().length());
        }
        if (((lt) this.Y).f83603g.getEditText() != null) {
            ((lt) this.Y).f83603g.getEditText().setSelection(((lt) this.Y).f83603g.getEditText().length());
        }
        if (((lt) this.Y).f83606j.getEditText() != null) {
            ((lt) this.Y).f83606j.getEditText().setSelection(((lt) this.Y).f83606j.getEditText().length());
        }
        if (((lt) this.Y).f83602f.getEditText() != null) {
            ((lt) this.Y).f83602f.getEditText().setSelection(((lt) this.Y).f83602f.getEditText().length());
        }
        if (((lt) this.Y).f83599c.getEditText() != null) {
            ((lt) this.Y).f83599c.getEditText().setSelection(((lt) this.Y).f83599c.getEditText().length());
        }
        EditText editText = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText);
        editText.setImeOptions(6);
        EditText editText2 = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText3 = ((lt) this.Y).f83599c.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new b(this));
    }

    private void s4() {
        new x2.b(requireContext()).J(R.string.voip_call_log_save_tip).l(new CharSequence[]{getString(R.string.voip_private_number), getString(R.string.voip_work_number), getString(R.string.voip_mobile_number)}, new l(this, new CharSequence[]{getString(R.string.voip_speed_dial_type_private), getString(R.string.voip_speed_dial_type_public), getString(R.string.voip_speed_dial_type_mobile)})).O();
    }

    private void t4() {
        this.f68929v2.n().j(getViewLifecycleOwner(), new e(this));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f68930w2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        U3();
        D2(getString(O2.equals(this.V1) ? R.string.voip_contacts : R.string.voip_new_contact));
        Y1(O2.equals(this.V1) ? TPModalBottomSheet.ScreenType.NO_TITLE_FULL_SCREEN : TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        U1(Boolean.valueOf(!O2.equals(this.V1)));
        u2(Integer.valueOf(O2.equals(this.V1) ? R.drawable.mp_svg_nav_arrow_start : R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(O2.equals(this.V1) ? R.string.talkback_back : R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_voip_new_contact));
        m2(new c(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: L3 */
    public lt G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return lt.a(view);
    }

    public String V3(String str) {
        return getString(R.string.voip_speed_dial_type_public).equals(str) ? "public" : getString(R.string.voip_speed_dial_type_mobile).equals(str) ? "mobile" : "private";
    }

    public int W3(String str) {
        return "public".equals(str) ? R.string.voip_speed_dial_type_public : "mobile".equals(str) ? R.string.voip_speed_dial_type_mobile : R.string.voip_speed_dial_type_private;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        if (!O2.equals(this.V1)) {
            return super.onCreateDialog(bundle);
        }
        com.google.android.material.bottomsheet.a aVar = new com.google.android.material.bottomsheet.a(requireContext(), getTheme());
        aVar.setOnKeyListener(new d(this));
        return aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f68929v2 = (j) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(j.class);
        X3();
        t4();
    }
}
