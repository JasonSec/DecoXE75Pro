package nj;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import com.tplink.tpm5.component.smart.space.repository.bo.SpaceBean;
import java.util.ArrayList;
import java.util.List;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private String f87215a;

    /* renamed from: b  reason: collision with root package name */
    private String f87216b;

    /* renamed from: c  reason: collision with root package name */
    private SpaceBean f87217c;

    /* renamed from: d  reason: collision with root package name */
    private IotClientBean f87218d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f87219e;

    /* renamed from: f  reason: collision with root package name */
    private List<Object> f87220f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private List<NetworkDeviceBean> f87221g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f87222h;

    public c(String str, String str2, SpaceBean spaceBean, IotClientBean iotClientBean) {
        this.f87215a = str;
        this.f87216b = str2;
        this.f87217c = spaceBean;
        this.f87218d = iotClientBean;
        this.f87219e = true;
    }

    private boolean j() {
        List<Object> list = this.f87220f;
        if (list == null) {
            return false;
        }
        for (Object obj : list) {
            if (obj instanceof NetworkDeviceBean) {
                return true;
            }
        }
        return false;
    }

    public void a(Object obj) {
        this.f87220f.add(obj);
    }

    public void b(NetworkDeviceBean networkDeviceBean) {
        if (this.f87221g == null) {
            this.f87221g = new ArrayList();
        }
        this.f87221g.add(networkDeviceBean);
    }

    public List<Object> c() {
        return this.f87220f;
    }

    public IotClientBean d() {
        return this.f87218d;
    }

    public List<NetworkDeviceBean> e() {
        return this.f87221g;
    }

    public SpaceBean f() {
        return this.f87217c;
    }

    public String g() {
        return this.f87215a;
    }

    public String h() {
        return this.f87216b;
    }

    public boolean i() {
        return this.f87222h;
    }

    public boolean k() {
        return this.f87219e;
    }

    public void l() {
        this.f87222h = j();
        this.f87220f = null;
        this.f87221g = null;
    }

    public void m(boolean z10) {
        this.f87219e = z10;
    }
}
