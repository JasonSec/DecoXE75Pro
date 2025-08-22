package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.dialog.b;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.qos.adpater.o;
import com.tplink.tpm5.component.network.qos.viewmodel.i0;
import gk.vr;
import kotlin.d1;

public class QosClientSelectFragment extends BaseMvvmModalSheet<vr> {
    private i0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private o f74426b2;

    /* renamed from: i2  reason: collision with root package name */
    private Snackbar f74427i2 = null;

    private void B3() {
        C3(this.V1.q().size());
    }

    private void C3(int i10) {
        h2(Boolean.valueOf(i10 != 0));
        n2(i10 != 0 ? getString(R.string.block_list_add, String.valueOf(i10)) : getString(R.string.common_add));
        if (i10 == 1) {
            ((vr) this.Y).f86029d.announceForAccessibility(getString(R.string.mp_qos_dpi_client_selected));
        } else {
            ((vr) this.Y).f86029d.announceForAccessibility(getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(i10)));
        }
    }

    private void D3() {
        if (this.V1.p().isEmpty()) {
            ((vr) this.Y).f86028c.setVisibility(0);
            ((vr) this.Y).f86029d.setVisibility(8);
            return;
        }
        ((vr) this.Y).f86028c.setVisibility(8);
        ((vr) this.Y).f86029d.setVisibility(0);
        this.f74426b2.notifyDataSetChanged();
    }

    private void E3() {
        C3(0);
        o oVar = new o(getContext(), this.V1.p());
        this.f74426b2 = oVar;
        oVar.setHasStableIds(true);
        this.f74426b2.k(new y3(this));
        ((vr) this.Y).f86030e.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((vr) this.Y).f86030e.setAdapter(this.f74426b2);
        ((vr) this.Y).f86030e.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    private void F3() {
        this.V1.p().clear();
        this.f74426b2.notifyDataSetChanged();
        O3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3() {
        b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        this.V1.L();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 H3(TPSnackBar.a aVar) {
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        aVar.Q(-2);
        aVar.U(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(CheckBox checkBox, boolean z10, String str) {
        if (!z10) {
            this.V1.q().remove(str);
        } else if (this.V1.q().size() + this.V1.m() >= this.V1.r()) {
            checkBox.setChecked(false);
            P3();
        } else if (this.V1.A(str)) {
            Q3(checkBox, str);
        } else {
            this.V1.q().add(str);
        }
        if (this.V1.q().size() + this.V1.m() > 3) {
            Snackbar snackbar = this.f74427i2;
            if (snackbar == null || !snackbar.S()) {
                this.f74427i2 = TPSnackBar.p(getDialog().getWindow().getDecorView(), getString(R.string.network_qos_more_client_affection), new x3());
            }
        } else {
            Snackbar snackbar2 = this.f74427i2;
            if (snackbar2 != null && snackbar2.S()) {
                this.f74427i2.A();
            }
        }
        B3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(String str, DialogInterface dialogInterface, int i10) {
        this.V1.q().add(str);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K3(CheckBox checkBox, DialogInterface dialogInterface, int i10) {
        checkBox.setChecked(false);
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(Integer num) {
        b.d();
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            dismiss();
        } else if (num.intValue() == -3601) {
            P3();
        } else {
            nk.b.B(getDialog(), getString(R.string.common_save_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Void voidR) {
        ((vr) this.Y).f86029d.setVisibility(8);
        ((vr) this.Y).f86028c.setVisibility(0);
        ((vr) this.Y).f86028c.setLoading(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(Boolean bool) {
        ((vr) this.Y).f86028c.setLoading(false);
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.V1.K();
            D3();
            return;
        }
        nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        ((vr) this.Y).f86028c.setVisibility(0);
        ((vr) this.Y).f86029d.setVisibility(8);
    }

    private void O3() {
        this.V1.o();
    }

    private void P3() {
        new x2.b(requireContext()).n(getString(R.string.qos_client_priority_count_max, Integer.valueOf(this.V1.r()))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void Q3(CheckBox checkBox, String str) {
        new x2.b(requireContext()).d(false).m(R.string.client_speed_limit_turn_on_high_priority).B(R.string.client_speed_limit_turn_on_anyway, new c4(this, str)).r(R.string.common_cancel, new d4(checkBox)).O();
    }

    private void R3() {
        this.V1.t().j(getViewLifecycleOwner(), new z3(this));
        this.V1.n().j(getViewLifecycleOwner(), new a4(this));
        this.V1.s().j(getViewLifecycleOwner(), new b4(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public vr G2(@NonNull View view, @Nullable Bundle bundle) {
        return vr.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        h2(Boolean.FALSE);
        C2(Integer.valueOf(R.string.address_select_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        w2(new e4(this));
        m2(new f4(this));
        S1(Integer.valueOf(R.layout.sheet_qos_client_select));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (i0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(i0.class);
        R3();
        E3();
        F3();
    }
}
