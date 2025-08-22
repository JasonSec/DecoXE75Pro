package com.tplink.apps.data.lan.ip.lanip.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u000b\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J4\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0002HÖ\u0001J\t\u0010\u000e\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/data/lan/ip/lanip/model/a;", "", "", "a", "b", "", "c", "()Ljava/lang/Integer;", "startingIpv6Address", "endingIpv6Address", "addressLeaseTime", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/apps/data/lan/ip/lanip/model/a;", "toString", "hashCode", "other", "", "equals", "Ljava/lang/String;", "h", "()Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "g", "j", "Ljava/lang/Integer;", "f", "i", "(Ljava/lang/Integer;)V", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "ip_release"}, k = 1, mv = {1, 7, 1})
public final class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28566a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private String f28567b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28568c;

    public a() {
        this((String) null, (String) null, (Integer) null, 7, (u) null);
    }

    public a(@Nullable String str, @Nullable String str2, @Nullable Integer num) {
        this.f28566a = str;
        this.f28567b = str2;
        this.f28568c = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(String str, String str2, Integer num, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : num);
    }

    public static /* synthetic */ a e(a aVar, String str, String str2, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = aVar.f28566a;
        }
        if ((i10 & 2) != 0) {
            str2 = aVar.f28567b;
        }
        if ((i10 & 4) != 0) {
            num = aVar.f28568c;
        }
        return aVar.d(str, str2, num);
    }

    @Nullable
    public final String a() {
        return this.f28566a;
    }

    @Nullable
    public final String b() {
        return this.f28567b;
    }

    @Nullable
    public final Integer c() {
        return this.f28568c;
    }

    @NotNull
    public final a d(@Nullable String str, @Nullable String str2, @Nullable Integer num) {
        return new a(str, str2, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return f0.g(this.f28566a, aVar.f28566a) && f0.g(this.f28567b, aVar.f28567b) && f0.g(this.f28568c, aVar.f28568c);
    }

    @Nullable
    public final Integer f() {
        return this.f28568c;
    }

    @Nullable
    public final String g() {
        return this.f28567b;
    }

    @Nullable
    public final String h() {
        return this.f28566a;
    }

    public int hashCode() {
        String str = this.f28566a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f28567b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f28568c;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void i(@Nullable Integer num) {
        this.f28568c = num;
    }

    public final void j(@Nullable String str) {
        this.f28567b = str;
    }

    public final void k(@Nullable String str) {
        this.f28566a = str;
    }

    @NotNull
    public String toString() {
        return "Dhcpv6Info(startingIpv6Address=" + this.f28566a + ", endingIpv6Address=" + this.f28567b + ", addressLeaseTime=" + this.f28568c + ')';
    }
}
