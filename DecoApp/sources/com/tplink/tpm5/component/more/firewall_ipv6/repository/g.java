package com.tplink.tpm5.component.more.firewall_ipv6.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtputility.serialize.a;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.FirewallBean;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.params.FirewallParams;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results.FirewallResult;
import com.tplink.tpm5.component.more.firewall_ipv6.repository.bo.results.IPv6ClientResult;
import io.reactivex.z;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import ol.o;

public class g extends d {

    /* renamed from: a  reason: collision with root package name */
    private int f62806a = 32;

    /* renamed from: b  reason: collision with root package name */
    private final List<FirewallBean> f62807b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final f0<k<FirewallResult>> f62808c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<k<IPv6ClientResult>> f62809d = new f0<>();

    protected g(c cVar) {
        super(cVar);
    }

    private List<FirewallBean> A(List<FirewallBean> list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.f62807b) {
            Iterator<FirewallBean> it2 = this.f62807b.iterator();
            while (it2.hasNext()) {
                FirewallBean next = it2.next();
                if (n(next.getId(), list)) {
                    it2.remove();
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private void C(List<FirewallBean> list) {
        boolean z10;
        synchronized (this.f62807b) {
            ArrayList arrayList = new ArrayList();
            for (FirewallBean next : this.f62807b) {
                Iterator<FirewallBean> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z10 = false;
                        break;
                    }
                    FirewallBean next2 = it2.next();
                    if (next2.getId() != null && next2.getId().equals(next.getId())) {
                        arrayList.add(next2);
                        z10 = true;
                        break;
                    }
                }
                if (!z10) {
                    arrayList.add(next);
                }
            }
            this.f62807b.clear();
            this.f62807b.addAll(arrayList);
        }
    }

    private FirewallParams l(List<FirewallBean> list) {
        ArrayList arrayList = new ArrayList();
        FirewallParams firewallParams = new FirewallParams();
        for (FirewallBean next : list) {
            if (next.getId() != null) {
                arrayList.add(new FirewallBean(next.getId()));
            }
        }
        firewallParams.setFirewallList(arrayList);
        return firewallParams;
    }

    private <T extends Serializable> List<T> m(List<T> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (T t10 : list) {
                if (t10 != null) {
                    arrayList.add(a.a(t10));
                }
            }
        }
        return arrayList;
    }

    private boolean n(String str, List<FirewallBean> list) {
        for (FirewallBean next : list) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getId())) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult t(FirewallResult firewallResult) throws Exception {
        List<FirewallBean> firewallList = firewallResult.getFirewallList();
        if (firewallList != null) {
            this.f62807b.addAll(firewallList);
        }
        FirewallResult firewallResult2 = new FirewallResult();
        firewallResult2.setFirewallListLimit(this.f62806a);
        firewallResult2.setFirewallList(m(this.f62807b));
        return firewallResult2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult u(FirewallResult firewallResult) throws Exception {
        if (firewallResult.getFirewallListLimit() > 0) {
            this.f62806a = firewallResult.getFirewallListLimit();
        }
        this.f62807b.clear();
        this.f62807b.addAll(m(firewallResult.getFirewallList()));
        return firewallResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult v(List list, Boolean bool) throws Exception {
        C(list);
        FirewallResult firewallResult = new FirewallResult();
        firewallResult.setFirewallListLimit(this.f62806a);
        firewallResult.setFirewallList(m(this.f62807b));
        return firewallResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult w() throws Exception {
        return new FirewallResult(this.f62806a, m(this.f62807b));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult x(Boolean bool) throws Exception {
        return new FirewallResult(this.f62806a, this.f62807b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ FirewallResult y(List list, Throwable th2) throws Exception {
        this.f62807b.addAll(list);
        return new FirewallResult(this.f62806a, this.f62807b);
    }

    public io.reactivex.a B(FirewallBean firewallBean) {
        return postRequestForSet(r.A2, l(Collections.singletonList(firewallBean)), Boolean.class, FirewallResult.class, Boolean.TRUE, new b(this), new c(this), new d(this, A(Collections.singletonList(firewallBean))), (String) null, this.f62808c).t0();
    }

    public io.reactivex.a k(FirewallBean firewallBean) {
        return postRequestForSet(r.f56503z2, new FirewallParams(Collections.singletonList(firewallBean)), FirewallResult.class, FirewallResult.class, null, (Callable) null, new f(this), (o) null, (String) null, this.f62808c).t0();
    }

    public int o() {
        return this.f62806a;
    }

    public LiveData<k<FirewallResult>> p() {
        return this.f62808c;
    }

    public z<IPv6ClientResult> q() {
        return postRequestForGet((short) r.C2, null, IPv6ClientResult.class, this.f62809d).N1();
    }

    public LiveData<k<IPv6ClientResult>> r() {
        return this.f62809d;
    }

    public z<FirewallResult> s() {
        return postRequestForGet(r.f56492y2, null, FirewallResult.class, new e(this), (ol.g<Throwable>) null, (String) null, this.f62808c).N1();
    }

    public io.reactivex.a z(FirewallBean firewallBean) {
        List singletonList = Collections.singletonList(firewallBean);
        return postRequestForSet(r.B2, new FirewallParams(singletonList), Boolean.class, FirewallResult.class, Boolean.TRUE, (Callable) null, new a(this, singletonList), (o) null, (String) null, this.f62808c).t0();
    }
}
