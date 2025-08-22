package com.tplink.apps.data.security.norton.repository;

import com.tplink.apps.data.security.norton.model.a;
import com.tplink.cloud.bean.tool.params.IpLocationParams;
import com.tplink.lib.networktoolsbox.common.constant.ModuleType;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import lb.l;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/data/security/norton/repository/PublicIpLookupCloudRepository;", "Lcom/tplink/apps/data/security/norton/repository/g;", "Lio/reactivex/z;", "Lcom/tplink/apps/data/security/norton/model/a;", "f", "", "ip", "d", "Llb/l;", "a", "Llb/l;", "networkToolApi", "<init>", "(Llb/l;)V", "norton_release"}, k = 1, mv = {1, 7, 1})
public abstract class PublicIpLookupCloudRepository implements g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l f29220a;

    public PublicIpLookupCloudRepository(@NotNull l lVar) {
        f0.p(lVar, "networkToolApi");
        this.f29220a = lVar;
    }

    /* access modifiers changed from: private */
    public static final a i(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final a j(gm.l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (a) lVar.invoke(obj);
    }

    @NotNull
    public z<a> d(@NotNull String str) {
        f0.p(str, ModuleType.MODULE_TYPE.IP_LOOK_UP);
        z<R> subscribeOn = this.f29220a.c(b(), new IpLocationParams(str)).map(new e(PublicIpLookupCloudRepository$getIpLocation$1.f29222a)).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.getIpLoca…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public z<a> f() {
        z<R> subscribeOn = this.f29220a.b(b()).map(new f(PublicIpLookupCloudRepository$getCurrentConnectionIpInfo$1.f29221a)).subscribeOn(b.d());
        f0.o(subscribeOn, "networkToolApi.getCurren…scribeOn(Schedulers.io())");
        return subscribeOn;
    }
}
