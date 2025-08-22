package com.tplink.tpm5.component.more.location.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.location.viewmodel.e;
import gk.hs;

public class SaveLocationFragment extends BaseMvvmModalSheet<hs> {
    private hs V1;

    /* renamed from: b2  reason: collision with root package name */
    private e f63720b2;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            SaveLocationFragment.this.h2(Boolean.valueOf(!editable.toString().isEmpty()));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void w3() {
        this.f63720b2.z(this.V1.f82524c.getText());
        dismiss();
    }

    private void x3() {
        this.V1.f82524c.addTextChangedListener(new a());
        if (this.V1.f82524c.getEditText() != null) {
            this.V1.f82524c.getEditText().setImeOptions(6);
            this.V1.f82524c.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            this.V1.f82524c.getEditText().setOnEditorActionListener(new f(this));
            this.V1.f82524c.requestFocus();
            if (getDialog() != null) {
                com.tplink.libtputility.platform.a.u(requireActivity(), getDialog());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(TPModalBottomSheet tPModalBottomSheet) {
        w3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean z3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        w3();
        return false;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.placement_saved_this_location));
        o2(Integer.valueOf(R.string.common_save));
        h2(Boolean.FALSE);
        S1(Integer.valueOf(R.layout.sheet_save_location));
        V1(new e(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f63720b2 = (e) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(e.class);
        x3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: v3 */
    public hs G2(@NonNull View view, @Nullable Bundle bundle) {
        hs a10 = hs.a(view);
        this.V1 = a10;
        return a10;
    }
}
