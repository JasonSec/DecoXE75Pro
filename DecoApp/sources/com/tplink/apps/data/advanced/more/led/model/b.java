package com.tplink.apps.data.advanced.more.led.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\"J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0003J:\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\u001bR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/b;", "", "", "a", "", "b", "()Ljava/lang/Boolean;", "", "c", "functionName", "existVpnServer", "supportedFunctionList", "d", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/apps/data/advanced/more/led/model/b;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "f", "i", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "h", "()Ljava/util/List;", "k", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28154a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28155b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private List<String> f28156c;

    public b() {
        this((String) null, (Boolean) null, (List) null, 7, (u) null);
    }

    public b(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list) {
        this.f28154a = str;
        this.f28155b = bool;
        this.f28156c = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(String str, Boolean bool, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : list);
    }

    public static /* synthetic */ b e(b bVar, String str, Boolean bool, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = bVar.f28154a;
        }
        if ((i10 & 2) != 0) {
            bool = bVar.f28155b;
        }
        if ((i10 & 4) != 0) {
            list = bVar.f28156c;
        }
        return bVar.d(str, bool, list);
    }

    @Nullable
    public final String a() {
        return this.f28154a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28155b;
    }

    @Nullable
    public final List<String> c() {
        return this.f28156c;
    }

    @NotNull
    public final b d(@Nullable String str, @Nullable Boolean bool, @Nullable List<String> list) {
        return new b(str, bool, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f28154a, bVar.f28154a) && f0.g(this.f28155b, bVar.f28155b) && f0.g(this.f28156c, bVar.f28156c);
    }

    @Nullable
    public final Boolean f() {
        return this.f28155b;
    }

    @Nullable
    public final String g() {
        return this.f28154a;
    }

    @Nullable
    public final List<String> h() {
        return this.f28156c;
    }

    public int hashCode() {
        String str = this.f28154a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f28155b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.f28156c;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void i(@Nullable Boolean bool) {
        this.f28155b = bool;
    }

    public final void j(@Nullable String str) {
        this.f28154a = str;
    }

    public final void k(@Nullable List<String> list) {
        this.f28156c = list;
    }

    @NotNull
    public String toString() {
        return "CustomizedButtonInfo(functionName=" + this.f28154a + ", existVpnServer=" + this.f28155b + ", supportedFunctionList=" + this.f28156c + ')';
    }
}
