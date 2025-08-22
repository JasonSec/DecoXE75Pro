package com.tplink.apps.feature.nat.addressreservation.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.d0;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.navigation.fragment.f;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.nat.addressreservation.adapter.d;
import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;
import com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.menu.TPListPopupWindow;
import com.tplink.design.menu.TPSimplePopupAdapter;
import com.tplink.design.menu.TPSimplePopupMenuItem;
import dagger.hilt.android.AndroidEntryPoint;
import gm.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y7.k;

@AndroidEntryPoint
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b>\u0010?J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J$\u0010\u000b\u001a\u00020\u00032\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0002J \u0010\f\u001a\u00020\u00032\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tH\u0002J\u0016\u0010\u000e\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\rH\u0002J$\u0010\u0011\u001a\u00020\u00032\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\tH\u0002J\b\u0010\u0012\u001a\u00020\u0003H\u0002J\u0019\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\bH\u0002J\b\u0010\u001c\u001a\u00020\u0003H\u0002J\b\u0010\u001d\u001a\u00020\u0003H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\b\u0010\u001f\u001a\u00020\u0003H\u0002J$\u0010&\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0012\u0010'\u001a\u00020\u00032\b\u0010%\u001a\u0004\u0018\u00010$H\u0014J\u0018\u0010+\u001a\u00020\u00032\u0006\u0010)\u001a\u00020(2\u0006\u0010!\u001a\u00020*H\u0016J\u0010\u0010-\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020,H\u0016R\u001b\u00103\u001a\u00020.8BX\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R&\u0010=\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006B"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment;", "Lcom/tplink/apps/architecture/BaseMvvmFragment;", "Ly7/k;", "Lkotlin/d1;", "Q1", "S1", "I1", "Ljava/util/ArrayList;", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "Lkotlin/collections/ArrayList;", "list", "P1", "G1", "", "R1", "Ls5/c;", "reservationItems", "O1", "V1", "", "res", "N1", "(Ljava/lang/Boolean;)V", "Landroid/view/View;", "v", "d2", "item", "a2", "Y1", "W1", "f2", "Z1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "H1", "l1", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "onOptionsItemSelected", "Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "o", "Lkotlin/p;", "M1", "()Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "viewModel", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d;", "p", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d;", "reservationRecyclerAdapter", "q", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "selectedRemoveItem", "r", "Ljava/util/ArrayList;", "reservationList", "<init>", "()V", "s", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class AddressReservationFragment extends Hilt_AddressReservationFragment<k> {
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final a f32366s = new a((u) null);
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f32367t = "reservation_item";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f32368u = "client_type";

    /* renamed from: v  reason: collision with root package name */
    private static sb.c f32369v;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final p f32370o = FragmentViewModelLazyKt.h(this, n0.d(AddressReservationViewModel.class), new AddressReservationFragment$special$$inlined$activityViewModels$default$1(this), new AddressReservationFragment$special$$inlined$activityViewModels$default$2((gm.a) null, this), new AddressReservationFragment$special$$inlined$activityViewModels$default$3(this));
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private d f32371p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private IpReservationItem f32372q;
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<IpReservationItem> f32373r = new ArrayList<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment$a;", "", "", "CLIENT_TYPE", "Ljava/lang/String;", "RESERVATION_ITEM", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment$b", "Lcom/tplink/apps/feature/nat/addressreservation/adapter/d$d;", "Landroid/view/View;", "v", "Lkotlin/d1;", "b", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements d.C0302d {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddressReservationFragment f32374a;

        b(AddressReservationFragment addressReservationFragment) {
            this.f32374a = addressReservationFragment;
        }

        public void a(@Nullable View view) {
            Bundle bundle = new Bundle();
            Parcelable parcelable = null;
            Object tag = view != null ? view.getTag() : null;
            if (tag instanceof Parcelable) {
                parcelable = (Parcelable) tag;
            }
            bundle.putParcelable(AddressReservationFragment.f32367t, parcelable);
            bundle.putInt(AddressReservationFragment.f32368u, 0);
            f.a(this.f32374a).W(c.b.mp_wl_action_addressReservationFragment_to_deviceDetailFragment, bundle);
        }

        public void b(@Nullable View view) {
            Bundle bundle = new Bundle();
            Parcelable parcelable = null;
            Object tag = view != null ? view.getTag() : null;
            if (tag instanceof Parcelable) {
                parcelable = (Parcelable) tag;
            }
            bundle.putParcelable(AddressReservationFragment.f32367t, parcelable);
            bundle.putInt(AddressReservationFragment.f32368u, 1);
            f.a(this.f32374a).W(c.b.mp_wl_action_addressReservationFragment_to_deviceDetailFragment, bundle);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment$c", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements com.tplink.design.extentions.a {

        /* renamed from: b  reason: collision with root package name */
        private static sb.c f32375b;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AddressReservationFragment f32376a;

        c(AddressReservationFragment addressReservationFragment) {
            this.f32376a = addressReservationFragment;
        }

        /* access modifiers changed from: private */
        public static final void d(androidx.appcompat.app.c cVar, AddressReservationFragment addressReservationFragment, View view) {
            if (f32375b == null) {
                f32375b = new sb.c();
            }
            if (!f32375b.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment$showBottomBarMenu$selectDeviceTypeDialog$1", "onShow$lambda$0", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(addressReservationFragment, "this$0");
                cVar.dismiss();
                addressReservationFragment.f2();
            }
        }

        /* access modifiers changed from: private */
        public static final void e(androidx.appcompat.app.c cVar, AddressReservationFragment addressReservationFragment, View view) {
            if (f32375b == null) {
                f32375b = new sb.c();
            }
            if (!f32375b.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment$showBottomBarMenu$selectDeviceTypeDialog$1", "onShow$lambda$1", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                f0.p(addressReservationFragment, "this$0");
                cVar.dismiss();
                addressReservationFragment.Z1();
            }
        }

        public void a(@NotNull androidx.appcompat.app.c cVar) {
            f0.p(cVar, "dialog");
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) cVar.findViewById(c.b.select_from_client_tv);
            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) cVar.findViewById(c.b.custom_tv);
            if (tPSingleLineItemView != null) {
                tPSingleLineItemView.setOnClickListener(new l(cVar, this.f32376a));
            }
            if (tPSingleLineItemView2 != null) {
                tPSingleLineItemView2.setOnClickListener(new m(cVar, this.f32376a));
            }
        }
    }

    private final void G1(ArrayList<IpReservationItem> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator<IpReservationItem> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            IpReservationItem next = it2.next();
            String K = next.K();
            f0.o(next, "item");
            if (K != null) {
                arrayList2.add(next);
            } else {
                arrayList3.add(next);
            }
        }
        R1(arrayList2);
        R1(arrayList3);
        this.f32373r.addAll(arrayList2);
        if (arrayList3.size() > 0) {
            this.f32373r.add(new IpReservationItem((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, false, (Boolean) null, (Boolean) null, (Boolean) null, org.apache.commons.net.bsd.a.A, (u) null));
            this.f32373r.addAll(arrayList3);
        }
    }

    private final void I1() {
        M1().P().j(this, new h(new AddressReservationFragment$doSubscribeViewModel$1(this)));
        M1().O().j(this, new i(new AddressReservationFragment$doSubscribeViewModel$2(this)));
        M1().S().j(this, new j(new AddressReservationFragment$doSubscribeViewModel$3(this)));
    }

    /* access modifiers changed from: private */
    public static final void J1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void K1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void L1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final AddressReservationViewModel M1() {
        return (AddressReservationViewModel) this.f32370o.getValue();
    }

    /* access modifiers changed from: private */
    public final void N1(Boolean bool) {
        if (bool == null) {
            ((k) N0()).f35402b.setVisibility(0);
            ((k) N0()).f35402b.setLoading(true);
        } else if (f0.g(bool, Boolean.TRUE)) {
            ((k) N0()).f35402b.setVisibility(8);
            ((k) N0()).f35402b.setLoading(false);
            V1();
        } else if (f0.g(bool, Boolean.FALSE)) {
            z0();
        }
    }

    /* access modifiers changed from: private */
    public final void O1(ArrayList<s5.c> arrayList) {
        M1().I(arrayList);
    }

    /* access modifiers changed from: private */
    public final void P1(ArrayList<IpReservationItem> arrayList) {
        this.f32373r.clear();
        if (arrayList != null) {
            G1(arrayList);
        }
        V1();
    }

    private final void Q1() {
        M1().m0();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: s5.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: s5.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v16, resolved type: s5.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: s5.a} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void R1(java.util.List<com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem> r10) {
        /*
            r9 = this;
            com.tplink.apps.feature.nat.addressreservation.viewmodel.AddressReservationViewModel r0 = r9.M1()
            java.util.List r0 = r0.J()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r0)
            int r1 = r10.size()
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 != r4) goto L_0x0066
            java.lang.Object r1 = r10.get(r3)
            com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r1 = (com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem) r1
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r1.j0(r4)
            java.lang.Object r1 = r10.get(r3)
            com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r1 = (com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem) r1
            r1.a0(r4)
            java.lang.Object r1 = r10.get(r3)
            com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r1 = (com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem) r1
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0037:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0059
            java.lang.Object r4 = r0.next()
            r5 = r4
            s5.a r5 = (s5.a) r5
            java.lang.String r5 = r5.k()
            java.lang.Object r6 = r10.get(r3)
            com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r6 = (com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem) r6
            java.lang.String r6 = r6.V()
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r6)
            if (r5 == 0) goto L_0x0037
            r2 = r4
        L_0x0059:
            s5.a r2 = (s5.a) r2
            if (r2 == 0) goto L_0x0061
            boolean r3 = r2.n()
        L_0x0061:
            r1.i0(r3)
            goto L_0x00e5
        L_0x0066:
            int r1 = r10.size()
            if (r1 <= r4) goto L_0x00e5
            java.util.Iterator r1 = r10.iterator()
        L_0x0070:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x00e5
            java.lang.Object r4 = r1.next()
            com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem r4 = (com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem) r4
            r5 = r0
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x0083:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x009f
            java.lang.Object r6 = r5.next()
            r7 = r6
            s5.a r7 = (s5.a) r7
            java.lang.String r7 = r7.k()
            java.lang.String r8 = r4.V()
            boolean r7 = kotlin.jvm.internal.f0.g(r7, r8)
            if (r7 == 0) goto L_0x0083
            goto L_0x00a0
        L_0x009f:
            r6 = r2
        L_0x00a0:
            s5.a r6 = (s5.a) r6
            if (r6 == 0) goto L_0x00a9
            boolean r5 = r6.n()
            goto L_0x00aa
        L_0x00a9:
            r5 = r3
        L_0x00aa:
            r4.i0(r5)
            java.lang.Object r5 = kotlin.collections.CollectionsKt___CollectionsKt.w2(r10)
            boolean r5 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r5 == 0) goto L_0x00c5
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r4.j0(r5)
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.a0(r5)
        L_0x00c1:
            r4.h0(r5)
            goto L_0x0070
        L_0x00c5:
            java.lang.Object r5 = kotlin.collections.CollectionsKt___CollectionsKt.k3(r10)
            boolean r5 = kotlin.jvm.internal.f0.g(r4, r5)
            if (r5 == 0) goto L_0x00da
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.j0(r5)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            r4.a0(r6)
            goto L_0x00c1
        L_0x00da:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r4.j0(r5)
            r4.a0(r5)
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            goto L_0x00c1
        L_0x00e5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.addressreservation.view.AddressReservationFragment.R1(java.util.List):void");
    }

    private final void S1() {
        setHasOptionsMenu(true);
        ((k) N0()).f35406f.f22378b.setTitle(getString(c.e.mp_wl_address_reservation));
        j1(((k) N0()).f35406f.f22378b);
        this.f32371p = new d(requireContext(), 0, (Boolean) null, 4, (u) null);
        List T5 = CollectionsKt___CollectionsKt.T5(this.f32373r);
        d dVar = this.f32371p;
        if (dVar != null) {
            dVar.h(T5);
        }
        d dVar2 = this.f32371p;
        if (dVar2 != null) {
            dVar2.w(new b(this));
        }
        if (!M1().W()) {
            d dVar3 = this.f32371p;
            if (dVar3 != null) {
                dVar3.y(new c(this));
            }
            ((k) N0()).f35402b.setBlankActionClickListener(new d(this));
        } else {
            ((k) N0()).f35402b.setBlankActionText((CharSequence) "");
        }
        ((k) N0()).f35405e.setAdapter(this.f32371p);
    }

    /* access modifiers changed from: private */
    public static final boolean T1(AddressReservationFragment addressReservationFragment, View view) {
        f0.p(addressReservationFragment, "this$0");
        f0.o(view, "v");
        addressReservationFragment.d2(view);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void U1(AddressReservationFragment addressReservationFragment, View view) {
        if (f32369v == null) {
            f32369v = new sb.c();
        }
        if (!f32369v.b(sb.d.b("com/tplink/apps/feature/nat/addressreservation/view/AddressReservationFragment", "initView$lambda$1", new Object[]{view}))) {
            f0.p(addressReservationFragment, "this$0");
            addressReservationFragment.Y1();
        }
    }

    private final void V1() {
        d dVar = this.f32371p;
        if (dVar != null) {
            dVar.h(CollectionsKt___CollectionsKt.Q5(this.f32373r));
        }
        int i10 = 0;
        ((k) N0()).f35402b.setVisibility(this.f32373r.size() == 0 ? 0 : 8);
        ConstraintLayout constraintLayout = ((k) N0()).f35403c;
        if (this.f32373r.size() == 0) {
            i10 = 8;
        }
        constraintLayout.setVisibility(i10);
    }

    private final void W1() {
        new x2.b(requireContext()).n(getString(c.e.mp_wl_address_reservation_up_to_devices_can_be_added_to_owner, Integer.valueOf(M1().R()))).B(c.k.common_ok, new k()).O();
    }

    /* access modifiers changed from: private */
    public static final void X1(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    private final void Y1() {
        x2.b F0 = new x2.b(requireContext()).L(c.C0303c.mp_wl_sheet_address_add_bottom_bar);
        f0.o(F0, "MaterialAlertDialogBuild…t_address_add_bottom_bar)");
        com.tplink.design.extentions.f.o(F0, new c(this)).show();
    }

    /* access modifiers changed from: private */
    public final void Z1() {
        CustomMACAddressSheet a10 = CustomMACAddressSheet.f32377y2.a();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, CustomMACAddressSheet.class.getName());
    }

    private final void a2(IpReservationItem ipReservationItem) {
        new x2.b(requireContext(), c.l.ThemeOverlay_MP_Dialog_Error_Positive).m(c.e.mp_wl_address_reservation_delete_reservation_rule_notice).B(c.k.common_delete, new e(this, ipReservationItem)).r(c.k.common_cancel, new f()).O();
    }

    /* access modifiers changed from: private */
    public static final void b2(DialogInterface dialogInterface, int i10) {
    }

    /* access modifiers changed from: private */
    public static final void c2(AddressReservationFragment addressReservationFragment, IpReservationItem ipReservationItem, DialogInterface dialogInterface, int i10) {
        f0.p(addressReservationFragment, "this$0");
        f0.p(ipReservationItem, "$item");
        addressReservationFragment.f32372q = ipReservationItem;
        addressReservationFragment.M1().i0(new s5.c(ipReservationItem.S(), ipReservationItem.V(), ipReservationItem.T(), (String) null, (Boolean) null, 24, (u) null));
    }

    private final void d2(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TPSimplePopupMenuItem(c.k.common_delete, 0));
        Context requireContext = requireContext();
        f0.o(requireContext, "requireContext()");
        TPListPopupWindow tPListPopupWindow = new TPListPopupWindow(requireContext, view);
        Context requireContext2 = requireContext();
        f0.o(requireContext2, "requireContext()");
        tPListPopupWindow.k(new TPSimplePopupAdapter(requireContext2, arrayList)).o(new g(this, view)).l(d0.f9815c).s();
    }

    /* access modifiers changed from: private */
    public static final void e2(AddressReservationFragment addressReservationFragment, View view, AdapterView adapterView, View view2, int i10, long j10) {
        f0.p(addressReservationFragment, "this$0");
        f0.p(view, "$v");
        if (i10 == 0) {
            Object tag = view.getTag();
            f0.n(tag, "null cannot be cast to non-null type com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem");
            addressReservationFragment.a2((IpReservationItem) tag);
        }
    }

    /* access modifiers changed from: private */
    public final void f2() {
        SelectClientsSheet a10 = SelectClientsSheet.V2.a();
        FragmentManager childFragmentManager = getChildFragmentManager();
        f0.o(childFragmentManager, "childFragmentManager");
        a10.show(childFragmentManager, SelectClientsSheet.class.getName());
    }

    /* access modifiers changed from: protected */
    @NotNull
    /* renamed from: H1 */
    public k q0(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        f0.p(layoutInflater, "inflater");
        k c10 = k.c(getLayoutInflater());
        f0.o(c10, "inflate(layoutInflater)");
        return c10;
    }

    /* access modifiers changed from: protected */
    public void l1(@Nullable Bundle bundle) {
        Q1();
        S1();
        I1();
    }

    public void onCreateOptionsMenu(@NotNull Menu menu, @NotNull MenuInflater menuInflater) {
        f0.p(menu, "menu");
        f0.p(menuInflater, "inflater");
        if (!M1().W()) {
            menuInflater.inflate(c.i.mp_menu_add, menu);
        }
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == c.g.common_add) {
            if (M1().d0()) {
                W1();
            } else {
                Y1();
            }
            return true;
        } else if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            f.a(this).q0();
            return true;
        }
    }
}
