package com.tplink.apps.feature.qos.dpi.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.e;
import com.tplink.apps.data.qos.dpi.model.c;
import com.tplink.apps.data.qos.dpi.model.d;
import com.tplink.apps.data.qos.dpi.model.f;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q4.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 R2\u00020\u0001:\u0001SB!\b\u0007\u0012\u0006\u0010M\u001a\u00020L\u0012\u0006\u0010O\u001a\u00020N\u0012\u0006\u0010;\u001a\u000208¢\u0006\u0004\bP\u0010QJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002J\u0016\u0010\u000b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u0010\u0010\u000e\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0015\u001a\u00020\u0006J\u0006\u0010\u0016\u001a\u00020\fJ\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fJ\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0018J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\f0\u0018J\"\u0010\u001e\u001a\u00020\u00062\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\u0014\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00182\u0006\u0010 \u001a\u00020\fJ\u000e\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\fJ\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018J\u0006\u0010%\u001a\u00020\bJ\u0006\u0010&\u001a\u00020\bJ\u0006\u0010'\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\bJ\u0006\u0010)\u001a\u00020\bJ\u0006\u0010*\u001a\u00020\bJ\u0006\u0010+\u001a\u00020\bJ\u0006\u0010,\u001a\u00020\bJ\u0006\u0010-\u001a\u00020\bJ\u000e\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020.J\u0006\u00101\u001a\u00020\u0002J\u0006\u00102\u001a\u00020\u0002J\u000e\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010403J\u0010\u00107\u001a\u00020\u00022\b\u00106\u001a\u0004\u0018\u000104R\u0014\u0010;\u001a\u0002088\u0002X\u0004¢\u0006\u0006\n\u0004\b9\u0010:R#\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020<8FX\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001c\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020<8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR'\u0010K\u001a\u0012\u0012\u0004\u0012\u00020\u001b0Ej\b\u0012\u0004\u0012\u00020\u001b`F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006T"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel;", "Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosBaseViewModel;", "", "n0", "k0", "enable", "Lkotlin/d1;", "J", "", "downStream", "upStream", "r0", "", "sceneId", "F", "Lcom/tplink/apps/data/qos/dpi/model/c;", "qosSceneModifyInfo", "p0", "Lcom/tplink/apps/data/qos/dpi/model/d;", "params", "o0", "O", "R", "K", "", "e0", "d0", "Lcom/tplink/apps/data/client/model/ClientSampleModel;", "addedClients", "removedClients", "s0", "g0", "level", "h0", "Z", "X", "a0", "L", "i0", "N", "M", "U", "T", "S", "Y", "b0", "", "value", "V", "l0", "j0", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/data/qos/dpi/model/f;", "f0", "dpiSpeedTestBean", "m0", "Lq4/b;", "f", "Lq4/b;", "mDpiQosClientRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "g", "Lkotlin/p;", "W", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "mDpiQosSceneRemoveEvent", "h", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent2;", "_mDpiQosSceneRemoveEvent", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "i", "Ljava/util/Comparator;", "c0", "()Ljava/util/Comparator;", "qosClientComparator", "Landroidx/lifecycle/m0;", "stateHandle", "Lk6/a;", "mDpiQosRepository", "<init>", "(Landroidx/lifecycle/m0;Lk6/a;Lq4/b;)V", "j", "a", "dpi_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DpiQosViewModel extends DpiQosBaseViewModel {
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final a f38717j = new a((u) null);
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f38718k = "qos_mode_scene";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f38719l = "qos_mode_client";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f38720m = "qos_mode_none";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final b f38721f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f38722g = r.a(new DpiQosViewModel$mDpiQosSceneRemoveEvent$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final SingleLiveEvent2<Boolean> f38723h = new SingleLiveEvent2<>((Object) null, 1, (u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final Comparator<ClientSampleModel> f38724i = new f0();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/viewmodel/DpiQosViewModel$a;", "", "", "QOS_MODE_CLIENT", "Ljava/lang/String;", "QOS_MODE_NONE", "QOS_MODE_SCENE", "<init>", "()V", "dpi_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public DpiQosViewModel(@NotNull m0 m0Var, @NotNull k6.a aVar, @NotNull b bVar) {
        super(m0Var, aVar);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "mDpiQosRepository");
        f0.p(bVar, "mDpiQosClientRepository");
        this.f38721f = bVar;
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(DpiQosViewModel dpiQosViewModel) {
        f0.p(dpiQosViewModel, "this$0");
        dpiQosViewModel.f38723h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void P(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Q(DpiQosViewModel dpiQosViewModel) {
        f0.p(dpiQosViewModel, "this$0");
        dpiQosViewModel.o().n(dpiQosViewModel.j());
    }

    /* access modifiers changed from: private */
    public static final int q0(ClientSampleModel clientSampleModel, ClientSampleModel clientSampleModel2) {
        if (clientSampleModel.X() && f0.g(clientSampleModel.H(), Boolean.TRUE)) {
            return -1;
        }
        if (!clientSampleModel2.X() || !f0.g(clientSampleModel2.H(), Boolean.TRUE)) {
            boolean z10 = false;
            if (!f0.g(clientSampleModel.V(), clientSampleModel2.V())) {
                String V = clientSampleModel.V();
                if (!(V == null || V.length() == 0)) {
                    String V2 = clientSampleModel2.V();
                    if (V2 == null || V2.length() == 0) {
                        z10 = true;
                    }
                    if (z10) {
                        return -1;
                    }
                    String V3 = clientSampleModel.V();
                    f0.m(V3);
                    String V4 = clientSampleModel2.V();
                    f0.m(V4);
                    return u.r1(V3, V4, true);
                }
            } else if (clientSampleModel.X() == clientSampleModel2.X()) {
                return 0;
            } else {
                if (!clientSampleModel2.X()) {
                    return -1;
                }
            }
        }
        return 1;
    }

    /* access modifiers changed from: private */
    public static final void t0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void u0(DpiQosViewModel dpiQosViewModel) {
        f0.p(dpiQosViewModel, "this$0");
        dpiQosViewModel.n().n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public static final void v0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final void F(@Nullable String str) {
        if (!(str == null || str.length() == 0)) {
            p().u(CollectionsKt__CollectionsKt.s(str)).R(new x(new DpiQosViewModel$deleteCustomScene$1(this))).M(new y(this)).O(new z(new DpiQosViewModel$deleteCustomScene$3(this))).J0();
        }
    }

    public final void J(boolean z10) {
        r(new d(z10, (Integer) null, (Integer) null, (List) null, 14, (u) null)).subscribe();
    }

    @Nullable
    public final c K() {
        List<c> a10;
        com.tplink.apps.data.qos.dpi.model.b j10 = j();
        if (j10 == null || (a10 = j10.a()) == null) {
            return null;
        }
        for (c next : a10) {
            if (f0.g(next.D(), Boolean.TRUE)) {
                return next;
            }
        }
        return null;
    }

    public final int L() {
        Integer s10 = p().s();
        if (s10 != null) {
            return s10.intValue();
        }
        return 10;
    }

    public final int M() {
        return p().m();
    }

    public final int N() {
        return p().h();
    }

    public final void O() {
        p().x().doOnSubscribe(new a0(new DpiQosViewModel$getDpiQosInfo$1(this))).doFinally(new b0(this)).subscribe();
    }

    @NotNull
    public final String R() {
        return K() != null ? f38718k : a0().isEmpty() ^ true ? f38719l : f38720m;
    }

    public final int S() {
        return p().c();
    }

    public final int T() {
        return p().z();
    }

    public final int U() {
        return p().D();
    }

    @NotNull
    public final String V(float f10) {
        String format = new DecimalFormat("0.##", new DecimalFormatSymbols(Locale.US)).format(Float.valueOf(f10));
        f0.o(format, "DecimalFormat(\"0.##\", De…Locale.US)).format(value)");
        return format;
    }

    @NotNull
    public final SingleLiveEvent2<Boolean> W() {
        return (SingleLiveEvent2) this.f38722g.getValue();
    }

    @NotNull
    public final List<ClientSampleModel> X() {
        return CollectionsKt___CollectionsKt.p5(this.f38721f.j(), e.l());
    }

    public final int Y() {
        return p().A();
    }

    public final int Z(@NotNull String str) {
        f0.p(str, "level");
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f38721f.j()) {
            if (f0.g(((ClientSampleModel) next).a0(), str)) {
                arrayList.add(next);
            }
        }
        return arrayList.size();
    }

    @NotNull
    public final List<ClientSampleModel> a0() {
        ArrayList arrayList = new ArrayList();
        if (l0()) {
            ArrayList<ClientSampleModel> arrayList2 = new ArrayList<>();
            for (Object next : X()) {
                if (f0.g(((ClientSampleModel) next).a0(), "high")) {
                    arrayList2.add(next);
                }
            }
            for (ClientSampleModel clientSampleModel : arrayList2) {
                if (clientSampleModel.X()) {
                    arrayList.add(clientSampleModel);
                }
            }
        } else {
            for (ClientSampleModel next2 : X()) {
                if (next2.X()) {
                    arrayList.add(next2);
                }
            }
        }
        return arrayList;
    }

    public final int b0() {
        return p().r();
    }

    @NotNull
    public final Comparator<ClientSampleModel> c0() {
        return this.f38724i;
    }

    @NotNull
    public final List<String> d0() {
        String str;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object next : e0()) {
            if (f0.g(((c) next).A(), Boolean.TRUE)) {
                arrayList2.add(next);
            }
        }
        for (c cVar : CollectionsKt___CollectionsKt.l5(arrayList2)) {
            if (f0.g(cVar.y(), "custom")) {
                str = cVar.w();
                if (str == null) {
                }
            } else {
                str = com.tplink.apps.feature.qos.dpi.bean.a.b(cVar.y());
            }
            arrayList.add(str);
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.a();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<com.tplink.apps.data.qos.dpi.model.c> e0() {
        /*
            r1 = this;
            com.tplink.apps.data.qos.dpi.model.b r0 = r1.j()
            if (r0 == 0) goto L_0x000c
            java.util.List r0 = r0.a()
            if (r0 != 0) goto L_0x0011
        L_0x000c:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L_0x0011:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.qos.dpi.viewmodel.DpiQosViewModel.e0():java.util.List");
    }

    @NotNull
    public final LiveData<f> f0() {
        return p().j();
    }

    @NotNull
    public final List<ClientSampleModel> g0() {
        return CollectionsKt___CollectionsKt.p5(this.f38721f.l(), e.l());
    }

    @NotNull
    public final List<ClientSampleModel> h0(@NotNull String str) {
        f0.p(str, "level");
        ArrayList arrayList = new ArrayList();
        for (Object next : this.f38721f.l()) {
            if (!f0.g(((ClientSampleModel) next).a0(), str)) {
                arrayList.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.p5(arrayList, e.l());
    }

    public final int i0() {
        Integer n10 = p().n();
        if (n10 != null) {
            return n10.intValue();
        }
        return 5;
    }

    public final boolean j0() {
        return p().y();
    }

    public final boolean k0() {
        return p().i();
    }

    public final boolean l0() {
        return p().E();
    }

    public final boolean m0(@Nullable f fVar) {
        return fVar != null && f0.g("idle", fVar.j()) && fVar.l() && fVar.i() > 0 && ((float) fVar.h()) >= 1024.0f && ((float) fVar.k()) >= 1024.0f && ((float) fVar.h()) / 1024.0f < ((float) M()) && ((float) fVar.k()) / 1024.0f < ((float) T());
    }

    public final boolean n0() {
        return p().p();
    }

    public final void o0(@NotNull d dVar) {
        f0.p(dVar, "params");
        r(dVar).subscribe();
    }

    public final void p0(@Nullable c cVar) {
        if (cVar != null) {
            r(new d(true, (Integer) null, (Integer) null, CollectionsKt__CollectionsKt.s(cVar), 6, (u) null)).subscribe();
        }
    }

    public final void r0(int i10, int i11) {
        r(new d(true, Integer.valueOf(i11), Integer.valueOf(i10), (List) null, 8, (u) null)).subscribe();
    }

    public final void s0(@NotNull List<ClientSampleModel> list, @NotNull List<ClientSampleModel> list2) {
        f0.p(list, "addedClients");
        f0.p(list2, "removedClients");
        Iterable<ClientSampleModel> iterable = list;
        ArrayList arrayList = new ArrayList(v.Z(iterable, 10));
        for (ClientSampleModel d02 : iterable) {
            d02.d0(true);
            arrayList.add(d1.f92397a);
        }
        Iterable<ClientSampleModel> iterable2 = list2;
        ArrayList arrayList2 = new ArrayList(v.Z(iterable2, 10));
        for (ClientSampleModel d03 : iterable2) {
            d03.d0(false);
            arrayList2.add(d1.f92397a);
        }
        b bVar = this.f38721f;
        LinkedHashMap linkedHashMap = new LinkedHashMap(u.u(t0.j(v.Z(iterable, 10)), 16));
        for (ClientSampleModel clientSampleModel : iterable) {
            Pair pair = new Pair(clientSampleModel.T(), clientSampleModel.Z());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        ArrayList arrayList3 = new ArrayList(v.Z(iterable2, 10));
        for (ClientSampleModel T : iterable2) {
            arrayList3.add(T.T());
        }
        bVar.f(linkedHashMap, arrayList3).R(new c0(new DpiQosViewModel$setClientsPriority$5(this))).M(new d0(this)).O(new e0(new DpiQosViewModel$setClientsPriority$7(this))).J0();
    }
}
