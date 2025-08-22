package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv4InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.IPv6InfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.IPv4WanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.InternetStatusBean;
import com.tplink.tpm5.component.more.wan.repository.bo.base.ServiceInfoBean;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public class v0 extends p0<IPv4InfoBean> {

    /* renamed from: q  reason: collision with root package name */
    public static final int f70860q = 1500;

    /* renamed from: r  reason: collision with root package name */
    public static final int f70861r = 1492;

    /* renamed from: s  reason: collision with root package name */
    public static final int f70862s = 1420;

    /* renamed from: t  reason: collision with root package name */
    public static final int f70863t = 1460;

    /* renamed from: u  reason: collision with root package name */
    public static final int f70864u = 576;

    /* renamed from: v  reason: collision with root package name */
    public static final int f70865v = 1480;

    /* renamed from: j  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f70866j = new SingleLiveEvent<>();

    /* renamed from: k  reason: collision with root package name */
    private final f0<fj.a> f70867k = new f0<>();

    /* renamed from: l  reason: collision with root package name */
    private final f0<Boolean> f70868l = new f0<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Void> f70869m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final f0<Boolean> f70870n = new f0<>();

    /* renamed from: o  reason: collision with root package name */
    private IPv4WanBean f70871o;

    /* renamed from: p  reason: collision with root package name */
    private b f70872p = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f70873a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|18) */
        /* JADX WARNING: Code restructure failed: missing block: B:19:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType[] r0 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f70873a = r0
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DYNAMIC_IPV4     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.STATIC_IP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPPOE_V4     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.L2TP     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.PPTP     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.DS_LITE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.V6_PLUS     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f70873a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType r1 = com.tplink.tpm5.component.more.wan.repository.bo.EnumWanConnectType.OCN     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.viewmodel.v0.a.<clinit>():void");
        }
    }

    public v0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        if (!p()) {
            this.f70836g.r(this.f70834e.E(), new t0(this));
            this.f70836g.r(this.f70834e.J(), new u0(this));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(IPv4WanBean iPv4WanBean) throws Exception {
        InternetStatusBean internetStatusBean = new InternetStatusBean();
        internetStatusBean.setErrorCode(0);
        fj.a aVar = new fj.a();
        aVar.c(iPv4WanBean);
        aVar.d(internetStatusBean);
        this.f70867k.n(aVar);
        D0();
        p.t().A3(this.f60585c.U1(), true, iPv4WanBean.getWanConnectType());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(IPv4WanBean iPv4WanBean, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            InternetStatusBean internetStatusBean = new InternetStatusBean();
            fj.a aVar = new fj.a();
            internetStatusBean.setErrorCode(((TMPException) th2).getErrCode());
            aVar.d(internetStatusBean);
            this.f70867k.n(aVar);
        } else {
            this.f70867k.n(null);
        }
        p.t().A3(this.f60585c.U1(), false, iPv4WanBean.getWanConnectType());
    }

    private void D0() {
        H0();
        this.f70872p = z.timer(5, TimeUnit.SECONDS).flatMap(new q0(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private void H0() {
        b bVar = this.f70872p;
        if (bVar != null && !bVar.isDisposed()) {
            this.f70872p.dispose();
        }
    }

    private boolean L(IPv4WanBean iPv4WanBean) {
        if (h0() && "auto".equals(iPv4WanBean.getAftrType())) {
            return true;
        }
        String aftrName = iPv4WanBean.getAftrName();
        if (!TextUtils.isEmpty(aftrName) && xd.b.d(aftrName) <= 63 && vd.b.t(aftrName)) {
            return true;
        }
        this.f70866j.q(24);
        return false;
    }

    private boolean O(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        int i11;
        if (!iPv4WanBean.isAutoDns() && iPv4WanBean.getIpInfoBean() != null) {
            String mask = iPv4WanBean.getIpInfoBean().getMask();
            String primaryDNS = iPv4WanBean.getIpInfoBean().getPrimaryDNS();
            String secondaryDNS = iPv4WanBean.getIpInfoBean().getSecondaryDNS();
            if (!vd.b.j(primaryDNS) || !vd.b.i(primaryDNS) || !vd.b.e(primaryDNS)) {
                singleLiveEvent = this.f70866j;
                i10 = 1;
            } else {
                if (!TextUtils.isEmpty(secondaryDNS) && !vd.b.e(secondaryDNS)) {
                    singleLiveEvent = this.f70866j;
                    i11 = 2;
                } else if (primaryDNS.equals(secondaryDNS)) {
                    singleLiveEvent = this.f70866j;
                    i11 = 32;
                } else if (N(mask, primaryDNS, secondaryDNS, 27, 28)) {
                    return false;
                }
                i10 = Integer.valueOf(i11);
            }
            singleLiveEvent.q(i10);
            return false;
        }
        return P(iPv4WanBean, 1500);
    }

    private boolean P(IPv4WanBean iPv4WanBean, int i10) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null || !D.getIPv4WanBean().isSupportMtuSize() || iPv4WanBean == null) {
            return true;
        }
        if (iPv4WanBean.getMtuSize() != null && iPv4WanBean.getMtuSize().intValue() >= 576 && iPv4WanBean.getMtuSize().intValue() <= i10) {
            return true;
        }
        this.f70866j.q(34);
        return false;
    }

    private boolean Q(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        int i11;
        if (iPv4WanBean != null) {
            if (!S(iPv4WanBean)) {
                return false;
            }
            if (!iPv4WanBean.isAutoDns() && iPv4WanBean.getIpInfoBean() != null) {
                String mask = iPv4WanBean.getIpInfoBean().getMask();
                String primaryDNS = iPv4WanBean.getIpInfoBean().getPrimaryDNS();
                String secondaryDNS = iPv4WanBean.getIpInfoBean().getSecondaryDNS();
                if (!vd.b.j(primaryDNS) || !vd.b.i(primaryDNS) || !vd.b.e(primaryDNS)) {
                    singleLiveEvent = this.f70866j;
                    i10 = 1;
                } else {
                    if (!TextUtils.isEmpty(secondaryDNS) && !vd.b.e(secondaryDNS)) {
                        singleLiveEvent = this.f70866j;
                        i11 = 2;
                    } else if (primaryDNS.equals(secondaryDNS)) {
                        singleLiveEvent = this.f70866j;
                        i11 = 32;
                    } else if (N(mask, primaryDNS, secondaryDNS, 27, 28)) {
                        return false;
                    }
                    i10 = Integer.valueOf(i11);
                }
                singleLiveEvent.q(i10);
                return false;
            }
        }
        return P(iPv4WanBean, 1492);
    }

    private boolean R(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        Integer valueOf;
        if (iPv4WanBean.getIpInfoBean() != null) {
            String ip2 = iPv4WanBean.getIpInfoBean().getIp();
            String mask = iPv4WanBean.getIpInfoBean().getMask();
            String gateway = iPv4WanBean.getIpInfoBean().getGateway();
            String primaryDNS = iPv4WanBean.getIpInfoBean().getPrimaryDNS();
            String secondaryDNS = iPv4WanBean.getIpInfoBean().getSecondaryDNS();
            if (!vd.b.j(ip2) || !vd.b.i(ip2)) {
                singleLiveEvent = this.f70866j;
                i10 = 3;
                valueOf = Integer.valueOf(i10);
            } else {
                int i11 = 4;
                if (vd.b.j(mask) && vd.b.r(mask) && vd.b.s(mask)) {
                    if (!vd.b.j(gateway) || !vd.b.i(gateway)) {
                        singleLiveEvent = this.f70866j;
                        i10 = 5;
                        valueOf = Integer.valueOf(i10);
                    } else {
                        i11 = 6;
                        if (vd.b.j(primaryDNS) && vd.b.i(primaryDNS) && vd.b.e(primaryDNS)) {
                            if (TextUtils.isEmpty(secondaryDNS) || vd.b.e(secondaryDNS)) {
                                IPv4InfoBean D = this.f70834e.D();
                                if (!(D == null || D.getIPv4LanBean() == null)) {
                                    IPInfoBean ipInfoBean = D.getIPv4LanBean().getIpInfoBean();
                                    String str = "";
                                    String ip3 = ipInfoBean == null ? str : ipInfoBean.getIp();
                                    if (ipInfoBean != null) {
                                        str = ipInfoBean.getMask();
                                    }
                                    if (TextUtils.isEmpty(str) || vd.b.a(mask) < vd.b.a(str)) {
                                        str = mask;
                                    }
                                    if ((vd.b.a(ip2) & vd.b.a(str)) == (vd.b.a(str) & vd.b.a(ip3))) {
                                        singleLiveEvent = this.f70866j;
                                        i10 = 22;
                                        valueOf = Integer.valueOf(i10);
                                    }
                                }
                                if (primaryDNS.equals(secondaryDNS)) {
                                    singleLiveEvent = this.f70866j;
                                    i10 = 31;
                                    valueOf = Integer.valueOf(i10);
                                } else if (N(mask, primaryDNS, secondaryDNS, 25, 26)) {
                                    return false;
                                } else {
                                    vd.b.a(ip2);
                                    vd.b.a(mask);
                                    vd.b.a(gateway);
                                    vd.b.a(mask);
                                }
                            } else {
                                singleLiveEvent = this.f70866j;
                                i10 = 7;
                                valueOf = Integer.valueOf(i10);
                            }
                        }
                    }
                }
                singleLiveEvent = this.f70866j;
                valueOf = Integer.valueOf(i11);
            }
            singleLiveEvent.q(valueOf);
            return false;
        }
        return P(iPv4WanBean, 1500);
    }

    private boolean S(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if (iPv4WanBean == null || iPv4WanBean.getUserInfoBean() == null) {
            return true;
        }
        String username = iPv4WanBean.getUserInfoBean().getUsername();
        String password = iPv4WanBean.getUserInfoBean().getPassword();
        if (!TextUtils.isEmpty(username) && xd.b.d(username) > 255) {
            singleLiveEvent = this.f70866j;
            i10 = 8;
        } else if (TextUtils.isEmpty(password) || xd.b.d(password) <= 255) {
            return true;
        } else {
            singleLiveEvent = this.f70866j;
            i10 = 9;
        }
        singleLiveEvent.q(Integer.valueOf(i10));
        return false;
    }

    private boolean T(IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean != null) {
            if (!V(iPv4WanBean)) {
                return false;
            }
            if (EnumWanConnectType.STATIC_IP == iPv4WanBean.getSecondaryConnection() && !U(iPv4WanBean)) {
                return false;
            }
        }
        return P(iPv4WanBean, (iPv4WanBean == null || iPv4WanBean.getWanConnectType() == null || !iPv4WanBean.getWanConnectType().equals(EnumWanConnectType.PPTP)) ? 1460 : 1420);
    }

    private boolean U(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        int valueOf;
        if (iPv4WanBean.getConnectionInfo() == null) {
            return true;
        }
        String ip2 = iPv4WanBean.getConnectionInfo().getIp();
        String mask = iPv4WanBean.getConnectionInfo().getMask();
        String gateway = iPv4WanBean.getConnectionInfo().getGateway();
        String primaryDNS = iPv4WanBean.getConnectionInfo().getPrimaryDNS();
        String secondaryDNS = iPv4WanBean.getConnectionInfo().getSecondaryDNS();
        if (!vd.b.j(ip2) || !vd.b.i(ip2)) {
            singleLiveEvent = this.f70866j;
            i10 = 17;
            valueOf = Integer.valueOf(i10);
        } else if (!vd.b.j(mask) || !vd.b.r(mask) || !vd.b.s(mask)) {
            singleLiveEvent = this.f70866j;
            i10 = 18;
            valueOf = Integer.valueOf(i10);
        } else if (!vd.b.j(gateway) || !vd.b.i(gateway)) {
            singleLiveEvent = this.f70866j;
            i10 = 19;
            valueOf = Integer.valueOf(i10);
        } else if (!vd.b.j(primaryDNS) || !vd.b.i(primaryDNS) || !vd.b.e(primaryDNS)) {
            singleLiveEvent = this.f70866j;
            valueOf = 20;
        } else if (TextUtils.isEmpty(secondaryDNS) || vd.b.e(secondaryDNS)) {
            IPv4InfoBean D = this.f70834e.D();
            if (!(D == null || D.getIPv4LanBean() == null)) {
                IPInfoBean ipInfoBean = D.getIPv4LanBean().getIpInfoBean();
                String str = "";
                String ip3 = ipInfoBean == null ? str : ipInfoBean.getIp();
                if (ipInfoBean != null) {
                    str = ipInfoBean.getMask();
                }
                if (TextUtils.isEmpty(str) || vd.b.a(mask) < vd.b.a(str)) {
                    str = mask;
                }
                if ((vd.b.a(ip2) & vd.b.a(str)) == (vd.b.a(ip3) & vd.b.a(str))) {
                    singleLiveEvent = this.f70866j;
                    i10 = 23;
                    valueOf = Integer.valueOf(i10);
                }
            }
            if (!primaryDNS.equals(secondaryDNS)) {
                return !N(mask, primaryDNS, secondaryDNS, 29, 30);
            }
            singleLiveEvent = this.f70866j;
            i10 = 33;
            valueOf = Integer.valueOf(i10);
        } else {
            singleLiveEvent = this.f70866j;
            i10 = 21;
            valueOf = Integer.valueOf(i10);
        }
        singleLiveEvent.q(valueOf);
        return false;
    }

    private boolean V(IPv4WanBean iPv4WanBean) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        int i11;
        if (iPv4WanBean == null || iPv4WanBean.getUserInfoBean() == null) {
            return true;
        }
        String username = iPv4WanBean.getUserInfoBean().getUsername();
        String password = iPv4WanBean.getUserInfoBean().getPassword();
        String vpnServer = iPv4WanBean.getUserInfoBean().getVpnServer();
        if (!TextUtils.isEmpty(username) && xd.b.d(username) > 255) {
            singleLiveEvent = this.f70866j;
            i11 = 14;
        } else if (!TextUtils.isEmpty(password) && xd.b.d(password) > 255) {
            singleLiveEvent = this.f70866j;
            i11 = 15;
        } else if (!TextUtils.isEmpty(vpnServer) && vpnServer.length() > 0 && xd.b.d(vpnServer) <= 63 && vd.b.v(vpnServer)) {
            return true;
        } else {
            singleLiveEvent = this.f70866j;
            i10 = 16;
            singleLiveEvent.q(i10);
            return false;
        }
        i10 = Integer.valueOf(i11);
        singleLiveEvent.q(i10);
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.q((IPv4InfoBean) kVar.c());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(k kVar) {
        if (kVar != null && kVar.c() != null && this.f70836g.f() != null) {
            d0<T> d0Var = this.f70836g;
            d0Var.q((IPv4InfoBean) d0Var.f());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z0(Long l10) throws Exception {
        return this.f70834e.C();
    }

    public void C0() {
        this.f70869m.n(null);
    }

    public void E0(boolean z10) {
        this.f70868l.n(Boolean.valueOf(z10));
    }

    public void F0(Boolean bool) {
        this.f70870n.n(bool);
    }

    public void G0(IPv4WanBean iPv4WanBean) {
        this.f70871o = iPv4WanBean;
    }

    public void I0(IPv4WanBean iPv4WanBean) {
        this.f70834e.B0(iPv4WanBean).L0(new r0(this, iPv4WanBean), new s0(this, iPv4WanBean));
    }

    public boolean M(String str, String str2) {
        if (!vd.b.j(str) || !vd.b.i(str)) {
            this.f70866j.q(1);
            return false;
        } else if (!vd.b.e(str)) {
            this.f70866j.q(1);
            return false;
        } else if (!TextUtils.isEmpty(str2) && !vd.b.e(str2)) {
            this.f70866j.q(2);
            return false;
        } else if (!str.equals(str2)) {
            return !N("", str, str2, 27, 28);
        } else {
            this.f70866j.q(32);
            return false;
        }
    }

    public boolean N(String str, String str2, String str3, int i10, int i11) {
        boolean z10;
        boolean z11;
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4LanBean() == null) {
            return false;
        }
        IPInfoBean ipInfoBean = D.getIPv4LanBean().getIpInfoBean();
        String str4 = "";
        String ip2 = ipInfoBean == null ? str4 : ipInfoBean.getIp();
        if (ipInfoBean != null) {
            str4 = ipInfoBean.getMask();
        }
        if (!TextUtils.isEmpty(str4) && vd.b.a(str) >= vd.b.a(str4)) {
            str = str4;
        }
        int a10 = vd.b.a(str2) & vd.b.a(str);
        int a11 = vd.b.a(ip2) & vd.b.a(str);
        if (a10 == a11) {
            this.f70866j.q(Integer.valueOf(i10));
            z10 = true;
        } else {
            z10 = false;
        }
        if (!TextUtils.isEmpty(str3)) {
            if ((vd.b.a(str) & vd.b.a(str3)) == a11) {
                this.f70866j.q(Integer.valueOf(i11));
                z11 = true;
                return !z10 || z11;
            }
        }
        z11 = false;
        if (!z10) {
        }
    }

    public Integer W(EnumWanConnectType enumWanConnectType) {
        int i10;
        if (enumWanConnectType == null) {
            i10 = 576;
        } else if (enumWanConnectType.equals(EnumWanConnectType.DYNAMIC_IPV4) || enumWanConnectType.equals(EnumWanConnectType.STATIC_IP)) {
            i10 = 1500;
        } else if (enumWanConnectType.equals(EnumWanConnectType.PPPOE_V4)) {
            i10 = 1492;
        } else if (enumWanConnectType.equals(EnumWanConnectType.L2TP)) {
            i10 = 1460;
        } else if (!enumWanConnectType.equals(EnumWanConnectType.PPTP)) {
            return null;
        } else {
            i10 = 1420;
        }
        return Integer.valueOf(i10);
    }

    public LiveData<Integer> X() {
        return this.f70866j;
    }

    public LiveData<Boolean> Y() {
        return this.f70868l;
    }

    public LiveData<Boolean> Z() {
        return this.f70870n;
    }

    public LiveData<Void> a0() {
        return this.f70869m;
    }

    public LiveData<fj.a> b0() {
        return this.f70867k;
    }

    public IPv4InfoBean c0() {
        return this.f70834e.Q();
    }

    public IPv4WanBean d0() {
        return this.f70871o;
    }

    public void e0() {
        this.f70834e.C().subscribe();
    }

    public boolean f0() {
        IPv6InfoBean I = this.f70834e.I();
        return I != null && I.isEnable() && I.getIPv6WanBean() != null && this.f60585c.P0() && I.getIPv6WanBean().getWanConnectType() == EnumWanConnectType.IPV6_6RD;
    }

    public boolean g0(EnumWanConnectType enumWanConnectType) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (enumWanConnectType == null) {
            return false;
        }
        return enumWanConnectType != g(iPv4WanBean.getWanConnectType(), iPv4WanBean.getAftrType(), iPv4WanBean.getDsliteType(), iPv4WanBean.getCarrier(), i());
    }

    public boolean h0() {
        return this.f60585c.B2();
    }

    public boolean i0() {
        return this.f60585c.C2();
    }

    public boolean j0() {
        return this.f60585c.b3();
    }

    public boolean k0(boolean z10, String str) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (!h0()) {
            return !Objects.equals(str, iPv4WanBean.getAftrName());
        }
        if (iPv4WanBean.getAftrType() == null) {
            return true;
        }
        boolean equals = "auto".equals(iPv4WanBean.getAftrType());
        if (!Objects.equals(Boolean.valueOf(z10), Boolean.valueOf(equals))) {
            return true;
        }
        return !equals && !Objects.equals(str, iPv4WanBean.getAftrName());
    }

    public boolean l0(boolean z10, String str, String str2, Integer num) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (!Objects.equals(Boolean.valueOf(z10), iPv4WanBean.getEnableAutoDNS()) || iPv4WanBean.getIpInfoBean() == null) {
            return true;
        }
        if (!Boolean.TRUE.equals(Boolean.valueOf(z10)) && (!Objects.equals(str, iPv4WanBean.getIpInfoBean().getPrimaryDNS()) || !Objects.equals(str2, iPv4WanBean.getIpInfoBean().getSecondaryDNS()))) {
            return true;
        }
        Integer mtuSize = iPv4WanBean.getMtuSize();
        return mtuSize != null && !mtuSize.equals(num);
    }

    public boolean m0() {
        return !z() || r() || this.f60585c.G();
    }

    public boolean n0() {
        return this.f60585c.M5();
    }

    public boolean o0(String str, String str2, String str3, EnumWanConnectType enumWanConnectType, String str4, String str5, String str6, String str7, String str8, Integer num) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (iPv4WanBean.getUserInfoBean() == null) {
            return true;
        }
        String username = iPv4WanBean.getUserInfoBean().getUsername();
        String vpnServer = iPv4WanBean.getUserInfoBean().getVpnServer();
        String password = iPv4WanBean.getUserInfoBean().getPassword();
        if (!Objects.equals(str, username)) {
            return true;
        }
        if (password == null) {
            if (!TextUtils.isEmpty(username) && !Objects.equals(str2, "********")) {
                return true;
            }
            if (TextUtils.isEmpty(username) && !TextUtils.isEmpty(str2)) {
                return true;
            }
        } else if (!Objects.equals(str2, password)) {
            return true;
        }
        if (vpnServer == null) {
            if (!TextUtils.isEmpty(str3)) {
                return true;
            }
        } else if (!Objects.equals(str3, vpnServer)) {
            return true;
        }
        EnumWanConnectType secondaryConnection = iPv4WanBean.getSecondaryConnection();
        if (enumWanConnectType != secondaryConnection) {
            return true;
        }
        if (secondaryConnection != EnumWanConnectType.STATIC_IP) {
            Integer mtuSize = iPv4WanBean.getMtuSize();
            return mtuSize != null && !mtuSize.equals(num);
        } else if (iPv4WanBean.getIpInfoBean2() != null && Objects.equals(str4, iPv4WanBean.getIpInfoBean2().getIp()) && Objects.equals(str5, iPv4WanBean.getIpInfoBean2().getMask()) && Objects.equals(str6, iPv4WanBean.getIpInfoBean2().getGateway()) && Objects.equals(str7, iPv4WanBean.getIpInfoBean2().getPrimaryDNS())) {
            return !Objects.equals(str8, iPv4WanBean.getIpInfoBean2().getSecondaryDNS());
        } else {
            return true;
        }
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        H0();
    }

    public boolean p0() {
        return this.f60585c.T5();
    }

    public boolean q0(Boolean bool, String str, String str2, boolean z10, String str3, String str4, Integer num) {
        Boolean bool2;
        String str5;
        String str6;
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (iPv4WanBean.getUserInfoBean() == null) {
            str6 = "";
            bool2 = null;
            str5 = str6;
        } else {
            str6 = iPv4WanBean.getUserInfoBean().getUsername();
            str5 = iPv4WanBean.getUserInfoBean().getPassword();
            bool2 = iPv4WanBean.getUserInfoBean().getAutoConfig();
        }
        if (bool2 == null) {
            bool2 = Boolean.FALSE;
        }
        if (!Objects.equals(bool, bool2) || !Objects.equals(str, str6)) {
            return true;
        }
        if (str5 == null) {
            if (!TextUtils.isEmpty(str6) && !Objects.equals(str2, "********")) {
                return true;
            }
            if (TextUtils.isEmpty(str6) && !TextUtils.isEmpty(str2)) {
                return true;
            }
        } else if (!Objects.equals(str2, str5)) {
            return true;
        }
        if (r0()) {
            ServiceInfoBean serviceInfoBean = iPv4WanBean.getServiceInfoBean();
            if (serviceInfoBean == null || z10 != serviceInfoBean.isEnable()) {
                return true;
            }
            if (z10 && (serviceInfoBean.getServiceName() == null || !str4.equals(serviceInfoBean.getServiceName()))) {
                return true;
            }
            if (z10 && (serviceInfoBean.getServerName() == null || !str3.equals(serviceInfoBean.getServerName()))) {
                return true;
            }
        }
        Integer mtuSize = iPv4WanBean.getMtuSize();
        return mtuSize != null && !mtuSize.equals(num);
    }

    public boolean r0() {
        return this.f60585c.G6();
    }

    public boolean s0() {
        return this.f60585c.H6();
    }

    public boolean t0(IPv4WanBean iPv4WanBean) {
        if (iPv4WanBean == null || iPv4WanBean.getWanConnectType() == null) {
            return true;
        }
        switch (a.f70873a[iPv4WanBean.getWanConnectType().ordinal()]) {
            case 1:
                return O(iPv4WanBean);
            case 2:
                return R(iPv4WanBean);
            case 3:
                return Q(iPv4WanBean);
            case 4:
            case 5:
                return T(iPv4WanBean);
            case 6:
                return L(iPv4WanBean);
            default:
                return true;
        }
    }

    public boolean u0(String str, String str2, String str3, String str4, String str5, Integer num) {
        IPv4InfoBean D = this.f70834e.D();
        if (D == null || D.getIPv4WanBean() == null) {
            return true;
        }
        IPv4WanBean iPv4WanBean = D.getIPv4WanBean();
        if (iPv4WanBean.getIpInfoBean() == null) {
            return true;
        }
        String str6 = "";
        String ip2 = iPv4WanBean.getIpInfoBean().getIp() == null ? str6 : iPv4WanBean.getIpInfoBean().getIp();
        String mask = iPv4WanBean.getIpInfoBean().getMask() == null ? str6 : iPv4WanBean.getIpInfoBean().getMask();
        String gateway = iPv4WanBean.getIpInfoBean().getGateway() == null ? str6 : iPv4WanBean.getIpInfoBean().getGateway();
        String primaryDNS = iPv4WanBean.getIpInfoBean().getPrimaryDNS() == null ? str6 : iPv4WanBean.getIpInfoBean().getPrimaryDNS();
        if (iPv4WanBean.getIpInfoBean().getSecondaryDNS() != null) {
            str6 = iPv4WanBean.getIpInfoBean().getSecondaryDNS();
        }
        if (!Objects.equals(str, ip2) || !Objects.equals(str2, mask) || !Objects.equals(str3, gateway) || !Objects.equals(str4, primaryDNS) || !Objects.equals(str5, str6)) {
            return true;
        }
        Integer mtuSize = iPv4WanBean.getMtuSize();
        return mtuSize != null && !mtuSize.equals(num);
    }

    public boolean v0() {
        return this.f60585c.G8();
    }

    public boolean w0() {
        IPv6InfoBean I = this.f70834e.I();
        if (I == null || !I.isEnable() || I.getIPv6WanBean() == null) {
            return true;
        }
        return (I.getIPv6WanBean().getWanConnectType() == EnumWanConnectType.BRIDGE || I.getIPv6WanBean().getWanConnectType() == EnumWanConnectType.IPV6TOIPV4) ? false : true;
    }
}
