package com.tplink.apps.feature.security.norton.analysis;

import com.tplink.tpm5.component.quicksetup.view.common.c;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\b\u0010\u0015\u001a\u00020\u0005H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/tplink/apps/feature/security/norton/analysis/NortonState;", "", "state", "", "countryCode", "", "device", "(ILjava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getDevice", "getState", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "norton_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NortonState {
    @NotNull
    private final String countryCode;
    @NotNull
    private final String device;
    private final int state;

    public NortonState(int i10, @NotNull String str, @NotNull String str2) {
        f0.p(str, "countryCode");
        f0.p(str2, c.N);
        this.state = i10;
        this.countryCode = str;
        this.device = str2;
    }

    public static /* synthetic */ NortonState copy$default(NortonState nortonState, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = nortonState.state;
        }
        if ((i11 & 2) != 0) {
            str = nortonState.countryCode;
        }
        if ((i11 & 4) != 0) {
            str2 = nortonState.device;
        }
        return nortonState.copy(i10, str, str2);
    }

    public final int component1() {
        return this.state;
    }

    @NotNull
    public final String component2() {
        return this.countryCode;
    }

    @NotNull
    public final String component3() {
        return this.device;
    }

    @NotNull
    public final NortonState copy(int i10, @NotNull String str, @NotNull String str2) {
        f0.p(str, "countryCode");
        f0.p(str2, c.N);
        return new NortonState(i10, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NortonState)) {
            return false;
        }
        NortonState nortonState = (NortonState) obj;
        return this.state == nortonState.state && f0.g(this.countryCode, nortonState.countryCode) && f0.g(this.device, nortonState.device);
    }

    @NotNull
    public final String getCountryCode() {
        return this.countryCode;
    }

    @NotNull
    public final String getDevice() {
        return this.device;
    }

    public final int getState() {
        return this.state;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.state) * 31) + this.countryCode.hashCode()) * 31) + this.device.hashCode();
    }

    @NotNull
    public String toString() {
        String z10 = b.a().z(this);
        f0.o(z10, "getUnifiedGson().toJson(this)");
        return z10;
    }
}
