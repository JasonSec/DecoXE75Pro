package com.tplink.apps.data.nat.scaffold.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J!\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0002HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/nat/scaffold/model/b;", "", "", "a", "b", "boostEnable", "enable", "c", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "f", "h", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "nat_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @SerializedName("boost_enable")
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28670a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28671b;

    public b() {
        this((String) null, (String) null, 3, (u) null);
    }

    public b(@Nullable String str, @Nullable String str2) {
        this.f28670a = str;
        this.f28671b = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ b d(b bVar, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f28670a;
        }
        if ((i10 & 2) != 0) {
            str2 = bVar.f28671b;
        }
        return bVar.c(str, str2);
    }

    @Nullable
    public final String a() {
        return this.f28670a;
    }

    @Nullable
    public final String b() {
        return this.f28671b;
    }

    @NotNull
    public final b c(@Nullable String str, @Nullable String str2) {
        return new b(str, str2);
    }

    @Nullable
    public final String e() {
        return this.f28670a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28670a, bVar.f28670a) && f0.g(this.f28671b, bVar.f28671b);
    }

    @Nullable
    public final String f() {
        return this.f28671b;
    }

    public final void g(@Nullable String str) {
        this.f28670a = str;
    }

    public final void h(@Nullable String str) {
        this.f28671b = str;
    }

    public int hashCode() {
        String str = this.f28670a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28671b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "NatSetParam(boostEnable=" + this.f28670a + ", enable=" + this.f28671b + ')';
    }
}
