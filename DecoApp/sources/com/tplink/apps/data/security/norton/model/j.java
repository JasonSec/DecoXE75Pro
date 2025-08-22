package com.tplink.apps.data.security.norton.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\b\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u001a"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/j;", "", "", "a", "b", "", "c", "()Ljava/lang/Integer;", "url", "ranges", "timeout", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/apps/data/security/norton/model/j;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "f", "Ljava/lang/Integer;", "g", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public final class j {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final String f29211a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f29212b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final Integer f29213c;

    public j(@Nullable String str, @Nullable String str2, @Nullable Integer num) {
        this.f29211a = str;
        this.f29212b = str2;
        this.f29213c = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(String str, String str2, Integer num, int i10, u uVar) {
        this(str, str2, (i10 & 4) != 0 ? 0 : num);
    }

    public static /* synthetic */ j e(j jVar, String str, String str2, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = jVar.f29211a;
        }
        if ((i10 & 2) != 0) {
            str2 = jVar.f29212b;
        }
        if ((i10 & 4) != 0) {
            num = jVar.f29213c;
        }
        return jVar.d(str, str2, num);
    }

    @Nullable
    public final String a() {
        return this.f29211a;
    }

    @Nullable
    public final String b() {
        return this.f29212b;
    }

    @Nullable
    public final Integer c() {
        return this.f29213c;
    }

    @NotNull
    public final j d(@Nullable String str, @Nullable String str2, @Nullable Integer num) {
        return new j(str, str2, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return f0.g(this.f29211a, jVar.f29211a) && f0.g(this.f29212b, jVar.f29212b) && f0.g(this.f29213c, jVar.f29213c);
    }

    @Nullable
    public final String f() {
        return this.f29212b;
    }

    @Nullable
    public final Integer g() {
        return this.f29213c;
    }

    @Nullable
    public final String h() {
        return this.f29211a;
    }

    public int hashCode() {
        String str = this.f29211a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f29212b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f29213c;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        return "PortScanSetting(url=" + this.f29211a + ", ranges=" + this.f29212b + ", timeout=" + this.f29213c + ')';
    }
}
