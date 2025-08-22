package kj;

import com.tplink.tpm5.component.network.client.bean.ClientCategoryBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private List<ClientCategoryBean> f87064a;

    /* renamed from: b  reason: collision with root package name */
    private List<NetworkDeviceBean> f87065b;

    /* renamed from: c  reason: collision with root package name */
    private List<NetworkDeviceBean> f87066c;

    public List<NetworkDeviceBean> a() {
        return this.f87066c;
    }

    public List<NetworkDeviceBean> b() {
        return this.f87065b;
    }

    public List<ClientCategoryBean> c() {
        return this.f87064a;
    }

    public void d(List<NetworkDeviceBean> list) {
        this.f87066c = list;
    }

    public void e(List<NetworkDeviceBean> list) {
        this.f87065b = list;
    }

    public void f(List<ClientCategoryBean> list) {
        this.f87064a = list;
    }
}
