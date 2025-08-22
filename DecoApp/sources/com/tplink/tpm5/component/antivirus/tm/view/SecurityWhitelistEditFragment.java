package com.tplink.tpm5.component.antivirus.tm.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.antivirus.tm.viewmodel.p0;
import com.tplink.tpm5.component.core.i;
import gk.qd;
import nk.b;

public class SecurityWhitelistEditFragment extends BaseMvvmModalSheet<qd> {
    private p0 V1 = null;

    class a implements TextWatcher {
        a() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void b(Editable editable) {
            SecurityWhitelistEditFragment.this.h2(Boolean.valueOf(editable != null && !editable.toString().isEmpty()));
            ((qd) SecurityWhitelistEditFragment.this.Y).f84732b.setError((CharSequence) null);
        }

        public void afterTextChanged(Editable editable) {
            ((qd) SecurityWhitelistEditFragment.this.Y).f84732b.postDelayed(new r0(this, editable), 100);
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    private void A3() {
        ((qd) this.Y).f84732b.addTextChangedListener(new a());
        b.A(requireActivity(), requireDialog(), ((qd) this.Y).f84732b.getEditText());
        if (((qd) this.Y).f84732b.getEditText() != null) {
            ((qd) this.Y).f84732b.getEditText().setImeOptions(6);
            ((qd) this.Y).f84732b.getEditText().setImeActionLabel(getString(R.string.common_save), 6);
            ((qd) this.Y).f84732b.getEditText().setOnEditorActionListener(new n0(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean B3(TextView textView, int i10, KeyEvent keyEvent) {
        if (6 != i10) {
            return false;
        }
        z3();
        return false;
    }

    private void C3() {
        if (getContext() != null) {
            new x2.b(getContext()).m(R.string.security_allow_list_conflict_with_parent_control_tip).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
        }
    }

    /* access modifiers changed from: private */
    public void D3(Integer num) {
        if (getContext() != null) {
            if (num == null) {
                com.tplink.design.dialog.b.o(getContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
                return;
            }
            com.tplink.design.dialog.b.d();
            int intValue = num.intValue();
            if (intValue != 0) {
                int i10 = 0;
                switch (intValue) {
                    case s.a.K0:
                        C3();
                        return;
                    case s.a.J0:
                        b.D(getString(R.string.security_allow_list_item_exists_tip), ((qd) this.Y).getRoot().getRootView());
                        ((qd) this.Y).f84732b.setError((CharSequence) getString(R.string.security_allow_list_item_exists_tip));
                        return;
                    case s.a.I0:
                        b.D(getString(R.string.security_whitelist_up_to_max_tip, Integer.valueOf(this.V1.j())), ((qd) this.Y).getRoot().getRootView());
                        return;
                    default:
                        Dialog dialog = getDialog();
                        String string = getString(R.string.common_failed);
                        if (W0() != null) {
                            i10 = W0().getMeasuredHeight();
                        }
                        b.B(dialog, string, i10);
                        return;
                }
            } else {
                dismiss();
            }
        }
    }

    private void E3() {
        this.V1.k().j(this, new q0(this));
    }

    /* access modifiers changed from: private */
    public void z3() {
        String text = ((qd) this.Y).f84732b.getText();
        if (text.startsWith("http://")) {
            text = text.replaceFirst("http://", "");
        }
        if (text.startsWith("https://")) {
            text = text.replaceFirst("https://", "");
        }
        if (TextUtils.isEmpty(text) || !vd.b.g(text)) {
            ((qd) this.Y).f84732b.setError((CharSequence) getString(R.string.common_invalid_format));
            h2(Boolean.FALSE);
            ((qd) this.Y).f84732b.requestAccessibilityFocus();
            return;
        }
        this.V1.g(((qd) this.Y).f84732b.getText());
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.security_whitelist_add_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_save));
        w2(new o0(this));
        m2(new p0(this));
        S1(Integer.valueOf(R.layout.fragment_security_whitelist_edit));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (p0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(p0.class);
        A3();
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public qd G2(@NonNull View view, @Nullable Bundle bundle) {
        return qd.a(view);
    }
}
