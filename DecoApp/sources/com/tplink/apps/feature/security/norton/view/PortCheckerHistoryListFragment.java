package com.tplink.apps.feature.security.norton.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import com.tplink.apps.data.security.norton.model.g;
import com.tplink.apps.data.security.norton.model.h;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.security.norton.adapter.t;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.apps.feature.security.norton.viewmodel.PortCheckerViewModel;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q8.f;
import x2.b;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J$\u0010\u0012\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0013\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0018\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\r\u001a\u00020\u0016H\u0016J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u001b\u0010!\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/tplink/apps/feature/security/norton/view/PortCheckerHistoryListFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Lq8/f;", "Lkotlin/d1;", "F1", "E1", "G1", "Landroid/view/View;", "v", "", "hostName", "J1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "C1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "o", "Lkotlin/p;", "D1", "()Lcom/tplink/apps/feature/security/norton/viewmodel/PortCheckerViewModel;", "viewModel", "p", "Landroid/view/MenuItem;", "menuClear", "Lcom/tplink/apps/feature/security/norton/adapter/t;", "q", "Lcom/tplink/apps/feature/security/norton/adapter/t;", "adapter", "<init>", "()V", "norton_release"}, k = 1, mv = {1, 7, 1})
@AndroidEntryPoint
public final class PortCheckerHistoryListFragment extends Hilt_PortCheckerHistoryListFragment<f> {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f39814o = FragmentViewModelLazyKt.h(this, n0.d(PortCheckerViewModel.class), new PortCheckerHistoryListFragment$special$$inlined$activityViewModels$default$1(this), new PortCheckerHistoryListFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new PortCheckerHistoryListFragment$special$$inlined$activityViewModels$default$3(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    public MenuItem f39815p;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public t f39816q;

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/apps/feature/security/norton/view/PortCheckerHistoryListFragment$a", "Lcom/tplink/apps/feature/security/norton/adapter/t$a;", "Lcom/tplink/apps/data/security/norton/model/g;", "record", "Lkotlin/d1;", "c", "Landroid/view/View;", "view", "", "hostName", "b", "norton_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements t.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PortCheckerHistoryListFragment f39817a;

        a(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
            this.f39817a = portCheckerHistoryListFragment;
        }

        public void b(@NotNull View view, @NotNull String str) {
            f0.p(view, "view");
            f0.p(str, "hostName");
            this.f39817a.J1(view, str);
        }

        public void c(@NotNull g gVar) {
            f0.p(gVar, "record");
            this.f39817a.D1().setTargetHost(gVar.f());
            androidx.navigation.fragment.f.a(this.f39817a).V(c.C0342c.action_PortCheckerHistoryListFragment_to_PortCheckerScanFragment);
            if (this.f39817a.D1().getTargetHost() != null) {
                this.f39817a.D1().r0(gVar);
            }
        }
    }

    /* access modifiers changed from: private */
    public final PortCheckerViewModel D1() {
        return (PortCheckerViewModel) this.f39814o.getValue();
    }

    private final void E1() {
        ArrayList<g> d10;
        t tVar;
        D1().H();
        t tVar2 = new t();
        this.f39816q = tVar2;
        tVar2.j(new a(this));
        MenuItem menuItem = this.f39815p;
        ArrayList<g> arrayList = null;
        boolean z10 = true;
        if (menuItem != null) {
            h f10 = D1().R().f();
            ArrayList<g> d11 = f10 != null ? f10.d() : null;
            menuItem.setEnabled(!(d11 == null || d11.isEmpty()));
        }
        ((f) N0()).f51664c.setVisibility(8);
        ((f) N0()).f51666e.setVisibility(8);
        h f11 = D1().R().f();
        if (f11 != null) {
            arrayList = f11.d();
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z10 = false;
        }
        if (!z10) {
            h f12 = D1().R().f();
            if (!(f12 == null || (d10 = f12.d()) == null || (tVar = this.f39816q) == null)) {
                tVar.i(d10);
            }
            ((f) N0()).f51664c.setVisibility(8);
            ((f) N0()).f51666e.setVisibility(0);
        }
        ((f) N0()).f51666e.setAdapter(this.f39816q);
    }

    private final void F1() {
        setHasOptionsMenu(true);
        this.f39816q = new t();
        ((f) N0()).f51666e.setAdapter(this.f39816q);
        ((f) N0()).f51667f.f22378b.setTitle(c.k.common_history);
        j1(((f) N0()).f51667f.f22378b);
    }

    private final void G1() {
        b bVar = new b(requireContext());
        bVar.d(false);
        bVar.m(c.g.mp_hs_security_norton_clear_history);
        bVar.B(c.k.common_clear, new v0(this));
        bVar.s(getString(c.k.common_cancel), new w0());
        bVar.O();
    }

    /* access modifiers changed from: private */
    public static final void H1(PortCheckerHistoryListFragment portCheckerHistoryListFragment, DialogInterface dialogInterface, int i10) {
        f0.p(portCheckerHistoryListFragment, "this$0");
        portCheckerHistoryListFragment.D1().z();
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void I1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    /* access modifiers changed from: private */
    public final void J1(View view, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireContext, view);
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireContext2, arrayList)).o(new u0(this, str)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void K1(PortCheckerHistoryListFragment portCheckerHistoryListFragment, String str, AdapterView adapterView, View view, int i10, long j10) {
        f0.p(portCheckerHistoryListFragment, "this$0");
        f0.p(str, "$hostName");
        portCheckerHistoryListFragment.D1().D(str);
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void M1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static final /* synthetic */ f z1(PortCheckerHistoryListFragment portCheckerHistoryListFragment) {
        return (f) portCheckerHistoryListFragment.N0();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: C1 */
    public f q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        f d10 = f.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(\n            inf…          false\n        )");
        return d10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        F1();
        E1();
        D1().R().j(getViewLifecycleOwner(), new s0(new PortCheckerHistoryListFragment$subscribeViewModel$1(this)));
        SingleLiveEvent<Boolean> L = D1().L();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        L.j(viewLifecycleOwner, new t0(new PortCheckerHistoryListFragment$subscribeViewModel$2(this)));
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        menuInflater.inflate(c.e.mp_hs_security_norton_tools_menu_clear, menu);
        MenuItem findItem = menu.findItem(c.C0342c.menu_clear);
        this.f39815p = findItem;
        if (findItem != null) {
            t tVar = this.f39816q;
            boolean z10 = false;
            if ((tVar != null ? tVar.getItemCount() : 0) > 0) {
                z10 = true;
            }
            findItem.setEnabled(z10);
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() != c.C0342c.menu_clear) {
            return super.onOptionsItemSelected(menuItem);
        }
        G1();
        return true;
    }
}
