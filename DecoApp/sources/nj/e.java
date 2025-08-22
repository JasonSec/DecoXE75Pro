package nj;

import android.text.TextUtils;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean;
import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xd.b;

public class e {

    /* renamed from: h  reason: collision with root package name */
    private static final Comparator<NetworkDeviceBean> f87223h = new d();

    /* renamed from: a  reason: collision with root package name */
    private boolean f87224a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f87225b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f87226c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f87227d;

    /* renamed from: e  reason: collision with root package name */
    private List<String> f87228e;

    /* renamed from: f  reason: collision with root package name */
    private List<NetworkDeviceBean> f87229f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private List<NetworkDeviceBean> f87230g = new ArrayList();

    public e(boolean z10, boolean z11, boolean z12, List<ClientBean> list, List<ClientSpeedBean> list2, List<IotClientBean> list3, Map<String, String> map, List<ClientBlockBean> list4, List<String> list5, boolean z13, boolean z14) {
        this.f87224a = z10;
        this.f87225b = z12;
        this.f87226c = z11;
        boolean z15 = z13;
        this.f87227d = z15;
        this.f87228e = list5;
        g(list, list3, list2, map, list4, z15, z14);
        List<NetworkDeviceBean> list6 = this.f87229f;
        Comparator<NetworkDeviceBean> comparator = f87223h;
        Collections.sort(list6, comparator);
        Collections.sort(this.f87230g, comparator);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000c, code lost:
        r3 = r4.get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String d(java.lang.String r3, java.util.Map<java.lang.String, java.lang.String> r4) {
        /*
            r2 = this;
            java.lang.String r0 = ""
            if (r3 == 0) goto L_0x0016
            if (r4 == 0) goto L_0x0016
            boolean r1 = r4.isEmpty()
            if (r1 != 0) goto L_0x0016
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 != 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r3
        L_0x0016:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nj.e.d(java.lang.String, java.util.Map):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005a, code lost:
        if (r1 == null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x005d, code lost:
        if (r1 != null) goto L_0x0061;
     */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void e(java.util.List<com.tplink.tpm5.component.network.client.repository.bo.ClientBean> r10, java.util.Map<java.lang.String, java.lang.String> r11, java.util.Map<java.lang.String, com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean> r12, java.util.Map<java.lang.String, com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean> r13, boolean r14) {
        /*
            r9 = this;
            java.util.Iterator r10 = r10.iterator()
        L_0x0004:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L_0x0073
            java.lang.Object r0 = r10.next()
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = (com.tplink.tpm5.component.network.client.repository.bo.ClientBean) r0
            com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean r8 = new com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean
            java.lang.String r1 = r0.getMac()
            java.lang.Object r1 = r12.get(r1)
            r3 = r1
            com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean r3 = (com.tplink.tpm5.component.network.client.repository.bo.ClientSpeedBean) r3
            java.lang.String r1 = r0.getOwnerId()
            java.lang.String r4 = r9.d(r1, r11)
            boolean r5 = r9.f87226c
            boolean r6 = r9.f87225b
            boolean r7 = r9.h(r0)
            r1 = r8
            r2 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7)
            java.lang.String r1 = r8.getMac()
            java.lang.Object r1 = r13.get(r1)
            com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean r1 = (com.tplink.tpm5.component.network.client.repository.bo.ClientBlockBean) r1
            boolean r2 = r9.f87227d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L_0x005d
            boolean r2 = r8.isOnline()
            if (r2 == 0) goto L_0x004e
            boolean r2 = r8.isWiredConnected()
            if (r2 != 0) goto L_0x0056
        L_0x004e:
            boolean r2 = r8.isWirelessGuestConnected()
            if (r2 == 0) goto L_0x005a
            if (r14 == 0) goto L_0x005a
        L_0x0056:
            r8.setBlocked(r4)
            goto L_0x0064
        L_0x005a:
            if (r1 != 0) goto L_0x0060
            goto L_0x0061
        L_0x005d:
            if (r1 == 0) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            r3 = r4
        L_0x0061:
            r8.setBlocked(r3)
        L_0x0064:
            boolean r0 = r0.isOnline()
            if (r0 == 0) goto L_0x006d
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r9.f87229f
            goto L_0x006f
        L_0x006d:
            java.util.List<com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean> r0 = r9.f87230g
        L_0x006f:
            r0.add(r8)
            goto L_0x0004
        L_0x0073:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nj.e.e(java.util.List, java.util.Map, java.util.Map, java.util.Map, boolean):void");
    }

    private void f(List<IotClientBean> list, Map<String, ClientBlockBean> map, boolean z10) {
        for (IotClientBean next : list) {
            NetworkDeviceBean networkDeviceBean = new NetworkDeviceBean(next);
            ClientBlockBean clientBlockBean = map.get(networkDeviceBean.getMac());
            boolean z11 = false;
            if (!TextUtils.isEmpty(networkDeviceBean.getMac()) && (!this.f87227d ? clientBlockBean != null : !((networkDeviceBean.isOnline() && networkDeviceBean.isWiredConnected()) || ((networkDeviceBean.isWirelessGuestConnected() && z10) || clientBlockBean != null)))) {
                z11 = true;
            }
            networkDeviceBean.setBlocked(z11);
            (next.isOnline() ? this.f87229f : this.f87230g).add(networkDeviceBean);
        }
    }

    private void g(List<ClientBean> list, List<IotClientBean> list2, List<ClientSpeedBean> list3, Map<String, String> map, List<ClientBlockBean> list4, boolean z10, boolean z11) {
        HashMap hashMap = new HashMap();
        for (ClientSpeedBean next : list3) {
            hashMap.put(next.getMac(), next);
        }
        HashMap hashMap2 = new HashMap();
        if (list4 != null) {
            for (ClientBlockBean next2 : list4) {
                hashMap2.put(next2.getMac(), next2);
            }
        }
        e(list, map, hashMap, hashMap2, z11);
        f(list2, hashMap2, z11);
    }

    private boolean h(ClientBean clientBean) {
        if (this.f87228e == null || clientBean.getLinkedDeviceInfo() == null) {
            return false;
        }
        return this.f87228e.contains(clientBean.getLinkedDeviceInfo().getDeviceId());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int k(NetworkDeviceBean networkDeviceBean, NetworkDeviceBean networkDeviceBean2) {
        if (networkDeviceBean == null || networkDeviceBean2 == null || !com.tplink.tpm5.base.e.w(networkDeviceBean.getMac()) || !networkDeviceBean.isOnline() || !com.tplink.tpm5.base.e.w(networkDeviceBean2.getMac()) || !networkDeviceBean2.isOnline() || networkDeviceBean.getName() == null || networkDeviceBean2.getName() == null) {
            if (networkDeviceBean != null && com.tplink.tpm5.base.e.w(networkDeviceBean.getMac()) && networkDeviceBean.isOnline()) {
                return -1;
            }
            if (networkDeviceBean2 != null && com.tplink.tpm5.base.e.w(networkDeviceBean2.getMac()) && networkDeviceBean2.isOnline()) {
                return 1;
            }
            if (networkDeviceBean == null && networkDeviceBean2 == null) {
                return 0;
            }
            if (networkDeviceBean != null && TextUtils.isEmpty(networkDeviceBean.getName()) && networkDeviceBean2 != null && TextUtils.isEmpty(networkDeviceBean2.getName())) {
                return 0;
            }
            if (networkDeviceBean == null || TextUtils.isEmpty(networkDeviceBean.getName())) {
                return 1;
            }
            if (networkDeviceBean2 == null || TextUtils.isEmpty(networkDeviceBean2.getName())) {
                return -1;
            }
            if (networkDeviceBean.isOnline() && !networkDeviceBean2.isOnline()) {
                return -1;
            }
            if (!networkDeviceBean.isOnline() && networkDeviceBean2.isOnline()) {
                return 1;
            }
            if (networkDeviceBean.isOnline() && networkDeviceBean2.isOnline()) {
                if (networkDeviceBean.isEnablePriority() && !networkDeviceBean2.isEnablePriority()) {
                    return -1;
                }
                if (!networkDeviceBean.isEnablePriority() && networkDeviceBean2.isEnablePriority()) {
                    return 1;
                }
            }
        }
        return networkDeviceBean.getName().compareToIgnoreCase(networkDeviceBean2.getName());
    }

    public List<NetworkDeviceBean> b() {
        return this.f87229f;
    }

    public List<NetworkDeviceBean> c() {
        return this.f87230g;
    }

    public boolean i() {
        return this.f87224a;
    }

    public boolean j() {
        return this.f87226c;
    }

    public void l(boolean z10, boolean z11, boolean z12, List<ClientSpeedBean> list, Map<String, String> map, List<ClientBlockBean> list2, boolean z13, boolean z14) {
        this.f87224a = z10;
        this.f87225b = z12;
        this.f87226c = z11;
        this.f87227d = z13;
        HashMap hashMap = new HashMap();
        for (ClientSpeedBean next : list) {
            hashMap.put(next.getMac(), next);
        }
        HashMap hashMap2 = new HashMap();
        if (list2 != null) {
            for (ClientBlockBean next2 : list2) {
                hashMap2.put(next2.getMac(), next2);
            }
        }
        for (NetworkDeviceBean next3 : this.f87229f) {
            ClientSpeedBean clientSpeedBean = (ClientSpeedBean) hashMap.get(next3.getMac());
            boolean z15 = false;
            if (!z11 || clientSpeedBean == null) {
                next3.setDownSpeed(-1);
                next3.setUpSpeed(-1);
                next3.setInHnat(false);
            } else {
                next3.setDownSpeed(clientSpeedBean.getDownSpeed());
                next3.setUpSpeed(clientSpeedBean.getUpSpeed());
                next3.setInHnat(clientSpeedBean.getInHnat().booleanValue());
                next3.setChanged(true);
            }
            ClientBlockBean clientBlockBean = (ClientBlockBean) hashMap2.get(next3.getMac());
            if ((!next3.isIotDevice() || !TextUtils.isEmpty(next3.getMac())) && (!z13 ? clientBlockBean != null : !((next3.isOnline() && next3.isWiredConnected()) || ((next3.isWirelessGuestConnected() && z14) || clientBlockBean != null)))) {
                z15 = true;
            }
            next3.setBlocked(z15);
            if (next3.getClientBean() != null) {
                String d10 = d(next3.getClientBean().getOwnerId(), map);
                if (!b.a(d10, next3.getOwnerName())) {
                    next3.setChanged(true);
                    next3.setOwnerName(d10);
                }
            }
        }
    }
}
