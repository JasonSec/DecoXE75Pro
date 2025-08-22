package lj;

import com.tplink.apps.network.manager.model.GenericDevice;
import ld.b;

public class e implements Comparable<e> {

    /* renamed from: a  reason: collision with root package name */
    private GenericDevice f87171a;

    /* renamed from: b  reason: collision with root package name */
    private Integer f87172b;

    public e() {
    }

    public e(GenericDevice genericDevice) {
        this.f87171a = genericDevice;
    }

    public e(GenericDevice genericDevice, Integer num) {
        this.f87171a = genericDevice;
        this.f87172b = num;
    }

    /* renamed from: a */
    public int compareTo(e eVar) {
        if (c().isMasterDevice()) {
            return -1;
        }
        if (eVar.c().isMasterDevice()) {
            return 1;
        }
        if (b.q0(c())) {
            return -1;
        }
        String deviceNickname = c().getDeviceNickname();
        String deviceNickname2 = eVar.c().getDeviceNickname();
        if (deviceNickname == null && deviceNickname2 == null) {
            return 0;
        }
        if (deviceNickname == null) {
            return -1;
        }
        if (deviceNickname2 == null) {
            return 1;
        }
        return deviceNickname.compareToIgnoreCase(deviceNickname2);
    }

    public GenericDevice c() {
        return this.f87171a;
    }

    public Integer e() {
        return this.f87172b;
    }

    public void g(GenericDevice genericDevice) {
        this.f87171a = genericDevice;
    }

    public void h(Integer num) {
        this.f87172b = num;
    }
}
