package oa;

import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.bean.UserContext;
import java.util.List;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private UserContext f49493a;

    /* renamed from: b  reason: collision with root package name */
    private List<DeviceContext> f49494b;

    /* renamed from: c  reason: collision with root package name */
    private a f49495c;

    private void b(c cVar, c cVar2) {
        if (cVar2 != null) {
            if (cVar2.e() != null) {
                cVar.f49493a = cVar2.e();
            }
            if (cVar2.d() != null) {
                cVar.f49494b = cVar2.d();
            }
            if (cVar2.c() != null) {
                cVar.f49495c = cVar2.c();
            }
        }
    }

    /* renamed from: a */
    public c clone() {
        c cVar = new c();
        b(cVar, this);
        return cVar;
    }

    public a c() {
        return this.f49495c;
    }

    public List<DeviceContext> d() {
        return this.f49494b;
    }

    public UserContext e() {
        return this.f49493a;
    }

    public void f(a aVar) {
        this.f49495c = aVar;
    }

    public void g(List<DeviceContext> list) {
        this.f49494b = list;
    }

    public void h(UserContext userContext) {
        this.f49493a = userContext;
    }
}
