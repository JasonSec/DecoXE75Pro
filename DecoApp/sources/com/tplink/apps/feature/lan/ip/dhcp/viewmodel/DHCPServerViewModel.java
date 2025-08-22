package com.tplink.apps.feature.lan.ip.dhcp.viewmodel;

import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.feature.lan.ip.dhcp.view.DHCPModeFragment;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vd.b;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00052\u00020\u0001:\u0001cB\u0019\b\u0007\u0012\u0006\u0010`\u001a\u00020_\u0012\u0006\u0010,\u001a\u00020)¢\u0006\u0004\ba\u0010bJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\bJ\u0006\u0010\n\u001a\u00020\bJ\u000e\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u0004J\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0002J\u0006\u0010\u0014\u001a\u00020\u0004J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u001b\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u001d\u001a\u00020\u0004J\u0006\u0010\u001e\u001a\u00020\u0004J\u0006\u0010\u001f\u001a\u00020\u0004J\u0006\u0010 \u001a\u00020\u0004J\u0006\u0010!\u001a\u00020\u0004J\u0006\u0010#\u001a\u00020\"J\u0006\u0010$\u001a\u00020\u0004J\u0006\u0010%\u001a\u00020\u0004J\u0006\u0010&\u001a\u00020\u0004J\u0006\u0010'\u001a\u00020\bJ\u0006\u0010(\u001a\u00020\u0004R\u0014\u0010,\u001a\u00020)8\u0002X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\"\u00102\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010'\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u00106\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u0010'\u001a\u0004\b4\u0010/\"\u0004\b5\u00101R$\u0010=\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010A\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b>\u00108\u001a\u0004\b?\u0010:\"\u0004\b@\u0010<R$\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bH\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR\u001d\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00040K8\u0006¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\"0K8\u0006¢\u0006\f\n\u0004\bQ\u0010M\u001a\u0004\bR\u0010OR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u00020\u00040K8\u0006¢\u0006\f\n\u0004\bT\u0010M\u001a\u0004\bU\u0010OR\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020\u00040K8\u0006¢\u0006\f\n\u0004\bW\u0010M\u001a\u0004\bX\u0010OR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000b0K8\u0006¢\u0006\f\n\u0004\bZ\u0010M\u001a\u0004\b[\u0010OR\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00040K8\u0006¢\u0006\f\n\u0004\b\u0011\u0010M\u001a\u0004\b]\u0010O¨\u0006d"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "", "ipv4", "", "p", "K", "M", "Lkotlin/d1;", "m0", "t", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "bean", "e0", "A", "B", "enable", "o", "mode", "c0", "q", "isAllowedNull", "V", "(Ljava/lang/String;Ljava/lang/Boolean;)Z", "ip", "lanIp", "subnetMask", "T", "U", "r", "P", "X", "S", "Q", "", "E", "N", "O", "L", "Z", "Y", "Lp5/a;", "c", "Lp5/a;", "dhcpServerRepository", "d", "x", "()Z", "h0", "(Z)V", "dhcpEnable", "e", "R", "i0", "isDhcpServerMode", "f", "Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "H", "()Lcom/tplink/apps/data/lan/ip/dhcp/model/a;", "k0", "(Lcom/tplink/apps/data/lan/ip/dhcp/model/a;)V", "sourceBean", "g", "s", "d0", "currentConfigBean", "h", "Ljava/lang/String;", "I", "()Ljava/lang/String;", "l0", "(Ljava/lang/String;)V", "i", "D", "j0", "Landroidx/lifecycle/f0;", "j", "Landroidx/lifecycle/f0;", "y", "()Landroidx/lifecycle/f0;", "getDHCPConfigResult", "k", "G", "setDHCPConfigResult", "l", "F", "refreshConfigPageEvent", "m", "J", "updateConfigLiveData", "n", "w", "dHCPServerConfig", "z", "getReservationListEmptyEvent", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lp5/a;)V", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class DHCPServerViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final a f31992p = new a((u) null);
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    private static final String f31993q = "0.0.0.0";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p5.a f31994c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f31995d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f31996e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private com.tplink.apps.data.lan.ip.dhcp.model.a f31997f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private com.tplink.apps.data.lan.ip.dhcp.model.a f31998g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private String f31999h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private String f32000i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final f0<Boolean> f32001j = new f0<>();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final f0<Integer> f32002k = new f0<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f32003l = new f0<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final f0<Boolean> f32004m = new f0<>();
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final f0<com.tplink.apps.data.lan.ip.dhcp.model.a> f32005n = new f0<>();
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final f0<Boolean> f32006o = new f0<>();

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/dhcp/viewmodel/DHCPServerViewModel$a;", "", "", "DEFAULT_DNS", "Ljava/lang/String;", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public DHCPServerViewModel(@NotNull m0 m0Var, @NotNull p5.a aVar) {
        super(m0Var);
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        kotlin.jvm.internal.f0.p(aVar, "dhcpServerRepository");
        this.f31994c = aVar;
    }

    /* access modifiers changed from: private */
    public static final void C(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ boolean W(DHCPServerViewModel dHCPServerViewModel, String str, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return dHCPServerViewModel.V(str, bool);
    }

    /* access modifiers changed from: private */
    public static final void a0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void b0(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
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

    private final boolean p(String str) {
        return b.j(str) && b.i(str);
    }

    /* access modifiers changed from: private */
    public static final void u(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void v(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public final boolean A() {
        return this.f31994c.c();
    }

    public final void B() {
        this.f31994c.a().subscribe(new a(new DHCPServerViewModel$getLanInfo$1(this)));
    }

    @Nullable
    public final String D() {
        return this.f32000i;
    }

    public final int E() {
        return this.f31994c.q();
    }

    @NotNull
    public final f0<Boolean> F() {
        return this.f32003l;
    }

    @NotNull
    public final f0<Integer> G() {
        return this.f32002k;
    }

    @Nullable
    public final com.tplink.apps.data.lan.ip.dhcp.model.a H() {
        return this.f31997f;
    }

    @Nullable
    public final String I() {
        return this.f31999h;
    }

    @NotNull
    public final f0<Boolean> J() {
        return this.f32004m;
    }

    public final boolean K() {
        return this.f31994c.p();
    }

    public final boolean L() {
        return this.f31994c.o();
    }

    public final boolean M() {
        return this.f31994c.v();
    }

    public final boolean N() {
        return this.f31994c.h();
    }

    public final boolean O() {
        return this.f31994c.A();
    }

    public final boolean P() {
        return this.f31994c.u();
    }

    public final boolean Q() {
        return this.f31994c.z();
    }

    public final boolean R() {
        return this.f31996e;
    }

    public final boolean S() {
        return this.f31994c.m();
    }

    public final boolean T(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        boolean z10 = false;
        if (str3 == null || str3.length() == 0) {
            return true;
        }
        if (str2 == null || str2.length() == 0) {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return b.c(str, str2, str3);
    }

    public final boolean U(@Nullable String str) {
        String str2;
        if (str == null || (str2 = this.f32000i) == null || this.f31999h == null) {
            return false;
        }
        int a10 = b.a(str2);
        int a11 = b.a(this.f31999h);
        int i10 = a10 & a11;
        return b.a(str) == ((~a11) | i10) || b.a(str) == i10;
    }

    public final boolean V(@NotNull String str, @Nullable Boolean bool) {
        kotlin.jvm.internal.f0.p(str, CpeProfileBean.PdpType.IPV4);
        if (kotlin.jvm.internal.f0.g(bool, Boolean.TRUE) && kotlin.jvm.internal.f0.g(str, "")) {
            return true;
        }
        if (!p(str)) {
            return false;
        }
        int a10 = b.a(str);
        if (!(str.length() == 0) && (-16777216 & a10) != 2130706432) {
            return a10 < b.a("224.0.0.0") || a10 > b.a("255.255.255.255");
        }
        return false;
    }

    public final boolean X() {
        return this.f31994c.C();
    }

    public final boolean Y() {
        return this.f31994c.e();
    }

    public final void Z() {
        this.f31994c.k().subscribe(new d(new DHCPServerViewModel$requestAddressReservationData$1(this)), new e(new DHCPServerViewModel$requestAddressReservationData$2(this)));
    }

    public final void c0(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "mode");
        this.f31996e = kotlin.jvm.internal.f0.g(str, DHCPModeFragment.f31941s);
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar = this.f31998g;
        if (aVar != null) {
            aVar.A(str);
        }
        this.f32004m.n(Boolean.TRUE);
    }

    public final void d0(@Nullable com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        this.f31998g = aVar;
    }

    public final void e0(@NotNull com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        kotlin.jvm.internal.f0.p(aVar, "bean");
        this.f31994c.B(aVar).subscribe(new f(new DHCPServerViewModel$setDHCPConfig$1(this, aVar)), new g(new DHCPServerViewModel$setDHCPConfig$2(this, aVar)));
    }

    public final void h0(boolean z10) {
        this.f31995d = z10;
    }

    public final void i0(boolean z10) {
        this.f31996e = z10;
    }

    public final void j0(@Nullable String str) {
        this.f32000i = str;
    }

    public final void k0(@Nullable com.tplink.apps.data.lan.ip.dhcp.model.a aVar) {
        this.f31997f = aVar;
    }

    public final void l0(@Nullable String str) {
        this.f31999h = str;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v2, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.lang.String} */
    /* JADX WARNING: type inference failed for: r2v4, types: [java.lang.Integer] */
    /* JADX WARNING: type inference failed for: r2v6, types: [java.lang.Integer] */
    /* JADX WARNING: type inference failed for: r2v8, types: [java.lang.Integer] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void m0() {
        /*
            r33 = this;
            r0 = r33
            boolean r1 = r33.P()
            r2 = 0
            if (r1 != 0) goto L_0x0061
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = new com.tplink.apps.data.lan.ip.dhcp.model.a
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x001a
            java.lang.String r3 = r3.y()
            r9 = r3
            goto L_0x001b
        L_0x001a:
            r9 = r2
        L_0x001b:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0025
            java.lang.String r3 = r3.t()
            r10 = r3
            goto L_0x0026
        L_0x0025:
            r10 = r2
        L_0x0026:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0030
            java.lang.String r3 = r3.u()
            r11 = r3
            goto L_0x0031
        L_0x0030:
            r11 = r2
        L_0x0031:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x003b
            java.lang.String r3 = r3.p()
            r12 = r3
            goto L_0x003c
        L_0x003b:
            r12 = r2
        L_0x003c:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0046
            java.lang.String r3 = r3.q()
            r13 = r3
            goto L_0x0047
        L_0x0046:
            r13 = r2
        L_0x0047:
            boolean r3 = r33.X()
            if (r3 == 0) goto L_0x0055
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0055
            java.lang.Integer r2 = r3.w()
        L_0x0055:
            r14 = r2
            r15 = 0
            r16 = 2079(0x81f, float:2.913E-42)
            r17 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x00ed
        L_0x0061:
            boolean r1 = r33.K()
            if (r1 == 0) goto L_0x00c8
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = new com.tplink.apps.data.lan.ip.dhcp.model.a
            r4 = 0
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0074
            java.lang.String r3 = r3.s()
            r5 = r3
            goto L_0x0075
        L_0x0074:
            r5 = r2
        L_0x0075:
            r6 = 0
            r7 = 0
            r8 = 0
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0082
            java.lang.String r3 = r3.y()
            r9 = r3
            goto L_0x0083
        L_0x0082:
            r9 = r2
        L_0x0083:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x008d
            java.lang.String r3 = r3.t()
            r10 = r3
            goto L_0x008e
        L_0x008d:
            r10 = r2
        L_0x008e:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0098
            java.lang.String r3 = r3.u()
            r11 = r3
            goto L_0x0099
        L_0x0098:
            r11 = r2
        L_0x0099:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x00a3
            java.lang.String r3 = r3.p()
            r12 = r3
            goto L_0x00a4
        L_0x00a3:
            r12 = r2
        L_0x00a4:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x00ae
            java.lang.String r3 = r3.q()
            r13 = r3
            goto L_0x00af
        L_0x00ae:
            r13 = r2
        L_0x00af:
            boolean r3 = r33.X()
            if (r3 == 0) goto L_0x00bd
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x00bd
            java.lang.Integer r2 = r3.w()
        L_0x00bd:
            r14 = r2
            r15 = 0
            r16 = 2077(0x81d, float:2.91E-42)
            r17 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x00ed
        L_0x00c8:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            r3 = 0
            if (r1 == 0) goto L_0x00d4
            boolean r1 = r1.r()
            if (r1 != 0) goto L_0x00d4
            r3 = 1
        L_0x00d4:
            if (r3 == 0) goto L_0x00f2
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = new com.tplink.apps.data.lan.ip.dhcp.model.a
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 4094(0xffe, float:5.737E-42)
            r18 = 0
            r4 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L_0x00ed:
            r0.e0(r1)
            goto L_0x0183
        L_0x00f2:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x00fb
            java.lang.String r1 = r1.o()
            goto L_0x00fc
        L_0x00fb:
            r1 = r2
        L_0x00fc:
            java.lang.String r3 = "dhcp_server"
            boolean r1 = kotlin.jvm.internal.f0.g(r1, r3)
            if (r1 == 0) goto L_0x0156
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x010e
            java.lang.String r1 = r1.y()
            r9 = r1
            goto L_0x010f
        L_0x010e:
            r9 = r2
        L_0x010f:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x0119
            java.lang.String r1 = r1.t()
            r10 = r1
            goto L_0x011a
        L_0x0119:
            r10 = r2
        L_0x011a:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x0124
            java.lang.String r1 = r1.u()
            r11 = r1
            goto L_0x0125
        L_0x0124:
            r11 = r2
        L_0x0125:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x012f
            java.lang.String r1 = r1.p()
            r12 = r1
            goto L_0x0130
        L_0x012f:
            r12 = r2
        L_0x0130:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x013a
            java.lang.String r1 = r1.q()
            r13 = r1
            goto L_0x013b
        L_0x013a:
            r13 = r2
        L_0x013b:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = r0.f31998g
            if (r1 == 0) goto L_0x0143
            java.lang.Integer r2 = r1.w()
        L_0x0143:
            r14 = r2
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = new com.tplink.apps.data.lan.ip.dhcp.model.a
            r4 = 1
            r5 = 0
            r6 = 0
            java.lang.String r7 = "dhcp_server"
            r8 = 0
            r15 = 0
            r16 = 2070(0x816, float:2.9E-42)
            r17 = 0
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L_0x00ed
        L_0x0156:
            com.tplink.apps.data.lan.ip.dhcp.model.a r1 = new com.tplink.apps.data.lan.ip.dhcp.model.a
            r19 = 1
            r20 = 0
            r21 = 0
            java.lang.String r22 = "dhcp_relay"
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r0.f31998g
            if (r3 == 0) goto L_0x0168
            java.lang.String r2 = r3.x()
        L_0x0168:
            r23 = r2
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 4070(0xfe6, float:5.703E-42)
            r32 = 0
            r18 = r1
            r18.<init>(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32)
            goto L_0x00ed
        L_0x0183:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel.m0():void");
    }

    public final void o(boolean z10) {
        this.f31995d = z10;
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar = this.f31998g;
        if (aVar != null) {
            aVar.D(z10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x010d, code lost:
        if (kotlin.jvm.internal.f0.g(r0, r3 != null ? r3.w() : null) == false) goto L_0x013d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean q() {
        /*
            r4 = this;
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31997f
            r1 = 0
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.r()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            com.tplink.apps.data.lan.ip.dhcp.model.a r2 = r4.f31998g
            if (r2 == 0) goto L_0x001c
            boolean r2 = r2.r()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            goto L_0x001d
        L_0x001c:
            r2 = r1
        L_0x001d:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            if (r0 != 0) goto L_0x0025
            return r2
        L_0x0025:
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31997f
            if (r0 == 0) goto L_0x002e
            java.lang.String r0 = r0.s()
            goto L_0x002f
        L_0x002e:
            r0 = r1
        L_0x002f:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31998g
            if (r3 == 0) goto L_0x0038
            java.lang.String r3 = r3.s()
            goto L_0x0039
        L_0x0038:
            r3 = r1
        L_0x0039:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x0040
            return r2
        L_0x0040:
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31997f
            if (r0 == 0) goto L_0x0049
            java.lang.String r0 = r0.o()
            goto L_0x004a
        L_0x0049:
            r0 = r1
        L_0x004a:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31998g
            if (r3 == 0) goto L_0x0053
            java.lang.String r3 = r3.o()
            goto L_0x0054
        L_0x0053:
            r3 = r1
        L_0x0054:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x005b
            return r2
        L_0x005b:
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x0064
            java.lang.String r0 = r0.o()
            goto L_0x0065
        L_0x0064:
            r0 = r1
        L_0x0065:
            java.lang.String r3 = "dhcp_server"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x0073
            boolean r0 = r4.P()
            if (r0 != 0) goto L_0x0110
        L_0x0073:
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x007c
            java.lang.String r0 = r0.y()
            goto L_0x007d
        L_0x007c:
            r0 = r1
        L_0x007d:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x0086
            java.lang.String r3 = r3.y()
            goto L_0x0087
        L_0x0086:
            r3 = r1
        L_0x0087:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013d
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x0096
            java.lang.String r0 = r0.t()
            goto L_0x0097
        L_0x0096:
            r0 = r1
        L_0x0097:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x00a0
            java.lang.String r3 = r3.t()
            goto L_0x00a1
        L_0x00a0:
            r3 = r1
        L_0x00a1:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013d
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x00b0
            java.lang.String r0 = r0.u()
            goto L_0x00b1
        L_0x00b0:
            r0 = r1
        L_0x00b1:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x00ba
            java.lang.String r3 = r3.u()
            goto L_0x00bb
        L_0x00ba:
            r3 = r1
        L_0x00bb:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013d
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x00ca
            java.lang.String r0 = r0.p()
            goto L_0x00cb
        L_0x00ca:
            r0 = r1
        L_0x00cb:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x00d4
            java.lang.String r3 = r3.p()
            goto L_0x00d5
        L_0x00d4:
            r3 = r1
        L_0x00d5:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013d
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x00e4
            java.lang.String r0 = r0.q()
            goto L_0x00e5
        L_0x00e4:
            r0 = r1
        L_0x00e5:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x00ee
            java.lang.String r3 = r3.q()
            goto L_0x00ef
        L_0x00ee:
            r3 = r1
        L_0x00ef:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013d
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x00fe
            java.lang.Integer r0 = r0.w()
            goto L_0x00ff
        L_0x00fe:
            r0 = r1
        L_0x00ff:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x0108
            java.lang.Integer r3 = r3.w()
            goto L_0x0109
        L_0x0108:
            r3 = r1
        L_0x0109:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 != 0) goto L_0x0110
            goto L_0x013d
        L_0x0110:
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x0119
            java.lang.String r0 = r0.o()
            goto L_0x011a
        L_0x0119:
            r0 = r1
        L_0x011a:
            java.lang.String r3 = "dhcp_relay"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r3)
            if (r0 == 0) goto L_0x013b
            com.tplink.apps.data.lan.ip.dhcp.model.a r0 = r4.f31998g
            if (r0 == 0) goto L_0x012b
            java.lang.String r0 = r0.x()
            goto L_0x012c
        L_0x012b:
            r0 = r1
        L_0x012c:
            com.tplink.apps.data.lan.ip.dhcp.model.a r3 = r4.f31997f
            if (r3 == 0) goto L_0x0134
            java.lang.String r1 = r3.x()
        L_0x0134:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x013b
            return r2
        L_0x013b:
            r0 = 0
            return r0
        L_0x013d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.dhcp.viewmodel.DHCPServerViewModel.q():boolean");
    }

    public final boolean r() {
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar = this.f31998g;
        String str = null;
        if (!kotlin.jvm.internal.f0.g(aVar != null ? aVar.o() : null, DHCPModeFragment.f31941s)) {
            return true;
        }
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar2 = this.f31998g;
        if (!(aVar2 != null && aVar2.r())) {
            com.tplink.apps.data.lan.ip.dhcp.model.a aVar3 = this.f31998g;
            if (!kotlin.jvm.internal.f0.g(aVar3 != null ? aVar3.s() : null, "on")) {
                return true;
            }
        }
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar4 = this.f31998g;
        int a10 = b.a(aVar4 != null ? aVar4.y() : null);
        com.tplink.apps.data.lan.ip.dhcp.model.a aVar5 = this.f31998g;
        if (aVar5 != null) {
            str = aVar5.t();
        }
        return a10 <= b.a(str);
    }

    @Nullable
    public final com.tplink.apps.data.lan.ip.dhcp.model.a s() {
        return this.f31998g;
    }

    public final void t() {
        this.f31994c.l().subscribe(new b(new DHCPServerViewModel$getDHCPConfig$1(this)), new c(new DHCPServerViewModel$getDHCPConfig$2(this)));
    }

    @NotNull
    public final f0<com.tplink.apps.data.lan.ip.dhcp.model.a> w() {
        return this.f32005n;
    }

    public final boolean x() {
        return this.f31995d;
    }

    @NotNull
    public final f0<Boolean> y() {
        return this.f32001j;
    }

    @NotNull
    public final f0<Boolean> z() {
        return this.f32006o;
    }
}
