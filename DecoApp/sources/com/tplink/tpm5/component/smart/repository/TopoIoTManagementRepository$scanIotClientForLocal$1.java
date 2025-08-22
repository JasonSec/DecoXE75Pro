package com.tplink.tpm5.component.smart.repository;

import c5.e;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceStatus;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "it", "Lio/reactivex/e0;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceStatus;", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTManagementRepository$scanIotClientForLocal$1 extends Lambda implements l<Boolean, e0<? extends IotDeviceStatus>> {
    final /* synthetic */ Ref.BooleanRef $continueScan;
    final /* synthetic */ e $params;
    final /* synthetic */ Ref.LongRef $scanWaitTime;
    final /* synthetic */ TopoIoTManagementRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TopoIoTManagementRepository$scanIotClientForLocal$1(TopoIoTManagementRepository topoIoTManagementRepository, e eVar, Ref.BooleanRef booleanRef, Ref.LongRef longRef) {
        super(1);
        this.this$0 = topoIoTManagementRepository;
        this.$params = eVar;
        this.$continueScan = booleanRef;
        this.$scanWaitTime = longRef;
    }

    /* access modifiers changed from: private */
    public static final e0 d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean f(Ref.BooleanRef booleanRef) {
        f0.p(booleanRef, "$continueScan");
        return !booleanRef.element;
    }

    /* renamed from: c */
    public final e0<? extends IotDeviceStatus> invoke(@NotNull Boolean bool) {
        f0.p(bool, "it");
        z<IotDeviceStatus> z02 = this.this$0.X().z0(x.e(this.$params.a()));
        final Ref.BooleanRef booleanRef = this.$continueScan;
        final Ref.LongRef longRef = this.$scanWaitTime;
        return z02.flatMap(new v(new l<IotDeviceStatus, e0<? extends IotDeviceStatus>>() {
            /* renamed from: a */
            public final e0<? extends IotDeviceStatus> invoke(@NotNull IotDeviceStatus iotDeviceStatus) {
                f0.p(iotDeviceStatus, "clientListResult");
                if (EnumIotScanStatus.IDLE == iotDeviceStatus.getStatus()) {
                    booleanRef.element = false;
                    return z.just(iotDeviceStatus);
                }
                booleanRef.element = true;
                longRef.element = (long) iotDeviceStatus.getWaitTime();
                return z.empty().delay(longRef.element, TimeUnit.SECONDS);
            }
        })).repeatUntil(new w(this.$continueScan));
    }
}
