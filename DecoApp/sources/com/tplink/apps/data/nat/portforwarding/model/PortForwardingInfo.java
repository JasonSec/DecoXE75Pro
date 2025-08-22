package com.tplink.apps.data.nat.portforwarding.model;

import androidx.core.app.FrameMetricsAggregator;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0017J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jz\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u00032\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006<"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "Ljava/io/Serializable;", "enable", "", "portForwardingId", "", "currentAddressType", "serviceType", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "serviceName", "externalPort", "addressIp", "internalPort", "protocol", "Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;)V", "getAddressIp", "()Ljava/lang/String;", "setAddressIp", "(Ljava/lang/String;)V", "getCurrentAddressType", "setCurrentAddressType", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getExternalPort", "setExternalPort", "getInternalPort", "setInternalPort", "getPortForwardingId", "setPortForwardingId", "getProtocol", "()Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;", "setProtocol", "(Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;)V", "getServiceName", "setServiceName", "getServiceType", "()Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;", "setServiceType", "(Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingServiceType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/nat/portforwarding/model/EnumPortForwardingProtocol;)Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "equals", "other", "", "hashCode", "", "toString", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortForwardingInfo implements Serializable {
    @Nullable
    private String addressIp;
    @Nullable
    private String currentAddressType;
    @Nullable
    private Boolean enable;
    @Nullable
    private String externalPort;
    @Nullable
    private String internalPort;
    @Nullable
    private String portForwardingId;
    @Nullable
    private EnumPortForwardingProtocol protocol;
    @Nullable
    private String serviceName;
    @Nullable
    private EnumPortForwardingServiceType serviceType;

    public PortForwardingInfo() {
        this((Boolean) null, (String) null, (String) null, (EnumPortForwardingServiceType) null, (String) null, (String) null, (String) null, (String) null, (EnumPortForwardingProtocol) null, FrameMetricsAggregator.f8108u, (u) null);
    }

    public PortForwardingInfo(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable EnumPortForwardingServiceType enumPortForwardingServiceType, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable EnumPortForwardingProtocol enumPortForwardingProtocol) {
        this.enable = bool;
        this.portForwardingId = str;
        this.currentAddressType = str2;
        this.serviceType = enumPortForwardingServiceType;
        this.serviceName = str3;
        this.externalPort = str4;
        this.addressIp = str5;
        this.internalPort = str6;
        this.protocol = enumPortForwardingProtocol;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ PortForwardingInfo(java.lang.Boolean r10, java.lang.String r11, java.lang.String r12, com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType r13, java.lang.String r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol r18, int r19, kotlin.jvm.internal.u r20) {
        /*
            r9 = this;
            r0 = r19
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r2 = r0 & 2
            r3 = 0
            if (r2 == 0) goto L_0x0011
            r2 = r3
            goto L_0x0012
        L_0x0011:
            r2 = r11
        L_0x0012:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0019
            java.lang.String r4 = "ip_address"
            goto L_0x001a
        L_0x0019:
            r4 = r12
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0021
            com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType r5 = com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType.CUSTOM
            goto L_0x0022
        L_0x0021:
            r5 = r13
        L_0x0022:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0028
            r6 = r3
            goto L_0x0029
        L_0x0028:
            r6 = r14
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r3
            goto L_0x0030
        L_0x002f:
            r7 = r15
        L_0x0030:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            goto L_0x0037
        L_0x0035:
            r3 = r16
        L_0x0037:
            r8 = r0 & 128(0x80, float:1.794E-43)
            if (r8 == 0) goto L_0x003e
            java.lang.String r8 = ""
            goto L_0x0040
        L_0x003e:
            r8 = r17
        L_0x0040:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x0047
            com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol r0 = com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol.ALL
            goto L_0x0049
        L_0x0047:
            r0 = r18
        L_0x0049:
            r10 = r9
            r11 = r1
            r12 = r2
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r3
            r18 = r8
            r19 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.nat.portforwarding.model.PortForwardingInfo.<init>(java.lang.Boolean, java.lang.String, java.lang.String, com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingServiceType, java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.tplink.apps.data.nat.portforwarding.model.EnumPortForwardingProtocol, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ PortForwardingInfo copy$default(PortForwardingInfo portForwardingInfo, Boolean bool, String str, String str2, EnumPortForwardingServiceType enumPortForwardingServiceType, String str3, String str4, String str5, String str6, EnumPortForwardingProtocol enumPortForwardingProtocol, int i10, Object obj) {
        PortForwardingInfo portForwardingInfo2 = portForwardingInfo;
        int i11 = i10;
        return portForwardingInfo.copy((i11 & 1) != 0 ? portForwardingInfo2.enable : bool, (i11 & 2) != 0 ? portForwardingInfo2.portForwardingId : str, (i11 & 4) != 0 ? portForwardingInfo2.currentAddressType : str2, (i11 & 8) != 0 ? portForwardingInfo2.serviceType : enumPortForwardingServiceType, (i11 & 16) != 0 ? portForwardingInfo2.serviceName : str3, (i11 & 32) != 0 ? portForwardingInfo2.externalPort : str4, (i11 & 64) != 0 ? portForwardingInfo2.addressIp : str5, (i11 & 128) != 0 ? portForwardingInfo2.internalPort : str6, (i11 & 256) != 0 ? portForwardingInfo2.protocol : enumPortForwardingProtocol);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final String component2() {
        return this.portForwardingId;
    }

    @Nullable
    public final String component3() {
        return this.currentAddressType;
    }

    @Nullable
    public final EnumPortForwardingServiceType component4() {
        return this.serviceType;
    }

    @Nullable
    public final String component5() {
        return this.serviceName;
    }

    @Nullable
    public final String component6() {
        return this.externalPort;
    }

    @Nullable
    public final String component7() {
        return this.addressIp;
    }

    @Nullable
    public final String component8() {
        return this.internalPort;
    }

    @Nullable
    public final EnumPortForwardingProtocol component9() {
        return this.protocol;
    }

    @NotNull
    public final PortForwardingInfo copy(@Nullable Boolean bool, @Nullable String str, @Nullable String str2, @Nullable EnumPortForwardingServiceType enumPortForwardingServiceType, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable EnumPortForwardingProtocol enumPortForwardingProtocol) {
        return new PortForwardingInfo(bool, str, str2, enumPortForwardingServiceType, str3, str4, str5, str6, enumPortForwardingProtocol);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PortForwardingInfo)) {
            return false;
        }
        PortForwardingInfo portForwardingInfo = (PortForwardingInfo) obj;
        return f0.g(this.enable, portForwardingInfo.enable) && f0.g(this.portForwardingId, portForwardingInfo.portForwardingId) && f0.g(this.currentAddressType, portForwardingInfo.currentAddressType) && this.serviceType == portForwardingInfo.serviceType && f0.g(this.serviceName, portForwardingInfo.serviceName) && f0.g(this.externalPort, portForwardingInfo.externalPort) && f0.g(this.addressIp, portForwardingInfo.addressIp) && f0.g(this.internalPort, portForwardingInfo.internalPort) && this.protocol == portForwardingInfo.protocol;
    }

    @Nullable
    public final String getAddressIp() {
        return this.addressIp;
    }

    @Nullable
    public final String getCurrentAddressType() {
        return this.currentAddressType;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final String getExternalPort() {
        return this.externalPort;
    }

    @Nullable
    public final String getInternalPort() {
        return this.internalPort;
    }

    @Nullable
    public final String getPortForwardingId() {
        return this.portForwardingId;
    }

    @Nullable
    public final EnumPortForwardingProtocol getProtocol() {
        return this.protocol;
    }

    @Nullable
    public final String getServiceName() {
        return this.serviceName;
    }

    @Nullable
    public final EnumPortForwardingServiceType getServiceType() {
        return this.serviceType;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.portForwardingId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.currentAddressType;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        EnumPortForwardingServiceType enumPortForwardingServiceType = this.serviceType;
        int hashCode4 = (hashCode3 + (enumPortForwardingServiceType == null ? 0 : enumPortForwardingServiceType.hashCode())) * 31;
        String str3 = this.serviceName;
        int hashCode5 = (hashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.externalPort;
        int hashCode6 = (hashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.addressIp;
        int hashCode7 = (hashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.internalPort;
        int hashCode8 = (hashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        EnumPortForwardingProtocol enumPortForwardingProtocol = this.protocol;
        if (enumPortForwardingProtocol != null) {
            i10 = enumPortForwardingProtocol.hashCode();
        }
        return hashCode8 + i10;
    }

    public final void setAddressIp(@Nullable String str) {
        this.addressIp = str;
    }

    public final void setCurrentAddressType(@Nullable String str) {
        this.currentAddressType = str;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setExternalPort(@Nullable String str) {
        this.externalPort = str;
    }

    public final void setInternalPort(@Nullable String str) {
        this.internalPort = str;
    }

    public final void setPortForwardingId(@Nullable String str) {
        this.portForwardingId = str;
    }

    public final void setProtocol(@Nullable EnumPortForwardingProtocol enumPortForwardingProtocol) {
        this.protocol = enumPortForwardingProtocol;
    }

    public final void setServiceName(@Nullable String str) {
        this.serviceName = str;
    }

    public final void setServiceType(@Nullable EnumPortForwardingServiceType enumPortForwardingServiceType) {
        this.serviceType = enumPortForwardingServiceType;
    }

    @NotNull
    public String toString() {
        return "PortForwardingInfo(enable=" + this.enable + ", portForwardingId=" + this.portForwardingId + ", currentAddressType=" + this.currentAddressType + ", serviceType=" + this.serviceType + ", serviceName=" + this.serviceName + ", externalPort=" + this.externalPort + ", addressIp=" + this.addressIp + ", internalPort=" + this.internalPort + ", protocol=" + this.protocol + ')';
    }
}
