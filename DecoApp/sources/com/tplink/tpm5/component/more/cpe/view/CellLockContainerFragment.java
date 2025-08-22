package com.tplink.tpm5.component.more.cpe.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.more.cpe.viewmodel.r;
import gk.ym;
import java.util.Objects;
import x2.b;

public class CellLockContainerFragment extends BaseMvvmModalSheet<ym> {
    private static final String O2 = "bandSelectFragment";
    private static final String V2 = "scsSelectFragment";

    /* renamed from: y2  reason: collision with root package name */
    private static final String f62053y2 = "inputFragment";
    private CellLockListFragment V1 = z3(true);

    /* renamed from: b2  reason: collision with root package name */
    private CellLockListFragment f62054b2 = z3(false);

    /* renamed from: i2  reason: collision with root package name */
    private CellLockInputFragment f62055i2 = y3();

    /* renamed from: v2  reason: collision with root package name */
    private r f62056v2;

    /* renamed from: w2  reason: collision with root package name */
    private Boolean f62057w2 = null;

    /* renamed from: x2  reason: collision with root package name */
    private a f62058x2;

    public interface a {
        void a();

        void b();
    }

    private void A3() {
        M3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B3(TPModalBottomSheet tPModalBottomSheet) {
        m();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3(TPModalBottomSheet tPModalBottomSheet) {
        A3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(DialogInterface dialogInterface, int i10) {
        this.f62057w2 = Boolean.FALSE;
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E3(Boolean bool) {
        if (bool.booleanValue()) {
            A3();
        }
    }

    private void K3() {
        new b(requireContext(), 2132017987).B(R.string.cell_lock_leave_anyway, new i0(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).m(R.string.cell_lock_wont_turn_tip_nr).O();
    }

    private void L3(Fragment fragment, String str) {
        if (fragment != null && !fragment.isAdded() && !Objects.nonNull(getChildFragmentManager().s0(str))) {
            getChildFragmentManager().u().D(R.id.cell_lock_sheet_container_layout, fragment, str).o((String) null).q();
        }
    }

    private void M3() {
        String str;
        Fragment fragment;
        int B0 = getChildFragmentManager().B0();
        if (B0 == 0) {
            fragment = this.V1;
            str = O2;
        } else if (B0 == 1) {
            fragment = this.f62054b2;
            str = V2;
        } else if (B0 != 2) {
            this.f62057w2 = B0 != 3 ? Boolean.FALSE : Boolean.TRUE;
            dismiss();
            return;
        } else {
            fragment = this.f62055i2;
            str = f62053y2;
        }
        L3(fragment, str);
    }

    public void F3(a aVar) {
        this.f62058x2 = aVar;
    }

    public void G3(boolean z10) {
        h2(Boolean.valueOf(z10));
    }

    public void H3(int i10) {
        o2(Integer.valueOf(i10));
    }

    public void I3(int i10) {
        q2(Integer.valueOf(i10));
    }

    public void J3(int i10) {
        u2(Integer.valueOf(i10));
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        X1(true);
        D2(getString(R.string.cell_lock_title, getString(R.string.common_5g)));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        setCancelable(false);
        R1(false);
        a2(false);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        S1(Integer.valueOf(R.layout.sheet_cell_lock_container));
        h2(bool);
        b2(new f0(this));
        V1(new g0(this));
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        if (getChildFragmentManager().B0() > 1) {
            h2(Boolean.FALSE);
            getChildFragmentManager().v1();
        } else if (Boolean.TRUE.equals(a1())) {
            K3();
        } else {
            dismiss();
        }
        return true;
    }

    public void onDismiss(@NonNull DialogInterface dialogInterface) {
        if (this.f62058x2 != null) {
            if (Boolean.TRUE.equals(this.f62057w2)) {
                this.f62058x2.a();
            } else {
                this.f62058x2.b();
            }
        }
        super.onDismiss(dialogInterface);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        r rVar = (r) new w0((a1) requireActivity(), (w0.b) new i(requireActivity())).a(x3());
        this.f62056v2 = rVar;
        rVar.o().j(getViewLifecycleOwner(), new h0(this));
        L3(this.V1, O2);
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: w3 */
    public ym G2(@NonNull View view, @Nullable Bundle bundle) {
        return ym.a(view);
    }

    /* access modifiers changed from: protected */
    public Class<? extends r> x3() {
        return r.class;
    }

    /* access modifiers changed from: protected */
    public CellLockInputFragment y3() {
        return CellLockInputFragment.D1();
    }

    /* access modifiers changed from: protected */
    public CellLockListFragment z3(boolean z10) {
        return CellLockListFragment.y1(z10);
    }
}
