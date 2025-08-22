package com.tplink.tpm5.component.more.wps.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.google.gson.i;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.more.wps.repository.bo.EnumWPSStatus;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoBean;
import com.tplink.tpm5.component.more.wps.repository.bo.WPSInfoListBean;
import com.tplink.tpm5.component.more.wps.repository.bo.params.WPSInfoParam;
import com.tplink.tpm5.component.more.wps.repository.bo.results.WPSInfoResult;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import td.a;

public class k extends d {

    /* renamed from: h  reason: collision with root package name */
    public static final int f72133h = 5;

    /* renamed from: a  reason: collision with root package name */
    private final f0<WPSInfoListBean> f72134a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private final SingleLiveEvent<com.tplink.apps.extensions.resource.k<Integer>> f72135b = new SingleLiveEvent<>();

    /* renamed from: c  reason: collision with root package name */
    private int f72136c = 120;

    /* renamed from: d  reason: collision with root package name */
    private boolean f72137d = false;

    /* renamed from: e  reason: collision with root package name */
    private List<WPSInfoBean> f72138e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private WPSInfoBean f72139f;

    /* renamed from: g  reason: collision with root package name */
    private b f72140g;

    protected k(c cVar) {
        super(cVar);
    }

    private void A(List<WPSInfoBean> list) {
        String str;
        WPSInfoBean t10 = t(this.f72139f.getDeviceId(), list);
        if (t10 != null && t10.getWpsBean() != null) {
            EnumWPSStatus wpsState = t10.getWpsBean().getWpsState();
            if (EnumWPSStatus.IDLE == wpsState || (wpsState == EnumWPSStatus.SCANNING && t10.getRemaingTime() <= 0)) {
                if (t10.getWpsBean().isClientAccessed()) {
                    t10.setStatus(2);
                    str = "scan -> idle : success";
                } else {
                    t10.setStatus(3);
                    a.l("TestWPS", "scan -> idle : stop");
                    if (t10.getWPSErrorCode() != 0) {
                        str = "scan -> idle : last error code: " + t10.getWPSErrorCode();
                    }
                    t10 = null;
                }
                a.l("TestWPS", str);
                t10 = null;
            }
            this.f72139f = t10;
        }
    }

    private boolean C(List<WPSInfoBean> list) {
        for (WPSInfoBean next : list) {
            if (next.getWPSErrorCode() != 0 && ((next.getStatus() == 3 || next.getStatus() == 0) && this.f72139f != null)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D(List list) throws Exception {
        return B() ? z.just(Integer.valueOf(v())) : z.error((Throwable) new Exception("finish status"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Integer num) throws Exception {
        V(num == null ? 0 : num.intValue());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List F(WPSInfoResult wPSInfoResult) throws Exception {
        Q(wPSInfoResult.getScanningTime());
        List<WPSBean> wpsBeanList = wPSInfoResult.getWpsBeanList();
        this.f72137d = wPSInfoResult.getEnable() != null && wPSInfoResult.getEnable().booleanValue();
        return X(wpsBeanList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(List list) throws Exception {
        U(list);
        if (C(list)) {
            this.f72135b.n(com.tplink.apps.extensions.resource.k.a(1, (Throwable) null));
        }
        this.f72134a.n(new WPSInfoListBean(this.f72137d, p(this.f72138e)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        P();
        this.f72134a.n(new WPSInfoListBean(this.f72137d, p(this.f72138e)));
        this.f72135b.n(com.tplink.apps.extensions.resource.k.a(1, (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(boolean z10, b bVar) throws Exception {
        this.f72137d = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J() throws Exception {
        this.f72134a.n(new WPSInfoListBean(this.f72137d, p(this.f72138e)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(boolean z10, Throwable th2) throws Exception {
        this.f72137d = z10;
        this.f72134a.n(new WPSInfoListBean(z10, p(this.f72138e)));
        this.f72135b.n(com.tplink.apps.extensions.resource.k.a(Integer.valueOf(((TMPException) th2).getErrCode()), (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        P();
        this.f72134a.n(new WPSInfoListBean(this.f72137d, p(this.f72138e)));
        this.f72135b.n(com.tplink.apps.extensions.resource.k.a(Integer.valueOf(((TMPException) th2).getErrCode()), (Throwable) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(int[] iArr, Long l10) throws Exception {
        iArr[0] = iArr[0] - 1;
        WPSInfoBean r10 = r(this.f72138e);
        if (iArr[0] <= 0) {
            O();
            W();
            return;
        }
        if (r10 != null) {
            r10.getWpsBean().setRemaingTime(iArr[0]);
        }
        this.f72134a.n(new WPSInfoListBean(this.f72137d, this.f72138e));
    }

    private void N(String str, EnumWPSStatus enumWPSStatus, int i10) {
        for (WPSInfoBean next : this.f72138e) {
            if (str.equals(next.getDeviceId())) {
                next.setMaxScanningTime(u());
                EnumWPSStatus enumWPSStatus2 = EnumWPSStatus.SCANNING;
                if (enumWPSStatus2 == enumWPSStatus) {
                    next.setStatus(1);
                    if (next.getWpsBean() != null) {
                        next.getWpsBean().setWpsState(enumWPSStatus2);
                    } else {
                        return;
                    }
                } else {
                    next.setStatus(3);
                    if (next.getWpsBean() != null) {
                        next.getWpsBean().setWpsState(EnumWPSStatus.IDLE);
                    } else {
                        return;
                    }
                }
                next.getWpsBean().setRemaingTime(i10);
                return;
            }
        }
    }

    private void P() {
        WPSInfoBean r10 = r(this.f72138e);
        if (r10 != null) {
            r10.setStatus(3);
        }
        if (r10 != null && r10.getWpsBean() != null) {
            r10.getWpsBean().setWpsState(EnumWPSStatus.IDLE);
        }
    }

    private io.reactivex.a T(List<WPSBean> list, Boolean bool) {
        WPSInfoParam wPSInfoParam = new WPSInfoParam();
        wPSInfoParam.setEnable(bool);
        wPSInfoParam.setWpsBeanList(list);
        return postRequestForSet(r.V1, wPSInfoParam, i.class).S(new a(this)).t0();
    }

    private void V(int i10) {
        W();
        this.f72140g = z.interval(0, 1, TimeUnit.SECONDS).doOnNext(new d(this, new int[]{i10})).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    private List<WPSInfoBean> X(List<WPSBean> list) {
        List<WPSInfoBean> o10 = o(list);
        if (B()) {
            for (WPSInfoBean next : o10) {
                if (!(next.getStatus() == 1 || next.getStatus() == 4)) {
                    next.setStatus(5);
                }
            }
        }
        Collections.sort(o10);
        if (this.f72139f != null) {
            A(o10);
            return o10;
        }
        WPSInfoBean r10 = r(o10);
        this.f72139f = r10;
        if (r10 != null) {
            return o10;
        }
        List<WPSInfoBean> o11 = o(list);
        Collections.sort(o11);
        return o11;
    }

    private List<WPSInfoBean> o(List<WPSBean> list) {
        int i10;
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            for (GenericDevice next : ((c) this.networkContext).i()) {
                WPSBean s10 = s(next.getDeviceId(), list);
                if (s10 != null) {
                    WPSInfoBean wPSInfoBean = new WPSInfoBean();
                    wPSInfoBean.setMeshDevice(next);
                    wPSInfoBean.setWpsBean(s10);
                    wPSInfoBean.setMaxScanningTime(u());
                    if (!ld.b.q0(next)) {
                        i10 = 4;
                    } else {
                        if (EnumWPSStatus.SCANNING == s10.getWpsState() && s10.getRemaingTime() > 0) {
                            i10 = 1;
                        }
                        arrayList.add(wPSInfoBean);
                    }
                    wPSInfoBean.setStatus(i10);
                    arrayList.add(wPSInfoBean);
                }
            }
        }
        return arrayList;
    }

    private List<WPSInfoBean> p(List<WPSInfoBean> list) {
        ArrayList arrayList = new ArrayList();
        for (WPSInfoBean cloneBean : list) {
            arrayList.add(cloneBean.cloneBean());
        }
        return arrayList;
    }

    private WPSInfoBean r(List<WPSInfoBean> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            WPSInfoBean wPSInfoBean = list.get(i10);
            if (1 == wPSInfoBean.getStatus()) {
                return wPSInfoBean;
            }
        }
        return null;
    }

    private WPSBean s(String str, List<WPSBean> list) {
        for (WPSBean next : list) {
            if (str.equals(next.getDeviceId())) {
                return next;
            }
        }
        return null;
    }

    private WPSInfoBean t(String str, List<WPSInfoBean> list) {
        for (WPSInfoBean next : list) {
            if (!TextUtils.isEmpty(str) && str.equals(next.getDeviceId())) {
                return next;
            }
        }
        return null;
    }

    private int v() {
        for (WPSInfoBean next : this.f72138e) {
            if (next.getStatus() == 1) {
                return next.getWpsBean().getRemaingTime();
            }
        }
        return 0;
    }

    public boolean B() {
        for (WPSInfoBean status : this.f72138e) {
            if (status.getStatus() == 1) {
                return true;
            }
        }
        return false;
    }

    public void O() {
        synchronized (this.f72138e) {
            for (WPSInfoBean next : this.f72138e) {
                if (next.getStatus() != 4) {
                    next.resetStatus();
                }
                if (next.getWpsBean() != null) {
                    next.getWpsBean().setWpsState(EnumWPSStatus.IDLE);
                }
            }
            this.f72134a.n(new WPSInfoListBean(this.f72137d, this.f72138e));
        }
    }

    public void Q(int i10) {
        this.f72136c = i10;
    }

    public io.reactivex.a R(boolean z10) {
        WPSInfoParam wPSInfoParam = new WPSInfoParam();
        wPSInfoParam.setEnable(Boolean.valueOf(z10));
        return postRequestForSet(r.V1, wPSInfoParam, i.class).U(new h(this, z10)).Q(new i(this)).S(new j(this, this.f72137d)).t0();
    }

    public io.reactivex.a S(WPSBean wPSBean, Boolean bool) {
        N(wPSBean.getDeviceId(), wPSBean.getWpsState(), wPSBean.getRemaingTime());
        this.f72134a.n(new WPSInfoListBean(this.f72137d, p(this.f72138e)));
        return T(Collections.singletonList(wPSBean), bool);
    }

    public void U(List<WPSInfoBean> list) {
        this.f72138e = list;
    }

    public void W() {
        b bVar = this.f72140g;
        if (bVar != null && !bVar.isDisposed()) {
            this.f72140g.dispose();
            this.f72140g = null;
        }
    }

    public void q() {
        if (B()) {
            w().flatMap(new b(this)).doOnNext(new c(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        }
    }

    public int u() {
        return this.f72136c;
    }

    public z<List<WPSInfoBean>> w() {
        return postRequestForGet(r.U1, null, WPSInfoResult.class).x0(new e(this)).V(new f(this)).S(new g(this)).N1();
    }

    public List<WPSInfoBean> x() {
        return this.f72138e;
    }

    public LiveData<WPSInfoListBean> y() {
        return this.f72134a;
    }

    public LiveData<com.tplink.apps.extensions.resource.k<Integer>> z() {
        return this.f72135b;
    }
}
