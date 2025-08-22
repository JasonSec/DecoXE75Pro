package cg;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.cloud.nbu.repo.notification.NbuNotificationIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.notification.j;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.nbu.bean.notification.NotificationClientBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import q4.a;

public class y extends h {

    /* renamed from: e  reason: collision with root package name */
    private final j f53763e = ((j) c.a(this.f60585c.g(), NbuNotificationIntegratedRepository.class));

    /* renamed from: f  reason: collision with root package name */
    private final k0 f53764f = ((k0) t.c(this.f60585c).a(this.f60585c, k0.class));

    /* renamed from: g  reason: collision with root package name */
    private final a f53765g = ClientModule.f72455a.a(this.f60585c);

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f53766h = new SingleLiveEvent<>();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f53767i = new SingleLiveEvent2<>();

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent2<ConnectionAlertBean> f53768j = new SingleLiveEvent2<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<ConnectionAlertBean> f53769k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<ConnectionAlertBean> f53770l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent<List<ConnectionAlertBean>> f53771m = new SingleLiveEvent<>();

    public y(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(ConnectionAlertBean connectionAlertBean, Integer num) throws Exception {
        connectionAlertBean.H(new NotificationClientBean(connectionAlertBean.t(), num, Arrays.asList(new Integer[]{1})));
        connectionAlertBean.G(false);
        this.f53768j.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(ConnectionAlertBean connectionAlertBean, Throwable th2) throws Exception {
        this.f53769k.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(ConnectionAlertBean connectionAlertBean, Throwable th2) throws Exception {
        this.f53769k.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(ConnectionAlertBean connectionAlertBean, Integer num) throws Exception {
        connectionAlertBean.H(new NotificationClientBean(connectionAlertBean.t(), num, Arrays.asList(new Integer[]{0})));
        connectionAlertBean.G(false);
        this.f53768j.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(ConnectionAlertBean connectionAlertBean, Throwable th2) throws Exception {
        this.f53769k.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(ConnectionAlertBean connectionAlertBean, Integer num, Throwable th2) throws Exception {
        connectionAlertBean.H(new NotificationClientBean(connectionAlertBean.t(), num, Arrays.asList(new Integer[]{0})));
        connectionAlertBean.G(true);
        this.f53768j.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(ConnectionAlertBean connectionAlertBean, Integer num) throws Exception {
        connectionAlertBean.H(new NotificationClientBean(connectionAlertBean.t(), num, Arrays.asList(new Integer[]{0, 1})));
        this.f53768j.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(b bVar) throws Exception {
        this.f53767i.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q() throws Exception {
        this.f53767i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        this.f53767i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(b bVar) throws Exception {
        this.f53771m.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f53771m.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Integer num, ConnectionAlertBean connectionAlertBean, List list) throws Exception {
        if (num != null) {
            connectionAlertBean.k().setAlertMethod(num);
        }
        if (list != null) {
            connectionAlertBean.k().setClientStatusList(list);
        }
        this.f53770l.n(connectionAlertBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(Throwable th2) throws Exception {
        this.f53770l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(b bVar) throws Exception {
        this.f53766h.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y() throws Exception {
        this.f53766h.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        this.f53766h.n(Boolean.FALSE);
    }

    private io.reactivex.a u(String str, Integer num, Integer num2) {
        return this.f53763e.H1(str, num, num2, this.f60585c.B());
    }

    public LiveData<List<ConnectionAlertBean>> A() {
        return this.f53771m;
    }

    public void B(List<NotificationClientBean> list) {
        z subscribeOn = z.fromCallable(new f(this, list)).doOnSubscribe(new p(this)).subscribeOn(io.reactivex.schedulers.b.d());
        SingleLiveEvent<List<ConnectionAlertBean>> singleLiveEvent = this.f53771m;
        Objects.requireNonNull(singleLiveEvent);
        subscribeOn.subscribe(new q(singleLiveEvent), new r(this));
    }

    public LiveData<ConnectionAlertBean> C() {
        return this.f53769k;
    }

    public LiveData<ConnectionAlertBean> D() {
        return this.f53768j;
    }

    public LiveData<Boolean> E() {
        return this.f53767i;
    }

    public LiveData<ConnectionAlertBean> F() {
        return this.f53770l;
    }

    public List<ConnectionAlertBean> G(List<NotificationClientBean> list) {
        ConnectionAlertBean connectionAlertBean;
        a aVar;
        String o10;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            HashMap hashMap = new HashMap();
            for (ClientBean next : this.f53764f.d0()) {
                String mac = next.getMac();
                if (mac != null) {
                    hashMap.put(mac.replace("-", ""), next);
                }
            }
            for (NotificationClientBean next2 : list) {
                Object obj = hashMap.get(next2.getClientId());
                if (obj instanceof ClientBean) {
                    ClientBean clientBean = (ClientBean) obj;
                    connectionAlertBean = new ConnectionAlertBean(clientBean.getName(), next2.getClientId(), clientBean.getClientType(), false, clientBean.isOnline(), next2, clientBean.getIp());
                    aVar = this.f53765g;
                    o10 = clientBean.getMac();
                } else if (obj instanceof IotClientBean) {
                    IotClientBean iotClientBean = (IotClientBean) obj;
                    connectionAlertBean = new ConnectionAlertBean(iotClientBean.getName(), next2.getClientId(), iotClientBean.getCategory().getName(), true, iotClientBean.isOnline(), next2, (String) null);
                    aVar = this.f53765g;
                    o10 = ExtensionsKt.o(iotClientBean);
                } else {
                    arrayList.add(new ConnectionAlertBean((String) null, next2.getClientId(), "other", false, false, next2, (String) null));
                }
                connectionAlertBean.J(aVar.m(o10));
                arrayList.add(connectionAlertBean);
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
        }
        return arrayList;
    }

    public LiveData<Boolean> H() {
        return this.f53766h;
    }

    public void a0(ConnectionAlertBean connectionAlertBean, Integer num, List<Integer> list) {
        String clientId = connectionAlertBean.k().getClientId();
        j jVar = this.f53763e;
        if (clientId == null) {
            clientId = "";
        }
        jVar.c0(clientId, num, this.f60585c.B(), list == null ? new ArrayList<>() : list).L0(new g(this, num, connectionAlertBean, list), new h(this));
    }

    public void b0(boolean z10) {
        this.f53763e.J1(this.f60585c.B(), 2, Integer.valueOf(z10 ? 1 : 0), (Integer) null).R(new k(this)).L0(new l(this), new m(this));
    }

    public void v(ConnectionAlertBean connectionAlertBean, Integer num) {
        u(connectionAlertBean.t(), num, 1).L0(new n(this, connectionAlertBean, num), new o(this, connectionAlertBean));
    }

    public void w(ConnectionAlertBean connectionAlertBean, Integer num) {
        u(connectionAlertBean.t(), num, 0).L0(new i(this, connectionAlertBean, num), new j(this, connectionAlertBean));
    }

    public void x(ConnectionAlertBean connectionAlertBean, Integer num) {
        u(connectionAlertBean.t(), num, 0).O(new s(this, connectionAlertBean)).F(1, TimeUnit.SECONDS).l(u(connectionAlertBean.t(), num, 1).O(new t(this, connectionAlertBean, num))).K0(new u(this, connectionAlertBean, num));
    }

    public void y(String str) {
        this.f53763e.b2(this.f60585c.B(), str).R(new v(this)).L0(new w(this), new x(this));
    }

    /* renamed from: z */
    public List<ConnectionAlertBean> S(List<NotificationClientBean> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (list != null) {
            for (NotificationClientBean clientId : list) {
                arrayList2.add(clientId.getClientId());
            }
        }
        if (this.f60585c.l2()) {
            for (ClientBean next : this.f53764f.d0()) {
                String mac = next.getMac();
                if (mac != null) {
                    String replace = mac.replace("-", "");
                    if (!arrayList2.contains(replace) && !arrayList3.contains(replace)) {
                        ConnectionAlertBean connectionAlertBean = new ConnectionAlertBean(next.getName(), replace, next.getClientType(), false, next.isOnline(), (NotificationClientBean) null, next.getIp());
                        connectionAlertBean.J(this.f53765g.m(next.getMac()));
                        arrayList.add(connectionAlertBean);
                        arrayList3.add(replace);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            return arrayList;
        } else if (arrayList2.isEmpty()) {
            return arrayList;
        } else {
            return null;
        }
    }
}
