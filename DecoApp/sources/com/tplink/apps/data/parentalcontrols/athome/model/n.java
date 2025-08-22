package com.tplink.apps.data.parentalcontrols.athome.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J(\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u000b\u001a\u00020\u0002HÖ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0006¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/n;", "", "", "a", "", "b", "()Ljava/lang/Long;", "website", "timestampWhenAccess", "c", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/tplink/apps/data/parentalcontrols/athome/model/n;", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "g", "(Ljava/lang/String;)V", "Ljava/lang/Long;", "e", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class n {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28777a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Long f28778b;

    @JvmOverloads
    public n() {
        this((String) null, (Long) null, 3, (u) null);
    }

    @JvmOverloads
    public n(@Nullable String str) {
        this(str, (Long) null, 2, (u) null);
    }

    @JvmOverloads
    public n(@Nullable String str, @Nullable Long l10) {
        this.f28777a = str;
        this.f28778b = l10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(String str, Long l10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? 0L : l10);
    }

    public static /* synthetic */ n d(n nVar, String str, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = nVar.f28777a;
        }
        if ((i10 & 2) != 0) {
            l10 = nVar.f28778b;
        }
        return nVar.c(str, l10);
    }

    @Nullable
    public final String a() {
        return this.f28777a;
    }

    @Nullable
    public final Long b() {
        return this.f28778b;
    }

    @NotNull
    public final n c(@Nullable String str, @Nullable Long l10) {
        return new n(str, l10);
    }

    @Nullable
    public final Long e() {
        return this.f28778b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return f0.g(this.f28777a, nVar.f28777a) && f0.g(this.f28778b, nVar.f28778b);
    }

    @Nullable
    public final String f() {
        return this.f28777a;
    }

    public final void g(@Nullable String str) {
        this.f28777a = str;
    }

    public int hashCode() {
        String str = this.f28777a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l10 = this.f28778b;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "ProfileWebsiteViewMoment(website=" + this.f28777a + ", timestampWhenAccess=" + this.f28778b + ')';
    }
}
