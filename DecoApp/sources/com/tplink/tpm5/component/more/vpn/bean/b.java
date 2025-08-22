package com.tplink.tpm5.component.more.vpn.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\u001d\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0004HÆ\u0001J\t\u0010\t\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/tplink/tpm5/component/more/vpn/bean/b;", "", "", "a", "", "b", "key", "value", "c", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "I", "f", "()I", "<init>", "(Ljava/lang/String;I)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f69420a;

    /* renamed from: b  reason: collision with root package name */
    private final int f69421b;

    public b(@NotNull String str, int i10) {
        f0.p(str, "key");
        this.f69420a = str;
        this.f69421b = i10;
    }

    public static /* synthetic */ b d(b bVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bVar.f69420a;
        }
        if ((i11 & 2) != 0) {
            i10 = bVar.f69421b;
        }
        return bVar.c(str, i10);
    }

    @NotNull
    public final String a() {
        return this.f69420a;
    }

    public final int b() {
        return this.f69421b;
    }

    @NotNull
    public final b c(@NotNull String str, int i10) {
        f0.p(str, "key");
        return new b(str, i10);
    }

    @NotNull
    public final String e() {
        return this.f69420a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f69420a, bVar.f69420a) && this.f69421b == bVar.f69421b;
    }

    public final int f() {
        return this.f69421b;
    }

    public int hashCode() {
        return (this.f69420a.hashCode() * 31) + Integer.hashCode(this.f69421b);
    }

    @NotNull
    public String toString() {
        return "VPNOptionBean(key=" + this.f69420a + ", value=" + this.f69421b + ')';
    }
}
