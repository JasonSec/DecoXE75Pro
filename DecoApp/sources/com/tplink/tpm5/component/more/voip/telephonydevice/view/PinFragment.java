package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.app.Dialog;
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
import cj.u;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import gk.er;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PinFragment extends BaseMvvmModalSheet<er> implements TextWatcher {
    private String V1;

    /* renamed from: b2  reason: collision with root package name */
    private u f69084b2;

    /* renamed from: i2  reason: collision with root package name */
    private TPTopBar f69085i2;

    private boolean A3() {
        String trim = ((er) this.Y).f81719c.getText().trim();
        return !trim.isEmpty() && !trim.matches("[0-9]{0,8}");
    }

    private boolean B3() {
        return ((er) this.Y).f81719c.getText().trim().matches("[0-9]{4,8}");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3() {
        if (y3()) {
            this.f69084b2.h0(((er) this.Y).f81719c.getText().trim());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view, boolean z10) {
        if (!z10) {
            y3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !y3()) {
            return false;
        }
        this.f69084b2.h0(((er) this.Y).f81719c.getText().trim());
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3(k kVar) {
        DectDeviceResult dectDeviceResult = kVar != null ? (DectDeviceResult) kVar.c() : null;
        if (dectDeviceResult != null && dectDeviceResult.getPin() != null) {
            this.V1 = dectDeviceResult.getPin();
            ((er) this.Y).f81719c.setText(dectDeviceResult.getPin());
            ((er) this.Y).f81719c.getEditText().setSelection(dectDeviceResult.getPin().length());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(Integer num) {
        if (num != null) {
            int i10 = 0;
            if (num.equals(0)) {
                this.f69085i2.setEndOptionLoadingIndicatorVisible(false);
                dismiss();
                return;
            } else if (num.equals(1)) {
                this.f69085i2.setEndOptionLoadingIndicatorVisible(false);
                Dialog dialog = getDialog();
                String string = getString(R.string.common_failed);
                if (W0() != null) {
                    i10 = W0().getMeasuredHeight();
                }
                b.B(dialog, string, i10);
                return;
            }
        }
        this.f69085i2.setEndOptionLoadingIndicatorVisible(true);
    }

    private void H3() {
        this.f69084b2.y().j(getViewLifecycleOwner(), new l(this));
        this.f69084b2.B().j(getViewLifecycleOwner(), new m(this));
    }

    private boolean y3() {
        Boolean valueOf;
        if (((er) this.Y).f81719c.getText().isEmpty()) {
            valueOf = Boolean.FALSE;
        } else if (!B3()) {
            h2(Boolean.FALSE);
            ((er) this.Y).f81719c.setError((CharSequence) getString(R.string.voip_check_pin_number));
            return false;
        } else {
            valueOf = Boolean.valueOf(!((er) this.Y).f81719c.getText().trim().equals(this.V1));
        }
        h2(valueOf);
        ((er) this.Y).f81719c.setError((CharSequence) null);
        return true;
    }

    private void z3() {
        EditText editText = ((er) this.Y).f81719c.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new i(this));
        ((er) this.Y).f81719c.addTextChangedListener(this);
        ((er) this.Y).f81719c.requestFocus();
        if (((er) this.Y).f81719c.getEditText() != null) {
            ((er) this.Y).f81719c.getEditText().setSelection(((er) this.Y).f81719c.getEditText().length());
        }
        b.A(requireActivity(), requireDialog(), ((er) this.Y).f81719c.getEditText());
        EditText editText2 = ((er) this.Y).f81719c.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((er) this.Y).f81719c.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = ((er) this.Y).f81719c.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new j(this));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f69085i2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_pin_title));
        o2(Integer.valueOf(R.string.common_save));
        S1(Integer.valueOf(R.layout.sheet_pin_number));
        h2(bool);
        m2(new k(this));
    }

    public void afterTextChanged(Editable editable) {
        Boolean valueOf;
        if (editable.toString().isEmpty()) {
            valueOf = Boolean.FALSE;
        } else if (A3()) {
            h2(Boolean.FALSE);
            ((er) this.Y).f81719c.setError((CharSequence) getString(R.string.voip_check_pin_number));
            return;
        } else {
            valueOf = Boolean.valueOf(!editable.toString().trim().equals(this.V1));
        }
        h2(valueOf);
        ((er) this.Y).f81719c.setError((CharSequence) null);
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f69084b2 = (u) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(u.class);
        z3();
        H3();
        this.f69084b2.z();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public er G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return er.a(view);
    }
}
