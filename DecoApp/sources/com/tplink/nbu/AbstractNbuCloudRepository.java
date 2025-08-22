package com.tplink.nbu;

import android.util.Pair;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.cloud.define.CloudException;
import com.tplink.cloud.repository.e;
import com.tplink.nbu.exception.NbuCloudException;
import com.tplink.nbu.https.s;
import com.tplink.nbu.https.u;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mb.d;

public abstract class AbstractNbuCloudRepository extends e {

    /* renamed from: b  reason: collision with root package name */
    private static final Map<d, s> f57356b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private static final ArrayList<AbstractNbuCloudRepository> f57357c = new ArrayList<>();
    /* access modifiers changed from: protected */

    /* renamed from: a  reason: collision with root package name */
    public s f57358a;

    class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f57359a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ s f57360b;

        a(d dVar, s sVar) {
            this.f57359a = dVar;
            this.f57360b = sVar;
        }

        public void a() {
            AbstractNbuCloudRepository.o2(this.f57359a);
            this.f57360b.l();
            this.f57359a.j(this);
        }
    }

    class b implements s.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f57361a;

        b(d dVar) {
            this.f57361a = dVar;
        }

        public z<Boolean> a(boolean z10, String str) {
            ArrayList arrayList = new ArrayList();
            Map<String, Pair<String, Long>> e10 = this.f57361a.e();
            if (!z10) {
                for (Map.Entry next : e10.entrySet()) {
                    if (Objects.equals(((Pair) next.getValue()).first, str)) {
                        arrayList.add((String) next.getKey());
                    }
                }
            } else if (e10.containsKey(str)) {
                arrayList.add(str);
            }
            return arrayList.isEmpty() ? z.just(Boolean.FALSE) : AbstractNbuCloudRepository.q2(this.f57361a, arrayList);
        }

        public Map<String, Pair<String, Long>> b() {
            return this.f57361a.e().isEmpty() ? this.f57361a.i().j() : this.f57361a.e();
        }
    }

    public AbstractNbuCloudRepository(d dVar) {
        super(dVar);
        this.f57358a = v2(dVar, this);
    }

    public AbstractNbuCloudRepository(d dVar, u uVar) {
        super(dVar);
        this.f57358a = w2(dVar, this, uVar);
    }

    /* access modifiers changed from: private */
    public static void o2(d dVar) {
        f57356b.remove(dVar);
    }

    private static s.a p2(d dVar) {
        return new b(dVar);
    }

    /* access modifiers changed from: private */
    public static z<Boolean> q2(d dVar, List<String> list) {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams(list);
        appServiceUrlParams.setAccountId(dVar.d().getAccountId());
        return ((lb.u) dVar.h().m(lb.u.class)).m(dVar.g(), appServiceUrlParams).map(new a()).map(new b(dVar));
    }

    private static boolean r2(d dVar, AppServiceUrlListResult appServiceUrlListResult) {
        List<AppServiceUrlBean> serviceList = appServiceUrlListResult.getServiceList();
        if (serviceList == null || serviceList.isEmpty()) {
            return false;
        }
        for (AppServiceUrlBean next : serviceList) {
            if (String.valueOf(0).equals(next.getErrorCode())) {
                dVar.d().updateAppServerMap(next.getServiceId(), new Pair(next.getServiceUrl(), Long.valueOf(System.currentTimeMillis() + 86400000)));
            }
        }
        Iterator<AbstractNbuCloudRepository> it2 = f57357c.iterator();
        while (it2.hasNext()) {
            AbstractNbuCloudRepository next2 = it2.next();
            if (next2 != null && next2.s2()) {
                next2.x2();
                return true;
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AppServiceUrlListResult t2(CloudResult cloudResult) throws Exception {
        if (cloudResult.getErrorCode() == 0) {
            return (AppServiceUrlListResult) cloudResult.getResult();
        }
        throw new CloudException(cloudResult.getErrorCode(), cloudResult.getMsg());
    }

    private static s v2(d dVar, AbstractNbuCloudRepository abstractNbuCloudRepository) {
        Map<d, s> map = f57356b;
        s sVar = map.get(dVar);
        f57357c.add(abstractNbuCloudRepository);
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(dVar, p2(dVar));
        sVar2.p(abstractNbuCloudRepository.getCloudEventListener());
        map.put(dVar, sVar2);
        y2(dVar, sVar2);
        return sVar2;
    }

    private static s w2(d dVar, AbstractNbuCloudRepository abstractNbuCloudRepository, u uVar) {
        Map<d, s> map = f57356b;
        s sVar = map.get(dVar);
        f57357c.add(abstractNbuCloudRepository);
        if (sVar == null) {
            s sVar2 = new s(dVar, p2(dVar));
            sVar2.p(abstractNbuCloudRepository.getCloudEventListener());
            map.put(dVar, sVar2);
            y2(dVar, sVar2);
            sVar = sVar2;
        }
        com.tplink.nbu.base.a.a().e(abstractNbuCloudRepository, uVar);
        return sVar;
    }

    private static void y2(d dVar, s sVar) {
        dVar.b(new a(dVar, sVar));
    }

    /* access modifiers changed from: protected */
    public boolean isTokenExpired(Throwable th2) {
        return th2 instanceof NbuCloudException ? ((NbuCloudException) th2).getErrorCode() == -5001 : super.isTokenExpired(th2);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        f57357c.remove(this);
        com.tplink.nbu.base.a.a().c(this);
    }

    public boolean s2() {
        return false;
    }

    public void x2() {
    }
}
