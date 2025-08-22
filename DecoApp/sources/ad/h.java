package ad;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.model.c;
import ol.g;

public final /* synthetic */ class h implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f53474a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Task f53475b;

    public /* synthetic */ h(k kVar, Task task) {
        this.f53474a = kVar;
        this.f53475b = task;
    }

    public final void accept(Object obj) {
        this.f53474a.u(this.f53475b, (c) obj);
    }
}
