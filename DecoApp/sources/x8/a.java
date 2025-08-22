package x8;

import com.tplink.apps.data.iot.onboarding.model.DeviceIotTssBean;
import java.util.ArrayList;
import java.util.List;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private List<DeviceIotTssBean> f52674a;

    public a() {
    }

    public a(List<DeviceIotTssBean> list) {
        this.f52674a = list;
    }

    public void a(DeviceIotTssBean deviceIotTssBean) {
        if (this.f52674a == null) {
            this.f52674a = new ArrayList();
        }
        this.f52674a.add(deviceIotTssBean);
    }

    public List<DeviceIotTssBean> b() {
        return this.f52674a;
    }

    public void c(List<DeviceIotTssBean> list) {
        this.f52674a = list;
    }
}
