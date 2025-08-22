package com.tplink.apps.feature.lan.ip.lanip.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.google.gson.Gson;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.lan.ip.lanip.model.b;
import com.tplink.apps.data.lan.ip.lanip.model.c;
import com.tplink.apps.data.lan.ip.lanip.model.e;
import com.tplink.apps.data.lan.ip.lanip.model.h;
import com.tplink.apps.data.lan.ip.lanip.model.i;
import com.tplink.apps.data.lan.ip.lanip.model.j;
import com.tplink.apps.data.lan.ip.lanip.model.k;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.lan.ip.lanip.bean.analysis.LANIPSaveInfoReportBean;
import com.tplink.apps.feature.lan.ip.lanip.bean.analysis.SaveResult;
import com.tplink.apps.feature.lan.ip.lanip.view.LanIpFragment;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0002¨\u0001B\u001d\b\u0007\u0012\b\u0010¥\u0001\u001a\u00030¤\u0001\u0012\u0006\u0010O\u001a\u00020L¢\u0006\u0006\b¦\u0001\u0010§\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0016\u001a\u00020\u0002H\u0002J\b\u0010\u0017\u001a\u00020\u0002H\u0002J\u0006\u0010\u0014\u001a\u00020\u0006J\u0006\u0010\u0018\u001a\u00020\u0006J\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0006J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u0016\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u0006J\u000e\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0006J\u000e\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0006J\u000e\u0010&\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u0006J\u000e\u0010(\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0006J\u000e\u0010*\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0013J\u000e\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0013J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010-\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010.\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00100\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020/J\u000e\u00101\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00102\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u0013J\u000e\u00103\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020/J\u000e\u00105\u001a\u00020\u00022\u0006\u00104\u001a\u00020\u0006J\u000e\u00106\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00107\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00108\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u00109\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010:\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010;\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010<\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013J\u001a\u0010?\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\n\b\u0002\u0010>\u001a\u0004\u0018\u00010\u0013J\u0006\u0010@\u001a\u00020\u0006J\u0016\u0010C\u001a\u00020\u00062\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013J\u0006\u0010D\u001a\u00020\u0002J\u0006\u0010E\u001a\u00020\u0002J\u0006\u0010F\u001a\u00020\u0006J\b\u0010G\u001a\u0004\u0018\u00010\u0004J\u0006\u0010H\u001a\u00020\u0006J\u0006\u0010I\u001a\u00020\u0002J\u0006\u0010J\u001a\u00020\u0006J\u0006\u0010K\u001a\u00020\u0006R\u0014\u0010O\u001a\u00020L8\u0002X\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010V\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR!\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u00060W8FX\u0002¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[R'\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060]0W8FX\u0002¢\u0006\f\n\u0004\b^\u0010Y\u001a\u0004\b_\u0010[R'\u0010c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0]0W8FX\u0002¢\u0006\f\n\u0004\ba\u0010Y\u001a\u0004\bb\u0010[R!\u0010f\u001a\b\u0012\u0004\u0012\u00020\u00060W8FX\u0002¢\u0006\f\n\u0004\bd\u0010Y\u001a\u0004\be\u0010[R\u001a\u0010j\u001a\b\u0012\u0004\u0012\u00020\u00060g8\u0002X\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u001d\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00060k8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR$\u0010w\u001a\u0004\u0018\u00010/8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010~\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R'\u0010\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0014\n\u0004\b\u0010y\u001a\u0005\b\u0001\u0010{\"\u0005\b\u0001\u0010}R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00030\u00018\u0002X\u0004¢\u0006\u0007\n\u0005\bI\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b\u0016\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b\u0017\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b\u0014\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b7\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\bC\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\bF\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010 \u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b\u0018\u0010e\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R'\u0010£\u0001\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0016\n\u0004\b\t\u0010e\u001a\u0006\b¡\u0001\u0010\u0001\"\u0006\b¢\u0001\u0010\u0001¨\u0006©\u0001"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "k0", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "lanIpBean", "", "needRebootAfterSuccess", "n0", "x", "y", "z", "A", "J", "K", "Lcom/tplink/apps/data/lan/ip/lanip/model/j;", "L", "Lcom/tplink/apps/data/lan/ip/lanip/model/k;", "M", "", "s", "Q", "q", "r", "w", "Q0", "w0", "secondIpEnable", "C0", "D0", "newSubnetMask", "isSecondSubnetMask", "H0", "ipv6Enable", "v0", "rdnssEnable", "B0", "ulaPrefixEnable", "J0", "lifeTimeEnable", "z0", "type", "K0", "F0", "I0", "G0", "u0", "", "x0", "E0", "t0", "y0", "enable", "A0", "R", "t", "D", "G", "F", "I", "H", "isSecondLanIp", "lanIp", "B", "E", "starting", "ending", "u", "L0", "M0", "v", "U", "h0", "p", "g0", "i0", "Lq5/a;", "c", "Lq5/a;", "lanIpRepository", "d", "Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "N", "()Lcom/tplink/apps/data/lan/ip/lanip/model/e;", "N0", "(Lcom/tplink/apps/data/lan/ip/lanip/model/e;)V", "backupLanIpBean", "Landroidx/lifecycle/f0;", "e", "Lkotlin/p;", "j0", "()Landroidx/lifecycle/f0;", "isSaveEnable", "Lcom/tplink/apps/extensions/livedata/a;", "f", "S", "lanIpGetEvent", "g", "T", "lanIpSetEvent", "h", "Z", "refreshViewLiveData", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "i", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "_menuLoadingEvent", "Landroidx/lifecycle/LiveData;", "j", "Landroidx/lifecycle/LiveData;", "Y", "()Landroidx/lifecycle/LiveData;", "menuLoadingEvent", "k", "Ljava/lang/Integer;", "e0", "()Ljava/lang/Integer;", "Y0", "(Ljava/lang/Integer;)V", "tabPosition", "l", "Ljava/lang/String;", "c0", "()Ljava/lang/String;", "W0", "(Ljava/lang/String;)V", "startingAddressPrefix", "m", "O", "O0", "endingAddressPrefix", "Ljava/util/regex/Pattern;", "n", "Ljava/util/regex/Pattern;", "dhcpIpv6AddrPattern", "o", "prefixPatten", "sitePrefixPatten", "V", "()Z", "R0", "(Z)V", "lanIpValid", "a0", "U0", "secondLanIpValid", "b0", "V0", "sitePrefixValid", "f0", "Z0", "ulaPrefixValid", "X", "T0", "lifeTimeValid", "d0", "X0", "startingAddressValid", "P", "P0", "endingAddressValid", "W", "S0", "leaseTimeValid", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;Lq5/a;)V", "a", "ip_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class LanIpViewModel extends BaseSavedStateViewModel {
    public static final int A = 1;
    public static final int B = 2;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final a f32253y = new a((u) null);

    /* renamed from: z  reason: collision with root package name */
    public static final int f32254z = 0;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final q5.a f32255c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private e f32256d = new e((b) null, (c) null, 3, (u) null);
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f32257e = r.a(LanIpViewModel$isSaveEnable$2.f32277a);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f32258f = r.a(LanIpViewModel$lanIpGetEvent$2.f32278a);
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final p f32259g = r.a(LanIpViewModel$lanIpSetEvent$2.f32279a);
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private final p f32260h = r.a(LanIpViewModel$refreshViewLiveData$2.f32280a);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public final SingleLiveEvent<Boolean> f32261i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LiveData<Boolean> f32262j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private Integer f32263k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f32264l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private String f32265m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Pattern f32266n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Pattern f32267o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final Pattern f32268p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f32269q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f32270r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f32271s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f32272t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f32273u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f32274v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f32275w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f32276x;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/lan/ip/lanip/viewmodel/LanIpViewModel$a;", "", "", "COMMON_FAILED", "I", "COMMON_SUCCESS", "COMMON_SUCCESS_AND_NEED_REBOOT", "<init>", "()V", "ip_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public LanIpViewModel(@NotNull m0 m0Var, @NotNull q5.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "lanIpRepository");
        this.f32255c = aVar;
        SingleLiveEvent<Boolean> singleLiveEvent = new SingleLiveEvent<>();
        this.f32261i = singleLiveEvent;
        this.f32262j = singleLiveEvent;
        this.f32263k = 0;
        Pattern compile = Pattern.compile("[a-fA-F0-9]{1,4}");
        f0.o(compile, "compile(\"[a-fA-F0-9]{1,4}\")");
        this.f32266n = compile;
        Pattern compile2 = Pattern.compile("^([a-fA-F0-9]{1,4}:)?(?:[a-fA-F0-9]{1,4}:)?(?:[a-fA-F0-9]{1,4}:)?(?:[a-fA-F0-9]{1,4}:)?([a-fA-F0-9]{1,4})?::$");
        f0.o(compile2, "compile(\"^([a-fA-F0-9]{1…([a-fA-F0-9]{1,4})?::\\$\")");
        this.f32267o = compile2;
        Pattern compile3 = Pattern.compile("^(?!fe80|ff00|FE80|fE80|Fe80|FF00|Ff00|fF00)(?:[a-fA-F0-9]{1,4}:)?(?:[a-fA-F0-9]{1,4}:)?(?:[a-fA-F0-9]{1,4}:)?([a-fA-F0-9]{1,4})?::$");
        f0.o(compile3, "compile(\"^(?!fe80|ff00|F…([a-fA-F0-9]{1,4})?::\\$\")");
        this.f32268p = compile3;
        this.f32269q = true;
        this.f32270r = true;
        this.f32271s = true;
        this.f32272t = true;
        this.f32273u = true;
        this.f32274v = true;
        this.f32275w = true;
        this.f32276x = true;
        k0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r0.o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean A() {
        /*
            r5 = this;
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0014
            java.lang.Boolean r0 = r0.n()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            q5.a r2 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.x()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.c r2 = r2.f()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.h r2 = r2.o()
            if (r2 == 0) goto L_0x002e
            java.lang.Boolean r2 = r2.n()
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            if (r0 != 0) goto L_0x0038
            goto L_0x00c4
        L_0x0038:
            q5.a r0 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.x()
            r3 = 0
            if (r0 == 0) goto L_0x0058
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0058
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0058
            java.lang.Boolean r0 = r0.n()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x0059
        L_0x0058:
            r0 = r3
        L_0x0059:
            if (r0 == 0) goto L_0x005e
        L_0x005b:
            r2 = r3
            goto L_0x00c4
        L_0x005e:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0071
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0071
            java.lang.String r0 = r0.m()
            goto L_0x0072
        L_0x0071:
            r0 = r1
        L_0x0072:
            q5.a r4 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.x()
            if (r4 == 0) goto L_0x008b
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x008b
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x008b
            java.lang.String r4 = r4.m()
            goto L_0x008c
        L_0x008b:
            r4 = r1
        L_0x008c:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x00c4
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x00a5
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x00a5
            java.lang.String r0 = r0.p()
            goto L_0x00a6
        L_0x00a5:
            r0 = r1
        L_0x00a6:
            q5.a r4 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.x()
            if (r4 == 0) goto L_0x00be
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x00be
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x00be
            java.lang.String r1 = r4.p()
        L_0x00be:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x005b
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.A():boolean");
    }

    public static /* synthetic */ boolean C(LanIpViewModel lanIpViewModel, boolean z10, String str, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        return lanIpViewModel.B(z10, str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v3, resolved type: com.tplink.apps.data.lan.ip.lanip.model.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.lang.Integer} */
    /* JADX WARNING: type inference failed for: r1v4, types: [com.tplink.apps.data.lan.ip.lanip.model.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.lan.ip.lanip.model.e J() {
        /*
            r14 = this;
            boolean r0 = r14.h0()
            r1 = 0
            if (r0 == 0) goto L_0x004e
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = new com.tplink.apps.data.lan.ip.lanip.model.e
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r2 = r2.e()
            com.tplink.apps.data.lan.ip.lanip.model.c r13 = new com.tplink.apps.data.lan.ip.lanip.model.c
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x001f
            java.lang.Boolean r3 = r3.n()
            r4 = r3
            goto L_0x0020
        L_0x001f:
            r4 = r1
        L_0x0020:
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x002e
            java.lang.String r3 = r3.l()
            r5 = r3
            goto L_0x002f
        L_0x002e:
            r5 = r1
        L_0x002f:
            r6 = 0
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x003c
            com.tplink.apps.data.lan.ip.lanip.model.a r1 = r3.m()
        L_0x003c:
            r7 = r1
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.tplink.apps.data.lan.ip.lanip.model.j r12 = r14.L()
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0.<init>(r2, r13)
            goto L_0x00ba
        L_0x004e:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = new com.tplink.apps.data.lan.ip.lanip.model.e
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r2 = r2.e()
            com.tplink.apps.data.lan.ip.lanip.model.c r13 = new com.tplink.apps.data.lan.ip.lanip.model.c
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x0066
            java.lang.Boolean r3 = r3.n()
            r4 = r3
            goto L_0x0067
        L_0x0066:
            r4 = r1
        L_0x0067:
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x0075
            java.lang.String r3 = r3.l()
            r5 = r3
            goto L_0x0076
        L_0x0075:
            r5 = r1
        L_0x0076:
            r6 = 0
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x0085
            com.tplink.apps.data.lan.ip.lanip.model.a r3 = r3.m()
            r7 = r3
            goto L_0x0086
        L_0x0085:
            r7 = r1
        L_0x0086:
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x0094
            java.lang.String r3 = r3.t()
            r8 = r3
            goto L_0x0095
        L_0x0094:
            r8 = r1
        L_0x0095:
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x00a3
            java.lang.String r3 = r3.q()
            r9 = r3
            goto L_0x00a4
        L_0x00a3:
            r9 = r1
        L_0x00a4:
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r14.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r3 = r3.f()
            if (r3 == 0) goto L_0x00b0
            java.lang.Integer r1 = r3.s()
        L_0x00b0:
            r10 = r1
            r11 = 0
            r12 = 0
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r0.<init>(r2, r13)
        L_0x00ba:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.J():com.tplink.apps.data.lan.ip.lanip.model.e");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: java.lang.Boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.Integer} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: java.lang.Integer} */
    /* JADX WARNING: type inference failed for: r2v4, types: [java.lang.Boolean] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.lan.ip.lanip.model.e K() {
        /*
            r23 = this;
            r0 = r23
            boolean r1 = r23.h0()
            r2 = 0
            if (r1 == 0) goto L_0x004f
            com.tplink.apps.data.lan.ip.lanip.model.e r1 = new com.tplink.apps.data.lan.ip.lanip.model.e
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r3 = r3.e()
            com.tplink.apps.data.lan.ip.lanip.model.c r14 = new com.tplink.apps.data.lan.ip.lanip.model.c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0021
            java.lang.Boolean r4 = r4.n()
            r5 = r4
            goto L_0x0022
        L_0x0021:
            r5 = r2
        L_0x0022:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0030
            java.lang.String r4 = r4.l()
            r6 = r4
            goto L_0x0031
        L_0x0030:
            r6 = r2
        L_0x0031:
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0042
            java.lang.Boolean r2 = r4.p()
        L_0x0042:
            r12 = r2
            com.tplink.apps.data.lan.ip.lanip.model.j r13 = r23.L()
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.<init>(r3, r14)
            return r1
        L_0x004f:
            com.tplink.apps.data.lan.ip.lanip.model.e r1 = new com.tplink.apps.data.lan.ip.lanip.model.e
            com.tplink.apps.data.lan.ip.lanip.model.e r3 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r3 = r3.e()
            com.tplink.apps.data.lan.ip.lanip.model.c r14 = new com.tplink.apps.data.lan.ip.lanip.model.c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0067
            java.lang.Boolean r4 = r4.n()
            r5 = r4
            goto L_0x0068
        L_0x0067:
            r5 = r2
        L_0x0068:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0076
            java.lang.String r4 = r4.l()
            r6 = r4
            goto L_0x0077
        L_0x0076:
            r6 = r2
        L_0x0077:
            com.tplink.apps.data.lan.ip.lanip.model.h r7 = new com.tplink.apps.data.lan.ip.lanip.model.h
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x008e
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x008e
            java.lang.Boolean r4 = r4.l()
            r16 = r4
            goto L_0x0090
        L_0x008e:
            r16 = r2
        L_0x0090:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x00a5
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x00a5
            java.lang.Boolean r4 = r4.n()
            r17 = r4
            goto L_0x00a7
        L_0x00a5:
            r17 = r2
        L_0x00a7:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            r8 = 0
            if (r4 == 0) goto L_0x00c1
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x00c1
            java.lang.Boolean r4 = r4.n()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r9)
            goto L_0x00c2
        L_0x00c1:
            r4 = r8
        L_0x00c2:
            if (r4 == 0) goto L_0x00d9
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x00d9
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x00d9
            java.lang.String r4 = r4.p()
            r18 = r4
            goto L_0x00db
        L_0x00d9:
            r18 = r2
        L_0x00db:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x00f4
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x00f4
            java.lang.Boolean r4 = r4.n()
            java.lang.Boolean r9 = java.lang.Boolean.TRUE
            boolean r4 = kotlin.jvm.internal.f0.g(r4, r9)
            goto L_0x00f5
        L_0x00f4:
            r4 = r8
        L_0x00f5:
            if (r4 == 0) goto L_0x010c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x010c
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x010c
            java.lang.String r4 = r4.m()
            r19 = r4
            goto L_0x010e
        L_0x010c:
            r19 = r2
        L_0x010e:
            r20 = 0
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0125
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x0125
            java.lang.Boolean r4 = r4.k()
            r21 = r4
            goto L_0x0127
        L_0x0125:
            r21 = r2
        L_0x0127:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x013f
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x013f
            java.lang.Boolean r4 = r4.k()
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            boolean r8 = kotlin.jvm.internal.f0.g(r4, r8)
        L_0x013f:
            if (r8 == 0) goto L_0x0156
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0156
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x0156
            java.lang.Integer r4 = r4.j()
            r22 = r4
            goto L_0x0158
        L_0x0156:
            r22 = r2
        L_0x0158:
            r15 = r7
            r15.<init>(r16, r17, r18, r19, r20, r21, r22)
            r8 = 0
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x016b
            java.lang.String r4 = r4.t()
            r9 = r4
            goto L_0x016c
        L_0x016b:
            r9 = r2
        L_0x016c:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x017a
            java.lang.String r4 = r4.q()
            r10 = r4
            goto L_0x017b
        L_0x017a:
            r10 = r2
        L_0x017b:
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0187
            java.lang.Integer r2 = r4.s()
        L_0x0187:
            r11 = r2
            r12 = 0
            r13 = 0
            r4 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13)
            r1.<init>(r3, r14)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.K():com.tplink.apps.data.lan.ip.lanip.model.e");
    }

    private final j L() {
        c f10 = this.f32256d.f();
        j r10 = f10 != null ? f10.r() : null;
        String i10 = r10 != null ? r10.i() : null;
        if (i10 != null) {
            int hashCode = i10.hashCode();
            if (hashCode != -892481938) {
                if (hashCode != -370814081) {
                    if (hashCode == 115882 && i10.equals("ula")) {
                        return new j("ula", (String) null, (Integer) null, M());
                    }
                } else if (i10.equals("delegated")) {
                    return new j("delegated", (String) null, (Integer) null, (k) null);
                }
            } else if (i10.equals("static")) {
                return new j("static", r10.g(), r10.h(), (k) null);
            }
        }
        return new j((String) null, (String) null, (Integer) null, (k) null, 15, (u) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000b, code lost:
        r1 = r1.r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.tplink.apps.data.lan.ip.lanip.model.k M() {
        /*
            r20 = this;
            r0 = r20
            com.tplink.apps.data.lan.ip.lanip.model.e r1 = r0.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r1 = r1.f()
            r2 = 0
            if (r1 == 0) goto L_0x0016
            com.tplink.apps.data.lan.ip.lanip.model.j r1 = r1.r()
            if (r1 == 0) goto L_0x0016
            com.tplink.apps.data.lan.ip.lanip.model.k r1 = r1.j()
            goto L_0x0017
        L_0x0016:
            r1 = r2
        L_0x0017:
            if (r1 == 0) goto L_0x001e
            java.lang.String r3 = r1.k()
            goto L_0x001f
        L_0x001e:
            r3 = r2
        L_0x001f:
            java.lang.String r4 = "auto"
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r4)
            if (r3 == 0) goto L_0x003a
            com.tplink.apps.data.lan.ip.lanip.model.k r2 = new com.tplink.apps.data.lan.ip.lanip.model.k
            java.lang.String r5 = "auto"
            r6 = 0
            r7 = 0
            java.lang.Boolean r8 = r1.h()
            r9 = 0
            r10 = 16
            r11 = 0
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            goto L_0x0063
        L_0x003a:
            com.tplink.apps.data.lan.ip.lanip.model.k r3 = new com.tplink.apps.data.lan.ip.lanip.model.k
            java.lang.String r13 = "static"
            if (r1 == 0) goto L_0x0046
            java.lang.String r4 = r1.i()
            r14 = r4
            goto L_0x0047
        L_0x0046:
            r14 = r2
        L_0x0047:
            if (r1 == 0) goto L_0x004f
            java.lang.Integer r4 = r1.j()
            r15 = r4
            goto L_0x0050
        L_0x004f:
            r15 = r2
        L_0x0050:
            if (r1 == 0) goto L_0x0056
            java.lang.Boolean r2 = r1.h()
        L_0x0056:
            r16 = r2
            r17 = 0
            r18 = 16
            r19 = 0
            r12 = r3
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r2 = r3
        L_0x0063:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.M():com.tplink.apps.data.lan.ip.lanip.model.k");
    }

    /* access modifiers changed from: private */
    public final String Q(String str) {
        int i10 = -1;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (str.charAt(length) == ':') {
                    i10 = length;
                    break;
                } else if (i11 < 0) {
                    break;
                } else {
                    length = i11;
                }
            }
        }
        String substring = str.substring(0, i10 + 1);
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    private final void k0() {
        this.f32255c.a().subscribe(new a(new LanIpViewModel$lanIpGetV1$1(this)), new b(new LanIpViewModel$lanIpGetV1$2(this)));
    }

    /* access modifiers changed from: private */
    public static final void l0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void m0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void n0(e eVar, boolean z10) {
        if (eVar != null) {
            this.f32255c.m(eVar, z10).R(new c(new LanIpViewModel$lanIpSetV1$1$1(this))).L(new d(this)).L0(new e(z10, this, eVar), new f(new LanIpViewModel$lanIpSetV1$1$4(this, eVar)));
        }
    }

    static /* synthetic */ void o0(LanIpViewModel lanIpViewModel, e eVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = lanIpViewModel.f32255c.x();
        }
        lanIpViewModel.n0(eVar, z10);
    }

    /* access modifiers changed from: private */
    public static final void p0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void q() {
        Boolean bool;
        androidx.lifecycle.f0<Boolean> f0Var;
        h o10;
        h o11;
        c f10 = this.f32256d.f();
        String str = null;
        boolean z10 = true;
        if (f0.g(f10 != null ? f10.t() : null, "static")) {
            c f11 = this.f32256d.f();
            String q10 = f11 != null ? f11.q() : null;
            if (q10 == null || q10.length() == 0) {
                this.f32271s = false;
                f0Var = j0();
                bool = Boolean.FALSE;
                f0Var.n(bool);
            }
        }
        c f12 = this.f32256d.f();
        if (f0.g((f12 == null || (o11 = f12.o()) == null) ? null : o11.p(), "static")) {
            c f13 = this.f32256d.f();
            if (!(f13 == null || (o10 = f13.o()) == null)) {
                str = o10.m();
            }
            if (!(str == null || str.length() == 0)) {
                z10 = false;
            }
            if (z10) {
                this.f32272t = false;
                f0Var = j0();
                bool = Boolean.FALSE;
                f0Var.n(bool);
            }
        }
        f0Var = j0();
        bool = Boolean.valueOf(s());
        f0Var.n(bool);
    }

    /* access modifiers changed from: private */
    public static final void q0(LanIpViewModel lanIpViewModel) {
        f0.p(lanIpViewModel, "this$0");
        lanIpViewModel.f32261i.n(Boolean.FALSE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r0.r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void r() {
        /*
            r5 = this;
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x0014
            java.lang.String r0 = r0.i()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            java.lang.String r2 = "static"
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L_0x004a
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0032
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x0032
            java.lang.String r0 = r0.g()
            goto L_0x0033
        L_0x0032:
            r0 = r1
        L_0x0033:
            if (r0 == 0) goto L_0x003e
            int r0 = r0.length()
            if (r0 != 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r0 = r4
            goto L_0x003f
        L_0x003e:
            r0 = r3
        L_0x003f:
            if (r0 == 0) goto L_0x004a
            r5.f32271s = r4
        L_0x0043:
            androidx.lifecycle.f0 r0 = r5.j0()
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            goto L_0x009d
        L_0x004a:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0063
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x0063
            com.tplink.apps.data.lan.ip.lanip.model.k r0 = r0.j()
            if (r0 == 0) goto L_0x0063
            java.lang.String r0 = r0.k()
            goto L_0x0064
        L_0x0063:
            r0 = r1
        L_0x0064:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            if (r0 == 0) goto L_0x0091
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0082
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x0082
            com.tplink.apps.data.lan.ip.lanip.model.k r0 = r0.j()
            if (r0 == 0) goto L_0x0082
            java.lang.String r1 = r0.i()
        L_0x0082:
            if (r1 == 0) goto L_0x008c
            int r0 = r1.length()
            if (r0 != 0) goto L_0x008b
            goto L_0x008c
        L_0x008b:
            r3 = r4
        L_0x008c:
            if (r3 == 0) goto L_0x0091
            r5.f32272t = r4
            goto L_0x0043
        L_0x0091:
            androidx.lifecycle.f0 r0 = r5.j0()
            boolean r1 = r5.s()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
        L_0x009d:
            r0.n(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.r():void");
    }

    /* access modifiers changed from: private */
    public static final void r0(boolean z10, LanIpViewModel lanIpViewModel, e eVar) {
        f0.p(lanIpViewModel, "this$0");
        td.a.e(LanIpFragment.f32111v, " needRebootAfterSuccess = " + z10);
        lanIpViewModel.T().n(new com.tplink.apps.extensions.livedata.a(Integer.valueOf(z10 ? 2 : 0)));
        Gson a10 = rd.b.a();
        b e10 = eVar.e();
        String o10 = e10 != null ? e10.o() : null;
        b e11 = eVar.e();
        lanIpViewModel.e(w7.a.f35201b, "Entry", a10.z(new LANIPSaveInfoReportBean(o10, e11 != null ? e11.v() : null, SaveResult.SUCCESS, (String) null)));
    }

    /* access modifiers changed from: private */
    public static final void s0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r0.s();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean x() {
        /*
            r5 = this;
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r0 = r0.e()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.lan.ip.lanip.model.i r0 = r0.s()
            if (r0 == 0) goto L_0x0014
            java.lang.Boolean r0 = r0.f()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            q5.a r2 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.x()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.b r2 = r2.e()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.i r2 = r2.s()
            if (r2 == 0) goto L_0x002e
            java.lang.Boolean r2 = r2.f()
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            if (r0 != 0) goto L_0x0038
            goto L_0x00c4
        L_0x0038:
            q5.a r0 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.x()
            r3 = 0
            if (r0 == 0) goto L_0x0058
            com.tplink.apps.data.lan.ip.lanip.model.b r0 = r0.e()
            if (r0 == 0) goto L_0x0058
            com.tplink.apps.data.lan.ip.lanip.model.i r0 = r0.s()
            if (r0 == 0) goto L_0x0058
            java.lang.Boolean r0 = r0.f()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x0059
        L_0x0058:
            r0 = r3
        L_0x0059:
            if (r0 == 0) goto L_0x005e
        L_0x005b:
            r2 = r3
            goto L_0x00c4
        L_0x005e:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r0 = r0.e()
            if (r0 == 0) goto L_0x0071
            com.tplink.apps.data.lan.ip.lanip.model.i r0 = r0.s()
            if (r0 == 0) goto L_0x0071
            java.lang.String r0 = r0.g()
            goto L_0x0072
        L_0x0071:
            r0 = r1
        L_0x0072:
            q5.a r4 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.x()
            if (r4 == 0) goto L_0x008b
            com.tplink.apps.data.lan.ip.lanip.model.b r4 = r4.e()
            if (r4 == 0) goto L_0x008b
            com.tplink.apps.data.lan.ip.lanip.model.i r4 = r4.s()
            if (r4 == 0) goto L_0x008b
            java.lang.String r4 = r4.g()
            goto L_0x008c
        L_0x008b:
            r4 = r1
        L_0x008c:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            if (r0 == 0) goto L_0x00c4
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.b r0 = r0.e()
            if (r0 == 0) goto L_0x00a5
            com.tplink.apps.data.lan.ip.lanip.model.i r0 = r0.s()
            if (r0 == 0) goto L_0x00a5
            java.lang.String r0 = r0.h()
            goto L_0x00a6
        L_0x00a5:
            r0 = r1
        L_0x00a6:
            q5.a r4 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.x()
            if (r4 == 0) goto L_0x00be
            com.tplink.apps.data.lan.ip.lanip.model.b r4 = r4.e()
            if (r4 == 0) goto L_0x00be
            com.tplink.apps.data.lan.ip.lanip.model.i r4 = r4.s()
            if (r4 == 0) goto L_0x00be
            java.lang.String r1 = r4.h()
        L_0x00be:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x005b
        L_0x00c4:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.x():boolean");
    }

    private final boolean y() {
        c f10;
        j r10;
        k j10;
        j r11;
        k j11;
        j r12;
        k j12;
        c f11;
        j r13;
        k j13;
        j r14;
        k j14;
        c f12;
        j r15;
        k j15;
        j r16;
        k j16;
        c f13;
        j r17;
        j r18;
        c f14;
        j r19;
        j r20;
        c f15;
        c f16;
        c f17;
        h o10;
        h o11;
        c f18;
        c f19;
        c f20;
        c f21;
        c f22;
        c f23;
        c f24 = this.f32256d.f();
        Boolean bool = null;
        Boolean n10 = f24 != null ? f24.n() : null;
        e x10 = this.f32255c.x();
        if (!f0.g(n10, (x10 == null || (f23 = x10.f()) == null) ? null : f23.n())) {
            return true;
        }
        e x11 = this.f32255c.x();
        if (!((x11 == null || (f22 = x11.f()) == null) ? false : f0.g(f22.n(), Boolean.FALSE))) {
            c f25 = this.f32256d.f();
            String l10 = f25 != null ? f25.l() : null;
            e x12 = this.f32255c.x();
            if (!f0.g(l10, (x12 == null || (f21 = x12.f()) == null) ? null : f21.l())) {
                return true;
            }
            c f26 = this.f32256d.f();
            String t10 = f26 != null ? f26.t() : null;
            e x13 = this.f32255c.x();
            if (!f0.g(t10, (x13 == null || (f20 = x13.f()) == null) ? null : f20.t())) {
                return true;
            }
            c f27 = this.f32256d.f();
            String q10 = f27 != null ? f27.q() : null;
            e x14 = this.f32255c.x();
            if (!f0.g(q10, (x14 == null || (f19 = x14.f()) == null) ? null : f19.q())) {
                return true;
            }
            c f28 = this.f32256d.f();
            Integer s10 = f28 != null ? f28.s() : null;
            e x15 = this.f32255c.x();
            if (!f0.g(s10, (x15 == null || (f18 = x15.f()) == null) ? null : f18.s())) {
                return true;
            }
            c f29 = this.f32256d.f();
            Boolean l11 = (f29 == null || (o11 = f29.o()) == null) ? null : o11.l();
            e x16 = this.f32255c.x();
            if (!f0.g(l11, (x16 == null || (f17 = x16.f()) == null || (o10 = f17.o()) == null) ? null : o10.l()) || A() || z()) {
                return true;
            }
            c f30 = this.f32256d.f();
            com.tplink.apps.data.lan.ip.lanip.model.a m10 = f30 != null ? f30.m() : null;
            e x17 = this.f32255c.x();
            if (!f0.g(m10, (x17 == null || (f16 = x17.f()) == null) ? null : f16.m())) {
                return true;
            }
            c f31 = this.f32256d.f();
            Boolean p10 = f31 != null ? f31.p() : null;
            e x18 = this.f32255c.x();
            if (!f0.g(p10, (x18 == null || (f15 = x18.f()) == null) ? null : f15.p())) {
                return true;
            }
            c f32 = this.f32256d.f();
            String i10 = (f32 == null || (r20 = f32.r()) == null) ? null : r20.i();
            e x19 = this.f32255c.x();
            if (!f0.g(i10, (x19 == null || (f14 = x19.f()) == null || (r19 = f14.r()) == null) ? null : r19.i())) {
                return true;
            }
            c f33 = this.f32256d.f();
            String g10 = (f33 == null || (r18 = f33.r()) == null) ? null : r18.g();
            e x20 = this.f32255c.x();
            if (!f0.g(g10, (x20 == null || (f13 = x20.f()) == null || (r17 = f13.r()) == null) ? null : r17.g())) {
                return true;
            }
            c f34 = this.f32256d.f();
            String k10 = (f34 == null || (r16 = f34.r()) == null || (j16 = r16.j()) == null) ? null : j16.k();
            e x21 = this.f32255c.x();
            if (!f0.g(k10, (x21 == null || (f12 = x21.f()) == null || (r15 = f12.r()) == null || (j15 = r15.j()) == null) ? null : j15.k())) {
                return true;
            }
            c f35 = this.f32256d.f();
            String i11 = (f35 == null || (r14 = f35.r()) == null || (j14 = r14.j()) == null) ? null : j14.i();
            e x22 = this.f32255c.x();
            if (!f0.g(i11, (x22 == null || (f11 = x22.f()) == null || (r13 = f11.r()) == null || (j13 = r13.j()) == null) ? null : j13.i())) {
                return true;
            }
            c f36 = this.f32256d.f();
            if ((f36 == null || (r12 = f36.r()) == null || (j12 = r12.j()) == null) ? false : f0.g(j12.l(), Boolean.TRUE)) {
                c f37 = this.f32256d.f();
                Boolean h10 = (f37 == null || (r11 = f37.r()) == null || (j11 = r11.j()) == null) ? null : j11.h();
                e x23 = this.f32255c.x();
                if (!(x23 == null || (f10 = x23.f()) == null || (r10 = f10.r()) == null || (j10 = r10.j()) == null)) {
                    bool = j10.h();
                }
                if (!f0.g(h10, bool)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0009, code lost:
        r0 = r0.o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean z() {
        /*
            r5 = this;
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            r1 = 0
            if (r0 == 0) goto L_0x0014
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0014
            java.lang.Boolean r0 = r0.k()
            goto L_0x0015
        L_0x0014:
            r0 = r1
        L_0x0015:
            q5.a r2 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r2 = r2.x()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.c r2 = r2.f()
            if (r2 == 0) goto L_0x002e
            com.tplink.apps.data.lan.ip.lanip.model.h r2 = r2.o()
            if (r2 == 0) goto L_0x002e
            java.lang.Boolean r2 = r2.k()
            goto L_0x002f
        L_0x002e:
            r2 = r1
        L_0x002f:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r2)
            r2 = 1
            if (r0 != 0) goto L_0x0037
            goto L_0x008e
        L_0x0037:
            q5.a r0 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r0.x()
            r3 = 0
            if (r0 == 0) goto L_0x0057
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0057
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x0057
            java.lang.Boolean r0 = r0.k()
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r4)
            goto L_0x0058
        L_0x0057:
            r0 = r3
        L_0x0058:
            if (r0 == 0) goto L_0x005c
        L_0x005a:
            r2 = r3
            goto L_0x008e
        L_0x005c:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r5.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x006f
            com.tplink.apps.data.lan.ip.lanip.model.h r0 = r0.o()
            if (r0 == 0) goto L_0x006f
            java.lang.Integer r0 = r0.j()
            goto L_0x0070
        L_0x006f:
            r0 = r1
        L_0x0070:
            q5.a r4 = r5.f32255c
            com.tplink.apps.data.lan.ip.lanip.model.e r4 = r4.x()
            if (r4 == 0) goto L_0x0088
            com.tplink.apps.data.lan.ip.lanip.model.c r4 = r4.f()
            if (r4 == 0) goto L_0x0088
            com.tplink.apps.data.lan.ip.lanip.model.h r4 = r4.o()
            if (r4 == 0) goto L_0x0088
            java.lang.Integer r1 = r4.j()
        L_0x0088:
            boolean r0 = kotlin.jvm.internal.f0.g(r0, r1)
            if (r0 != 0) goto L_0x005a
        L_0x008e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.z():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r0.r();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void A0(boolean r2) {
        /*
            r1 = this;
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r1.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0013
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x0013
            com.tplink.apps.data.lan.ip.lanip.model.k r0 = r0.j()
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            if (r0 != 0) goto L_0x0017
            goto L_0x001e
        L_0x0017:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.m(r2)
        L_0x001e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.A0(boolean):void");
    }

    public final boolean B(boolean z10, @Nullable String str) {
        i s10;
        i s11;
        b e10 = this.f32256d.e();
        String str2 = null;
        String o10 = e10 != null ? e10.o() : null;
        b e11 = this.f32256d.e();
        String v10 = e11 != null ? e11.v() : null;
        b e12 = this.f32256d.e();
        String g10 = (e12 == null || (s11 = e12.s()) == null) ? null : s11.g();
        b e13 = this.f32256d.e();
        if (!(e13 == null || (s10 = e13.s()) == null)) {
            str2 = s10.h();
        }
        if (z10) {
            if (str == null) {
                str = g10;
            }
            int a10 = vd.b.a(str);
            int i10 = ~vd.b.a(str2);
            int i11 = a10 & i10;
            if (i11 != 0 && !f0.g(vd.b.b(i11), vd.b.b(i10))) {
                return true;
            }
        } else {
            if (str == null) {
                str = o10;
            }
            int a11 = vd.b.a(str);
            int i12 = ~vd.b.a(v10);
            int i13 = a11 & i12;
            if (i13 != 0 && !f0.g(vd.b.b(i13), vd.b.b(i12))) {
                return true;
            }
        }
        return false;
    }

    public final void B0(boolean z10) {
        if (h0()) {
            c f10 = this.f32256d.f();
            if (f10 != null) {
                f10.y(Boolean.valueOf(z10));
                return;
            }
            return;
        }
        c f11 = this.f32256d.f();
        h o10 = f11 != null ? f11.o() : null;
        if (o10 != null) {
            o10.s(Boolean.valueOf(z10));
        }
    }

    public final void C0(boolean z10) {
        b e10 = this.f32256d.e();
        i s10 = e10 != null ? e10.s() : null;
        if (s10 != null) {
            s10.i(Boolean.valueOf(z10));
        }
    }

    public final boolean D(@NotNull String str) {
        f0.p(str, "s");
        return this.f32267o.matcher(str).matches();
    }

    public final void D0(@NotNull String str) {
        f0.p(str, "s");
        b e10 = this.f32256d.e();
        i s10 = e10 != null ? e10.s() : null;
        if (s10 != null) {
            s10.j(str);
        }
    }

    public final boolean E() {
        i s10;
        b e10 = this.f32256d.e();
        if (!(e10 != null ? f0.g(e10.t(), Boolean.TRUE) : false)) {
            return false;
        }
        b e11 = this.f32256d.e();
        return ((e11 == null || (s10 = e11.s()) == null) ? false : f0.g(s10.f(), Boolean.TRUE)) && !C(this, true, (String) null, 2, (Object) null);
    }

    public final void E0(@NotNull String str) {
        f0.p(str, "s");
        if (h0()) {
            c f10 = this.f32256d.f();
            j r10 = f10 != null ? f10.r() : null;
            if (r10 != null) {
                r10.k(str);
                return;
            }
            return;
        }
        c f11 = this.f32256d.f();
        if (f11 != null) {
            f11.z(str);
        }
    }

    public final boolean F(@NotNull String str) {
        f0.p(str, "s");
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (u.u2(lowerCase, "fe80", false, 2, (Object) null)) {
            return false;
        }
        String lowerCase2 = str.toLowerCase(locale);
        f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return !u.u2(lowerCase2, "ff00", false, 2, (Object) null);
    }

    public final void F0(@NotNull String str) {
        f0.p(str, "type");
        if (h0()) {
            c f10 = this.f32256d.f();
            j r10 = f10 != null ? f10.r() : null;
            if (r10 != null) {
                r10.m(str);
                return;
            }
            return;
        }
        c f11 = this.f32256d.f();
        if (f11 != null) {
            f11.C(str);
        }
    }

    public final boolean G(@NotNull String str) {
        f0.p(str, "s");
        return this.f32268p.matcher(str).matches();
    }

    public final void G0(@NotNull String str) {
        f0.p(str, "s");
        c f10 = this.f32256d.f();
        com.tplink.apps.data.lan.ip.lanip.model.a m10 = f10 != null ? f10.m() : null;
        if (m10 != null) {
            m10.k(str);
        }
    }

    public final boolean H(@NotNull String str) {
        f0.p(str, "s");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return u.u2(lowerCase, "fd", false, 2, (Object) null);
    }

    public final void H0(@NotNull String str, boolean z10) {
        f0.p(str, "newSubnetMask");
        if (z10) {
            b e10 = this.f32256d.e();
            i s10 = e10 != null ? e10.s() : null;
            if (s10 != null) {
                s10.k(str);
                return;
            }
            return;
        }
        b e11 = this.f32256d.e();
        if (e11 != null) {
            e11.F(str);
        }
    }

    public final boolean I(@NotNull String str) {
        f0.p(str, "s");
        if (!StringsKt__StringsKt.V2(str, ":", false, 2, (Object) null)) {
            return false;
        }
        return ((String) StringsKt__StringsKt.T4(str, new String[]{":"}, false, 0, 6, (Object) null).get(0)).length() == 4;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.apps.data.lan.ip.lanip.model.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.apps.data.lan.ip.lanip.model.k} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void I0(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "s"
            kotlin.jvm.internal.f0.p(r3, r0)
            boolean r0 = r2.h0()
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r2.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.lan.ip.lanip.model.k r1 = r0.j()
        L_0x001e:
            if (r1 != 0) goto L_0x0021
            goto L_0x0037
        L_0x0021:
            r1.o(r3)
            goto L_0x0037
        L_0x0025:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r2.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0031
            com.tplink.apps.data.lan.ip.lanip.model.h r1 = r0.o()
        L_0x0031:
            if (r1 != 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            r1.t(r3)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.I0(java.lang.String):void");
    }

    public final void J0(boolean z10) {
        c f10 = this.f32256d.f();
        h o10 = f10 != null ? f10.o() : null;
        if (o10 != null) {
            o10.u(Boolean.valueOf(z10));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.tplink.apps.data.lan.ip.lanip.model.h} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: com.tplink.apps.data.lan.ip.lanip.model.k} */
    /* JADX WARNING: type inference failed for: r1v0 */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: type inference failed for: r1v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void K0(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.f0.p(r3, r0)
            boolean r0 = r2.h0()
            r1 = 0
            if (r0 == 0) goto L_0x0025
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r2.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.lan.ip.lanip.model.j r0 = r0.r()
            if (r0 == 0) goto L_0x001e
            com.tplink.apps.data.lan.ip.lanip.model.k r1 = r0.j()
        L_0x001e:
            if (r1 != 0) goto L_0x0021
            goto L_0x0037
        L_0x0021:
            r1.q(r3)
            goto L_0x0037
        L_0x0025:
            com.tplink.apps.data.lan.ip.lanip.model.e r0 = r2.f32256d
            com.tplink.apps.data.lan.ip.lanip.model.c r0 = r0.f()
            if (r0 == 0) goto L_0x0031
            com.tplink.apps.data.lan.ip.lanip.model.h r1 = r0.o()
        L_0x0031:
            if (r1 != 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            r1.w(r3)
        L_0x0037:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.lan.ip.lanip.viewmodel.LanIpViewModel.K0(java.lang.String):void");
    }

    public final void L0() {
        this.f32269q = true;
        this.f32270r = true;
    }

    public final void M0() {
        this.f32271s = true;
        this.f32272t = true;
        this.f32273u = true;
        this.f32274v = true;
        this.f32275w = true;
        this.f32276x = true;
    }

    @NotNull
    public final e N() {
        return this.f32256d;
    }

    public final void N0(@NotNull e eVar) {
        f0.p(eVar, "<set-?>");
        this.f32256d = eVar;
    }

    @Nullable
    public final String O() {
        return this.f32265m;
    }

    public final void O0(@Nullable String str) {
        this.f32265m = str;
    }

    public final boolean P() {
        return this.f32275w;
    }

    public final void P0(boolean z10) {
        this.f32275w = z10;
    }

    public final void Q0(boolean z10) {
        e K;
        com.tplink.apps.data.lan.ip.lanip.model.a m10;
        String g10;
        com.tplink.apps.data.lan.ip.lanip.model.a m11;
        String h10;
        c f10 = this.f32256d.f();
        if (f10 != null ? f0.g(f10.n(), Boolean.FALSE) : false) {
            K = new e(this.f32256d.e(), new c(Boolean.FALSE, (String) null, (h) null, (com.tplink.apps.data.lan.ip.lanip.model.a) null, (String) null, (String) null, (Integer) null, (Boolean) null, (j) null));
        } else {
            c f11 = this.f32256d.f();
            String str = null;
            if (f0.g(f11 != null ? f11.l() : null, "dhcpv6")) {
                c f12 = this.f32256d.f();
                com.tplink.apps.data.lan.ip.lanip.model.a m12 = f12 != null ? f12.m() : null;
                if (m12 != null) {
                    c f13 = this.f32256d.f();
                    m12.k((f13 == null || (m11 = f13.m()) == null || (h10 = m11.h()) == null) ? null : R(h10));
                }
                c f14 = this.f32256d.f();
                com.tplink.apps.data.lan.ip.lanip.model.a m13 = f14 != null ? f14.m() : null;
                if (m13 != null) {
                    c f15 = this.f32256d.f();
                    if (!(f15 == null || (m10 = f15.m()) == null || (g10 = m10.g()) == null)) {
                        str = R(g10);
                    }
                    m13.j(str);
                }
                K = J();
            } else {
                K = K();
            }
        }
        n0(K, z10);
    }

    @NotNull
    public final String R(@NotNull String str) {
        f0.p(str, "s");
        int i10 = -1;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (str.charAt(length) == ':') {
                    i10 = length;
                    break;
                } else if (i11 < 0) {
                    break;
                } else {
                    length = i11;
                }
            }
        }
        String substring = str.substring(i10 + 1, str.length());
        f0.o(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final void R0(boolean z10) {
        this.f32269q = z10;
    }

    @NotNull
    public final androidx.lifecycle.f0<com.tplink.apps.extensions.livedata.a<Boolean>> S() {
        return (androidx.lifecycle.f0) this.f32258f.getValue();
    }

    public final void S0(boolean z10) {
        this.f32276x = z10;
    }

    @NotNull
    public final androidx.lifecycle.f0<com.tplink.apps.extensions.livedata.a<Integer>> T() {
        return (androidx.lifecycle.f0) this.f32259g.getValue();
    }

    public final void T0(boolean z10) {
        this.f32273u = z10;
    }

    @Nullable
    public final e U() {
        return this.f32255c.x();
    }

    public final void U0(boolean z10) {
        this.f32270r = z10;
    }

    public final boolean V() {
        return this.f32269q;
    }

    public final void V0(boolean z10) {
        this.f32271s = z10;
    }

    public final boolean W() {
        return this.f32276x;
    }

    public final void W0(@Nullable String str) {
        this.f32264l = str;
    }

    public final boolean X() {
        return this.f32273u;
    }

    public final void X0(boolean z10) {
        this.f32274v = z10;
    }

    @NotNull
    public final LiveData<Boolean> Y() {
        return this.f32262j;
    }

    public final void Y0(@Nullable Integer num) {
        this.f32263k = num;
    }

    @NotNull
    public final androidx.lifecycle.f0<Boolean> Z() {
        return (androidx.lifecycle.f0) this.f32260h.getValue();
    }

    public final void Z0(boolean z10) {
        this.f32272t = z10;
    }

    public final boolean a0() {
        return this.f32270r;
    }

    public final boolean b0() {
        return this.f32271s;
    }

    @Nullable
    public final String c0() {
        return this.f32264l;
    }

    public final boolean d0() {
        return this.f32274v;
    }

    @Nullable
    public final Integer e0() {
        return this.f32263k;
    }

    public final boolean f0() {
        return this.f32272t;
    }

    public final boolean g0() {
        return this.f32255c.d();
    }

    public final boolean h0() {
        c f10 = this.f32256d.f();
        Boolean bool = null;
        if ((f10 != null ? f10.t() : null) == null) {
            c f11 = this.f32256d.f();
            if (f11 != null) {
                bool = f11.p();
            }
            if (bool != null) {
                return true;
            }
        }
        return false;
    }

    public final boolean i0() {
        return this.f32255c.i();
    }

    @NotNull
    public final androidx.lifecycle.f0<Boolean> j0() {
        return (androidx.lifecycle.f0) this.f32257e.getValue();
    }

    public final void p() {
        if (h0()) {
            r();
        } else {
            q();
        }
    }

    public final boolean s() {
        return w() || y();
    }

    public final boolean t(@NotNull String str) {
        f0.p(str, "s");
        return this.f32266n.matcher(str).matches();
    }

    public final void t0(@NotNull String str) {
        f0.p(str, "type");
        c f10 = this.f32256d.f();
        if (f10 != null) {
            f10.u(str);
        }
    }

    public final boolean u(@NotNull String str, @NotNull String str2) {
        f0.p(str, "starting");
        f0.p(str2, "ending");
        return Integer.parseInt(str, b.a(16)) <= Integer.parseInt(str2, b.a(16));
    }

    public final void u0(@NotNull String str) {
        f0.p(str, "s");
        c f10 = this.f32256d.f();
        com.tplink.apps.data.lan.ip.lanip.model.a m10 = f10 != null ? f10.m() : null;
        if (m10 != null) {
            m10.j(str);
        }
    }

    public final boolean v() {
        return this.f32269q && this.f32270r && this.f32271s && this.f32272t && this.f32273u && this.f32274v && this.f32275w && this.f32276x;
    }

    public final void v0(boolean z10) {
        c f10 = this.f32256d.f();
        if (f10 != null) {
            f10.w(Boolean.valueOf(z10));
        }
    }

    public final boolean w() {
        b e10;
        b e11;
        b e12;
        b e13;
        b e14 = this.f32256d.e();
        String str = null;
        if (e14 != null ? f0.g(e14.t(), Boolean.TRUE) : false) {
            b e15 = this.f32256d.e();
            String o10 = e15 != null ? e15.o() : null;
            e x10 = this.f32255c.x();
            if (f0.g(o10, (x10 == null || (e13 = x10.e()) == null) ? null : e13.o())) {
                b e16 = this.f32256d.e();
                String v10 = e16 != null ? e16.v() : null;
                e x11 = this.f32255c.x();
                if (!(x11 == null || (e12 = x11.e()) == null)) {
                    str = e12.v();
                }
                if (f0.g(v10, str) && !x()) {
                    return false;
                }
            }
        } else {
            b e17 = this.f32256d.e();
            String o11 = e17 != null ? e17.o() : null;
            e x12 = this.f32255c.x();
            if (f0.g(o11, (x12 == null || (e11 = x12.e()) == null) ? null : e11.o())) {
                b e18 = this.f32256d.e();
                String v11 = e18 != null ? e18.v() : null;
                e x13 = this.f32255c.x();
                if (!(x13 == null || (e10 = x13.e()) == null)) {
                    str = e10.v();
                }
                if (f0.g(v11, str)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void w0(@NotNull String str) {
        f0.p(str, "s");
        b e10 = this.f32256d.e();
        if (e10 != null) {
            e10.y(str);
        }
    }

    public final void x0(int i10) {
        c f10 = this.f32256d.f();
        com.tplink.apps.data.lan.ip.lanip.model.a m10 = f10 != null ? f10.m() : null;
        if (m10 != null) {
            m10.i(Integer.valueOf(i10));
        }
    }

    public final void y0(int i10) {
        c f10 = this.f32256d.f();
        h o10 = f10 != null ? f10.o() : null;
        if (o10 != null) {
            o10.q(Integer.valueOf(i10));
        }
    }

    public final void z0(boolean z10) {
        c f10 = this.f32256d.f();
        h o10 = f10 != null ? f10.o() : null;
        if (o10 != null) {
            o10.r(Boolean.valueOf(z10));
        }
    }
}
