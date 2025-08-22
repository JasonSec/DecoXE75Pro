package com.tplink.apps.feature.iptv.wan.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.d;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.tplink.apps.data.iptv.model.PortItem;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.iptv.c;
import com.tplink.apps.feature.iptv.multiwan.viewmodel.IPTVMultiWanParamViewModel;
import com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.menu.TPPopupMenu;
import dagger.hilt.android.AndroidEntryPoint;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.c;
import t7.h;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\"\u0010#J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J$\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0012\u0010\u0011\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001c\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010 ¨\u0006'"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lt7/h;", "Lkotlin/d1;", "A1", "E1", "Landroid/view/View;", "v", "L1", "K1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "z1", "l1", "Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "o", "Lkotlin/p;", "C1", "()Lcom/tplink/apps/feature/iptv/multiwan/viewmodel/IPTVMultiWanParamViewModel;", "mParamViewModel", "Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "p", "D1", "()Lcom/tplink/apps/feature/iptv/wan/viewmodel/IPTVViewModel;", "mViewModel", "Lcom/tplink/apps/feature/iptv/wan/adapter/b;", "q", "B1", "()Lcom/tplink/apps/feature/iptv/wan/adapter/b;", "mAdapter", "<init>", "()V", "r", "a", "b", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class IPTVPortFragment extends Hilt_IPTVPortFragment<h> {
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final a f31897r = new a((u) null);

    /* renamed from: s  reason: collision with root package name */
    private static c f31898s;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f31899o = FragmentViewModelLazyKt.h(this, n0.d(IPTVMultiWanParamViewModel.class), new IPTVPortFragment$special$$inlined$activityViewModels$default$1(this), new IPTVPortFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new IPTVPortFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f31900p = FragmentViewModelLazyKt.h(this, n0.d(IPTVViewModel.class), new IPTVPortFragment$special$$inlined$activityViewModels$default$4(this), new IPTVPortFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new IPTVPortFragment$special$$inlined$activityViewModels$default$6(this));
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private final p f31901q = r.a(new IPTVPortFragment$mAdapter$2(this));

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$a;", "", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "list", "Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment;", "a", "<init>", "()V", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final IPTVPortFragment a(@Nullable List<PortItem> list) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(IPTVPortActivity.Y, list != null ? new ArrayList(list) : null);
            IPTVPortFragment iPTVPortFragment = new IPTVPortFragment();
            iPTVPortFragment.setArguments(bundle);
            return iPTVPortFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/feature/iptv/wan/view/IPTVPortFragment$b;", "", "Lkotlin/d1;", "a", "iptv_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    private final void A1() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null && (serializable = arguments.getSerializable(IPTVPortActivity.Y)) != null) {
            List list = (List) serializable;
            B1().k(list);
            D1().v(list);
        }
    }

    private final com.tplink.apps.feature.iptv.wan.adapter.b B1() {
        return (com.tplink.apps.feature.iptv.wan.adapter.b) this.f31901q.getValue();
    }

    private final IPTVMultiWanParamViewModel C1() {
        return (IPTVMultiWanParamViewModel) this.f31899o.getValue();
    }

    /* access modifiers changed from: private */
    public final IPTVViewModel D1() {
        return (IPTVViewModel) this.f31900p.getValue();
    }

    private final void E1() {
        ((h) N0()).f35036b.setAdapter(B1());
        B1().m(new i(this));
        B1().n(new j(this));
        ((h) N0()).f35037c.setOnClickListener(new k(this));
    }

    /* access modifiers changed from: private */
    public static final boolean F1(IPTVPortFragment iPTVPortFragment, View view) {
        f0.p(iPTVPortFragment, "this$0");
        f0.o(view, "it");
        iPTVPortFragment.L1(view);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void G1(IPTVPortFragment iPTVPortFragment, List list) {
        f0.p(iPTVPortFragment, "this$0");
        f0.p(list, "it");
        iPTVPortFragment.D1().v(list);
        iPTVPortFragment.C1().o(iPTVPortFragment.B1().f());
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v19, resolved type: com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v21, resolved type: com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v22, resolved type: com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment} */
    /* access modifiers changed from: private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void H1(com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment r3, android.view.View r4) {
        /*
            sb.c r0 = f31898s
            if (r0 != 0) goto L_0x000b
            sb.c r0 = new sb.c
            r0.<init>()
            f31898s = r0
        L_0x000b:
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r4
            java.lang.String r4 = "com/tplink/apps/feature/iptv/wan/view/IPTVPortFragment"
            java.lang.String r1 = "initView$lambda$6"
            sb.d r4 = sb.d.b(r4, r1, r0)
            sb.c r0 = f31898s
            boolean r4 = r0.b(r4)
            if (r4 == 0) goto L_0x0022
            return
        L_0x0022:
            java.lang.String r4 = "this$0"
            kotlin.jvm.internal.f0.p(r3, r4)
            com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel r4 = r3.D1()
            java.util.List r4 = r4.o()
            int r4 = r4.size()
            com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel r0 = r3.D1()
            int r0 = r0.n()
            if (r4 < r0) goto L_0x0041
            r3.K1()
            goto L_0x0090
        L_0x0041:
            com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel r4 = r3.D1()
            boolean r4 = r4.s()
            java.lang.Class<com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment> r0 = com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment.class
            java.lang.String r1 = "parentFragmentManager"
            if (r4 == 0) goto L_0x0074
            com.tplink.apps.feature.iptv.wan.viewmodel.IPTVViewModel r4 = r3.D1()
            java.util.List r4 = r4.l()
            java.lang.Object r4 = kotlin.collections.CollectionsKt___CollectionsKt.w2(r4)
            com.tplink.apps.data.iptv.model.a r4 = (com.tplink.apps.data.iptv.model.a) r4
            com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment$a r2 = com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment.E3
            java.lang.String r4 = r4.v()
            if (r4 != 0) goto L_0x0067
            java.lang.String r4 = ""
        L_0x0067:
            com.tplink.apps.feature.iptv.wan.view.IPTVPortSelectFragment r4 = r2.a(r4)
            com.tplink.apps.feature.iptv.wan.view.f r2 = new com.tplink.apps.feature.iptv.wan.view.f
            r2.<init>(r3)
            r4.F3(r2)
            goto L_0x0082
        L_0x0074:
            com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment$a r4 = com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment.f31893w3
            com.tplink.apps.feature.iptv.wan.view.IPTVPortDeviceFragment r4 = r4.a()
            com.tplink.apps.feature.iptv.wan.view.g r2 = new com.tplink.apps.feature.iptv.wan.view.g
            r2.<init>(r3)
            r4.G3(r2)
        L_0x0082:
            androidx.fragment.app.FragmentManager r3 = r3.getParentFragmentManager()
            kotlin.jvm.internal.f0.o(r3, r1)
            java.lang.String r0 = r0.getSimpleName()
            r4.show(r3, r0)
        L_0x0090:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment.H1(com.tplink.apps.feature.iptv.wan.view.IPTVPortFragment, android.view.View):void");
    }

    /* access modifiers changed from: private */
    public static final void I1(IPTVPortFragment iPTVPortFragment) {
        f0.p(iPTVPortFragment, "this$0");
        iPTVPortFragment.B1().k(iPTVPortFragment.D1().o());
        iPTVPortFragment.C1().o(iPTVPortFragment.B1().f());
    }

    /* access modifiers changed from: private */
    public static final void J1(IPTVPortFragment iPTVPortFragment) {
        f0.p(iPTVPortFragment, "this$0");
        iPTVPortFragment.B1().k(iPTVPortFragment.D1().o());
        iPTVPortFragment.C1().o(iPTVPortFragment.B1().f());
    }

    private final void K1() {
        String str;
        x2.b w02 = new x2.b(requireContext(), b.p.ThemeOverlay_TPDesign_Dialog).B(c.k.common_ok, (DialogInterface.OnClickListener) null);
        if (D1().n() > 1) {
            str = getString(c.C0298c.mp_wl_iptv_lan_ports_count_maximum, Integer.valueOf(D1().n()));
        } else {
            str = getString(c.C0298c.mp_wl_iptv_lan_port_count_maximum);
        }
        w02.n(str).O();
    }

    private final void L1(View view) {
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        new TPPopupMenu(requireContext, view, c.i.mp_menu_remove).l(new h(view, this)).o();
    }

    /* access modifiers changed from: private */
    public static final boolean M1(View view, IPTVPortFragment iPTVPortFragment, MenuItem menuItem) {
        f0.p(view, "$v");
        f0.p(iPTVPortFragment, "this$0");
        Object tag = view.getTag();
        f0.n(tag, "null cannot be cast to non-null type kotlin.Int");
        iPTVPortFragment.B1().j(((Integer) tag).intValue());
        iPTVPortFragment.D1().v(iPTVPortFragment.B1().f());
        iPTVPortFragment.C1().o(iPTVPortFragment.B1().f());
        return true;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        A1();
        D1().p();
        E1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: z1 */
    public h q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        String str;
        h hVar;
        f0.p(layoutInflater, "inflater");
        if (getParentFragment() instanceof TPModalBottomSheet) {
            hVar = h.d(layoutInflater.cloneInContext(new d((Context) requireActivity(), b.p.ThemeOverlay_TPDesign_BottomSheetDialog)), viewGroup, false);
            str = "{\n            val modalI…ntainer, false)\n        }";
        } else {
            hVar = h.d(layoutInflater, viewGroup, false);
            str = "{\n            MpWlFragme…ntainer, false)\n        }";
        }
        f0.o(hVar, str);
        return hVar;
    }
}
