package com.tplink.lib.networktoolsbox.ui.ipLookUp.model;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/ipLookUp/model/PublicIpLookupResult;", "", "ip", "", "location", "isp", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIp", "()Ljava/lang/String;", "getIsp", "getLocation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PublicIpLookupResult {
    @NotNull

    /* renamed from: ip  reason: collision with root package name */
    private final String f54351ip;
    @NotNull
    private final String isp;
    @NotNull
    private final String location;

    public PublicIpLookupResult(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "location");
        f0.p(str3, "isp");
        this.f54351ip = str;
        this.location = str2;
        this.isp = str3;
    }

    public static /* synthetic */ PublicIpLookupResult copy$default(PublicIpLookupResult publicIpLookupResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = publicIpLookupResult.f54351ip;
        }
        if ((i10 & 2) != 0) {
            str2 = publicIpLookupResult.location;
        }
        if ((i10 & 4) != 0) {
            str3 = publicIpLookupResult.isp;
        }
        return publicIpLookupResult.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.f54351ip;
    }

    @NotNull
    public final String component2() {
        return this.location;
    }

    @NotNull
    public final String component3() {
        return this.isp;
    }

    @NotNull
    public final PublicIpLookupResult copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "location");
        f0.p(str3, "isp");
        return new PublicIpLookupResult(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PublicIpLookupResult)) {
            return false;
        }
        PublicIpLookupResult publicIpLookupResult = (PublicIpLookupResult) obj;
        return f0.g(this.f54351ip, publicIpLookupResult.f54351ip) && f0.g(this.location, publicIpLookupResult.location) && f0.g(this.isp, publicIpLookupResult.isp);
    }

    @NotNull
    public final String getIp() {
        return this.f54351ip;
    }

    @NotNull
    public final String getIsp() {
        return this.isp;
    }

    @NotNull
    public final String getLocation() {
        return this.location;
    }

    public int hashCode() {
        return (((this.f54351ip.hashCode() * 31) + this.location.hashCode()) * 31) + this.isp.hashCode();
    }

    @NotNull
    public String toString() {
        return "PublicIpLookupResult(ip=" + this.f54351ip + ", location=" + this.location + ", isp=" + this.isp + ')';
    }
}
