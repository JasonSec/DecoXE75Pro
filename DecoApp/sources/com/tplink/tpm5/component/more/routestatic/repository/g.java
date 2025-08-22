package com.tplink.tpm5.component.more.routestatic.repository;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticBean;
import com.tplink.tpm5.component.more.routestatic.repository.bo.RouteStaticRemoveBean;
import com.tplink.tpm5.component.more.routestatic.repository.bo.params.RouteStaticRemoveParams;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteStaticAddResult;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteStaticListResult;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteStaticRemoveResult;
import com.tplink.tpm5.component.more.routestatic.repository.bo.result.RouteSystemListResult;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class g extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final int f64656f = 32;

    /* renamed from: g  reason: collision with root package name */
    private static final Comparator<String> f64657g = new a();

    /* renamed from: a  reason: collision with root package name */
    private int f64658a = 32;

    /* renamed from: b  reason: collision with root package name */
    private final List<String> f64659b = new ArrayList(Arrays.asList(new String[]{"wan", "lan"}));

    /* renamed from: c  reason: collision with root package name */
    private final f0<List<RouteStaticBean>> f64660c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<RouteSystemListResult>> f64661d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private List<RouteStaticBean> f64662e = new ArrayList();

    class a implements Comparator<String> {
        a() {
        }

        /* renamed from: a */
        public int compare(String str, String str2) {
            if (TextUtils.equals(str, str2)) {
                return 0;
            }
            if (TextUtils.equals(str, "wan")) {
                return -1;
            }
            return TextUtils.equals(str2, "wan") ? 1 : 0;
        }
    }

    protected g(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    /* renamed from: A */
    public void s(RouteStaticBean routeStaticBean) {
        for (RouteStaticBean next : this.f64662e) {
            if (next.getId().equals(routeStaticBean.getId())) {
                next.setEnable(routeStaticBean.isEnable());
                if (routeStaticBean.getName() != null) {
                    next.setName(routeStaticBean.getName());
                }
                if (routeStaticBean.getIp() != null) {
                    next.setIp(routeStaticBean.getIp());
                }
                if (routeStaticBean.getGateway() != null) {
                    next.setGateway(routeStaticBean.getGateway());
                }
                if (routeStaticBean.getMask() != null) {
                    next.setMask(routeStaticBean.getMask());
                }
                if (routeStaticBean.getInterfaceType() != null) {
                    next.setInterfaceType(routeStaticBean.getInterfaceType());
                }
                this.f64660c.n(this.f64662e);
                return;
            }
        }
    }

    private void B(RouteStaticBean routeStaticBean) {
        Iterator<RouteStaticBean> it2 = this.f64662e.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(it2.next().getId(), routeStaticBean.getId())) {
                it2.remove();
            }
        }
        this.f64660c.n(this.f64662e);
    }

    /* access modifiers changed from: private */
    /* renamed from: C */
    public void u(List<RouteStaticBean> list, RouteStaticRemoveResult routeStaticRemoveResult) {
        if (routeStaticRemoveResult != null && routeStaticRemoveResult.getRouteStaticIdList() != null) {
            ArrayList arrayList = new ArrayList();
            for (RouteStaticRemoveBean next : routeStaticRemoveResult.getRouteStaticIdList()) {
                if (next.getErrorCode() == 0) {
                    arrayList.add(next.getId());
                }
            }
            Iterator<RouteStaticBean> it2 = list.iterator();
            while (it2.hasNext()) {
                if (arrayList.contains(it2.next().getId())) {
                    it2.remove();
                }
            }
            y(list);
        }
    }

    /* access modifiers changed from: private */
    public void D(@NonNull RouteStaticListResult routeStaticListResult) {
        this.f64658a = routeStaticListResult.getMaxCount();
        this.f64659b.clear();
        this.f64659b.addAll(routeStaticListResult.getInterfaceTypeList());
        Collections.sort(this.f64659b, f64657g);
        this.f64662e.clear();
        this.f64662e.addAll(routeStaticListResult.getRouteStaticList());
        this.f64660c.n(this.f64662e);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t(RouteStaticBean routeStaticBean, b bVar) throws Exception {
        B(routeStaticBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(List list, Throwable th2) throws Exception {
        y(list);
    }

    private void y(List<RouteStaticBean> list) {
        this.f64662e.clear();
        for (RouteStaticBean a10 : list) {
            this.f64662e.add((RouteStaticBean) com.tplink.libtputility.serialize.a.a(a10));
        }
        this.f64660c.n(this.f64662e);
    }

    /* access modifiers changed from: private */
    /* renamed from: z */
    public void r(@NonNull RouteStaticBean routeStaticBean, @NonNull RouteStaticAddResult routeStaticAddResult) {
        routeStaticBean.setId(routeStaticAddResult.getId());
        this.f64662e.add(0, routeStaticBean);
        this.f64660c.n(this.f64662e);
    }

    public io.reactivex.a k(RouteStaticBean routeStaticBean) {
        return postRequestForSet(r.M6, routeStaticBean, RouteStaticAddResult.class).V(new c(this, routeStaticBean)).t0();
    }

    public z<RouteStaticListResult> l() {
        return postRequestForGet(r.L6, null, RouteStaticListResult.class).V(new b(this)).N1();
    }

    public List<String> m() {
        return this.f64659b;
    }

    public LiveData<List<RouteStaticBean>> n() {
        return this.f64660c;
    }

    public int o() {
        return this.f64658a;
    }

    public z<RouteSystemListResult> p() {
        return postRequestForGet((short) r.P6, null, RouteSystemListResult.class, this.f64661d).N1();
    }

    public LiveData<k<RouteSystemListResult>> q() {
        return this.f64661d;
    }

    public io.reactivex.a w(RouteStaticBean routeStaticBean) {
        return postRequestForSet(r.O6, routeStaticBean, RouteStaticListResult.class).Q(new a(this, routeStaticBean)).t0();
    }

    public io.reactivex.a x(RouteStaticBean routeStaticBean) {
        RouteStaticRemoveParams routeStaticRemoveParams = new RouteStaticRemoveParams();
        routeStaticRemoveParams.setRouteStaticIdList(Collections.singletonList(routeStaticBean.getId()));
        ArrayList arrayList = new ArrayList();
        for (RouteStaticBean a10 : this.f64662e) {
            arrayList.add((RouteStaticBean) com.tplink.libtputility.serialize.a.a(a10));
        }
        return postRequestForSet(r.N6, routeStaticRemoveParams, RouteStaticRemoveResult.class).U(new d(this, routeStaticBean)).V(new e(this, arrayList)).S(new f(this, arrayList)).t0();
    }
}
