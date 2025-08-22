package com.tplink.tpm5.component.network.device.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.network.device.viewmodel.i3;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import gk.jo;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import sb.c;
import sb.d;

public class DeviceOwnershipTransferFragment extends TPModalBottomSheet {
    /* access modifiers changed from: private */
    public jo X;
    private i3 Y;
    private c Z;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            if (editable.toString().length() > 32) {
                tPTextField = DeviceOwnershipTransferFragment.this.X.f83030o;
                str = DeviceOwnershipTransferFragment.this.getString(R.string.common_invalid_format);
            } else {
                tPTextField = DeviceOwnershipTransferFragment.this.X.f83030o;
                str = null;
            }
            tPTextField.setError((CharSequence) str);
            DeviceOwnershipTransferFragment.this.X.f83025j.setEnabled(DeviceOwnershipTransferFragment.this.X.f83030o.getError() == null);
            Selection.setSelection(DeviceOwnershipTransferFragment.this.X.f83030o.getEditText().getText(), DeviceOwnershipTransferFragment.this.X.f83030o.getText().length());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void R2() {
        dismiss();
        Intent intent = new Intent(getContext(), MainActivity.class);
        intent.putExtra("is_delete_network", true);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x004e, code lost:
        if (W0() != null) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0038, code lost:
        if (W0() != null) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void S2() {
        /*
            r4 = this;
            gk.jo r0 = r4.X
            com.tplink.design.text.TPTextField r0 = r0.f83018c
            java.lang.String r0 = r0.getText()
            java.lang.String r0 = r0.trim()
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x0016
            r4.i3()
            goto L_0x005b
        L_0x0016:
            boolean r1 = xd.b.h(r0)
            r2 = 0
            if (r1 == 0) goto L_0x003f
            com.tplink.tpm5.component.network.device.viewmodel.i3 r1 = r4.Y
            java.lang.String r1 = r1.j()
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x003b
            android.app.Dialog r0 = r4.getDialog()
            r1 = 2131958374(0x7f131a66, float:1.9553358E38)
            java.lang.String r1 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r3 = r4.W0()
            if (r3 == 0) goto L_0x0058
            goto L_0x0050
        L_0x003b:
            r4.T2()
            goto L_0x005b
        L_0x003f:
            android.app.Dialog r0 = r4.getDialog()
            r1 = 2131951744(0x7f130080, float:1.9539911E38)
            java.lang.String r1 = r4.getString(r1)
            com.tplink.design.topbar.TPTopBar r3 = r4.W0()
            if (r3 == 0) goto L_0x0058
        L_0x0050:
            com.tplink.design.topbar.TPTopBar r2 = r4.W0()
            int r2 = r2.getMeasuredHeight()
        L_0x0058:
            nk.b.B(r0, r1, r2)
        L_0x005b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceOwnershipTransferFragment.S2():void");
    }

    private void T2() {
        jo joVar = this.X;
        joVar.f83023h.setText(joVar.f83018c.getText().trim());
        this.X.f83019d.setVisibility(8);
        this.X.f83026k.setVisibility(0);
        this.X.f83025j.setDefaultText((CharSequence) getString(R.string.common_send));
        s2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public void U2(@Nullable Integer num) {
        int i10 = 0;
        if (num == null) {
            b.o(getActivity(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        } else {
            setCancelable(true);
            this.X.f83025j.O();
            b.d();
            if (num.intValue() != 0) {
                Dialog dialog = getDialog();
                String string = getString(R.string.network_unstable_tip);
                if (W0() != null) {
                    i10 = W0().getMeasuredHeight();
                }
                nk.b.B(dialog, string, i10);
                return;
            } else if (xd.b.i(this.X.f83018c.getText().trim())) {
                R2();
                return;
            } else {
                this.X.f83026k.setVisibility(8);
                this.X.f83019d.setVisibility(8);
                this.X.f83021f.setVisibility(0);
                String trim = this.X.f83023h.getText().toString().trim();
                this.X.f83021f.setBlankLabel((CharSequence) getString(R.string.network_change_network_owner_success_tips, trim, trim));
                this.X.f83025j.setDefaultText((CharSequence) getString(R.string.common_done));
                s2(Boolean.TRUE);
            }
        }
        setCancelable(false);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0061, code lost:
        if (W0() != null) goto L_0x0063;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0030, code lost:
        if (W0() != null) goto L_0x0063;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void V2(@androidx.annotation.Nullable java.lang.Integer r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L_0x000b
            gk.jo r4 = r3.X
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f83025j
            r0 = 1
            r4.setInProgress(r0)
            goto L_0x0075
        L_0x000b:
            gk.jo r0 = r3.X
            com.tplink.design.button.TPIndeterminateProgressButton r0 = r0.f83025j
            r0.O()
            int r4 = r4.intValue()
            r0 = -20615(0xffffffffffffaf79, float:NaN)
            r1 = 0
            if (r4 == r0) goto L_0x0052
            r0 = -20601(0xffffffffffffaf87, float:NaN)
            if (r4 == r0) goto L_0x0052
            if (r4 == 0) goto L_0x0033
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131957969(0x7f1318d1, float:1.9552537E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x006b
            goto L_0x0063
        L_0x0033:
            gk.jo r4 = r3.X
            androidx.constraintlayout.widget.Group r4 = r4.f83034s
            r0 = 8
            r4.setVisibility(r0)
            gk.jo r4 = r3.X
            androidx.constraintlayout.widget.Group r4 = r4.f83019d
            r4.setVisibility(r1)
            gk.jo r4 = r3.X
            com.tplink.design.button.TPIndeterminateProgressButton r4 = r4.f83025j
            r0 = 2131953060(0x7f1305a4, float:1.954258E38)
            java.lang.String r0 = r3.getString(r0)
            r4.setDefaultText((java.lang.CharSequence) r0)
            goto L_0x006e
        L_0x0052:
            android.app.Dialog r4 = r3.getDialog()
            r0 = 2131954290(0x7f130a72, float:1.9545075E38)
            java.lang.String r0 = r3.getString(r0)
            com.tplink.design.topbar.TPTopBar r2 = r3.W0()
            if (r2 == 0) goto L_0x006b
        L_0x0063:
            com.tplink.design.topbar.TPTopBar r1 = r3.W0()
            int r1 = r1.getMeasuredHeight()
        L_0x006b:
            nk.b.B(r4, r0, r1)
        L_0x006e:
            gk.jo r4 = r3.X
            com.tplink.design.text.TPTextField r4 = r4.f83018c
            r3.W2(r4)
        L_0x0075:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceOwnershipTransferFragment.V2(java.lang.Integer):void");
    }

    private void W2(View view) {
        InputMethodManager inputMethodManager;
        if (getActivity() != null && (inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method")) != null && view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    private void X2() {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.change_network_owner_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        k2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        g2(Integer.valueOf(R.string.talkback_close));
        s2(Boolean.TRUE);
        w2(new s3(this));
        m2(new t3(this));
        S1(Integer.valueOf(R.layout.sheet_device_ownership_transfer));
    }

    private void Y2() {
        this.X.f83028m.setText(this.Y.j());
        this.X.f83025j.setEnabled(false);
        this.X.f83025j.setOnClickListener(new u3(this));
        ExtensionsKt.g(this.X.f83030o);
        this.X.f83030o.addTextChangedListener(new a());
        EditText editText = this.X.f83030o.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new v3(this));
        this.X.f83030o.getEditText().setOnEditorActionListener(new w3(this));
        this.X.f83018c.getEditText().setOnEditorActionListener(new x3(this));
        this.X.f83018c.setOnFocusChangeListener(new y3(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2() {
        this.X.f83019d.setVisibility(0);
        this.X.f83026k.setVisibility(8);
        this.X.f83025j.setDefaultText((CharSequence) getString(R.string.common_confirm));
        s2(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a3() {
        if (this.X.f83021f.getVisibility() == 0) {
            R2();
        }
        if (!this.X.f83025j.getInProgress()) {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b3(View view) {
        if (this.Z == null) {
            this.Z = new c();
        }
        if (!this.Z.b(d.b("com/tplink/tpm5/component/network/device/view/DeviceOwnershipTransferFragment", "lambda$initView$0", new Object[]{view}))) {
            com.tplink.libtputility.platform.a.m(getActivity());
            if (this.X.f83034s.getVisibility() == 0) {
                if (xd.b.l(this.X.f83030o.getText())) {
                    this.Y.i(this.X.f83030o.getText());
                    this.X.f83025j.setEnabled(true);
                    return;
                }
                this.X.f83030o.setError((CharSequence) getString(R.string.common_invalid_format));
                this.X.f83025j.setInProgress(false);
                this.X.f83025j.setEnabled(false);
            } else if (this.X.f83019d.getVisibility() == 0) {
                S2();
                this.X.f83025j.O();
                sk.c.k().u(a.b.f59274e, a.C0470a.A);
            } else if (this.X.f83026k.getVisibility() == 0) {
                this.Y.s(this.X.f83018c.getText().trim());
            } else {
                R2();
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c3(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (!z10) {
            if (xd.b.l(this.X.f83030o.getText())) {
                tPTextField = this.X.f83030o;
                str = null;
            } else {
                tPTextField = this.X.f83030o;
                str = getString(R.string.common_invalid_format);
            }
            tPTextField.setError((CharSequence) str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean d3(TextView textView, int i10, KeyEvent keyEvent) {
        if (5 != i10) {
            return false;
        }
        W2(this.X.f83030o);
        if (xd.b.l(this.X.f83030o.getText())) {
            this.Y.i(this.X.f83030o.getText());
            return false;
        }
        this.X.f83030o.setError((CharSequence) getString(R.string.common_invalid_format));
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean e3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        W2(this.X.f83018c);
        S2();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(View view, boolean z10) {
        String str;
        TPTextField tPTextField;
        if (z10) {
            h3(this.X.f83018c);
        }
        String trim = this.X.f83018c.getText().trim();
        if (z10 || xd.b.h(trim) || trim.isEmpty()) {
            tPTextField = this.X.f83018c;
            str = null;
        } else {
            tPTextField = this.X.f83018c;
            str = getString(R.string.account_signup_email_invalid);
        }
        tPTextField.setError((CharSequence) str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(DialogInterface dialogInterface, int i10) {
        this.Y.s((String) null);
    }

    private void h3(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    private void i3() {
        x2.b bVar = new x2.b(getContext());
        bVar.m(R.string.change_network_owner_remove).s(getString(R.string.common_cancel), (DialogInterface.OnClickListener) null).C(getString(R.string.iot_lights_device_not_compatible_continue_text), new p3(this));
        bVar.O();
    }

    private void j3() {
        this.Y.l().j(getViewLifecycleOwner(), new q3(this));
        this.Y.k().j(getViewLifecycleOwner(), new r3(this));
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        this.Y = (i3) new w0((a1) this, (w0.b) new i((Fragment) this)).a(i3.class);
        this.X = jo.a(view);
        Y2();
        j3();
    }

    public void onCreate(@Nullable Bundle bundle) {
        requireActivity().getWindow().addFlags(8192);
        super.onCreate(bundle);
        X2();
    }

    public void onDestroyView() {
        requireActivity().getWindow().clearFlags(8192);
        super.onDestroyView();
    }
}
