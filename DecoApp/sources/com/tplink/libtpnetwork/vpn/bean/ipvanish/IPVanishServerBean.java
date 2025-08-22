package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishServerBean;", "", "name", "", "city", "country", "ipAddress", "capacity", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getCapacity", "()I", "getCity", "()Ljava/lang/String;", "getCountry", "getIpAddress", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishServerBean {
    private final int capacity;
    @NotNull
    private final String city;
    @NotNull
    private final String country;
    @SerializedName("ip_address")
    @NotNull
    private final String ipAddress;
    @NotNull
    private final String name;

    public IPVanishServerBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i10) {
        f0.p(str, "name");
        f0.p(str2, "city");
        f0.p(str3, "country");
        f0.p(str4, "ipAddress");
        this.name = str;
        this.city = str2;
        this.country = str3;
        this.ipAddress = str4;
        this.capacity = i10;
    }

    public static /* synthetic */ IPVanishServerBean copy$default(IPVanishServerBean iPVanishServerBean, String str, String str2, String str3, String str4, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = iPVanishServerBean.name;
        }
        if ((i11 & 2) != 0) {
            str2 = iPVanishServerBean.city;
        }
        String str5 = str2;
        if ((i11 & 4) != 0) {
            str3 = iPVanishServerBean.country;
        }
        String str6 = str3;
        if ((i11 & 8) != 0) {
            str4 = iPVanishServerBean.ipAddress;
        }
        String str7 = str4;
        if ((i11 & 16) != 0) {
            i10 = iPVanishServerBean.capacity;
        }
        return iPVanishServerBean.copy(str, str5, str6, str7, i10);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.city;
    }

    @NotNull
    public final String component3() {
        return this.country;
    }

    @NotNull
    public final String component4() {
        return this.ipAddress;
    }

    public final int component5() {
        return this.capacity;
    }

    @NotNull
    public final IPVanishServerBean copy(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i10) {
        f0.p(str, "name");
        f0.p(str2, "city");
        f0.p(str3, "country");
        f0.p(str4, "ipAddress");
        return new IPVanishServerBean(str, str2, str3, str4, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishServerBean)) {
            return false;
        }
        IPVanishServerBean iPVanishServerBean = (IPVanishServerBean) obj;
        return f0.g(this.name, iPVanishServerBean.name) && f0.g(this.city, iPVanishServerBean.city) && f0.g(this.country, iPVanishServerBean.country) && f0.g(this.ipAddress, iPVanishServerBean.ipAddress) && this.capacity == iPVanishServerBean.capacity;
    }

    public final int getCapacity() {
        return this.capacity;
    }

    @NotNull
    public final String getCity() {
        return this.city;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    public final String getIpAddress() {
        return this.ipAddress;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((((this.name.hashCode() * 31) + this.city.hashCode()) * 31) + this.country.hashCode()) * 31) + this.ipAddress.hashCode()) * 31) + Integer.hashCode(this.capacity);
    }

    @NotNull
    public String toString() {
        return "IPVanishServerBean(name=" + this.name + ", city=" + this.city + ", country=" + this.country + ", ipAddress=" + this.ipAddress + ", capacity=" + this.capacity + ')';
    }
}
