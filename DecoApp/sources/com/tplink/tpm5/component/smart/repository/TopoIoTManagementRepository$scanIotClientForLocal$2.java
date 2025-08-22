package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.iot.onboarding.exception.IoTOnboardingException;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceStatus;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lio/reactivex/e0;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceStatus;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TopoIoTManagementRepository$scanIotClientForLocal$2 extends Lambda implements l<Throwable, e0<? extends IotDeviceStatus>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TopoIoTManagementRepository$scanIotClientForLocal$2 f79178a = new TopoIoTManagementRepository$scanIotClientForLocal$2();

    TopoIoTManagementRepository$scanIotClientForLocal$2() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends IotDeviceStatus> invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        if (th2 instanceof TMPException) {
            TMPException tMPException = (TMPException) th2;
            if (tMPException.getCmd() == 16456) {
                return z.error((Throwable) new IoTOnboardingException(4, String.valueOf(tMPException.getErrCode())));
            }
            if (-3004 == tMPException.getErrCode()) {
                return z.error((Throwable) new IoTOnboardingException(-3004, "", "", th2));
            }
        }
        return z.error((Throwable) new IoTOnboardingException(1));
    }
}
