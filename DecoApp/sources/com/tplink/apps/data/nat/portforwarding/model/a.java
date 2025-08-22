package com.tplink.apps.data.nat.portforwarding.model;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J1\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u001a\u0010\u0014¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/a;", "", "", "a", "b", "c", "d", "ip", "name", "clientType", "mac", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "j", "l", "(Ljava/lang/String;)V", "g", "k", "i", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f28630a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f28631b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private String f28632c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f28633d;

    public a() {
        this((String) null, (String) null, (String) null, (String) null, 15, (u) null);
    }

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "name");
        f0.p(str3, "clientType");
        f0.p(str4, "mac");
        this.f28630a = str;
        this.f28631b = str2;
        this.f28632c = str3;
        this.f28633d = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, String str3, String str4, int i10, u uVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }

    public static /* synthetic */ a f(a aVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f28630a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f28631b;
        }
        if ((i10 & 4) != 0) {
            str3 = aVar.f28632c;
        }
        if ((i10 & 8) != 0) {
            str4 = aVar.f28633d;
        }
        return aVar.e(str, str2, str3, str4);
    }

    @NotNull
    public final String a() {
        return this.f28630a;
    }

    @NotNull
    public final String b() {
        return this.f28631b;
    }

    @NotNull
    public final String c() {
        return this.f28632c;
    }

    @NotNull
    public final String d() {
        return this.f28633d;
    }

    @NotNull
    public final a e(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        f0.p(str2, "name");
        f0.p(str3, "clientType");
        f0.p(str4, "mac");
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
        return f0.g(this.f28630a, aVar.f28630a) && f0.g(this.f28631b, aVar.f28631b) && f0.g(this.f28632c, aVar.f28632c) && f0.g(this.f28633d, aVar.f28633d);
    }

    @NotNull
    public final String g() {
        return this.f28632c;
    }

    @NotNull
    public final String h() {
        return this.f28630a;
    }

    public int hashCode() {
        return (((((this.f28630a.hashCode() * 31) + this.f28631b.hashCode()) * 31) + this.f28632c.hashCode()) * 31) + this.f28633d.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f28633d;
    }

    @NotNull
    public final String j() {
        return this.f28631b;
    }

    public final void k(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28632c = str;
    }

    public final void l(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28631b = str;
    }

    @NotNull
    public String toString() {
        return "Client(ip=" + this.f28630a + ", name=" + this.f28631b + ", clientType=" + this.f28632c + ", mac=" + this.f28633d + ')';
    }
}
