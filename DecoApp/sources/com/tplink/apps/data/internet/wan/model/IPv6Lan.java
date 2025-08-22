package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPv6Lan;", "Ljava/io/Serializable;", "ip", "", "prefix", "assignedType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssignedType", "()Ljava/lang/String;", "setAssignedType", "(Ljava/lang/String;)V", "getIp", "setIp", "getPrefix", "setPrefix", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPv6Lan implements Serializable {
    @Nullable
    private String assignedType;
    @Nullable

    /* renamed from: ip  reason: collision with root package name */
    private String f28282ip;
    @Nullable
    private String prefix;

    public IPv6Lan() {
        this((String) null, (String) null, (String) null, 7, (u) null);
    }

    public IPv6Lan(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.f28282ip = str;
        this.prefix = str2;
        this.assignedType = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ IPv6Lan(String str, String str2, String str3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ IPv6Lan copy$default(IPv6Lan iPv6Lan, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iPv6Lan.f28282ip;
        }
        if ((i10 & 2) != 0) {
            str2 = iPv6Lan.prefix;
        }
        if ((i10 & 4) != 0) {
            str3 = iPv6Lan.assignedType;
        }
        return iPv6Lan.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.f28282ip;
    }

    @Nullable
    public final String component2() {
        return this.prefix;
    }

    @Nullable
    public final String component3() {
        return this.assignedType;
    }

    @NotNull
    public final IPv6Lan copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new IPv6Lan(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPv6Lan)) {
            return false;
        }
        IPv6Lan iPv6Lan = (IPv6Lan) obj;
        return f0.g(this.f28282ip, iPv6Lan.f28282ip) && f0.g(this.prefix, iPv6Lan.prefix) && f0.g(this.assignedType, iPv6Lan.assignedType);
    }

    @Nullable
    public final String getAssignedType() {
        return this.assignedType;
    }

    @Nullable
    public final String getIp() {
        return this.f28282ip;
    }

    @Nullable
    public final String getPrefix() {
        return this.prefix;
    }

    public int hashCode() {
        String str = this.f28282ip;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.prefix;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.assignedType;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setAssignedType(@Nullable String str) {
        this.assignedType = str;
    }

    public final void setIp(@Nullable String str) {
        this.f28282ip = str;
    }

    public final void setPrefix(@Nullable String str) {
        this.prefix = str;
    }

    @NotNull
    public String toString() {
        return "IPv6Lan(ip=" + this.f28282ip + ", prefix=" + this.prefix + ", assignedType=" + this.assignedType + ')';
    }
}
