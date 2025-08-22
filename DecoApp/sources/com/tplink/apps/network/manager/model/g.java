package com.tplink.apps.network.manager.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003J9\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0001J\t\u0010\f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\rHÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/network/manager/model/g;", "", "", "a", "b", "c", "d", "groupId", "groupKey", "groupName", "groupInfo", "e", "toString", "", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "i", "j", "h", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f44407a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f44408b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f44409c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final String f44410d;

    public g() {
        this((String) null, (String) null, (String) null, (String) null, 15, (u) null);
    }

    public g(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.f44407a = str;
        this.f44408b = str2;
        this.f44409c = str3;
        this.f44410d = str4;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(String str, String str2, String str3, String str4, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }

    public static /* synthetic */ g f(g gVar, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.f44407a;
        }
        if ((i10 & 2) != 0) {
            str2 = gVar.f44408b;
        }
        if ((i10 & 4) != 0) {
            str3 = gVar.f44409c;
        }
        if ((i10 & 8) != 0) {
            str4 = gVar.f44410d;
        }
        return gVar.e(str, str2, str3, str4);
    }

    @Nullable
    public final String a() {
        return this.f44407a;
    }

    @Nullable
    public final String b() {
        return this.f44408b;
    }

    @Nullable
    public final String c() {
        return this.f44409c;
    }

    @Nullable
    public final String d() {
        return this.f44410d;
    }

    @NotNull
    public final g e(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        return new g(str, str2, str3, str4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return f0.g(this.f44407a, gVar.f44407a) && f0.g(this.f44408b, gVar.f44408b) && f0.g(this.f44409c, gVar.f44409c) && f0.g(this.f44410d, gVar.f44410d);
    }

    @Nullable
    public final String g() {
        return this.f44407a;
    }

    @Nullable
    public final String h() {
        return this.f44410d;
    }

    public int hashCode() {
        String str = this.f44407a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f44408b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f44409c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f44410d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f44408b;
    }

    @Nullable
    public final String j() {
        return this.f44409c;
    }

    @NotNull
    public String toString() {
        return "TmpNegotiationGroup(groupId=" + this.f44407a + ", groupKey=" + this.f44408b + ", groupName=" + this.f44409c + ", groupInfo=" + this.f44410d + ')';
    }
}
