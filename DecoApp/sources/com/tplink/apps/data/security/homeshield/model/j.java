package com.tplink.apps.data.security.homeshield.model;

import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b \u0010!J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\t\u001a\u00020\bHÆ\u0003JC\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000e\u001a\u00020\bHÆ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0011HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/j;", "", "", "a", "b", "c", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "d", "", "e", "testId", "countryCode", "deviceModel", "abTestInfo", "isInABTestQualification", "f", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "i", "j", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "h", "()Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "Z", "l", "()Z", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;Z)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29077a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29078b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29079c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final AbTestInfoResult f29080d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f29081e;

    public j(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable AbTestInfoResult abTestInfoResult, boolean z10) {
        this.f29077a = str;
        this.f29078b = str2;
        this.f29079c = str3;
        this.f29080d = abTestInfoResult;
        this.f29081e = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(String str, String str2, String str3, AbTestInfoResult abTestInfoResult, boolean z10, int i10, u uVar) {
        this(str, str2, str3, abTestInfoResult, (i10 & 16) != 0 ? false : z10);
    }

    public static /* synthetic */ j g(j jVar, String str, String str2, String str3, AbTestInfoResult abTestInfoResult, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jVar.f29077a;
        }
        if ((i10 & 2) != 0) {
            str2 = jVar.f29078b;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            str3 = jVar.f29079c;
        }
        String str5 = str3;
        if ((i10 & 8) != 0) {
            abTestInfoResult = jVar.f29080d;
        }
        AbTestInfoResult abTestInfoResult2 = abTestInfoResult;
        if ((i10 & 16) != 0) {
            z10 = jVar.f29081e;
        }
        return jVar.f(str, str4, str5, abTestInfoResult2, z10);
    }

    @Nullable
    public final String a() {
        return this.f29077a;
    }

    @Nullable
    public final String b() {
        return this.f29078b;
    }

    @Nullable
    public final String c() {
        return this.f29079c;
    }

    @Nullable
    public final AbTestInfoResult d() {
        return this.f29080d;
    }

    public final boolean e() {
        return this.f29081e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return f0.g(this.f29077a, jVar.f29077a) && f0.g(this.f29078b, jVar.f29078b) && f0.g(this.f29079c, jVar.f29079c) && f0.g(this.f29080d, jVar.f29080d) && this.f29081e == jVar.f29081e;
    }

    @NotNull
    public final j f(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable AbTestInfoResult abTestInfoResult, boolean z10) {
        return new j(str, str2, str3, abTestInfoResult, z10);
    }

    @Nullable
    public final AbTestInfoResult h() {
        return this.f29080d;
    }

    public int hashCode() {
        String str = this.f29077a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f29078b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29079c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AbTestInfoResult abTestInfoResult = this.f29080d;
        if (abTestInfoResult != null) {
            i10 = abTestInfoResult.hashCode();
        }
        int i11 = (hashCode3 + i10) * 31;
        boolean z10 = this.f29081e;
        if (z10) {
            z10 = true;
        }
        return i11 + (z10 ? 1 : 0);
    }

    @Nullable
    public final String i() {
        return this.f29078b;
    }

    @Nullable
    public final String j() {
        return this.f29079c;
    }

    @Nullable
    public final String k() {
        return this.f29077a;
    }

    public final boolean l() {
        return this.f29081e;
    }

    @NotNull
    public String toString() {
        return "SecurityABTestContents(testId=" + this.f29077a + ", countryCode=" + this.f29078b + ", deviceModel=" + this.f29079c + ", abTestInfo=" + this.f29080d + ", isInABTestQualification=" + this.f29081e + ')';
    }
}
