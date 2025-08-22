package com.tplink.apps.data.qos.dpi.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001e\b\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006¢\u0006\u0004\b6\u00107J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\b\u001a\u00020\u0002HÆ\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0003Jj\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u00042\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0018\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003R\"\u0010\u000e\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u0010\u0011\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b/\u0010\u001e\u001a\u0004\b0\u0010 \"\u0004\b)\u0010\"R$\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0003\u00101\u001a\u0004\b\u001d\u0010\n\"\u0004\b/\u00102R$\u0010\u0013\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0005\u00101\u001a\u0004\b3\u0010\n\"\u0004\b#\u00102R*\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00068\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010*\u001a\u0004\b4\u0010,\"\u0004\b5\u0010.¨\u00068"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/b;", "Lcom/tplink/apps/data/qos/dpi/model/d;", "", "i", "", "j", "", "k", "l", "m", "()Ljava/lang/Integer;", "n", "Lcom/tplink/apps/data/qos/dpi/model/c;", "o", "hasSetDpiQos", "dpiCustomModeMaxCount", "mostUsedApps", "enable", "upstreamBandwidth", "downstreamBandwidth", "dpiQosModeInfoList", "p", "(ZILjava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/data/qos/dpi/model/b;", "", "toString", "hashCode", "", "other", "equals", "e", "Z", "s", "()Z", "v", "(Z)V", "f", "I", "r", "()I", "u", "(I)V", "g", "Ljava/util/List;", "t", "()Ljava/util/List;", "w", "(Ljava/util/List;)V", "h", "d", "Ljava/lang/Integer;", "(Ljava/lang/Integer;)V", "c", "a", "b", "<init>", "(ZILjava/util/List;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class b extends d {

    /* renamed from: e  reason: collision with root package name */
    private boolean f28944e;

    /* renamed from: f  reason: collision with root package name */
    private int f28945f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private List<Integer> f28946g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f28947h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private Integer f28948i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private Integer f28949j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private List<c> f28950k;

    public b(boolean z10, int i10, @Nullable List<Integer> list, boolean z11, @Nullable Integer num, @Nullable Integer num2, @Nullable List<c> list2) {
        super(z11, num, num2, list2);
        this.f28944e = z10;
        this.f28945f = i10;
        this.f28946g = list;
        this.f28947h = z11;
        this.f28948i = num;
        this.f28949j = num2;
        this.f28950k = list2;
    }

    public static /* synthetic */ b q(b bVar, boolean z10, int i10, List<Integer> list, boolean z11, Integer num, Integer num2, List<c> list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = bVar.f28944e;
        }
        if ((i11 & 2) != 0) {
            i10 = bVar.f28945f;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            list = bVar.f28946g;
        }
        List<Integer> list3 = list;
        if ((i11 & 8) != 0) {
            z11 = bVar.d();
        }
        boolean z12 = z11;
        if ((i11 & 16) != 0) {
            num = bVar.e();
        }
        Integer num3 = num;
        if ((i11 & 32) != 0) {
            num2 = bVar.c();
        }
        Integer num4 = num2;
        if ((i11 & 64) != 0) {
            list2 = bVar.a();
        }
        return bVar.p(z10, i12, list3, z12, num3, num4, list2);
    }

    @Nullable
    public List<c> a() {
        return this.f28950k;
    }

    public void b(@Nullable List<c> list) {
        this.f28950k = list;
    }

    @Nullable
    public Integer c() {
        return this.f28949j;
    }

    public boolean d() {
        return this.f28947h;
    }

    @Nullable
    public Integer e() {
        return this.f28948i;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28944e == bVar.f28944e && this.f28945f == bVar.f28945f && f0.g(this.f28946g, bVar.f28946g) && d() == bVar.d() && f0.g(e(), bVar.e()) && f0.g(c(), bVar.c()) && f0.g(a(), bVar.a());
    }

    public void f(@Nullable Integer num) {
        this.f28949j = num;
    }

    public void g(boolean z10) {
        this.f28947h = z10;
    }

    public void h(@Nullable Integer num) {
        this.f28948i = num;
    }

    public int hashCode() {
        boolean z10 = this.f28944e;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int hashCode = (((z10 ? 1 : 0) * true) + Integer.hashCode(this.f28945f)) * 31;
        List<Integer> list = this.f28946g;
        int i10 = 0;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        boolean d10 = d();
        if (!d10) {
            z11 = d10;
        }
        int hashCode3 = (((((hashCode2 + (z11 ? 1 : 0)) * 31) + (e() == null ? 0 : e().hashCode())) * 31) + (c() == null ? 0 : c().hashCode())) * 31;
        if (a() != null) {
            i10 = a().hashCode();
        }
        return hashCode3 + i10;
    }

    public final boolean i() {
        return this.f28944e;
    }

    public final int j() {
        return this.f28945f;
    }

    @Nullable
    public final List<Integer> k() {
        return this.f28946g;
    }

    public final boolean l() {
        return d();
    }

    @Nullable
    public final Integer m() {
        return e();
    }

    @Nullable
    public final Integer n() {
        return c();
    }

    @Nullable
    public final List<c> o() {
        return a();
    }

    @NotNull
    public final b p(boolean z10, int i10, @Nullable List<Integer> list, boolean z11, @Nullable Integer num, @Nullable Integer num2, @Nullable List<c> list2) {
        return new b(z10, i10, list, z11, num, num2, list2);
    }

    public final int r() {
        return this.f28945f;
    }

    public final boolean s() {
        return this.f28944e;
    }

    @Nullable
    public final List<Integer> t() {
        return this.f28946g;
    }

    @NotNull
    public String toString() {
        return "DpiQosOverviewInfo(hasSetDpiQos=" + this.f28944e + ", dpiCustomModeMaxCount=" + this.f28945f + ", mostUsedApps=" + this.f28946g + ", enable=" + d() + ", upstreamBandwidth=" + e() + ", downstreamBandwidth=" + c() + ", dpiQosModeInfoList=" + a() + ')';
    }

    public final void u(int i10) {
        this.f28945f = i10;
    }

    public final void v(boolean z10) {
        this.f28944e = z10;
    }

    public final void w(@Nullable List<Integer> list) {
        this.f28946g = list;
    }
}
