package com.tplink.apps.data.ecomode.advanced.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0011\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003J\u001b\u0010\u0006\u001a\u00020\u00002\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001J\t\u0010\b\u001a\u00020\u0007HÖ\u0001J\t\u0010\n\u001a\u00020\tHÖ\u0001J\u0013\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/tplink/apps/data/ecomode/advanced/model/b;", "", "", "Lcom/tplink/apps/data/ecomode/advanced/model/EcoModeDeviceItem;", "a", "deviceList", "b", "", "toString", "", "hashCode", "other", "", "equals", "Ljava/util/List;", "d", "()Ljava/util/List;", "e", "(Ljava/util/List;)V", "<init>", "ecomode_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<EcoModeDeviceItem> f28224a;

    public b() {
        this((List) null, 1, (u) null);
    }

    public b(@Nullable List<EcoModeDeviceItem> list) {
        this.f28224a = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    public static /* synthetic */ b c(b bVar, List<EcoModeDeviceItem> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = bVar.f28224a;
        }
        return bVar.b(list);
    }

    @Nullable
    public final List<EcoModeDeviceItem> a() {
        return this.f28224a;
    }

    @NotNull
    public final b b(@Nullable List<EcoModeDeviceItem> list) {
        return new b(list);
    }

    @Nullable
    public final List<EcoModeDeviceItem> d() {
        return this.f28224a;
    }

    public final void e(@Nullable List<EcoModeDeviceItem> list) {
        this.f28224a = list;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && f0.g(this.f28224a, ((b) obj).f28224a);
    }

    public int hashCode() {
        List<EcoModeDeviceItem> list = this.f28224a;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return "EcoSupportAutoListBean(deviceList=" + this.f28224a + ')';
    }
}
