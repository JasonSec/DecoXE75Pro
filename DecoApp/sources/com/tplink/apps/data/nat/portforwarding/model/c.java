package com.tplink.apps.data.nat.portforwarding.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0005j\b\u0012\u0004\u0012\u00020\n`\u0007¢\u0006\u0004\b\"\u0010#J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u001d\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J\u0019\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0005j\b\u0012\u0004\u0012\u00020\n`\u0007HÆ\u0003Jr\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0005j\b\u0012\u0004\u0012\u00020\n`\u0007HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0004R6\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR6\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR2\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\n0\u0005j\b\u0012\u0004\u0012\u00020\n`\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001d¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/c;", "", "", "a", "()Ljava/lang/Integer;", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "c", "Lcom/tplink/apps/data/nat/portforwarding/model/PortForwardingInfo;", "d", "maxCount", "supportAddressTypeList", "externalPortFormatSupportList", "portForwardingList", "e", "(Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)Lcom/tplink/apps/data/nat/portforwarding/model/c;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "h", "Ljava/util/ArrayList;", "j", "()Ljava/util/ArrayList;", "m", "(Ljava/util/ArrayList;)V", "g", "k", "i", "l", "<init>", "(Ljava/lang/Integer;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Integer f28636a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<String> f28637b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ArrayList<String> f28638c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private ArrayList<PortForwardingInfo> f28639d;

    public c() {
        this((Integer) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (u) null);
    }

    public c(@Nullable Integer num, @Nullable ArrayList<String> arrayList, @Nullable ArrayList<String> arrayList2, @NotNull ArrayList<PortForwardingInfo> arrayList3) {
        f0.p(arrayList3, "portForwardingList");
        this.f28636a = num;
        this.f28637b = arrayList;
        this.f28638c = arrayList2;
        this.f28639d = arrayList3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Integer num, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i10, u uVar) {
        this((i10 & 1) != 0 ? 16 : num, (i10 & 2) != 0 ? new ArrayList() : arrayList, (i10 & 4) != 0 ? new ArrayList() : arrayList2, (i10 & 8) != 0 ? new ArrayList() : arrayList3);
    }

    public static /* synthetic */ c f(c cVar, Integer num, ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<PortForwardingInfo> arrayList3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cVar.f28636a;
        }
        if ((i10 & 2) != 0) {
            arrayList = cVar.f28637b;
        }
        if ((i10 & 4) != 0) {
            arrayList2 = cVar.f28638c;
        }
        if ((i10 & 8) != 0) {
            arrayList3 = cVar.f28639d;
        }
        return cVar.e(num, arrayList, arrayList2, arrayList3);
    }

    @Nullable
    public final Integer a() {
        return this.f28636a;
    }

    @Nullable
    public final ArrayList<String> b() {
        return this.f28637b;
    }

    @Nullable
    public final ArrayList<String> c() {
        return this.f28638c;
    }

    @NotNull
    public final ArrayList<PortForwardingInfo> d() {
        return this.f28639d;
    }

    @NotNull
    public final c e(@Nullable Integer num, @Nullable ArrayList<String> arrayList, @Nullable ArrayList<String> arrayList2, @NotNull ArrayList<PortForwardingInfo> arrayList3) {
        f0.p(arrayList3, "portForwardingList");
        return new c(num, arrayList, arrayList2, arrayList3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28636a, cVar.f28636a) && f0.g(this.f28637b, cVar.f28637b) && f0.g(this.f28638c, cVar.f28638c) && f0.g(this.f28639d, cVar.f28639d);
    }

    @Nullable
    public final ArrayList<String> g() {
        return this.f28638c;
    }

    @Nullable
    public final Integer h() {
        return this.f28636a;
    }

    public int hashCode() {
        Integer num = this.f28636a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        ArrayList<String> arrayList = this.f28637b;
        int hashCode2 = (hashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        ArrayList<String> arrayList2 = this.f28638c;
        if (arrayList2 != null) {
            i10 = arrayList2.hashCode();
        }
        return ((hashCode2 + i10) * 31) + this.f28639d.hashCode();
    }

    @NotNull
    public final ArrayList<PortForwardingInfo> i() {
        return this.f28639d;
    }

    @Nullable
    public final ArrayList<String> j() {
        return this.f28637b;
    }

    public final void k(@Nullable ArrayList<String> arrayList) {
        this.f28638c = arrayList;
    }

    public final void l(@NotNull ArrayList<PortForwardingInfo> arrayList) {
        f0.p(arrayList, "<set-?>");
        this.f28639d = arrayList;
    }

    public final void m(@Nullable ArrayList<String> arrayList) {
        this.f28637b = arrayList;
    }

    @NotNull
    public String toString() {
        return "PortForwardingInfoList(maxCount=" + this.f28636a + ", supportAddressTypeList=" + this.f28637b + ", externalPortFormatSupportList=" + this.f28638c + ", portForwardingList=" + this.f28639d + ')';
    }
}
