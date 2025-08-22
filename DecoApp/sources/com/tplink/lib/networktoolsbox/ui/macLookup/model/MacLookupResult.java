package com.tplink.lib.networktoolsbox.ui.macLookup.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/macLookup/model/MacLookupResult;", "", "mac", "", "manufacture", "manufactureLocation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMac", "()Ljava/lang/String;", "getManufacture", "getManufactureLocation", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MacLookupResult {
    @NotNull
    private final String mac;
    @NotNull
    private final String manufacture;
    @NotNull
    private final String manufactureLocation;

    public MacLookupResult(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "mac");
        f0.p(str2, "manufacture");
        f0.p(str3, "manufactureLocation");
        this.mac = str;
        this.manufacture = str2;
        this.manufactureLocation = str3;
    }

    public static /* synthetic */ MacLookupResult copy$default(MacLookupResult macLookupResult, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = macLookupResult.mac;
        }
        if ((i10 & 2) != 0) {
            str2 = macLookupResult.manufacture;
        }
        if ((i10 & 4) != 0) {
            str3 = macLookupResult.manufactureLocation;
        }
        return macLookupResult.copy(str, str2, str3);
    }

    @NotNull
    public final String component1() {
        return this.mac;
    }

    @NotNull
    public final String component2() {
        return this.manufacture;
    }

    @NotNull
    public final String component3() {
        return this.manufactureLocation;
    }

    @NotNull
    public final MacLookupResult copy(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        f0.p(str, "mac");
        f0.p(str2, "manufacture");
        f0.p(str3, "manufactureLocation");
        return new MacLookupResult(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MacLookupResult)) {
            return false;
        }
        MacLookupResult macLookupResult = (MacLookupResult) obj;
        return f0.g(this.mac, macLookupResult.mac) && f0.g(this.manufacture, macLookupResult.manufacture) && f0.g(this.manufactureLocation, macLookupResult.manufactureLocation);
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    public final String getManufacture() {
        return this.manufacture;
    }

    @NotNull
    public final String getManufactureLocation() {
        return this.manufactureLocation;
    }

    public int hashCode() {
        return (((this.mac.hashCode() * 31) + this.manufacture.hashCode()) * 31) + this.manufactureLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "MacLookupResult(mac=" + this.mac + ", manufacture=" + this.manufacture + ", manufactureLocation=" + this.manufactureLocation + ')';
    }
}
