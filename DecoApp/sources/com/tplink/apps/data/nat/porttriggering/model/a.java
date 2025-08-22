package com.tplink.apps.data.nat.porttriggering.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/nat/porttriggering/model/a;", "", "", "a", "b", "c", "d", "ip", "name", "clientType", "mac", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "j", "l", "(Ljava/lang/String;)V", "g", "k", "i", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f28657a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28658b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28659c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f28660d;

    public a() {
        this((String) null, (String) null, (String) null, (String) null, 15, (u) null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f28657a = str;
        this.f28658b = str2;
        this.f28659c = str3;
        this.f28660d = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ a f(a aVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f28657a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f28658b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f28659c;
        }
        if ((i10 & 8) != 0) {
            str4 = aVar.f28660d;
        }
        return aVar.e(str, str2, str3, str4);
    }

    @Nullable
    public final String a() {
        return this.f28657a;
    }

    @Nullable
    public final String b() {
        return this.f28658b;
    }

    @Nullable
    public final String c() {
        return this.f28659c;
    }

    @Nullable
    public final String d() {
        return this.f28660d;
    }

    @NotNull
    public final a e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new a(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28657a, aVar.f28657a) && f0.g(this.f28658b, aVar.f28658b) && f0.g(this.f28659c, aVar.f28659c) && f0.g(this.f28660d, aVar.f28660d);
    }

    @Nullable
    public final String g() {
        return this.f28659c;
    }

    @Nullable
    public final String h() {
        return this.f28657a;
    }

    public int hashCode() {
        String str = this.f28657a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28658b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f28659c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f28660d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f28660d;
    }

    @Nullable
    public final String j() {
        return this.f28658b;
    }

    public final void k(@Nullable String str) {
        this.f28659c = str;
    }

    public final void l(@Nullable String str) {
        this.f28658b = str;
    }

    @NotNull
    public String toString() {
        return "Client(ip=" + this.f28657a + ", name=" + this.f28658b + ", clientType=" + this.f28659c + ", mac=" + this.f28660d + ')';
    }
}
