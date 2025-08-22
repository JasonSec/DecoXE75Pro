package com.tplink.apps.network.cloud.basic.repo.device;

import com.tplink.apps.network.cloud.basic.repo.AbstractCloudStoreRepository;
import com.tplink.apps.network.cloud.basic.repo.a;
import com.tplink.cloud.bean.firmware.params.FirmwareInfoParams;
import com.tplink.cloud.bean.firmware.result.FirmwareListResult;
import gm.l;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import lb.h;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/device/TcFirmwareIntegratedRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/AbstractCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/basic/repo/device/j0;", "Lcom/tplink/cloud/bean/firmware/params/FirmwareInfoParams;", "params", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/firmware/result/FirmwareListResult;", "q0", "Llb/h;", "b", "Llb/h;", "mFirmwareV2Api", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class TcFirmwareIntegratedRepository extends AbstractCloudStoreRepository implements j0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final h f43764b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TcFirmwareIntegratedRepository(@NotNull d dVar, @NotNull a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudStore");
        Object m10 = dVar.h().m(h.class);
        f0.o(m10, "accountContext.cloudClie…irmwareV2Api::class.java)");
        this.f43764b = (h) m10;
    }

    /* access modifiers changed from: private */
    public static final FirmwareListResult w2(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (FirmwareListResult) lVar.invoke(obj);
    }

    @NotNull
    public z<FirmwareListResult> q0(@Nullable FirmwareInfoParams firmwareInfoParams) {
        z<R> map = this.f43764b.b(this.mAccountContext.g(), firmwareInfoParams).map(new i0(TcFirmwareIntegratedRepository$getIntlFwList$1.f43765a));
        f0.o(map, "mFirmwareV2Api.getIntlFw…       .map { it.result }");
        return map;
    }
}
