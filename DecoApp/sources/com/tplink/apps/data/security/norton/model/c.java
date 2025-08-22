package com.tplink.apps.data.security.norton.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/c;", "", "", "a", "b", "c", "oui", "vendor", "vendorAddress", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "g", "h", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29185a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29186b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29187c;

    public c(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, "oui");
        this.f29185a = str;
        this.f29186b = str2;
        this.f29187c = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(String str, String str2, String str3, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ c e(c cVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f29185a;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.f29186b;
        }
        if ((i10 & 4) != 0) {
            str3 = cVar.f29187c;
        }
        return cVar.d(str, str2, str3);
    }

    @NotNull
    public final String a() {
        return this.f29185a;
    }

    @Nullable
    public final String b() {
        return this.f29186b;
    }

    @Nullable
    public final String c() {
        return this.f29187c;
    }

    @NotNull
    public final c d(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, "oui");
        return new c(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f29185a, cVar.f29185a) && f0.g(this.f29186b, cVar.f29186b) && f0.g(this.f29187c, cVar.f29187c);
    }

    @NotNull
    public final String f() {
        return this.f29185a;
    }

    @Nullable
    public final String g() {
        return this.f29186b;
    }

    @Nullable
    public final String h() {
        return this.f29187c;
    }

    public int hashCode() {
        int hashCode = this.f29185a.hashCode() * 31;
        String str = this.f29186b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29187c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "MacLookupBean(oui=" + this.f29185a + ", vendor=" + this.f29186b + ", vendorAddress=" + this.f29187c + ')';
    }
}
