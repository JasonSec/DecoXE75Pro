package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "Ljava/io/Serializable;", "wanInfo", "Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "lanInfo", "Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "(Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;)V", "getLanInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;", "setLanInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPv4Lan;)V", "getWanInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;", "setWanInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPv4Wan;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv4Info implements Serializable {
    @Nullable
    private IPv4Lan lanInfo;
    @Nullable
    private IPv4Wan wanInfo;

    public IPv4Info() {
        this((IPv4Wan) null, (IPv4Lan) null, 3, (u) null);
    }

    public IPv4Info(@Nullable IPv4Wan iPv4Wan, @Nullable IPv4Lan iPv4Lan) {
        this.wanInfo = iPv4Wan;
        this.lanInfo = iPv4Lan;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IPv4Info(IPv4Wan iPv4Wan, IPv4Lan iPv4Lan, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : iPv4Wan, (i10 & 2) != 0 ? null : iPv4Lan);
    }

    public static /* synthetic */ IPv4Info copy$default(IPv4Info iPv4Info, IPv4Wan iPv4Wan, IPv4Lan iPv4Lan, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iPv4Wan = iPv4Info.wanInfo;
        }
        if ((i10 & 2) != 0) {
            iPv4Lan = iPv4Info.lanInfo;
        }
        return iPv4Info.copy(iPv4Wan, iPv4Lan);
    }

    @Nullable
    public final IPv4Wan component1() {
        return this.wanInfo;
    }

    @Nullable
    public final IPv4Lan component2() {
        return this.lanInfo;
    }

    @NotNull
    public final IPv4Info copy(@Nullable IPv4Wan iPv4Wan, @Nullable IPv4Lan iPv4Lan) {
        return new IPv4Info(iPv4Wan, iPv4Lan);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPv4Info)) {
            return false;
        }
        IPv4Info iPv4Info = (IPv4Info) obj;
        return f0.g(this.wanInfo, iPv4Info.wanInfo) && f0.g(this.lanInfo, iPv4Info.lanInfo);
    }

    @Nullable
    public final IPv4Lan getLanInfo() {
        return this.lanInfo;
    }

    @Nullable
    public final IPv4Wan getWanInfo() {
        return this.wanInfo;
    }

    public int hashCode() {
        IPv4Wan iPv4Wan = this.wanInfo;
        int i10 = 0;
        int hashCode = (iPv4Wan == null ? 0 : iPv4Wan.hashCode()) * 31;
        IPv4Lan iPv4Lan = this.lanInfo;
        if (iPv4Lan != null) {
            i10 = iPv4Lan.hashCode();
        }
        return hashCode + i10;
    }

    public final void setLanInfo(@Nullable IPv4Lan iPv4Lan) {
        this.lanInfo = iPv4Lan;
    }

    public final void setWanInfo(@Nullable IPv4Wan iPv4Wan) {
        this.wanInfo = iPv4Wan;
    }

    @NotNull
    public String toString() {
        return "IPv4Info(wanInfo=" + this.wanInfo + ", lanInfo=" + this.lanInfo + ')';
    }
}
