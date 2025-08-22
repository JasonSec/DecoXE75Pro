package com.tplink.apps.feature.nat.dmz.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.analysis.SaveResult;
import com.tplink.apps.feature.nat.c;
import com.tplink.apps.feature.nat.dmz.bean.analysis.DmzAnalysis;
import com.tplink.apps.feature.nat.dmz.bean.analysis.DmzSaveInfoReportBean;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import w5.b;
import w5.c;
import x5.a;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010a\u001a\u00020`\u0012\u0006\u0010%\u001a\u00020\"¢\u0006\u0004\bb\u0010cJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bJ\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\bJ\u0006\u0010\r\u001a\u00020\u0004J\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0004J\u0010\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\u0016\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011J\u0006\u0010\u001e\u001a\u00020\u0006J\u0006\u0010\u001f\u001a\u00020\u0006J\u0006\u0010 \u001a\u00020\u0006J\u0006\u0010!\u001a\u00020\u0006R\u0014\u0010%\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001f\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001f\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00060/8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0018058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R$\u0010A\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010H\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010O\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\"\u0010S\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010J\u001a\u0004\bQ\u0010L\"\u0004\bR\u0010NR$\u0010W\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bT\u0010C\u001a\u0004\bU\u0010E\"\u0004\bV\u0010GR\"\u0010[\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bX\u0010C\u001a\u0004\bY\u0010E\"\u0004\bZ\u0010GR\"\u0010_\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\\\u0010C\u001a\u0004\b]\u0010E\"\u0004\b^\u0010G¨\u0006d"}, d2 = {"Lcom/tplink/apps/feature/nat/dmz/viewmodel/DmzSettingViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lw5/c;", "lanIpInfo", "Lkotlin/d1;", "E", "", "T", "Landroidx/lifecycle/LiveData;", "A", "", "Lw5/a;", "r", "F", "Lw5/b;", "info", "X", "", "ip", "P", "Q", "q", "ipv4", "p", "", "u", "t", "checked", "N", "O", "R", "S", "U", "M", "Lx5/a;", "c", "Lx5/a;", "dmzSettingRepository", "Landroidx/lifecycle/f0;", "d", "Landroidx/lifecycle/f0;", "w", "()Landroidx/lifecycle/f0;", "dmzInfoLiveData", "e", "s", "curEditDmzInfoLiveData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "f", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "C", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "selectDeviceEvent", "", "g", "Ljava/util/List;", "z", "()Ljava/util/List;", "ipRangeLimitList", "h", "Lw5/b;", "v", "()Lw5/b;", "b0", "(Lw5/b;)V", "dmzInfoBean", "i", "Ljava/lang/String;", "B", "()Ljava/lang/String;", "e0", "(Ljava/lang/String;)V", "oriInternalIp", "j", "Z", "L", "()Z", "W", "(Z)V", "isClient", "k", "K", "V", "isChanged", "l", "y", "d0", "internalIp", "m", "D", "f0", "startIp", "n", "x", "c0", "endIp", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lx5/a;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DmzSettingViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a f32532c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final f0<Boolean> f32533d = new SingleLiveEvent();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final f0<Boolean> f32534e = new SingleLiveEvent();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32535f = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final List<Integer> f32536g = new ArrayList();
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private b f32537h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f32538i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f32539j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f32540k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f32541l;
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private String f32542m = "";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private String f32543n = "";

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public DmzSettingViewModel(@NotNull m0 m0Var, @NotNull a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "dmzSettingRepository");
        this.f32532c = aVar;
    }

    /* access modifiers changed from: private */
    public final void E(c cVar) {
        List<Integer> list;
        String b10 = vd.b.b(cVar.e() & (cVar.f() + 1));
        kotlin.jvm.internal.f0.o(b10, "getIPv4StringValue(lanIp…lanIpInfo.subnetMask + 1)");
        this.f32542m = b10;
        String b11 = vd.b.b(((cVar.e() & cVar.f()) + (~cVar.f())) - 1);
        kotlin.jvm.internal.f0.o(b11, "getIPv4StringValue((lanI…nfo.subnetMask.inv() - 1)");
        this.f32543n = b11;
        this.f32536g.clear();
        int e10 = cVar.e() & (cVar.f() + 1);
        int e11 = ((cVar.e() & cVar.f()) + (~cVar.f())) - 1;
        int e12 = cVar.e();
        if (e12 == e10) {
            this.f32536g.add(Integer.valueOf(e10 + 1));
        } else if (e12 == e11) {
            this.f32536g.add(Integer.valueOf(e10));
            list = this.f32536g;
            e11--;
            list.add(Integer.valueOf(e11));
        } else {
            if (e12 == e10 + 1) {
                this.f32536g.add(Integer.valueOf(e10));
            } else if (e12 == e11 - 1) {
                this.f32536g.add(Integer.valueOf(e11));
                this.f32536g.add(Integer.valueOf(e10));
                this.f32536g.add(Integer.valueOf(cVar.e() - 1));
                return;
            } else {
                this.f32536g.add(Integer.valueOf(e10));
                this.f32536g.add(Integer.valueOf(cVar.e() - 1));
            }
            this.f32536g.add(Integer.valueOf(cVar.e() + 1));
        }
        list = this.f32536g;
        list.add(Integer.valueOf(e11));
    }

    /* access modifiers changed from: private */
    public static final void G(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void H(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void I(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void J(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final boolean T() {
        return this.f32532c.d();
    }

    /* access modifiers changed from: private */
    public static final void Y(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void Z(DmzSettingViewModel dmzSettingViewModel, b bVar) {
        kotlin.jvm.internal.f0.p(dmzSettingViewModel, "this$0");
        kotlin.jvm.internal.f0.p(bVar, "$info");
        dmzSettingViewModel.f32534e.n(Boolean.TRUE);
        dmzSettingViewModel.f32537h = bVar;
        dmzSettingViewModel.e(DmzAnalysis.CATEGORY_DMZ, "Save", rd.b.a().z(new DmzSaveInfoReportBean(bVar, SaveResult.SUCCESS, (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void a0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    @NotNull
    public final LiveData<Boolean> A() {
        return this.f32532c.c();
    }

    @Nullable
    public final String B() {
        return this.f32538i;
    }

    @NotNull
    public final SingleLiveEvent<Boolean> C() {
        return this.f32535f;
    }

    @NotNull
    public final String D() {
        return this.f32542m;
    }

    public final void F() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f32532c.a());
        arrayList.add(this.f32532c.l().doOnNext(new d(new DmzSettingViewModel$initData$1(this))));
        arrayList.add(this.f32532c.h().doOnSubscribe(new e(new DmzSettingViewModel$initData$2(this))).doOnNext(new f(new DmzSettingViewModel$initData$3(this))).doOnError(new g(new DmzSettingViewModel$initData$4(this))));
        if (this.f32532c.r()) {
            arrayList.add(this.f32532c.b());
        }
        z.mergeDelayError(arrayList).subscribe();
        this.f32537h = this.f32532c.e();
    }

    public final boolean K() {
        return this.f32540k;
    }

    public final boolean L() {
        return this.f32539j;
    }

    public final boolean M() {
        return this.f32532c.k();
    }

    public final boolean N(boolean z10, @NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        b bVar = this.f32537h;
        if (!(bVar != null && bVar.g() == z10)) {
            return true;
        }
        if (!z10 || !O(str)) {
            return false;
        }
        b bVar2 = this.f32537h;
        return !kotlin.jvm.internal.f0.g(bVar2 != null ? bVar2.h() : null, str);
    }

    public final boolean O(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        if ((str.length() == 0) || !vd.b.j(str) || !vd.b.i(str)) {
            return false;
        }
        return this.f32532c.p() ? P(str) : Q(str);
    }

    public final boolean P(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        int a10 = vd.b.a(str);
        return a10 >= vd.b.a(this.f32542m) && a10 <= vd.b.a(this.f32543n);
    }

    public final boolean Q(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        int a10 = vd.b.a(str);
        if (this.f32536g.size() < 2) {
            return false;
        }
        if (this.f32536g.size() == 2) {
            if (a10 < this.f32536g.get(0).intValue() || a10 > this.f32536g.get(1).intValue()) {
                return false;
            }
        } else if (this.f32536g.size() == 3) {
            if (a10 != this.f32536g.get(0).intValue() && (a10 < this.f32536g.get(1).intValue() || a10 > this.f32536g.get(2).intValue())) {
                return false;
            }
        } else if ((a10 < this.f32536g.get(0).intValue() || a10 > this.f32536g.get(1).intValue()) && (a10 < this.f32536g.get(2).intValue() || a10 > this.f32536g.get(3).intValue())) {
            return false;
        }
        return true;
    }

    public final boolean R() {
        return this.f32532c.f();
    }

    public final boolean S() {
        return this.f32532c.j();
    }

    public final boolean U() {
        return this.f32532c.p();
    }

    public final void V(boolean z10) {
        this.f32540k = z10;
    }

    public final void W(boolean z10) {
        this.f32539j = z10;
    }

    public final void X(@NotNull b bVar) {
        b bVar2;
        kotlin.jvm.internal.f0.p(bVar, "info");
        b bVar3 = this.f32537h;
        bVar.k(bVar3 != null ? bVar3.i() : null);
        b bVar4 = this.f32537h;
        bVar.l(bVar4 != null ? bVar4.j() : null);
        if (!S() || bVar.g()) {
            bVar2 = bVar;
        } else {
            b bVar5 = this.f32537h;
            String i10 = bVar5 != null ? bVar5.i() : null;
            b bVar6 = this.f32537h;
            bVar2 = new b(false, (String) null, i10, bVar6 != null ? bVar6.j() : null);
        }
        this.f32532c.i(bVar2).R(new a(new DmzSettingViewModel$setDMZSettingInfo$1(this))).L0(new b(this, bVar), new c(new DmzSettingViewModel$setDMZSettingInfo$3(this, bVar)));
    }

    public final void b0(@Nullable b bVar) {
        this.f32537h = bVar;
    }

    public final void c0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.f32543n = str;
    }

    public final void d0(@Nullable String str) {
        this.f32541l = str;
    }

    public final void e0(@Nullable String str) {
        this.f32538i = str;
    }

    public final void f0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.f32542m = str;
    }

    public final boolean p(@Nullable String str) {
        return vd.b.j(str) && vd.b.i(str);
    }

    public final void q() {
        this.f32532c.a().subscribe();
    }

    @NotNull
    public final LiveData<List<w5.a>> r() {
        return this.f32532c.m();
    }

    @NotNull
    public final f0<Boolean> s() {
        return this.f32534e;
    }

    public final int t() {
        return T() ? c.e.mp_wl_dmz_enable_note_port_forwarding : c.e.mp_wl_dmz_enable_note_virtual_server;
    }

    public final int u() {
        return T() ? c.e.mp_wl_dmz_enable_note_port_forwarding : c.e.mp_wl_dmz_enable_note_virtual_server;
    }

    @Nullable
    public final b v() {
        return this.f32537h;
    }

    @NotNull
    public final f0<Boolean> w() {
        return this.f32533d;
    }

    @NotNull
    public final String x() {
        return this.f32543n;
    }

    @Nullable
    public final String y() {
        return this.f32541l;
    }

    @NotNull
    public final List<Integer> z() {
        return this.f32536g;
    }
}
