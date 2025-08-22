package cg;

import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import ol.g;

public final /* synthetic */ class o implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f53747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertBean f53748b;

    public /* synthetic */ o(y yVar, ConnectionAlertBean connectionAlertBean) {
        this.f53747a = yVar;
        this.f53748b = connectionAlertBean;
    }

    public final void accept(Object obj) {
        this.f53747a.J(this.f53748b, (Throwable) obj);
    }
}
