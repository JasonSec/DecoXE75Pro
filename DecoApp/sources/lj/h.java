package lj;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.List;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private List<NetworkDeviceBean> f87189a;

    /* renamed from: b  reason: collision with root package name */
    private List<NetworkDeviceBean> f87190b;

    public h(List<NetworkDeviceBean> list, List<NetworkDeviceBean> list2) {
        this.f87189a = list;
        this.f87190b = list2;
    }

    public List<NetworkDeviceBean> a() {
        return this.f87189a;
    }

    public List<NetworkDeviceBean> b() {
        return this.f87190b;
    }

    public void c(List<NetworkDeviceBean> list) {
        this.f87189a = list;
    }

    public void d(List<NetworkDeviceBean> list) {
        this.f87190b = list;
    }
}
