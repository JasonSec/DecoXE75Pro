package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B­\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010C\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010D\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010-J\u000b\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010F\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010'J\u0010\u0010G\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010'J\u000b\u0010H\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0005HÆ\u0003J¶\u0001\u0010M\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u0010NJ\u0013\u0010O\u001a\u00020\u00072\b\u0010P\u001a\u0004\u0018\u00010QHÖ\u0003J\t\u0010R\u001a\u00020\u0015HÖ\u0001J\t\u0010S\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b\b\u0010'\"\u0004\b(\u0010)R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b\u0006\u0010'\"\u0004\b+\u0010)R\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0018\"\u0004\b2\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0018\"\u0004\b>\u0010\u001a¨\u0006T"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "Ljava/io/Serializable;", "wanConnectType", "", "ipInfo", "Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "isEnablePing", "", "isEnableAutoDNS", "userInfo", "Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "serviceInfo", "Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;", "secondaryConnection", "connectionInfo", "ipInfo1", "ipInfo2", "aftrType", "aftrName", "supportMtuSize", "mtuSize", "", "(Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/UserInfo;Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "getAftrName", "()Ljava/lang/String;", "setAftrName", "(Ljava/lang/String;)V", "getAftrType", "setAftrType", "getConnectionInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "setConnectionInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPInfo;)V", "getIpInfo", "setIpInfo", "getIpInfo1", "setIpInfo1", "getIpInfo2", "setIpInfo2", "()Ljava/lang/Boolean;", "setEnableAutoDNS", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setEnablePing", "getMtuSize", "()Ljava/lang/Integer;", "setMtuSize", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSecondaryConnection", "setSecondaryConnection", "getServiceInfo", "()Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;", "setServiceInfo", "(Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;)V", "getSupportMtuSize", "setSupportMtuSize", "getUserInfo", "()Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "setUserInfo", "(Lcom/tplink/apps/data/internet/wan/model/UserInfo;)V", "getWanConnectType", "setWanConnectType", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/UserInfo;Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "equals", "other", "", "hashCode", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv4Wan implements Serializable {
    @Nullable
    private String aftrName;
    @Nullable
    private String aftrType;
    @Nullable
    private IPInfo connectionInfo;
    @Nullable
    private IPInfo ipInfo;
    @Nullable
    private IPInfo ipInfo1;
    @Nullable
    private IPInfo ipInfo2;
    @Nullable
    private Boolean isEnableAutoDNS;
    @Nullable
    private Boolean isEnablePing;
    @Nullable
    private Integer mtuSize;
    @Nullable
    private String secondaryConnection;
    @Nullable
    private ServiceInfo serviceInfo;
    @Nullable
    private Boolean supportMtuSize;
    @Nullable
    private UserInfo userInfo;
    @Nullable
    private String wanConnectType;

    public IPv4Wan() {
        this((String) null, (IPInfo) null, (Boolean) null, (Boolean) null, (UserInfo) null, (ServiceInfo) null, (String) null, (IPInfo) null, (IPInfo) null, (IPInfo) null, (String) null, (String) null, (Boolean) null, (Integer) null, 16383, (u) null);
    }

    public IPv4Wan(@Nullable String str, @Nullable IPInfo iPInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable UserInfo userInfo2, @Nullable ServiceInfo serviceInfo2, @Nullable String str2, @Nullable IPInfo iPInfo2, @Nullable IPInfo iPInfo3, @Nullable IPInfo iPInfo4, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool3, @Nullable Integer num) {
        this.wanConnectType = str;
        this.ipInfo = iPInfo;
        this.isEnablePing = bool;
        this.isEnableAutoDNS = bool2;
        this.userInfo = userInfo2;
        this.serviceInfo = serviceInfo2;
        this.secondaryConnection = str2;
        this.connectionInfo = iPInfo2;
        this.ipInfo1 = iPInfo3;
        this.ipInfo2 = iPInfo4;
        this.aftrType = str3;
        this.aftrName = str4;
        this.supportMtuSize = bool3;
        this.mtuSize = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IPv4Wan(java.lang.String r16, com.tplink.apps.data.internet.wan.model.IPInfo r17, java.lang.Boolean r18, java.lang.Boolean r19, com.tplink.apps.data.internet.wan.model.UserInfo r20, com.tplink.apps.data.internet.wan.model.ServiceInfo r21, java.lang.String r22, com.tplink.apps.data.internet.wan.model.IPInfo r23, com.tplink.apps.data.internet.wan.model.IPInfo r24, com.tplink.apps.data.internet.wan.model.IPInfo r25, java.lang.String r26, java.lang.String r27, java.lang.Boolean r28, java.lang.Integer r29, int r30, kotlin.jvm.internal.u r31) {
        /*
            r15 = this;
            r0 = r30
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000b
        L_0x0009:
            r1 = r16
        L_0x000b:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0011
            r3 = r2
            goto L_0x0013
        L_0x0011:
            r3 = r17
        L_0x0013:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            r4 = r2
            goto L_0x001b
        L_0x0019:
            r4 = r18
        L_0x001b:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            r5 = r2
            goto L_0x0023
        L_0x0021:
            r5 = r19
        L_0x0023:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0029
            r6 = r2
            goto L_0x002b
        L_0x0029:
            r6 = r20
        L_0x002b:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x0031
            r7 = r2
            goto L_0x0033
        L_0x0031:
            r7 = r21
        L_0x0033:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0039
            r8 = r2
            goto L_0x003b
        L_0x0039:
            r8 = r22
        L_0x003b:
            r9 = r0 & 128(0x80, float:1.794E-43)
            if (r9 == 0) goto L_0x0041
            r9 = r2
            goto L_0x0043
        L_0x0041:
            r9 = r23
        L_0x0043:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0049
            r10 = r2
            goto L_0x004b
        L_0x0049:
            r10 = r24
        L_0x004b:
            r11 = r0 & 512(0x200, float:7.175E-43)
            if (r11 == 0) goto L_0x0051
            r11 = r2
            goto L_0x0053
        L_0x0051:
            r11 = r25
        L_0x0053:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0059
            r12 = r2
            goto L_0x005b
        L_0x0059:
            r12 = r26
        L_0x005b:
            r13 = r0 & 2048(0x800, float:2.87E-42)
            if (r13 == 0) goto L_0x0061
            r13 = r2
            goto L_0x0063
        L_0x0061:
            r13 = r27
        L_0x0063:
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L_0x0069
            r14 = r2
            goto L_0x006b
        L_0x0069:
            r14 = r28
        L_0x006b:
            r0 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r0 == 0) goto L_0x0070
            goto L_0x0072
        L_0x0070:
            r2 = r29
        L_0x0072:
            r16 = r15
            r17 = r1
            r18 = r3
            r19 = r4
            r20 = r5
            r21 = r6
            r22 = r7
            r23 = r8
            r24 = r9
            r25 = r10
            r26 = r11
            r27 = r12
            r28 = r13
            r29 = r14
            r30 = r2
            r16.<init>(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.IPv4Wan.<init>(java.lang.String, com.tplink.apps.data.internet.wan.model.IPInfo, java.lang.Boolean, java.lang.Boolean, com.tplink.apps.data.internet.wan.model.UserInfo, com.tplink.apps.data.internet.wan.model.ServiceInfo, java.lang.String, com.tplink.apps.data.internet.wan.model.IPInfo, com.tplink.apps.data.internet.wan.model.IPInfo, com.tplink.apps.data.internet.wan.model.IPInfo, java.lang.String, java.lang.String, java.lang.Boolean, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IPv4Wan copy$default(IPv4Wan iPv4Wan, String str, IPInfo iPInfo, Boolean bool, Boolean bool2, UserInfo userInfo2, ServiceInfo serviceInfo2, String str2, IPInfo iPInfo2, IPInfo iPInfo3, IPInfo iPInfo4, String str3, String str4, Boolean bool3, Integer num, int i10, Object obj) {
        IPv4Wan iPv4Wan2 = iPv4Wan;
        int i11 = i10;
        return iPv4Wan.copy((i11 & 1) != 0 ? iPv4Wan2.wanConnectType : str, (i11 & 2) != 0 ? iPv4Wan2.ipInfo : iPInfo, (i11 & 4) != 0 ? iPv4Wan2.isEnablePing : bool, (i11 & 8) != 0 ? iPv4Wan2.isEnableAutoDNS : bool2, (i11 & 16) != 0 ? iPv4Wan2.userInfo : userInfo2, (i11 & 32) != 0 ? iPv4Wan2.serviceInfo : serviceInfo2, (i11 & 64) != 0 ? iPv4Wan2.secondaryConnection : str2, (i11 & 128) != 0 ? iPv4Wan2.connectionInfo : iPInfo2, (i11 & 256) != 0 ? iPv4Wan2.ipInfo1 : iPInfo3, (i11 & 512) != 0 ? iPv4Wan2.ipInfo2 : iPInfo4, (i11 & 1024) != 0 ? iPv4Wan2.aftrType : str3, (i11 & 2048) != 0 ? iPv4Wan2.aftrName : str4, (i11 & 4096) != 0 ? iPv4Wan2.supportMtuSize : bool3, (i11 & 8192) != 0 ? iPv4Wan2.mtuSize : num);
    }

    @Nullable
    public final String component1() {
        return this.wanConnectType;
    }

    @Nullable
    public final IPInfo component10() {
        return this.ipInfo2;
    }

    @Nullable
    public final String component11() {
        return this.aftrType;
    }

    @Nullable
    public final String component12() {
        return this.aftrName;
    }

    @Nullable
    public final Boolean component13() {
        return this.supportMtuSize;
    }

    @Nullable
    public final Integer component14() {
        return this.mtuSize;
    }

    @Nullable
    public final IPInfo component2() {
        return this.ipInfo;
    }

    @Nullable
    public final Boolean component3() {
        return this.isEnablePing;
    }

    @Nullable
    public final Boolean component4() {
        return this.isEnableAutoDNS;
    }

    @Nullable
    public final UserInfo component5() {
        return this.userInfo;
    }

    @Nullable
    public final ServiceInfo component6() {
        return this.serviceInfo;
    }

    @Nullable
    public final String component7() {
        return this.secondaryConnection;
    }

    @Nullable
    public final IPInfo component8() {
        return this.connectionInfo;
    }

    @Nullable
    public final IPInfo component9() {
        return this.ipInfo1;
    }

    @NotNull
    public final IPv4Wan copy(@Nullable String str, @Nullable IPInfo iPInfo, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable UserInfo userInfo2, @Nullable ServiceInfo serviceInfo2, @Nullable String str2, @Nullable IPInfo iPInfo2, @Nullable IPInfo iPInfo3, @Nullable IPInfo iPInfo4, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool3, @Nullable Integer num) {
        return new IPv4Wan(str, iPInfo, bool, bool2, userInfo2, serviceInfo2, str2, iPInfo2, iPInfo3, iPInfo4, str3, str4, bool3, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPv4Wan)) {
            return false;
        }
        IPv4Wan iPv4Wan = (IPv4Wan) obj;
        return f0.g(this.wanConnectType, iPv4Wan.wanConnectType) && f0.g(this.ipInfo, iPv4Wan.ipInfo) && f0.g(this.isEnablePing, iPv4Wan.isEnablePing) && f0.g(this.isEnableAutoDNS, iPv4Wan.isEnableAutoDNS) && f0.g(this.userInfo, iPv4Wan.userInfo) && f0.g(this.serviceInfo, iPv4Wan.serviceInfo) && f0.g(this.secondaryConnection, iPv4Wan.secondaryConnection) && f0.g(this.connectionInfo, iPv4Wan.connectionInfo) && f0.g(this.ipInfo1, iPv4Wan.ipInfo1) && f0.g(this.ipInfo2, iPv4Wan.ipInfo2) && f0.g(this.aftrType, iPv4Wan.aftrType) && f0.g(this.aftrName, iPv4Wan.aftrName) && f0.g(this.supportMtuSize, iPv4Wan.supportMtuSize) && f0.g(this.mtuSize, iPv4Wan.mtuSize);
    }

    @Nullable
    public final String getAftrName() {
        return this.aftrName;
    }

    @Nullable
    public final String getAftrType() {
        return this.aftrType;
    }

    @Nullable
    public final IPInfo getConnectionInfo() {
        return this.connectionInfo;
    }

    @Nullable
    public final IPInfo getIpInfo() {
        return this.ipInfo;
    }

    @Nullable
    public final IPInfo getIpInfo1() {
        return this.ipInfo1;
    }

    @Nullable
    public final IPInfo getIpInfo2() {
        return this.ipInfo2;
    }

    @Nullable
    public final Integer getMtuSize() {
        return this.mtuSize;
    }

    @Nullable
    public final String getSecondaryConnection() {
        return this.secondaryConnection;
    }

    @Nullable
    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
    }

    @Nullable
    public final Boolean getSupportMtuSize() {
        return this.supportMtuSize;
    }

    @Nullable
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @Nullable
    public final String getWanConnectType() {
        return this.wanConnectType;
    }

    public int hashCode() {
        String str = this.wanConnectType;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        IPInfo iPInfo = this.ipInfo;
        int hashCode2 = (hashCode + (iPInfo == null ? 0 : iPInfo.hashCode())) * 31;
        Boolean bool = this.isEnablePing;
        int hashCode3 = (hashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isEnableAutoDNS;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        UserInfo userInfo2 = this.userInfo;
        int hashCode5 = (hashCode4 + (userInfo2 == null ? 0 : userInfo2.hashCode())) * 31;
        ServiceInfo serviceInfo2 = this.serviceInfo;
        int hashCode6 = (hashCode5 + (serviceInfo2 == null ? 0 : serviceInfo2.hashCode())) * 31;
        String str2 = this.secondaryConnection;
        int hashCode7 = (hashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        IPInfo iPInfo2 = this.connectionInfo;
        int hashCode8 = (hashCode7 + (iPInfo2 == null ? 0 : iPInfo2.hashCode())) * 31;
        IPInfo iPInfo3 = this.ipInfo1;
        int hashCode9 = (hashCode8 + (iPInfo3 == null ? 0 : iPInfo3.hashCode())) * 31;
        IPInfo iPInfo4 = this.ipInfo2;
        int hashCode10 = (hashCode9 + (iPInfo4 == null ? 0 : iPInfo4.hashCode())) * 31;
        String str3 = this.aftrType;
        int hashCode11 = (hashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.aftrName;
        int hashCode12 = (hashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool3 = this.supportMtuSize;
        int hashCode13 = (hashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.mtuSize;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode13 + i10;
    }

    @Nullable
    public final Boolean isEnableAutoDNS() {
        return this.isEnableAutoDNS;
    }

    @Nullable
    public final Boolean isEnablePing() {
        return this.isEnablePing;
    }

    public final void setAftrName(@Nullable String str) {
        this.aftrName = str;
    }

    public final void setAftrType(@Nullable String str) {
        this.aftrType = str;
    }

    public final void setConnectionInfo(@Nullable IPInfo iPInfo) {
        this.connectionInfo = iPInfo;
    }

    public final void setEnableAutoDNS(@Nullable Boolean bool) {
        this.isEnableAutoDNS = bool;
    }

    public final void setEnablePing(@Nullable Boolean bool) {
        this.isEnablePing = bool;
    }

    public final void setIpInfo(@Nullable IPInfo iPInfo) {
        this.ipInfo = iPInfo;
    }

    public final void setIpInfo1(@Nullable IPInfo iPInfo) {
        this.ipInfo1 = iPInfo;
    }

    public final void setIpInfo2(@Nullable IPInfo iPInfo) {
        this.ipInfo2 = iPInfo;
    }

    public final void setMtuSize(@Nullable Integer num) {
        this.mtuSize = num;
    }

    public final void setSecondaryConnection(@Nullable String str) {
        this.secondaryConnection = str;
    }

    public final void setServiceInfo(@Nullable ServiceInfo serviceInfo2) {
        this.serviceInfo = serviceInfo2;
    }

    public final void setSupportMtuSize(@Nullable Boolean bool) {
        this.supportMtuSize = bool;
    }

    public final void setUserInfo(@Nullable UserInfo userInfo2) {
        this.userInfo = userInfo2;
    }

    public final void setWanConnectType(@Nullable String str) {
        this.wanConnectType = str;
    }

    @NotNull
    public String toString() {
        return "IPv4Wan(wanConnectType=" + this.wanConnectType + ", ipInfo=" + this.ipInfo + ", isEnablePing=" + this.isEnablePing + ", isEnableAutoDNS=" + this.isEnableAutoDNS + ", userInfo=" + this.userInfo + ", serviceInfo=" + this.serviceInfo + ", secondaryConnection=" + this.secondaryConnection + ", connectionInfo=" + this.connectionInfo + ", ipInfo1=" + this.ipInfo1 + ", ipInfo2=" + this.ipInfo2 + ", aftrType=" + this.aftrType + ", aftrName=" + this.aftrName + ", supportMtuSize=" + this.supportMtuSize + ", mtuSize=" + this.mtuSize + ')';
    }
}
