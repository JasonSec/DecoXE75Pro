package com.tplink.apps.feature.ecomode.advanced.adapter;

import androidx.annotation.StringRes;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0003\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aB\u001d\b\u0016\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001bJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0006HÆ\u0003J)\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\u0006HÆ\u0001J\t\u0010\f\u001a\u00020\u0004HÖ\u0001J\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/adapter/e;", "", "", "a", "", "b", "", "c", "itemTitleId", "itemTitle", "showIcon", "d", "toString", "hashCode", "other", "equals", "I", "g", "()I", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "Z", "h", "()Z", "<init>", "(ILjava/lang/String;Z)V", "(Ljava/lang/String;Z)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final int f30296a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f30297b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f30298c;

    public e() {
        this(0, (String) null, false, 7, (u) null);
    }

    public e(@StringRes int i10, @Nullable String str, boolean z10) {
        this.f30296a = i10;
        this.f30297b = str;
        this.f30298c = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(int i10, String str, boolean z10, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? false : z10);
    }

    public e(@Nullable String str, boolean z10) {
        this(0, str, z10);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(String str, boolean z10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, z10);
    }

    public static /* synthetic */ e e(e eVar, int i10, String str, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = eVar.f30296a;
        }
        if ((i11 & 2) != 0) {
            str = eVar.f30297b;
        }
        if ((i11 & 4) != 0) {
            z10 = eVar.f30298c;
        }
        return eVar.d(i10, str, z10);
    }

    public final int a() {
        return this.f30296a;
    }

    @Nullable
    public final String b() {
        return this.f30297b;
    }

    public final boolean c() {
        return this.f30298c;
    }

    @NotNull
    public final e d(@StringRes int i10, @Nullable String str, boolean z10) {
        return new e(i10, str, z10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f30296a == eVar.f30296a && f0.g(this.f30297b, eVar.f30297b) && this.f30298c == eVar.f30298c;
    }

    @Nullable
    public final String f() {
        return this.f30297b;
    }

    public final int g() {
        return this.f30296a;
    }

    public final boolean h() {
        return this.f30298c;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.f30296a) * 31;
        String str = this.f30297b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z10 = this.f30298c;
        if (z10) {
            z10 = true;
        }
        return hashCode2 + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        return "PopMenuHookItem(itemTitleId=" + this.f30296a + ", itemTitle=" + this.f30297b + ", showIcon=" + this.f30298c + ')';
    }
}
