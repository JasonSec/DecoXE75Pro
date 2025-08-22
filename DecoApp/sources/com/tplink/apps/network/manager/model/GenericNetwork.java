package com.tplink.apps.network.manager.model;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.cloud.basic.model.device.TCGenericDevice;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.tpm5.component.quicksetup.view.common.c;
import gm.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 .2\u00020\u0001:\u0001KB\u001f\u0012\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010R¢\u0006\u0004\bm\u0010nJ\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0007\u001a\u00020\u0002J\u0006\u0010\b\u001a\u00020\u0002J\b\u0010\t\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\n\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002J\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0002J\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0016\u001a\u00020\u0002J\u0006\u0010\u0017\u001a\u00020\u0002J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u0018J\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u001c\u001a\u00020\u0002J\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dJ\u0006\u0010 \u001a\u00020\u001fJ\u0006\u0010!\u001a\u00020\u0018J\u000e\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0004J\u0014\u0010&\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$J\u000e\u0010'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u0004J\u0014\u0010(\u001a\u00020\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00040$J\u0012\u0010*\u001a\u0004\u0018\u00010\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0002J\u0012\u0010,\u001a\u0004\u0018\u00010\u00042\b\u0010+\u001a\u0004\u0018\u00010\u0002J\b\u0010-\u001a\u0004\u0018\u00010\u0004J\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020$J\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00020$J\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00020$J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u000201J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040$J\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00040$J\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00040$J\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00040$J\u0006\u00107\u001a\u00020\rJ\u0010\u00109\u001a\u00020\u001f2\b\u00108\u001a\u0004\u0018\u00010\u0000J\u0010\u0010;\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u0000J\u0010\u0010<\u001a\u00020\r2\b\u0010:\u001a\u0004\u0018\u00010\u0000J\u0010\u0010>\u001a\u00020\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u0002J\u0018\u0010@\u001a\u00020\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u00022\u0006\u0010?\u001a\u00020\u0018J\u0018\u0010A\u001a\u00020\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u00022\u0006\u0010?\u001a\u00020\u0018J\u0018\u0010C\u001a\u00020\u001f2\b\u0010=\u001a\u0004\u0018\u00010\u00022\u0006\u0010B\u001a\u00020\u0018J\u0016\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00180$2\b\u0010=\u001a\u0004\u0018\u00010\u0002J\u0012\u0010F\u001a\u0004\u0018\u00010E2\b\u0010=\u001a\u0004\u0018\u00010\u0002J\u0006\u0010G\u001a\u00020\u001fJ\u0010\u0010J\u001a\u00020\u001f2\b\u0010I\u001a\u0004\u0018\u00010HR$\u0010Q\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010Y\u001a\u0004\u0018\u00010R8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR0\u0010^\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040Zj\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004`[8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010_R\"\u0010d\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\n\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010g\u001a\u00020\u00188\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\be\u0010\n\u001a\u0004\be\u0010a\"\u0004\bf\u0010cR\"\u0010l\u001a\u00020\u001f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010@\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006o"}, d2 = {"Lcom/tplink/apps/network/manager/model/GenericNetwork;", "", "", "mac", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "m", "J", "K", "G", "H", "I", "L", "networkName", "Lkotlin/d1;", "i0", "u", "w", "E", "B", "s", "t", "C", "A", "y", "", "z", "x", "q", "D", "Lcom/tplink/apps/network/cloud/basic/model/device/a;", "r", "", "V", "k", "device", "e", "", "devices", "d", "e0", "d0", "deviceId", "g", "deviceIdMD5", "l", "n", "h", "i", "v", "", "R", "j", "F", "M", "N", "l0", "deviceNetwork", "W", "that", "b0", "c0", "component", "Y", "version", "Z", "a0", "lockFlag", "X", "P", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "O", "T", "Lcom/tplink/cloud/context/TCAccountBean;", "accountInfo", "U", "a", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "p", "()Lcom/tplink/apps/network/manager/model/GenericDevice;", "h0", "(Lcom/tplink/apps/network/manager/model/GenericDevice;)V", "masterDevice", "Lcom/tplink/apps/network/manager/model/f;", "b", "Lcom/tplink/apps/network/manager/model/f;", "Q", "()Lcom/tplink/apps/network/manager/model/f;", "j0", "(Lcom/tplink/apps/network/manager/model/f;)V", "tmpComponent", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "c", "Ljava/util/LinkedHashMap;", "deviceMap", "Ljava/lang/String;", "o", "()I", "g0", "(I)V", "lastConnectedTMPDeviceCount", "f", "f0", "connectedTMPDeviceCount", "S", "()Z", "k0", "(Z)V", "useTMPNegotiationResultFirst", "<init>", "(Lcom/tplink/apps/network/manager/model/GenericDevice;Lcom/tplink/apps/network/manager/model/f;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class GenericNetwork {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final a f44387h = new a((u) null);
    @NotNull
    @Deprecated

    /* renamed from: i  reason: collision with root package name */
    private static final Comparator<GenericDevice> f44388i = new c();
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private GenericDevice f44389a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private f f44390b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final LinkedHashMap<String, GenericDevice> f44391c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private String f44392d;

    /* renamed from: e  reason: collision with root package name */
    private int f44393e;

    /* renamed from: f  reason: collision with root package name */
    private int f44394f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f44395g;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\bR*\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00048\u0002X\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/tplink/apps/network/manager/model/GenericNetwork$a;", "", "Ljava/util/Comparator;", "Lcom/tplink/apps/network/manager/model/GenericDevice;", "Lkotlin/Comparator;", "COMPARATOR_MASTER_AND_DEVICE_ID", "Ljava/util/Comparator;", "getCOMPARATOR_MASTER_AND_DEVICE_ID$annotations", "()V", "<init>", "manager_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        private static /* synthetic */ void a() {
        }
    }

    public GenericNetwork() {
        this((GenericDevice) null, (f) null, 3, (u) null);
    }

    public GenericNetwork(@Nullable GenericDevice genericDevice, @Nullable f fVar) {
        this.f44389a = genericDevice;
        this.f44390b = fVar;
        this.f44391c = new LinkedHashMap<>();
        this.f44392d = "";
        this.f44393e = -1;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GenericNetwork(GenericDevice genericDevice, f fVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : genericDevice, (i10 & 2) != 0 ? null : fVar);
    }

    /* access modifiers changed from: private */
    public static final int c(GenericDevice genericDevice, GenericDevice genericDevice2) {
        f0.p(genericDevice, "o1");
        f0.p(genericDevice2, "o2");
        if (genericDevice.isMasterDevice() && !genericDevice2.isMasterDevice()) {
            return -1;
        }
        boolean z10 = true;
        if (genericDevice2.isMasterDevice() && genericDevice.isMasterDevice()) {
            return 1;
        }
        TDPGenericDevice tdpDevice = genericDevice.getTdpDevice();
        TDPGenericDevice tdpDevice2 = genericDevice2.getTdpDevice();
        if (tdpDevice != null && tdpDevice.isMaster() && (tdpDevice2 == null || !tdpDevice2.isMaster())) {
            return -1;
        }
        if (tdpDevice2 != null && tdpDevice2.isMaster() && (tdpDevice == null || !tdpDevice.isMaster())) {
            return 1;
        }
        if (genericDevice.getDeviceId().length() == 0) {
            if (genericDevice2.getDeviceId().length() == 0) {
                return 0;
            }
        }
        if (genericDevice.getDeviceId().length() == 0) {
            return 1;
        }
        if (genericDevice2.getDeviceId().length() != 0) {
            z10 = false;
        }
        if (z10) {
            return -1;
        }
        return genericDevice.getDeviceId().compareTo(genericDevice2.getDeviceId());
    }

    private final GenericDevice m(String str) {
        String k22;
        if (str == null || str.length() == 0) {
            return null;
        }
        synchronized (this.f44391c) {
            for (Map.Entry<String, GenericDevice> value : this.f44391c.entrySet()) {
                GenericDevice genericDevice = (GenericDevice) value.getValue();
                String k23 = u.k2(u.k2(str, ":", "", false, 4, (Object) null), "-", "", false, 4, (Object) null);
                String deviceMac = genericDevice.getDeviceMac();
                if (u.K1(k23, (deviceMac == null || (k22 = u.k2(deviceMac, ":", "", false, 4, (Object) null)) == null) ? null : u.k2(k22, "-", "", false, 4, (Object) null), true)) {
                    return genericDevice;
                }
            }
            d1 d1Var = d1.f92397a;
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static final int m0(p pVar, Object obj, Object obj2) {
        f0.p(pVar, "$tmp0");
        return ((Number) pVar.invoke(obj, obj2)).intValue();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getDeviceMac();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String A() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.GenericDevice r0 = r1.f44389a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getDeviceMac()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericNetwork.A():java.lang.String");
    }

    @Nullable
    public final String B() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceModel();
        }
        return null;
    }

    @Nullable
    public final String C() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getOemId();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getDeviceParentId();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String D() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.GenericDevice r0 = r1.f44389a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getDeviceParentId()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericNetwork.D():java.lang.String");
    }

    @Nullable
    public final String E() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceType();
        }
        return null;
    }

    @NotNull
    public final List<GenericDevice> F() {
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : j()) {
            if (!next.isAgentDevice()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @NotNull
    public final String G() {
        String str;
        String groupId;
        f fVar = this.f44390b;
        String str2 = "";
        if (fVar == null || (str = fVar.d()) == null) {
            str = str2;
        }
        GenericDevice genericDevice = this.f44389a;
        if (!(genericDevice == null || (groupId = genericDevice.getGroupId()) == null)) {
            str2 = groupId;
        }
        boolean z10 = true;
        if (this.f44395g) {
            if (str.length() != 0) {
                z10 = false;
            }
            if (!z10) {
                return str;
            }
        } else {
            if (str2.length() != 0) {
                z10 = false;
            }
            if (z10) {
                return str;
            }
        }
        return str2;
    }

    @Nullable
    public final String H() {
        GenericDevice genericDevice = this.f44389a;
        String groupIdMD5 = genericDevice != null ? genericDevice.getGroupIdMD5() : null;
        boolean z10 = false;
        if (!(groupIdMD5 == null || groupIdMD5.length() == 0)) {
            return groupIdMD5;
        }
        String G = G();
        if (G.length() > 0) {
            z10 = true;
        }
        return z10 ? xd.a.r(G) : "";
    }

    @NotNull
    public final String I() {
        String str;
        String groupKey;
        f fVar = this.f44390b;
        String str2 = "";
        if (fVar == null || (str = fVar.f()) == null) {
            str = str2;
        }
        GenericDevice genericDevice = this.f44389a;
        if (!(genericDevice == null || (groupKey = genericDevice.getGroupKey()) == null)) {
            str2 = groupKey;
        }
        boolean z10 = true;
        if (this.f44395g) {
            if (str.length() != 0) {
                z10 = false;
            }
            if (!z10) {
                return str;
            }
        } else {
            if (str2.length() != 0) {
                z10 = false;
            }
            if (z10) {
                return str;
            }
        }
        return str2;
    }

    @Nullable
    public final String J() {
        String str = G() + u();
        return str.length() == 0 ? str : xd.a.r(str);
    }

    @NotNull
    public final String K() {
        return w() + H();
    }

    @NotNull
    public final String L() {
        String str;
        String groupName;
        String str2 = this.f44392d;
        boolean z10 = false;
        if (!(str2 == null || str2.length() == 0)) {
            String str3 = this.f44392d;
            f0.m(str3);
            return str3;
        }
        f fVar = this.f44390b;
        String str4 = "";
        if (fVar == null || (str = fVar.g()) == null) {
            str = str4;
        }
        GenericDevice genericDevice = this.f44389a;
        if (!(genericDevice == null || (groupName = genericDevice.getGroupName()) == null)) {
            str4 = groupName;
        }
        if (this.f44395g) {
            if (str.length() == 0) {
                z10 = true;
            }
            if (!z10) {
                return str;
            }
        } else {
            if (str4.length() == 0) {
                z10 = true;
            }
            if (z10) {
                return str;
            }
        }
        return str4;
    }

    @NotNull
    public final List<GenericDevice> M() {
        List<GenericDevice> j10 = j();
        Collections.sort(j10, f44388i);
        return j10;
    }

    @NotNull
    public final List<GenericDevice> N() {
        List<GenericDevice> F = F();
        Collections.sort(F, f44388i);
        return F;
    }

    @Nullable
    public final NegotiationComponent O(@Nullable String str) {
        f fVar;
        if (!this.f44395g || (fVar = this.f44390b) == null) {
            GenericDevice genericDevice = this.f44389a;
            if (genericDevice != null) {
                return genericDevice.getTargetComponent(str);
            }
            return null;
        }
        f0.m(fVar);
        return fVar.h(str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r1 = r1.getVerCodeList();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.List<java.lang.Integer> P(@org.jetbrains.annotations.Nullable java.lang.String r1) {
        /*
            r0 = this;
            com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent r1 = r0.O(r1)
            if (r1 == 0) goto L_0x000c
            java.util.List r1 = r1.getVerCodeList()
            if (r1 != 0) goto L_0x0011
        L_0x000c:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L_0x0011:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericNetwork.P(java.lang.String):java.util.List");
    }

    @Nullable
    public final f Q() {
        return this.f44390b;
    }

    @NotNull
    public final List<String> R() {
        String deviceMac;
        String k22;
        ArrayList arrayList = new ArrayList();
        for (GenericDevice next : j()) {
            if (!((!next.isMasterDevice() && !next.isAgentDevice()) || (deviceMac = next.getDeviceMac()) == null || (k22 = u.k2(deviceMac, "-", "", false, 4, (Object) null)) == null)) {
                arrayList.add(k22);
            }
        }
        return arrayList;
    }

    public final boolean S() {
        return this.f44395g;
    }

    public final boolean T() {
        f fVar;
        if (!this.f44395g || (fVar = this.f44390b) == null) {
            GenericDevice genericDevice = this.f44389a;
            if (genericDevice != null) {
                return genericDevice.isComponentEmpty();
            }
            return false;
        }
        f0.m(fVar);
        return fVar.i();
    }

    public final boolean U(@Nullable TCAccountBean tCAccountBean) {
        GenericDevice genericDevice;
        TDPGenericDevice tdpDevice;
        GenericDevice genericDevice2 = this.f44389a;
        String deviceLocalIp = genericDevice2 != null ? genericDevice2.getDeviceLocalIp() : null;
        if ((deviceLocalIp == null || deviceLocalIp.length() == 0) || (genericDevice = this.f44389a) == null || (tdpDevice = genericDevice.getTdpDevice()) == null) {
            return false;
        }
        return tdpDevice.isLocalAccessEnable(tCAccountBean);
    }

    public final boolean V() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.isOwner();
        }
        return true;
    }

    public final boolean W(@Nullable GenericNetwork genericNetwork) {
        if (genericNetwork == this) {
            return true;
        }
        return genericNetwork != null && u() != null && u.K1(u(), genericNetwork.u(), true) && u.K1(G(), genericNetwork.G(), true);
    }

    public final boolean X(@Nullable String str, int i10) {
        NegotiationComponent O = O(str);
        if (O != null) {
            return O.isComponentLock(i10);
        }
        return true;
    }

    public final boolean Y(@Nullable String str) {
        f fVar;
        if (str == null) {
            return false;
        }
        if (!this.f44395g || (fVar = this.f44390b) == null) {
            GenericDevice genericDevice = this.f44389a;
            if (genericDevice == null) {
                return false;
            }
            f0.m(genericDevice);
            return genericDevice.isTargetComponentSupport(str);
        }
        f0.m(fVar);
        return fVar.j(str);
    }

    public final boolean Z(@Nullable String str, int i10) {
        return P(str).contains(Integer.valueOf(i10));
    }

    public final boolean a0(@Nullable String str, int i10) {
        boolean z10;
        Iterable<Number> P = P(str);
        if ((P instanceof Collection) && ((Collection) P).isEmpty()) {
            return false;
        }
        for (Number intValue : P) {
            if (intValue.intValue() >= i10) {
                z10 = true;
                continue;
            } else {
                z10 = false;
                continue;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public final void b0(@Nullable GenericNetwork genericNetwork) {
        GenericDevice g10;
        if (genericNetwork != null && f0.g(w(), genericNetwork.w())) {
            f fVar = genericNetwork.f44390b;
            if (fVar != null) {
                this.f44390b = fVar;
            }
            String str = genericNetwork.f44392d;
            if (str != null) {
                this.f44392d = str;
            }
            this.f44395g = genericNetwork.f44395g;
            for (GenericDevice next : genericNetwork.j()) {
                if (!(next.getTmpDevice() == null || ((g10 = g(next.getDeviceId())) == null && (g10 = m(next.getDeviceMac())) == null))) {
                    g10.merge(next);
                }
            }
        }
    }

    public final void c0(@Nullable GenericNetwork genericNetwork) {
        if (genericNetwork != null) {
            for (GenericDevice next : genericNetwork.j()) {
                GenericDevice l10 = l(next.getDeviceIdMd5());
                if (l10 == null) {
                    l10 = m(next.getDeviceMac());
                }
                if (l10 == null) {
                    e(next);
                } else {
                    if (next.hasCloudData()) {
                        l10.setCloudDevice(next.getCloudDevice());
                    }
                    if (next.hasTdpData()) {
                        l10.setTdpDevice(next.getTdpDevice());
                    }
                }
            }
        }
    }

    public final void d(@NotNull List<GenericDevice> list) {
        f0.p(list, "devices");
        synchronized (this.f44391c) {
            for (GenericDevice next : list) {
                this.f44391c.put(next.getDeviceIdMd5(), next);
            }
            d1 d1Var = d1.f92397a;
        }
    }

    public final void d0(@NotNull List<GenericDevice> list) {
        f0.p(list, "devices");
        synchronized (this.f44391c) {
            for (GenericDevice deviceIdMd5 : list) {
                this.f44391c.remove(deviceIdMd5.getDeviceIdMd5());
            }
            d1 d1Var = d1.f92397a;
        }
    }

    public final void e(@NotNull GenericDevice genericDevice) {
        f0.p(genericDevice, c.N);
        synchronized (this.f44391c) {
            this.f44391c.put(genericDevice.getDeviceIdMd5(), genericDevice);
            d1 d1Var = d1.f92397a;
        }
    }

    public final void e0(@NotNull GenericDevice genericDevice) {
        f0.p(genericDevice, c.N);
        synchronized (this.f44391c) {
            GenericDevice remove = this.f44391c.remove(genericDevice.getDeviceIdMd5());
        }
    }

    public final int f() {
        return this.f44394f;
    }

    public final void f0(int i10) {
        this.f44394f = i10;
    }

    @Nullable
    public final GenericDevice g(@Nullable String str) {
        GenericDevice genericDevice;
        if (str == null || str.length() == 0) {
            return null;
        }
        synchronized (this.f44391c) {
            genericDevice = this.f44391c.get(xd.a.r(str));
        }
        return genericDevice;
    }

    public final void g0(int i10) {
        this.f44393e = i10;
    }

    @NotNull
    public final List<String> h() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f44391c) {
            for (Map.Entry next : this.f44391c.entrySet()) {
                f0.o(next, "deviceMap.entries");
                arrayList.add(((GenericDevice) next.getValue()).getDeviceId());
            }
            d1 d1Var = d1.f92397a;
        }
        return arrayList;
    }

    public final void h0(@Nullable GenericDevice genericDevice) {
        this.f44389a = genericDevice;
    }

    @NotNull
    public final List<String> i() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f44391c) {
            for (Map.Entry next : this.f44391c.entrySet()) {
                f0.o(next, "deviceMap.entries");
                GenericDevice genericDevice = (GenericDevice) next.getValue();
                if (genericDevice.hasCloudData()) {
                    arrayList.add(genericDevice.getDeviceId());
                }
            }
            d1 d1Var = d1.f92397a;
        }
        return arrayList;
    }

    public final void i0(@Nullable String str) {
        this.f44392d = str;
    }

    @NotNull
    public final List<GenericDevice> j() {
        ArrayList arrayList;
        synchronized (this.f44391c) {
            arrayList = new ArrayList(this.f44391c.values());
        }
        return arrayList;
    }

    public final void j0(@Nullable f fVar) {
        this.f44390b = fVar;
    }

    public final int k() {
        int size;
        synchronized (this.f44391c) {
            size = this.f44391c.size();
        }
        return size;
    }

    public final void k0(boolean z10) {
        this.f44395g = z10;
    }

    @Nullable
    public final GenericDevice l(@Nullable String str) {
        GenericDevice genericDevice;
        if (str == null || str.length() == 0) {
            return null;
        }
        synchronized (this.f44391c) {
            genericDevice = this.f44391c.get(str);
        }
        return genericDevice;
    }

    public final void l0() {
        synchronized (this.f44391c) {
            ArrayList arrayList = new ArrayList(this.f44391c.entrySet());
            y.n0(arrayList, new b(GenericNetwork$sortDeviceList$1$1.f44396a));
            this.f44391c.clear();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                f0.o(entry, "list");
                this.f44391c.put((String) entry.getKey(), (GenericDevice) entry.getValue());
            }
            d1 d1Var = d1.f92397a;
        }
    }

    @Nullable
    public final GenericDevice n() {
        synchronized (this.f44391c) {
            for (Map.Entry next : this.f44391c.entrySet()) {
                f0.o(next, "deviceMap.entries");
                GenericDevice genericDevice = (GenericDevice) next.getValue();
                if (genericDevice.isMasterDevice()) {
                    return genericDevice;
                }
            }
            d1 d1Var = d1.f92397a;
            return null;
        }
    }

    public final int o() {
        return this.f44393e;
    }

    @Nullable
    public final GenericDevice p() {
        return this.f44389a;
    }

    @Nullable
    public final String q() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getAppServerUrl();
        }
        return null;
    }

    @Nullable
    public final com.tplink.apps.network.cloud.basic.model.device.a r() {
        TCGenericDevice cloudDevice;
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice == null || (cloudDevice = genericDevice.getCloudDevice()) == null) {
            return null;
        }
        return cloudDevice.getFeatureInfo();
    }

    @Nullable
    public final String s() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getFirmwareVersion();
        }
        return null;
    }

    @Nullable
    public final String t() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getHardwareVersion();
        }
        return null;
    }

    @Nullable
    public final String u() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceId();
        }
        return null;
    }

    @NotNull
    public final List<String> v() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f44391c) {
            for (Map.Entry next : this.f44391c.entrySet()) {
                f0.o(next, "deviceMap.entries");
                GenericDevice genericDevice = (GenericDevice) next.getValue();
                if (genericDevice.hasCloudData() && genericDevice.isMasterDevice()) {
                    arrayList.add(genericDevice.getDeviceId());
                }
            }
            d1 d1Var = d1.f92397a;
        }
        return arrayList;
    }

    @Nullable
    public final String w() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceIdMd5();
        }
        return null;
    }

    public final int x() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceLocalBannerType();
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getDeviceLocalIp();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String y() {
        /*
            r1 = this;
            com.tplink.apps.network.manager.model.GenericDevice r0 = r1.f44389a
            if (r0 == 0) goto L_0x000a
            java.lang.String r0 = r0.getDeviceLocalIp()
            if (r0 != 0) goto L_0x000c
        L_0x000a:
            java.lang.String r0 = ""
        L_0x000c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.manager.model.GenericNetwork.y():java.lang.String");
    }

    public final int z() {
        GenericDevice genericDevice = this.f44389a;
        if (genericDevice != null) {
            return genericDevice.getDeviceLocalPort();
        }
        return 22;
    }
}
