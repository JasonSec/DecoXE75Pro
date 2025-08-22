package com.tplink.tpm5.component.more.firmware.view;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.more.firmware.viewmodel.i;
import gk.zo;
import nk.b;
import org.jetbrains.annotations.NotNull;
import sk.c;

public class FirmwareAutoUpgradeContainerFragment extends BaseMvvmModalSheet<zo> {
    private i V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f62910b2 = 0;

    class a extends FragmentStateAdapter {
        a(Fragment fragment) {
            super(fragment);
        }

        @NotNull
        @NonNull
        public Fragment g(int i10) {
            return i10 != 1 ? new FirmwareAutoUpgradeFragment() : new SwitchApFragment();
        }

        public int getItemCount() {
            return 2;
        }
    }

    private void A3() {
        z3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(TPModalBottomSheet tPModalBottomSheet) {
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        x3();
        c.k().u(a.b.U0, a.C0470a.W4);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(Boolean bool) {
        x3();
        if (bool != null && !bool.booleanValue()) {
            b.B(getDialog(), getString(R.string.common_save_failed), W0() == null ? 0 : W0().getMeasuredHeight());
        }
    }

    private void E3() {
        this.V1.k().j(getViewLifecycleOwner(), new l(this));
        this.V1.m().j(getViewLifecycleOwner(), new m(this));
    }

    private void x3() {
        if (this.V1.p()) {
            this.f62910b2 = 1;
            u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
            n2("");
            ((zo) this.Y).f86942b.setCurrentItem(this.f62910b2);
            return;
        }
        dismiss();
    }

    /* access modifiers changed from: private */
    public void y3(Boolean bool) {
        if (bool != null) {
            if (Boolean.FALSE.equals(bool)) {
                b.B(getDialog(), getString(R.string.common_save_failed), W0() == null ? 0 : W0().getMeasuredHeight());
            } else {
                dismiss();
            }
        }
    }

    private void z3() {
        ((zo) this.Y).f86942b.setAdapter(new a(this));
        ((zo) this.Y).f86942b.setOffscreenPageLimit(2);
        ((zo) this.Y).f86942b.setCurrentItem(this.f62910b2);
        ((zo) this.Y).f86942b.setUserInputEnabled(false);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        o2(Integer.valueOf(R.string.common_skip));
        S1(Integer.valueOf(R.layout.sheet_firmware_auto_upgrade_container));
        b2(new j(this));
        V1(new k(this));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (this.f62910b2 == 1 && this.V1.p()) {
            this.V1.z();
        }
        return super.m();
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (i) new w0((a1) this, (w0.b) new com.tplink.tpm5.component.core.i((Fragment) this)).a(i.class);
        E3();
        A3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public zo G2(@NonNull View view, @Nullable Bundle bundle) {
        return zo.a(view);
    }
}
