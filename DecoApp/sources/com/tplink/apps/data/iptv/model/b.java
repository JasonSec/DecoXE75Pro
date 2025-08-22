package com.tplink.apps.data.iptv.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0004\b&\u0010'J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0003JF\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\u001eR$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\u001eR*\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006("}, d2 = {"Lcom/tplink/apps/data/iptv/model/b;", "", "Lcom/tplink/apps/data/iptv/model/PortItem;", "a", "", "b", "()Ljava/lang/Integer;", "c", "", "d", "uplinkPort", "maxPort", "wanPort", "ports", "e", "(Lcom/tplink/apps/data/iptv/model/PortItem;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/apps/data/iptv/model/b;", "", "toString", "hashCode", "other", "", "equals", "Lcom/tplink/apps/data/iptv/model/PortItem;", "i", "()Lcom/tplink/apps/data/iptv/model/PortItem;", "m", "(Lcom/tplink/apps/data/iptv/model/PortItem;)V", "Ljava/lang/Integer;", "g", "k", "(Ljava/lang/Integer;)V", "j", "n", "Ljava/util/List;", "h", "()Ljava/util/List;", "l", "(Ljava/util/List;)V", "<init>", "(Lcom/tplink/apps/data/iptv/model/PortItem;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "iptv_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private PortItem f28531a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f28532b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28533c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private List<PortItem> f28534d;

    public b() {
        this((PortItem) null, (Integer) null, (Integer) null, (List) null, 15, (u) null);
    }

    public b(@Nullable PortItem portItem, @Nullable Integer num, @Nullable Integer num2, @Nullable List<PortItem> list) {
        this.f28531a = portItem;
        this.f28532b = num;
        this.f28533c = num2;
        this.f28534d = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(PortItem portItem, Integer num, Integer num2, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : portItem, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : list);
    }

    public static /* synthetic */ b f(b bVar, PortItem portItem, Integer num, Integer num2, List<PortItem> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            portItem = bVar.f28531a;
        }
        if ((i10 & 2) != 0) {
            num = bVar.f28532b;
        }
        if ((i10 & 4) != 0) {
            num2 = bVar.f28533c;
        }
        if ((i10 & 8) != 0) {
            list = bVar.f28534d;
        }
        return bVar.e(portItem, num, num2, list);
    }

    @Nullable
    public final PortItem a() {
        return this.f28531a;
    }

    @Nullable
    public final Integer b() {
        return this.f28532b;
    }

    @Nullable
    public final Integer c() {
        return this.f28533c;
    }

    @Nullable
    public final List<PortItem> d() {
        return this.f28534d;
    }

    @NotNull
    public final b e(@Nullable PortItem portItem, @Nullable Integer num, @Nullable Integer num2, @Nullable List<PortItem> list) {
        return new b(portItem, num, num2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28531a, bVar.f28531a) && f0.g(this.f28532b, bVar.f28532b) && f0.g(this.f28533c, bVar.f28533c) && f0.g(this.f28534d, bVar.f28534d);
    }

    @Nullable
    public final Integer g() {
        return this.f28532b;
    }

    @Nullable
    public final List<PortItem> h() {
        return this.f28534d;
    }

    public int hashCode() {
        PortItem portItem = this.f28531a;
        int i10 = 0;
        int hashCode = (portItem == null ? 0 : portItem.hashCode()) * 31;
        Integer num = this.f28532b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f28533c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<PortItem> list = this.f28534d;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final PortItem i() {
        return this.f28531a;
    }

    @Nullable
    public final Integer j() {
        return this.f28533c;
    }

    public final void k(@Nullable Integer num) {
        this.f28532b = num;
    }

    public final void l(@Nullable List<PortItem> list) {
        this.f28534d = list;
    }

    public final void m(@Nullable PortItem portItem) {
        this.f28531a = portItem;
    }

    public final void n(@Nullable Integer num) {
        this.f28533c = num;
    }

    @NotNull
    public String toString() {
        return "IPTVPortInfo(uplinkPort=" + this.f28531a + ", maxPort=" + this.f28532b + ", wanPort=" + this.f28533c + ", ports=" + this.f28534d + ')';
    }
}
