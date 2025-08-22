package com.tplink.apps.network.manager.context;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleMediatorLiveEvent;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.model.TmpGenericDevice;
import com.tplink.apps.network.tdp.bean.LocalTransMetadata;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.apps.network.tmp.v;
import com.tplink.cloud.context.TCAccountBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010[\u001a\u00020\n\u0012\u0006\u0010U\u001a\u00020\f\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\bo\u0010pJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0013\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\t\u001a\u00020\bH\u0016J\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000e\u001a\u00020\u0002J\u0006\u0010\u000f\u001a\u00020\u0002J\u0006\u0010\u0010\u001a\u00020\u0002J\u0006\u0010\u0011\u001a\u00020\u0002J\u0006\u0010\u0012\u001a\u00020\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0015\u001a\u00020\u0014J\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0017J\u0006\u0010\u001b\u001a\u00020\u0002J\b\u0010\u001c\u001a\u0004\u0018\u00010\u0002J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002J\b\u0010\u001e\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u001f\u001a\u00020\u0002J\u0006\u0010 \u001a\u00020\u0002J\u0006\u0010!\u001a\u00020\bJ\u0006\u0010\"\u001a\u00020\bJ\b\u0010#\u001a\u0004\u0018\u00010\u0002J\u0006\u0010$\u001a\u00020\u0002J\u0006\u0010%\u001a\u00020\u0006J\u0006\u0010&\u001a\u00020\u0006J\u0006\u0010'\u001a\u00020\u0006J\u0006\u0010(\u001a\u00020\u0006J\u0006\u0010)\u001a\u00020\u0006J\b\u0010*\u001a\u00020\u0006H\u0016J\b\u0010+\u001a\u00020\u0006H\u0016J\b\u0010,\u001a\u00020\u0006H\u0016J\b\u0010-\u001a\u00020\u0006H\u0016J\b\u0010.\u001a\u00020\u0006H\u0016J\b\u0010/\u001a\u00020\u0006H\u0016J\b\u00100\u001a\u00020\u0006H\u0016J\b\u00101\u001a\u00020\u0006H\u0016J\b\u00102\u001a\u00020\u0006H\u0016J\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f03J\f\u00106\u001a\b\u0012\u0004\u0012\u00020503J\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000603J\u000e\u0010:\u001a\u0002092\u0006\u00108\u001a\u000205J\u0017\u0010<\u001a\u0002092\b\u0010;\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b<\u0010=J\b\u0010>\u001a\u000209H\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010?\u001a\u00020\u0014H\u0016J\u0012\u0010B\u001a\u0002092\b\u0010A\u001a\u0004\u0018\u00010\u0002H\u0016J)\u0010F\u001a\u0002092\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0\u00162\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bF\u0010GJ\u0012\u0010I\u001a\u0002092\b\u0010H\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010J\u001a\u000209H\u0016J\b\u0010K\u001a\u00020\u0006H\u0016J\u0018\u0010N\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\bH\u0014J\u0018\u0010O\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00022\u0006\u0010M\u001a\u00020\bH\u0014J\u0010\u0010P\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u0002H\u0014J\u0018\u0010S\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\bH\u0014J\b\u0010T\u001a\u00020\u0006H&J$\u0010X\u001a\u0002092\u0006\u0010U\u001a\u00020\f2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020C0VH$R\u0016\u0010[\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010U\u001a\u00020\f8\u0006@\u0006X\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010`\u001a\u0004\u0018\u00010\u00028\u0004X\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u0004\u0018\u00010\u00028\u0004X\u0004¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010?\u001a\u00020\u00148\u0004@\u0004X\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\f0e8\u0004X\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002050i8\u0004X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010jR\u001c\u0010n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060l8\u0004X\u0004¢\u0006\u0006\n\u0004\b7\u0010m¨\u0006q"}, d2 = {"Lcom/tplink/apps/network/manager/context/a;", "Lcom/tplink/apps/network/tmp/v;", "", "getClientId", "", "other", "", "equals", "", "hashCode", "Lmb/d;", "g", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "u", "z", "B", "C", "x", "y", "D", "Lcom/tplink/apps/network/manager/context/NetworkManageMode;", "A", "", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "i", "E", "j", "r", "l", "m", "s", "q", "o", "p", "n", "k", "t", "P", "G", "O", "N", "J", "L", "Y", "S", "R", "Q", "Z", "T", "M", "I", "Landroidx/lifecycle/LiveData;", "w", "Lcom/tplink/apps/network/manager/context/NetworkConnectionResult;", "v", "h", "connectionResult", "Lkotlin/d1;", "j0", "ignore", "F", "(Ljava/lang/Boolean;)V", "c0", "manageMode", "d0", "ssid", "f0", "Lcom/tplink/apps/network/manager/model/TmpGenericDevice;", "tmpDeviceList", "cloudError", "h0", "(Ljava/util/List;Ljava/lang/Boolean;)V", "deviceId", "a0", "b0", "H", "componentId", "version", "X", "W", "V", "component", "lockFlag", "U", "K", "network", "", "tmpDeviceMap", "e0", "a", "Lmb/d;", "accountContext", "b", "Lcom/tplink/apps/network/manager/model/GenericNetwork;", "c", "Ljava/lang/String;", "masterDeviceIdMd5", "d", "groupIdMd5", "e", "Lcom/tplink/apps/network/manager/context/NetworkManageMode;", "Landroidx/lifecycle/d0;", "f", "Landroidx/lifecycle/d0;", "networkData", "Lcom/tplink/apps/extensions/livedata/SingleMediatorLiveEvent;", "Lcom/tplink/apps/extensions/livedata/SingleMediatorLiveEvent;", "networkConnectEvent", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "Lcom/tplink/apps/extensions/livedata/SingleLiveEvent;", "autoConnectIgnoreEvent", "<init>", "(Lmb/d;Lcom/tplink/apps/network/manager/model/GenericNetwork;Ljava/lang/String;Ljava/lang/String;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public abstract class a implements v {
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public d f44350a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public GenericNetwork f44351b;
    @Nullable
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    protected final String f44352c;
    @Nullable
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    protected final String f44353d;
    @NotNull
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    protected NetworkManageMode f44354e;
    @NotNull
    @JvmField

    /* renamed from: f  reason: collision with root package name */
    protected final d0<GenericNetwork> f44355f;
    @NotNull
    @JvmField

    /* renamed from: g  reason: collision with root package name */
    protected final SingleMediatorLiveEvent<NetworkConnectionResult> f44356g;
    @NotNull
    @JvmField

    /* renamed from: h  reason: collision with root package name */
    protected final SingleLiveEvent<Boolean> f44357h;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a(@NotNull d dVar, @NotNull GenericNetwork genericNetwork) {
        this(dVar, genericNetwork, (String) null, (String) null, 12, (u) null);
        f0.p(dVar, "accountContext");
        f0.p(genericNetwork, "network");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public a(@NotNull d dVar, @NotNull GenericNetwork genericNetwork, @Nullable String str) {
        this(dVar, genericNetwork, str, (String) null, 8, (u) null);
        f0.p(dVar, "accountContext");
        f0.p(genericNetwork, "network");
    }

    @JvmOverloads
    public a(@NotNull d dVar, @NotNull GenericNetwork genericNetwork, @Nullable String str, @Nullable String str2) {
        f0.p(dVar, "accountContext");
        f0.p(genericNetwork, "network");
        this.f44350a = dVar;
        this.f44351b = genericNetwork;
        this.f44352c = str;
        this.f44353d = str2;
        this.f44354e = NetworkManageMode.NONE;
        this.f44355f = new d0<>();
        this.f44356g = new SingleMediatorLiveEvent<>();
        this.f44357h = new SingleLiveEvent<>();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(d dVar, GenericNetwork genericNetwork, String str, String str2, int i10, u uVar) {
        this(dVar, genericNetwork, (i10 & 4) != 0 ? genericNetwork.w() : str, (i10 & 8) != 0 ? genericNetwork.H() : str2);
    }

    public static /* synthetic */ void i0(a aVar, List list, Boolean bool, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bool = null;
            }
            aVar.h0(list, bool);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateNetwork");
    }

    @NotNull
    public final NetworkManageMode A() {
        return this.f44354e;
    }

    @NotNull
    public final String B() {
        String u10 = this.f44351b.u();
        return u10 == null ? "" : u10;
    }

    @NotNull
    public final String C() {
        String w10 = this.f44351b.w();
        if (w10 != null) {
            return w10;
        }
        String str = this.f44352c;
        return str == null ? "" : str;
    }

    @Nullable
    public final String D() {
        TCAccountBean d10 = this.f44350a.d();
        String cloudUserName = d10 != null ? d10.getCloudUserName() : null;
        if (cloudUserName == null || cloudUserName.length() == 0) {
            return "";
        }
        Locale locale = Locale.getDefault();
        f0.o(locale, "getDefault()");
        String lowerCase = cloudUserName.toLowerCase(locale);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return xd.a.r(lowerCase);
    }

    @NotNull
    public final List<GenericDevice> E() {
        return this.f44351b.M();
    }

    public final void F(@Nullable Boolean bool) {
        this.f44357h.n(bool);
    }

    public final boolean G() {
        return A() == NetworkManageMode.CLOUD;
    }

    public boolean H() {
        return this.f44351b.T();
    }

    public boolean I() {
        return f0.g(AppCloudNetworkService.k(), this.f44350a);
    }

    public final boolean J() {
        int o10 = this.f44351b.o();
        int f10 = this.f44351b.f();
        this.f44351b.g0(f10);
        return o10 != f10;
    }

    public abstract boolean K();

    public boolean L() {
        GenericDevice p10 = this.f44351b.p();
        TDPGenericDevice tDPGenericDevice = null;
        String deviceLocalIp = p10 != null ? p10.getDeviceLocalIp() : null;
        boolean z10 = false;
        if (deviceLocalIp == null || deviceLocalIp.length() == 0) {
            return false;
        }
        GenericDevice p11 = this.f44351b.p();
        if (p11 != null) {
            tDPGenericDevice = p11.getTdpDevice();
        }
        if (tDPGenericDevice != null && tDPGenericDevice.isFactoryDefault()) {
            z10 = true;
        }
        if (z10) {
            return true;
        }
        return this.f44351b.U(this.f44350a.d());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = (r0 = r0.getTdpDevice()).getTrans();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean M() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r0.getTrans()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isUsernameMd5()
            r2 = 1
            if (r0 != r2) goto L_0x001d
            r1 = r2
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.context.a.M():boolean");
    }

    public final boolean N() {
        return A() == NetworkManageMode.LOCAL_ONLY;
    }

    public final boolean O() {
        return A() == NetworkManageMode.LOCAL_PREFER;
    }

    public final boolean P() {
        return this.f44351b.V();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = (r0 = r0.getTdpDevice()).getTrans();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Q() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r0.getTrans()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isNocSupport()
            r2 = 1
            if (r0 != r2) goto L_0x001d
            r1 = r2
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.context.a.Q():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = (r0 = r0.getTdpDevice()).getTrans();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean R() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r0.getTrans()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isSpake2pPasscodeDefault()
            r2 = 1
            if (r0 != r2) goto L_0x001d
            r1 = r2
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.context.a.R():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = (r0 = r0.getTdpDevice()).getTrans();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean S() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r0.getTrans()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isSpake2pSupport()
            r2 = 1
            if (r0 != r2) goto L_0x001d
            r1 = r2
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.context.a.S():boolean");
    }

    public boolean T() {
        GenericDevice p10 = this.f44351b.p();
        TDPGenericDevice tDPGenericDevice = null;
        String deviceLocalIp = p10 != null ? p10.getDeviceLocalIp() : null;
        if (deviceLocalIp == null || deviceLocalIp.length() == 0) {
            return false;
        }
        GenericDevice p11 = this.f44351b.p();
        if (p11 != null) {
            tDPGenericDevice = p11.getTdpDevice();
        }
        if (tDPGenericDevice != null && tDPGenericDevice.isFactoryDefault()) {
            if (tDPGenericDevice.getTrans() == null) {
                return true;
            }
            LocalTransMetadata trans = tDPGenericDevice.getTrans();
            if (trans != null && !trans.isSpake2pSupport()) {
                LocalTransMetadata trans2 = tDPGenericDevice.getTrans();
                if (trans2 != null && !trans2.isNocSupport()) {
                    return true;
                }
            }
        } else if (tDPGenericDevice != null && tDPGenericDevice.isSsh2AccessEnable(this.f44350a.d())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean U(@NotNull String str, int i10) {
        f0.p(str, "component");
        return this.f44351b.X(str, i10);
    }

    /* access modifiers changed from: protected */
    public boolean V(@NotNull String str) {
        f0.p(str, "componentId");
        return this.f44351b.Y(str);
    }

    /* access modifiers changed from: protected */
    public boolean W(@NotNull String str, int i10) {
        f0.p(str, "componentId");
        return this.f44351b.Z(str, i10);
    }

    /* access modifiers changed from: protected */
    public boolean X(@NotNull String str, int i10) {
        f0.p(str, "componentId");
        return this.f44351b.a0(str, i10);
    }

    public boolean Y() {
        GenericDevice p10 = this.f44351b.p();
        TDPGenericDevice tDPGenericDevice = null;
        String deviceLocalIp = p10 != null ? p10.getDeviceLocalIp() : null;
        if (deviceLocalIp == null || deviceLocalIp.length() == 0) {
            return false;
        }
        GenericDevice p11 = this.f44351b.p();
        if (p11 != null) {
            tDPGenericDevice = p11.getTdpDevice();
        }
        if (tDPGenericDevice != null && tDPGenericDevice.isFactoryDefault()) {
            LocalTransMetadata trans = tDPGenericDevice.getTrans();
            if (trans != null && trans.isSpake2pSupport()) {
                return true;
            }
            LocalTransMetadata trans2 = tDPGenericDevice.getTrans();
            if (trans2 != null && trans2.isNocSupport()) {
                return true;
            }
        } else if (tDPGenericDevice != null && tDPGenericDevice.isTlsAccessEnable(this.f44350a.d())) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000f, code lost:
        r0 = (r0 = r0.getTdpDevice()).getTrans();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Z() {
        /*
            r3 = this;
            com.tplink.apps.network.manager.model.GenericNetwork r0 = r3.f44351b
            com.tplink.apps.network.manager.model.GenericDevice r0 = r0.p()
            r1 = 0
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.TDPGenericDevice r0 = r0.getTdpDevice()
            if (r0 == 0) goto L_0x001d
            com.tplink.apps.network.tdp.bean.LocalTransMetadata r0 = r0.getTrans()
            if (r0 == 0) goto L_0x001d
            boolean r0 = r0.isTlsCertSupport()
            r2 = 1
            if (r0 != r2) goto L_0x001d
            r1 = r2
        L_0x001d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.context.a.Z():boolean");
    }

    public void a0(@Nullable String str) {
        GenericDevice genericDevice;
        Iterator<GenericDevice> it2 = this.f44351b.j().iterator();
        while (true) {
            if (!it2.hasNext()) {
                genericDevice = null;
                break;
            }
            genericDevice = it2.next();
            if (f0.g(str, genericDevice.getDeviceId())) {
                break;
            }
        }
        if (genericDevice != null) {
            this.f44351b.e0(genericDevice);
            this.f44355f.n(this.f44351b);
        }
    }

    public void b0() {
        this.f44351b.g0(-1);
    }

    public void c0() {
        this.f44355f.n(this.f44351b);
    }

    public void d0(@NotNull NetworkManageMode networkManageMode) {
        f0.p(networkManageMode, "manageMode");
        this.f44354e = networkManageMode;
        this.f44355f.n(this.f44351b);
    }

    /* access modifiers changed from: protected */
    public abstract void e0(@NotNull GenericNetwork genericNetwork, @NotNull Map<String, ? extends TmpGenericDevice> map);

    public boolean equals(@Nullable Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        a aVar = (a) obj;
        return f0.g(y(), aVar.y()) && f0.g(C(), aVar.C()) && f0.g(this.f44350a, aVar.f44350a);
    }

    public void f0(@Nullable String str) {
        this.f44351b.i0(str);
        this.f44355f.n(this.f44351b);
    }

    @NotNull
    public final d g() {
        return this.f44350a;
    }

    @JvmOverloads
    public final void g0(@NotNull List<? extends TmpGenericDevice> list) {
        f0.p(list, "tmpDeviceList");
        i0(this, list, (Boolean) null, 2, (Object) null);
    }

    @NotNull
    public String getClientId() {
        return C();
    }

    @NotNull
    public final LiveData<Boolean> h() {
        return this.f44357h;
    }

    @JvmOverloads
    public void h0(@NotNull List<? extends TmpGenericDevice> list, @Nullable Boolean bool) {
        NetworkManageMode networkManageMode;
        f0.p(list, "tmpDeviceList");
        if (bool != null) {
            if (bool.booleanValue()) {
                if (this.f44354e == NetworkManageMode.LOCAL_PREFER) {
                    networkManageMode = NetworkManageMode.LOCAL_ONLY;
                }
            } else if (this.f44354e == NetworkManageMode.LOCAL_ONLY) {
                networkManageMode = NetworkManageMode.LOCAL_PREFER;
            }
            this.f44354e = networkManageMode;
        }
        ArrayList arrayList = new ArrayList(list);
        HashMap hashMap = new HashMap();
        Iterator it2 = arrayList.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            TmpGenericDevice tmpGenericDevice = (TmpGenericDevice) it2.next();
            if (tmpGenericDevice.getDeviceIdMd5().length() > 0) {
                String deviceIdMd5 = tmpGenericDevice.getDeviceIdMd5();
                f0.o(tmpGenericDevice, "tmpDevice");
                hashMap.put(deviceIdMd5, tmpGenericDevice);
            }
            if (tmpGenericDevice.isGroupConnected() || tmpGenericDevice.isInetAvailable()) {
                i10++;
            }
        }
        this.f44351b.f0(i10);
        e0(this.f44351b, hashMap);
        this.f44355f.n(this.f44351b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{y(), C(), this.f44350a});
    }

    @NotNull
    public final List<GenericDevice> i() {
        return this.f44351b.j();
    }

    @Nullable
    public final GenericDevice j() {
        return this.f44351b.p();
    }

    public final void j0(@NotNull NetworkConnectionResult networkConnectionResult) {
        f0.p(networkConnectionResult, "connectionResult");
        this.f44356g.n(networkConnectionResult);
    }

    @Nullable
    public final String k() {
        return this.f44351b.q();
    }

    @Nullable
    public final String l() {
        return this.f44351b.s();
    }

    @Nullable
    public final String m() {
        return this.f44351b.t();
    }

    public final int n() {
        return this.f44351b.x();
    }

    @NotNull
    public final String o() {
        return this.f44351b.y();
    }

    public final int p() {
        return this.f44351b.z();
    }

    @NotNull
    public final String q() {
        return this.f44351b.A();
    }

    @NotNull
    public final String r() {
        String B = this.f44351b.B();
        return B == null ? "" : B;
    }

    @Nullable
    public final String s() {
        return this.f44351b.C();
    }

    @NotNull
    public final String t() {
        return this.f44351b.D();
    }

    @NotNull
    public final GenericNetwork u() {
        return this.f44351b;
    }

    @NotNull
    public final LiveData<NetworkConnectionResult> v() {
        return this.f44356g;
    }

    @NotNull
    public final LiveData<GenericNetwork> w() {
        return this.f44355f;
    }

    @NotNull
    public final String x() {
        return this.f44351b.G();
    }

    @NotNull
    public final String y() {
        String H = this.f44351b.H();
        if (H != null) {
            return H;
        }
        String str = this.f44353d;
        return str == null ? "" : str;
    }

    @NotNull
    public final String z() {
        String J = this.f44351b.J();
        return J == null ? "" : J;
    }
}
