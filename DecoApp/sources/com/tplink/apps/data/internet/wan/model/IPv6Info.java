package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\""}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "Ljava/io/Serializable;", "enable", "", "wanInfo", "Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "lanInfo", "Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;", "(Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getLanInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;", "setLanInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;)V", "getWanInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;", "setWanInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Lcom/tplink/apps/data/internet/wan/model/IPv6Wan;Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;)Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "equals", "other", "", "hashCode", "", "toString", "", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv6Info implements Serializable {
    @Nullable
    private Boolean enable;
    @Nullable
    private IPv6Lan lanInfo;
    @Nullable
    private IPv6Wan wanInfo;

    public IPv6Info() {
        this((Boolean) null, (IPv6Wan) null, (IPv6Lan) null, 7, (u) null);
    }

    public IPv6Info(@Nullable Boolean bool, @Nullable IPv6Wan iPv6Wan, @Nullable IPv6Lan iPv6Lan) {
        this.enable = bool;
        this.wanInfo = iPv6Wan;
        this.lanInfo = iPv6Lan;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IPv6Info(Boolean bool, IPv6Wan iPv6Wan, IPv6Lan iPv6Lan, int i10, u uVar) {
        this((i10 & 1) != 0 ? Boolean.FALSE : bool, (i10 & 2) != 0 ? null : iPv6Wan, (i10 & 4) != 0 ? null : iPv6Lan);
    }

    public static /* synthetic */ IPv6Info copy$default(IPv6Info iPv6Info, Boolean bool, IPv6Wan iPv6Wan, IPv6Lan iPv6Lan, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = iPv6Info.enable;
        }
        if ((i10 & 2) != 0) {
            iPv6Wan = iPv6Info.wanInfo;
        }
        if ((i10 & 4) != 0) {
            iPv6Lan = iPv6Info.lanInfo;
        }
        return iPv6Info.copy(bool, iPv6Wan, iPv6Lan);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final IPv6Wan component2() {
        return this.wanInfo;
    }

    @Nullable
    public final IPv6Lan component3() {
        return this.lanInfo;
    }

    @NotNull
    public final IPv6Info copy(@Nullable Boolean bool, @Nullable IPv6Wan iPv6Wan, @Nullable IPv6Lan iPv6Lan) {
        return new IPv6Info(bool, iPv6Wan, iPv6Lan);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPv6Info)) {
            return false;
        }
        IPv6Info iPv6Info = (IPv6Info) obj;
        return f0.g(this.enable, iPv6Info.enable) && f0.g(this.wanInfo, iPv6Info.wanInfo) && f0.g(this.lanInfo, iPv6Info.lanInfo);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final IPv6Lan getLanInfo() {
        return this.lanInfo;
    }

    @Nullable
    public final IPv6Wan getWanInfo() {
        return this.wanInfo;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        IPv6Wan iPv6Wan = this.wanInfo;
        int hashCode2 = (hashCode + (iPv6Wan == null ? 0 : iPv6Wan.hashCode())) * 31;
        IPv6Lan iPv6Lan = this.lanInfo;
        if (iPv6Lan != null) {
            i10 = iPv6Lan.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setLanInfo(@Nullable IPv6Lan iPv6Lan) {
        this.lanInfo = iPv6Lan;
    }

    public final void setWanInfo(@Nullable IPv6Wan iPv6Wan) {
        this.wanInfo = iPv6Wan;
    }

    @NotNull
    public String toString() {
        return "IPv6Info(enable=" + this.enable + ", wanInfo=" + this.wanInfo + ", lanInfo=" + this.lanInfo + ')';
    }
}
