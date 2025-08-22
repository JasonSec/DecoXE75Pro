package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

public class BottomSheetDialogFragment extends AppCompatDialogFragment {

    /* renamed from: a  reason: collision with root package name */
    private boolean f22935a;

    private class b extends BottomSheetBehavior.f {
        private b() {
        }

        public void b(@NonNull View view, float f10) {
        }

        public void c(@NonNull View view, int i10) {
            if (i10 == 5) {
                BottomSheetDialogFragment.this.p0();
            }
        }
    }

    public BottomSheetDialogFragment() {
    }

    @SuppressLint({"ValidFragment"})
    public BottomSheetDialogFragment(@LayoutRes int i10) {
        super(i10);
    }

    /* access modifiers changed from: private */
    public void p0() {
        if (this.f22935a) {
            super.dismissAllowingStateLoss();
        } else {
            super.dismiss();
        }
    }

    private void q0(@NonNull BottomSheetBehavior<?> bottomSheetBehavior, boolean z10) {
        this.f22935a = z10;
        if (bottomSheetBehavior.getState() == 5) {
            p0();
            return;
        }
        if (getDialog() instanceof a) {
            ((a) getDialog()).t();
        }
        bottomSheetBehavior.d0(new b());
        bottomSheetBehavior.b(5);
    }

    private boolean r0(boolean z10) {
        Dialog dialog = getDialog();
        if (!(dialog instanceof a)) {
            return false;
        }
        a aVar = (a) dialog;
        BottomSheetBehavior<FrameLayout> q10 = aVar.q();
        if (!q10.L0() || !aVar.r()) {
            return false;
        }
        q0(q10, z10);
        return true;
    }

    public void dismiss() {
        if (!r0(false)) {
            super.dismiss();
        }
    }

    public void dismissAllowingStateLoss() {
        if (!r0(true)) {
            super.dismissAllowingStateLoss();
        }
    }

    @NonNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        return new a(getContext(), getTheme());
    }
}
