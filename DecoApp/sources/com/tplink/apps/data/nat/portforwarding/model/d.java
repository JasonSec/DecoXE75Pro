package com.tplink.apps.data.nat.portforwarding.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J(\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000b\u001a\u00020\u0005HÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0004\"\u0004\b\u0012\u0010\u0013R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/d;", "", "", "a", "()Ljava/lang/Integer;", "", "b", "errorCode", "portForwardingId", "c", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/apps/data/nat/portforwarding/model/d;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "e", "g", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "(Ljava/lang/String;)V", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Integer f28640a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28641b;

    public d(@Nullable Integer num, @Nullable String str) {
        this.f28640a = num;
        this.f28641b = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Integer num, String str, int i10, u uVar) {
        this(num, (i10 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ d d(d dVar, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = dVar.f28640a;
        }
        if ((i10 & 2) != 0) {
            str = dVar.f28641b;
        }
        return dVar.c(num, str);
    }

    @Nullable
    public final Integer a() {
        return this.f28640a;
    }

    @Nullable
    public final String b() {
        return this.f28641b;
    }

    @NotNull
    public final d c(@Nullable Integer num, @Nullable String str) {
        return new d(num, str);
    }

    @Nullable
    public final Integer e() {
        return this.f28640a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f28640a, dVar.f28640a) && f0.g(this.f28641b, dVar.f28641b);
    }

    @Nullable
    public final String f() {
        return this.f28641b;
    }

    public final void g(@Nullable Integer num) {
        this.f28640a = num;
    }

    public final void h(@Nullable String str) {
        this.f28641b = str;
    }

    public int hashCode() {
        Integer num = this.f28640a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f28641b;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "PortForwardingRequestResult(errorCode=" + this.f28640a + ", portForwardingId=" + this.f28641b + ')';
    }
}
