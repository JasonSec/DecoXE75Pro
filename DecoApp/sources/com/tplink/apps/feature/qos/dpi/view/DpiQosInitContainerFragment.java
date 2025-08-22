package com.tplink.apps.feature.qos.dpi.view;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.x;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.apps.feature.qos.dpi.view.DpiQosBaseFragment;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel;
import com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.List;
import k8.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b0\u00101J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0010\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u001a\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\u0012\u0010\u0012\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014J\b\u0010\u0014\u001a\u00020\u0013H\u0014J\u0010\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b)\u0010\u001a\u001a\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosInitContainerFragment;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Lk8/m0;", "", "", "R3", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Lkotlin/d1;", "V3", "M3", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "L2", "Landroid/view/View;", "container", "O3", "q3", "", "m", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "l", "W3", "Landroidx/navigation/NavController;", "x2", "Lkotlin/p;", "g0", "()Landroidx/navigation/NavController;", "navController", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "y2", "T3", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosCreateViewModel;", "mCreateViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "O2", "U3", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosModifyViewModel;", "mModifyViewModel", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "V2", "S3", "()Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosAppViewModel;", "mAppViewModel", "w3", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet$b;", "mEndActionListener", "<init>", "()V", "E3", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class DpiQosInitContainerFragment extends Hilt_DpiQosInitContainerFragment<m0> {
    @NotNull
    public static final a E3 = new a((u) null);
    @NotNull
    private static final String E4 = "tag_app_select_in_category";
    @NotNull
    private static final String M3 = "tag_navigation_res";
    @NotNull
    private final p O2 = FragmentViewModelLazyKt.h(this, n0.d(DpiQosModifyViewModel.class), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$1(this), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$3(this));
    @NotNull
    private final p V2 = FragmentViewModelLazyKt.h(this, n0.d(DpiQosAppViewModel.class), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$4(this), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$5((gm.a) null, this), new DpiQosInitContainerFragment$special$$inlined$activityViewModels$default$6(this));
    @Nullable

    /* renamed from: w3  reason: collision with root package name */
    private TPModalBottomSheet.b f38473w3;
    @NotNull

    /* renamed from: x2  reason: collision with root package name */
    private final p f38474x2 = r.a(new DpiQosInitContainerFragment$navController$2(this));
    @NotNull

    /* renamed from: y2  reason: collision with root package name */
    private final p f38475y2 = r.a(new DpiQosInitContainerFragment$mCreateViewModel$2(this));

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\t\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/view/DpiQosInitContainerFragment$a;", "", "", "navigationRes", "", "appSelectInCategory", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosInitContainerFragment;", "a", "", "TAG_APP_SELECT_IN_CATEGORY", "Ljava/lang/String;", "TAG_NAVIGATION_RES", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ DpiQosInitContainerFragment b(a aVar, int i10, boolean z10, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z10 = false;
            }
            return aVar.a(i10, z10);
        }

        @NotNull
        public final DpiQosInitContainerFragment a(int i10, boolean z10) {
            Bundle bundle = new Bundle();
            bundle.putInt(DpiQosInitContainerFragment.M3, i10);
            bundle.putBoolean(DpiQosInitContainerFragment.E4, z10);
            DpiQosInitContainerFragment dpiQosInitContainerFragment = new DpiQosInitContainerFragment();
            dpiQosInitContainerFragment.setArguments(bundle);
            return dpiQosInitContainerFragment;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/qos/dpi/view/DpiQosInitContainerFragment$b", "Lcom/tplink/apps/feature/qos/dpi/view/DpiQosBaseFragment$a;", "", "a", "()Ljava/lang/Integer;", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements DpiQosBaseFragment.a {
        b() {
        }

        @NotNull
        public Integer a() {
            return Integer.valueOf(b.p.ThemeOverlay_TPDesign_BottomSheetDialog);
        }
    }

    private final void M3(FragmentManager fragmentManager) {
        fragmentManager.o(new j0());
    }

    /* access modifiers changed from: private */
    public static final void N3(FragmentManager fragmentManager, Fragment fragment) {
        f0.p(fragmentManager, "<anonymous parameter 0>");
        f0.p(fragment, "fragment");
        if (fragment instanceof DpiQosBaseFragment) {
            ((DpiQosBaseFragment) fragment).u1(new b());
        }
    }

    /* access modifiers changed from: private */
    public static final void P3(DpiQosInitContainerFragment dpiQosInitContainerFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(dpiQosInitContainerFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        dpiQosInitContainerFragment.m();
    }

    /* access modifiers changed from: private */
    public static final void Q3(DpiQosInitContainerFragment dpiQosInitContainerFragment, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(dpiQosInitContainerFragment, "this$0");
        f0.p(tPModalBottomSheet, "it");
        dpiQosInitContainerFragment.T3().b0().n(Boolean.TRUE);
        TPModalBottomSheet.b bVar = dpiQosInitContainerFragment.f38473w3;
        if (bVar != null) {
            bVar.i0(tPModalBottomSheet);
        }
    }

    private final List<String> R3() {
        List<String> list;
        List<String> list2;
        c w10 = U3().w();
        List<String> list3 = null;
        if (w10 == null || (list = w10.u()) == null) {
            c y10 = U3().y();
            list = y10 != null ? y10.u() : null;
            if (list == null) {
                list = CollectionsKt__CollectionsKt.F();
            }
        }
        ArrayList arrayList = new ArrayList(list);
        c w11 = U3().w();
        if (w11 == null || (list2 = w11.v()) == null) {
            c y11 = U3().y();
            if (y11 != null) {
                list3 = y11.v();
            }
            list2 = list3 == null ? CollectionsKt__CollectionsKt.F() : list3;
        }
        for (String J : list2) {
            arrayList.addAll(S3().J(J));
        }
        return arrayList;
    }

    private final DpiQosAppViewModel S3() {
        return (DpiQosAppViewModel) this.V2.getValue();
    }

    private final DpiQosCreateViewModel T3() {
        return (DpiQosCreateViewModel) this.f38475y2.getValue();
    }

    private final DpiQosModifyViewModel U3() {
        return (DpiQosModifyViewModel) this.O2.getValue();
    }

    private final void V3(FragmentManager fragmentManager) {
        List<Fragment> I0 = fragmentManager.I0();
        f0.o(I0, "fragmentManager.fragments");
        for (Fragment next : I0) {
            if (next instanceof NavHostFragment) {
                FragmentManager childFragmentManager = ((NavHostFragment) next).getChildFragmentManager();
                f0.o(childFragmentManager, "child.childFragmentManager");
                V3(childFragmentManager);
            } else {
                M3(fragmentManager);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void X3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Y3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void a4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c4(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final NavController g0() {
        return (NavController) this.f38474x2.getValue();
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.d.sheet_dpi_qos_init_container));
        setCancelable(false);
        a2(false);
        R1(false);
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        b2(new h0(this));
        V1(new i0(this));
    }

    /* JADX WARNING: type inference failed for: r6v15, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r6v16, types: [java.util.List] */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0129 A[SYNTHETIC] */
    @org.jetbrains.annotations.NotNull
    /* renamed from: O3 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k8.m0 G2(@org.jetbrains.annotations.NotNull android.view.View r14, @org.jetbrains.annotations.Nullable android.os.Bundle r15) {
        /*
            r13 = this;
            java.lang.String r15 = "container"
            kotlin.jvm.internal.f0.p(r14, r15)
            android.os.Bundle r15 = r13.requireArguments()
            java.lang.String r0 = "tag_navigation_res"
            r1 = 0
            int r15 = r15.getInt(r0, r1)
            androidx.navigation.NavController r0 = r13.g0()
            androidx.navigation.g0 r0 = r0.M()
            androidx.navigation.NavGraph r0 = r0.b(r15)
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            int r3 = com.tplink.apps.feature.qos.dpi.c.f.nav_qos_app_select_graph
            java.lang.String r4 = ""
            java.lang.String r5 = "requireContext()"
            r6 = 0
            r7 = 1
            if (r15 != r3) goto L_0x00f8
            android.os.Bundle r15 = r13.requireArguments()
            java.lang.String r3 = "tag_app_select_in_category"
            boolean r15 = r15.getBoolean(r3)
            if (r15 == 0) goto L_0x00f1
            int r15 = com.tplink.apps.feature.qos.dpi.c.C0337c.fragment_qos_app
            r0.u0(r15)
            com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean r15 = new com.tplink.apps.feature.qos.dpi.bean.CategoryAndAppBean
            r15.<init>()
            int r3 = com.tplink.apps.feature.qos.dpi.c.g.qos_multi_apps
            java.lang.Object[] r8 = new java.lang.Object[r7]
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r9 = r13.U3()
            android.content.Context r10 = r13.requireContext()
            kotlin.jvm.internal.f0.o(r10, r5)
            java.lang.String r5 = r9.x(r10)
            r8[r1] = r5
            java.lang.String r3 = r13.getString(r3, r8)
            java.lang.String r5 = "getString(R.string.qos_m…neName(requireContext()))"
            kotlin.jvm.internal.f0.o(r3, r5)
            r15.setCategoryName(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r5 = r13.S3()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r8 = r13.U3()
            com.tplink.apps.data.qos.dpi.model.c r8 = r8.y()
            if (r8 == 0) goto L_0x007a
            java.lang.String r8 = r8.y()
            goto L_0x007b
        L_0x007a:
            r8 = r6
        L_0x007b:
            java.util.List r5 = r5.F(r8)
            r15.setAppIdList(r5)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r5 = r13.U3()
            com.tplink.apps.data.qos.dpi.model.c r5 = r5.w()
            if (r5 == 0) goto L_0x0097
            java.lang.Boolean r5 = r5.C()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r8)
            goto L_0x0098
        L_0x0097:
            r5 = r1
        L_0x0098:
            if (r5 == 0) goto L_0x00c9
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r5 = r13.S3()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosModifyViewModel r8 = r13.U3()
            com.tplink.apps.data.qos.dpi.model.c r8 = r8.y()
            if (r8 == 0) goto L_0x00ac
            java.lang.String r6 = r8.y()
        L_0x00ac:
            java.util.List r5 = r5.F(r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r6 = r13.R3()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Set r6 = kotlin.collections.CollectionsKt___CollectionsKt.V5(r6)
            java.util.Set r5 = kotlin.collections.CollectionsKt___CollectionsKt.q5(r5, r6)
            java.util.List r5 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r5)
            java.util.Collection r5 = (java.util.Collection) r5
            r3.addAll(r5)
        L_0x00c9:
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r5 = r13.S3()
            java.lang.String[] r6 = new java.lang.String[r7]
            java.lang.String r7 = r15.getCategoryId()
            if (r7 != 0) goto L_0x00d6
            goto L_0x00d7
        L_0x00d6:
            r4 = r7
        L_0x00d7:
            r6[r1] = r4
            java.util.ArrayList r1 = kotlin.collections.CollectionsKt__CollectionsKt.s(r6)
            java.util.List r1 = r5.H(r1, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = kotlin.collections.CollectionsKt___CollectionsKt.l5(r1)
            r15.setAppList(r1)
            java.lang.String r1 = "DpiCategoryAndAppBean"
            r2.putSerializable(r1, r15)
            goto L_0x01a6
        L_0x00f1:
            int r15 = com.tplink.apps.feature.qos.dpi.c.C0337c.fragment_select_category
            r0.u0(r15)
            goto L_0x01a6
        L_0x00f8:
            int r3 = com.tplink.apps.feature.qos.dpi.c.f.nav_qos_scene_init_graph
            if (r15 != r3) goto L_0x01a6
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r15 = r13.T3()
            android.content.Context r3 = r13.requireContext()
            kotlin.jvm.internal.f0.o(r3, r5)
            r15.i0(r3)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r15 = r13.S3()
            com.tplink.apps.data.qos.dpi.model.b r15 = r15.j()
            if (r15 == 0) goto L_0x0118
            java.util.List r6 = r15.a()
        L_0x0118:
            if (r6 != 0) goto L_0x011e
            java.util.List r6 = kotlin.collections.CollectionsKt__CollectionsKt.F()
        L_0x011e:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r15 = new java.util.ArrayList
            r15.<init>()
            java.util.Iterator r3 = r6.iterator()
        L_0x0129:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L_0x015d
            java.lang.Object r5 = r3.next()
            r6 = r5
            com.tplink.apps.data.qos.dpi.model.c r6 = (com.tplink.apps.data.qos.dpi.model.c) r6
            java.lang.String r8 = r6.y()
            java.lang.String r9 = "custom"
            boolean r8 = kotlin.jvm.internal.f0.g(r8, r9)
            if (r8 == 0) goto L_0x0156
            java.lang.String r6 = r6.x()
            if (r6 == 0) goto L_0x0151
            int r6 = r6.length()
            if (r6 != 0) goto L_0x014f
            goto L_0x0151
        L_0x014f:
            r6 = r1
            goto L_0x0152
        L_0x0151:
            r6 = r7
        L_0x0152:
            if (r6 != 0) goto L_0x0156
            r6 = r7
            goto L_0x0157
        L_0x0156:
            r6 = r1
        L_0x0157:
            if (r6 == 0) goto L_0x0129
            r15.add(r5)
            goto L_0x0129
        L_0x015d:
            java.util.Iterator r15 = r15.iterator()
        L_0x0161:
            boolean r1 = r15.hasNext()
            if (r1 == 0) goto L_0x01a6
            java.lang.Object r1 = r15.next()
            com.tplink.apps.data.qos.dpi.model.c r1 = (com.tplink.apps.data.qos.dpi.model.c) r1
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosCreateViewModel r5 = r13.T3()
            java.lang.String r6 = r1.x()
            java.lang.String r3 = r1.getName()
            if (r3 != 0) goto L_0x017d
            r7 = r4
            goto L_0x017e
        L_0x017d:
            r7 = r3
        L_0x017e:
            java.lang.String r8 = r1.w()
            java.util.List r9 = r1.v()
            java.util.List r10 = r1.u()
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r3 = r13.S3()
            int r11 = r3.E(r1)
            com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosAppViewModel r3 = r13.S3()
            java.util.List r12 = r1.v()
            java.util.List r1 = r1.u()
            java.util.List r12 = r3.H(r12, r1)
            r5.N(r6, r7, r8, r9, r10, r11, r12)
            goto L_0x0161
        L_0x01a6:
            androidx.navigation.NavController r15 = r13.g0()
            r15.N0(r0, r2)
            androidx.fragment.app.FragmentManager r15 = r13.getChildFragmentManager()
            java.lang.String r0 = "childFragmentManager"
            kotlin.jvm.internal.f0.o(r15, r0)
            r13.V3(r15)
            k8.m0 r14 = k8.m0.a(r14)
            java.lang.String r15 = "bind(container)"
            kotlin.jvm.internal.f0.o(r14, r15)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.view.DpiQosInitContainerFragment.G2(android.view.View, android.os.Bundle):k8.m0");
    }

    public final void W3(@Nullable TPModalBottomSheet.b bVar) {
        this.f38473w3 = bVar;
    }

    /* access modifiers changed from: protected */
    public boolean m() {
        D2((String) null);
        n2((String) null);
        if (g0().s0()) {
            return true;
        }
        super.m();
        return true;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate((Bundle) null);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        T3().e0().j(getViewLifecycleOwner(), new k0(new DpiQosInitContainerFragment$subscribeViewModel$1(this)));
        T3().d0().j(getViewLifecycleOwner(), new l0(new DpiQosInitContainerFragment$subscribeViewModel$2(this)));
        SingleLiveEvent<Boolean> c02 = T3().c0();
        x viewLifecycleOwner = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner, "viewLifecycleOwner");
        c02.j(viewLifecycleOwner, new m0(new DpiQosInitContainerFragment$subscribeViewModel$3(this)));
        T3().f0().j(getViewLifecycleOwner(), new n0(new DpiQosInitContainerFragment$subscribeViewModel$4(this)));
        SingleLiveEvent<Boolean> a02 = T3().a0();
        x viewLifecycleOwner2 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner2, "viewLifecycleOwner");
        a02.j(viewLifecycleOwner2, new o0(new DpiQosInitContainerFragment$subscribeViewModel$5(this)));
        SingleLiveEvent<View> Z = T3().Z();
        x viewLifecycleOwner3 = getViewLifecycleOwner();
        f0.o(viewLifecycleOwner3, "viewLifecycleOwner");
        Z.j(viewLifecycleOwner3, new p0(new DpiQosInitContainerFragment$subscribeViewModel$6(this)));
    }
}
