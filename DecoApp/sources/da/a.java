package da;

import com.tplink.apps.network.cloud.basic.model.device.b;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\n"}, d2 = {"Lda/a;", "Lcom/tplink/apps/network/cloud/basic/model/device/b;", "", "getDeviceIdMd5", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "a", "Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;", "deviceInfoResult", "<init>", "(Lcom/tplink/cloud/bean/device/result/DeviceInfoResult;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class a implements b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final DeviceInfoResult f47055a;

    public a(@NotNull DeviceInfoResult deviceInfoResult) {
        f0.p(deviceInfoResult, "deviceInfoResult");
        this.f47055a = deviceInfoResult;
    }

    @Nullable
    public String getDeviceIdMd5() {
        String str;
        String deviceId = this.f47055a.getDeviceId();
        if (deviceId == null || deviceId.length() == 0) {
            str = this.f47055a.getDeviceId();
        } else {
            str = "TETHER_KEY_V1_(" + this.f47055a.getDeviceId() + ')';
        }
        return xd.a.r(str);
    }
}
