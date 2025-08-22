package com.tplink.apps.data.tss.model;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B5\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u0011\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J7\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0007HÆ\u0001J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u0007HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lcom/tplink/apps/data/tss/model/b;", "", "", "", "a", "Lcom/tplink/apps/data/iot/client/model/base/IotClientBean;", "b", "", "c", "iotClients", "iotDevices", "waitTime", "d", "toString", "hashCode", "other", "", "equals", "Ljava/util/List;", "f", "()Ljava/util/List;", "g", "i", "(Ljava/util/List;)V", "I", "h", "()I", "j", "(I)V", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "tss_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final List<String> f29363a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private List<? extends IotClientBean> f29364b;

    /* renamed from: c  reason: collision with root package name */
    private int f29365c;

    public b() {
        this((List) null, (List) null, 0, 7, (u) null);
    }

    public b(@Nullable List<String> list, @Nullable List<? extends IotClientBean> list2, int i10) {
        this.f29363a = list;
        this.f29364b = list2;
        this.f29365c = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(List list, List list2, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : list2, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ b e(b bVar, List<String> list, List<? extends IotClientBean> list2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = bVar.f29363a;
        }
        if ((i11 & 2) != 0) {
            list2 = bVar.f29364b;
        }
        if ((i11 & 4) != 0) {
            i10 = bVar.f29365c;
        }
        return bVar.d(list, list2, i10);
    }

    @Nullable
    public final List<String> a() {
        return this.f29363a;
    }

    @Nullable
    public final List<IotClientBean> b() {
        return this.f29364b;
    }

    public final int c() {
        return this.f29365c;
    }

    @NotNull
    public final b d(@Nullable List<String> list, @Nullable List<? extends IotClientBean> list2, int i10) {
        return new b(list, list2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return f0.g(this.f29363a, bVar.f29363a) && f0.g(this.f29364b, bVar.f29364b) && this.f29365c == bVar.f29365c;
    }

    @Nullable
    public final List<String> f() {
        return this.f29363a;
    }

    @Nullable
    public final List<IotClientBean> g() {
        return this.f29364b;
    }

    public final int h() {
        return this.f29365c;
    }

    public int hashCode() {
        List<String> list = this.f29363a;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<? extends IotClientBean> list2 = this.f29364b;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return ((hashCode + i10) * 31) + Integer.hashCode(this.f29365c);
    }

    public final void i(@Nullable List<? extends IotClientBean> list) {
        this.f29364b = list;
    }

    public final void j(int i10) {
        this.f29365c = i10;
    }

    @NotNull
    public String toString() {
        return "IoTSdkTssResponse(iotClients=" + this.f29363a + ", iotDevices=" + this.f29364b + ", waitTime=" + this.f29365c + ')';
    }
}
