package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010,\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010-\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u0010.\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0015J\u000b\u00100\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jn\u00101\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00102J\u0013\u00103\u001a\u00020\b2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\f\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\u0007\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0018\u001a\u0004\b\t\u0010\u0015\"\u0004\b\u001e\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013¨\u00069"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "Ljava/io/Serializable;", "wanConnectType", "", "ipInfo", "Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "addressType", "isEnableAutoDNS", "", "isEnableShareIPv4UserInfo", "userInfo", "Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "enablePrefixDelegation", "serviceInfo", "Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;", "(Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/UserInfo;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;)V", "getAddressType", "()Ljava/lang/String;", "setAddressType", "(Ljava/lang/String;)V", "getEnablePrefixDelegation", "()Ljava/lang/Boolean;", "setEnablePrefixDelegation", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getIpInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "setIpInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPInfo;)V", "setEnableAutoDNS", "setEnableShareIPv4UserInfo", "getServiceInfo", "()Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;", "setServiceInfo", "(Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;)V", "getUserInfo", "()Lcom/tplink/apps/data/internet/wan/model/UserInfo;", "setUserInfo", "(Lcom/tplink/apps/data/internet/wan/model/UserInfo;)V", "getWanConnectType", "setWanConnectType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/tplink/apps/data/internet/wan/model/IPInfo;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/UserInfo;Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/ServiceInfo;)Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "equals", "other", "", "hashCode", "", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv6Wan implements Serializable {
    @Nullable
    private String addressType;
    @Nullable
    private Boolean enablePrefixDelegation;
    @Nullable
    private IPInfo ipInfo;
    @Nullable
    private Boolean isEnableAutoDNS;
    @Nullable
    private Boolean isEnableShareIPv4UserInfo;
    @Nullable
    private ServiceInfo serviceInfo;
    @Nullable
    private UserInfo userInfo;
    @Nullable
    private String wanConnectType;

    public IPv6Wan() {
        this((String) null, (IPInfo) null, (String) null, (Boolean) null, (Boolean) null, (UserInfo) null, (Boolean) null, (ServiceInfo) null, 255, (u) null);
    }

    public IPv6Wan(@Nullable String str, @Nullable IPInfo iPInfo, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable UserInfo userInfo2, @Nullable Boolean bool3, @Nullable ServiceInfo serviceInfo2) {
        this.wanConnectType = str;
        this.ipInfo = iPInfo;
        this.addressType = str2;
        this.isEnableAutoDNS = bool;
        this.isEnableShareIPv4UserInfo = bool2;
        this.userInfo = userInfo2;
        this.enablePrefixDelegation = bool3;
        this.serviceInfo = serviceInfo2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IPv6Wan(java.lang.String r10, com.tplink.apps.data.internet.wan.model.IPInfo r11, java.lang.String r12, java.lang.Boolean r13, java.lang.Boolean r14, com.tplink.apps.data.internet.wan.model.UserInfo r15, java.lang.Boolean r16, com.tplink.apps.data.internet.wan.model.ServiceInfo r17, int r18, kotlin.jvm.internal.u r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.IPv6Wan.<init>(java.lang.String, com.tplink.apps.data.internet.wan.model.IPInfo, java.lang.String, java.lang.Boolean, java.lang.Boolean, com.tplink.apps.data.internet.wan.model.UserInfo, java.lang.Boolean, com.tplink.apps.data.internet.wan.model.ServiceInfo, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IPv6Wan copy$default(IPv6Wan iPv6Wan, String str, IPInfo iPInfo, String str2, Boolean bool, Boolean bool2, UserInfo userInfo2, Boolean bool3, ServiceInfo serviceInfo2, int i10, Object obj) {
        IPv6Wan iPv6Wan2 = iPv6Wan;
        int i11 = i10;
        return iPv6Wan.copy((i11 & 1) != 0 ? iPv6Wan2.wanConnectType : str, (i11 & 2) != 0 ? iPv6Wan2.ipInfo : iPInfo, (i11 & 4) != 0 ? iPv6Wan2.addressType : str2, (i11 & 8) != 0 ? iPv6Wan2.isEnableAutoDNS : bool, (i11 & 16) != 0 ? iPv6Wan2.isEnableShareIPv4UserInfo : bool2, (i11 & 32) != 0 ? iPv6Wan2.userInfo : userInfo2, (i11 & 64) != 0 ? iPv6Wan2.enablePrefixDelegation : bool3, (i11 & 128) != 0 ? iPv6Wan2.serviceInfo : serviceInfo2);
    }

    @Nullable
    public final String component1() {
        return this.wanConnectType;
    }

    @Nullable
    public final IPInfo component2() {
        return this.ipInfo;
    }

    @Nullable
    public final String component3() {
        return this.addressType;
    }

    @Nullable
    public final Boolean component4() {
        return this.isEnableAutoDNS;
    }

    @Nullable
    public final Boolean component5() {
        return this.isEnableShareIPv4UserInfo;
    }

    @Nullable
    public final UserInfo component6() {
        return this.userInfo;
    }

    @Nullable
    public final Boolean component7() {
        return this.enablePrefixDelegation;
    }

    @Nullable
    public final ServiceInfo component8() {
        return this.serviceInfo;
    }

    @NotNull
    public final IPv6Wan copy(@Nullable String str, @Nullable IPInfo iPInfo, @Nullable String str2, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable UserInfo userInfo2, @Nullable Boolean bool3, @Nullable ServiceInfo serviceInfo2) {
        return new IPv6Wan(str, iPInfo, str2, bool, bool2, userInfo2, bool3, serviceInfo2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPv6Wan)) {
            return false;
        }
        IPv6Wan iPv6Wan = (IPv6Wan) obj;
        return f0.g(this.wanConnectType, iPv6Wan.wanConnectType) && f0.g(this.ipInfo, iPv6Wan.ipInfo) && f0.g(this.addressType, iPv6Wan.addressType) && f0.g(this.isEnableAutoDNS, iPv6Wan.isEnableAutoDNS) && f0.g(this.isEnableShareIPv4UserInfo, iPv6Wan.isEnableShareIPv4UserInfo) && f0.g(this.userInfo, iPv6Wan.userInfo) && f0.g(this.enablePrefixDelegation, iPv6Wan.enablePrefixDelegation) && f0.g(this.serviceInfo, iPv6Wan.serviceInfo);
    }

    @Nullable
    public final String getAddressType() {
        return this.addressType;
    }

    @Nullable
    public final Boolean getEnablePrefixDelegation() {
        return this.enablePrefixDelegation;
    }

    @Nullable
    public final IPInfo getIpInfo() {
        return this.ipInfo;
    }

    @Nullable
    public final ServiceInfo getServiceInfo() {
        return this.serviceInfo;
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
        String str2 = this.addressType;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isEnableAutoDNS;
        int hashCode4 = (hashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isEnableShareIPv4UserInfo;
        int hashCode5 = (hashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        UserInfo userInfo2 = this.userInfo;
        int hashCode6 = (hashCode5 + (userInfo2 == null ? 0 : userInfo2.hashCode())) * 31;
        Boolean bool3 = this.enablePrefixDelegation;
        int hashCode7 = (hashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        ServiceInfo serviceInfo2 = this.serviceInfo;
        if (serviceInfo2 != null) {
            i10 = serviceInfo2.hashCode();
        }
        return hashCode7 + i10;
    }

    @Nullable
    public final Boolean isEnableAutoDNS() {
        return this.isEnableAutoDNS;
    }

    @Nullable
    public final Boolean isEnableShareIPv4UserInfo() {
        return this.isEnableShareIPv4UserInfo;
    }

    public final void setAddressType(@Nullable String str) {
        this.addressType = str;
    }

    public final void setEnableAutoDNS(@Nullable Boolean bool) {
        this.isEnableAutoDNS = bool;
    }

    public final void setEnablePrefixDelegation(@Nullable Boolean bool) {
        this.enablePrefixDelegation = bool;
    }

    public final void setEnableShareIPv4UserInfo(@Nullable Boolean bool) {
        this.isEnableShareIPv4UserInfo = bool;
    }

    public final void setIpInfo(@Nullable IPInfo iPInfo) {
        this.ipInfo = iPInfo;
    }

    public final void setServiceInfo(@Nullable ServiceInfo serviceInfo2) {
        this.serviceInfo = serviceInfo2;
    }

    public final void setUserInfo(@Nullable UserInfo userInfo2) {
        this.userInfo = userInfo2;
    }

    public final void setWanConnectType(@Nullable String str) {
        this.wanConnectType = str;
    }

    @NotNull
    public String toString() {
        return "IPv6Wan(wanConnectType=" + this.wanConnectType + ", ipInfo=" + this.ipInfo + ", addressType=" + this.addressType + ", isEnableAutoDNS=" + this.isEnableAutoDNS + ", isEnableShareIPv4UserInfo=" + this.isEnableShareIPv4UserInfo + ", userInfo=" + this.userInfo + ", enablePrefixDelegation=" + this.enablePrefixDelegation + ", serviceInfo=" + this.serviceInfo + ')';
    }
}
