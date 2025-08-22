package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.a1;
import androidx.lifecycle.w0;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.i;
import com.tplink.tpm5.component.network.qos.adpater.c0;
import com.tplink.tpm5.component.network.qos.adpater.e0;
import com.tplink.tpm5.component.network.qos.adpater.q;
import com.tplink.tpm5.component.network.qos.adpater.u;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.viewmodel.o;
import com.tplink.tpm5.component.network.qos.viewmodel.y;
import gk.tr;
import java.util.ArrayList;
import java.util.List;
import sb.c;
import sb.d;
import x2.b;

public class QosNetworkServiceFragment extends BaseMvvmModalSheet<tr> {
    private boolean E3 = false;
    private c E4;
    private boolean M3 = false;
    private u O2;
    private y V1;
    private BandWidthBean V2;

    /* renamed from: b2  reason: collision with root package name */
    private o f74440b2;

    /* renamed from: i2  reason: collision with root package name */
    private q f74441i2;

    /* renamed from: v2  reason: collision with root package name */
    private e0 f74442v2;

    /* renamed from: w2  reason: collision with root package name */
    private c0 f74443w2;

    /* renamed from: w3  reason: collision with root package name */
    private final List<String> f74444w3 = new ArrayList();

    /* renamed from: x2  reason: collision with root package name */
    private c0 f74445x2;

    /* renamed from: y2  reason: collision with root package name */
    private u f74446y2;

    private List<String> C3(List<String> list) {
        ArrayList<String> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add("internet");
        arrayList.add("iptv");
        arrayList.add("voip");
        for (String str : arrayList) {
            if (!list.contains(str)) {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }

    private void D3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.V2 = (BandWidthBean) arguments.get(QosModeGuideFragment.f74433y2);
            this.E3 = arguments.getBoolean("extrasClientAccelerationSelected", false);
            this.M3 = arguments.getBoolean("isEditMode", false);
        }
        if (this.V2 == null) {
            this.V2 = new BandWidthBean();
        }
    }

    private void E3() {
        if (this.f74444w3.size() != 1 || !this.f74444w3.contains("internet") || this.V2.getNetworkServices() == null || this.V2.getNetworkServices().size() <= 1 || !this.V2.getNetworkServices().contains("internet") || this.f74440b2.m() <= 0) {
            S3();
        } else {
            new b(requireContext()).m(R.string.qos_avira_accelerate_multi_service_tip).B(R.string.common_ok, new y4(this)).r(R.string.common_cancel, (DialogInterface.OnClickListener) null).O();
        }
    }

    private void F3() {
        ((tr) this.Y).f85556d.setVisibility(8);
        List networkServices = this.V2.getNetworkServices();
        if (networkServices == null) {
            networkServices = new ArrayList();
        }
        this.f74444w3.addAll(networkServices);
        this.f74442v2 = new e0();
        this.f74443w2 = new c0();
        this.f74445x2 = new c0();
        this.f74446y2 = new u(networkServices, true);
        this.O2 = new u(C3(networkServices), false);
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(this.f74443w2);
        concatAdapter.f(this.f74446y2);
        concatAdapter.f(this.f74442v2);
        concatAdapter.f(this.f74445x2);
        concatAdapter.f(this.O2);
        this.f74446y2.q(new a5(this));
        this.O2.q(new b5(this));
        ((tr) this.Y).f85557e.setAdapter(concatAdapter);
        V3();
    }

    private void G3() {
        ((tr) this.Y).f85556d.setVisibility(0);
        q qVar = new q();
        this.f74441i2 = qVar;
        qVar.j(new c5(this));
        ((tr) this.Y).f85557e.setAdapter(this.f74441i2);
        ((tr) this.Y).f85556d.setOnClickListener(new d5(this));
    }

    private boolean H3() {
        if (this.V2.getNetworkServices() == null || this.V2.getNetworkServices().size() != this.f74444w3.size()) {
            return true;
        }
        for (String contains : this.V2.getNetworkServices()) {
            if (!this.f74444w3.contains(contains)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I3(TPModalBottomSheet tPModalBottomSheet) {
        if (H3()) {
            T3();
        } else {
            dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J3(TPModalBottomSheet tPModalBottomSheet) {
        E3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K3(DialogInterface dialogInterface, int i10) {
        S3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/network/qos/view/QosNetworkServiceFragment", "lambda$initEditView$3", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.f74446y2.o(str);
            this.O2.h(str);
            V3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/network/qos/view/QosNetworkServiceFragment", "lambda$initEditView$4", new Object[]{view}))) {
            String str = (String) view.getTag();
            this.O2.o(str);
            this.f74446y2.h(str);
            V3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/network/qos/view/QosNetworkServiceFragment", "lambda$initInitialView$5", new Object[]{view}))) {
            this.V2.setNetworkServices(this.f74441i2.f());
            ((tr) this.Y).f85556d.setEnabled(true ^ this.f74441i2.f().isEmpty());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.E4 == null) {
            this.E4 = new c();
        }
        if (!this.E4.b(d.b("com/tplink/tpm5/component/network/qos/view/QosNetworkServiceFragment", "lambda$initInitialView$6", new Object[]{view}))) {
            if (this.E3) {
                Bundle bundle = new Bundle();
                bundle.putSerializable(QosModeGuideFragment.f74433y2, this.V2);
                FragmentManager parentFragmentManager = getParentFragmentManager();
                Class<QosClientSelectGuideFragment> cls = QosClientSelectGuideFragment.class;
                QosClientSelectGuideFragment qosClientSelectGuideFragment = (QosClientSelectGuideFragment) parentFragmentManager.G0().a(requireContext().getClassLoader(), cls.getName());
                qosClientSelectGuideFragment.setCancelable(false);
                qosClientSelectGuideFragment.setArguments(bundle);
                qosClientSelectGuideFragment.show(parentFragmentManager, cls.getName());
                return;
            }
            this.V1.P(this.V2);
            com.tplink.design.dialog.b.l(requireContext());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(DialogInterface dialogInterface, int i10) {
        dismiss();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q3(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            com.tplink.design.dialog.b.d();
            dismiss();
            return;
        }
        TPSnackBar.r(getDialog(), getString(R.string.common_save_failed));
    }

    public static QosNetworkServiceFragment R3(BandWidthBean bandWidthBean, boolean z10, boolean z11) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(QosModeGuideFragment.f74433y2, bandWidthBean);
        bundle.putBoolean("extrasClientAccelerationSelected", z10);
        bundle.putBoolean("isEditMode", z11);
        QosNetworkServiceFragment qosNetworkServiceFragment = new QosNetworkServiceFragment();
        qosNetworkServiceFragment.setArguments(bundle);
        return qosNetworkServiceFragment;
    }

    private void S3() {
        this.V1.P(this.V2);
        com.tplink.design.dialog.b.l(requireContext());
    }

    private void T3() {
        new b(requireContext(), 2132017987).m(R.string.mp_ad_discard_changes).B(R.string.mp_ad_discard, new z4(this)).r(R.string.mp_ad_keep_editing, (DialogInterface.OnClickListener) null).O();
    }

    private void U3() {
        h2(Boolean.valueOf(H3()));
    }

    private void V3() {
        u uVar = this.f74446y2;
        if (uVar != null && this.O2 != null) {
            this.V2.setNetworkServices(uVar.i());
            this.f74443w2.g(!this.f74446y2.i().isEmpty());
            u uVar2 = this.f74446y2;
            uVar2.p(uVar2.i().isEmpty());
            this.f74445x2.g(!this.O2.i().isEmpty());
            u uVar3 = this.O2;
            uVar3.p(uVar3.i().isEmpty());
            this.f74442v2.g(this.O2.getItemCount());
            U3();
        }
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: B3 */
    public tr G2(@NonNull View view, @Nullable Bundle bundle) {
        return tr.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
        X1(true);
        u2(Integer.valueOf(this.M3 ? R.drawable.mp_svg_nav_cross : R.drawable.mp_svg_nav_arrow_start));
        q2(Integer.valueOf(R.string.common_close));
        if (this.M3) {
            o2(Integer.valueOf(R.string.common_save));
            b2(new w4(this));
            V1(new x4(this));
        }
        U1(Boolean.FALSE);
        setCancelable(false);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        S1(Integer.valueOf(R.layout.sheet_qos_avira_service));
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.V1 = (y) new w0((a1) this, (w0.b) new i((Fragment) this)).a(y.class);
        this.f74440b2 = (o) new w0((a1) this, (w0.b) new i((Fragment) this)).a(o.class);
        if (this.M3) {
            F3();
        } else {
            G3();
        }
        this.V1.q().j(getViewLifecycleOwner(), new e5(this));
    }
}
