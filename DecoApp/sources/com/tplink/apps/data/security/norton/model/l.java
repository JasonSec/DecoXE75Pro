package com.tplink.apps.data.security.norton.model;

import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J+\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\n\u001a\u00020\u0002HÖ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/l;", "", "", "a", "b", "c", "ip", "location", "isp", "d", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "h", "g", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class l {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f29215a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29216b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29217c;

    public l(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        this.f29215a = str;
        this.f29216b = str2;
        this.f29217c = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(String str, String str2, String str3, int i10, u uVar) {
        this(str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ l e(l lVar, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = lVar.f29215a;
        }
        if ((i10 & 2) != 0) {
            str2 = lVar.f29216b;
        }
        if ((i10 & 4) != 0) {
            str3 = lVar.f29217c;
        }
        return lVar.d(str, str2, str3);
    }

    @NotNull
    public final String a() {
        return this.f29215a;
    }

    @Nullable
    public final String b() {
        return this.f29216b;
    }

    @Nullable
    public final String c() {
        return this.f29217c;
    }

    @NotNull
    public final l d(@NotNull String str, @Nullable String str2, @Nullable String str3) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        return new l(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return f0.g(this.f29215a, lVar.f29215a) && f0.g(this.f29216b, lVar.f29216b) && f0.g(this.f29217c, lVar.f29217c);
    }

    @NotNull
    public final String f() {
        return this.f29215a;
    }

    @Nullable
    public final String g() {
        return this.f29217c;
    }

    @Nullable
    public final String h() {
        return this.f29216b;
    }

    public int hashCode() {
        int hashCode = this.f29215a.hashCode() * 31;
        String str = this.f29216b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f29217c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "PublicIpLookupResult(ip=" + this.f29215a + ", location=" + this.f29216b + ", isp=" + this.f29217c + ')';
    }
}
