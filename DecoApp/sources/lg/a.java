package lg;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.o;

public final /* synthetic */ class a implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f67227a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f67228b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f67229c;

    public /* synthetic */ a(k kVar, IotClientBean iotClientBean, ClientBean clientBean) {
        this.f67227a = kVar;
        this.f67228b = iotClientBean;
        this.f67229c = clientBean;
    }

    public final Object apply(Object obj) {
        return this.f67227a.u(this.f67228b, this.f67229c, (Boolean) obj);
    }
}
