package com.tplink.tpm5.component.more.vpn.repository.bo.result;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/repository/bo/result/WireGuardAccountConfigResult;", "", "config", "", "(Ljava/lang/String;)V", "getConfig", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WireGuardAccountConfigResult {
    @NotNull
    private final String config;

    public WireGuardAccountConfigResult(@NotNull String str) {
        f0.p(str, "config");
        this.config = str;
    }

    public static /* synthetic */ WireGuardAccountConfigResult copy$default(WireGuardAccountConfigResult wireGuardAccountConfigResult, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = wireGuardAccountConfigResult.config;
        }
        return wireGuardAccountConfigResult.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.config;
    }

    @NotNull
    public final WireGuardAccountConfigResult copy(@NotNull String str) {
        f0.p(str, "config");
        return new WireGuardAccountConfigResult(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WireGuardAccountConfigResult) && f0.g(this.config, ((WireGuardAccountConfigResult) obj).config);
    }

    @NotNull
    public final String getConfig() {
        return this.config;
    }

    public int hashCode() {
        return this.config.hashCode();
    }

    @NotNull
    public String toString() {
        return "WireGuardAccountConfigResult(config=" + this.config + ')';
    }
}
