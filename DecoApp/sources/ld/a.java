package ld;

import com.tplink.apps.network.cloud.basic.model.device.NegotiationComponent;
import com.tplink.apps.network.manager.model.f;
import com.tplink.apps.network.manager.model.g;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.EcoModeStatusBean;
import com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean;
import com.tplink.tpm5.component.analysis.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\u0014\b\u0002\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020=0<\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010/\u001a\u00020\u0002\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u000100\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000105¢\u0006\u0004\b?\u0010@J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b \u0010\u001dR\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010-\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b.\u0010\u001dR\u0019\u00104\u001a\u0004\u0018\u0001008\u0006¢\u0006\f\n\u0004\b\u001c\u00101\u001a\u0004\b2\u00103R\u0019\u00109\u001a\u0004\u0018\u0001058\u0006¢\u0006\f\n\u0004\b%\u00106\u001a\u0004\b7\u00108¨\u0006A"}, d2 = {"Lld/a;", "Lcom/tplink/apps/network/manager/model/f;", "", "q", "w", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumWorkingStatus;", "d", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumWorkingStatus;", "x", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumWorkingStatus;", "workingStatus", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;", "e", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;", "t", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;", "operationMode", "", "f", "Z", "v", "()Z", "topologyLimit", "g", "l", "alertOperationModeSwitch", "h", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "deviceColor", "i", "r", "frontModem", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "j", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "n", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;", "easyMeshRole", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/EcoModeStatusBean;", "k", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/EcoModeStatusBean;", "p", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/EcoModeStatusBean;", "ecoModeStatus", "o", "ecoModeAdvancedStatus", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "s", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;", "ispExtra", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;", "Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;", "u", "()Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;", "region", "Lcom/tplink/apps/network/manager/model/g;", "negotiationGroup", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "componentMap", "<init>", "(Lcom/tplink/apps/network/manager/model/g;Ljava/util/Map;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumWorkingStatus;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumOperationMode;ZZLjava/lang/String;Ljava/lang/String;Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumEasyMeshRole;Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/EcoModeStatusBean;Ljava/lang/String;Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/ProviderExtraBean;Lcom/tplink/libtpnetwork/mesh/repository/bo/negotiation/AccountRegionBean;)V", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends f {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final EnumWorkingStatus f67196d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final EnumOperationMode f67197e;

    /* renamed from: f  reason: collision with root package name */
    private final boolean f67198f;

    /* renamed from: g  reason: collision with root package name */
    private final boolean f67199g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private final String f67200h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private final String f67201i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private final EnumEasyMeshRole f67202j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final EcoModeStatusBean f67203k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final String f67204l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final ProviderExtraBean f67205m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private final AccountRegionBean f67206n;

    public a() {
        this((g) null, (Map) null, (EnumWorkingStatus) null, (EnumOperationMode) null, false, false, (String) null, (String) null, (EnumEasyMeshRole) null, (EcoModeStatusBean) null, (String) null, (ProviderExtraBean) null, (AccountRegionBean) null, 8191, (u) null);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public a(@Nullable g gVar, @NotNull Map<String, NegotiationComponent> map, @NotNull EnumWorkingStatus enumWorkingStatus, @NotNull EnumOperationMode enumOperationMode, boolean z10, boolean z11, @Nullable String str, @Nullable String str2, @Nullable EnumEasyMeshRole enumEasyMeshRole, @Nullable EcoModeStatusBean ecoModeStatusBean, @NotNull String str3, @Nullable ProviderExtraBean providerExtraBean, @Nullable AccountRegionBean accountRegionBean) {
        super(gVar, map);
        f0.p(map, "componentMap");
        f0.p(enumWorkingStatus, "workingStatus");
        f0.p(enumOperationMode, a.c.f59355e0);
        f0.p(str3, "ecoModeAdvancedStatus");
        this.f67196d = enumWorkingStatus;
        this.f67197e = enumOperationMode;
        this.f67198f = z10;
        this.f67199g = z11;
        this.f67200h = str;
        this.f67201i = str2;
        this.f67202j = enumEasyMeshRole;
        this.f67203k = ecoModeStatusBean;
        this.f67204l = str3;
        this.f67205m = providerExtraBean;
        this.f67206n = accountRegionBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ a(com.tplink.apps.network.manager.model.g r15, java.util.Map r16, com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus r17, com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r18, boolean r19, boolean r20, java.lang.String r21, java.lang.String r22, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole r23, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.EcoModeStatusBean r24, java.lang.String r25, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean r26, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean r27, int r28, kotlin.jvm.internal.u r29) {
        /*
            r14 = this;
            r0 = r28
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r15
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0014
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            goto L_0x0016
        L_0x0014:
            r3 = r16
        L_0x0016:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x001d
            com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus r4 = com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus.WELL
            goto L_0x001f
        L_0x001d:
            r4 = r17
        L_0x001f:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0026
            com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode r5 = com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode.MODE_ROUTER
            goto L_0x0028
        L_0x0026:
            r5 = r18
        L_0x0028:
            r6 = r0 & 16
            r7 = 0
            if (r6 == 0) goto L_0x002f
            r6 = r7
            goto L_0x0031
        L_0x002f:
            r6 = r19
        L_0x0031:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x0036
            goto L_0x0038
        L_0x0036:
            r7 = r20
        L_0x0038:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x003e
            r8 = r2
            goto L_0x0040
        L_0x003e:
            r8 = r21
        L_0x0040:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0046
            r9 = r2
            goto L_0x0048
        L_0x0046:
            r9 = r22
        L_0x0048:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x004e
            r10 = r2
            goto L_0x0050
        L_0x004e:
            r10 = r23
        L_0x0050:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0056
            r11 = r2
            goto L_0x0058
        L_0x0056:
            r11 = r24
        L_0x0058:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x005f
            java.lang.String r12 = ""
            goto L_0x0061
        L_0x005f:
            r12 = r25
        L_0x0061:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0067
            r13 = r2
            goto L_0x0069
        L_0x0067:
            r13 = r26
        L_0x0069:
            r0 = r0 & 4096(0x1000, float:5.74E-42)
            if (r0 == 0) goto L_0x006e
            goto L_0x0070
        L_0x006e:
            r2 = r27
        L_0x0070:
            r15 = r14
            r16 = r1
            r17 = r3
            r18 = r4
            r19 = r5
            r20 = r6
            r21 = r7
            r22 = r8
            r23 = r9
            r24 = r10
            r25 = r11
            r26 = r12
            r27 = r13
            r28 = r2
            r15.<init>(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ld.a.<init>(com.tplink.apps.network.manager.model.g, java.util.Map, com.tplink.libtpnetwork.mesh.repository.bo.EnumWorkingStatus, com.tplink.libtpnetwork.mesh.repository.bo.EnumOperationMode, boolean, boolean, java.lang.String, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.EnumEasyMeshRole, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.EcoModeStatusBean, java.lang.String, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.ProviderExtraBean, com.tplink.libtpnetwork.mesh.repository.bo.negotiation.AccountRegionBean, int, kotlin.jvm.internal.u):void");
    }

    public final boolean l() {
        return this.f67199g;
    }

    @Nullable
    public final String m() {
        return this.f67200h;
    }

    @Nullable
    public final EnumEasyMeshRole n() {
        return this.f67202j;
    }

    @NotNull
    public final String o() {
        return this.f67204l;
    }

    @Nullable
    public final EcoModeStatusBean p() {
        return this.f67203k;
    }

    @NotNull
    public final String q() {
        EcoModeStatusBean ecoModeStatusBean = this.f67203k;
        String ecoMode = ecoModeStatusBean != null ? ecoModeStatusBean.getEcoMode() : null;
        return ecoMode == null ? "" : ecoMode;
    }

    @Nullable
    public final String r() {
        return this.f67201i;
    }

    @Nullable
    public final ProviderExtraBean s() {
        return this.f67205m;
    }

    @NotNull
    public final EnumOperationMode t() {
        return this.f67197e;
    }

    @Nullable
    public final AccountRegionBean u() {
        return this.f67206n;
    }

    public final boolean v() {
        return this.f67198f;
    }

    @NotNull
    public final String w() {
        EcoModeStatusBean ecoModeStatusBean = this.f67203k;
        String wifiSchedule = ecoModeStatusBean != null ? ecoModeStatusBean.getWifiSchedule() : null;
        return wifiSchedule == null ? "" : wifiSchedule;
    }

    @NotNull
    public final EnumWorkingStatus x() {
        return this.f67196d;
    }
}
