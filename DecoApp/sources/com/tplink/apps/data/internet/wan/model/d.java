package com.tplink.apps.data.internet.wan.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/d;", "", "Lcom/tplink/apps/data/internet/wan/model/b;", "a", "Lcom/tplink/apps/data/internet/wan/model/c;", "b", "ipv4Detail", "iPv6Detail", "c", "", "toString", "", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/internet/wan/model/b;", "f", "()Lcom/tplink/apps/data/internet/wan/model/b;", "h", "(Lcom/tplink/apps/data/internet/wan/model/b;)V", "Lcom/tplink/apps/data/internet/wan/model/c;", "e", "()Lcom/tplink/apps/data/internet/wan/model/c;", "g", "(Lcom/tplink/apps/data/internet/wan/model/c;)V", "<init>", "(Lcom/tplink/apps/data/internet/wan/model/b;Lcom/tplink/apps/data/internet/wan/model/c;)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private b f28330a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private c f28331b;

    public d() {
        this((b) null, (c) null, 3, (u) null);
    }

    public d(@Nullable b bVar, @Nullable c cVar) {
        this.f28330a = bVar;
        this.f28331b = cVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(b bVar, c cVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bVar, (i10 & 2) != 0 ? null : cVar);
    }

    public static /* synthetic */ d d(d dVar, b bVar, c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bVar = dVar.f28330a;
        }
        if ((i10 & 2) != 0) {
            cVar = dVar.f28331b;
        }
        return dVar.c(bVar, cVar);
    }

    @Nullable
    public final b a() {
        return this.f28330a;
    }

    @Nullable
    public final c b() {
        return this.f28331b;
    }

    @NotNull
    public final d c(@Nullable b bVar, @Nullable c cVar) {
        return new d(bVar, cVar);
    }

    @Nullable
    public final c e() {
        return this.f28331b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f28330a, dVar.f28330a) && f0.g(this.f28331b, dVar.f28331b);
    }

    @Nullable
    public final b f() {
        return this.f28330a;
    }

    public final void g(@Nullable c cVar) {
        this.f28331b = cVar;
    }

    public final void h(@Nullable b bVar) {
        this.f28330a = bVar;
    }

    public int hashCode() {
        b bVar = this.f28330a;
        int i10 = 0;
        int hashCode = (bVar == null ? 0 : bVar.hashCode()) * 31;
        c cVar = this.f28331b;
        if (cVar != null) {
            i10 = cVar.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "InternetConnectionInfo(ipv4Detail=" + this.f28330a + ", iPv6Detail=" + this.f28331b + ')';
    }
}
