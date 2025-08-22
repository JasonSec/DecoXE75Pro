package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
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
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.view.QosModeGuideFragment;
import com.tplink.tpm5.component.network.qos.viewmodel.i0;
import gk.wr;
import kotlin.d1;
import sb.c;
import sb.d;

public class QosClientSelectGuideFragment extends BaseMvvmModalSheet<wr> {
    private i0 V1;

    /* renamed from: b2  reason: collision with root package name */
    private o f74428b2;

    /* renamed from: i2  reason: collision with root package name */
    private BandWidthBean f74429i2 = null;

    /* renamed from: v2  reason: collision with root package name */
    private Snackbar f74430v2 = null;

    /* renamed from: w2  reason: collision with root package name */
    private c f74431w2;

    class a implements QosModeGuideFragment.b {
        a() {
        }

        public void a() {
            QosClientSelectGuideFragment.this.dismiss();
        }
    }

    private void B3() {
        ((wr) this.Y).f86280b.setEnabled(!this.V1.q().isEmpty());
    }

    private void C3() {
        if (this.V1.p().isEmpty()) {
            ((wr) this.Y).f86282d.setVisibility(0);
            ((wr) this.Y).f86283e.setVisibility(8);
            return;
        }
        ((wr) this.Y).f86282d.setVisibility(8);
        ((wr) this.Y).f86283e.setVisibility(0);
        this.f74428b2.notifyDataSetChanged();
    }

    private void D3() {
        ((wr) this.Y).f86280b.setEnabled(false);
        o oVar = new o(getContext(), this.V1.p());
        this.f74428b2 = oVar;
        oVar.setHasStableIds(true);
        this.f74428b2.k(new g4(this));
        ((wr) this.Y).f86284f.setLayoutManager(new LinearLayoutManager(requireContext()));
        ((wr) this.Y).f86284f.setAdapter(this.f74428b2);
        ((wr) this.Y).f86284f.setItemAnimator((RecyclerView.ItemAnimator) null);
        ((wr) this.Y).f86280b.setOnClickListener(new h4(this));
    }

    private void E3() {
        this.V1.p().clear();
        this.f74428b2.notifyDataSetChanged();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f74429i2 = (BandWidthBean) arguments.get(QosModeGuideFragment.f74433y2);
        }
        N3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F3() {
        if (this.V1.z()) {
            P3();
            return;
        }
        b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
        this.V1.N(this.f74429i2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 G3(TPSnackBar.a aVar) {
        aVar.D(Integer.valueOf(R.drawable.mp_svg_nav_cross_surface));
        aVar.Q(-2);
        aVar.U(true);
        return d1.f92397a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H3(CheckBox checkBox, boolean z10, String str) {
        String str2;
        Button button;
        if (!z10) {
            this.V1.q().remove(str);
        } else if (this.V1.q().size() + this.V1.m() >= this.V1.r()) {
            checkBox.setChecked(false);
            O3();
        } else {
            this.V1.q().add(str);
        }
        ((wr) this.Y).f86280b.setText(getString(R.string.block_list_add, String.valueOf(this.V1.q().size())));
        if (this.V1.q().size() == 1) {
            button = ((wr) this.Y).f86280b;
            str2 = getString(R.string.mp_qos_dpi_client_selected);
        } else {
            button = ((wr) this.Y).f86280b;
            str2 = getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(this.V1.q().size()));
        }
        button.announceForAccessibility(str2);
        if (this.V1.q().size() + this.V1.m() > 3) {
            Snackbar snackbar = this.f74430v2;
            if (snackbar == null || !snackbar.S()) {
                this.f74430v2 = TPSnackBar.p(getDialog().getWindow().getDecorView(), getString(R.string.network_qos_more_client_affection), new o4());
            }
        } else {
            Snackbar snackbar2 = this.f74430v2;
            if (snackbar2 != null && snackbar2.S()) {
                this.f74430v2.A();
            }
        }
        B3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(View view) {
        if (this.f74431w2 == null) {
            this.f74431w2 = new c();
        }
        if (!this.f74431w2.b(d.b("com/tplink/tpm5/component/network/qos/view/QosClientSelectGuideFragment", "lambda$initAddPriorityDeviceLayout$3", new Object[]{view}))) {
            if (this.V1.z()) {
                P3();
                return;
            }
            b.o(requireContext(), (Integer) null, (CharSequence) null, Integer.valueOf(R.mipmap.tpds_ic_toast_loading));
            this.V1.M(this.f74429i2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(Integer num) {
        b.d();
        if (num == null) {
            return;
        }
        if (num.intValue() == 0) {
            dismiss();
        } else if (num.intValue() == -3601) {
            O3();
        } else {
            nk.b.B(getDialog(), getString(R.string.common_save_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(Void voidR) {
        ((wr) this.Y).f86283e.setVisibility(8);
        ((wr) this.Y).f86282d.setVisibility(0);
        ((wr) this.Y).f86282d.setLoading(true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(Boolean bool) {
        ((wr) this.Y).f86282d.setLoading(false);
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            this.V1.K();
            C3();
            return;
        }
        nk.b.B(getDialog(), getString(R.string.common_failed), W0() != null ? W0().getMeasuredHeight() : 0);
        ((wr) this.Y).f86282d.setVisibility(0);
        ((wr) this.Y).f86283e.setVisibility(8);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(Boolean bool) {
        b.d();
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            dismiss();
        } else {
            nk.b.B(getDialog(), getString(R.string.qos_bandwidth_set_fail_alert), W0() != null ? W0().getMeasuredHeight() : 0);
        }
    }

    private void N3() {
        this.V1.o();
    }

    private void O3() {
        new x2.b(requireContext()).n(getString(R.string.qos_client_priority_count_max, Integer.valueOf(this.V1.r()))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private void P3() {
        Bundle bundle = new Bundle();
        bundle.putSerializable(QosModeGuideFragment.f74433y2, this.f74429i2);
        if (this.V1.v() != null && !this.V1.v().isEmpty()) {
            bundle.putSerializable(v6.a.f35153u, this.V1.v());
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Class<QosModeGuideFragment> cls = QosModeGuideFragment.class;
        QosModeGuideFragment qosModeGuideFragment = (QosModeGuideFragment) childFragmentManager.G0().a(requireContext().getClassLoader(), cls.getName());
        qosModeGuideFragment.setCancelable(false);
        qosModeGuideFragment.setArguments(bundle);
        qosModeGuideFragment.show(childFragmentManager, cls.getName());
        qosModeGuideFragment.I3(new a());
    }

    private void Q3() {
        this.V1.t().j(getViewLifecycleOwner(), new k4(this));
        this.V1.n().j(getViewLifecycleOwner(), new l4(this));
        this.V1.s().j(getViewLifecycleOwner(), new m4(this));
        this.V1.w().j(getViewLifecycleOwner(), new n4(this));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: A3 */
    public wr G2(@NonNull View view, @Nullable Bundle bundle) {
        return wr.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(R.string.address_select_title));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.talkback_back));
        o2(Integer.valueOf(R.string.common_skip));
        w2(new i4(this));
        m2(new j4(this));
        S1(Integer.valueOf(R.layout.sheet_qos_client_select_guide));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (i0) new w0((a1) this, (w0.b) new i((Fragment) this)).a(i0.class);
        Q3();
        D3();
        E3();
    }
}
