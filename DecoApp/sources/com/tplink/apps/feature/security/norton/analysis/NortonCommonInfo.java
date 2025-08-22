package com.tplink.apps.feature.security.norton.analysis;

import com.tplink.tpm5.component.quicksetup.view.common.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\b\u0010\u0011\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonCommonInfo;", "", "countryCode", "", "device", "(Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getDevice", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonCommonInfo {
    @NotNull
    private final String countryCode;
    @NotNull
    private final String device;

    public NortonCommonInfo(@NotNull String str, @NotNull String str2) {
        f0.p(str, "countryCode");
        f0.p(str2, c.N);
        this.countryCode = str;
        this.device = str2;
    }

    public static /* synthetic */ NortonCommonInfo copy$default(NortonCommonInfo nortonCommonInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nortonCommonInfo.countryCode;
        }
        if ((i10 & 2) != 0) {
            str2 = nortonCommonInfo.device;
        }
        return nortonCommonInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.countryCode;
    }

    @NotNull
    public final String component2() {
        return this.device;
    }

    @NotNull
    public final NortonCommonInfo copy(@NotNull String str, @NotNull String str2) {
        f0.p(str, "countryCode");
        f0.p(str2, c.N);
        return new NortonCommonInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NortonCommonInfo)) {
            return false;
        }
        NortonCommonInfo nortonCommonInfo = (NortonCommonInfo) obj;
        return f0.g(this.countryCode, nortonCommonInfo.countryCode) && f0.g(this.device, nortonCommonInfo.device);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public int hashCode() {
        return (this.countryCode.hashCode() * 31) + this.device.hashCode();
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
