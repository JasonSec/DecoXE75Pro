package com.tplink.apps.feature.ecomode.advanced.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0011\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\b\u0010\u0006J@\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u000f\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u0006\"\u0004\b\u001b\u0010\u001cR$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R$\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\u001c¨\u0006#"}, d2 = {"Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "", "", "a", "", "b", "()Ljava/lang/Integer;", "c", "d", "lastStartTime", "lastStartToNow", "nextEndTime", "nowToNextEnd", "e", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/apps/feature/ecomode/advanced/bean/a;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "g", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "h", "l", "(Ljava/lang/Integer;)V", "i", "m", "j", "n", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f30323a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f30324b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private String f30325c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f30326d;

    public a() {
        this((String) null, (Integer) null, (String) null, (Integer) null, 15, (u) null);
    }

    public a(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2) {
        this.f30323a = str;
        this.f30324b = num;
        this.f30325c = str2;
        this.f30326d = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, Integer num, String str2, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : num2);
    }

    public static /* synthetic */ a f(a aVar, String str, Integer num, String str2, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f30323a;
        }
        if ((i10 & 2) != 0) {
            num = aVar.f30324b;
        }
        if ((i10 & 4) != 0) {
            str2 = aVar.f30325c;
        }
        if ((i10 & 8) != 0) {
            num2 = aVar.f30326d;
        }
        return aVar.e(str, num, str2, num2);
    }

    @Nullable
    public final String a() {
        return this.f30323a;
    }

    @Nullable
    public final Integer b() {
        return this.f30324b;
    }

    @Nullable
    public final String c() {
        return this.f30325c;
    }

    @Nullable
    public final Integer d() {
        return this.f30326d;
    }

    @NotNull
    public final a e(@Nullable String str, @Nullable Integer num, @Nullable String str2, @Nullable Integer num2) {
        return new a(str, num, str2, num2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f30323a, aVar.f30323a) && f0.g(this.f30324b, aVar.f30324b) && f0.g(this.f30325c, aVar.f30325c) && f0.g(this.f30326d, aVar.f30326d);
    }

    @Nullable
    public final String g() {
        return this.f30323a;
    }

    @Nullable
    public final Integer h() {
        return this.f30324b;
    }

    public int hashCode() {
        String str = this.f30323a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f30324b;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.f30325c;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.f30326d;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return hashCode3 + i10;
    }

    @Nullable
    public final String i() {
        return this.f30325c;
    }

    @Nullable
    public final Integer j() {
        return this.f30326d;
    }

    public final void k(@Nullable String str) {
        this.f30323a = str;
    }

    public final void l(@Nullable Integer num) {
        this.f30324b = num;
    }

    public final void m(@Nullable String str) {
        this.f30325c = str;
    }

    public final void n(@Nullable Integer num) {
        this.f30326d = num;
    }

    @NotNull
    public String toString() {
        return "ProgressBean(lastStartTime=" + this.f30323a + ", lastStartToNow=" + this.f30324b + ", nextEndTime=" + this.f30325c + ", nowToNextEnd=" + this.f30326d + ')';
    }
}
