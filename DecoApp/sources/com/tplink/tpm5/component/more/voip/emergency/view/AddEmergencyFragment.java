package com.tplink.tpm5.component.more.voip.emergency.view;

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
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.EmergencyBean;
import gk.kt;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xi.h;

public class AddEmergencyFragment extends BaseMvvmModalSheet<kt> implements TextWatcher {

    /* renamed from: x2  reason: collision with root package name */
    private static final String f68743x2 = "position";
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private String f68744b2;

    /* renamed from: i2  reason: collision with root package name */
    private String f68745i2;

    /* renamed from: v2  reason: collision with root package name */
    private h f68746v2;

    /* renamed from: w2  reason: collision with root package name */
    private TPTopBar f68747w2;

    private boolean A3() {
        return !this.f68744b2.equals(((kt) this.Y).f83303b.getText().trim());
    }

    private boolean B3() {
        String trim = ((kt) this.Y).f83303b.getText().trim();
        return !trim.isEmpty() && !trim.matches("[0-9]{0,32}");
    }

    private boolean C3() {
        String trim = ((kt) this.Y).f83303b.getText().trim();
        return trim.isEmpty() || trim.matches("[0-9]{3,32}");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(View view, boolean z10) {
        if (!C3()) {
            h2(Boolean.FALSE);
            ((kt) this.Y).f83303b.setError((CharSequence) getString(R.string.voip_check_number_valid));
            return;
        }
        ((kt) this.Y).f83303b.setError((CharSequence) null);
        h2(Boolean.valueOf(A3()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean E3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        y3();
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0035, code lost:
        if (W0() != null) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x005e, code lost:
        if (W0() != null) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void F3(java.lang.Integer r5) {
        /*
            r4 = this;
            com.tplink.design.topbar.TPTopBar r0 = r4.f68747w2
            r1 = 1
            r2 = 0
            if (r5 != 0) goto L_0x0008
            r3 = r1
            goto L_0x0009
        L_0x0008:
            r3 = r2
        L_0x0009:
            r0.setEndOptionLoadingIndicatorVisible(r3)
            if (r5 == 0) goto L_0x0061
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x001c
            r4.dismiss()
            goto L_0x0061
        L_0x001c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x0043
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131953096(0x7f1305c8, float:1.9542653E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003f
        L_0x0037:
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            int r2 = r1.getMeasuredHeight()
        L_0x003f:
            nk.b.B(r5, r0, r2)
            goto L_0x0061
        L_0x0043:
            r0 = -4801(0xffffffffffffed3f, float:NaN)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L_0x0061
            android.app.Dialog r5 = r4.getDialog()
            r0 = 2131960693(0x7f132375, float:1.9558062E38)
            java.lang.String r0 = r4.getString(r0)
            com.tplink.design.topbar.TPTopBar r1 = r4.W0()
            if (r1 == 0) goto L_0x003f
            goto L_0x0037
        L_0x0061:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.emergency.view.AddEmergencyFragment.F3(java.lang.Integer):void");
    }

    public static AddEmergencyFragment G3(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f68743x2, i10);
        AddEmergencyFragment addEmergencyFragment = new AddEmergencyFragment();
        addEmergencyFragment.setArguments(bundle);
        return addEmergencyFragment;
    }

    private void H3() {
        this.f68746v2.k().j(getViewLifecycleOwner(), new b(this));
        this.f68746v2.l().j(getViewLifecycleOwner(), new c(this));
    }

    /* access modifiers changed from: private */
    public void I3(k<EmergencyBean> kVar) {
        EmergencyBean c10 = kVar != null ? kVar.c() : null;
        if (c10 != null) {
            String numberId = c10.getNumberList().get(this.V1).getNumberId();
            this.f68745i2 = numberId;
            D2(numberId);
            String number = c10.getNumberList().get(this.V1).getNumber();
            if (number == null) {
                number = "";
            }
            this.f68744b2 = number;
            ((kt) this.Y).f83303b.setText(number);
            EditText editText = ((kt) this.Y).f83303b.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(((kt) this.Y).f83303b.getText().length());
        }
    }

    /* access modifiers changed from: private */
    public void y3() {
        if (C3()) {
            this.f68746v2.w(this.f68745i2, ((kt) this.Y).f83303b.getText());
            return;
        }
        h2(Boolean.FALSE);
        ((kt) this.Y).f83303b.setError((CharSequence) getString(R.string.voip_check_number_valid));
    }

    private void z3() {
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.getWindow().setSoftInputMode(5);
        if (getArguments() != null) {
            this.V1 = getArguments().getInt(f68743x2);
        }
        ((kt) this.Y).f83303b.addTextChangedListener(this);
        ((kt) this.Y).f83303b.requestFocus();
        EditText editText = ((kt) this.Y).f83303b.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new d(this));
        if (((kt) this.Y).f83303b.getEditText() != null) {
            ((kt) this.Y).f83303b.getEditText().setSelection(((kt) this.Y).f83303b.getEditText().length());
        }
        b.A(requireActivity(), requireDialog(), ((kt) this.Y).f83303b.getEditText());
        EditText editText2 = ((kt) this.Y).f83303b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((kt) this.Y).f83303b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = ((kt) this.Y).f83303b.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new e(this));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f68747w2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@androidx.annotation.Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        S1(Integer.valueOf(R.layout.sheet_voip_add_emergency));
        m2(new a(this));
    }

    public void afterTextChanged(Editable editable) {
        if (B3()) {
            h2(Boolean.FALSE);
            ((kt) this.Y).f83303b.setError((CharSequence) getString(R.string.voip_check_number_valid));
            return;
        }
        ((kt) this.Y).f83303b.setError((CharSequence) null);
        h2(Boolean.valueOf(A3()));
    }

    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* access modifiers changed from: protected */
    public void q3(@androidx.annotation.Nullable Bundle bundle) {
        this.f68746v2 = (h) new w0((a1) requireActivity(), (w0.b) new i((Fragment) this)).a(h.class);
        z3();
        H3();
        this.f68746v2.m();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public kt G2(@NonNull View view, @androidx.annotation.Nullable Bundle bundle) {
        return kt.a(view);
    }
}
