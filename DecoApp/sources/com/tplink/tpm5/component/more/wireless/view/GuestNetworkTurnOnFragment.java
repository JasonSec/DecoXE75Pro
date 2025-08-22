package com.tplink.tpm5.component.more.wireless.view;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessInfoBean;
import com.tplink.tpm5.component.more.wireless.viewmodel.r1;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import com.tplink.tpm5.util.extensions.PwdLUDSScoreUtil;
import gk.cp;
import java.util.Objects;

public class GuestNetworkTurnOnFragment extends TPModalBottomSheet {
    /* access modifiers changed from: private */
    public cp X = null;
    /* access modifiers changed from: private */
    public r1 Y = null;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            GuestNetworkTurnOnFragment.this.X.f81112d.setError((CharSequence) null);
            GuestNetworkTurnOnFragment.this.V2(false, "");
            GuestNetworkTurnOnFragment guestNetworkTurnOnFragment = GuestNetworkTurnOnFragment.this;
            guestNetworkTurnOnFragment.h2(Boolean.valueOf((!guestNetworkTurnOnFragment.Y.a0() && editable.length() != 0) || GuestNetworkTurnOnFragment.this.Y.a0()));
            GuestNetworkTurnOnFragment.this.R2();
            String obj = editable.toString();
            if (obj.length() < (GuestNetworkTurnOnFragment.this.Y.c0() ? 12 : 8)) {
                GuestNetworkTurnOnFragment.this.b3(false);
                return;
            }
            PwdLUDSScoreUtil.Level r10 = PwdLUDSScoreUtil.r(obj);
            GuestNetworkTurnOnFragment.this.X.f81112d.setPasswordIndicator(GuestNetworkTurnOnFragment.this.getString(PwdLUDSScoreUtil.s(r10)), r10.getMinValue());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* access modifiers changed from: private */
    public void R2() {
        Pair<String, String> T2 = T2();
        h2(Boolean.valueOf(this.Y.h((String) T2.first, false, (String) T2.second)));
    }

    private void S2() {
        EditText editText = this.X.f81112d.getEditText();
        Objects.requireNonNull(editText);
        ExtensionsKt.z(this, editText);
        this.X.f81112d.getEditText().clearFocus();
        Pair<String, String> T2 = T2();
        if (!this.Y.h((String) T2.first, true, (String) T2.second)) {
            h2(Boolean.FALSE);
            this.X.f81112d.p0();
            return;
        }
        this.Y.O2((String) T2.first, (String) T2.second);
    }

    private Pair<String, String> T2() {
        String text = this.X.f81112d.getText();
        String str = null;
        if (this.Y.q0()) {
            String o12 = this.Y.o1();
            if (text.length() == 0) {
                if (!this.Y.H()) {
                    o12 = "none";
                }
                text = null;
            }
            str = o12;
        }
        return new Pair<>(text, str);
    }

    /* access modifiers changed from: private */
    public void U2(Integer num) {
        int i10;
        String str;
        if (num == null) {
            b.n(requireContext(), Integer.valueOf(R.string.common_waiting), (CharSequence) null);
            return;
        }
        b.d();
        int intValue = num.intValue();
        if (intValue != -3503) {
            int i11 = 0;
            if (intValue == -8) {
                Pair<String, String> T2 = T2();
                r1 r1Var = this.Y;
                str = getString(R.string.please_enter_from_to_characters, Integer.valueOf(this.Y.Z() ? this.Y.w() : 8), Integer.valueOf(r1Var.B(r1Var.s0((String) T2.second), (String) T2.first)));
                V2(true, str);
            } else if (intValue == 0) {
                this.Y.K2();
                dismiss();
                return;
            } else if (intValue == -16) {
                this.X.f81112d.setHelperText(getString(R.string.wireless_password_start_end_with_space_tip));
                b3(false);
                return;
            } else if (intValue == -15) {
                V2(false, "");
                return;
            } else if (intValue == -5) {
                i10 = R.string.wireless_psw_invalid;
            } else if (intValue != -4) {
                Dialog dialog = getDialog();
                String string = getString(R.string.wireless_failed_to_set_wireless);
                if (W0() != null) {
                    i11 = W0().getMeasuredHeight();
                }
                nk.b.B(dialog, string, i11);
                return;
            } else {
                a3();
                return;
            }
        } else {
            i10 = this.Y.H() ? R.string.wireless_password_brazil_error_tip : R.string.wireless_password_isp_error_tip;
        }
        str = getString(i10);
        V2(true, str);
    }

    /* access modifiers changed from: private */
    public void V2(boolean z10, String str) {
        boolean z11;
        if (z10) {
            this.X.f81112d.setError((CharSequence) str);
        } else {
            this.X.f81112d.setError((CharSequence) null);
        }
        int length = this.X.f81112d.getText().length();
        if (!this.Y.Z() && !z10) {
            if (length >= (this.Y.c0() ? 12 : 8)) {
                z11 = true;
                b3(z11);
            }
        }
        z11 = false;
        b3(z11);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W2(View view, boolean z10) {
        if (!z10) {
            R2();
        }
        if (this.Y.H()) {
            this.X.f81112d.z0(z10);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean X2(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        S2();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y2(TPModalBottomSheet tPModalBottomSheet) {
        S2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z2(WirelessInfoBean wirelessInfoBean) {
        if (wirelessInfoBean != null && wirelessInfoBean.getAnyWirelessGuest() != null && this.Y.Q1() && this.X.f81112d.getEditText() != null) {
            this.X.f81112d.setText(wirelessInfoBean.getAnyWirelessGuest().getPassword());
            this.X.f81112d.getEditText().setSelection(this.X.f81112d.getText().length());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0028, code lost:
        if (r5.Y.c0() != false) goto L_0x003f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a3() {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.Y
            boolean r0 = r0.Z()
            r1 = 2131961247(0x7f13259f, float:1.9559186E38)
            r2 = 1
            if (r0 == 0) goto L_0x002b
            java.lang.Object[] r0 = new java.lang.Object[r2]
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r3 = r5.Y
            int r3 = r3.w()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4 = 0
            r0[r4] = r3
            r3 = 2131961246(0x7f13259e, float:1.9559183E38)
            java.lang.String r0 = r5.getString(r3, r0)
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r3 = r5.Y
            boolean r3 = r3.c0()
            if (r3 == 0) goto L_0x003b
            goto L_0x003f
        L_0x002b:
            com.tplink.tpm5.component.more.wireless.viewmodel.r1 r0 = r5.Y
            boolean r0 = r0.c0()
            if (r0 == 0) goto L_0x003b
            r0 = 2131961245(0x7f13259d, float:1.9559181E38)
            java.lang.String r0 = r5.getString(r0)
            goto L_0x003f
        L_0x003b:
            java.lang.String r0 = r5.getString(r1)
        L_0x003f:
            r5.V2(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.view.GuestNetworkTurnOnFragment.a3():void");
    }

    /* access modifiers changed from: private */
    public void b3(boolean z10) {
        if (!this.Y.H()) {
            this.X.f81112d.y0(z10);
        }
    }

    private void c3() {
        this.Y.D().j(getViewLifecycleOwner(), new n4(this));
        this.Y.z().j(getViewLifecycleOwner(), new o4(this));
        b3(!this.Y.Z() && this.X.f81112d.getText().length() >= 8);
    }

    public void L1(@NonNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = cp.a(view);
        r1 r1Var = (r1) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(r1.class);
        this.Y = r1Var;
        if (!r1Var.a0()) {
            this.X.f81111c.setVisibility(8);
            h2(Boolean.valueOf(this.X.f81112d.getText().length() != 0));
        } else {
            this.X.f81111c.setVisibility(0);
            this.X.f81111c.setText(this.Y.H() ? R.string.wireless_password_biazil_warning : this.Y.P1() ? R.string.wireless_guest_password_isp_first_set_tips : R.string.wireless_guest_password_first_set_tips);
        }
        a aVar = new a();
        nk.b.A(requireActivity(), requireDialog(), this.X.f81112d.getEditText());
        this.X.f81112d.V(aVar);
        this.X.f81112d.T(new l4(this));
        if (this.X.f81112d.getEditText() != null) {
            this.X.f81112d.getEditText().setImeOptions(6);
            this.X.f81112d.getEditText().setImeActionLabel(getString(R.string.common_done), 6);
            this.X.f81112d.getEditText().setOnEditorActionListener(new m4(this));
        }
        if (this.Y.H()) {
            this.X.f81112d.setPasswordTextIndicator(getString(R.string.common_password_tip, 8), getString(R.string.common_password_uppercase_letter), getString(R.string.common_password_lowercase_letter), getString(R.string.common_password_number), (String) null);
            this.X.f81112d.z0(true);
        }
        c3();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        D2(getString(R.string.wireless_guest_network) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + getString(R.string.common_password));
        S1(Integer.valueOf(R.layout.sheet_guest_network_turn_on));
        V1(new p4(this));
    }
}
