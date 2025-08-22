package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J!\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/h;", "", "", "a", "b", "securityType", "securityState", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class h {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29071a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29072b;

    @JvmOverloads
    public h() {
        this((String) null, (String) null, 3, (u) null);
    }

    @JvmOverloads
    public h(@Nullable String str) {
        this(str, (String) null, 2, (u) null);
    }

    @JvmOverloads
    public h(@Nullable String str, @Nullable String str2) {
        this.f29071a = str;
        this.f29072b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ h d(h hVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = hVar.f29071a;
        }
        if ((i10 & 2) != 0) {
            str2 = hVar.f29072b;
        }
        return hVar.c(str, str2);
    }

    @Nullable
    public final String a() {
        return this.f29071a;
    }

    @Nullable
    public final String b() {
        return this.f29072b;
    }

    @NotNull
    public final h c(@Nullable String str, @Nullable String str2) {
        return new h(str, str2);
    }

    @Nullable
    public final String e() {
        return this.f29072b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return f0.g(this.f29071a, hVar.f29071a) && f0.g(this.f29072b, hVar.f29072b);
    }

    @Nullable
    public final String f() {
        return this.f29071a;
    }

    public int hashCode() {
        String str = this.f29071a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f29072b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "NetworkSecurityDetail(securityType=" + this.f29071a + ", securityState=" + this.f29072b + ')';
    }
}
