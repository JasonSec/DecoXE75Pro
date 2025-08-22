package com.tplink.tpm5.component.more.voip.telephonydevice.view;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import cj.u;
import com.tplink.apps.extensions.resource.k;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.DectDeviceResult;
import gk.am;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class AddDectFragment extends TPModalBottomSheet {
    private am X;
    private u Y;

    /* access modifiers changed from: private */
    public /* synthetic */ void I2(k kVar) {
        DectDeviceResult dectDeviceResult = kVar != null ? (DectDeviceResult) kVar.c() : null;
        if (dectDeviceResult != null && dectDeviceResult.getPin() != null) {
            this.X.f80563c.setContentText(dectDeviceResult.getPin());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J2(Integer num) {
        int i10 = 0;
        if (num.equals(0)) {
            b.u(requireContext(), Integer.valueOf(R.string.common_succeeded), (CharSequence) null);
        } else if (num.equals(1)) {
            Dialog dialog = getDialog();
            String string = getString(R.string.voip_add_dect_failed);
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog, string, i10);
        } else if (num.equals(Integer.valueOf(s.a.f56537g1))) {
            String format = String.format(getString(R.string.advanced_port_forwarding_list_capacity_limited_tip), new Object[]{Integer.valueOf(this.Y.A())});
            Dialog dialog2 = getDialog();
            if (W0() != null) {
                i10 = W0().getMeasuredHeight();
            }
            nk.b.B(dialog2, format, i10);
        } else {
            return;
        }
        K2();
    }

    private void K2() {
        this.Y.p0();
    }

    private void L2() {
        this.Y.y().j(getViewLifecycleOwner(), new a(this));
        this.Y.w().j(getViewLifecycleOwner(), new b(this));
    }

    public void L1(@NotNull View view, @Nullable Bundle bundle) {
        super.L1(view, bundle);
        this.X = am.a(view);
        u uVar = (u) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(u.class);
        this.Y = uVar;
        uVar.o0();
        L2();
        this.Y.z();
    }

    public void dismiss() {
        this.Y.z();
        K2();
        super.dismiss();
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle bundle) {
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        U1(Boolean.FALSE);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        C2(Integer.valueOf(R.string.voip_add_dect));
        S1(Integer.valueOf(R.layout.sheet_add_dect));
        return super.onCreateDialog(bundle);
    }
}
