package com.tplink.apps.feature.nat.addressreservation.viewmodel;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.text.Editable;
import androidx.annotation.RequiresPermission;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.addressreservation.bean.IpReservationItem;
import com.tplink.apps.feature.nat.c;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import com.tplink.libtputility.platform.PlatformUtils;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import gm.p;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s5.b;
import s5.c;
import s5.d;
import s5.e;
import t5.a;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010m\u001a\u00020l\u0012\u0006\u00108\u001a\u000205¢\u0006\u0004\bn\u0010oJ \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002J\u0010\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002J\u0006\u0010\f\u001a\u00020\u000bJ\"\u0010\u0011\u001a\u00020\u000b2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fJ\u000e\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000eJ\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0002J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0014\u0010\u0019\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0018J\u0006\u0010\u001a\u001a\u00020\bJ\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\u0016\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u000eJ*\u0010#\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002J\u001c\u0010&\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010$2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002J;\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\"\u001a\u0004\u0018\u00010 2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b(\u0010)J\u0010\u0010+\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010$J\u000e\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020$J \u00102\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00100\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u0002J\u0012\u00103\u001a\u0004\u0018\u00010\u00022\u0006\u0010/\u001a\u00020.H\u0007J\u0006\u00104\u001a\u00020\u0006R\u0014\u00108\u001a\u0002058\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001f\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0006098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0002X\u0004¢\u0006\u0006\n\u0004\b?\u0010;R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0002X\u0004¢\u0006\u0006\n\u0004\bA\u0010;R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0002X\u0004¢\u0006\u0006\n\u0004\bC\u0010;R-\u0010J\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000e0\rj\b\u0012\u0004\u0012\u00020\u000e`\u000f0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR1\u0010N\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020K\u0018\u00010\rj\n\u0012\u0004\u0012\u00020K\u0018\u0001`\u000f0E8\u0006¢\u0006\f\n\u0004\bL\u0010G\u001a\u0004\bM\u0010IR\u001f\u0010Q\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0006¢\u0006\f\n\u0004\bO\u0010;\u001a\u0004\bP\u0010=R\u001f\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0006¢\u0006\f\n\u0004\bR\u0010;\u001a\u0004\bS\u0010=R\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b098\u0006¢\u0006\f\n\u0004\bU\u0010;\u001a\u0004\bV\u0010=R\"\u0010]\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bX\u0010\u0011\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0f8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j¨\u0006p"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/viewmodel/AddressReservationViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "ip", "startIp", "endIp", "", "X", "", "ipInt", "V", "Lkotlin/d1;", "m0", "Ljava/util/ArrayList;", "Ls5/c;", "Lkotlin/collections/ArrayList;", "list", "I", "item", "i0", "d0", "mac", "b0", "Y", "", "A", "Q", "Ls5/a;", "J", "oldItem", "modifiedPItem", "e0", "", "macError", "ipError", "c0", "Landroid/text/Editable;", "originIp", "G", "mDeviceType", "Z", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/CharSequence;)Z", "editable", "F", "s", "E", "Landroid/content/Context;", "context", "clientMac", "clientIp", "a0", "U", "W", "Lt5/a;", "c", "Lt5/a;", "addressReservationRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "P", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "reservationListGetEvent", "e", "reservationListRemoveEvent", "f", "reservationListAddEvent", "g", "reservationListModifyEvent", "Landroidx/lifecycle/f0;", "h", "Landroidx/lifecycle/f0;", "O", "()Landroidx/lifecycle/f0;", "reservationList", "Lcom/tplink/apps/feature/nat/addressreservation/bean/IpReservationItem;", "i", "S", "reservationMixedList", "j", "N", "ipTextFieldErrorRes", "k", "K", "customMacIpTextFieldErrorRes", "l", "L", "customMacTextFieldErrorRes", "m", "R", "()I", "s0", "(I)V", "reservationMaxCount", "Ls5/b;", "n", "Ls5/b;", "M", "()Ls5/b;", "r0", "(Ls5/b;)V", "ipRange", "Landroidx/lifecycle/LiveData;", "o", "Landroidx/lifecycle/LiveData;", "T", "()Landroidx/lifecycle/LiveData;", "uiChangeEvent", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lt5/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class AddressReservationViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f32430c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32431d = new SingleLiveEvent<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public final SingleLiveEvent<Integer> f32432e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final SingleLiveEvent<Integer> f32433f;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final SingleLiveEvent<Integer> f32434g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final f0<ArrayList<c>> f32435h;
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final f0<ArrayList<IpReservationItem>> f32436i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f32437j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f32438k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f32439l;

    /* renamed from: m  reason: collision with root package name */
    private int f32440m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private b f32441n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final LiveData<Integer> f32442o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public AddressReservationViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "addressReservationRepository");
        this.f32430c = aVar;
        SingleLiveEvent<Integer> singleLiveEvent = new SingleLiveEvent<>();
        this.f32432e = singleLiveEvent;
        SingleLiveEvent<Integer> singleLiveEvent2 = new SingleLiveEvent<>();
        this.f32433f = singleLiveEvent2;
        SingleLiveEvent<Integer> singleLiveEvent3 = new SingleLiveEvent<>();
        this.f32434g = singleLiveEvent3;
        this.f32435h = new f0<>();
        this.f32436i = new f0<>();
        this.f32437j = new SingleLiveEvent<>();
        this.f32438k = new SingleLiveEvent<>();
        this.f32439l = new SingleLiveEvent<>();
        this.f32440m = 16;
        this.f32441n = new b((String) null, (String) null, 3, (u) null);
        d0 d0Var = new d0();
        d0Var.r(singleLiveEvent2, new e(new AddressReservationViewModel$uiChangeEvent$1$1(d0Var, this)));
        d0Var.r(singleLiveEvent3, new f(new AddressReservationViewModel$uiChangeEvent$1$2(d0Var, this)));
        d0Var.r(singleLiveEvent, new g(new AddressReservationViewModel$uiChangeEvent$1$3(d0Var, this)));
        this.f32442o = d0Var;
    }

    /* access modifiers changed from: private */
    public static final void B(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void D(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ void H(AddressReservationViewModel addressReservationViewModel, Editable editable, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        addressReservationViewModel.G(editable, str);
    }

    private final String V(int i10) {
        String str = (i10 & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 8) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 16) & 255) + com.alibaba.android.arouter.utils.b.f17338h + ((i10 >> 24) & 255);
        kotlin.jvm.internal.f0.o(str, "sb.toString()");
        return str;
    }

    private final boolean X(String str, String str2, String str3) {
        if (!(str.length() == 0)) {
            if (!(str2.length() == 0)) {
                if (!(str3.length() == 0)) {
                    int a10 = vd.b.a(str2);
                    int a11 = vd.b.a(str3);
                    int a12 = vd.b.a(str);
                    return a12 >= a10 && a12 <= a11;
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void f0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void h0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final d n0(p pVar, Object obj, Object obj2) {
        kotlin.jvm.internal.f0.p(pVar, "$tmp0");
        return (d) pVar.invoke(obj, obj2);
    }

    /* access modifiers changed from: private */
    public static final void o0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void p0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void A(@NotNull List<c> list) {
        kotlin.jvm.internal.f0.p(list, "list");
        this.f32430c.g(list).doOnSubscribe(new k(new AddressReservationViewModel$addReservationItem$1(this))).subscribe(new l(new AddressReservationViewModel$addReservationItem$2(list, this)), new m(new AddressReservationViewModel$addReservationItem$3(this, list)));
    }

    public final void E(@NotNull Editable editable) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        kotlin.jvm.internal.f0.p(editable, "s");
        if (vd.b.o(editable.toString()) && vd.b.n(editable.toString())) {
            String upperCase = editable.toString().toUpperCase(Locale.ROOT);
            kotlin.jvm.internal.f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (b0(upperCase)) {
                singleLiveEvent = this.f32439l;
                i10 = c.e.mp_wl_address_reservation_mac_exists_notice;
                singleLiveEvent.n(Integer.valueOf(i10));
                return;
            }
        } else if (!kotlin.jvm.internal.f0.g(editable.toString(), "")) {
            singleLiveEvent = this.f32439l;
            i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
            singleLiveEvent.n(Integer.valueOf(i10));
            return;
        }
        this.f32439l.n(null);
    }

    public final void F(@Nullable Editable editable) {
        SingleLiveEvent<Integer> singleLiveEvent;
        Integer num;
        int i10;
        if (!vd.b.j(String.valueOf(editable))) {
            singleLiveEvent = this.f32438k;
            i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
        } else if (Y(String.valueOf(editable))) {
            singleLiveEvent = this.f32438k;
            i10 = c.e.mp_wl_address_reservation_ip_exists_notice;
        } else if (!X(String.valueOf(editable), this.f32441n.f(), this.f32441n.e())) {
            singleLiveEvent = this.f32438k;
            i10 = c.e.mp_wl_address_reservation_lease_time_error_notice;
        } else {
            singleLiveEvent = this.f32438k;
            num = null;
            singleLiveEvent.n(num);
        }
        num = Integer.valueOf(i10);
        singleLiveEvent.n(num);
    }

    public final void G(@Nullable Editable editable, @Nullable String str) {
        Integer num;
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if (vd.b.j(String.valueOf(editable)) && X(String.valueOf(editable), this.f32441n.f(), this.f32441n.e())) {
            String valueOf = String.valueOf(editable);
            if (kotlin.jvm.internal.f0.g(valueOf, str) || !Y(valueOf)) {
                singleLiveEvent = this.f32437j;
                num = null;
                singleLiveEvent.n(num);
            }
            singleLiveEvent = this.f32437j;
            i10 = c.e.mp_wl_address_reservation_ip_exists_notice;
        } else if (editable == null) {
            singleLiveEvent = this.f32437j;
            i10 = c.e.mp_wl_address_reservation_please_enter_placeholder;
        } else if (!vd.b.j(editable.toString())) {
            singleLiveEvent = this.f32437j;
            i10 = c.e.mp_wl_address_reservation_invalid_with_placeholder;
        } else {
            singleLiveEvent = this.f32437j;
            i10 = c.e.mp_wl_address_reservation_lease_time_error_notice;
        }
        num = Integer.valueOf(i10);
        singleLiveEvent.n(num);
    }

    public final void I(@Nullable ArrayList<s5.c> arrayList) {
        ArrayList arrayList2;
        Object obj;
        List Q5 = CollectionsKt___CollectionsKt.Q5(this.f32430c.a());
        if (arrayList != null) {
            ArrayList<s5.c> arrayList3 = new ArrayList<>();
            for (T next : arrayList) {
                if (kotlin.jvm.internal.f0.g(((s5.c) next).h(), Boolean.TRUE)) {
                    arrayList3.add(next);
                }
            }
            arrayList2 = new ArrayList(v.Z(arrayList3, 10));
            for (s5.c cVar : arrayList3) {
                Iterator it2 = Q5.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it2.next();
                    if (kotlin.jvm.internal.f0.g(((s5.a) obj).k(), cVar.k())) {
                        break;
                    }
                }
                arrayList2.add(new IpReservationItem(cVar, (s5.a) obj));
            }
        } else {
            arrayList2 = null;
        }
        Collection collection = arrayList2;
        if (collection == null || collection.isEmpty()) {
            this.f32436i.n(null);
        } else {
            this.f32436i.n(new ArrayList(collection));
        }
    }

    @NotNull
    public final List<s5.a> J() {
        return this.f32430c.a();
    }

    @NotNull
    public final SingleLiveEvent<Integer> K() {
        return this.f32438k;
    }

    @NotNull
    public final SingleLiveEvent<Integer> L() {
        return this.f32439l;
    }

    @NotNull
    public final b M() {
        return this.f32441n;
    }

    @NotNull
    public final SingleLiveEvent<Integer> N() {
        return this.f32437j;
    }

    @NotNull
    public final f0<ArrayList<s5.c>> O() {
        return this.f32435h;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> P() {
        return this.f32431d;
    }

    public final int Q() {
        ArrayList f10 = this.f32435h.f();
        return this.f32440m - (f10 != null ? f10.size() : 0);
    }

    public final int R() {
        return this.f32440m;
    }

    @NotNull
    public final f0<ArrayList<IpReservationItem>> S() {
        return this.f32436i;
    }

    @NotNull
    public final LiveData<Integer> T() {
        return this.f32442o;
    }

    @RequiresPermission("android.permission.ACCESS_WIFI_STATE")
    @Nullable
    public final String U(@NotNull Context context) {
        WifiInfo connectionInfo;
        kotlin.jvm.internal.f0.p(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
        if (wifiManager == null || (connectionInfo = wifiManager.getConnectionInfo()) == null) {
            return null;
        }
        return V(connectionInfo.getIpAddress());
    }

    public final boolean W() {
        return this.f32430c.e();
    }

    public final boolean Y(@NotNull String str) {
        Object obj;
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        ArrayList f10 = this.f32435h.f();
        if (f10 != null) {
            Iterator it2 = f10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (kotlin.jvm.internal.f0.g(((s5.c) obj).i(), str)) {
                    break;
                }
            }
            if (((s5.c) obj) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean Z(@Nullable Integer num, @NotNull String str, @Nullable CharSequence charSequence, @NotNull String str2, @Nullable CharSequence charSequence2) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        kotlin.jvm.internal.f0.p(str2, "mac");
        if (num != null && num.intValue() == 1) {
            if (kotlin.jvm.internal.f0.g(str, "") || charSequence != null) {
                return false;
            }
        } else if (kotlin.jvm.internal.f0.g(str, "") || charSequence != null || kotlin.jvm.internal.f0.g(str2, "") || charSequence2 != null) {
            return false;
        }
        return true;
    }

    public final boolean a0(@Nullable Context context, @NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "clientMac");
        kotlin.jvm.internal.f0.p(str2, "clientIp");
        if (u.K1(str, PlatformUtils.b(context), true)) {
            return true;
        }
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        return (context != null ? U(context) : null) != null && kotlin.jvm.internal.f0.g(U(context), str2);
    }

    public final boolean b0(@NotNull String str) {
        Object obj;
        kotlin.jvm.internal.f0.p(str, "mac");
        ArrayList f10 = this.f32435h.f();
        if (f10 != null) {
            Iterator it2 = f10.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it2.next();
                if (kotlin.jvm.internal.f0.g(((s5.c) obj).k(), str)) {
                    break;
                }
            }
            if (((s5.c) obj) != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean c0(@Nullable CharSequence charSequence, @Nullable CharSequence charSequence2, @NotNull String str, @NotNull String str2) {
        kotlin.jvm.internal.f0.p(str, "mac");
        kotlin.jvm.internal.f0.p(str2, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        if (charSequence != null || charSequence2 != null) {
            return false;
        }
        if (!(str2.length() > 0)) {
            return false;
        }
        return str.length() > 0;
    }

    public final boolean d0() {
        ArrayList f10 = this.f32435h.f();
        return (f10 != null ? f10.size() : 0) >= this.f32440m;
    }

    public final void e0(@NotNull s5.c cVar, @NotNull s5.c cVar2) {
        kotlin.jvm.internal.f0.p(cVar, "oldItem");
        kotlin.jvm.internal.f0.p(cVar2, "modifiedPItem");
        e eVar = new e(cVar2.i(), cVar2.k(), cVar.i(), cVar.k(), cVar.j());
        this.f32430c.c(eVar).doOnSubscribe(new n(new AddressReservationViewModel$modifyReservation$1(this))).subscribe(new o(new AddressReservationViewModel$modifyReservation$2(this, cVar, eVar, cVar2)), new p(new AddressReservationViewModel$modifyReservation$3(this, eVar)));
    }

    public final void i0(@NotNull s5.c cVar) {
        kotlin.jvm.internal.f0.p(cVar, "item");
        String k10 = cVar.k();
        if (k10 != null) {
            this.f32430c.d(k10).doOnSubscribe(new b(new AddressReservationViewModel$removeReservation$1$1(this))).subscribe(new c(new AddressReservationViewModel$removeReservation$1$2(this, k10)), new d(new AddressReservationViewModel$removeReservation$1$3(this, k10)));
        }
    }

    public final void m0() {
        ArrayList f10 = this.f32435h.f();
        boolean z10 = false;
        if (f10 != null && (!f10.isEmpty())) {
            z10 = true;
        }
        if (!z10) {
            z.zip(this.f32430c.h(), this.f32430c.b(), new a(new AddressReservationViewModel$requestAddressReservationData$1(this))).doOnSubscribe(new h(new AddressReservationViewModel$requestAddressReservationData$2(this))).subscribe(new i(new AddressReservationViewModel$requestAddressReservationData$3(this)), new j(new AddressReservationViewModel$requestAddressReservationData$4(this)));
        }
    }

    public final void r0(@NotNull b bVar) {
        kotlin.jvm.internal.f0.p(bVar, "<set-?>");
        this.f32441n = bVar;
    }

    public final void s0(int i10) {
        this.f32440m = i10;
    }
}
