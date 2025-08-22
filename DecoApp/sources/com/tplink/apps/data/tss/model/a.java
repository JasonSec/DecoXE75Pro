package com.tplink.apps.data.tss.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0005\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0002HÆ\u0003J;\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u0002HÆ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/tss/model/a;", "", "", "a", "b", "c", "d", "e", "brandType", "deviceType", "deviceModel", "countryCode", "hardwareVer", "f", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "k", "j", "i", "l", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29358a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f29359b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final String f29360c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f29361d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String f29362e;

    public a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        f0.p(str4, "countryCode");
        f0.p(str5, "hardwareVer");
        this.f29358a = str;
        this.f29359b = str2;
        this.f29360c = str3;
        this.f29361d = str4;
        this.f29362e = str5;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, int i10, u uVar) {
        this(str, str2, str3, (i10 & 8) != 0 ? "" : str4, (i10 & 16) != 0 ? "" : str5);
    }

    public static /* synthetic */ a g(a aVar, String str, String str2, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f29358a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f29359b;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = aVar.f29360c;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = aVar.f29361d;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = aVar.f29362e;
        }
        return aVar.f(str, str6, str7, str8, str5);
    }

    @NotNull
    public final String a() {
        return this.f29358a;
    }

    @NotNull
    public final String b() {
        return this.f29359b;
    }

    @NotNull
    public final String c() {
        return this.f29360c;
    }

    @NotNull
    public final String d() {
        return this.f29361d;
    }

    @NotNull
    public final String e() {
        return this.f29362e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f29358a, aVar.f29358a) && f0.g(this.f29359b, aVar.f29359b) && f0.g(this.f29360c, aVar.f29360c) && f0.g(this.f29361d, aVar.f29361d) && f0.g(this.f29362e, aVar.f29362e);
    }

    @NotNull
    public final a f(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        f0.p(str, "brandType");
        f0.p(str2, "deviceType");
        f0.p(str3, "deviceModel");
        f0.p(str4, "countryCode");
        f0.p(str5, "hardwareVer");
        return new a(str, str2, str3, str4, str5);
    }

    @NotNull
    public final String h() {
        return this.f29358a;
    }

    public int hashCode() {
        return (((((((this.f29358a.hashCode() * 31) + this.f29359b.hashCode()) * 31) + this.f29360c.hashCode()) * 31) + this.f29361d.hashCode()) * 31) + this.f29362e.hashCode();
    }

    @NotNull
    public final String i() {
        return this.f29361d;
    }

    @NotNull
    public final String j() {
        return this.f29360c;
    }

    @NotNull
    public final String k() {
        return this.f29359b;
    }

    @NotNull
    public final String l() {
        return this.f29362e;
    }

    @NotNull
    public String toString() {
        return "DeviceInfo(brandType=" + this.f29358a + ", deviceType=" + this.f29359b + ", deviceModel=" + this.f29360c + ", countryCode=" + this.f29361d + ", hardwareVer=" + this.f29362e + ')';
    }
}
