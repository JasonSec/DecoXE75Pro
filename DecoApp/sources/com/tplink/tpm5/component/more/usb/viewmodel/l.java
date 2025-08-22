package com.tplink.tpm5.component.more.usb.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ddns.repopsitory.bo.DDNSSettingBean;
import com.tplink.tpm5.component.more.ddns.repopsitory.f;
import com.tplink.tpm5.component.more.usb.repository.bo.AuthenticationBean;
import com.tplink.tpm5.component.more.usb.repository.bo.InterferenceReductionBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbServerInfoBean;
import com.tplink.tpm5.component.more.usb.repository.bo.UsbSettingBean;
import com.tplink.tpm5.component.more.usb.repository.o;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;

public class l extends h {

    /* renamed from: e  reason: collision with root package name */
    private final o f65774e = ((o) t.a(this.f60585c, o.class));

    /* renamed from: f  reason: collision with root package name */
    private final f f65775f = ((f) t.a(this.f60585c, f.class));

    /* renamed from: g  reason: collision with root package name */
    private String f65776g;

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f65777h = new SingleLiveEvent2<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f65778a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.tplink.apps.extensions.resource.ResourceStatus[] r0 = com.tplink.apps.extensions.resource.ResourceStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f65778a = r0
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.LOADING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f65778a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.extensions.resource.ResourceStatus r1 = com.tplink.apps.extensions.resource.ResourceStatus.ERROR     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.usb.viewmodel.l.a.<clinit>():void");
        }
    }

    public l(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f65777h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f65777h.n(1);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B() throws Exception {
        this.f65777h.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f65777h.n(Integer.valueOf(((TMPException) th2).getErrCode()));
        } else {
            this.f65777h.n(1);
        }
    }

    private io.reactivex.a D(AuthenticationBean authenticationBean) {
        return x() ? this.f65774e.U(authenticationBean) : this.f65774e.V(new UsbServerInfoBean(authenticationBean));
    }

    private void G(AuthenticationBean authenticationBean, boolean z10) {
        D(authenticationBean).L0(new e(this, authenticationBean, z10), new f(this));
    }

    private void N(UsbServerInfoBean usbServerInfoBean) {
        O(usbServerInfoBean).L0(new i(this), new j(this));
    }

    private io.reactivex.a O(UsbServerInfoBean usbServerInfoBean) {
        if (!x()) {
            return this.f65774e.V(usbServerInfoBean);
        }
        return this.f65774e.W(Arrays.asList(new UsbServerInfoBean[]{usbServerInfoBean}));
    }

    /* access modifiers changed from: private */
    public k<AuthenticationBean> j(k<UsbServerInfoBean> kVar) {
        if (kVar == null) {
            return null;
        }
        UsbServerInfoBean c10 = kVar.c();
        AuthenticationBean authenticationBean = c10 == null ? new AuthenticationBean() : c10.getAuthentication();
        int i10 = a.f65778a[kVar.e().ordinal()];
        return i10 != 1 ? i10 != 2 ? k.n(authenticationBean, kVar.i()) : k.b(authenticationBean, kVar.i(), kVar.d()) : k.l(authenticationBean, kVar.i());
    }

    /* access modifiers changed from: private */
    public k<AuthenticationBean> l(k<UsbSettingBean> kVar) {
        if (kVar == null) {
            return null;
        }
        UsbSettingBean c10 = kVar.c();
        AuthenticationBean authenticationBean = c10 == null ? new AuthenticationBean() : c10.getAuthenticationBean();
        int i10 = a.f65778a[kVar.e().ordinal()];
        return i10 != 1 ? i10 != 2 ? k.n(authenticationBean, kVar.i()) : k.b(authenticationBean, kVar.i(), kVar.d()) : k.l(authenticationBean, kVar.i());
    }

    private k<UsbServerInfoBean> r(String str, k<UsbSettingBean> kVar) {
        UsbServerInfoBean usbServerInfoBean = null;
        if (kVar == null) {
            return null;
        }
        UsbSettingBean c10 = kVar.c();
        if (c10 != null) {
            Iterator<UsbServerInfoBean> it2 = c10.getServerList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                UsbServerInfoBean next = it2.next();
                if (Objects.equals(str, next.getDeviceId())) {
                    usbServerInfoBean = next;
                    break;
                }
            }
        } else {
            usbServerInfoBean = new UsbServerInfoBean();
            usbServerInfoBean.setDeviceId(str);
        }
        int i10 = a.f65778a[kVar.e().ordinal()];
        return i10 != 1 ? i10 != 2 ? k.n(usbServerInfoBean, kVar.i()) : k.b(usbServerInfoBean, kVar.i(), kVar.d()) : k.l(usbServerInfoBean, kVar.i());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ k y(k kVar) {
        return r(this.f65776g, kVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(AuthenticationBean authenticationBean, boolean z10) throws Exception {
        this.f65777h.n(0);
        if (authenticationBean.getPassword() != null && z10) {
            p.t().M3(authenticationBean.getPassword(), x());
        }
    }

    public void E(boolean z10, String str, String str2) {
        G(new AuthenticationBean(z10, str, str2), false);
    }

    public void F(boolean z10, String str, String str2, String str3) {
        G(new AuthenticationBean(z10, str, str2), !Objects.equals(str2, str3));
    }

    public void H(String str) {
        this.f65776g = str;
    }

    public void I(UsbServerBean usbServerBean) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        usbServerInfoBean.setFtpInternet(usbServerBean);
        usbServerInfoBean.setDeviceId(this.f65776g);
        N(usbServerInfoBean);
    }

    public void J(boolean z10) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        UsbServerBean usbServerBean = new UsbServerBean();
        usbServerBean.setEnable(z10);
        usbServerInfoBean.setFtpLocal(usbServerBean);
        usbServerInfoBean.setDeviceId(this.f65776g);
        N(usbServerInfoBean);
    }

    public void K(boolean z10) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        InterferenceReductionBean interferenceReductionBean = new InterferenceReductionBean();
        interferenceReductionBean.setEnable(z10);
        usbServerInfoBean.setInterferenceReduction(interferenceReductionBean);
        usbServerInfoBean.setDeviceId(this.f65776g);
        N(usbServerInfoBean);
    }

    public void L(boolean z10) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        UsbServerBean usbServerBean = new UsbServerBean();
        usbServerInfoBean.setDeviceId(this.f65776g);
        usbServerBean.setEnable(z10);
        usbServerInfoBean.setMediaServer(usbServerBean);
        N(usbServerInfoBean);
    }

    public void M(boolean z10) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        UsbServerBean usbServerBean = new UsbServerBean();
        usbServerBean.setEnable(z10);
        usbServerInfoBean.setNetworkNeighbor(usbServerBean);
        usbServerInfoBean.setDeviceId(this.f65776g);
        N(usbServerInfoBean);
    }

    public LiveData<k<AuthenticationBean>> k() {
        LiveData t10;
        m.a hVar;
        if (x()) {
            t10 = this.f65774e.B();
            hVar = new g(this);
        } else {
            t10 = this.f65774e.t();
            hVar = new h(this);
        }
        return r0.b(t10, hVar);
    }

    public LiveData<k<DDNSSettingBean>> m() {
        return this.f65775f.k();
    }

    public String n() {
        return this.f65776g;
    }

    public String o() {
        return this.f60585c.B();
    }

    public String p() {
        return this.f60585c.j() == null ? "" : this.f60585c.j().getDeviceNickname();
    }

    public LiveData<k<UsbServerInfoBean>> q() {
        return x() ? r0.b(this.f65774e.B(), new k(this)) : this.f65774e.t();
    }

    public LiveData<Integer> s() {
        return this.f65777h;
    }

    public void setServerName(String str) {
        UsbServerInfoBean usbServerInfoBean = new UsbServerInfoBean();
        usbServerInfoBean.setDeviceId(this.f65776g);
        usbServerInfoBean.setServerName(str);
        N(usbServerInfoBean);
    }

    public boolean t() {
        return u() && m().f() != null && (m().f().c() == null || ((DDNSSettingBean) m().f().c()).getDDNSInfo() == null || !((DDNSSettingBean) m().f().c()).getDDNSInfo().isDdnsStatus());
    }

    public boolean u() {
        return this.f60585c.w2();
    }

    public boolean v(String str) {
        if (!(!x() || this.f65774e.B().f() == null || this.f65774e.B().f().c() == null || ((UsbSettingBean) this.f65774e.B().f().c()).getServerList() == null)) {
            for (UsbServerInfoBean next : ((UsbSettingBean) this.f65774e.B().f().c()).getServerList()) {
                if (!this.f65776g.equals(next.getDeviceId()) && str.equals(next.getServerName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean w() {
        return this.f60585c.r8() && this.f60585c.j7();
    }

    public boolean x() {
        return this.f60585c.C8() && this.f60585c.j7();
    }
}
