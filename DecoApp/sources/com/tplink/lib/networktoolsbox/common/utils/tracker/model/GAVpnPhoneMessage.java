package com.tplink.lib.networktoolsbox.common.utils.tracker.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/utils/tracker/model/GAVpnPhoneMessage;", "", "vpnType", "", "countryCode", "mobileOsVersion", "mobileType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getMobileOsVersion", "getMobileType", "getVpnType", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GAVpnPhoneMessage {
    @NotNull
    private final String countryCode;
    @NotNull
    private final String mobileOsVersion;
    @NotNull
    private final String mobileType;
    @NotNull
    private final String vpnType;

    public GAVpnPhoneMessage(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "vpnType");
        f0.p(str2, "countryCode");
        f0.p(str3, "mobileOsVersion");
        f0.p(str4, "mobileType");
        this.vpnType = str;
        this.countryCode = str2;
        this.mobileOsVersion = str3;
        this.mobileType = str4;
    }

    public static /* synthetic */ GAVpnPhoneMessage copy$default(GAVpnPhoneMessage gAVpnPhoneMessage, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gAVpnPhoneMessage.vpnType;
        }
        if ((i10 & 2) != 0) {
            str2 = gAVpnPhoneMessage.countryCode;
        }
        if ((i10 & 4) != 0) {
            str3 = gAVpnPhoneMessage.mobileOsVersion;
        }
        if ((i10 & 8) != 0) {
            str4 = gAVpnPhoneMessage.mobileType;
        }
        return gAVpnPhoneMessage.copy(str, str2, str3, str4);
    }

    @NotNull
    public final String component1() {
        return this.vpnType;
    }

    @NotNull
    public final String component2() {
        return this.countryCode;
    }

    @NotNull
    public final String component3() {
        return this.mobileOsVersion;
    }

    @NotNull
    public final String component4() {
        return this.mobileType;
    }

    @NotNull
    public final GAVpnPhoneMessage copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, "vpnType");
        f0.p(str2, "countryCode");
        f0.p(str3, "mobileOsVersion");
        f0.p(str4, "mobileType");
        return new GAVpnPhoneMessage(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GAVpnPhoneMessage)) {
            return false;
        }
        GAVpnPhoneMessage gAVpnPhoneMessage = (GAVpnPhoneMessage) obj;
        return f0.g(this.vpnType, gAVpnPhoneMessage.vpnType) && f0.g(this.countryCode, gAVpnPhoneMessage.countryCode) && f0.g(this.mobileOsVersion, gAVpnPhoneMessage.mobileOsVersion) && f0.g(this.mobileType, gAVpnPhoneMessage.mobileType);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getMobileOsVersion() {
        return this.mobileOsVersion;
    }

    @NotNull
    public final String getMobileType() {
        return this.mobileType;
    }

    @NotNull
    public final String getVpnType() {
        return this.vpnType;
    }

    public int hashCode() {
        return (((((this.vpnType.hashCode() * 31) + this.countryCode.hashCode()) * 31) + this.mobileOsVersion.hashCode()) * 31) + this.mobileType.hashCode();
    }

    @NotNull
    public String toString() {
        return "GAVpnPhoneMessage(vpnType=" + this.vpnType + ", countryCode=" + this.countryCode + ", mobileOsVersion=" + this.mobileOsVersion + ", mobileType=" + this.mobileType + ')';
    }
}
