package com.tplink.apps.feature.qos.dpi.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.g0;
import androidx.lifecycle.x;
import androidx.navigation.fragment.f;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.LinkedDeviceSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFeatureDescriptionAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.snackbar.TPSnackBar;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import k8.g;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0016R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001b\u0010 \u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosClientInitFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/g;", "Lkotlin/d1;", "N1", "", "addNum", "T1", "Q1", "P1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "L1", "l1", "onDestroyView", "Lcom/google/android/material/snackbar/Snackbar;", "o", "Lcom/google/android/material/snackbar/Snackbar;", "mSnackBar", "", "p", "Z", "isClickSkipBtn", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "q", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "<init>", "()V", "r", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosClientInitFragment extends DpiQosBaseFragment<g> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f38446r = new a((u) null);
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f38447s = "IS_SET_HIGH_PRIORITY";

    /* renamed from: t  reason: collision with root package name */
    private static c f38448t;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    public Snackbar f38449o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f38450p;
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f38451q = r.a(new DpiQosClientInitFragment$mCreateViewModel$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosClientInitFragment$a;", "", "", "IS_SET_HIGH_PRIORITY", "Ljava/lang/String;", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosClientInitFragment$b", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter$a;", "", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ClientSelectAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosClientInitFragment f38452a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ClientSelectAdapter f38453b;

        b(DpiQosClientInitFragment dpiQosClientInitFragment, ClientSelectAdapter clientSelectAdapter) {
            this.f38452a = dpiQosClientInitFragment;
            this.f38453b = clientSelectAdapter;
        }

        public boolean a() {
            Snackbar E1;
            int size = this.f38452a.t1().X().size();
            int size2 = this.f38453b.f().size();
            int i10 = size + size2;
            boolean z10 = false;
            if (i10 > this.f38452a.t1().Y()) {
                this.f38452a.Q1();
                return false;
            }
            if (i10 > this.f38452a.t1().b0()) {
                this.f38452a.T1(size2);
                this.f38452a.P1();
            } else {
                this.f38452a.T1(size2);
                Snackbar E12 = this.f38452a.f38449o;
                if (E12 != null && E12.S()) {
                    z10 = true;
                }
                if (z10 && (E1 = this.f38452a.f38449o) != null) {
                    E1.A();
                }
            }
            return true;
        }
    }

    public static final /* synthetic */ g F1(DpiQosClientInitFragment dpiQosClientInitFragment) {
        return (g) dpiQosClientInitFragment.N0();
    }

    /* access modifiers changed from: private */
    public final DpiQosCreateViewModel M1() {
        return (DpiQosCreateViewModel) this.f38451q.getValue();
    }

    private final void N1() {
        DpiQosFeatureDescriptionAdapter dpiQosFeatureDescriptionAdapter;
        List<ClientSampleModel> list;
        M1().z0(Integer.valueOf(c.f.mp_svg_nav_arrow_start));
        if (t1().l0()) {
            M1().y0(getString(c.k.common_skip));
            M1().x0(true);
            Bundle arguments = getArguments();
            if (arguments != null && arguments.getBoolean(f38447s, false)) {
                ((g) N0()).f48441d.setText(c.g.mp_qos_dpi_client_set_high_client);
                list = t1().h0("high");
                dpiQosFeatureDescriptionAdapter = new DpiQosFeatureDescriptionAdapter(getString(c.g.mp_qos_dpi_client_set_high_client_note));
            } else {
                ((g) N0()).f48441d.setText(c.g.mp_qos_dpi_client_set_low_client);
                ArrayList<ClientSampleModel> U = M1().U();
                ArrayList<ClientSampleModel> arrayList = new ArrayList<>();
                for (T next : U) {
                    if (f0.g(((ClientSampleModel) next).a0(), "high")) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
                for (ClientSampleModel T : arrayList) {
                    String T2 = T.T();
                    if (T2 == null) {
                        T2 = "";
                    }
                    arrayList2.add(T2);
                }
                List Q5 = CollectionsKt___CollectionsKt.Q5(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                for (Object next2 : t1().h0("low")) {
                    if (!CollectionsKt___CollectionsKt.R1(Q5, ((ClientSampleModel) next2).T())) {
                        arrayList3.add(next2);
                    }
                }
                dpiQosFeatureDescriptionAdapter = new DpiQosFeatureDescriptionAdapter(getString(c.g.mp_qos_dpi_client_set_low_client_note));
                list = arrayList3;
            }
        } else {
            M1().y0((String) null);
            ((g) N0()).f48441d.setText(c.k.blacklist_add_client_select_clients);
            list = t1().g0();
            dpiQosFeatureDescriptionAdapter = new DpiQosFeatureDescriptionAdapter(getString(c.g.qos_client_select_content));
        }
        ClientSelectAdapter clientSelectAdapter = new ClientSelectAdapter(CollectionsKt___CollectionsKt.p5(list, t1().c0()));
        clientSelectAdapter.h(new b(this, clientSelectAdapter));
        ConcatAdapter concatAdapter = new ConcatAdapter(new ConcatAdapter.Config.a().b(true).a(), (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        concatAdapter.f(dpiQosFeatureDescriptionAdapter);
        concatAdapter.f(clientSelectAdapter);
        ((g) N0()).f48440c.setAdapter(concatAdapter);
        ((g) N0()).f48439b.setOnClickListener(new u(this, clientSelectAdapter));
        T1(clientSelectAdapter.f().size());
    }

    /* access modifiers changed from: private */
    public static final void O1(DpiQosClientInitFragment dpiQosClientInitFragment, ClientSelectAdapter clientSelectAdapter, View view) {
        if (f38448t == null) {
            f38448t = new sb.c();
        }
        if (!f38448t.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosClientInitFragment", "initView$lambda$10", new Object[]{view}))) {
            f0.p(dpiQosClientInitFragment, "this$0");
            f0.p(clientSelectAdapter, "$clientAdapter");
            if (dpiQosClientInitFragment.t1().l0()) {
                Bundle arguments = dpiQosClientInitFragment.getArguments();
                if (arguments != null && arguments.getBoolean(f38447s, false)) {
                    dpiQosClientInitFragment.M1().U().clear();
                    for (ClientSampleModel G : clientSelectAdapter.f()) {
                        dpiQosClientInitFragment.M1().U().add(ClientSampleModel.G(G, (String) null, (String) null, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, "high", 16383, (Object) null));
                    }
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(f38447s, false);
                    f.a(dpiQosClientInitFragment).W(c.C0337c.action_fragment_qos_client_init_high_to_fragment_qos_client_init, bundle);
                    return;
                }
                for (ClientSampleModel clientSampleModel : clientSelectAdapter.f()) {
                    boolean z10 = false;
                    for (ClientSampleModel clientSampleModel2 : dpiQosClientInitFragment.M1().U()) {
                        if (f0.g(clientSampleModel2.T(), clientSampleModel.T())) {
                            clientSampleModel2.f0("low");
                            z10 = true;
                        }
                    }
                    if (!z10) {
                        dpiQosClientInitFragment.M1().U().add(ClientSampleModel.G(clientSampleModel, (String) null, (String) null, (String) null, false, false, (LinkedDeviceSampleModel) null, false, (Integer) null, 0, (String) null, (Boolean) null, (Integer) null, (Integer) null, (Integer) null, "low", 16383, (Object) null));
                    }
                }
            }
            dpiQosClientInitFragment.M1().p0(CollectionsKt___CollectionsKt.Q5(clientSelectAdapter.f()));
        }
    }

    /* access modifiers changed from: private */
    public final void P1() {
        try {
            Snackbar snackbar = this.f38449o;
            if (snackbar != null) {
                boolean z10 = false;
                if (snackbar != null && !snackbar.S()) {
                    z10 = true;
                }
                if (!z10) {
                    return;
                }
            }
            Fragment requireParentFragment = requireParentFragment().requireParentFragment();
            f0.n(requireParentFragment, "null cannot be cast to non-null type com.tplink.design.bottomsheet.TPModalBottomSheet");
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            Dialog dialog = ((TPModalBottomSheet) requireParentFragment).getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            f0.m(window);
            View decorView = window.getDecorView();
            f0.o(decorView, "sheet.dialog?.window!!.decorView");
            String string = getString(c.g.network_qos_more_client_affection_performance);
            f0.o(string, "getString(\n             …nce\n                    )");
            this.f38449o = companion.b(decorView, string, DpiQosClientInitFragment$showClientNoticeSnackBar$1.f38454a);
        } catch (Exception e10) {
            td.a.g(n0.d(DpiQosClientInitFragment.class).t(), e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public final void Q1() {
        new x2.b(requireContext()).n(getString(c.g.qos_client_priority_count_max, Integer.valueOf(t1().Y()))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public static final void R1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void S1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void T1(int i10) {
        TPIndeterminateProgressButton tPIndeterminateProgressButton = ((g) N0()).f48439b;
        tPIndeterminateProgressButton.setEnabled(i10 > 0);
        tPIndeterminateProgressButton.setDefaultText((CharSequence) getString(c.k.block_list_add, String.valueOf(i10)));
        if (i10 == 1) {
            ((g) N0()).f48439b.announceForAccessibility(getString(c.g.mp_qos_dpi_client_selected));
        } else {
            ((g) N0()).f48439b.announceForAccessibility(getString(c.g.mp_qos_dpi_clients_selected, Integer.valueOf(i10)));
        }
    }

    /* access modifiers changed from: private */
    public static final void y1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: L1 */
    public g q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        g d10 = g.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        g0 g0Var;
        x xVar;
        super.l1(bundle);
        SingleLiveEvent<Boolean> W = M1().W();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        W.j(viewLifecycleOwner, new v(new DpiQosClientInitFragment$subscribeViewModel$1(this)));
        if (t1().l0()) {
            Bundle arguments = getArguments();
            boolean z10 = false;
            if (arguments != null && arguments.getBoolean(f38447s, false)) {
                z10 = true;
            }
            SingleLiveEvent<Boolean> b02 = M1().b0();
            if (z10) {
                xVar = getViewLifecycleOwner();
                f0.o(xVar, "viewLifecycleOwner");
                g0Var = new w(new DpiQosClientInitFragment$subscribeViewModel$2(this));
            } else {
                xVar = getViewLifecycleOwner();
                f0.o(xVar, "viewLifecycleOwner");
                g0Var = new x(new DpiQosClientInitFragment$subscribeViewModel$3(this));
            }
            b02.j(xVar, g0Var);
        }
        N1();
    }

    public void onDestroyView() {
        super.onDestroyView();
        Snackbar snackbar = this.f38449o;
        if (snackbar != null) {
            snackbar.A();
        }
    }
}
