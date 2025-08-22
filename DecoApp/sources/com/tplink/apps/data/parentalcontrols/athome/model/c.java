package com.tplink.apps.data.parentalcontrols.athome.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J3\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/c;", "", "", "a", "b", "c", "", "d", "ownerId", "avatarType", "data", "saveTimestamp", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "g", "k", "h", "l", "J", "j", "()J", "n", "(J)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class c {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private String f28740a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f28741b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f28742c;

    /* renamed from: d  reason: collision with root package name */
    private long f28743d;

    public c(@NotNull String str, @NotNull String str2, @Nullable String str3, long j10) {
        f0.p(str, "ownerId");
        f0.p(str2, "avatarType");
        this.f28740a = str;
        this.f28741b = str2;
        this.f28742c = str3;
        this.f28743d = j10;
    }

    public static /* synthetic */ c f(c cVar, String str, String str2, String str3, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cVar.f28740a;
        }
        if ((i10 & 2) != 0) {
            str2 = cVar.f28741b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = cVar.f28742c;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            j10 = cVar.f28743d;
        }
        return cVar.e(str, str4, str5, j10);
    }

    @NotNull
    public final String a() {
        return this.f28740a;
    }

    @NotNull
    public final String b() {
        return this.f28741b;
    }

    @Nullable
    public final String c() {
        return this.f28742c;
    }

    public final long d() {
        return this.f28743d;
    }

    @NotNull
    public final c e(@NotNull String str, @NotNull String str2, @Nullable String str3, long j10) {
        f0.p(str, "ownerId");
        f0.p(str2, "avatarType");
        return new c(str, str2, str3, j10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f0.g(this.f28740a, cVar.f28740a) && f0.g(this.f28741b, cVar.f28741b) && f0.g(this.f28742c, cVar.f28742c) && this.f28743d == cVar.f28743d;
    }

    @NotNull
    public final String g() {
        return this.f28741b;
    }

    @Nullable
    public final String h() {
        return this.f28742c;
    }

    public int hashCode() {
        int hashCode = ((this.f28740a.hashCode() * 31) + this.f28741b.hashCode()) * 31;
        String str = this.f28742c;
        return ((hashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f28743d);
    }

    @NotNull
    public final String i() {
        return this.f28740a;
    }

    public final long j() {
        return this.f28743d;
    }

    public final void k(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28741b = str;
    }

    public final void l(@Nullable String str) {
        this.f28742c = str;
    }

    public final void m(@NotNull String str) {
        f0.p(str, "<set-?>");
        this.f28740a = str;
    }

    public final void n(long j10) {
        this.f28743d = j10;
    }

    @NotNull
    public String toString() {
        return "ProfileAvatarData(ownerId=" + this.f28740a + ", avatarType=" + this.f28741b + ", data=" + this.f28742c + ", saveTimestamp=" + this.f28743d + ')';
    }
}
