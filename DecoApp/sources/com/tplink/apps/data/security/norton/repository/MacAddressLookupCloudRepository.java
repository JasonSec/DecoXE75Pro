package com.tplink.apps.data.security.norton.repository;

import com.tplink.apps.data.security.norton.model.d;
import com.tplink.cloud.bean.tool.params.LookupMacVendorParams;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import lb.l;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/MacAddressLookupCloudRepository;", "Lcom/tplink/apps/data/security/norton/repository/b;", "", "", "ouis", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/norton/model/d;", "d", "Llb/l;", "a", "Llb/l;", "networkToolApi", "<init>", "(Llb/l;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public abstract class MacAddressLookupCloudRepository implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l f29218a;

    public MacAddressLookupCloudRepository(@NotNull l lVar) {
        f0.p(lVar, "networkToolApi");
        this.f29218a = lVar;
    }

    /* access modifiers changed from: private */
    public static final d g(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (d) lVar.invoke(obj);
    }

    @NotNull
    public z<d> d(@NotNull List<String> list) {
        f0.p(list, "ouis");
        z<R> subscribeOn = this.f29218a.a(b(), new LookupMacVendorParams(list)).map(new a(MacAddressLookupCloudRepository$lookupMacVendorCloud$1.f29219a)).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.lookupMac…scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
