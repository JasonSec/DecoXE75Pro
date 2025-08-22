package lg;

import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import ol.o;

public final /* synthetic */ class s implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i0 f67272a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ IotClientBean f67273b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientBean f67274c;

    public /* synthetic */ s(i0 i0Var, IotClientBean iotClientBean, ClientBean clientBean) {
        this.f67272a = i0Var;
        this.f67273b = iotClientBean;
        this.f67274c = clientBean;
    }

    public final Object apply(Object obj) {
        return this.f67272a.C(this.f67273b, this.f67274c, (Boolean) obj);
    }
}
