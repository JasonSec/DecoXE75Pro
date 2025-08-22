package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.client.bean.SelectClientBean;
import com.tplink.tpm5.component.network.qos.adpater.ClientSelectAdapter;
import com.tplink.tpm5.component.network.qos.viewmodel.i0;
import com.tplink.tpm5.component.network.qos.viewmodel.o;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import k8.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000234B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\r\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u0012\u001a\u00020\u0003H\u0016J\u0010\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R$\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u001d0\u001cj\b\u0012\u0004\u0012\u00020\u001d`\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\"\u0010 R\u001b\u0010(\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00065"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lk8/o0;", "Lkotlin/d1;", "F3", "I3", "K3", "", "count", "L3", "C3", "Landroid/os/Bundle;", "savedInstanceState", "L2", "Landroid/view/View;", "container", "D3", "q3", "onDestroyView", "Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment$b;", "l", "J3", "Lcom/tplink/tpm5/component/network/qos/viewmodel/i0;", "V1", "Lkotlin/p;", "H3", "()Lcom/tplink/tpm5/component/network/qos/viewmodel/i0;", "mViewModel", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "Lkotlin/collections/ArrayList;", "b2", "Ljava/util/ArrayList;", "mAccelerateClients", "i2", "mUnAccelerateClients", "Lcom/tplink/tpm5/component/network/qos/adpater/ClientSelectAdapter;", "v2", "G3", "()Lcom/tplink/tpm5/component/network/qos/adpater/ClientSelectAdapter;", "mClientsAdapter", "w2", "Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment$b;", "mClientSelectedChangedList", "Lcom/google/android/material/snackbar/Snackbar;", "x2", "Lcom/google/android/material/snackbar/Snackbar;", "mSnackBar", "<init>", "()V", "y2", "a", "b", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class QosSelectClientFragment extends BaseMvvmModalSheet<o0> {
    @NotNull
    private static final String O2 = "tag_accelerate_client";
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    public static final a f74448y2 = new a((u) null);
    @NotNull
    private final p V1 = r.a(new QosSelectClientFragment$mViewModel$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b2  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f74449b2 = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i2  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f74450i2 = new ArrayList<>();
    @NotNull

    /* renamed from: v2  reason: collision with root package name */
    private final p f74451v2 = r.a(new QosSelectClientFragment$mClientsAdapter$2(this));
    @Nullable

    /* renamed from: w2  reason: collision with root package name */
    private b f74452w2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    public Snackbar f74453x2;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0014\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\b\u001a\u00020\u00078\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment$a;", "", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "accelerateClients", "Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment;", "a", "", "TAG_ACCELERATE_CLIENTS", "Ljava/lang/String;", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final QosSelectClientFragment a(@NotNull List<ClientSampleModel> list) {
            f0.p(list, "accelerateClients");
            Bundle bundle = new Bundle();
            bundle.putParcelableArrayList(QosSelectClientFragment.O2, new ArrayList(list));
            QosSelectClientFragment qosSelectClientFragment = new QosSelectClientFragment();
            qosSelectClientFragment.setArguments(bundle);
            return qosSelectClientFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/tplink/tpm5/component/network/qos/view/QosSelectClientFragment$b;", "", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "selectedClients", "Lkotlin/d1;", "a", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(@NotNull List<ClientSampleModel> list);
    }

    /* access modifiers changed from: private */
    public final void C3(int i10) {
        String str;
        RecyclerView recyclerView = ((o0) Y2()).f48578b;
        if (i10 == 1) {
            str = getString(R.string.mp_qos_dpi_client_selected);
        } else {
            str = getString(R.string.mp_qos_dpi_clients_selected, Integer.valueOf(i10));
        }
        recyclerView.announceForAccessibility(str);
    }

    /* access modifiers changed from: private */
    public static final void E3(QosSelectClientFragment qosSelectClientFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(qosSelectClientFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        b bVar = qosSelectClientFragment.f74452w2;
        if (bVar != null) {
            bVar.a(qosSelectClientFragment.G3().f());
        }
        qosSelectClientFragment.dismiss();
    }

    private final void F3() {
        H3().K();
        this.f74449b2.clear();
        this.f74450i2.clear();
        List<SelectClientBean> p10 = H3().p();
        if (p10 != null) {
            ArrayList<ClientSampleModel> arrayList = this.f74450i2;
            ArrayList<SelectClientBean> arrayList2 = new ArrayList<>();
            for (Object next : p10) {
                if (((SelectClientBean) next).getClientModel() != null) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(v.Z(arrayList2, 10));
            for (SelectClientBean clientModel : arrayList2) {
                arrayList3.add(clientModel.getClientModel());
            }
            Comparator<ClientSampleModel> comparator = o.f74695l;
            f0.o(comparator, "QOS_CLIENT_COMPARATOR");
            arrayList.addAll(CollectionsKt___CollectionsKt.p5(arrayList3, comparator));
            G3().j(this.f74450i2);
        }
        ArrayList parcelableArrayList = requireArguments().getParcelableArrayList(O2);
        if (parcelableArrayList != null) {
            this.f74449b2.addAll(parcelableArrayList);
        }
    }

    /* access modifiers changed from: private */
    public final ClientSelectAdapter G3() {
        return (ClientSelectAdapter) this.f74451v2.getValue();
    }

    /* access modifiers changed from: private */
    public final i0 H3() {
        return (i0) this.V1.getValue();
    }

    private final void I3() {
        G3().h(new QosSelectClientFragment$initView$1(this));
        G3().setHasStableIds(true);
        ((o0) Y2()).f48578b.setAdapter(G3());
        ((o0) Y2()).f48578b.setItemAnimator((RecyclerView.ItemAnimator) null);
    }

    /* access modifiers changed from: private */
    public final void K3() {
        new x2.b(requireContext()).n(getString(R.string.qos_client_priority_count_max, Integer.valueOf(H3().r()))).B(R.string.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    /* access modifiers changed from: private */
    public final void L3(int i10) {
        boolean z10 = true;
        n2(getString(R.string.block_list_add, String.valueOf(i10)));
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
        this.f74452w2 = bVar;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.common_close));
        C2(Integer.valueOf(R.string.blacklist_add_client_select_clients));
        S1(Integer.valueOf(R.layout.sheet_select_client));
        L3(0);
        V1(new g5(this));
    }

    public void onDestroyView() {
        super.onDestroyView();
        Snackbar snackbar = this.f74453x2;
        if (snackbar != null) {
            snackbar.A();
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        I3();
    }
}
