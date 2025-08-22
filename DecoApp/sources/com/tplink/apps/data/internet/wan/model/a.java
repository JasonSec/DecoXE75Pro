package com.tplink.apps.data.internet.wan.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001J\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012\"\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/a;", "", "", "a", "b", "", "c", "mac", "mixedName", "iconResource", "d", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "h", "j", "(Ljava/lang/String;)V", "I", "f", "()I", "i", "(I)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "internet_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28316a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f28317b;

    /* renamed from: c  reason: collision with root package name */
    private int f28318c;

    public a(@NotNull String str, @NotNull String str2, int i10) {
        f0.p(str, "mac");
        f0.p(str2, "mixedName");
        this.f28316a = str;
        this.f28317b = str2;
        this.f28318c = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, i10);
    }

    public static /* synthetic */ a e(a aVar, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = aVar.f28316a;
        }
        if ((i11 & 2) != 0) {
            str2 = aVar.f28317b;
        }
        if ((i11 & 4) != 0) {
            i10 = aVar.f28318c;
        }
        return aVar.d(str, str2, i10);
    }

    @NotNull
    public final String a() {
        return this.f28316a;
    }

    @NotNull
    public final String b() {
        return this.f28317b;
    }

    public final int c() {
        return this.f28318c;
    }

    @NotNull
    public final a d(@NotNull String str, @NotNull String str2, int i10) {
        f0.p(str, "mac");
        f0.p(str2, "mixedName");
        return new a(str, str2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28316a, aVar.f28316a) && f0.g(this.f28317b, aVar.f28317b) && this.f28318c == aVar.f28318c;
    }

    public final int f() {
        return this.f28318c;
    }

    @NotNull
    public final String g() {
        return this.f28316a;
    }

    @NotNull
    public final String h() {
        return this.f28317b;
    }

    public int hashCode() {
        return (((this.f28316a.hashCode() * 31) + this.f28317b.hashCode()) * 31) + Integer.hashCode(this.f28318c);
    }

    public final void i(int i10) {
        this.f28318c = i10;
    }

    public final void j(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28317b = str;
    }

    @NotNull
    public String toString() {
        return "Client(mac=" + this.f28316a + ", mixedName=" + this.f28317b + ", iconResource=" + this.f28318c + ')';
    }
}
