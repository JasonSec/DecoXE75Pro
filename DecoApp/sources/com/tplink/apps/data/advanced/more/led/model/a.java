package com.tplink.apps.data.advanced.more.led.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0013\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010\"J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0004J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\u0004J@\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004\"\u0004\b\u0016\u0010\u0017R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001d\u0010\u0004\"\u0004\b\u001e\u0010\u0017R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u001f\u0010\u0004\"\u0004\b \u0010\u0017¨\u0006#"}, d2 = {"Lcom/tplink/apps/data/advanced/more/led/model/a;", "", "", "a", "()Ljava/lang/Boolean;", "", "b", "c", "d", "allowSwitch", "errorType", "functionEnabled", "buttonEnabled", "e", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/advanced/more/led/model/a;", "toString", "", "hashCode", "other", "equals", "Ljava/lang/Boolean;", "g", "k", "(Ljava/lang/Boolean;)V", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "m", "(Ljava/lang/String;)V", "j", "n", "h", "l", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "more_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28150a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28151b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Boolean f28152c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Boolean f28153d;

    public a() {
        this((Boolean) null, (String) null, (Boolean) null, (Boolean) null, 15, (u) null);
    }

    public a(@Nullable Boolean bool, @Nullable String str, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.f28150a = bool;
        this.f28151b = str;
        this.f28152c = bool2;
        this.f28153d = bool3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Boolean bool, String str, Boolean bool2, Boolean bool3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : bool3);
    }

    public static /* synthetic */ a f(a aVar, Boolean bool, String str, Boolean bool2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = aVar.f28150a;
        }
        if ((i10 & 2) != 0) {
            str = aVar.f28151b;
        }
        if ((i10 & 4) != 0) {
            bool2 = aVar.f28152c;
        }
        if ((i10 & 8) != 0) {
            bool3 = aVar.f28153d;
        }
        return aVar.e(bool, str, bool2, bool3);
    }

    @Nullable
    public final Boolean a() {
        return this.f28150a;
    }

    @Nullable
    public final String b() {
        return this.f28151b;
    }

    @Nullable
    public final Boolean c() {
        return this.f28152c;
    }

    @Nullable
    public final Boolean d() {
        return this.f28153d;
    }

    @NotNull
    public final a e(@Nullable Boolean bool, @Nullable String str, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return new a(bool, str, bool2, bool3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28150a, aVar.f28150a) && f0.g(this.f28151b, aVar.f28151b) && f0.g(this.f28152c, aVar.f28152c) && f0.g(this.f28153d, aVar.f28153d);
    }

    @Nullable
    public final Boolean g() {
        return this.f28150a;
    }

    @Nullable
    public final Boolean h() {
        return this.f28153d;
    }

    public int hashCode() {
        Boolean bool = this.f28150a;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.f28151b;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.f28152c;
        int hashCode3 = (hashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f28153d;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f28151b;
    }

    @Nullable
    public final Boolean j() {
        return this.f28152c;
    }

    public final void k(@Nullable Boolean bool) {
        this.f28150a = bool;
    }

    public final void l(@Nullable Boolean bool) {
        this.f28153d = bool;
    }

    public final void m(@Nullable String str) {
        this.f28151b = str;
    }

    public final void n(@Nullable Boolean bool) {
        this.f28152c = bool;
    }

    @NotNull
    public String toString() {
        return "CustomizedButtonCheckInfo(allowSwitch=" + this.f28150a + ", errorType=" + this.f28151b + ", functionEnabled=" + this.f28152c + ", buttonEnabled=" + this.f28153d + ')';
    }
}
