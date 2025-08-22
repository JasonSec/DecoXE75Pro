package com.tplink.tpm5.component.network.client.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.network.client.repository.bo.AccessControlModeBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientAccessSetParams;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientBlockParams;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientMacParams;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientRemoveParams;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientSetParams;
import com.tplink.tpm5.component.network.client.repository.bo.params.ClientUnblockParams;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientAccessResult;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientBlockListResult;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientListResult;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientSpeedListResult;
import com.tplink.tpm5.component.network.client.repository.bo.result.ClientWhiteListResult;
import com.tplink.tpm5.component.network.message.repository.p;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class k0 extends d {
    private static final Map<String, String> E = new HashMap();
    private static final String F = "clientModel";
    private static final String G = "clientListNewC";
    private static final String H = "speedListNewC";
    private static final String I = "deviceBlockBeanListNewC";
    private static final String J = "deviceAccessBeanListNewC";
    private static final String K = "deviceWhiteBeanListNewC";
    private static final int L = 0;
    private static final int M = 1;
    private static final int N = 2;
    private static final int O = 3;
    private final SingleLiveEvent<List<ClientBlockBean>> A = new SingleLiveEvent<>();
    private final SingleLiveEvent<List<ClientBlockBean>> B = new SingleLiveEvent<>();
    private final SingleLiveEvent<List<ClientAccessBean>> C = new SingleLiveEvent<>();
    private final f0<AccessControlModeBean> D = new f0<>();

    /* renamed from: a  reason: collision with root package name */
    private int f72491a;

    /* renamed from: b  reason: collision with root package name */
    private int f72492b = 64;

    /* renamed from: c  reason: collision with root package name */
    private final List<ClientBean> f72493c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, ClientBean> f72494d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private final List<ClientSpeedBean> f72495e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final List<ClientBean> f72496f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private int f72497g = 128;

    /* renamed from: h  reason: collision with root package name */
    private int f72498h = 128;

    /* renamed from: i  reason: collision with root package name */
    private final List<ClientBlockBean> f72499i = new ArrayList();

    /* renamed from: j  reason: collision with root package name */
    private final List<ClientAccessBean> f72500j = new ArrayList();

    /* renamed from: k  reason: collision with root package name */
    private final List<ClientBlockBean> f72501k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final List<ClientBlockBean> f72502l = new ArrayList();

    /* renamed from: m  reason: collision with root package name */
    private final List<ClientBlockBean> f72503m = new ArrayList();

    /* renamed from: n  reason: collision with root package name */
    private AccessControlModeBean f72504n = null;

    /* renamed from: o  reason: collision with root package name */
    private a f72505o;

    /* renamed from: p  reason: collision with root package name */
    private int f72506p = 0;

    /* renamed from: q  reason: collision with root package name */
    private int f72507q = 0;

    /* renamed from: r  reason: collision with root package name */
    private int f72508r = 0;

    /* renamed from: s  reason: collision with root package name */
    private int f72509s = 0;

    /* renamed from: t  reason: collision with root package name */
    private int f72510t = 0;

    /* renamed from: u  reason: collision with root package name */
    private int f72511u = 0;

    /* renamed from: v  reason: collision with root package name */
    private int f72512v = 0;

    /* renamed from: w  reason: collision with root package name */
    private boolean f72513w = false;

    /* renamed from: x  reason: collision with root package name */
    private final SingleLiveEvent<k<List<ClientBean>>> f72514x = new SingleLiveEvent<>();

    /* renamed from: y  reason: collision with root package name */
    private final SingleLiveEvent<ClientSpeedListResult> f72515y = new SingleLiveEvent<>();

    /* renamed from: z  reason: collision with root package name */
    private final SingleLiveEvent<ClientSpeedBean> f72516z = new SingleLiveEvent<>();

    public interface a {
        Map<String, String> a(String str, Class<Map> cls);
    }

    protected k0(c cVar) {
        super(cVar);
        loadListFromDatabase(G, ClientBean.class).p1(new f0(this));
        loadListFromDatabase(H, ClientSpeedBean.class).p1(new g0(this));
        loadListFromDatabase(I, ClientBlockBean.class).p1(new h0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A1(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f72493c.clear();
            this.f72493c.addAll(list);
            this.f72514x.n(k.k(d0()));
            z2();
            return;
        }
        this.f72514x.n(k.k(new ArrayList()));
    }

    /* access modifiers changed from: private */
    public void A2(ClientListResult clientListResult) {
        X(clientListResult);
        this.f72491a = clientListResult.getPriorityCountMax();
        this.f72492b = clientListResult.getSpeedLimitCountMax();
        this.f72493c.clear();
        this.f72494d.clear();
        if (clientListResult.getClientList() != null && !clientListResult.getClientList().isEmpty()) {
            for (ClientBean next : clientListResult.getClientList()) {
                if (!d1(next)) {
                    this.f72493c.add(next);
                }
            }
            z2();
            clientListResult.getClientList().clear();
            clientListResult.getClientList().addAll(this.f72493c);
        }
        saveToDatabase(G, this.f72493c);
        this.f72514x.n(k.m(d0()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B1(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f72495e.clear();
            this.f72495e.addAll(list);
            ClientSpeedListResult clientSpeedListResult = new ClientSpeedListResult();
            clientSpeedListResult.setClientSpeedList(s0());
            this.f72515y.n(clientSpeedListResult);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f72499i.clear();
            this.f72499i.addAll(list);
            this.A.n(x0());
            return;
        }
        this.A.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(List list, b bVar) throws Exception {
        Q();
        Z1(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1() throws Exception {
        saveToDatabase(K, this.f72501k);
        l0().subscribe();
    }

    private List<ClientBean> F0() {
        return v0(2);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(Throwable th2) throws Exception {
        e2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(List list, b bVar) throws Exception {
        S();
        a2(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1() throws Exception {
        saveToDatabase(G, this.f72493c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I1(Throwable th2) throws Exception {
        g2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J1(ClientAccessSetParams clientAccessSetParams, String str, p pVar) throws Exception {
        X1(clientAccessSetParams.getClientList());
        saveToDatabase(J, this.f72500j);
        ClientBlockBean clientBlockBean = new ClientBlockBean(str, str);
        if (clientAccessSetParams.isEnable()) {
            P(Collections.singletonList(clientBlockBean));
            saveToDatabase(K, this.f72501k);
        }
        pVar.p0(xd.a.e(str), true, clientAccessSetParams.isEnable());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K1(Throwable th2) throws Exception {
        this.C.n(w0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M1(AccessControlModeBean accessControlModeBean, b bVar) throws Exception {
        this.D.n(accessControlModeBean);
    }

    private void N(ClientBean clientBean) {
        if (clientBean.isOnline()) {
            this.f72512v++;
            if (clientBean.getLinkedDeviceInfo() != null) {
                this.f72513w = true;
            }
            if ("guest".equals(clientBean.getInterfaceType())) {
                this.f72508r++;
            } else if ("iot".equals(clientBean.getInterfaceType())) {
                this.f72510t++;
            } else {
                this.f72506p++;
            }
        } else if ("guest".equals(clientBean.getInterfaceType())) {
            this.f72509s++;
        } else if ("iot".equals(clientBean.getInterfaceType())) {
            this.f72511u++;
        } else {
            this.f72507q++;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N1(Throwable th2) throws Exception {
        this.D.n(this.f72504n);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O1() throws Exception {
        saveToDatabase(G, this.f72493c);
    }

    private void P(List<ClientBlockBean> list) {
        if (list != null && !list.isEmpty()) {
            V1(this.f72501k, list);
            this.f72514x.n(k.m(d0()));
            this.B.n(y0());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P1(Throwable th2) throws Exception {
        g2();
    }

    private void Q() {
        this.f72503m.clear();
        for (ClientBlockBean next : this.f72501k) {
            if (next != null) {
                this.f72503m.add(next.clone());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q1(List list, b bVar) throws Exception {
        S();
        l2(list);
    }

    private void R() {
        this.f72502l.clear();
        for (ClientBlockBean next : this.f72499i) {
            if (next != null) {
                this.f72502l.add(next.clone());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R1(List list, b bVar) throws Exception {
        R();
        y2(list);
    }

    private void S() {
        this.f72496f.clear();
        Iterator it2 = new ArrayList(this.f72493c).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (clientBean != null) {
                this.f72496f.add(clientBean.clone());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S1() throws Exception {
        saveToDatabase(I, this.f72499i);
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(l0());
        if (((c) this.networkContext).k2()) {
            arrayList.add(q0());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    private void T(List<ClientBlockBean> list) {
        ClientBean n02;
        if (list != null && !list.isEmpty()) {
            V1(this.f72499i, list);
            for (int i10 = 0; i10 < list.size(); i10++) {
                ClientBlockBean clientBlockBean = list.get(i10);
                if (!(clientBlockBean == null || clientBlockBean.getMac() == null || (n02 = n0(clientBlockBean.getMac())) == null)) {
                    n02.setOnline(Boolean.FALSE);
                }
            }
            this.f72514x.n(k.m(d0()));
            this.A.n(x0());
        }
    }

    private <T> List<T> T0(List<ClientBean> list, List<T> list2, List<String> list3, ClientBean clientBean, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean2 = (ClientBean) it2.next();
            Iterator it3 = new ArrayList(list2).iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                if (next instanceof OwnerClientBean) {
                    if (!clientBean2.isUnknownClient(str)) {
                        if (clientBean2.getName().equals(((OwnerClientBean) next).getName())) {
                            if (list3 != null) {
                                if (list3.contains(clientBean2.getMac())) {
                                }
                            }
                        }
                    }
                } else if (!(next instanceof ClientBean)) {
                    if (next instanceof OwnerBean) {
                        OwnerBean ownerBean = (OwnerBean) next;
                        if (!clientBean.getMac().equals(clientBean2.getMac())) {
                            if (ownerBean.getAvailableStatus()) {
                                if (Objects.equals(clientBean.getName(), clientBean2.getName())) {
                                    if (Objects.equals(clientBean2.getOwnerId(), ownerBean.getOwnerId())) {
                                        if (arrayList2.contains(clientBean2.getOwnerId())) {
                                        }
                                    }
                                }
                            }
                        }
                    } else if (next instanceof com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) {
                        com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean ownerBean2 = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) next;
                        if (!clientBean.getMac().equals(clientBean2.getMac())) {
                            if (Objects.equals(clientBean.getName(), clientBean2.getName())) {
                                if (Objects.equals(clientBean2.getOwnerId(), ownerBean2.getOwnerId())) {
                                    if (arrayList2.contains(clientBean2.getOwnerId())) {
                                    }
                                }
                            }
                        }
                    }
                    arrayList.add(next);
                    arrayList2.add(clientBean2.getOwnerId());
                } else if (!clientBean2.isUnknownClient(str)) {
                    if (clientBean2.getName().equals(((ClientBean) next).getName())) {
                        if (list3 != null) {
                            if (list3.contains(clientBean2.getMac())) {
                            }
                        }
                    }
                }
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T1(Throwable th2) throws Exception {
        f2();
    }

    private static String U1(String str) {
        if (str == null || str.length() != 12) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int i10 = 11;
        while (true) {
            if (i10 >= 0) {
                char c10 = charArray[i10];
                if ('9' != c10) {
                    if ('F' != c10) {
                        charArray[i10] = (char) (c10 + 1);
                        break;
                    }
                    charArray[i10] = '0';
                    i10--;
                } else {
                    charArray[i10] = 'A';
                    break;
                }
            } else {
                break;
            }
        }
        if (i10 != -1) {
            return new String(charArray);
        }
        return null;
    }

    private static boolean V(String str, String str2) {
        String replace = str.replace("-", "");
        String U1 = U1(U1(str2.replace("-", "")));
        if (U1 == null || replace.length() != 12 || U1.length() != 12) {
            return false;
        }
        return replace.substring(0, 1).equals(U1.substring(0, 1)) && replace.substring(2, 12).equals(U1.substring(2, 12));
    }

    private void V1(List<ClientBlockBean> list, List<ClientBlockBean> list2) {
        boolean z10;
        if (!list2.isEmpty()) {
            ArrayList arrayList = new ArrayList(list2);
            if (list.isEmpty()) {
                list.addAll(arrayList);
                return;
            }
            int i10 = 0;
            while (i10 < arrayList.size()) {
                Iterator<ClientBlockBean> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (j1(it2.next(), (ClientBlockBean) arrayList.get(i10))) {
                            z10 = true;
                            break;
                        }
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    arrayList.remove(i10);
                } else {
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                list.addAll(arrayList);
            }
        }
    }

    private void X(ClientListResult clientListResult) {
        String str;
        a aVar;
        Map<String, String> map = E;
        if (map.isEmpty() && (aVar = this.f72505o) != null) {
            map.putAll(aVar.a("mac_oui.json", Map.class));
        }
        for (ClientBean next : clientListResult.getClientList()) {
            if (next.getName() == null || next.getName().isEmpty()) {
                String str2 = "";
                if (next.getMac() != null) {
                    Map<String, String> map2 = E;
                    if (!map2.isEmpty() && (str = map2.get(next.getMac().substring(0, 8).replace("-", str2).replace(":", str2))) != null) {
                        str2 = str;
                    }
                }
                next.setName(str2);
            }
            if (((c) this.networkContext).Y1() && !TextUtils.isEmpty(next.getCustomClientType())) {
                if (TextUtils.isEmpty(next.getClientTypeBackup()) && !Objects.equals(next.getClientType(), next.getCustomClientType())) {
                    next.setClientTypeBackup(next.getClientType());
                }
                next.setClientType(next.getCustomClientType());
            }
        }
    }

    private void X1(List<String> list) {
        boolean z10;
        if (list != null && !list.isEmpty()) {
            int i10 = 0;
            while (i10 < this.f72500j.size()) {
                Iterator<String> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    String next = it2.next();
                    if (next != null && next.equals(this.f72500j.get(i10).getMac())) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    this.f72500j.remove(i10);
                } else {
                    i10++;
                }
            }
            this.C.n(w0());
        }
    }

    private boolean Z0(Throwable th2) {
        return (th2 instanceof TMPException) && -5201 == ((TMPException) th2).getErrCode();
    }

    private void Z1(List<String> list) {
        boolean z10;
        if (list != null && !list.isEmpty()) {
            int i10 = 0;
            while (i10 < this.f72501k.size()) {
                Iterator<String> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    String next = it2.next();
                    if (next != null && next.equals(this.f72501k.get(i10).getMac())) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    this.f72501k.remove(i10);
                } else {
                    i10++;
                }
            }
            this.B.n(y0());
        }
    }

    private void a2(List<ClientBean> list) {
        ClientBean n02;
        if (list != null && !list.isEmpty()) {
            for (ClientBean next : list) {
                if (!(next == null || next.getMac() == null || (n02 = n0(next.getMac())) == null)) {
                    this.f72493c.remove(n02);
                }
            }
            this.f72514x.n(k.m(d0()));
        }
    }

    private boolean c1(ClientBean clientBean, int i10) {
        if (i10 == 1) {
            return clientBean.isOnline();
        }
        if (i10 == 2) {
            return !clientBean.isOnlyIPV6Client();
        }
        if (i10 != 3) {
            return true;
        }
        return !TextUtils.isEmpty(clientBean.getIpv6());
    }

    private boolean d1(ClientBean clientBean) {
        if (!(clientBean == null || clientBean.getMac() == null)) {
            for (GenericDevice next : ((c) this.networkContext).i()) {
                if (!(next == null || next.getDeviceMac() == null)) {
                    String deviceMac = next.getDeviceMac();
                    if (clientBean.getMac().equals(deviceMac) || V(clientBean.getMac(), deviceMac)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void d2() {
        this.f72512v = 0;
        this.f72506p = 0;
        this.f72507q = 0;
        this.f72508r = 0;
        this.f72509s = 0;
        this.f72510t = 0;
        this.f72511u = 0;
    }

    private void e2() {
        this.f72501k.clear();
        this.f72501k.addAll(this.f72503m);
        saveToDatabase(K, this.f72501k);
        this.B.n(y0());
    }

    private void f2() {
        this.f72499i.clear();
        this.f72499i.addAll(this.f72502l);
        saveToDatabase(I, this.f72499i);
        this.A.n(x0());
    }

    private void g2() {
        this.f72493c.clear();
        this.f72493c.addAll(this.f72496f);
        z2();
        saveToDatabase(G, this.f72493c);
        this.f72514x.n(k.m(d0()));
    }

    private boolean j1(ClientBlockBean clientBlockBean, ClientBlockBean clientBlockBean2) {
        return clientBlockBean.getMac() != null ? clientBlockBean.getMac().equalsIgnoreCase(clientBlockBean2.getMac()) : clientBlockBean2.getMac() == null;
    }

    private boolean k1(Throwable th2) {
        return (th2 instanceof TMPException) && -5701 == ((TMPException) th2).getErrCode();
    }

    private void l2(List<ClientBean> list) {
        if (list != null && !list.isEmpty()) {
            for (ClientBean j22 : list) {
                j2(j22);
            }
            this.f72514x.n(k.m(d0()));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m1(List list, b bVar) throws Exception {
        S();
        Q();
        P(list);
    }

    private ClientBean n0(String str) {
        Iterator it2 = new ArrayList(this.f72493c).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (str != null && str.equals(clientBean.getMac())) {
                return clientBean;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n1() throws Exception {
        saveToDatabase(K, this.f72501k);
        l0().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o1(Throwable th2) throws Exception {
        e2();
        g2();
        if (!k1(th2)) {
            l0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p1(List list, b bVar) throws Exception {
        S();
        R();
        T(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q1() throws Exception {
        saveToDatabase(I, this.f72499i);
        l0().subscribe();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r1(Throwable th2) throws Exception {
        f2();
        g2();
        if (!Z0(th2)) {
            l0().subscribe();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ ClientListResult s1() throws Exception {
        List<ClientBean> d02 = d0();
        ClientListResult clientListResult = new ClientListResult();
        clientListResult.setClientList(d02);
        return clientListResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 t1(ClientListResult clientListResult) throws Exception {
        if (clientListResult.getClientList().isEmpty()) {
            return l0().onErrorReturnItem(clientListResult);
        }
        l0().subscribe();
        return z.just(clientListResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u1(AccessControlModeBean accessControlModeBean) throws Exception {
        this.f72504n = accessControlModeBean;
        this.D.n(accessControlModeBean);
    }

    private List<ClientBean> v0(int i10) {
        ArrayList arrayList = new ArrayList();
        d2();
        this.f72513w = false;
        Iterator it2 = new ArrayList(this.f72493c).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (clientBean != null && c1(clientBean, i10)) {
                arrayList.add(clientBean.clone());
                N(clientBean);
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v1(ClientAccessResult clientAccessResult) throws Exception {
        this.f72500j.clear();
        if (clientAccessResult != null) {
            if (clientAccessResult.getClientList() != null) {
                this.f72500j.addAll(clientAccessResult.getClientList());
            }
            if (clientAccessResult.getMaxCount() != null) {
                this.f72497g = clientAccessResult.getMaxCount().intValue();
            }
        }
        saveToDatabase(J, this.f72500j);
        this.C.n(w0());
        if (clientAccessResult != null && clientAccessResult.getClientList() != null && !clientAccessResult.getClientList().isEmpty()) {
            p pVar = (p) t.a((c) this.networkContext, p.class);
            for (ClientAccessBean next : clientAccessResult.getClientList()) {
                pVar.t(xd.a.e(next.getMac()), next.getTimestamp(), next);
            }
            pVar.n0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w1(AccessControlModeBean accessControlModeBean) throws Exception {
        return AccessControlModeBean.Mode.WHITE_LIST.equals(accessControlModeBean.getAccessControlMode()) ? j0() : z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x1(ClientBlockListResult clientBlockListResult) throws Exception {
        this.f72499i.clear();
        if (clientBlockListResult != null) {
            if (clientBlockListResult.getClientBlockList() != null) {
                this.f72499i.addAll(clientBlockListResult.getClientBlockList());
            }
            if (clientBlockListResult.getMaxCount() != null) {
                this.f72497g = clientBlockListResult.getMaxCount().intValue();
            }
        }
        saveToDatabase(I, this.f72499i);
        this.A.n(x0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y1(ClientSpeedListResult clientSpeedListResult) throws Exception {
        this.f72495e.clear();
        if (clientSpeedListResult.getClientSpeedList() != null) {
            this.f72495e.addAll(clientSpeedListResult.getClientSpeedList());
        }
        saveToDatabase(H, this.f72495e);
        this.f72515y.n(clientSpeedListResult);
    }

    private void y2(List<String> list) {
        boolean z10;
        if (list != null && !list.isEmpty()) {
            int i10 = 0;
            while (i10 < this.f72499i.size()) {
                Iterator<String> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    String next = it2.next();
                    if (next != null && next.equals(this.f72499i.get(i10).getMac())) {
                        z10 = true;
                        break;
                    }
                }
                if (z10) {
                    this.f72499i.remove(i10);
                } else {
                    i10++;
                }
            }
            this.A.n(x0());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z1(ClientWhiteListResult clientWhiteListResult) throws Exception {
        this.f72501k.clear();
        if (clientWhiteListResult != null) {
            if (clientWhiteListResult.getClientList() != null) {
                this.f72501k.addAll(clientWhiteListResult.getClientList());
            }
            if (clientWhiteListResult.getMaxCount() != null) {
                this.f72498h = clientWhiteListResult.getMaxCount().intValue();
            }
        }
        saveToDatabase(K, this.f72501k);
        this.B.n(y0());
    }

    private void z2() {
        if (!this.f72493c.isEmpty()) {
            this.f72494d.clear();
            for (ClientBean next : this.f72493c) {
                if (!this.f72494d.containsKey(next.getMac())) {
                    this.f72494d.put(next.getMac(), next);
                }
            }
        }
    }

    public z<Boolean> A0() {
        return this.mAppDataStoreDAO.y();
    }

    public z<Boolean> B0() {
        return this.mNetworkDataStoreDAO.x();
    }

    public void B2(String str, List<OwnerClientBean> list) {
        ArrayList<ClientBean> arrayList = new ArrayList<>(this.f72493c);
        for (OwnerClientBean next : list) {
            for (ClientBean clientBean : arrayList) {
                if (next.getMacAddress().equals(clientBean.getMac())) {
                    clientBean.setOwnerId(str);
                }
            }
        }
        this.f72493c.clear();
        this.f72493c.addAll(arrayList);
        z2();
    }

    public z<Boolean> C0() {
        return this.mNetworkDataStoreDAO.y();
    }

    public int D0() {
        return this.f72509s;
    }

    public int E0() {
        return this.f72508r;
    }

    public List<ClientBean> G0() {
        return v0(3);
    }

    public int H0() {
        return this.f72511u;
    }

    public int I0() {
        return this.f72510t;
    }

    public z<Integer> J0(boolean z10, int i10) {
        return this.mNetworkDataStoreDAO.H(z10, i10);
    }

    public int K0() {
        return this.f72507q;
    }

    public int L0() {
        return this.f72506p;
    }

    public int M0() {
        return this.f72498h;
    }

    public int N0() {
        return this.f72497g;
    }

    public io.reactivex.a O(List<ClientBlockBean> list) {
        return postRequestForSet(r.P7, new ClientBlockParams(list), Boolean.class).t0().R(new o(this, list)).M(new p(this)).O(new q(this));
    }

    public int O0() {
        return this.f72491a;
    }

    public int P0() {
        return this.f72492b;
    }

    public int Q0() {
        return this.f72512v;
    }

    public z<Boolean> R0(String str) {
        return this.mAppDataStoreDAO.Q(str);
    }

    public List<HomeCareOwnerBean> S0(List<HomeCareOwnerBean> list, ClientBean clientBean) {
        List<ClientBean> d02 = d0();
        return (clientBean == null || d02 == null || d02.isEmpty()) ? Collections.emptyList() : T0(d02, list, (List<String>) null, clientBean, (String) null);
    }

    public io.reactivex.a U(List<ClientBlockBean> list) {
        return postRequestForSet(r.A, new ClientBlockParams(list), Boolean.class).t0().R(new z(this, list)).M(new a0(this)).O(new b0(this));
    }

    public List<OwnerBean> U0(List<OwnerBean> list, ClientBean clientBean) {
        List<ClientBean> d02 = d0();
        if (clientBean == null || d02 == null || d02.isEmpty()) {
            return null;
        }
        return T0(d02, list, (List<String>) null, clientBean, (String) null);
    }

    public List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> V0(List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> list, ClientBean clientBean) {
        List<ClientBean> d02 = d0();
        if (clientBean == null || d02 == null || d02.isEmpty()) {
            return null;
        }
        return T0(d02, list, (List<String>) null, clientBean, (String) null);
    }

    public z<ClientListResult> W() {
        return z.fromCallable(new a(this)).flatMap(new l(this));
    }

    public List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> W0(List<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> list, String str) {
        ArrayList arrayList = new ArrayList();
        List<ClientBean> d02 = d0();
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean ownerBean = (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean) it2.next();
            if (ownerBean != null) {
                ArrayList arrayList2 = new ArrayList();
                for (OwnerClientBean macAddress : ownerBean.getClientBean()) {
                    arrayList2.add(macAddress.getMacAddress());
                }
                if (!T0(d02, ownerBean.getClientBean(), arrayList2, (ClientBean) null, str).isEmpty()) {
                    arrayList.add(ownerBean);
                }
            }
        }
        return arrayList;
    }

    public void W1(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Iterator it2 = new ArrayList(this.f72493c).iterator();
            while (it2.hasNext()) {
                ClientBean clientBean = (ClientBean) it2.next();
                if (str.equals(clientBean.getMac())) {
                    clientBean.setSpaceId(str2);
                    this.f72514x.n(k.m(d0()));
                    return;
                }
            }
        }
    }

    public LiveData<List<ClientBlockBean>> X0() {
        return this.B;
    }

    public z<Boolean> Y() {
        return this.mNetworkDataStoreDAO.e();
    }

    public boolean Y0(ClientBean clientBean) {
        for (ClientBlockBean next : x0()) {
            if (Objects.equals(clientBean.getName(), next.getName()) && !Objects.equals(clientBean.getMac(), next.getMac())) {
                return true;
            }
        }
        return false;
    }

    public io.reactivex.a Y1(List<String> list) {
        return postRequestForSet(r.Q7, new ClientUnblockParams(list), Boolean.class).t0().R(new d(this, list)).M(new e(this)).O(new f(this));
    }

    public z<AccessControlModeBean> Z() {
        return postRequestForGet(r.M7, null, AccessControlModeBean.class).V(new w(this)).N1();
    }

    public LiveData<AccessControlModeBean> a0() {
        return this.D;
    }

    public boolean a1() {
        return this.f72514x.f() != null && (this.f72514x.f().g() || this.f72514x.f().j());
    }

    public LiveData<List<ClientAccessBean>> b0() {
        return this.C;
    }

    public boolean b1() {
        return this.f72513w;
    }

    public io.reactivex.a b2(List<ClientBean> list) {
        return postRequestForSet(r.f56325j1, new ClientRemoveParams(list), Boolean.class).t0().R(new g(this, list)).M(new h(this)).O(new i(this));
    }

    public Map<String, ClientBean> c0() {
        return this.f72494d;
    }

    public void c2() {
        this.mNetworkDataStoreDAO.q0(((c) this.networkContext).z(), false);
    }

    public List<ClientBean> d0() {
        return v0(0);
    }

    public List<ClientBean> e0(boolean z10) {
        return z10 ? d0() : F0();
    }

    public boolean e1() {
        return this.mAppDataStoreDAO.o0();
    }

    public int f0() {
        List<ClientBean> d02 = d0();
        int i10 = 0;
        if (d02 != null && !d02.isEmpty()) {
            for (ClientBean next : d02) {
                if (next != null && next.isEnablePriority()) {
                    i10++;
                }
            }
        }
        return i10;
    }

    public z<Boolean> f1(String str) {
        return this.mNetworkDataStoreDAO.l0(str);
    }

    public LiveData<List<ClientBlockBean>> g0() {
        return this.A;
    }

    public boolean g1() {
        AccessControlModeBean f10 = this.D.f();
        return ((c) this.networkContext).d9() && f10 != null && AccessControlModeBean.Mode.WHITE_LIST.equals(f10.getAccessControlMode()) && Boolean.TRUE.equals(f10.getGuestNetworkAccess());
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return F;
    }

    public z<ClientAccessResult> h0() {
        return postRequestForGet(r.R7, null, ClientAccessResult.class).V(new c(this)).N1();
    }

    public boolean h1() {
        return false;
    }

    public io.reactivex.a h2(ClientAccessSetParams clientAccessSetParams) {
        p pVar = (p) t.a((c) this.networkContext, p.class);
        String str = clientAccessSetParams.getClientList().get(0);
        return postRequestForSet(r.S7, clientAccessSetParams, Boolean.class).t0().M(new v(this, clientAccessSetParams, str, pVar)).O(new x(this)).L(new y(pVar, str, clientAccessSetParams));
    }

    public z<?> i0() {
        return Z().flatMap(new d0(this));
    }

    public z<Boolean> i1() {
        return this.mAppDataStoreDAO.t0();
    }

    public io.reactivex.a i2(AccessControlModeBean accessControlModeBean) {
        return postRequestForSet(r.N7, accessControlModeBean, Boolean.class).t0().R(new m(this, accessControlModeBean)).O(new n(this));
    }

    public z<?> j0() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(h0());
        arrayList.add(t0());
        return z.mergeDelayError(arrayList, 1);
    }

    public void j2(ClientBean clientBean) {
        Iterator it2 = new ArrayList(this.f72493c).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean2 = (ClientBean) it2.next();
            if (clientBean2.getMac().equals(clientBean.getMac())) {
                clientBean2.mergeClient(clientBean);
            }
        }
    }

    public z<ClientBlockListResult> k0() {
        return postRequestForGet(r.B, null, ClientBlockListResult.class).V(new j(this)).N1();
    }

    public void k2() {
        this.f72514x.n(k.m(d0()));
    }

    public z<ClientListResult> l0() {
        return postRequestForGet((short) r.f56456v, null, ClientListResult.class, 60).V(new k(this)).N1();
    }

    public boolean l1() {
        AccessControlModeBean f10 = this.D.f();
        return ((c) this.networkContext).d9() && f10 != null && f10.getAccessControlMode() != null && AccessControlModeBean.Mode.WHITE_LIST.equals(f10.getAccessControlMode());
    }

    public LiveData<k<List<ClientBean>>> m0() {
        return this.f72514x;
    }

    public io.reactivex.a m2(List<ClientBean> list) {
        return postRequestForSet(r.f56467w, new ClientSetParams(list), Boolean.class).t0().R(new i0(this, list)).M(new j0(this)).O(new b(this));
    }

    public void n2() {
        this.mNetworkDataStoreDAO.K0();
    }

    public z<ClientSpeedBean> o0(String str) {
        q<R> postRequestForGet = postRequestForGet(r.f56489y, new ClientMacParams(str), ClientSpeedBean.class);
        SingleLiveEvent<ClientSpeedBean> singleLiveEvent = this.f72516z;
        Objects.requireNonNull(singleLiveEvent);
        return postRequestForGet.V(new e0(singleLiveEvent)).N1();
    }

    public void o2() {
        this.mAppDataStoreDAO.l1();
    }

    public LiveData<ClientSpeedBean> p0() {
        return this.f72516z;
    }

    public void p2() {
        this.mAppDataStoreDAO.c1();
    }

    public z<ClientSpeedListResult> q0() {
        return postRequestForGet(r.f56478x, null, ClientSpeedListResult.class).V(new c0(this)).N1();
    }

    public void q2() {
        this.mNetworkDataStoreDAO.M0();
    }

    public LiveData<ClientSpeedListResult> r0() {
        return this.f72515y;
    }

    public void r2() {
        this.mNetworkDataStoreDAO.N0();
    }

    public List<ClientSpeedBean> s0() {
        ArrayList arrayList = new ArrayList();
        for (ClientSpeedBean next : this.f72495e) {
            if (next != null) {
                arrayList.add(next.clone());
            }
        }
        return arrayList;
    }

    public void s2(String str) {
        this.mNetworkDataStoreDAO.p1(str);
    }

    public z<ClientWhiteListResult> t0() {
        return postRequestForGet(r.O7, null, ClientWhiteListResult.class).V(new u(this)).N1();
    }

    public void t2(boolean z10, int i10) {
        this.mNetworkDataStoreDAO.Z0(z10, i10);
    }

    public List<ClientBean> u0() {
        return v0(1);
    }

    public void u2(a aVar) {
        this.f72505o = aVar;
    }

    public void v2() {
        this.mAppDataStoreDAO.x1();
    }

    public List<ClientAccessBean> w0() {
        ArrayList arrayList = new ArrayList();
        for (ClientAccessBean clientAccessBean : new ArrayList(this.f72500j)) {
            if (clientAccessBean != null) {
                arrayList.add(clientAccessBean.clone());
            }
        }
        return arrayList;
    }

    public void w2(String str, boolean z10) {
        this.mAppDataStoreDAO.y1(str, z10);
    }

    public List<ClientBlockBean> x0() {
        ArrayList arrayList = new ArrayList();
        for (ClientBlockBean clientBlockBean : new ArrayList(this.f72499i)) {
            if (clientBlockBean != null) {
                arrayList.add(clientBlockBean.clone());
            }
        }
        return arrayList;
    }

    public io.reactivex.a x2(List<String> list) {
        return postRequestForSet(r.C, new ClientUnblockParams(list), Boolean.class).t0().R(new r(this, list)).M(new s(this)).O(new t(this));
    }

    public List<ClientBlockBean> y0() {
        ArrayList arrayList = new ArrayList();
        for (ClientBlockBean clientBlockBean : new ArrayList(this.f72501k)) {
            if (clientBlockBean != null) {
                ClientBlockBean clone = clientBlockBean.clone();
                for (ClientBean next : u0()) {
                    if (Objects.equals(clientBlockBean.getMac(), next.getMac())) {
                        clone.setIp(next.getIp());
                    }
                }
                arrayList.add(clone);
            }
        }
        return arrayList;
    }

    public z<Boolean> z0() {
        return this.mNetworkDataStoreDAO.v();
    }
}
