package com.tplink.tpm5.component.more.internetbackup.view;

import android.app.Dialog;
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
import com.tplink.tpm5.component.more.internetbackup.repository.bo.HotspotBean;
import com.tplink.tpm5.component.more.internetbackup.viewmodel.k0;
import gk.ep;
import xd.b;

public class HotspotModifyFragment extends BaseMvvmModalSheet<ep> {
    /* access modifiers changed from: private */
    public k0 V1;

    class a implements TextWatcher {
        a() {
        }

        public void afterTextChanged(Editable editable) {
            if (b.i(((ep) HotspotModifyFragment.this.Y).f81705d.getText())) {
                HotspotModifyFragment.this.h2(Boolean.FALSE);
                return;
            }
            HotspotModifyFragment hotspotModifyFragment = HotspotModifyFragment.this;
            hotspotModifyFragment.h2(Boolean.valueOf(!((ep) hotspotModifyFragment.Y).f81705d.getText().equals(HotspotModifyFragment.this.V1.P().getPassword())));
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void B3() {
        ((ep) this.Y).f81707f.setContentText(this.V1.P().getSsid());
        ((ep) this.Y).f81709h.setVisibility(8);
        ((ep) this.Y).f81705d.setText(this.V1.P().getPassword());
        ((ep) this.Y).f81703b.setVisibility(8);
        ((ep) this.Y).f81705d.addTextChangedListener(new a());
        if (((ep) this.Y).f81705d.getEditText() != null) {
            ((ep) this.Y).f81705d.getEditText().setOnEditorActionListener(new t(this));
            ((ep) this.Y).f81705d.getEditText().requestFocus();
            nk.b.A(getActivity(), getDialog(), ((ep) this.Y).f81705d.getEditText());
        }
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.libtputility.platform.a.m(getActivity());
        k0 k0Var = this.V1;
        k0Var.W0(new HotspotBean(k0Var.P().getId(), this.V1.P().getSsid(), ((ep) this.Y).f81705d.getText()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean D3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        k0 k0Var = this.V1;
        k0Var.W0(new HotspotBean(k0Var.P().getId(), this.V1.P().getSsid(), ((ep) this.Y).f81705d.getText()));
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(Boolean bool) {
        if (bool == null) {
            F3(true);
            return;
        }
        int i10 = 0;
        F3(false);
        if (Boolean.TRUE.equals(bool)) {
            HotspotInternetTestFragment.W3(true, false).show(getParentFragmentManager(), HotspotInternetTestFragment.class.getSimpleName());
            dismiss();
            return;
        }
        Dialog dialog = getDialog();
        String string = getString(R.string.common_save_failed);
        if (W0() != null) {
            i10 = W0().getMeasuredHeight();
        }
        nk.b.B(dialog, string, i10);
    }

    private void F3(boolean z10) {
        if (W0() != null) {
            W0().setEndOptionLoadingIndicatorVisible(z10);
        }
        ((ep) this.Y).f81705d.setEnabled(!z10);
    }

    private void G3() {
        this.V1.e0().j(getViewLifecycleOwner(), new u(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public ep G2(@NonNull View view, @Nullable Bundle bundle) {
        return ep.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(R.layout.sheet_hotspot_detail));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        C2(Integer.valueOf(R.string.internet_backup_hotspot_enter_password));
        o2(Integer.valueOf(R.string.common_next));
        V1(new v(this));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (k0) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(k0.class);
        B3();
        G3();
    }
}
