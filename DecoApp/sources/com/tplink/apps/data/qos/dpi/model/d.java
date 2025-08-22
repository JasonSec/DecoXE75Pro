package com.tplink.apps.data.qos.dpi.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B=\b\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000b\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/d;", "Lcom/tplink/apps/data/qos/dpi/model/a;", "", "b", "Z", "d", "()Z", "g", "(Z)V", "enable", "", "c", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "h", "(Ljava/lang/Integer;)V", "upstreamBandwidth", "f", "downstreamBandwidth", "", "Lcom/tplink/apps/data/qos/dpi/model/c;", "dpiQosModeInfoList", "<init>", "(ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public class d extends a {

    /* renamed from: b  reason: collision with root package name */
    private boolean f28962b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28963c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private Integer f28964d;

    @JvmOverloads
    public d() {
        this(false, (Integer) null, (Integer) null, (List) null, 15, (u) null);
    }

    @JvmOverloads
    public d(boolean z10) {
        this(z10, (Integer) null, (Integer) null, (List) null, 14, (u) null);
    }

    @JvmOverloads
    public d(boolean z10, @Nullable Integer num) {
        this(z10, num, (Integer) null, (List) null, 12, (u) null);
    }

    @JvmOverloads
    public d(boolean z10, @Nullable Integer num, @Nullable Integer num2) {
        this(z10, num, num2, (List) null, 8, (u) null);
    }

    @JvmOverloads
    public d(boolean z10, @Nullable Integer num, @Nullable Integer num2, @Nullable List<c> list) {
        super(list);
        this.f28962b = z10;
        this.f28963c = num;
        this.f28964d = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(boolean z10, Integer num, Integer num2, List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : list);
    }

    @Nullable
    public Integer c() {
        return this.f28964d;
    }

    public boolean d() {
        return this.f28962b;
    }

    @Nullable
    public Integer e() {
        return this.f28963c;
    }

    public void f(@Nullable Integer num) {
        this.f28964d = num;
    }

    public void g(boolean z10) {
        this.f28962b = z10;
    }

    public void h(@Nullable Integer num) {
        this.f28963c = num;
    }
}
