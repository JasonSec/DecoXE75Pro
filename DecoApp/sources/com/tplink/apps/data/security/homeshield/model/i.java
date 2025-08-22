package com.tplink.apps.data.security.homeshield.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B9\b\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0003J9\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000f\u001a\u00020\u000eHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/security/homeshield/model/i;", "", "", "a", "b", "c", "Lcom/tplink/apps/data/security/homeshield/model/b;", "d", "mac", "clientId", "ip", "riskInfo", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "g", "h", "Lcom/tplink/apps/data/security/homeshield/model/b;", "j", "()Lcom/tplink/apps/data/security/homeshield/model/b;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tplink/apps/data/security/homeshield/model/b;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29073a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29074b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29075c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final b f29076d;

    @JvmOverloads
    public i() {
        this((String) null, (String) null, (String) null, (b) null, 15, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str) {
        this(str, (String) null, (String) null, (b) null, 14, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, (b) null, 12, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this(str, str2, str3, (b) null, 8, (u) null);
    }

    @JvmOverloads
    public i(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable b bVar) {
        this.f29073a = str;
        this.f29074b = str2;
        this.f29075c = str3;
        this.f29076d = bVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(String str, String str2, String str3, b bVar, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : bVar);
    }

    public static /* synthetic */ i f(i iVar, String str, String str2, String str3, b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = iVar.f29073a;
        }
        if ((i10 & 2) != 0) {
            str2 = iVar.f29074b;
        }
        if ((i10 & 4) != 0) {
            str3 = iVar.f29075c;
        }
        if ((i10 & 8) != 0) {
            bVar = iVar.f29076d;
        }
        return iVar.e(str, str2, str3, bVar);
    }

    @Nullable
    public final String a() {
        return this.f29073a;
    }

    @Nullable
    public final String b() {
        return this.f29074b;
    }

    @Nullable
    public final String c() {
        return this.f29075c;
    }

    @Nullable
    public final b d() {
        return this.f29076d;
    }

    @NotNull
    public final i e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable b bVar) {
        return new i(str, str2, str3, bVar);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return f0.g(this.f29073a, iVar.f29073a) && f0.g(this.f29074b, iVar.f29074b) && f0.g(this.f29075c, iVar.f29075c) && f0.g(this.f29076d, iVar.f29076d);
    }

    @Nullable
    public final String g() {
        return this.f29074b;
    }

    @Nullable
    public final String h() {
        return this.f29075c;
    }

    public int hashCode() {
        String str = this.f29073a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f29074b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f29075c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        b bVar = this.f29076d;
        if (bVar != null) {
            i10 = bVar.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f29073a;
    }

    @Nullable
    public final b j() {
        return this.f29076d;
    }

    @NotNull
    public String toString() {
        return "ScanClientItem(mac=" + this.f29073a + ", clientId=" + this.f29074b + ", ip=" + this.f29075c + ", riskInfo=" + this.f29076d + ')';
    }
}
