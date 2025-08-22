package com.tplink.apps.data.parentalcontrols.athome.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\u001c\u0010\u001dB\u0013\b\u0016\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u001c\u0010\u001fJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J.\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0005\"\u0004\b\u0015\u0010\u0016R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "", "", "g", "a", "()Ljava/lang/Boolean;", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppLimitRule;", "b", "enable", "limitList", "c", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/e;", "", "toString", "", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "e", "h", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "f", "()Ljava/util/List;", "i", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;)V", "dpiAppLimit", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/e;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class e {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28750a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<ProfileDpiAppLimitRule> f28751b;

    @JvmOverloads
    public e() {
        this((Boolean) null, (List) null, 3, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public e(@Nullable e eVar) {
        this((Boolean) null, (List) null, 3, (u) null);
        List<ProfileDpiAppLimitRule> list;
        Boolean bool = null;
        this.f28750a = eVar != null ? eVar.f28750a : bool;
        this.f28751b = (eVar == null || (list = eVar.f28751b) == null) ? new ArrayList() : new ArrayList(list);
    }

    @JvmOverloads
    public e(@Nullable Boolean bool) {
        this(bool, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public e(@Nullable Boolean bool, @Nullable List<ProfileDpiAppLimitRule> list) {
        this.f28750a = bool;
        this.f28751b = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Boolean bool, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : list);
    }

    public static /* synthetic */ e d(e eVar, Boolean bool, List<ProfileDpiAppLimitRule> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = eVar.f28750a;
        }
        if ((i10 & 2) != 0) {
            list = eVar.f28751b;
        }
        return eVar.c(bool, list);
    }

    @Nullable
    public final Boolean a() {
        return this.f28750a;
    }

    @Nullable
    public final List<ProfileDpiAppLimitRule> b() {
        return this.f28751b;
    }

    @NotNull
    public final e c(@Nullable Boolean bool, @Nullable List<ProfileDpiAppLimitRule> list) {
        return new e(bool, list);
    }

    @Nullable
    public final Boolean e() {
        return this.f28750a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return f0.g(this.f28750a, eVar.f28750a) && f0.g(this.f28751b, eVar.f28751b);
    }

    @Nullable
    public final List<ProfileDpiAppLimitRule> f() {
        return this.f28751b;
    }

    public final boolean g() {
        Boolean bool = this.f28750a;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void h(@Nullable Boolean bool) {
        this.f28750a = bool;
    }

    public int hashCode() {
        Boolean bool = this.f28750a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<ProfileDpiAppLimitRule> list = this.f28751b;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode + i10;
    }

    public final void i(@Nullable List<ProfileDpiAppLimitRule> list) {
        this.f28751b = list;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiAppLimit(enable=" + this.f28750a + ", limitList=" + this.f28751b + ')';
    }
}
