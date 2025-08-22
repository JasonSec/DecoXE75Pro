package wh;

import com.tplink.tpm5.component.more.portforwarding.repository.bo.PortForwardingBean;
import ol.o;

public final /* synthetic */ class j implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q f68293a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f68294b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ PortForwardingBean f68295c;

    public /* synthetic */ j(q qVar, String str, PortForwardingBean portForwardingBean) {
        this.f68293a = qVar;
        this.f68294b = str;
        this.f68295c = portForwardingBean;
    }

    public final Object apply(Object obj) {
        return this.f68293a.G(this.f68294b, this.f68295c, (Boolean) obj);
    }
}
