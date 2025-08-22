package com.tplink.apps.data.nat.porttriggering.model;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J:\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004\"\u0004\b\u0015\u0010\u0016R6\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/nat/porttriggering/model/c;", "", "", "a", "()Ljava/lang/Integer;", "Ljava/util/ArrayList;", "Lcom/tplink/apps/data/nat/porttriggering/model/PortTriggeringInfo;", "Lkotlin/collections/ArrayList;", "b", "maxCount", "portTriggeringList", "c", "(Ljava/lang/Integer;Ljava/util/ArrayList;)Lcom/tplink/apps/data/nat/porttriggering/model/c;", "", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "e", "g", "(Ljava/lang/Integer;)V", "Ljava/util/ArrayList;", "f", "()Ljava/util/ArrayList;", "h", "(Ljava/util/ArrayList;)V", "<init>", "(Ljava/lang/Integer;Ljava/util/ArrayList;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Integer f28663a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<PortTriggeringInfo> f28664b;

    public c() {
        this((Integer) null, (ArrayList) null, 3, (u) null);
    }

    public c(@Nullable Integer num, @Nullable ArrayList<PortTriggeringInfo> arrayList) {
        this.f28663a = num;
        this.f28664b = arrayList;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(Integer num, ArrayList arrayList, int i10, u uVar) {
        this((i10 & 1) != 0 ? 16 : num, (i10 & 2) != 0 ? null : arrayList);
    }

    public static /* synthetic */ c d(c cVar, Integer num, ArrayList<PortTriggeringInfo> arrayList, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = cVar.f28663a;
        }
        if ((i10 & 2) != 0) {
            arrayList = cVar.f28664b;
        }
        return cVar.c(num, arrayList);
    }

    @Nullable
    public final Integer a() {
        return this.f28663a;
    }

    @Nullable
    public final ArrayList<PortTriggeringInfo> b() {
        return this.f28664b;
    }

    @NotNull
    public final c c(@Nullable Integer num, @Nullable ArrayList<PortTriggeringInfo> arrayList) {
        return new c(num, arrayList);
    }

    @Nullable
    public final Integer e() {
        return this.f28663a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28663a, cVar.f28663a) && f0.g(this.f28664b, cVar.f28664b);
    }

    @Nullable
    public final ArrayList<PortTriggeringInfo> f() {
        return this.f28664b;
    }

    public final void g(@Nullable Integer num) {
        this.f28663a = num;
    }

    public final void h(@Nullable ArrayList<PortTriggeringInfo> arrayList) {
        this.f28664b = arrayList;
    }

    public int hashCode() {
        Integer num = this.f28663a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        ArrayList<PortTriggeringInfo> arrayList = this.f28664b;
        if (arrayList != null) {
            i10 = arrayList.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "PortTriggeringInfoList(maxCount=" + this.f28663a + ", portTriggeringList=" + this.f28664b + ')';
    }
}
