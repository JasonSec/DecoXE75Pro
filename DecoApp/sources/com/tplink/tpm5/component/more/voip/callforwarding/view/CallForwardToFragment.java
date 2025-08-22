package com.tplink.tpm5.component.more.voip.callforwarding.view;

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
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import gk.yq;
import java.util.Objects;

public class CallForwardToFragment extends BaseMvvmModalSheet<yq> {

    /* renamed from: b2  reason: collision with root package name */
    private static final String f68624b2 = "value";

    /* renamed from: i2  reason: collision with root package name */
    private static final String f68625i2 = "title";
    private b V1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(((yq) CallForwardToFragment.this.Y).f86748b.getText().trim())) {
                ((yq) CallForwardToFragment.this.Y).f86748b.setError((CharSequence) null);
                CallForwardToFragment.this.h2(Boolean.TRUE);
            } else if (CallForwardToFragment.this.H3()) {
                ((yq) CallForwardToFragment.this.Y).f86748b.setError((CharSequence) CallForwardToFragment.this.getString(R.string.voip_check_number_valid));
                CallForwardToFragment.this.h2(Boolean.FALSE);
            } else {
                ((yq) CallForwardToFragment.this.Y).f86748b.setError((CharSequence) null);
                CallForwardToFragment.this.h2(Boolean.TRUE);
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface b {
        void a(String str);
    }

    private void E3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(f68624b2);
            String string2 = arguments.getString("title");
            D2(string2);
            if (string != null) {
                ((yq) this.Y).f86748b.setText(string);
            }
            ((yq) this.Y).f86748b.setHint((CharSequence) string2);
            ((yq) this.Y).f86748b.setInputType(3);
            EditText editText = ((yq) this.Y).f86748b.getEditText();
            Objects.requireNonNull(editText);
            editText.setSelection(((yq) this.Y).f86748b.getText().length());
        }
    }

    private void F3() {
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.getWindow().setSoftInputMode(5);
        ((yq) this.Y).f86748b.addTextChangedListener(new a());
        EditText editText = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText);
        editText.setOnFocusChangeListener(new b(this));
        if (((yq) this.Y).f86748b.getEditText() != null) {
            ((yq) this.Y).f86748b.getEditText().setSelection(((yq) this.Y).f86748b.getEditText().length());
        }
        EditText editText2 = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText2);
        editText2.setImeOptions(6);
        EditText editText3 = ((yq) this.Y).f86748b.getEditText();
        Objects.requireNonNull(editText3);
        editText3.setOnEditorActionListener(new c(this));
    }

    private boolean G3() {
        String trim = ((yq) this.Y).f86748b.getText().trim();
        return trim.isEmpty() || !trim.matches("[0-9]{3,32}");
    }

    /* access modifiers changed from: private */
    public boolean H3() {
        String trim = ((yq) this.Y).f86748b.getText().trim();
        return !trim.isEmpty() && !trim.matches("[0-9]{0,32}");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3() {
        if (this.V1 != null && !G3()) {
            this.V1.a(((yq) this.Y).f86748b.getText().trim());
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(View view, boolean z10) {
        Boolean bool;
        if (!z10) {
            if (G3()) {
                ((yq) this.Y).f86748b.setError((CharSequence) getString(R.string.voip_check_number_valid));
                bool = Boolean.FALSE;
            } else {
                ((yq) this.Y).f86748b.setError((CharSequence) null);
                bool = Boolean.TRUE;
            }
            h2(bool);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean K3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        if (this.V1 != null && !G3()) {
            this.V1.a(((yq) this.Y).f86748b.getText().trim());
            dismiss();
            return false;
        } else if (!G3()) {
            return false;
        } else {
            ((yq) this.Y).f86748b.setError((CharSequence) getString(R.string.voip_check_number_valid));
            h2(Boolean.FALSE);
            return false;
        }
    }

    public static CallForwardToFragment L3(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(f68624b2, str);
        bundle.putString("title", str2);
        CallForwardToFragment callForwardToFragment = new CallForwardToFragment();
        callForwardToFragment.setArguments(bundle);
        return callForwardToFragment;
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: D3 */
    public yq G2(@NonNull View view, @Nullable Bundle bundle) {
        return yq.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.call_blocking_specific_number));
        S1(Integer.valueOf(R.layout.sheet_number_input));
        h2(bool);
        w2(new a(this));
    }

    public void M3(b bVar) {
        this.V1 = bVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (this.V1 != null && !G3()) {
            this.V1.a(((yq) this.Y).f86748b.getText().trim());
        }
        return super.m();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        F3();
        E3();
    }
}
