package ei;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.s;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteSystemListResult;
import com.tplink.tpm5.component.more.routestatic.repository.g;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.List;

public class l extends h {

    /* renamed from: i  reason: collision with root package name */
    public static final int f66088i = 22;

    /* renamed from: e  reason: collision with root package name */
    private final g f66089e = ((g) t.c(this.f60585c).a(this.f60585c, g.class));

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f66090f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f66091g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f66092h = new SingleLiveEvent<>();

    public l(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(b bVar) throws Exception {
        this.f66091g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I() throws Exception {
        this.f66091g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f66091g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f66091g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean K(GenericNetwork genericNetwork) {
        return Boolean.valueOf(!this.f60585c.G());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f66090f.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        this.f66092h.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(b bVar) throws Exception {
        this.f66091g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O() throws Exception {
        this.f66091g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f66091g.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f66091g.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f66091g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f66091g.n(1);
    }

    private RouteStaticBean o(RouteStaticBean routeStaticBean) {
        routeStaticBean.setIp(r(routeStaticBean.getIp(), routeStaticBean.getMask()));
        return routeStaticBean;
    }

    private String r(String str, String str2) {
        String[] split = str.split("\\.");
        String[] split2 = str2.split("\\.");
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < split.length; i10++) {
            if (i10 > 0) {
                sb2.append('.');
            }
            sb2.append(Integer.parseInt(split[i10]) & Integer.parseInt(split2[i10]));
        }
        return sb2.toString();
    }

    public boolean A(String str) {
        return vd.b.j(str) && vd.b.r(str) && vd.b.s(str);
    }

    public boolean B(String str) {
        return vd.b.j(str) && vd.b.i(str);
    }

    public boolean C() {
        return this.f60585c.o0();
    }

    public boolean D() {
        return !this.f60585c.G();
    }

    public boolean E(String str, String str2, String str3, String str4) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        List<RouteStaticBean> f10 = u().f();
        if (f10 == null) {
            return false;
        }
        for (RouteStaticBean routeStaticBean : f10) {
            if (!routeStaticBean.getId().equals(str)) {
                if (!TextUtils.isEmpty(str2) && routeStaticBean.getName().equals(str2)) {
                    singleLiveEvent = this.f66091g;
                    i10 = 22;
                } else if (routeStaticBean.getIp().equals(r(str3, str4)) && routeStaticBean.getMask().equals(str4)) {
                    singleLiveEvent = this.f66091g;
                    i10 = s.a.f56569o1;
                }
                singleLiveEvent.n(Integer.valueOf(i10));
                return true;
            }
        }
        return false;
    }

    public boolean F() {
        return this.f60585c.P();
    }

    public boolean G() {
        return this.f60585c.n7();
    }

    public void S(RouteStaticBean routeStaticBean) {
        this.f66089e.w(o(routeStaticBean)).R(new i(this)).M(new j(this)).O(new k(this)).J0();
    }

    public void T(RouteStaticBean routeStaticBean) {
        this.f66089e.x(routeStaticBean).M(new c(this)).O(new d(this)).J0();
    }

    public void n(RouteStaticBean routeStaticBean) {
        this.f66089e.k(o(routeStaticBean)).R(new f(this)).M(new g(this)).O(new h(this)).J0();
    }

    public String p() {
        List<RouteStaticBean> f10 = u().f();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 1; i10 <= v(); i10++) {
            arrayList.add(getApplication().getString(R.string.route_static_description_name, new Object[]{Integer.valueOf(i10)}));
        }
        if (f10 != null) {
            for (RouteStaticBean name : f10) {
                arrayList.remove(name.getName());
            }
        }
        return (String) arrayList.get(0);
    }

    public LiveData<Boolean> q() {
        return r0.b(this.f60585c.w(), new b(this));
    }

    public void s() {
        this.f66089e.l().doOnError(new a(this)).subscribe();
    }

    public List<String> t() {
        return this.f66089e.m();
    }

    public LiveData<List<RouteStaticBean>> u() {
        return this.f66089e.n();
    }

    public int v() {
        return this.f66089e.o();
    }

    public LiveData<Integer> w() {
        return this.f66091g;
    }

    public void x() {
        this.f66089e.p().doOnError(new e(this)).subscribe();
    }

    public LiveData<k<RouteSystemListResult>> y() {
        return this.f66089e.q();
    }

    public boolean z(String str) {
        if (TextUtils.isEmpty(str) || getApplication().getString(R.string.route_static_empty_gateway).equals(str)) {
            return true;
        }
        return vd.b.j(str) && vd.b.i(str);
    }
}
