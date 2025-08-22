package com.tplink.tpm5.component.more.pin.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPInnerErrorTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.pin.repository.bo.PinSettingsBean;
import com.tplink.tpm5.component.more.pin.viewmodel.u;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.fr;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;

public class PinVerifyFragment extends BaseMvvmModalSheet<fr> {
    public static final int E3 = 2;
    protected static final String E4 = "extra_page";
    public static final int M3 = 3;
    protected static final String M4 = "extra_ping_settings";
    protected static final String S4 = "extra_remaining_attempts";

    /* renamed from: w3  reason: collision with root package name */
    public static final int f64154w3 = 1;
    private com.tplink.libtpnetwork.mesh.context.c O2;
    private int V1 = 2;
    private e V2;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f64155b2;

    /* renamed from: i2  reason: collision with root package name */
    private int f64156i2 = -1;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f64157v2 = true;

    /* renamed from: w2  reason: collision with root package name */
    private TPTopBar f64158w2;

    /* renamed from: x2  reason: collision with root package name */
    private u f64159x2;

    /* renamed from: y2  reason: collision with root package name */
    private d f64160y2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            PinVerifyFragment.this.m4(false);
            PinVerifyFragment.this.n4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            PinVerifyFragment.this.d4((String) null);
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            PinVerifyFragment.this.l4(false);
            PinVerifyFragment.this.n4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            PinVerifyFragment.this.d4((String) null);
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        public void afterTextChanged(Editable editable) {
            PinVerifyFragment.this.j4(false);
            PinVerifyFragment.this.n4();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            ((fr) PinVerifyFragment.this.Y).f81953b.setText("");
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface d {
        void a(boolean z10);
    }

    public interface e {
        void a(String str);
    }

    private void K3() {
        this.f64157v2 = false;
        dismiss();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void M3(ld.c<java.lang.Integer> r8) {
        /*
            r7 = this;
            r0 = 1
            if (r8 != 0) goto L_0x000a
            com.tplink.design.topbar.TPTopBar r8 = r7.f64158w2
            r8.setEndOptionLoadingIndicatorVisible(r0)
            goto L_0x0106
        L_0x000a:
            int r1 = r8.b()
            r2 = 0
            if (r1 != 0) goto L_0x0020
            com.tplink.design.topbar.TPTopBar r8 = r7.f64158w2
            r8.setEndOptionLoadingIndicatorVisible(r2)
            r7.K3()
            java.lang.String r8 = "ready"
            r7.k4(r8)
            goto L_0x0106
        L_0x0020:
            com.tplink.design.topbar.TPTopBar r1 = r7.f64158w2
            r1.setEndOptionLoadingIndicatorVisible(r2)
            java.lang.Object r1 = r8.a()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L_0x0037
            int r3 = r1.intValue()
            r4 = -1
            if (r3 != r4) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r3 = r2
            goto L_0x0038
        L_0x0037:
            r3 = r0
        L_0x0038:
            int r4 = r8.b()
            r5 = -4501(0xffffffffffffee6b, float:NaN)
            if (r4 != r5) goto L_0x0053
            java.lang.String r1 = "puk_lock"
            r7.k4(r1)
            java.lang.Object r8 = r8.a()
            java.lang.Integer r8 = (java.lang.Integer) r8
            r7.e4(r8)
        L_0x004e:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            goto L_0x0084
        L_0x0053:
            int r8 = r8.b()
            r4 = -4502(0xffffffffffffee6a, float:NaN)
            if (r8 != r4) goto L_0x0064
            java.lang.String r8 = "blocked"
            r7.k4(r8)
            r7.f4()
            goto L_0x004e
        L_0x0064:
            if (r3 == 0) goto L_0x0084
            android.app.Dialog r8 = r7.getDialog()
            r4 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r4 = r7.getString(r4)
            com.tplink.design.topbar.TPTopBar r5 = r7.W0()
            if (r5 == 0) goto L_0x0080
            com.tplink.design.topbar.TPTopBar r5 = r7.W0()
            int r5 = r5.getMeasuredHeight()
            goto L_0x0081
        L_0x0080:
            r5 = r2
        L_0x0081:
            nk.b.B(r8, r4, r5)
        L_0x0084:
            if (r3 != 0) goto L_0x0106
            T r8 = r7.Y
            gk.fr r8 = (gk.fr) r8
            android.widget.TextView r8 = r8.f81960i
            r8.setVisibility(r2)
            T r8 = r7.Y
            gk.fr r8 = (gk.fr) r8
            android.widget.TextView r8 = r8.f81960i
            java.lang.Object[] r3 = new java.lang.Object[r0]
            r3[r2] = r1
            r4 = 2131959182(0x7f131d8e, float:1.9554997E38)
            java.lang.String r3 = r7.getString(r4, r3)
            r8.setText(r3)
            int r8 = r1.intValue()
            r3 = 3
            if (r8 <= r0) goto L_0x00c3
            int r8 = r1.intValue()
            if (r8 > r3) goto L_0x00b5
            int r8 = r7.V1
            if (r8 != r3) goto L_0x00b5
            goto L_0x00c3
        L_0x00b5:
            T r8 = r7.Y
            gk.fr r8 = (gk.fr) r8
            android.widget.TextView r8 = r8.f81960i
            android.content.Context r5 = r7.requireContext()
            r6 = 2131101092(0x7f0605a4, float:1.7814584E38)
            goto L_0x00d0
        L_0x00c3:
            T r8 = r7.Y
            gk.fr r8 = (gk.fr) r8
            android.widget.TextView r8 = r8.f81960i
            android.content.Context r5 = r7.requireContext()
            r6 = 2131100987(0x7f06053b, float:1.781437E38)
        L_0x00d0:
            int r5 = androidx.core.content.ContextCompat.getColor(r5, r6)
            r8.setTextColor(r5)
            T r8 = r7.Y
            gk.fr r8 = (gk.fr) r8
            android.widget.TextView r8 = r8.f81960i
            java.lang.Object[] r5 = new java.lang.Object[r0]
            r5[r2] = r1
            java.lang.String r4 = r7.getString(r4, r5)
            r8.setText(r4)
            int r8 = r7.V1
            if (r8 != r3) goto L_0x00f8
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r1
            r0 = 2131959180(0x7f131d8c, float:1.9554993E38)
            java.lang.String r8 = r7.getString(r0, r8)
            goto L_0x0103
        L_0x00f8:
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r1
            r0 = 2131959173(0x7f131d85, float:1.9554979E38)
            java.lang.String r8 = r7.getString(r0, r8)
        L_0x0103:
            r7.d4(r8)
        L_0x0106:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.pin.view.PinVerifyFragment.M3(ld.c):void");
    }

    private void N3() {
        TPInnerErrorTextField tPInnerErrorTextField;
        ExtensionsKt.f(((fr) this.Y).f81964m);
        ExtensionsKt.f(((fr) this.Y).f81961j);
        ExtensionsKt.f(((fr) this.Y).f81957f);
        ((fr) this.Y).f81964m.V(new a());
        ((fr) this.Y).f81961j.V(new b());
        ((fr) this.Y).f81957f.V(new c());
        ((fr) this.Y).f81964m.T(new b0(this));
        ((fr) this.Y).f81961j.T(new c0(this));
        ((fr) this.Y).f81957f.T(new t(this));
        if (this.V1 == 3) {
            nk.b.A(requireActivity(), requireDialog(), ((fr) this.Y).f81964m.getEditText());
            EditText editText = ((fr) this.Y).f81957f.getEditText();
            Objects.requireNonNull(editText);
            editText.setImeOptions(6);
            tPInnerErrorTextField = ((fr) this.Y).f81957f;
        } else {
            nk.b.A(requireActivity(), requireDialog(), ((fr) this.Y).f81961j.getEditText());
            EditText editText2 = ((fr) this.Y).f81961j.getEditText();
            Objects.requireNonNull(editText2);
            editText2.setImeOptions(6);
            tPInnerErrorTextField = ((fr) this.Y).f81961j;
        }
        EditText editText3 = tPInnerErrorTextField.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_done), 6);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(requireActivity());
        int i10 = this.V1;
        if (i10 == 1) {
            l4(true);
            if (((fr) this.Y).f81954c.getText() == "") {
                this.f64159x2.L(this.f64155b2, ((fr) this.Y).f81961j.getText());
            }
        } else if (i10 == 3) {
            m4(true);
            j4(true);
            if (((fr) this.Y).f81954c.getText() == "" && ((fr) this.Y).f81953b.getText() == "") {
                this.f64159x2.K(((fr) this.Y).f81964m.getText(), ((fr) this.Y).f81957f.getText());
            }
        } else {
            l4(true);
            if (((fr) this.Y).f81954c.getText() == "") {
                this.f64159x2.J(((fr) this.Y).f81961j.getText());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view, boolean z10) {
        if (!z10) {
            m4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(View view, boolean z10) {
        if (!z10) {
            l4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R3(View view, boolean z10) {
        if (!z10) {
            j4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S3(Integer num, DialogInterface dialogInterface, int i10) {
        this.V1 = 3;
        g4(num);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T3(DialogInterface dialogInterface, int i10) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U3(DialogInterface dialogInterface, int i10) {
        K3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean V3(TextView textView, int i10, KeyEvent keyEvent) {
        if (O0() == null) {
            return false;
        }
        O0().i0(this);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean W3(TextView textView, int i10, KeyEvent keyEvent) {
        if (O0() == null) {
            return false;
        }
        O0().i0(this);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X3(PinSettingsBean pinSettingsBean) {
        i4(pinSettingsBean == null ? -1 : pinSettingsBean.getRemainingUnlockTrial());
    }

    public static PinVerifyFragment Y3(int i10, Integer num) {
        Bundle bundle = new Bundle();
        bundle.putInt(E4, i10);
        bundle.putInt(S4, num.intValue());
        PinVerifyFragment pinVerifyFragment = new PinVerifyFragment();
        pinVerifyFragment.setArguments(bundle);
        return pinVerifyFragment;
    }

    public static PinVerifyFragment Z3(int i10, Integer num, com.tplink.libtpnetwork.mesh.context.c cVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(E4, i10);
        bundle.putInt(S4, num.intValue());
        PinVerifyFragment pinVerifyFragment = new PinVerifyFragment();
        pinVerifyFragment.O2 = cVar;
        pinVerifyFragment.setArguments(bundle);
        return pinVerifyFragment;
    }

    public static PinVerifyFragment a4(boolean z10) {
        Bundle bundle = new Bundle();
        bundle.putInt(E4, 1);
        bundle.putBoolean(M4, z10);
        PinVerifyFragment pinVerifyFragment = new PinVerifyFragment();
        pinVerifyFragment.setArguments(bundle);
        return pinVerifyFragment;
    }

    /* access modifiers changed from: private */
    public void d4(String str) {
        TextView textView;
        int i10;
        if (str == null) {
            ((fr) this.Y).f81954c.setText("");
            textView = ((fr) this.Y).f81954c;
            i10 = 8;
        } else {
            ((fr) this.Y).f81954c.setText(str);
            textView = ((fr) this.Y).f81954c;
            i10 = 0;
        }
        textView.setVisibility(i10);
    }

    private void e4(Integer num) {
        new x2.b(requireContext()).J(R.string.quicksetup_sim_pin_locked_title).m(R.string.quicksetup_sim_pin_locked_message).B(R.string.common_unlock, new y(this, num)).r(R.string.common_cancel, new z(this)).d(false).O();
    }

    private void f4() {
        new x2.b(requireContext()).J(R.string.quicksetup_sim_puk_locked_title).m(R.string.quicksetup_sim_puk_locked_message).r(R.string.common_ok, new x(this)).d(false).O();
    }

    private void g4(Integer num) {
        TextView textView;
        String string;
        TextView.OnEditorActionListener onEditorActionListener;
        EditText editText;
        h2(Boolean.FALSE);
        ((fr) this.Y).f81961j.setText("");
        int i10 = this.V1;
        if (i10 == 1) {
            C2(Integer.valueOf(R.string.quicksetup_sim_pin_unlock_title));
            ((fr) this.Y).f81956e.setVisibility(0);
            ((fr) this.Y).f81966o.setVisibility(8);
            textView = ((fr) this.Y).f81960i;
            string = getString(R.string.quicksetup_sim_unlock_remaining_attempts_note, 3);
        } else if (i10 == 2) {
            C2(Integer.valueOf(R.string.quicksetup_sim_unlock_title));
            ((fr) this.Y).f81966o.setVisibility(0);
            ((fr) this.Y).f81956e.setVisibility(8);
            ((fr) this.Y).f81966o.getTitle().setText(R.string.pin_management_pin_lock_tip);
            textView = ((fr) this.Y).f81960i;
            string = getString(R.string.quicksetup_sim_unlock_remaining_attempts_note, 3);
        } else {
            C2(Integer.valueOf(R.string.quicksetup_sim_unlock_title));
            ((fr) this.Y).f81966o.setVisibility(0);
            ((fr) this.Y).f81956e.setVisibility(8);
            ((fr) this.Y).f81966o.getTitle().setText(R.string.quicksetup_sim_puk_unlock_title);
            textView = ((fr) this.Y).f81960i;
            string = getString(R.string.quicksetup_sim_unlock_remaining_attempts_note, 10);
        }
        textView.setText(string);
        if (this.V1 == 3) {
            ((fr) this.Y).f81966o.getTitle().setText(R.string.quicksetup_sim_puk_unlock_title);
            ((fr) this.Y).f81964m.setVisibility(0);
            ((fr) this.Y).f81961j.setVisibility(8);
            ((fr) this.Y).f81963l.setVisibility(0);
            ((fr) this.Y).f81959h.setVisibility(0);
            EditText editText2 = ((fr) this.Y).f81964m.getEditText();
            Objects.requireNonNull(editText2);
            editText2.requestFocus();
            editText = ((fr) this.Y).f81957f.getEditText();
            Objects.requireNonNull(editText);
            onEditorActionListener = new v(this);
        } else {
            ((fr) this.Y).f81964m.setVisibility(8);
            ((fr) this.Y).f81963l.setVisibility(8);
            ((fr) this.Y).f81959h.setVisibility(8);
            editText = ((fr) this.Y).f81961j.getEditText();
            Objects.requireNonNull(editText);
            onEditorActionListener = new w(this);
        }
        editText.setOnEditorActionListener(onEditorActionListener);
        i4(num);
    }

    private void h4() {
        if (this.f64156i2 == -1) {
            this.f64159x2.r();
        }
        this.f64159x2.t().j(getViewLifecycleOwner(), new s(this));
        this.f64159x2.s().j(getViewLifecycleOwner(), new u(this));
    }

    private void i4(Integer num) {
        TextView textView;
        int i10;
        Context context;
        if (num == null || num.intValue() == -1) {
            ((fr) this.Y).f81960i.setVisibility(8);
            return;
        }
        ((fr) this.Y).f81960i.setVisibility(0);
        ((fr) this.Y).f81960i.setText(getString(R.string.quicksetup_sim_unlock_remaining_attempts_note, num));
        if (num.intValue() <= 1) {
            textView = ((fr) this.Y).f81960i;
            context = requireContext();
            i10 = R.color.tpds_color_error;
        } else {
            textView = ((fr) this.Y).f81960i;
            context = requireContext();
            i10 = R.color.tpds_text_color_secondary;
        }
        textView.setTextColor(ContextCompat.getColor(context, i10));
    }

    /* access modifiers changed from: private */
    public void j4(boolean z10) {
        String text = ((fr) this.Y).f81957f.getText();
        if (!text.matches(z10 ? "[0-9]{4,8}" : "[0-9]{0,8}") && !text.isEmpty()) {
            ((fr) this.Y).f81953b.setText(getString(R.string.quicksetup_sim_pin_code_invalid_note));
            T t10 = this.Y;
            ((fr) t10).f81953b.announceForAccessibility(((fr) t10).f81953b.getText());
            return;
        }
        ((fr) this.Y).f81953b.setText("");
    }

    private void k4(String str) {
        e eVar = this.V2;
        if (eVar != null) {
            eVar.a(str);
        }
    }

    /* access modifiers changed from: private */
    public void l4(boolean z10) {
        String text = ((fr) this.Y).f81961j.getText();
        if (!text.matches(z10 ? "[0-9]{4,8}" : "[0-9]{0,8}") && !text.isEmpty()) {
            d4(getString(R.string.quicksetup_sim_pin_code_invalid_note));
        } else {
            d4((String) null);
        }
    }

    /* access modifiers changed from: private */
    public void m4(boolean z10) {
        String text = ((fr) this.Y).f81964m.getText();
        if (!text.matches(z10 ? "[0-9]{8}" : "[0-9]{0,8}") && !text.isEmpty()) {
            d4(getString(R.string.quicksetup_sim_puk_code_invalid_note));
        } else {
            d4((String) null);
        }
    }

    /* access modifiers changed from: private */
    public void n4() {
        boolean z10 = true;
        if (this.V1 != 3 ? TextUtils.isEmpty(((fr) this.Y).f81961j.getText()) || !TextUtils.isEmpty(((fr) this.Y).f81954c.getText()) : TextUtils.isEmpty(((fr) this.Y).f81964m.getText()) || !TextUtils.isEmpty(((fr) this.Y).f81954c.getText()) || TextUtils.isEmpty(((fr) this.Y).f81957f.getText()) || !TextUtils.isEmpty(((fr) this.Y).f81953b.getText())) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: J3 */
    public fr G2(@NonNull View view, @Nullable Bundle bundle) {
        return fr.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f64158w2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.quicksetup_sim_unlock_title));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        V1(new a0(this));
        S1(Integer.valueOf(R.layout.sheet_pin_verify_modal));
    }

    /* access modifiers changed from: protected */
    public Class<? extends u> L3() {
        return u.class;
    }

    public void b4(d dVar) {
        this.f64160y2 = dVar;
    }

    public void c4(e eVar) {
        this.V2 = eVar;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        d dVar = this.f64160y2;
        if (dVar != null) {
            dVar.a(this.f64157v2);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        if (getArguments() != null) {
            this.V1 = getArguments().getInt(E4, 2);
            this.f64155b2 = getArguments().getBoolean(M4, false);
            this.f64156i2 = getArguments().getInt(S4, -1);
        }
        this.f64159x2 = (u) new w0((a1) this, (w0.b) new i((Fragment) this, this.O2)).a(L3());
        N3();
        h4();
        g4(Integer.valueOf(this.f64156i2));
    }
}
