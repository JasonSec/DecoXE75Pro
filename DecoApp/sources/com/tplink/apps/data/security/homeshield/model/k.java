package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003JC\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u001d\u0010\u001a¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/k;", "", "", "a", "", "b", "c", "d", "e", "createTime", "attackType", "sourceMac", "sourceIp", "targetIp", "f", "toString", "", "hashCode", "other", "", "equals", "J", "i", "()J", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "k", "j", "l", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final long f29082a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29083b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29084c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f29085d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private final String f29086e;

    @JvmOverloads
    public k() {
        this(0, (String) null, (String) null, (String) null, (String) null, 31, (u) null);
    }

    @JvmOverloads
    public k(long j10) {
        this(j10, (String) null, (String) null, (String) null, (String) null, 30, (u) null);
    }

    @JvmOverloads
    public k(long j10, @Nullable String str) {
        this(j10, str, (String) null, (String) null, (String) null, 28, (u) null);
    }

    @JvmOverloads
    public k(long j10, @Nullable String str, @Nullable String str2) {
        this(j10, str, str2, (String) null, (String) null, 24, (u) null);
    }

    @JvmOverloads
    public k(long j10, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(j10, str, str2, str3, (String) null, 16, (u) null);
    }

    @JvmOverloads
    public k(long j10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f29082a = j10;
        this.f29083b = str;
        this.f29084c = str2;
        this.f29085d = str3;
        this.f29086e = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(long j10, String str, String str2, String str3, String str4, int i10, u uVar) {
        this((i10 & 1) != 0 ? 0 : j10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4);
    }

    public static /* synthetic */ k g(k kVar, long j10, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = kVar.f29082a;
        }
        long j11 = j10;
        if ((i10 & 2) != 0) {
            str = kVar.f29083b;
        }
        String str5 = str;
        if ((i10 & 4) != 0) {
            str2 = kVar.f29084c;
        }
        String str6 = str2;
        if ((i10 & 8) != 0) {
            str3 = kVar.f29085d;
        }
        String str7 = str3;
        if ((i10 & 16) != 0) {
            str4 = kVar.f29086e;
        }
        return kVar.f(j11, str5, str6, str7, str4);
    }

    public final long a() {
        return this.f29082a;
    }

    @Nullable
    public final String b() {
        return this.f29083b;
    }

    @Nullable
    public final String c() {
        return this.f29084c;
    }

    @Nullable
    public final String d() {
        return this.f29085d;
    }

    @Nullable
    public final String e() {
        return this.f29086e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f29082a == kVar.f29082a && f0.g(this.f29083b, kVar.f29083b) && f0.g(this.f29084c, kVar.f29084c) && f0.g(this.f29085d, kVar.f29085d) && f0.g(this.f29086e, kVar.f29086e);
    }

    @NotNull
    public final k f(long j10, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new k(j10, str, str2, str3, str4);
    }

    @Nullable
    public final String h() {
        return this.f29083b;
    }

    public int hashCode() {
        int hashCode = Long.hashCode(this.f29082a) * 31;
        String str = this.f29083b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29084c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29085d;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f29086e;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode4 + i10;
    }

    public final long i() {
        return this.f29082a;
    }

    @Nullable
    public final String j() {
        return this.f29085d;
    }

    @Nullable
    public final String k() {
        return this.f29084c;
    }

    @Nullable
    public final String l() {
        return this.f29086e;
    }

    @NotNull
    public String toString() {
        return "SecurityEventItem(createTime=" + this.f29082a + ", attackType=" + this.f29083b + ", sourceMac=" + this.f29084c + ", sourceIp=" + this.f29085d + ", targetIp=" + this.f29086e + ')';
    }
}
