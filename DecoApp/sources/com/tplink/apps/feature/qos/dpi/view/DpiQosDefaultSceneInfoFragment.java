package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosAppSelectedEmptyAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.DpiQosFrequentlyAppAdapter;
import com.tplink.apps.feature.qos.dpi.adapter.l;
import com.tplink.apps.feature.qos.dpi.adapter.u;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.apps.feature.qos.dpi.bean.b;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.topbar.TPMaterialToolBar;
import java.util.ArrayList;
import java.util.List;
import k8.e;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.c;
import sb.d;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b:\u0010;J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\bH\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0012\u0010\u000f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J$\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u0015\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0018\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0014R\u001b\u0010$\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0002¢\u0006\f\n\u0004\b&\u0010!\u001a\u0004\b'\u0010(R\u001e\u0010-\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosDefaultSceneInfoFragment;", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment;", "Lk8/e;", "Lkotlin/d1;", "K1", "P1", "S1", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "N1", "removedApp", "O1", "J1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "I1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "Q0", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "o", "Lkotlin/p;", "L1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "p", "M1", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "", "q", "Ljava/util/List;", "mSelectedAppList", "Lcom/tplink/apps/feature/qos/dpi/adapter/l;", "r", "Lcom/tplink/apps/feature/qos/dpi/adapter/l;", "mApplyAdapter", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter;", "s", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosFrequentlyAppAdapter;", "mSelectedAppAdapter", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter;", "t", "Lcom/tplink/apps/feature/qos/dpi/adapter/DpiQosAppSelectedEmptyAdapter;", "mAppEmptyAdapter", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosDefaultSceneInfoFragment extends DpiQosBaseFragment<e> {

    /* renamed from: u  reason: collision with root package name */
    private static c f38464u;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f38465o = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final p f38466p = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$4(this), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new DpiQosDefaultSceneInfoFragment$special$$inlined$activityViewModels$default$6(this));
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public List<SceneAppMetadata> f38467q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private l f38468r;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    public DpiQosFrequentlyAppAdapter f38469s;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    public DpiQosAppSelectedEmptyAdapter f38470t;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosDefaultSceneInfoFragment$a", "Lcom/tplink/apps/feature/qos/dpi/adapter/l$a;", "Lkotlin/d1;", "b", "c", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements l.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DpiQosDefaultSceneInfoFragment f38471a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ConcatAdapter f38472b;

        a(DpiQosDefaultSceneInfoFragment dpiQosDefaultSceneInfoFragment, ConcatAdapter concatAdapter) {
            this.f38471a = dpiQosDefaultSceneInfoFragment;
            this.f38472b = concatAdapter;
        }

        public void a() {
            this.f38471a.S1();
        }

        public void b() {
            com.tplink.apps.data.qos.dpi.model.c w10 = this.f38471a.M1().w();
            if (w10 != null) {
                w10.E(Boolean.TRUE);
            }
            this.f38471a.J1();
            DpiQosFrequentlyAppAdapter F1 = this.f38471a.f38469s;
            if (F1 != null) {
                this.f38472b.i(F1);
            }
            DpiQosAppSelectedEmptyAdapter D1 = this.f38471a.f38470t;
            if (D1 != null) {
                D1.g(false);
            }
        }

        public void c() {
            com.tplink.apps.data.qos.dpi.model.c w10 = this.f38471a.M1().w();
            if (w10 != null) {
                w10.E(Boolean.FALSE);
            }
            this.f38471a.J1();
            DpiQosFrequentlyAppAdapter F1 = this.f38471a.f38469s;
            if (F1 != null) {
                this.f38472b.f(F1);
            }
            DpiQosAppSelectedEmptyAdapter D1 = this.f38471a.f38470t;
            if (D1 != null) {
                List G1 = this.f38471a.f38467q;
                f0.m(G1);
                D1.g(G1.isEmpty());
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0049, code lost:
        if (((r1 == null || (r1 = r1.u()) == null || !(r1.isEmpty() ^ true)) ? false : true) != false) goto L_0x004b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0019, code lost:
        r1 = r1.v();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void J1() {
        /*
            r4 = this;
            android.view.MenuItem r0 = r4.s1()
            if (r0 != 0) goto L_0x0007
            goto L_0x004f
        L_0x0007:
            boolean r1 = r4.Q0()
            r2 = 0
            if (r1 == 0) goto L_0x004c
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r1 = r4.M1()
            com.tplink.apps.data.qos.dpi.model.c r1 = r1.w()
            r3 = 1
            if (r1 == 0) goto L_0x002a
            java.util.List r1 = r1.v()
            if (r1 == 0) goto L_0x002a
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 != r3) goto L_0x002a
            r1 = r3
            goto L_0x002b
        L_0x002a:
            r1 = r2
        L_0x002b:
            if (r1 != 0) goto L_0x004b
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r1 = r4.M1()
            com.tplink.apps.data.qos.dpi.model.c r1 = r1.w()
            if (r1 == 0) goto L_0x0048
            java.util.List r1 = r1.u()
            if (r1 == 0) goto L_0x0048
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r3
            if (r1 != r3) goto L_0x0048
            r1 = r3
            goto L_0x0049
        L_0x0048:
            r1 = r2
        L_0x0049:
            if (r1 == 0) goto L_0x004c
        L_0x004b:
            r2 = r3
        L_0x004c:
            r0.setEnabled(r2)
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosDefaultSceneInfoFragment.J1():void");
    }

    private final void K1() {
        com.tplink.apps.data.qos.dpi.model.c w10 = M1().w();
        if (w10 != null) {
            SceneModeAdapterInfo v10 = M1().v();
            w10.E(v10 != null ? Boolean.valueOf(v10.isAllAppApply()) : null);
        }
    }

    private final DpiQosAppViewModel L1() {
        return (DpiQosAppViewModel) this.f38465o.getValue();
    }

    /* access modifiers changed from: private */
    public final DpiQosModifyViewModel M1() {
        return (DpiQosModifyViewModel) this.f38466p.getValue();
    }

    private final List<SceneAppMetadata> N1() {
        List<String> list;
        List<String> u10;
        DpiQosAppViewModel L1 = L1();
        com.tplink.apps.data.qos.dpi.model.c w10 = M1().w();
        List<String> list2 = null;
        if (w10 == null || (list = w10.v()) == null) {
            SceneModeAdapterInfo v10 = M1().v();
            list = v10 != null ? v10.getCategoryList() : null;
        }
        com.tplink.apps.data.qos.dpi.model.c w11 = M1().w();
        if (w11 == null || (u10 = w11.u()) == null) {
            SceneModeAdapterInfo v11 = M1().v();
            if (v11 != null) {
                list2 = v11.getAppList();
            }
        } else {
            list2 = u10;
        }
        return L1.H(list, list2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000c, code lost:
        r0 = r0.u();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void O1(com.tplink.apps.data.qos.dpi.model.SceneAppMetadata r7) {
        /*
            r6 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x001e
            java.util.List r0 = r0.u()
            if (r0 == 0) goto L_0x001e
            java.lang.String r3 = r7.getAppId()
            boolean r0 = r0.contains(r3)
            if (r0 != r1) goto L_0x001e
            r0 = r1
            goto L_0x001f
        L_0x001e:
            r0 = r2
        L_0x001f:
            java.lang.String r3 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>"
            r4 = 0
            if (r0 == 0) goto L_0x0040
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0032
            java.util.List r4 = r0.u()
        L_0x0032:
            kotlin.jvm.internal.f0.n(r4, r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            java.lang.String r7 = r7.getAppId()
            r4.remove(r7)
            goto L_0x00b8
        L_0x0040:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x005b
            java.util.List r0 = r0.v()
            if (r0 == 0) goto L_0x005b
            java.lang.String r5 = r7.getCategoryId()
            boolean r0 = r0.contains(r5)
            if (r0 != r1) goto L_0x005b
            goto L_0x005c
        L_0x005b:
            r1 = r2
        L_0x005c:
            if (r1 == 0) goto L_0x00b8
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r6.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x006d
            java.util.List r0 = r0.v()
            goto L_0x006e
        L_0x006d:
            r0 = r4
        L_0x006e:
            kotlin.jvm.internal.f0.n(r0, r3)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.String r1 = r7.getCategoryId()
            r0.remove(r1)
            java.util.ArrayList r0 = new java.util.ArrayList
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r1 = r6.L1()
            java.lang.String r2 = r7.getCategoryId()
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r1 = r1.K(r2)
            if (r1 == 0) goto L_0x008f
            java.util.List r1 = r1.getAppIdList()
            goto L_0x0090
        L_0x008f:
            r1 = r4
        L_0x0090:
            if (r1 != 0) goto L_0x0096
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0096:
            java.util.Collection r1 = (java.util.Collection) r1
            r0.<init>(r1)
            java.lang.String r7 = r7.getAppId()
            r0.remove(r7)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r7 = r6.M1()
            com.tplink.apps.data.qos.dpi.model.c r7 = r7.w()
            if (r7 == 0) goto L_0x00b0
            java.util.List r4 = r7.u()
        L_0x00b0:
            kotlin.jvm.internal.f0.n(r4, r3)
            java.util.ArrayList r4 = (java.util.ArrayList) r4
            r4.addAll(r0)
        L_0x00b8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosDefaultSceneInfoFragment.O1(com.tplink.apps.data.qos.dpi.model.SceneAppMetadata):void");
    }

    private final void P1() {
        this.f38467q = CollectionsKt___CollectionsKt.T5(N1());
        ConcatAdapter.Config a10 = new ConcatAdapter.Config.a().b(true).a();
        f0.o(a10, "Builder().setIsolateViewTypes(true).build()");
        boolean z10 = false;
        ConcatAdapter concatAdapter = new ConcatAdapter(a10, (RecyclerView.Adapter<? extends RecyclerView.a0>[]) new RecyclerView.Adapter[0]);
        com.tplink.apps.data.qos.dpi.model.c w10 = M1().w();
        boolean g10 = w10 != null ? f0.g(w10.C(), Boolean.TRUE) : false;
        DpiQosAppViewModel L1 = L1();
        SceneModeAdapterInfo v10 = M1().v();
        List<String> list = null;
        b a11 = com.tplink.apps.feature.qos.dpi.bean.a.a(v10 != null ? v10.getSceneMode() : null);
        List<String> f10 = a11 != null ? a11.f() : null;
        SceneModeAdapterInfo v11 = M1().v();
        b a12 = com.tplink.apps.feature.qos.dpi.bean.a.a(v11 != null ? v11.getSceneMode() : null);
        if (a12 != null) {
            list = a12.e();
        }
        int D = L1.D(f10, list);
        List<SceneAppMetadata> list2 = this.f38467q;
        f0.m(list2);
        l lVar = new l(g10, D, list2.size());
        this.f38468r = lVar;
        f0.m(lVar);
        lVar.l(new a(this, concatAdapter));
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = new DpiQosAppSelectedEmptyAdapter();
        this.f38470t = dpiQosAppSelectedEmptyAdapter;
        f0.m(dpiQosAppSelectedEmptyAdapter);
        dpiQosAppSelectedEmptyAdapter.f(new e0(this));
        List<SceneAppMetadata> list3 = this.f38467q;
        f0.m(list3);
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter = new DpiQosFrequentlyAppAdapter(list3, false);
        this.f38469s = dpiQosFrequentlyAppAdapter;
        f0.m(dpiQosFrequentlyAppAdapter);
        dpiQosFrequentlyAppAdapter.i(new f0(this));
        l lVar2 = this.f38468r;
        f0.m(lVar2);
        concatAdapter.f(lVar2);
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter2 = this.f38470t;
        f0.m(dpiQosAppSelectedEmptyAdapter2);
        concatAdapter.f(dpiQosAppSelectedEmptyAdapter2);
        com.tplink.apps.data.qos.dpi.model.c w11 = M1().w();
        if (w11 != null) {
            z10 = f0.g(w11.C(), Boolean.FALSE);
        }
        if (z10) {
            DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter2 = this.f38469s;
            f0.m(dpiQosFrequentlyAppAdapter2);
            concatAdapter.f(dpiQosFrequentlyAppAdapter2);
        }
        RecyclerView recyclerView = ((e) N0()).f48428b;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 3);
        u.a(gridLayoutManager, new DpiQosDefaultSceneInfoFragment$initView$4$1(concatAdapter));
        recyclerView.setLayoutManager(gridLayoutManager);
        ((e) N0()).f48428b.setAdapter(concatAdapter);
    }

    /* access modifiers changed from: private */
    public static final void Q1(DpiQosDefaultSceneInfoFragment dpiQosDefaultSceneInfoFragment, View view) {
        if (f38464u == null) {
            f38464u = new c();
        }
        if (!f38464u.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosDefaultSceneInfoFragment", "initView$lambda$0", new Object[]{view}))) {
            f0.p(dpiQosDefaultSceneInfoFragment, "this$0");
            dpiQosDefaultSceneInfoFragment.S1();
        }
    }

    /* access modifiers changed from: private */
    public static final void R1(DpiQosDefaultSceneInfoFragment dpiQosDefaultSceneInfoFragment, View view) {
        if (f38464u == null) {
            f38464u = new c();
        }
        if (!f38464u.b(d.b("com/tplink/apps/feature/qos/dpi/view/DpiQosDefaultSceneInfoFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(dpiQosDefaultSceneInfoFragment, "this$0");
            DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = dpiQosDefaultSceneInfoFragment.f38470t;
            if (dpiQosAppSelectedEmptyAdapter != null) {
                List<SceneAppMetadata> list = dpiQosDefaultSceneInfoFragment.f38467q;
                f0.m(list);
                dpiQosAppSelectedEmptyAdapter.g(list.isEmpty());
            }
            l lVar = dpiQosDefaultSceneInfoFragment.f38468r;
            if (lVar != null) {
                List<SceneAppMetadata> list2 = dpiQosDefaultSceneInfoFragment.f38467q;
                f0.m(list2);
                lVar.m(list2.size());
            }
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.data.qos.dpi.model.SceneAppMetadata");
            dpiQosDefaultSceneInfoFragment.O1((SceneAppMetadata) tag);
            dpiQosDefaultSceneInfoFragment.J1();
        }
    }

    /* access modifiers changed from: private */
    public final void S1() {
        L1().Q().clear();
        ArrayList<String> Q = L1().Q();
        com.tplink.apps.data.qos.dpi.model.c w10 = M1().w();
        List<String> list = null;
        List<String> v10 = w10 != null ? w10.v() : null;
        if (v10 == null) {
            v10 = CollectionsKt__CollectionsKt.F();
        }
        Q.addAll(v10);
        L1().P().clear();
        ArrayList<String> P = L1().P();
        com.tplink.apps.data.qos.dpi.model.c w11 = M1().w();
        if (w11 != null) {
            list = w11.u();
        }
        if (list == null) {
            list = CollectionsKt__CollectionsKt.F();
        }
        P.addAll(list);
        DpiQosInitContainerFragment a10 = DpiQosInitContainerFragment.E3.a(c.f.nav_qos_app_select_graph, true);
        a10.W3(new g0(this));
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, DpiQosInitContainerFragment.class.getSimpleName());
    }

    /* access modifiers changed from: private */
    public static final void T1(DpiQosDefaultSceneInfoFragment dpiQosDefaultSceneInfoFragment, TPModalBottomSheet tPModalBottomSheet) {
        com.tplink.apps.data.qos.dpi.model.c w10;
        com.tplink.apps.data.qos.dpi.model.c w11;
        f0.p(dpiQosDefaultSceneInfoFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        com.tplink.apps.data.qos.dpi.model.c w12 = dpiQosDefaultSceneInfoFragment.M1().w();
        List<String> list = null;
        if ((w12 != null ? w12.v() : null) == null && (w11 = dpiQosDefaultSceneInfoFragment.M1().w()) != null) {
            SceneModeAdapterInfo v10 = dpiQosDefaultSceneInfoFragment.M1().v();
            List<String> categoryList = v10 != null ? v10.getCategoryList() : null;
            if (categoryList == null) {
                categoryList = CollectionsKt__CollectionsKt.F();
            }
            w11.G(new ArrayList(categoryList));
        }
        com.tplink.apps.data.qos.dpi.model.c w13 = dpiQosDefaultSceneInfoFragment.M1().w();
        if ((w13 != null ? w13.u() : null) == null && (w10 = dpiQosDefaultSceneInfoFragment.M1().w()) != null) {
            SceneModeAdapterInfo v11 = dpiQosDefaultSceneInfoFragment.M1().v();
            List<String> appList = v11 != null ? v11.getAppList() : null;
            if (appList == null) {
                appList = CollectionsKt__CollectionsKt.F();
            }
            w10.F(new ArrayList(appList));
        }
        com.tplink.apps.data.qos.dpi.model.c w14 = dpiQosDefaultSceneInfoFragment.M1().w();
        if (w14 != null) {
            com.tplink.apps.data.qos.dpi.model.c w15 = dpiQosDefaultSceneInfoFragment.M1().w();
            List<String> v12 = w15 != null ? w15.v() : null;
            if (v12 == null) {
                v12 = CollectionsKt__CollectionsKt.F();
            }
            w14.G(CollectionsKt___CollectionsKt.T5(CollectionsKt___CollectionsKt.X5(v12, dpiQosDefaultSceneInfoFragment.L1().Q())));
        }
        com.tplink.apps.data.qos.dpi.model.c w16 = dpiQosDefaultSceneInfoFragment.M1().w();
        if (w16 != null) {
            com.tplink.apps.data.qos.dpi.model.c w17 = dpiQosDefaultSceneInfoFragment.M1().w();
            if (w17 != null) {
                list = w17.u();
            }
            if (list == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
            w16.F(CollectionsKt___CollectionsKt.T5(CollectionsKt___CollectionsKt.X5(list, dpiQosDefaultSceneInfoFragment.L1().P())));
        }
        List<SceneAppMetadata> T5 = CollectionsKt___CollectionsKt.T5(dpiQosDefaultSceneInfoFragment.N1());
        dpiQosDefaultSceneInfoFragment.f38467q = T5;
        l lVar = dpiQosDefaultSceneInfoFragment.f38468r;
        if (lVar != null) {
            f0.m(T5);
            lVar.m(T5.size());
        }
        DpiQosFrequentlyAppAdapter dpiQosFrequentlyAppAdapter = dpiQosDefaultSceneInfoFragment.f38469s;
        if (dpiQosFrequentlyAppAdapter != null) {
            List<SceneAppMetadata> list2 = dpiQosDefaultSceneInfoFragment.f38467q;
            f0.m(list2);
            dpiQosFrequentlyAppAdapter.j(list2);
        }
        DpiQosAppSelectedEmptyAdapter dpiQosAppSelectedEmptyAdapter = dpiQosDefaultSceneInfoFragment.f38470t;
        if (dpiQosAppSelectedEmptyAdapter != null) {
            List<SceneAppMetadata> list3 = dpiQosDefaultSceneInfoFragment.f38467q;
            f0.m(list3);
            dpiQosAppSelectedEmptyAdapter.g(list3.isEmpty());
        }
        dpiQosDefaultSceneInfoFragment.J1();
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: I1 */
    public e q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        K1();
        e d10 = e.d(layoutInflater, viewGroup, false);
        f0.o(d10, "inflate(inflater, container, false)");
        TPMaterialToolBar tPMaterialToolBar = d10.f48429c.f22378b;
        SceneModeAdapterInfo v10 = M1().v();
        tPMaterialToolBar.setTitle(v10 != null ? v10.getSceneName() : null);
        j1(d10.f48429c.f22378b);
        return d10;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x012b, code lost:
        if (r3 != false) goto L_0x012d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q0() {
        /*
            r5 = this;
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r0 = r0.v()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isAllAppApply()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r2 = r5.M1()
            com.tplink.apps.data.qos.dpi.model.c r2 = r2.w()
            if (r2 == 0) goto L_0x0024
            java.lang.Boolean r2 = r2.C()
            goto L_0x0025
        L_0x0024:
            r2 = r1
        L_0x0025:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            if (r0 != 0) goto L_0x002d
            return r2
        L_0x002d:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r0 = r0.v()
            r3 = 0
            if (r0 == 0) goto L_0x0040
            boolean r0 = r0.isAllAppApply()
            if (r0 != 0) goto L_0x0040
            r0 = r2
            goto L_0x0041
        L_0x0040:
            r0 = r3
        L_0x0041:
            if (r0 == 0) goto L_0x012e
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x0052
            java.util.List r0 = r0.v()
            goto L_0x0053
        L_0x0052:
            r0 = r1
        L_0x0053:
            if (r0 != 0) goto L_0x0059
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0059:
            int r0 = r0.size()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x006c
            java.util.List r4 = r4.getCategoryList()
            goto L_0x006d
        L_0x006c:
            r4 = r1
        L_0x006d:
            if (r4 != 0) goto L_0x0073
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0073:
            int r4 = r4.size()
            if (r0 != r4) goto L_0x012d
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x00b6
            java.util.List r0 = r0.v()
            if (r0 == 0) goto L_0x00b6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x009a
            java.util.List r4 = r4.getCategoryList()
            goto L_0x009b
        L_0x009a:
            r4 = r1
        L_0x009b:
            if (r4 != 0) goto L_0x00a1
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00a1:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Set r4 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r4)
            java.util.Set r0 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r0, r4)
            if (r0 == 0) goto L_0x00b6
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x00b6
            r0 = r2
            goto L_0x00b7
        L_0x00b6:
            r0 = r3
        L_0x00b7:
            if (r0 == 0) goto L_0x00bb
            goto L_0x012d
        L_0x00bb:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x00ca
            java.util.List r0 = r0.u()
            goto L_0x00cb
        L_0x00ca:
            r0 = r1
        L_0x00cb:
            if (r0 != 0) goto L_0x00d1
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00d1:
            int r0 = r0.size()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x00e4
            java.util.List r4 = r4.getAppList()
            goto L_0x00e5
        L_0x00e4:
            r4 = r1
        L_0x00e5:
            if (r4 != 0) goto L_0x00eb
            java.util.List r4 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x00eb:
            int r4 = r4.size()
            if (r0 != r4) goto L_0x012d
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r0 = r5.M1()
            com.tplink.apps.data.qos.dpi.model.c r0 = r0.w()
            if (r0 == 0) goto L_0x012b
            java.util.List r0 = r0.u()
            if (r0 == 0) goto L_0x012b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r4 = r5.M1()
            com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo r4 = r4.v()
            if (r4 == 0) goto L_0x0111
            java.util.List r1 = r4.getAppList()
        L_0x0111:
            if (r1 != 0) goto L_0x0117
            java.util.List r1 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x0117:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r1)
            java.util.Set r0 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r0, r1)
            if (r0 == 0) goto L_0x012b
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ r2
            if (r0 != r2) goto L_0x012b
            r3 = r2
        L_0x012b:
            if (r3 == 0) goto L_0x012e
        L_0x012d:
            return r2
        L_0x012e:
            boolean r0 = super.Q0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosDefaultSceneInfoFragment.Q0():boolean");
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        super.l1(bundle);
        P1();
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
        J1();
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_save) {
            t1().p0(M1().w());
        }
        return super.onOptionsItemSelected(menuItem);
    }
}
