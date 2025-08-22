package com.tplink.libtpnetwork.vpn.bean.ipvanish;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtpnetwork/vpn/bean/ipvanish/IPVanishErrorResult;", "", "code", "", "reason", "", "(ILjava/lang/String;)V", "getCode", "()I", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPVanishErrorResult {
    private final int code;
    @Nullable
    private final String reason;

    public IPVanishErrorResult(int i10, @Nullable String str) {
        this.code = i10;
        this.reason = str;
    }

    public static /* synthetic */ IPVanishErrorResult copy$default(IPVanishErrorResult iPVanishErrorResult, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iPVanishErrorResult.code;
        }
        if ((i11 & 2) != 0) {
            str = iPVanishErrorResult.reason;
        }
        return iPVanishErrorResult.copy(i10, str);
    }

    public final int component1() {
        return this.code;
    }

    @Nullable
    public final String component2() {
        return this.reason;
    }

    @NotNull
    public final IPVanishErrorResult copy(int i10, @Nullable String str) {
        return new IPVanishErrorResult(i10, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPVanishErrorResult)) {
            return false;
        }
        IPVanishErrorResult iPVanishErrorResult = (IPVanishErrorResult) obj;
        return this.code == iPVanishErrorResult.code && f0.g(this.reason, iPVanishErrorResult.reason);
    }

    public final int getCode() {
        return this.code;
    }

    @Nullable
    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.code) * 31;
        String str = this.reason;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "IPVanishErrorResult(code=" + this.code + ", reason=" + this.reason + ')';
    }
}
