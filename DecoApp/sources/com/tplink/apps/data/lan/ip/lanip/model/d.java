package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J(\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0013R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/d;", "", "", "a", "()Ljava/lang/Boolean;", "b", "rxEnable", "txEnable", "c", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/lan/ip/lanip/model/d;", "", "toString", "", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "e", "g", "(Ljava/lang/Boolean;)V", "f", "h", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28588a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28589b;

    public d() {
        this((Boolean) null, (Boolean) null, 3, (u) null);
    }

    public d(@Nullable Boolean bool, @Nullable Boolean bool2) {
        this.f28588a = bool;
        this.f28589b = bool2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Boolean bool, Boolean bool2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : bool2);
    }

    public static /* synthetic */ d d(d dVar, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = dVar.f28588a;
        }
        if ((i10 & 2) != 0) {
            bool2 = dVar.f28589b;
        }
        return dVar.c(bool, bool2);
    }

    @Nullable
    public final Boolean a() {
        return this.f28588a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28589b;
    }

    @NotNull
    public final d c(@Nullable Boolean bool, @Nullable Boolean bool2) {
        return new d(bool, bool2);
    }

    @Nullable
    public final Boolean e() {
        return this.f28588a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f28588a, dVar.f28588a) && f0.g(this.f28589b, dVar.f28589b);
    }

    @Nullable
    public final Boolean f() {
        return this.f28589b;
    }

    public final void g(@Nullable Boolean bool) {
        this.f28588a = bool;
    }

    public final void h(@Nullable Boolean bool) {
        this.f28589b = bool;
    }

    public int hashCode() {
        Boolean bool = this.f28588a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f28589b;
        if (bool2 != null) {
            i10 = bool2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "LanFlowControlInfo(rxEnable=" + this.f28588a + ", txEnable=" + this.f28589b + ')';
    }
}
