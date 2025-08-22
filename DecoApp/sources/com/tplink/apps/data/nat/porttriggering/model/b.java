package com.tplink.apps.data.nat.porttriggering.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0004J(\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000b\u001a\u00020\nHÖ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0004R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0015"}, d2 = {"Lcom/tplink/apps/data/nat/porttriggering/model/b;", "", "", "a", "()Ljava/lang/Integer;", "b", "ip", "subnetMask", "c", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/data/nat/porttriggering/model/b;", "", "toString", "hashCode", "other", "", "equals", "Ljava/lang/Integer;", "e", "f", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Integer f28661a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Integer f28662b;

    public b() {
        this((Integer) null, (Integer) null, 3, (u) null);
    }

    public b(@Nullable Integer num, @Nullable Integer num2) {
        this.f28661a = num;
        this.f28662b = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Integer num, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : num2);
    }

    public static /* synthetic */ b d(b bVar, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = bVar.f28661a;
        }
        if ((i10 & 2) != 0) {
            num2 = bVar.f28662b;
        }
        return bVar.c(num, num2);
    }

    @Nullable
    public final Integer a() {
        return this.f28661a;
    }

    @Nullable
    public final Integer b() {
        return this.f28662b;
    }

    @NotNull
    public final b c(@Nullable Integer num, @Nullable Integer num2) {
        return new b(num, num2);
    }

    @Nullable
    public final Integer e() {
        return this.f28661a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28661a, bVar.f28661a) && f0.g(this.f28662b, bVar.f28662b);
    }

    @Nullable
    public final Integer f() {
        return this.f28662b;
    }

    public int hashCode() {
        Integer num = this.f28661a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.f28662b;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "LanIpInfo(ip=" + this.f28661a + ", subnetMask=" + this.f28662b + ')';
    }
}
