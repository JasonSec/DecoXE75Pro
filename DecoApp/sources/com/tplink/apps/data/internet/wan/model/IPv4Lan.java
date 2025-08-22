package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "Ljava/io/Serializable;", "ipInfo", "Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "(Lcom/tplink/apps/data/internet/wan/model/IPInfo;)V", "getIpInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPInfo;", "setIpInfo", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv4Lan implements Serializable {
    @Nullable
    private IPInfo ipInfo;

    public IPv4Lan() {
        this((IPInfo) null, 1, (u) null);
    }

    public IPv4Lan(@Nullable IPInfo iPInfo) {
        this.ipInfo = iPInfo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IPv4Lan(IPInfo iPInfo, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : iPInfo);
    }

    public static /* synthetic */ IPv4Lan copy$default(IPv4Lan iPv4Lan, IPInfo iPInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iPInfo = iPv4Lan.ipInfo;
        }
        return iPv4Lan.copy(iPInfo);
    }

    @Nullable
    public final IPInfo component1() {
        return this.ipInfo;
    }

    @NotNull
    public final IPv4Lan copy(@Nullable IPInfo iPInfo) {
        return new IPv4Lan(iPInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IPv4Lan) && f0.g(this.ipInfo, ((IPv4Lan) obj).ipInfo);
    }

    @Nullable
    public final IPInfo getIpInfo() {
        return this.ipInfo;
    }

    public int hashCode() {
        IPInfo iPInfo = this.ipInfo;
        if (iPInfo == null) {
            return 0;
        }
        return iPInfo.hashCode();
    }

    public final void setIpInfo(@Nullable IPInfo iPInfo) {
        this.ipInfo = iPInfo;
    }

    @NotNull
    public String toString() {
        return "IPv4Lan(ipInfo=" + this.ipInfo + ')';
    }
}
