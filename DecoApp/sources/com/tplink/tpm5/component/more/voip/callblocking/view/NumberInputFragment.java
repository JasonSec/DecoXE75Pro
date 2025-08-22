package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.app.Dialog;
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
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.text.TPTextField;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingType;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams;
import gk.yq;
import java.util.Objects;
import nk.b;
import org.jetbrains.annotations.NotNull;
import qi.j;

public class NumberInputFragment extends BaseMvvmModalSheet<yq> {

    /* renamed from: v2  reason: collision with root package name */
    private static final String f68556v2 = "value";
    private j V1;

    /* renamed from: b2  reason: collision with root package name */
    private TPTopBar f68557b2;
    /* access modifiers changed from: private */

    /* renamed from: i2  reason: collision with root package name */
    public NumberParams f68558i2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            TPTextField tPTextField;
            String str;
            int i10;
            NumberInputFragment numberInputFragment;
            if (!NumberInputFragment.this.L3() || TextUtils.isEmpty(((yq) NumberInputFragment.this.Y).f86748b.getText().trim())) {
                tPTextField = ((yq) NumberInputFragment.this.Y).f86748b;
                str = null;
            } else {
                if (OutgoingType.SPECIFY_PREF.equals(NumberInputFragment.this.f68558i2.getOutgoingType())) {
                    tPTextField = ((yq) NumberInputFragment.this.Y).f86748b;
                    numberInputFragment = NumberInputFragment.this;
                    i10 = R.string.voip_check_specific_prefix_valid;
                } else {
                    tPTextField = ((yq) NumberInputFragment.this.Y).f86748b;
                    numberInputFragment = NumberInputFragment.this;
                    i10 = R.string.voip_check_specific_number_valid;
                }
                str = numberInputFragment.getString(i10);
            }
            tPTextField.setError((CharSequence) str);
            NumberInputFragment.this.G3();
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private boolean F3() {
        int i10;
        TPTextField tPTextField;
        if (TextUtils.isEmpty(((yq) this.Y).f86748b.getText().trim()) || !K3()) {
            ((yq) this.Y).f86748b.setError((CharSequence) null);
            return true;
        }
        if (OutgoingType.SPECIFY_PREF.equals(this.f68558i2.getOutgoingType())) {
            tPTextField = ((yq) this.Y).f86748b;
            i10 = R.string.voip_check_specific_prefix_valid;
        } else {
            tPTextField = ((yq) this.Y).f86748b;
            i10 = R.string.voip_check_specific_number_valid;
        }
        tPTextField.setError((CharSequence) getString(i10));
        h2(Boolean.FALSE);
        return false;
    }

    /* access modifiers changed from: private */
    public void G3() {
        h2(Boolean.valueOf(!TextUtils.isEmpty(((yq) this.Y).f86748b.getText().trim()) && (this.f68558i2.getNumber() == null || !this.f68558i2.getNumber().equals(((yq) this.Y).f86748b.getText().trim())) && TextUtils.isEmpty(((yq) this.Y).f86748b.getError())));
    }

    /* access modifiers changed from: private */
    public void H3() {
        if (F3()) {
            this.f68558i2.setNumber(((yq) this.Y).f86748b.getText().trim());
            if (this.f68558i2.getId() == null) {
                this.V1.i(this.f68558i2);
            } else {
                this.V1.r(this.f68558i2);
            }
        }
    }

    private void I3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            NumberParams numberParams = (NumberParams) arguments.getSerializable(f68556v2);
            this.f68558i2 = numberParams;
            if (numberParams != null) {
                T3();
            }
            ((yq) this.Y).f86748b.setInputType(3);
            EditText editText = ((yq) this.Y).f86748b.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(((yq) this.Y).f86748b.getText().length());
        }
    }

    private void J3() {
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.getWindow().setSoftInputMode(5);
        ((yq) this.Y).f86748b.addTextChangedListener(new a());
        EditText editText = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new q(this));
        if (((yq) this.Y).f86748b.getEditText() != null) {
            ((yq) this.Y).f86748b.getEditText().setSelection(((yq) this.Y).f86748b.getEditText().length());
        }
        b.A(requireActivity(), requireDialog(), ((yq) this.Y).f86748b.getEditText());
        EditText editText2 = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setImeActionLabel(getString(R.string.common_save), 6);
        EditText editText4 = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText4);
        editText4.setOnEditorActionListener(new r(this));
    }

    private boolean K3() {
        String trim = ((yq) this.Y).f86748b.getText().trim();
        return OutgoingType.SPECIFY_PREF.equals(this.f68558i2.getOutgoingType()) ? !trim.matches("[0-9]{1,16}") : !trim.matches("[0-9]{3,16}");
    }

    /* access modifiers changed from: private */
    public boolean L3() {
        String trim = ((yq) this.Y).f86748b.getText().trim();
        return !trim.isEmpty() && !trim.matches("[0-9]{0,16}");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view, boolean z10) {
        if (!z10) {
            F3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean N3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        H3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(Integer num) {
        R3(num, Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(Integer num) {
        R3(num, Boolean.TRUE);
    }

    public static NumberInputFragment Q3(NumberParams numberParams) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(f68556v2, numberParams);
        NumberInputFragment numberInputFragment = new NumberInputFragment();
        numberInputFragment.setArguments(bundle);
        return numberInputFragment;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:10:0x003b, code lost:
        r1 = W0().getMeasuredHeight();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x005e, code lost:
        if (W0() != null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006d, code lost:
        if (W0() != null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0027, code lost:
        if (W0() != null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0039, code lost:
        if (W0() != null) goto L_0x003b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void R3(java.lang.Integer r3, java.lang.Boolean r4) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0009
            com.tplink.design.topbar.TPTopBar r3 = r2.f68557b2
            r4 = 1
            r3.setEndOptionLoadingIndicatorVisible(r4)
            goto L_0x0073
        L_0x0009:
            com.tplink.design.topbar.TPTopBar r0 = r2.f68557b2
            r1 = 0
            r0.setEndOptionLoadingIndicatorVisible(r1)
            int r3 = r3.intValue()
            if (r3 == 0) goto L_0x0070
            r0 = 2131953247(0x7f13065f, float:1.954296E38)
            switch(r3) {
                case -4854: goto L_0x0047;
                case -4853: goto L_0x002a;
                case -4852: goto L_0x002a;
                case -4851: goto L_0x002a;
                default: goto L_0x001b;
            }
        L_0x001b:
            android.app.Dialog r3 = r2.getDialog()
            java.lang.String r4 = r2.getString(r0)
            com.tplink.design.topbar.TPTopBar r0 = r2.W0()
            if (r0 == 0) goto L_0x0043
            goto L_0x003b
        L_0x002a:
            android.app.Dialog r3 = r2.getDialog()
            r4 = 2131960671(0x7f13235f, float:1.9558017E38)
            java.lang.String r4 = r2.getString(r4)
            com.tplink.design.topbar.TPTopBar r0 = r2.W0()
            if (r0 == 0) goto L_0x0043
        L_0x003b:
            com.tplink.design.topbar.TPTopBar r0 = r2.W0()
            int r1 = r0.getMeasuredHeight()
        L_0x0043:
            nk.b.B(r3, r4, r1)
            goto L_0x0073
        L_0x0047:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r3 = r3.equals(r4)
            if (r3 == 0) goto L_0x0061
            android.app.Dialog r3 = r2.getDialog()
            r4 = 2131952422(0x7f130326, float:1.9541286E38)
            java.lang.String r4 = r2.getString(r4)
            com.tplink.design.topbar.TPTopBar r0 = r2.W0()
            if (r0 == 0) goto L_0x0043
            goto L_0x003b
        L_0x0061:
            android.app.Dialog r3 = r2.getDialog()
            java.lang.String r4 = r2.getString(r0)
            com.tplink.design.topbar.TPTopBar r0 = r2.W0()
            if (r0 == 0) goto L_0x0043
            goto L_0x003b
        L_0x0070:
            r2.dismiss()
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.callblocking.view.NumberInputFragment.R3(java.lang.Integer, java.lang.Boolean):void");
    }

    private void S3() {
        this.V1.k().j(getViewLifecycleOwner(), new s(this));
        this.V1.j().j(getViewLifecycleOwner(), new t(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0024, code lost:
        if (com.tplink.tpm5.component.more.voip.scaffold.repository.bo.OutgoingType.SPECIFY_NUMBER.equals(r4.f68558i2.getIncomingType()) != false) goto L_0x0033;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void T3() {
        /*
            r4 = this;
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams r0 = r4.f68558i2
            java.lang.String r0 = r0.getType()
            java.lang.String r1 = "incoming"
            boolean r0 = r1.equals(r0)
            r1 = 2131952426(0x7f13032a, float:1.9541294E38)
            r2 = 2131952420(0x7f130324, float:1.9541282E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r3 = "specify_number"
            if (r0 == 0) goto L_0x0027
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams r0 = r4.f68558i2
            java.lang.String r0 = r0.getIncomingType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x0053
            goto L_0x0033
        L_0x0027:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams r0 = r4.f68558i2
            java.lang.String r0 = r0.getOutgoingType()
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L_0x003d
        L_0x0033:
            r4.C2(r2)
            T r0 = r4.Y
            gk.yq r0 = (gk.yq) r0
            com.tplink.design.text.TPTextField r0 = r0.f86748b
            goto L_0x0050
        L_0x003d:
            r0 = 2131952419(0x7f130323, float:1.954128E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4.C2(r0)
            T r0 = r4.Y
            gk.yq r0 = (gk.yq) r0
            com.tplink.design.text.TPTextField r0 = r0.f86748b
            r1 = 2131952423(0x7f130327, float:1.9541288E38)
        L_0x0050:
            r0.setHint((int) r1)
        L_0x0053:
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams r0 = r4.f68558i2
            java.lang.String r0 = r0.getNumber()
            if (r0 == 0) goto L_0x006a
            T r0 = r4.Y
            gk.yq r0 = (gk.yq) r0
            com.tplink.design.text.TPTextField r0 = r0.f86748b
            com.tplink.tpm5.component.more.voip.scaffold.repository.bo.params.NumberParams r1 = r4.f68558i2
            java.lang.String r1 = r1.getNumber()
            r0.setText(r1)
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.voip.callblocking.view.NumberInputFragment.T3():void");
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: E3 */
    public yq G2(@NonNull View view, @Nullable Bundle bundle) {
        return yq.a(view);
    }

    public void L1(@NotNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.f68557b2 = (TPTopBar) view.getRootView().findViewById(R.id.bottom_sheet_topbar);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        h2(bool);
        m2(new u(this));
        S1(Integer.valueOf(R.layout.sheet_number_input));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (j) new w0((a1) this, (w0.b) new i((Fragment) this)).a(j.class);
        I3();
        J3();
        S3();
    }
}
