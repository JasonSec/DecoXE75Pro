package com.tplink.apps.feature.nat.portforwarding.viewmodel;

import android.content.Context;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.nat.portforwarding.model.AddressType;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol;
import com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType;
import com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo;
import com.tplink.apps.data.nat.portforwarding.model.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.nat.c;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import gm.l;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.text.Regex;
import kotlin.text.d;
import org.bouncycastle.i18n.e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import vd.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0004\u0001\u0001B\u001d\b\u0007\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\u0006\u0010<\u001a\u000209¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0019\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0005J\u0010\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0005J\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0014J\u0006\u0010\u001d\u001a\u00020\tJ\u001a\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u001ej\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001`\u001fJ\u000e\u0010!\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\"\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u0010J\u000e\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\tJ\u000e\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0005JW\u00101\u001a\u00020\u00102\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b1\u00102J&\u00103\u001a\u00020\u00072\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u0005J\u000e\u00105\u001a\u00020\u00052\u0006\u0010.\u001a\u000204JW\u00106\u001a\u00020\u00072\b\u0010*\u001a\u0004\u0018\u00010\u00052\b\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010,\u001a\u0004\u0018\u00010\u00052\b\u0010-\u001a\u0004\u0018\u00010\u00052\b\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b6\u00107J\u0006\u00108\u001a\u00020\u0007R\u0014\u0010<\u001a\u0002098\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u001f\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u001f\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070=8\u0006¢\u0006\f\n\u0004\bC\u0010?\u001a\u0004\bD\u0010AR$\u0010L\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR$\u0010P\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010G\u001a\u0004\bN\u0010I\"\u0004\bO\u0010KR\"\u0010T\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bQ\u0010G\u001a\u0004\bR\u0010I\"\u0004\bS\u0010KR\"\u0010X\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bU\u0010G\u001a\u0004\bV\u0010I\"\u0004\bW\u0010KR3\u0010`\u001a\u001e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u0005`[8\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R3\u0010c\u001a\u001e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u00050Yj\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\u0005`[8\u0006¢\u0006\f\n\u0004\ba\u0010]\u001a\u0004\bb\u0010_R3\u0010f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u0002040Yj\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u000204`[8\u0006¢\u0006\f\n\u0004\bd\u0010]\u001a\u0004\be\u0010_R#\u0010l\u001a\u000e\u0012\u0004\u0012\u00020Z\u0012\u0004\u0012\u00020\t0g8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010s\u001a\u00020Z8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010rR\"\u0010y\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bt\u0010\u001d\u001a\u0004\bu\u0010v\"\u0004\bw\u0010xR$\u0010|\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010G\u001a\u0004\bz\u0010I\"\u0004\b{\u0010KR%\u0010\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b}\u0010G\u001a\u0004\b~\u0010I\"\u0004\b\u0010KR(\u0010\u0001\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010G\u001a\u0005\b\u0001\u0010I\"\u0005\b\u0001\u0010KR&\u0010\u0001\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0015\n\u0005\b\u0001\u0010G\u001a\u0005\b\u0001\u0010I\"\u0005\b\u0001\u0010KR)\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u000e¢\u0006\u0017\n\u0005\b)\u0010\u0001\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel;", "Lcom/tplink/apps/architecture/BaseSavedStateViewModel;", "Lkotlin/d1;", "a0", "J", "", "portText", "", "f0", "", "errorCode", "G", "(Ljava/lang/Integer;)Ljava/lang/String;", "Landroid/content/Context;", "context", "b0", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "portForwardingBean", "p", "text", "", "Lc8/a;", "N", "ipv4", "v", "type", "u", "Lcom/tplink/apps/data/nat/portforwarding/model/a;", "B", "Z", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "A", "g0", "d0", "targetBean", "i0", "ip", "e0", "P", "internalIp", "t", "serviceName", "externalPort", "addressIp", "internalPort", "protocol", "portForwardingId", "enable", "D", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "y", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "R", "w", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Z", "h0", "La6/a;", "c", "La6/a;", "portForwardingRepository", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "d", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "Q", "()Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "portForwardingUpdateEvent", "e", "C", "clientListGetEvent", "f", "Ljava/lang/String;", "L", "()Ljava/lang/String;", "r0", "(Ljava/lang/String;)V", "lastIp", "g", "M", "s0", "lastMac", "h", "X", "v0", "startIP", "i", "F", "o0", "endIP", "Ljava/util/LinkedHashMap;", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "Lkotlin/collections/LinkedHashMap;", "j", "Ljava/util/LinkedHashMap;", "W", "()Ljava/util/LinkedHashMap;", "serviceTypeMap", "k", "V", "serviceProtocolTypeMap", "l", "S", "protocolTypeMap", "Ljava/util/EnumMap;", "m", "Ljava/util/EnumMap;", "U", "()Ljava/util/EnumMap;", "serviceMap", "n", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "T", "()Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "u0", "(Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;)V", "selectServiceType", "o", "c0", "()Z", "n0", "(Z)V", "isClient", "I", "q0", "internalMac", "q", "H", "p0", "externalIp", "r", "Y", "w0", "subnet", "s", "z", "m0", "addressType", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "O", "()Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "t0", "(Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;)V", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroidx/lifecycle/m0;La6/a;)V", "a", "ResultCode", "nat_release"}, k = 1, mv = {1, 7, 1})
@HiltViewModel
public final class PortForwardingEditViewModel extends BaseSavedStateViewModel {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f32859u = new a((u) null);

    /* renamed from: v  reason: collision with root package name */
    private static final int f32860v = 1;

    /* renamed from: w  reason: collision with root package name */
    private static final int f32861w = 65535;

    /* renamed from: x  reason: collision with root package name */
    public static final int f32862x = 32;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final a6.a f32863c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f32864d = new SingleLiveEvent<>();
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f32865e = new SingleLiveEvent<>();
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private String f32866f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private String f32867g;
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private String f32868h = "";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private String f32869i = "";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final LinkedHashMap<EnumPortForwardingServiceType, String> f32870j = new LinkedHashMap<>();
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final LinkedHashMap<EnumPortForwardingServiceType, String> f32871k = new LinkedHashMap<>();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final LinkedHashMap<String, EnumPortForwardingProtocol> f32872l = new LinkedHashMap<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final EnumMap<EnumPortForwardingServiceType, Integer> f32873m = new EnumMap<>(EnumPortForwardingServiceType.class);
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private EnumPortForwardingServiceType f32874n = EnumPortForwardingServiceType.CUSTOM;

    /* renamed from: o  reason: collision with root package name */
    private boolean f32875o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private String f32876p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private String f32877q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private String f32878r;
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private String f32879s = "ip_address";
    @Nullable

    /* renamed from: t  reason: collision with root package name */
    private PortForwardingInfo f32880t;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel$ResultCode;", "", "errorCode", "", "(Ljava/lang/String;II)V", "getErrorCode", "()I", "SUCCESS", "COMMON_FAILED", "DUPLICATE_PORT", "MAX_PORT_LIMIT", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ResultCode {
        SUCCESS(0),
        COMMON_FAILED(-1),
        DUPLICATE_PORT(-2),
        MAX_PORT_LIMIT(-3);
        
        private final int errorCode;

        private ResultCode(int i10) {
            this.errorCode = i10;
        }

        public final int getErrorCode() {
            return this.errorCode;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/viewmodel/PortForwardingEditViewModel$a;", "", "", "SERVICE_NAME_MAX_LENGTH", "I", "VALID_PORT_END_ID", "VALID_PORT_START_ID", "<init>", "()V", "nat_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @Inject
    public PortForwardingEditViewModel(@NotNull m0 m0Var, @NotNull a6.a aVar) {
        super(m0Var);
        f0.p(m0Var, "stateHandle");
        f0.p(aVar, "portForwardingRepository");
        this.f32863c = aVar;
        a0();
        J();
    }

    public static /* synthetic */ PortForwardingInfo E(PortForwardingEditViewModel portForwardingEditViewModel, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i10, Object obj) {
        return portForwardingEditViewModel.D(str, str2, str3, str4, str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : bool);
    }

    /* access modifiers changed from: private */
    public final String G(Integer num) {
        return (num != null && num.intValue() == -2) ? "duplicate" : (num != null && num.intValue() == -3) ? "maximize" : "failed";
    }

    private final void J() {
        this.f32863c.b().subscribe(new d(new PortForwardingEditViewModel$getLanIpInfo$1(this)));
    }

    /* access modifiers changed from: private */
    public static final void K(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final void a0() {
        this.f32873m.put(EnumPortForwardingServiceType.DNS, 53);
        this.f32873m.put(EnumPortForwardingServiceType.FTP, 21);
        this.f32873m.put(EnumPortForwardingServiceType.GOPHER, 70);
        this.f32873m.put(EnumPortForwardingServiceType.HTTP, 80);
        this.f32873m.put(EnumPortForwardingServiceType.NNTP, 119);
        this.f32873m.put(EnumPortForwardingServiceType.POP3, 110);
        this.f32873m.put(EnumPortForwardingServiceType.SMTP, 25);
        this.f32873m.put(EnumPortForwardingServiceType.SOCK, 1080);
        this.f32873m.put(EnumPortForwardingServiceType.TELNET, 23);
    }

    private final boolean f0(String str) {
        return !new Regex("^[1-9]+[0-9]*").matches(str);
    }

    /* access modifiers changed from: private */
    public static final void j0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void k0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void q(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void r(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void s(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    public static /* synthetic */ boolean x(PortForwardingEditViewModel portForwardingEditViewModel, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i10, Object obj) {
        return portForwardingEditViewModel.w(str, str2, str3, str4, str5, (i10 & 32) != 0 ? null : str6, (i10 & 64) != 0 ? null : bool);
    }

    @Nullable
    public final ArrayList<String> A() {
        c f10 = this.f32863c.k().f();
        if (f10 != null) {
            return f10.j();
        }
        return null;
    }

    @NotNull
    public final List<com.tplink.apps.data.nat.portforwarding.model.a> B() {
        return this.f32863c.a();
    }

    @NotNull
    public final SingleLiveEvent<Boolean> C() {
        return this.f32865e;
    }

    @NotNull
    public final PortForwardingInfo D(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool) {
        String str7 = str6;
        PortForwardingInfo portForwardingInfo = new PortForwardingInfo(Boolean.TRUE, (String) null, (String) null, (EnumPortForwardingServiceType) null, (String) null, (String) null, (String) null, (String) null, (EnumPortForwardingProtocol) null, v.g.f6263r, (u) null);
        portForwardingInfo.setCurrentAddressType(this.f32879s);
        portForwardingInfo.setServiceType(this.f32874n);
        portForwardingInfo.setServiceName(str);
        portForwardingInfo.setExternalPort(str2);
        portForwardingInfo.setAddressIp(str3);
        portForwardingInfo.setInternalPort(str4);
        EnumPortForwardingProtocol enumPortForwardingProtocol = this.f32872l.get(str5);
        if (enumPortForwardingProtocol == null) {
            enumPortForwardingProtocol = EnumPortForwardingProtocol.TCP;
        }
        portForwardingInfo.setProtocol(enumPortForwardingProtocol);
        if (str7 != null) {
            portForwardingInfo.setPortForwardingId(str7);
        }
        if (bool != null) {
            portForwardingInfo.setEnable(Boolean.valueOf(bool.booleanValue()));
        }
        return portForwardingInfo;
    }

    @NotNull
    public final String F() {
        return this.f32869i;
    }

    @Nullable
    public final String H() {
        return this.f32877q;
    }

    @Nullable
    public final String I() {
        return this.f32876p;
    }

    @Nullable
    public final String L() {
        return this.f32866f;
    }

    @Nullable
    public final String M() {
        return this.f32867g;
    }

    @NotNull
    public final List<c8.a> N(@NotNull String str) {
        f0.p(str, e.f16351i);
        ArrayList arrayList = new ArrayList();
        for (com.tplink.apps.data.nat.portforwarding.model.a next : this.f32863c.a()) {
            arrayList.add(new c8.a(next, f0.g(u.k2(next.i(), ":", "-", false, 4, (Object) null), str)));
        }
        return arrayList;
    }

    @Nullable
    public final PortForwardingInfo O() {
        return this.f32880t;
    }

    public final int P() {
        Integer h10;
        c f10 = this.f32863c.k().f();
        if (f10 == null || (h10 = f10.h()) == null) {
            return 16;
        }
        return h10.intValue();
    }

    @NotNull
    public final SingleLiveEvent<Integer> Q() {
        return this.f32864d;
    }

    @NotNull
    public final String R(@NotNull EnumPortForwardingProtocol enumPortForwardingProtocol) {
        f0.p(enumPortForwardingProtocol, "protocol");
        Set<String> keySet = this.f32872l.keySet();
        f0.o(keySet, "protocolTypeMap.keys");
        for (String str : keySet) {
            if (this.f32872l.get(str) == enumPortForwardingProtocol) {
                f0.o(str, "it");
                return str;
            }
        }
        String obj = enumPortForwardingProtocol.toString();
        Locale locale = Locale.ROOT;
        f0.o(locale, Logger.ROOT_LOGGER_NAME);
        String upperCase = obj.toUpperCase(locale);
        f0.o(upperCase, "this as java.lang.String).toUpperCase(locale)");
        return upperCase;
    }

    @NotNull
    public final LinkedHashMap<String, EnumPortForwardingProtocol> S() {
        return this.f32872l;
    }

    @NotNull
    public final EnumPortForwardingServiceType T() {
        return this.f32874n;
    }

    @NotNull
    public final EnumMap<EnumPortForwardingServiceType, Integer> U() {
        return this.f32873m;
    }

    @NotNull
    public final LinkedHashMap<EnumPortForwardingServiceType, String> V() {
        return this.f32871k;
    }

    @NotNull
    public final LinkedHashMap<EnumPortForwardingServiceType, String> W() {
        return this.f32870j;
    }

    @NotNull
    public final String X() {
        return this.f32868h;
    }

    @Nullable
    public final String Y() {
        return this.f32878r;
    }

    public final int Z() {
        return this.f32863c.d() ? c.e.mp_wl_port_forwarding : c.e.mp_wl_port_forwarding_virtual_server;
    }

    public final void b0(@NotNull Context context) {
        f0.p(context, "context");
        if (this.f32870j.isEmpty()) {
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType = EnumPortForwardingServiceType.DNS;
            String string = context.getString(c.e.mp_wl_port_forwarding_service_type_dns);
            f0.o(string, "context.getString(R.stri…warding_service_type_dns)");
            linkedHashMap.put(enumPortForwardingServiceType, string);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap2 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType2 = EnumPortForwardingServiceType.FTP;
            String string2 = context.getString(c.e.mp_wl_port_forwarding_service_type_ftp);
            f0.o(string2, "context.getString(R.stri…warding_service_type_ftp)");
            linkedHashMap2.put(enumPortForwardingServiceType2, string2);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap3 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType3 = EnumPortForwardingServiceType.GOPHER;
            String string3 = context.getString(c.e.mp_wl_port_forwarding_service_type_gopher);
            f0.o(string3, "context.getString(R.stri…ding_service_type_gopher)");
            linkedHashMap3.put(enumPortForwardingServiceType3, string3);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap4 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType4 = EnumPortForwardingServiceType.HTTP;
            String string4 = context.getString(c.e.mp_wl_port_forwarding_service_type_http);
            f0.o(string4, "context.getString(R.stri…arding_service_type_http)");
            linkedHashMap4.put(enumPortForwardingServiceType4, string4);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap5 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType5 = EnumPortForwardingServiceType.NNTP;
            String string5 = context.getString(c.e.mp_wl_port_forwarding_service_type_nntp);
            f0.o(string5, "context.getString(R.stri…arding_service_type_nntp)");
            linkedHashMap5.put(enumPortForwardingServiceType5, string5);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap6 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType6 = EnumPortForwardingServiceType.POP3;
            String string6 = context.getString(c.e.mp_wl_port_forwarding_service_type_pop);
            f0.o(string6, "context.getString(R.stri…warding_service_type_pop)");
            linkedHashMap6.put(enumPortForwardingServiceType6, string6);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap7 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType7 = EnumPortForwardingServiceType.SMTP;
            String string7 = context.getString(c.e.mp_wl_port_forwarding_service_type_smtp);
            f0.o(string7, "context.getString(R.stri…arding_service_type_smtp)");
            linkedHashMap7.put(enumPortForwardingServiceType7, string7);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap8 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType8 = EnumPortForwardingServiceType.SOCK;
            String string8 = context.getString(c.e.mp_wl_port_forwarding_service_type_sock);
            f0.o(string8, "context.getString(R.stri…arding_service_type_sock)");
            linkedHashMap8.put(enumPortForwardingServiceType8, string8);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap9 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType9 = EnumPortForwardingServiceType.TELNET;
            String string9 = context.getString(c.e.mp_wl_port_forwarding_service_type_telnet);
            f0.o(string9, "context.getString(R.stri…ding_service_type_telnet)");
            linkedHashMap9.put(enumPortForwardingServiceType9, string9);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap10 = this.f32870j;
            EnumPortForwardingServiceType enumPortForwardingServiceType10 = EnumPortForwardingServiceType.CUSTOM;
            String string10 = context.getString(c.e.mp_wl_port_forwarding_custom);
            f0.o(string10, "context.getString(R.stri…l_port_forwarding_custom)");
            linkedHashMap10.put(enumPortForwardingServiceType10, string10);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap11 = this.f32871k;
            int i10 = c.e.mp_wl_port_forwarding_protocol_tcp_and_udp;
            String string11 = context.getString(i10);
            f0.o(string11, "context.getString(R.stri…ing_protocol_tcp_and_udp)");
            linkedHashMap11.put(enumPortForwardingServiceType, string11);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap12 = this.f32871k;
            int i11 = c.e.mp_wl_port_forwarding_protocol_tcp;
            String string12 = context.getString(i11);
            f0.o(string12, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap12.put(enumPortForwardingServiceType2, string12);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap13 = this.f32871k;
            String string13 = context.getString(i11);
            f0.o(string13, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap13.put(enumPortForwardingServiceType3, string13);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap14 = this.f32871k;
            String string14 = context.getString(i11);
            f0.o(string14, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap14.put(enumPortForwardingServiceType4, string14);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap15 = this.f32871k;
            String string15 = context.getString(i11);
            f0.o(string15, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap15.put(enumPortForwardingServiceType5, string15);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap16 = this.f32871k;
            String string16 = context.getString(i11);
            f0.o(string16, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap16.put(enumPortForwardingServiceType6, string16);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap17 = this.f32871k;
            String string17 = context.getString(i11);
            f0.o(string17, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap17.put(enumPortForwardingServiceType7, string17);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap18 = this.f32871k;
            String string18 = context.getString(i10);
            f0.o(string18, "context.getString(R.stri…ing_protocol_tcp_and_udp)");
            linkedHashMap18.put(enumPortForwardingServiceType8, string18);
            LinkedHashMap<EnumPortForwardingServiceType, String> linkedHashMap19 = this.f32871k;
            String string19 = context.getString(i11);
            f0.o(string19, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap19.put(enumPortForwardingServiceType9, string19);
            LinkedHashMap<String, EnumPortForwardingProtocol> linkedHashMap20 = this.f32872l;
            String string20 = context.getString(i10);
            f0.o(string20, "context.getString(R.stri…ing_protocol_tcp_and_udp)");
            linkedHashMap20.put(string20, EnumPortForwardingProtocol.ALL);
            LinkedHashMap<String, EnumPortForwardingProtocol> linkedHashMap21 = this.f32872l;
            String string21 = context.getString(i11);
            f0.o(string21, "context.getString(R.stri…_forwarding_protocol_tcp)");
            linkedHashMap21.put(string21, EnumPortForwardingProtocol.TCP);
            LinkedHashMap<String, EnumPortForwardingProtocol> linkedHashMap22 = this.f32872l;
            String string22 = context.getString(c.e.mp_wl_port_forwarding_protocol_udp);
            f0.o(string22, "context.getString(R.stri…_forwarding_protocol_udp)");
            linkedHashMap22.put(string22, EnumPortForwardingProtocol.UDP);
        }
    }

    public final boolean c0() {
        return this.f32875o;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000d, code lost:
        r3 = kotlin.text.t.X0(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean d0(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "portText"
            kotlin.jvm.internal.f0.p(r3, r0)
            boolean r0 = r2.f0(r3)
            r1 = 1
            if (r0 == 0) goto L_0x000d
            goto L_0x0024
        L_0x000d:
            java.lang.Integer r3 = kotlin.text.t.X0(r3)
            if (r3 == 0) goto L_0x0024
            int r0 = r3.intValue()
            if (r0 < r1) goto L_0x0024
            int r3 = r3.intValue()
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r3 <= r0) goto L_0x0023
            goto L_0x0024
        L_0x0023:
            r1 = 0
        L_0x0024:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel.d0(java.lang.String):boolean");
    }

    public final boolean e0(@NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        int a10 = b.a(str);
        return a10 >= b.a(this.f32868h) && a10 <= b.a(this.f32869i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bb A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g0(@org.jetbrains.annotations.NotNull java.lang.String r9) {
        /*
            r8 = this;
            java.lang.String r0 = "-"
            java.lang.String r1 = "portText"
            kotlin.jvm.internal.f0.p(r9, r1)
            r1 = 1
            r2 = 0
            r3 = 2
            r4 = 0
            boolean r5 = kotlin.text.StringsKt__StringsKt.V2(r9, r0, r4, r3, r2)     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String r6 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
            r7 = 65535(0xffff, float:9.1834E-41)
            if (r5 == 0) goto L_0x005d
            com.tplink.apps.data.nat.portforwarding.model.ExternalPortType$a r5 = com.tplink.apps.data.nat.portforwarding.model.ExternalPortType.Companion     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String r5 = r5.b()     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r5 = r8.u(r5)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r5 == 0) goto L_0x005d
            kotlin.text.Regex r2 = new kotlin.text.Regex     // Catch:{ NumberFormatException -> 0x00bc }
            r2.<init>((java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x00bc }
            java.util.List r9 = r2.split(r9, r3)     // Catch:{ NumberFormatException -> 0x00bc }
            java.util.Collection r9 = (java.util.Collection) r9     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.Object[] r9 = r9.toArray(r0)     // Catch:{ NumberFormatException -> 0x00bc }
            kotlin.jvm.internal.f0.n(r9, r6)     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String[] r9 = (java.lang.String[]) r9     // Catch:{ NumberFormatException -> 0x00bc }
            r0 = r9[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x00bc }
            r2 = r9[r1]     // Catch:{ NumberFormatException -> 0x00bc }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x00bc }
            r3 = r9[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r3 = r8.f0(r3)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r3 != 0) goto L_0x005c
            r9 = r9[r1]     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r9 = r8.f0(r9)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r9 != 0) goto L_0x005c
            if (r0 >= r2) goto L_0x005c
            if (r0 < r1) goto L_0x005c
            if (r0 > r7) goto L_0x005c
            if (r2 <= r7) goto L_0x00bb
        L_0x005c:
            return r1
        L_0x005d:
            java.lang.String r5 = ","
            boolean r2 = kotlin.text.StringsKt__StringsKt.V2(r9, r5, r4, r3, r2)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r2 == 0) goto L_0x00ac
            com.tplink.apps.data.nat.portforwarding.model.ExternalPortType$a r2 = com.tplink.apps.data.nat.portforwarding.model.ExternalPortType.Companion     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String r2 = r2.b()     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r2 = r8.u(r2)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r2 == 0) goto L_0x00ac
            kotlin.text.Regex r2 = new kotlin.text.Regex     // Catch:{ NumberFormatException -> 0x00bc }
            r2.<init>((java.lang.String) r0)     // Catch:{ NumberFormatException -> 0x00bc }
            java.util.List r9 = r2.split(r9, r3)     // Catch:{ NumberFormatException -> 0x00bc }
            java.util.Collection r9 = (java.util.Collection) r9     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String[] r0 = new java.lang.String[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.Object[] r9 = r9.toArray(r0)     // Catch:{ NumberFormatException -> 0x00bc }
            kotlin.jvm.internal.f0.n(r9, r6)     // Catch:{ NumberFormatException -> 0x00bc }
            java.lang.String[] r9 = (java.lang.String[]) r9     // Catch:{ NumberFormatException -> 0x00bc }
            r0 = r9[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ NumberFormatException -> 0x00bc }
            r2 = r9[r1]     // Catch:{ NumberFormatException -> 0x00bc }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ NumberFormatException -> 0x00bc }
            r3 = r9[r4]     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r3 = r8.f0(r3)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r3 != 0) goto L_0x00ab
            r9 = r9[r1]     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r9 = r8.f0(r9)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r9 != 0) goto L_0x00ab
            if (r0 < r1) goto L_0x00ab
            if (r0 > r7) goto L_0x00ab
            if (r2 < r1) goto L_0x00ab
            if (r2 <= r7) goto L_0x00bb
        L_0x00ab:
            return r1
        L_0x00ac:
            int r0 = java.lang.Integer.parseInt(r9)     // Catch:{ NumberFormatException -> 0x00bc }
            boolean r9 = r8.f0(r9)     // Catch:{ NumberFormatException -> 0x00bc }
            if (r9 != 0) goto L_0x00bc
            if (r0 < r1) goto L_0x00bc
            if (r0 <= r7) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            return r4
        L_0x00bc:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel.g0(java.lang.String):boolean");
    }

    public final boolean h0() {
        return this.f32863c.j();
    }

    public final void i0(@NotNull PortForwardingInfo portForwardingInfo) {
        f0.p(portForwardingInfo, "targetBean");
        this.f32863c.l(portForwardingInfo).doOnSubscribe(new a(new PortForwardingEditViewModel$modifyPortForwardingItem$1(this))).subscribe(new b(new PortForwardingEditViewModel$modifyPortForwardingItem$2(this, portForwardingInfo)), new c(new PortForwardingEditViewModel$modifyPortForwardingItem$3(this, portForwardingInfo)));
    }

    public final void m0(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f32879s = str;
    }

    public final void n0(boolean z10) {
        this.f32875o = z10;
    }

    public final void o0(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f32869i = str;
    }

    public final void p(@NotNull PortForwardingInfo portForwardingInfo) {
        f0.p(portForwardingInfo, "portForwardingBean");
        this.f32863c.g(portForwardingInfo).doOnSubscribe(new e(new PortForwardingEditViewModel$addPortForwardingItem$1(this))).subscribe(new f(new PortForwardingEditViewModel$addPortForwardingItem$2(this, portForwardingInfo)), new g(new PortForwardingEditViewModel$addPortForwardingItem$3(this, portForwardingInfo)));
    }

    public final void p0(@Nullable String str) {
        this.f32877q = str;
    }

    public final void q0(@Nullable String str) {
        this.f32876p = str;
    }

    public final void r0(@Nullable String str) {
        this.f32866f = str;
    }

    public final void s0(@Nullable String str) {
        this.f32867g = str;
    }

    public final boolean t(@NotNull String str) {
        f0.p(str, "internalIp");
        if (f0.g(this.f32879s, AddressType.IP_ADDRESS.getAddressType())) {
            return v(str);
        }
        if (f0.g(this.f32879s, AddressType.MAC_ADDRESS.getAddressType())) {
            return b.n(str);
        }
        return false;
    }

    public final void t0(@Nullable PortForwardingInfo portForwardingInfo) {
        this.f32880t = portForwardingInfo;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0014, code lost:
        r0 = r0.g();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean u(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.f0.p(r3, r0)
            a6.a r0 = r2.f32863c
            androidx.lifecycle.LiveData r0 = r0.k()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.data.nat.portforwarding.model.c r0 = (com.tplink.apps.data.nat.portforwarding.model.c) r0
            r1 = 0
            if (r0 == 0) goto L_0x0022
            java.util.ArrayList r0 = r0.g()
            if (r0 == 0) goto L_0x0022
            boolean r3 = r0.contains(r3)
            r0 = 1
            if (r3 != r0) goto L_0x0022
            r1 = r0
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.nat.portforwarding.viewmodel.PortForwardingEditViewModel.u(java.lang.String):boolean");
    }

    public final void u0(@NotNull EnumPortForwardingServiceType enumPortForwardingServiceType) {
        f0.p(enumPortForwardingServiceType, "<set-?>");
        this.f32874n = enumPortForwardingServiceType;
    }

    public final boolean v(@Nullable String str) {
        return b.j(str) && b.i(str);
    }

    public final void v0(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f32868h = str;
    }

    public final boolean w(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Boolean bool) {
        return !f0.g(D(str, str2, str3, str4, str5, str6, bool), this.f32880t);
    }

    public final void w0(@Nullable String str) {
        this.f32878r = str;
    }

    public final boolean y(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "serviceName");
        f0.p(str2, "externalPort");
        f0.p(str3, "internalPort");
        f0.p(str4, "internalIp");
        if (!(str.length() == 0)) {
            Charset charset = d.f92868b;
            byte[] bytes = str.getBytes(charset);
            f0.o(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length <= 32) {
                if (!(str2.length() == 0) && t(str4) && !TextUtils.isEmpty(str)) {
                    byte[] bytes2 = str.getBytes(charset);
                    f0.o(bytes2, "this as java.lang.String).getBytes(charset)");
                    if (bytes2.length <= 32 && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str2)) {
                        if ((str2.length() > 0) && g0(str2)) {
                            return false;
                        }
                        if ((str3.length() > 0) && d0(str3)) {
                            return false;
                        }
                        if (!f0.g(this.f32879s, AddressType.IP_ADDRESS.getAddressType()) || v(str4)) {
                            return !f0.g(this.f32879s, AddressType.MAC_ADDRESS.getAddressType()) || (b.o(str4) && b.n(str4));
                        }
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @NotNull
    public final String z() {
        return this.f32879s;
    }
}
