package com.tplink.apps.feature.qos.dpi.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.ClientAccelerateAdapter;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.view.DpiQosSelectClientFragment;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k8.d;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b1\u00102J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\"\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u0014\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J$\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014J\u0018\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u001dH\u0016J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0016J\b\u0010#\u001a\u00020!H\u0014R$\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\t0$j\b\u0012\u0004\u0012\u00020\t`%8\u0002X\u0004¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\t0$j\b\u0012\u0004\u0012\u00020\t`%8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001b\u00100\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00065"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/d;", "Lkotlin/d1;", "S1", "M1", "V1", "Landroid/text/SpannableStringBuilder;", "L1", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "clientBean", "T1", "", "J1", "Landroid/content/DialogInterface;", "dialog", "which", "R1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "I1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Q0", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "o", "Ljava/util/ArrayList;", "mPriorityClients", "p", "mUnSelectedClients", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter;", "q", "Lkotlin/p;", "K1", "()Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter;", "mClientAdapter", "<init>", "()V", "r", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosClientAccelerationFragment extends DpiQosBaseFragment<d> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f38435r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static final int f38436s = 1;

    /* renamed from: t  reason: collision with root package name */
    private static final int f38437t = 2;

    /* renamed from: u  reason: collision with root package name */
    private static final int f38438u = 4;

    /* renamed from: v  reason: collision with root package name */
    private static final int f38439v = 3600;

    /* renamed from: w  reason: collision with root package name */
    private static sb.c f38440w;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38441o = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public final ArrayList<ClientSampleModel> f38442p = new ArrayList<>();
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f38443q = r.a(new DpiQosClientAccelerationFragment$mClientAdapter$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004¨\u0006\n"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment$a;", "", "", "TIME_BASE_CONVERSATION", "I", "TIME_HOUR_1", "TIME_HOUR_2", "TIME_HOUR_4", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment$b", "Lcom/tplink/apps/feature/qos/dpi/adapter/ClientAccelerateAdapter$a;", "Landroid/view/View;", "v", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements ClientAccelerateAdapter.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosClientAccelerationFragment f38444a;

        b(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment) {
            this.f38444a = dpiQosClientAccelerationFragment;
        }

        public void a(@NotNull View view) {
            f0.p(view, "v");
            DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment = this.f38444a;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.client.model.ClientSampleModel");
            dpiQosClientAccelerationFragment.T1((ClientSampleModel) tag);
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment$c", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosSelectClientFragment$b;", "", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "selectedClients", "Lkotlin/d1;", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements DpiQosSelectClientFragment.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosClientAccelerationFragment f38445a;

        c(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment) {
            this.f38445a = dpiQosClientAccelerationFragment;
        }

        public void a(@NotNull List<ClientSampleModel> list) {
            f0.p(list, "selectedClients");
            this.f38445a.f38441o.addAll(list);
            y.n0(this.f38445a.f38441o, this.f38445a.t1().c0());
            this.f38445a.f38442p.removeAll(CollectionsKt___CollectionsKt.V5(list));
            this.f38445a.V1();
        }
    }

    private final int J1(ClientSampleModel clientSampleModel) {
        Integer Z = clientSampleModel.Z();
        if (Z != null && Z.intValue() == f38439v) {
            return 1;
        }
        if (Z != null && Z.intValue() == 7200) {
            return 2;
        }
        return (Z != null && Z.intValue() == 14400) ? 3 : 0;
    }

    private final ClientAccelerateAdapter K1() {
        return (ClientAccelerateAdapter) this.f38443q.getValue();
    }

    private final SpannableStringBuilder L1() {
        com.tplink.apps.extensions.spannable.a aVar = com.tplink.apps.extensions.spannable.a.f29779a;
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        String string = getString(c.k.vpn_client_add_clients);
        f0.o(string, "getString(com.tplink.app…g.vpn_client_add_clients)");
        return aVar.z(requireContext, string, c.f.mp_svg_add, true);
    }

    private final void M1() {
        if (this.f38441o.isEmpty()) {
            this.f38441o.addAll(t1().X());
            y.n0(this.f38441o, t1().c0());
        }
        this.f38442p.clear();
        this.f38442p.addAll(t1().g0());
        K1().q(new p(this));
        K1().o(new q(this));
        K1().n(new b(this));
        ((d) N0()).f48420e.setAdapter(K1());
        ((d) N0()).f48421f.getAction().setOnClickListener(new r(this));
        ((d) N0()).f48417b.setBlankActionClickListener(new s(this));
        SpannableStringBuilder L1 = L1();
        if (L1 != null) {
            ((d) N0()).f48417b.setBlankActionText((CharSequence) L1);
        }
        TPBlankView tPBlankView = ((d) N0()).f48417b;
        String string = getString(c.k.vpn_client_add_clients);
        f0.o(string, "getString(com.tplink.app…g.vpn_client_add_clients)");
        tPBlankView.setBlankActionContentDescription(string);
        V1();
        g.g(((d) N0()).f48421f.getTitle()).t();
    }

    /* access modifiers changed from: private */
    public static final void N1(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, View view) {
        if (f38440w == null) {
            f38440w = new sb.c();
        }
        if (!f38440w.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment", "initView$lambda$3", new Object[]{view}))) {
            f0.p(dpiQosClientAccelerationFragment, "this$0");
            dpiQosClientAccelerationFragment.f38441o.removeAll(CollectionsKt___CollectionsKt.V5(dpiQosClientAccelerationFragment.K1().k()));
            ArrayList<ClientSampleModel> arrayList = dpiQosClientAccelerationFragment.f38442p;
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.client.model.ClientSampleModel");
            arrayList.add((ClientSampleModel) tag);
            dpiQosClientAccelerationFragment.V1();
        }
    }

    /* access modifiers changed from: private */
    public static final void O1(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, View view) {
        if (f38440w == null) {
            f38440w = new sb.c();
        }
        if (!f38440w.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment", "initView$lambda$4", new Object[]{view}))) {
            f0.p(dpiQosClientAccelerationFragment, "this$0");
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.client.model.ClientSampleModel");
            dpiQosClientAccelerationFragment.T1((ClientSampleModel) tag);
        }
    }

    /* access modifiers changed from: private */
    public static final void P1(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, View view) {
        if (f38440w == null) {
            f38440w = new sb.c();
        }
        if (!f38440w.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment", "initView$lambda$5", new Object[]{view}))) {
            f0.p(dpiQosClientAccelerationFragment, "this$0");
            dpiQosClientAccelerationFragment.S1();
        }
    }

    /* access modifiers changed from: private */
    public static final void Q1(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, View view) {
        if (f38440w == null) {
            f38440w = new sb.c();
        }
        if (!f38440w.b(sb.d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosClientAccelerationFragment", "initView$lambda$6", new Object[]{view}))) {
            f0.p(dpiQosClientAccelerationFragment, "this$0");
            dpiQosClientAccelerationFragment.S1();
        }
    }

    private final void R1(DialogInterface dialogInterface, int i10, ClientSampleModel clientSampleModel) {
        int i11 = -1;
        if (i10 != 0) {
            if (i10 == 1) {
                i11 = f38439v;
            } else if (i10 == 2) {
                i11 = 7200;
            } else if (i10 == 3) {
                i11 = 14400;
            }
        }
        for (ClientSampleModel clientSampleModel2 : this.f38441o) {
            if (f0.g(clientSampleModel2.T(), clientSampleModel.T())) {
                clientSampleModel2.e0(Integer.valueOf(i11));
                clientSampleModel2.g0(i11);
            }
        }
        K1().s(this.f38441o);
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(Q0());
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    private final void S1() {
        DpiQosSelectClientFragment a10 = DpiQosSelectClientFragment.f38563y2.a(this.f38441o, this.f38442p);
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, n0.d(DpiQosSelectClientFragment.class).t());
        a10.J3(new c(this));
    }

    /* access modifiers changed from: private */
    public final void T1(ClientSampleModel clientSampleModel) {
        if ((clientSampleModel != null ? clientSampleModel.Z() : null) != null) {
            int i10 = c.k.thermostat_fan_time_hours;
            String[] strArr = {getString(c.g.client_duration_always), getString(c.k.thermostat_fan_time_hour, 1), getString(i10, 2), getString(i10, 4)};
            x2.b bVar = new x2.b(requireContext());
            bVar.J(c.g.device_clients_high_priority_for);
            bVar.I((CharSequence[]) strArr, J1(clientSampleModel), new t(this, clientSampleModel));
            bVar.O();
        }
    }

    /* access modifiers changed from: private */
    public static final void U1(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, ClientSampleModel clientSampleModel, DialogInterface dialogInterface, int i10) {
        f0.p(dpiQosClientAccelerationFragment, "this$0");
        dpiQosClientAccelerationFragment.R1(dialogInterface, i10, clientSampleModel);
    }

    /* access modifiers changed from: private */
    public final void V1() {
        ((d) N0()).f48421f.getTitle().setText(getString(c.g.qos_clients_selected_count, Integer.valueOf(this.f38441o.size())));
        if (this.f38441o.isEmpty()) {
            ((d) N0()).f48417b.setVisibility(0);
            ((d) N0()).f48419d.setVisibility(8);
        } else {
            ((d) N0()).f48417b.setVisibility(8);
            ((d) N0()).f48419d.setVisibility(0);
            K1().s(this.f38441o);
        }
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(Q0());
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public d q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        d d10 = d.d(getLayoutInflater(), viewGroup, false);
        f0.o(d10, "inflate(layoutInflater, container, false)");
        d10.f48422g.f22378b.setTitle(c.g.qos_client_acceleration_subtitle);
        j1(d10.f48422g.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    public boolean Q0() {
        boolean z10;
        if (t1().X().size() != this.f38441o.size()) {
            return true;
        }
        Iterator<ClientSampleModel> it2 = t1().X().iterator();
        do {
            z10 = false;
            if (it2.hasNext()) {
                ClientSampleModel next = it2.next();
                Iterator<ClientSampleModel> it3 = this.f38441o.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (f0.g(next, it3.next())) {
                            z10 = true;
                            continue;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } else {
                return false;
            }
        } while (z10);
        return true;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        M1();
    }

    public void onCreate(@Nullable Bundle bundle) {
        setHasOptionsMenu(true);
        super.onCreate(bundle);
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.i.mp_menu_save, menu);
        v1(menu.findItem(c.g.common_save));
        MenuItem s12 = s1();
        if (s12 != null) {
            s12.setEnabled(Q0());
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            Set<ClientSampleModel> q52 = CollectionsKt___CollectionsKt.q5(this.f38441o, CollectionsKt___CollectionsKt.V5(t1().X()));
            for (ClientSampleModel clientSampleModel : q52) {
                Integer Z = clientSampleModel.Z();
                if (Z != null && Z.intValue() == 0) {
                    clientSampleModel.e0(-1);
                    clientSampleModel.g0(-1);
                }
            }
            ArrayList<ClientSampleModel> arrayList = this.f38441o;
            ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
            for (ClientSampleModel T : arrayList) {
                arrayList2.add(T.T());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object next : t1().X()) {
                if (!arrayList2.contains(((ClientSampleModel) next).T())) {
                    arrayList3.add(next);
                }
            }
            t1().s0(new ArrayList(q52), new ArrayList(arrayList3));
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
