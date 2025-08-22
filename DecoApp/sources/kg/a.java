package kg;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.util.extensions.ExtensionsKt;

public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private ClientBean f67182a;

    /* renamed from: b  reason: collision with root package name */
    private IotClientBean f67183b;

    /* renamed from: c  reason: collision with root package name */
    private ClientSampleModel f67184c;

    public a(IotClientBean iotClientBean) {
        this.f67183b = iotClientBean;
    }

    public a(ClientBean clientBean) {
        this.f67182a = clientBean;
    }

    private int a(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null) {
            return -1;
        }
        if (str2 == null) {
            return 1;
        }
        return str.compareToIgnoreCase(str2);
    }

    /* renamed from: c */
    public int compareTo(a aVar) {
        String str;
        String str2;
        String str3;
        ClientBean clientBean = this.f67182a;
        String str4 = null;
        if (clientBean != null) {
            str2 = clientBean.getName();
            str = this.f67182a.getClientType();
        } else {
            IotClientBean iotClientBean = this.f67183b;
            if (iotClientBean != null) {
                str2 = iotClientBean.getName();
                str = "iot_device";
            } else {
                str2 = null;
                str = null;
            }
        }
        ClientBean e10 = aVar.e();
        IotClientBean h10 = aVar.h();
        if (e10 != null) {
            String name = e10.getName();
            str4 = e10.getClientType();
            str3 = name;
        } else if (h10 != null) {
            str3 = h10.getName();
            str4 = "iot_device";
        } else {
            str3 = null;
        }
        if ("iot_device".equals(str) && "iot_device".equals(str4)) {
            return a(str2, str3);
        }
        if ("iot_device".equals(str)) {
            return -1;
        }
        if ("iot_device".equals(str4)) {
            return 1;
        }
        return a(str2, str3);
    }

    public ClientBean e() {
        return this.f67182a;
    }

    public ClientSampleModel g() {
        return this.f67184c;
    }

    public String getName() {
        ClientBean clientBean = this.f67182a;
        if (clientBean != null) {
            return clientBean.getName();
        }
        IotClientBean iotClientBean = this.f67183b;
        if (iotClientBean != null) {
            return iotClientBean.getName();
        }
        return null;
    }

    public IotClientBean h() {
        return this.f67183b;
    }

    public String j() {
        ClientBean clientBean = this.f67182a;
        if (clientBean != null) {
            return clientBean.getMac();
        }
        IotClientBean iotClientBean = this.f67183b;
        if (iotClientBean != null) {
            return ExtensionsKt.o(iotClientBean);
        }
        return null;
    }

    public boolean k() {
        ClientBean clientBean = this.f67182a;
        if (clientBean != null) {
            return clientBean.isOnline();
        }
        IotClientBean iotClientBean = this.f67183b;
        if (iotClientBean != null) {
            return iotClientBean.isOnline();
        }
        return false;
    }

    public void l(ClientBean clientBean) {
        this.f67182a = clientBean;
    }

    public void m(ClientSampleModel clientSampleModel) {
        this.f67184c = clientSampleModel;
    }

    public void p(IotClientBean iotClientBean) {
        this.f67183b = iotClientBean;
    }
}
