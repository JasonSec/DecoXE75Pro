package com.tplink.apps.data.qos.dpi.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\bR*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/tplink/apps/data/qos/dpi/model/a;", "", "", "Lcom/tplink/apps/data/qos/dpi/model/c;", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "(Ljava/util/List;)V", "dpiQosModeInfoList", "<init>", "dpi_release"}, k = 1, mv = {1, 7, 1})
public class a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private List<c> f28943a;

    public a() {
        this((List) null, 1, (u) null);
    }

    public a(@Nullable List<c> list) {
        this.f28943a = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(List list, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list);
    }

    @Nullable
    public List<c> a() {
        return this.f28943a;
    }

    public void b(@Nullable List<c> list) {
        this.f28943a = list;
    }
}
