package com.tplink.apps.data.security.norton.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003J4\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\bHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/i;", "", "", "a", "()Ljava/lang/Integer;", "", "b", "()Ljava/lang/Boolean;", "", "c", "portNumber", "isPortOpened", "protocol", "d", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tplink/apps/data/security/norton/model/i;", "toString", "hashCode", "other", "equals", "Ljava/lang/Integer;", "f", "Ljava/lang/Boolean;", "h", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "<init>", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Integer f29208a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final Boolean f29209b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f29210c;

    public i(@Nullable Integer num, @Nullable Boolean bool, @Nullable String str) {
        this.f29208a = num;
        this.f29209b = bool;
        this.f29210c = str;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(Integer num, Boolean bool, String str, int i10, u uVar) {
        this(num, (i10 & 2) != 0 ? Boolean.FALSE : bool, str);
    }

    public static /* synthetic */ i e(i iVar, Integer num, Boolean bool, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = iVar.f29208a;
        }
        if ((i10 & 2) != 0) {
            bool = iVar.f29209b;
        }
        if ((i10 & 4) != 0) {
            str = iVar.f29210c;
        }
        return iVar.d(num, bool, str);
    }

    @Nullable
    public final Integer a() {
        return this.f29208a;
    }

    @Nullable
    public final Boolean b() {
        return this.f29209b;
    }

    @Nullable
    public final String c() {
        return this.f29210c;
    }

    @NotNull
    public final i d(@Nullable Integer num, @Nullable Boolean bool, @Nullable String str) {
        return new i(num, bool, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return f0.g(this.f29208a, iVar.f29208a) && f0.g(this.f29209b, iVar.f29209b) && f0.g(this.f29210c, iVar.f29210c);
    }

    @Nullable
    public final Integer f() {
        return this.f29208a;
    }

    @Nullable
    public final String g() {
        return this.f29210c;
    }

    @Nullable
    public final Boolean h() {
        return this.f29209b;
    }

    public int hashCode() {
        Integer num = this.f29208a;
        int i10 = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.f29209b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.f29210c;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "PortScanResult(portNumber=" + this.f29208a + ", isPortOpened=" + this.f29209b + ", protocol=" + this.f29210c + ')';
    }
}
