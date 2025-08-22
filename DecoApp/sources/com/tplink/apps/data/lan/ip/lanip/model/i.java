package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0003J4\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0005HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0004\"\u0004\b\u0014\u0010\u0015R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/i;", "", "", "a", "()Ljava/lang/Boolean;", "", "b", "c", "secondIpEnable", "secondLanIp", "secondSubnetMask", "d", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/apps/data/lan/ip/lanip/model/i;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "f", "i", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "h", "k", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28614a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28615b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28616c;

    public i() {
        this((Boolean) null, (String) null, (String) null, 7, (u) null);
    }

    public i(@Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
        this.f28614a = bool;
        this.f28615b = str;
        this.f28616c = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Boolean bool, String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2);
    }

    public static /* synthetic */ i e(i iVar, Boolean bool, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = iVar.f28614a;
        }
        if ((i10 & 2) != 0) {
            str = iVar.f28615b;
        }
        if ((i10 & 4) != 0) {
            str2 = iVar.f28616c;
        }
        return iVar.d(bool, str, str2);
    }

    @Nullable
    public final Boolean a() {
        return this.f28614a;
    }

    @Nullable
    public final String b() {
        return this.f28615b;
    }

    @Nullable
    public final String c() {
        return this.f28616c;
    }

    @NotNull
    public final i d(@Nullable Boolean bool, @Nullable String str, @Nullable String str2) {
        return new i(bool, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return f0.g(this.f28614a, iVar.f28614a) && f0.g(this.f28615b, iVar.f28615b) && f0.g(this.f28616c, iVar.f28616c);
    }

    @Nullable
    public final Boolean f() {
        return this.f28614a;
    }

    @Nullable
    public final String g() {
        return this.f28615b;
    }

    @Nullable
    public final String h() {
        return this.f28616c;
    }

    public int hashCode() {
        Boolean bool = this.f28614a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f28615b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f28616c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void i(@Nullable Boolean bool) {
        this.f28614a = bool;
    }

    public final void j(@Nullable String str) {
        this.f28615b = str;
    }

    public final void k(@Nullable String str) {
        this.f28616c = str;
    }

    @NotNull
    public String toString() {
        return "SecondIp(secondIpEnable=" + this.f28614a + ", secondLanIp=" + this.f28615b + ", secondSubnetMask=" + this.f28616c + ')';
    }
}
