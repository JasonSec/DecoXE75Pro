package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.ClientSelectAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import java.util.ArrayList;
import java.util.List;
import k8.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u001b\u0010(\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00065"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lk8/o0;", "Lkotlin/d1;", "F3", "I3", "K3", "", "count", "L3", "C3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "D3", "q3", "onDestroyView", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$b;", "l", "J3", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "V1", "Lkotlin/p;", "H3", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "mViewModel", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lkotlin/collections/ArrayList;", "b2", "Ljava/util/ArrayList;", "mAccelerateClients", "i2", "mUnAccelerateClients", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter;", "v2", "G3", "()Lcom/tplink/apps/feature/qos/dpi/adapter/ClientSelectAdapter;", "mClientsAdapter", "w2", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$b;", "mClientSelectedChangedList", "Lcom/google/android/material/snackbar/Snackbar;", "x2", "Lcom/google/android/material/snackbar/Snackbar;", "mSnackBar", "<init>", "()V", "y2", "a", "b", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosSelectClientFragment extends BaseMvvmModalSheet<o0> {
    @NotNull
    private static final String O2 = "tag_not_accelerate_client";
    @NotNull
    private static final String V2 = "tag_accelerate_client";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f38563y2 = new a((u) null);
    @NotNull
    private final p V1 = FragmentViewModelLazyKt.h(this, n0.d(DpiQosViewModel.class), new DpiQosSelectClientFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosSelectClientFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosSelectClientFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38564b2 = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38565i2 = new ArrayList<>();
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private final p f38566v2 = r.a(new DpiQosSelectClientFragment$mClientsAdapter$2(this));
    @Nullable

    /* renamed from: w2  reason: collision with root package name */
    private b f38567w2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    public Snackbar f38568x2;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\"\u0010\u0007\u001a\u00020\u00062\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$a;", "", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "accelerateClients", "unAccelerateClients", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment;", "a", "", "TAG_ACCELERATE_CLIENTS", "Ljava/lang/String;", "TAG_NOT_ACCELERATE_CLIENTS", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final DpiQosSelectClientFragment a(@NotNull List<ClientSampleModel> list, @NotNull List<ClientSampleModel> list2) {
            f0.p(list, "accelerateClients");
            f0.p(list2, "unAccelerateClients");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(DpiQosSelectClientFragment.V2, new ArrayList(list));
            bundle.putParcelableArrayList(DpiQosSelectClientFragment.O2, new ArrayList(list2));
            DpiQosSelectClientFragment dpiQosSelectClientFragment = new DpiQosSelectClientFragment();
            dpiQosSelectClientFragment.setArguments(bundle);
            return dpiQosSelectClientFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$b;", "", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "selectedClients", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull List<ClientSampleModel> list);
    }

    /* access modifiers changed from: private */
    public final void C3(int i10) {
        String str;
        RecyclerView recyclerView = ((o0) Y2()).f48578b;
        if (i10 == 1) {
            str = getString(c.g.mp_qos_dpi_client_selected);
        } else {
            str = getString(c.g.mp_qos_dpi_clients_selected, Integer.valueOf(i10));
        }
        recyclerView.announceForAccessibility(str);
    }

    /* access modifiers changed from: private */
    public static final void E3(DpiQosSelectClientFragment dpiQosSelectClientFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(dpiQosSelectClientFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        b bVar = dpiQosSelectClientFragment.f38567w2;
        if (bVar != null) {
            bVar.a(dpiQosSelectClientFragment.G3().f());
        }
        dpiQosSelectClientFragment.dismiss();
    }

    private final void F3() {
        this.f38564b2.clear();
        this.f38565i2.clear();
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList(O2);
        if (parcelableArrayList != null) {
            this.f38565i2.addAll(CollectionsKt___CollectionsKt.p5(parcelableArrayList, H3().c0()));
        }
        ArrayList parcelableArrayList2 = requireArguments().getParcelableArrayList(V2);
        if (parcelableArrayList2 != null) {
            this.f38564b2.addAll(parcelableArrayList2);
        }
    }

    /* access modifiers changed from: private */
    public final ClientSelectAdapter G3() {
        return (ClientSelectAdapter) this.f38566v2.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosViewModel H3() {
        return (DpiQosViewModel) this.V1.getValue();
    }

    private final void I3() {
        G3().h(new DpiQosSelectClientFragment$initView$1(this));
        ((o0) Y2()).f48578b.setAdapter(G3());
    }

    /* access modifiers changed from: private */
    public final void K3() {
        new x2.b(requireContext()).n(getString(c.g.qos_client_priority_count_max, Integer.valueOf(H3().Y()))).B(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public final void L3(int i10) {
        boolean z10 = true;
        n2(getString(c.k.block_list_add, String.valueOf(i10)));
        if (i10 <= 0) {
            z10 = false;
        }
        h2(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: D3 */
    public o0 G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        F3();
        o0 a10 = o0.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    public final void J3(@Nullable b bVar) {
        this.f38567w2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        C2(Integer.valueOf(c.k.blacklist_add_client_select_clients));
        S1(Integer.valueOf(c.d.sheet_select_client));
        L3(0);
        V1(new s2(this));
    }

    public void onDestroyView() {
        super.onDestroyView();
        Snackbar snackbar = this.f38568x2;
        if (snackbar != null) {
            snackbar.A();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        I3();
    }
}
