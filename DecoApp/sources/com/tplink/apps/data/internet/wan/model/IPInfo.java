package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000e¨\u0006*"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "Ljava/io/Serializable;", "ip", "", "mask", "gateway", "primaryDNS", "secondaryDNS", "tunnelAddress", "dns", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDns", "()Ljava/lang/String;", "setDns", "(Ljava/lang/String;)V", "getGateway", "setGateway", "getIp", "setIp", "getMask", "setMask", "getPrimaryDNS", "setPrimaryDNS", "getSecondaryDNS", "setSecondaryDNS", "getTunnelAddress", "setTunnelAddress", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPInfo implements Serializable {
    @Nullable
    private String dns;
    @Nullable
    private String gateway;
    @Nullable

    /* renamed from: ip  reason: collision with root package name */
    private String f28271ip;
    @Nullable
    private String mask;
    @Nullable
    private String primaryDNS;
    @Nullable
    private String secondaryDNS;
    @Nullable
    private String tunnelAddress;

    public IPInfo() {
        this((String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, 127, (u) null);
    }

    public IPInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        this.f28271ip = str;
        this.mask = str2;
        this.gateway = str3;
        this.primaryDNS = str4;
        this.secondaryDNS = str5;
        this.tunnelAddress = str6;
        this.dns = str7;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IPInfo(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.IPInfo.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IPInfo copy$default(IPInfo iPInfo, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iPInfo.f28271ip;
        }
        if ((i10 & 2) != 0) {
            str2 = iPInfo.mask;
        }
        String str8 = str2;
        if ((i10 & 4) != 0) {
            str3 = iPInfo.gateway;
        }
        String str9 = str3;
        if ((i10 & 8) != 0) {
            str4 = iPInfo.primaryDNS;
        }
        String str10 = str4;
        if ((i10 & 16) != 0) {
            str5 = iPInfo.secondaryDNS;
        }
        String str11 = str5;
        if ((i10 & 32) != 0) {
            str6 = iPInfo.tunnelAddress;
        }
        String str12 = str6;
        if ((i10 & 64) != 0) {
            str7 = iPInfo.dns;
        }
        return iPInfo.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @Nullable
    public final String component1() {
        return this.f28271ip;
    }

    @Nullable
    public final String component2() {
        return this.mask;
    }

    @Nullable
    public final String component3() {
        return this.gateway;
    }

    @Nullable
    public final String component4() {
        return this.primaryDNS;
    }

    @Nullable
    public final String component5() {
        return this.secondaryDNS;
    }

    @Nullable
    public final String component6() {
        return this.tunnelAddress;
    }

    @Nullable
    public final String component7() {
        return this.dns;
    }

    @NotNull
    public final IPInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7) {
        return new IPInfo(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPInfo)) {
            return false;
        }
        IPInfo iPInfo = (IPInfo) obj;
        return f0.g(this.f28271ip, iPInfo.f28271ip) && f0.g(this.mask, iPInfo.mask) && f0.g(this.gateway, iPInfo.gateway) && f0.g(this.primaryDNS, iPInfo.primaryDNS) && f0.g(this.secondaryDNS, iPInfo.secondaryDNS) && f0.g(this.tunnelAddress, iPInfo.tunnelAddress) && f0.g(this.dns, iPInfo.dns);
    }

    @Nullable
    public final String getDns() {
        return this.dns;
    }

    @Nullable
    public final String getGateway() {
        return this.gateway;
    }

    @Nullable
    public final String getIp() {
        return this.f28271ip;
    }

    @Nullable
    public final String getMask() {
        return this.mask;
    }

    @Nullable
    public final String getPrimaryDNS() {
        return this.primaryDNS;
    }

    @Nullable
    public final String getSecondaryDNS() {
        return this.secondaryDNS;
    }

    @Nullable
    public final String getTunnelAddress() {
        return this.tunnelAddress;
    }

    public int hashCode() {
        String str = this.f28271ip;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.mask;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.gateway;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryDNS;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryDNS;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tunnelAddress;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dns;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void setDns(@Nullable String str) {
        this.dns = str;
    }

    public final void setGateway(@Nullable String str) {
        this.gateway = str;
    }

    public final void setIp(@Nullable String str) {
        this.f28271ip = str;
    }

    public final void setMask(@Nullable String str) {
        this.mask = str;
    }

    public final void setPrimaryDNS(@Nullable String str) {
        this.primaryDNS = str;
    }

    public final void setSecondaryDNS(@Nullable String str) {
        this.secondaryDNS = str;
    }

    public final void setTunnelAddress(@Nullable String str) {
        this.tunnelAddress = str;
    }

    @NotNull
    public String toString() {
        return "IPInfo(ip=" + this.f28271ip + ", mask=" + this.mask + ", gateway=" + this.gateway + ", primaryDNS=" + this.primaryDNS + ", secondaryDNS=" + this.secondaryDNS + ", tunnelAddress=" + this.tunnelAddress + ", dns=" + this.dns + ')';
    }
}
