package com.tplink.apps.feature.nat.ipmacbinding.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.ipmacbinding.adapter.j;
import com.tplink.apps.feature.nat.ipmacbinding.bean.SelectClientCategoryBean;
import com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.searchview.TPSearchBar;
import com.tplink.design.searchview.internal.TPMaterialSearchView;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.design.topbar.TPTopBar;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.w;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ;2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0007¢\u0006\u0004\b9\u0010:J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0019\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0012\u001a\u00020\u00032\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0002J\u0016\u0010\u0014\u001a\u00020\u00032\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0003H\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u001c\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00150\u000f2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0002J\u001a\u0010#\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010$\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\u0012\u0010%\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R$\u00108\u001a\u0012\u0012\u0004\u0012\u00020\u001004j\b\u0012\u0004\u0012\u00020\u0010`58\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u0006="}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet;", "Lcom/tplink/apps/architecture/BaseMvvmModalSheet;", "Ly7/w;", "Lkotlin/d1;", "Q3", "O3", "", "queryText", "J3", "W3", "", "result", "N3", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/apps/data/nat/ipmacbinding/model/IpMacBindingClient;", "resource", "M3", "filterIPMacBindingClientList", "S3", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "clientCategory", "R3", "T3", "", "max", "V3", "clientList", "K3", "U3", "Landroid/view/View;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H3", "L2", "q3", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j;", "x2", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j;", "selectClientBindingItemAdapter", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/b;", "y2", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/b;", "clientBindingItemSearchAdapter", "Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "O2", "Lkotlin/p;", "L3", "()Lcom/tplink/apps/feature/nat/ipmacbinding/viewmodel/IpMacBindingViewModel;", "viewModel", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "V2", "Ljava/util/ArrayList;", "selectedList", "<init>", "()V", "w3", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class AddClientBindingItemsSheet extends Hilt_AddClientBindingItemsSheet<w> {
    private static final float E3 = 0.3f;
    @NotNull

    /* renamed from: w3  reason: collision with root package name */
    public static final a f32592w3 = new a((u) null);
    @NotNull
    private final p O2 = FragmentViewModelLazyKt.h(this, n0.d(IpMacBindingViewModel.class), new AddClientBindingItemsSheet$special$$inlined$activityViewModels$default$1(this), new AddClientBindingItemsSheet$special$$inlined$activityViewModels$default$2((gm.a) null, this), new AddClientBindingItemsSheet$special$$inlined$activityViewModels$default$3(this));
    @NotNull
    private final ArrayList<IpMacBindingClient> V2 = new ArrayList<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    public j f32593x2;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    public com.tplink.apps.feature.nat.ipmacbinding.adapter.b f32594y2;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0005\u001a\u00020\u00048\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet$a;", "", "Lcom/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet;", "a", "", "WINDOW_DIM_AMOUNT", "F", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        public final AddClientBindingItemsSheet a() {
            return new AddClientBindingItemsSheet();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u0010\b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/b$b", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        public final int compare(T t10, T t11) {
            return b.g(((IpMacBindingClient) t10).getName(), ((IpMacBindingClient) t11).getName());
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet$c", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "clientCategory", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements j.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddClientBindingItemsSheet f32595a;

        c(AddClientBindingItemsSheet addClientBindingItemsSheet) {
            this.f32595a = addClientBindingItemsSheet;
        }

        public void a(@NotNull SelectClientCategoryBean selectClientCategoryBean) {
            f0.p(selectClientCategoryBean, "clientCategory");
            this.f32595a.R3(selectClientCategoryBean);
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet$d", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$g;", "Lkotlin/d1;", "b", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TPMaterialSearchView.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddClientBindingItemsSheet f32596a;

        d(AddClientBindingItemsSheet addClientBindingItemsSheet) {
            this.f32596a = addClientBindingItemsSheet;
        }

        public void a() {
            Window window;
            Dialog dialog = this.f32596a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.3f);
            }
            j B3 = this.f32596a.f32593x2;
            if (B3 != null) {
                AddClientBindingItemsSheet addClientBindingItemsSheet = this.f32596a;
                B3.j(addClientBindingItemsSheet.K3(IpMacBindingViewModel.A(addClientBindingItemsSheet.L3(), (List) null, 1, (Object) null)));
            }
        }

        public void b() {
            Window window;
            Dialog dialog = this.f32596a.getDialog();
            if (!(dialog == null || (window = dialog.getWindow()) == null)) {
                window.setDimAmount(0.0f);
            }
            com.tplink.apps.feature.nat.ipmacbinding.adapter.b A3 = this.f32596a.f32594y2;
            if (A3 != null) {
                AddClientBindingItemsSheet addClientBindingItemsSheet = this.f32596a;
                A3.q(addClientBindingItemsSheet.K3(IpMacBindingViewModel.A(addClientBindingItemsSheet.L3(), (List) null, 1, (Object) null)));
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet$e", "Lcom/tplink/design/searchview/internal/TPMaterialSearchView$f;", "", "query", "", "onQueryTextSubmit", "newText", "onQueryTextChange", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TPMaterialSearchView.f {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddClientBindingItemsSheet f32597a;

        e(AddClientBindingItemsSheet addClientBindingItemsSheet) {
            this.f32597a = addClientBindingItemsSheet;
        }

        public boolean onQueryTextChange(@NotNull String str) {
            f0.p(str, "newText");
            return false;
        }

        public boolean onQueryTextSubmit(@NotNull String str) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            List<Fragment> I0 = this.f32597a.getChildFragmentManager().I0();
            f0.o(I0, "childFragmentManager.fragments");
            if (I0.get(0) == null) {
                return true;
            }
            com.tplink.apps.extensions.inputmethod.a.c(this.f32597a.requireContext(), I0.get(0).requireView().getWindowToken());
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/ipmacbinding/view/AddClientBindingItemsSheet$f", "Lcom/tplink/apps/feature/nat/ipmacbinding/adapter/j$a;", "Lcom/tplink/apps/feature/nat/ipmacbinding/bean/SelectClientCategoryBean;", "clientCategory", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements j.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddClientBindingItemsSheet f32598a;

        f(AddClientBindingItemsSheet addClientBindingItemsSheet) {
            this.f32598a = addClientBindingItemsSheet;
        }

        public void a(@NotNull SelectClientCategoryBean selectClientCategoryBean) {
            f0.p(selectClientCategoryBean, "clientCategory");
            this.f32598a.R3(selectClientCategoryBean);
        }
    }

    /* access modifiers changed from: private */
    public static final void I3(AddClientBindingItemsSheet addClientBindingItemsSheet, TPModalBottomSheet tPModalBottomSheet) {
        f0.p(addClientBindingItemsSheet, "this$0");
        f0.p(tPModalBottomSheet, "it");
        addClientBindingItemsSheet.L3().u(addClientBindingItemsSheet.V2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00cd, code lost:
        if (r5 == false) goto L_0x00d0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x002f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void J3(java.lang.String r13) {
        /*
            r12 = this;
            android.content.Context r0 = r12.getContext()
            if (r0 == 0) goto L_0x00e3
            boolean r0 = r12.isAdded()
            if (r0 != 0) goto L_0x000e
            goto L_0x00e3
        L_0x000e:
            r0 = 0
            r1 = 1
            if (r13 != 0) goto L_0x001c
            com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel r13 = r12.L3()
            java.util.List r13 = com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel.A(r13, r0, r1, r0)
            goto L_0x00d8
        L_0x001c:
            com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel r2 = r12.L3()
            java.util.List r2 = com.tplink.apps.feature.nat.ipmacbinding.viewmodel.IpMacBindingViewModel.A(r2, r0, r1, r0)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x002f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x00d7
            java.lang.Object r4 = r2.next()
            r5 = r4
            com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient r5 = (com.tplink.apps.data.nat.ipmacbinding.model.IpMacBindingClient) r5
            java.lang.String r6 = r5.getName()
            r7 = 2
            java.lang.String r8 = "this as java.lang.String).toLowerCase(locale)"
            java.lang.String r9 = "getDefault()"
            r10 = 0
            if (r6 == 0) goto L_0x006e
            java.util.Locale r11 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r11, r9)
            java.lang.String r6 = r6.toLowerCase(r11)
            kotlin.jvm.internal.f0.o(r6, r8)
            if (r6 == 0) goto L_0x006e
            java.util.Locale r11 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r11, r9)
            java.lang.String r11 = r13.toLowerCase(r11)
            kotlin.jvm.internal.f0.o(r11, r8)
            boolean r6 = kotlin.text.StringsKt__StringsKt.V2(r6, r11, r10, r7, r0)
            if (r6 != r1) goto L_0x006e
            r6 = r1
            goto L_0x006f
        L_0x006e:
            r6 = r10
        L_0x006f:
            if (r6 != 0) goto L_0x00cf
            java.lang.String r6 = r5.getIpAddress()
            if (r6 == 0) goto L_0x009d
            java.util.Locale r11 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r11, r9)
            java.lang.String r6 = r6.toLowerCase(r11)
            kotlin.jvm.internal.f0.o(r6, r8)
            if (r6 == 0) goto L_0x009d
            java.util.Locale r11 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r11, r9)
            java.lang.String r11 = r13.toLowerCase(r11)
            kotlin.jvm.internal.f0.o(r11, r8)
            boolean r6 = kotlin.text.StringsKt__StringsKt.V2(r6, r11, r10, r7, r0)
            if (r6 != r1) goto L_0x009d
            r6 = r1
            goto L_0x009e
        L_0x009d:
            r6 = r10
        L_0x009e:
            if (r6 != 0) goto L_0x00cf
            java.lang.String r5 = r5.getMac()
            if (r5 == 0) goto L_0x00cc
            java.util.Locale r6 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r6, r9)
            java.lang.String r5 = r5.toLowerCase(r6)
            kotlin.jvm.internal.f0.o(r5, r8)
            if (r5 == 0) goto L_0x00cc
            java.util.Locale r6 = java.util.Locale.getDefault()
            kotlin.jvm.internal.f0.o(r6, r9)
            java.lang.String r6 = r13.toLowerCase(r6)
            kotlin.jvm.internal.f0.o(r6, r8)
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r5, r6, r10, r7, r0)
            if (r5 != r1) goto L_0x00cc
            r5 = r1
            goto L_0x00cd
        L_0x00cc:
            r5 = r10
        L_0x00cd:
            if (r5 == 0) goto L_0x00d0
        L_0x00cf:
            r10 = r1
        L_0x00d0:
            if (r10 == 0) goto L_0x002f
            r3.add(r4)
            goto L_0x002f
        L_0x00d7:
            r13 = r3
        L_0x00d8:
            java.util.List r13 = r12.K3(r13)
            com.tplink.apps.feature.nat.ipmacbinding.adapter.b r0 = r12.f32594y2
            if (r0 == 0) goto L_0x00e3
            r0.q(r13)
        L_0x00e3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.ipmacbinding.view.AddClientBindingItemsSheet.J3(java.lang.String):void");
    }

    /* access modifiers changed from: private */
    public final List<SelectClientCategoryBean> K3(List<IpMacBindingClient> list) {
        ArrayList<IpMacBindingClient> arrayList = this.V2;
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (IpMacBindingClient ipAddress : arrayList) {
            arrayList2.add(ipAddress.getIpAddress());
        }
        Iterable<IpMacBindingClient> p52 = CollectionsKt___CollectionsKt.p5(list, new b());
        ArrayList arrayList3 = new ArrayList(v.Z(p52, 10));
        for (IpMacBindingClient ipMacBindingClient : p52) {
            arrayList3.add(new SelectClientCategoryBean(arrayList2.contains(ipMacBindingClient.getIpAddress()), IpMacBindingClient.copy$default(ipMacBindingClient, (String) null, (String) null, (String) null, (String) null, 15, (Object) null)));
        }
        return arrayList3;
    }

    /* access modifiers changed from: private */
    public final IpMacBindingViewModel L3() {
        return (IpMacBindingViewModel) this.O2.getValue();
    }

    /* access modifiers changed from: private */
    public final void M3(k<List<IpMacBindingClient>> kVar) {
        d1 d1Var;
        List c10 = kVar.c();
        if (c10 != null) {
            ((w) Y2()).f35479b.setLoading(false);
            List<IpMacBindingClient> z10 = L3().z(c10);
            if (!z10.isEmpty()) {
                ((w) Y2()).f35479b.setVisibility(8);
                ((w) Y2()).f35481d.setVisibility(0);
                S3(z10);
            } else {
                ((w) Y2()).f35479b.setVisibility(0);
                ((w) Y2()).f35481d.setVisibility(8);
            }
            d1Var = d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            ((w) Y2()).f35479b.setVisibility(0);
            ((w) Y2()).f35479b.setLoading(true);
        }
    }

    /* access modifiers changed from: private */
    public final void N3(Boolean bool) {
        if (bool == null) {
            TPTopBar W0 = W0();
            if (W0 != null) {
                W0.setEndOptionLoadingIndicatorVisible(true);
            }
        } else if (f0.g(bool, Boolean.TRUE)) {
            TPTopBar W02 = W0();
            if (W02 != null) {
                W02.setEndOptionLoadingIndicatorVisible(false);
            }
            dismiss();
        } else {
            TPTopBar W03 = W0();
            if (W03 != null) {
                W03.setEndOptionLoadingIndicatorVisible(false);
            }
            TPSnackBar.Companion companion = TPSnackBar.f46707y;
            String string = getString(c.k.common_failed);
            f0.o(string, "getString(com.tplink.app…n.R.string.common_failed)");
            ConstraintLayout b10 = ((w) Y2()).getRoot();
            f0.o(b10, "viewBinding.root");
            companion.h(string, b10);
        }
    }

    private final void O3() {
        com.tplink.apps.feature.nat.ipmacbinding.adapter.b bVar = new com.tplink.apps.feature.nat.ipmacbinding.adapter.b();
        this.f32594y2 = bVar;
        bVar.p(new c(this));
        TPSearchBar tPSearchBar = ((w) Y2()).f35480c;
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        tPSearchBar.setManager(childFragmentManager);
        com.tplink.apps.feature.nat.ipmacbinding.adapter.b bVar2 = this.f32594y2;
        if (bVar2 != null) {
            ((w) Y2()).f35480c.setSearchViewAdapter(bVar2);
        }
        ((w) Y2()).f35480c.setSearchViewListener(new d(this));
        ((w) Y2()).f35480c.setTextChangeListener(new b(this));
        ((w) Y2()).f35480c.setOnQueryTextListener(new e(this));
    }

    /* access modifiers changed from: private */
    public static final void P3(AddClientBindingItemsSheet addClientBindingItemsSheet, String str) {
        f0.p(addClientBindingItemsSheet, "this$0");
        addClientBindingItemsSheet.J3(str);
    }

    private final void Q3() {
        j jVar = new j();
        this.f32593x2 = jVar;
        jVar.i(new f(this));
        ((w) Y2()).f35481d.setAdapter(this.f32593x2);
        O3();
    }

    /* access modifiers changed from: private */
    public final void R3(SelectClientCategoryBean selectClientCategoryBean) {
        String str;
        Boolean bool;
        if (this.V2.size() >= L3().I()) {
            V3(L3().G());
            return;
        }
        selectClientCategoryBean.setSelected(!selectClientCategoryBean.isSelected());
        U3(selectClientCategoryBean);
        S3(IpMacBindingViewModel.A(L3(), (List) null, 1, (Object) null));
        if (this.V2.isEmpty()) {
            int i10 = c.k.common_add;
            n2(getString(i10));
            f2(getString(i10));
            bool = Boolean.FALSE;
        } else {
            n2(getString(c.k.block_list_add, String.valueOf(this.V2.size())));
            if (this.V2.size() == 1) {
                str = getString(c.k.mp_accessibility_add_one_selected);
            } else {
                str = getString(c.k.mp_accessibility_add_num_selected, Integer.valueOf(this.V2.size()));
            }
            f2(str);
            bool = Boolean.TRUE;
        }
        h2(bool);
    }

    private final void S3(List<IpMacBindingClient> list) {
        List<SelectClientCategoryBean> K3 = K3(list);
        j jVar = this.f32593x2;
        if (jVar != null) {
            jVar.j(K3);
        }
        com.tplink.apps.feature.nat.ipmacbinding.adapter.b bVar = this.f32594y2;
        if (bVar != null) {
            bVar.q(K3);
        }
    }

    private final void T3() {
        L3().B();
    }

    private final void U3(SelectClientCategoryBean selectClientCategoryBean) {
        IpMacBindingClient ipMacBindingClient = selectClientCategoryBean.getIpMacBindingClient();
        if (ipMacBindingClient != null) {
            if (selectClientCategoryBean.isSelected()) {
                this.V2.add(ipMacBindingClient);
            } else {
                this.V2.remove(ipMacBindingClient);
            }
            List unused = CollectionsKt___CollectionsKt.V1(this.V2);
        }
    }

    private final void V3(int i10) {
        new x2.b(requireContext()).n(getString(c.e.mp_wl_address_reservation_up_to_devices_can_be_added_to_owner, Integer.valueOf(i10))).r(c.k.common_ok, (DialogInterface.OnClickListener) null).O();
    }

    private final void W3() {
        L3().C().j(getViewLifecycleOwner(), new c(new AddClientBindingItemsSheet$subscribeToViewModel$1(this)));
        L3().H().j(getViewLifecycleOwner(), new d(new AddClientBindingItemsSheet$subscribeToViewModel$2(this)));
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

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H3 */
    public w G2(@NotNull View view, @Nullable Bundle bundle) {
        f0.p(view, "container");
        w a10 = w.a(view);
        f0.o(a10, "bind(container)");
        return a10;
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        S1(Integer.valueOf(c.C0303c.mp_wl_sheet_add_client_binding_item));
        Y1(TPModalBottomSheet.ScreenType.FULL_SCREEN);
        C2(Integer.valueOf(c.k.blacklist_add_client_select_clients));
        u2(Integer.valueOf(c.f.mp_svg_nav_cross));
        q2(Integer.valueOf(c.k.common_close));
        n2(getString(c.k.common_add));
        V1(new a(this));
        h2(Boolean.FALSE);
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        Q3();
        W3();
        T3();
    }
}
