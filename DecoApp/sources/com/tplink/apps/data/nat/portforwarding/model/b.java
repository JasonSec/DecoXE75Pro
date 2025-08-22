package com.tplink.apps.data.nat.portforwarding.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u001d\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001J\t\u0010\t\u001a\u00020\bHÖ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/b;", "", "", "a", "b", "ip", "subnetMask", "c", "", "toString", "hashCode", "other", "", "equals", "I", "e", "()I", "f", "<init>", "(II)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f28634a;

    /* renamed from: b  reason: collision with root package name */
    private final int f28635b;

    public b(int i10, int i11) {
        this.f28634a = i10;
        this.f28635b = i11;
    }

    public static /* synthetic */ b d(b bVar, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = bVar.f28634a;
        }
        if ((i12 & 2) != 0) {
            i11 = bVar.f28635b;
        }
        return bVar.c(i10, i11);
    }

    public final int a() {
        return this.f28634a;
    }

    public final int b() {
        return this.f28635b;
    }

    @NotNull
    public final b c(int i10, int i11) {
        return new b(i10, i11);
    }

    public final int e() {
        return this.f28634a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f28634a == bVar.f28634a && this.f28635b == bVar.f28635b;
    }

    public final int f() {
        return this.f28635b;
    }

    public int hashCode() {
        return (Integer.hashCode(this.f28634a) * 31) + Integer.hashCode(this.f28635b);
    }

    @NotNull
    public String toString() {
        return "LanIpInfo(ip=" + this.f28634a + ", subnetMask=" + this.f28635b + ')';
    }
}
