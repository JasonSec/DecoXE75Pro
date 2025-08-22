package com.tplink.apps.data.advanced.more.afc.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0018\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b$\u0010%J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0003J=\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006HÆ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001d\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!¨\u0006&"}, d2 = {"Lcom/tplink/apps/data/advanced/more/afc/model/c;", "", "", "a", "", "b", "", "c", "d", "channel", "auto", "afcChannelList", "supportChannelList", "e", "", "toString", "hashCode", "other", "equals", "I", "i", "()I", "m", "(I)V", "Z", "h", "()Z", "l", "(Z)V", "Ljava/util/List;", "g", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "j", "n", "<init>", "(IZLjava/util/List;Ljava/util/List;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private int f28141a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f28142b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private List<Integer> f28143c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private List<Integer> f28144d;

    public c(int i10, boolean z10, @NotNull List<Integer> list, @NotNull List<Integer> list2) {
        f0.p(list, "afcChannelList");
        f0.p(list2, "supportChannelList");
        this.f28141a = i10;
        this.f28142b = z10;
        this.f28143c = list;
        this.f28144d = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, boolean z10, List list, List list2, int i11, u uVar) {
        this(i10, (i11 & 2) != 0 ? false : z10, list, list2);
    }

    public static /* synthetic */ c f(c cVar, int i10, boolean z10, List<Integer> list, List<Integer> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cVar.f28141a;
        }
        if ((i11 & 2) != 0) {
            z10 = cVar.f28142b;
        }
        if ((i11 & 4) != 0) {
            list = cVar.f28143c;
        }
        if ((i11 & 8) != 0) {
            list2 = cVar.f28144d;
        }
        return cVar.e(i10, z10, list, list2);
    }

    public final int a() {
        return this.f28141a;
    }

    public final boolean b() {
        return this.f28142b;
    }

    @NotNull
    public final List<Integer> c() {
        return this.f28143c;
    }

    @NotNull
    public final List<Integer> d() {
        return this.f28144d;
    }

    @NotNull
    public final c e(int i10, boolean z10, @NotNull List<Integer> list, @NotNull List<Integer> list2) {
        f0.p(list, "afcChannelList");
        f0.p(list2, "supportChannelList");
        return new c(i10, z10, list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f28141a == cVar.f28141a && this.f28142b == cVar.f28142b && f0.g(this.f28143c, cVar.f28143c) && f0.g(this.f28144d, cVar.f28144d);
    }

    @NotNull
    public final List<Integer> g() {
        return this.f28143c;
    }

    public final boolean h() {
        return this.f28142b;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f28141a) * 31;
        boolean z10 = this.f28142b;
        if (z10) {
            z10 = true;
        }
        return ((((hashCode + (z10 ? 1 : 0)) * 31) + this.f28143c.hashCode()) * 31) + this.f28144d.hashCode();
    }

    public final int i() {
        return this.f28141a;
    }

    @NotNull
    public final List<Integer> j() {
        return this.f28144d;
    }

    public final void k(@NotNull List<Integer> list) {
        f0.p(list, "<set-?>");
        this.f28143c = list;
    }

    public final void l(boolean z10) {
        this.f28142b = z10;
    }

    public final void m(int i10) {
        this.f28141a = i10;
    }

    public final void n(@NotNull List<Integer> list) {
        f0.p(list, "<set-?>");
        this.f28144d = list;
    }

    @NotNull
    public String toString() {
        return "ChannelInfoBean(channel=" + this.f28141a + ", auto=" + this.f28142b + ", afcChannelList=" + this.f28143c + ", supportChannelList=" + this.f28144d + ')';
    }
}
