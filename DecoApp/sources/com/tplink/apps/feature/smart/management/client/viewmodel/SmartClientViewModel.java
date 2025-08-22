package com.tplink.apps.feature.smart.management.client.viewmodel;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.EnumIotModuleType;
import com.tplink.apps.data.iot.client.model.IoTClientGroupBean;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.base.IotLightStripBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.smart.management.client.exception.IoTManagementException;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.g;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;
import k5.b;
import k5.c;

@HiltViewModel
public class SmartClientViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private a f40377c;

    /* renamed from: d  reason: collision with root package name */
    private b f40378d;

    /* renamed from: e  reason: collision with root package name */
    private c f40379e;

    /* renamed from: f  reason: collision with root package name */
    private p6.a f40380f;

    /* renamed from: g  reason: collision with root package name */
    private io.reactivex.disposables.b f40381g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<List<IotClientBean>> f40382h;

    /* renamed from: i  reason: collision with root package name */
    private final d0<Void> f40383i = new d0<>();

    /* renamed from: j  reason: collision with root package name */
    private final d0<Boolean> f40384j = new d0<>();

    /* renamed from: k  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f40385k = new SingleLiveEvent2<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f40386l = new SingleLiveEvent2<>();

    /* renamed from: m  reason: collision with root package name */
    private final f0<Integer> f40387m = new f0<>();

    /* renamed from: n  reason: collision with root package name */
    private final List<String> f40388n = Arrays.asList(new String[]{"p400m", "l900", "l920", "l930", "kl400", "kl420", "kl400l5", "kl400l10", "kl400l20"});

    /* renamed from: o  reason: collision with root package name */
    private final List<String> f40389o = Arrays.asList(new String[]{"l900", "l920", "l930"});

    @Inject
    public SmartClientViewModel(m0 m0Var, a aVar, b bVar, c cVar, p6.a aVar2) {
        super(m0Var);
        d0<List<IotClientBean>> d0Var = new d0<>();
        this.f40382h = d0Var;
        this.f40377c = aVar;
        this.f40378d = bVar;
        this.f40379e = cVar;
        this.f40380f = aVar2;
        d0Var.q(aVar.o());
        d0Var.r(aVar.j(), new a0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C0(IotClientBean iotClientBean, Long l10) throws Exception {
        S(iotClientBean);
    }

    private List<AutomationTaskBean> D(List<AutomationTaskBean> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (AutomationTaskBean next : list) {
                if (next.isSubTypeSchedule()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g D0(List list, String str, String str2, Boolean bool) throws Exception {
        return (!bool.booleanValue() || !m0()) ? this.f40378d.w(list) : this.f40378d.i0(Collections.singletonList(new SimpleClientBean((String) list.get(0), str, str2)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(io.reactivex.disposables.b bVar) throws Exception {
        this.f40387m.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0() throws Exception {
        this.f40387m.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(Throwable th2) throws Exception {
        this.f40387m.n(2);
    }

    /* access modifiers changed from: private */
    /* renamed from: Q0 */
    public void B0(IotClientBean iotClientBean) {
        List<AutomationTaskBean> D = D(this.f40380f.o());
        ArrayList arrayList = new ArrayList();
        for (AutomationTaskBean next : D) {
            if (Objects.equals(next.getAction_list().get(0).getIot_client_list().get(0).getIot_client_id(), iotClientBean.getIot_client_id())) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            this.f40380f.k(arrayList).J0();
        }
    }

    private void S(IotClientBean iotClientBean) {
        if (iotClientBean != null) {
            IotClientBean iotClientBean2 = new IotClientBean();
            iotClientBean2.setIot_client_id(iotClientBean.getIot_client_id());
            iotClientBean2.setModule(iotClientBean.getModule());
            iotClientBean2.setCategory(iotClientBean.getCategory());
            H(iotClientBean2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g n0(String str, String str2, Boolean bool) throws Exception {
        if (!bool.booleanValue() || !m0()) {
            SimpleClientBean simpleClientBean = new SimpleClientBean(str, str2, "");
            return this.f40378d.i(Arrays.asList(new SimpleClientBean[]{simpleClientBean}));
        }
        return this.f40378d.T(Arrays.asList(new String[]{str}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o0(io.reactivex.disposables.b bVar) throws Exception {
        this.f40387m.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p0() throws Exception {
        this.f40387m.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q0(Throwable th2) throws Exception {
        f0<Integer> f0Var;
        int i10;
        if (th2 instanceof IoTManagementException) {
            f0Var = this.f40387m;
            i10 = 1;
        } else {
            f0Var = this.f40387m;
            i10 = 2;
        }
        f0Var.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int r0(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        return iotClientBean.getGroup().getIndex() - iotClientBean2.getGroup().getIndex();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s0() throws Exception {
        this.f40384j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t0(Throwable th2) throws Exception {
        this.f40384j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0() throws Exception {
        this.f40386l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(IotClientBean iotClientBean, IotClientBean iotClientBean2, Throwable th2) throws Exception {
        ((IotLightStripBean) iotClientBean).setLightStripLength(((IotLightStripBean) iotClientBean2).getLightStripLength());
        this.f40386l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0() throws Exception {
        this.f40385k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(IotClientBean iotClientBean, IotClientBean iotClientBean2, Throwable th2) throws Exception {
        iotClientBean.setName(iotClientBean2.getName());
        this.f40385k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0() throws Exception {
        this.f40383i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z0(List list) {
        if (list != null) {
            this.f40382h.q(list);
        }
    }

    public void A(String str, String str2) {
        z.just(Boolean.valueOf(this.f40378d.c0())).flatMapCompletable(new m(this, str, str2)).R(new x(this)).L0(new y(this), new z(this));
    }

    public int B(int i10) {
        if (i10 > 16777215) {
            i10 = 16777215;
        } else if (i10 < 0) {
            i10 = 0;
        }
        float[] fArr = new float[3];
        Color.colorToHSV(i10 | -16777216, fArr);
        fArr[2] = 1.0f;
        return Color.HSVToColor(fArr) & 16777215;
    }

    public void C() {
        io.reactivex.disposables.b bVar = this.f40381g;
        if (bVar != null) {
            bVar.dispose();
        }
    }

    public List<AutomationTaskBean> E() {
        return this.f40380f.o();
    }

    public LiveData<Integer> F() {
        return this.f40387m;
    }

    public int G(IotClientBean iotClientBean) {
        return (iotClientBean != null && iotClientBean.getModule() == EnumIotModuleType.TPRA) ? 31 : 32;
    }

    public void H(IotClientBean iotClientBean) {
        this.f40377c.B(iotClientBean).subscribe();
    }

    public void H0(IotClientBean iotClientBean) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean})).J0();
    }

    public LiveData<List<IotClientBean>> I() {
        return this.f40382h;
    }

    public void I0(IotClientBean iotClientBean) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean})).J0();
    }

    public LiveData<Boolean> J() {
        return this.f40384j;
    }

    public void J0(IotClientBean iotClientBean) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean})).L0(new e0(this), new f0(this));
    }

    public LiveData<Boolean> K() {
        return this.f40386l;
    }

    public void K0(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean2})).M(new o(this)).O(new p(this, iotClientBean2, iotClientBean)).J0();
    }

    public LiveData<Void> L() {
        return this.f40383i;
    }

    public void L0(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean2})).M(new r(this)).O(new s(this, iotClientBean2, iotClientBean)).J0();
    }

    public LiveData<Boolean> M() {
        return this.f40385k;
    }

    public void M0(IotClientBean iotClientBean) {
        this.f40377c.h(Arrays.asList(new IotClientBean[]{iotClientBean})).L(new d0(this)).J0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.tplink.apps.data.iot.client.model.base.IotClientBean N(java.lang.String r6, com.tplink.apps.data.iot.client.model.EnumIotModuleType r7) {
        /*
            r5 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0042
            if (r7 != 0) goto L_0x0006
            goto L_0x0042
        L_0x0006:
            androidx.lifecycle.d0<java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean>> r1 = r5.f40382h
            monitor-enter(r1)
            androidx.lifecycle.d0<java.util.List<com.tplink.apps.data.iot.client.model.base.IotClientBean>> r2 = r5.f40382h     // Catch:{ all -> 0x003f }
            java.lang.Object r2 = r2.f()     // Catch:{ all -> 0x003f }
            java.util.List r2 = (java.util.List) r2     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x003d
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x003f }
        L_0x0017:
            boolean r3 = r2.hasNext()     // Catch:{ all -> 0x003f }
            if (r3 == 0) goto L_0x003d
            java.lang.Object r3 = r2.next()     // Catch:{ all -> 0x003f }
            com.tplink.apps.data.iot.client.model.base.IotClientBean r3 = (com.tplink.apps.data.iot.client.model.base.IotClientBean) r3     // Catch:{ all -> 0x003f }
            java.lang.String r4 = r3.getIot_client_id()     // Catch:{ all -> 0x003f }
            boolean r4 = r6.equals(r4)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0017
            com.tplink.apps.data.iot.client.model.EnumIotModuleType r4 = r3.getModule()     // Catch:{ all -> 0x003f }
            boolean r4 = r7.equals(r4)     // Catch:{ all -> 0x003f }
            if (r4 == 0) goto L_0x0017
            com.tplink.apps.data.iot.client.model.base.IotClientBean r6 = r3.clone()     // Catch:{ all -> 0x003f }
            monitor-exit(r1)     // Catch:{ all -> 0x003f }
            return r6
        L_0x003d:
            monitor-exit(r1)     // Catch:{ all -> 0x003f }
            return r0
        L_0x003f:
            r6 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x003f }
            throw r6
        L_0x0042:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel.N(java.lang.String, com.tplink.apps.data.iot.client.model.EnumIotModuleType):com.tplink.apps.data.iot.client.model.base.IotClientBean");
    }

    public String N0(String str) {
        if (xd.b.i(str)) {
            return null;
        }
        String trim = str.toLowerCase().replaceFirst("tapo", "").replaceFirst(AppType.KASA, "").trim();
        int indexOf = trim.indexOf(40);
        if (indexOf != -1) {
            trim = trim.substring(0, indexOf);
        }
        int indexOf2 = trim.indexOf(32);
        return indexOf2 != -1 ? trim.substring(0, indexOf2) : trim;
    }

    public List<SpaceBean> O() {
        return this.f40379e.d();
    }

    public void O0(IotClientBean iotClientBean) {
        this.f40377c.c(iotClientBean).N0(io.reactivex.schedulers.b.d()).r0(io.reactivex.android.schedulers.a.c()).M(new b0(this, iotClientBean)).J0();
    }

    public String P(String str, Context context) {
        for (i5.a next : this.f40378d.S()) {
            if (next.a().equals(str)) {
                return w8.a.k(next, context);
            }
        }
        return "";
    }

    public void P0(IotClientBean iotClientBean) {
        this.f40377c.c(iotClientBean).N0(io.reactivex.schedulers.b.d()).r0(io.reactivex.android.schedulers.a.c()).M(new q(this, iotClientBean)).J0();
    }

    public List<IotClientBean> Q(IotClientBean iotClientBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iotClientBean);
        String iot_client_id = iotClientBean.getIot_client_id();
        EnumIotModuleType module = iotClientBean.getModule();
        IoTClientGroupBean group = iotClientBean.getGroup();
        if (group == null) {
            return arrayList;
        }
        synchronized (this.f40382h) {
            List<IotClientBean> f10 = this.f40382h.f();
            if (f10 != null) {
                for (IotClientBean iotClientBean2 : f10) {
                    if (iot_client_id == null || !iot_client_id.equals(iotClientBean2.getIot_client_id()) || module == null || !module.equals(iotClientBean2.getModule())) {
                        if (iotClientBean2.getGroup() != null && Objects.equals(group.getId(), iotClientBean2.getGroup().getId())) {
                            arrayList.add(iotClientBean2);
                        }
                    }
                }
            }
        }
        Collections.sort(arrayList, new n());
        return arrayList;
    }

    public LiveData<Boolean> R() {
        return this.f40378d.k();
    }

    public void R0(TextView textView, double d10) {
        if (d10 >= 0.01d || d10 < 0.0d) {
            T0(textView, d10);
        } else {
            textView.setText("<0.01");
        }
    }

    public void S0(IotClientBean iotClientBean) {
        this.f40377c.r(Arrays.asList(new IotClientBean[]{iotClientBean})).J0();
    }

    public boolean T() {
        return this.f40378d.R();
    }

    public void T0(TextView textView, double d10) {
        if (d10 >= 0.0d) {
            try {
                String format = String.format(Locale.getDefault(), "%.2f", new Object[]{Double.valueOf(d10)});
                if (!TextUtils.isEmpty(format)) {
                    textView.setText(format);
                    return;
                } else {
                    textView.setText("---");
                    return;
                }
            } catch (Exception unused) {
            }
        }
        textView.setText("---");
    }

    public boolean U() {
        return this.f40378d.U();
    }

    public void U0(IotClientBean iotClientBean) {
        C();
        this.f40381g = z.interval(0, 5, TimeUnit.SECONDS).subscribeOn(io.reactivex.schedulers.b.d()).observeOn(io.reactivex.schedulers.b.d()).subscribe(new c0(this, iotClientBean));
    }

    public boolean V(IotClientBean iotClientBean) {
        if (iotClientBean == null || !U() || T() || TextUtils.isEmpty(iotClientBean.getMac())) {
            return false;
        }
        if (!m0()) {
            return true;
        }
        if (iotClientBean.getLinked_device_info() == null || !iotClientBean.getLinked_device_info().isWiredConnected() || !iotClientBean.isOnline()) {
            return !"guest".equals(iotClientBean.getInterfaceType()) || !a0();
        }
        return false;
    }

    public void V0(List<String> list, String str, String str2) {
        z.just(Boolean.valueOf(this.f40378d.c0())).flatMapCompletable(new t(this, list, str, str2)).R(new u(this)).L0(new v(this), new w(this));
    }

    public boolean W() {
        return this.f40378d.f();
    }

    public boolean X() {
        return this.f40378d.M();
    }

    public boolean Y() {
        return this.f40378d.c();
    }

    public boolean Z() {
        return this.f40378d.m();
    }

    public boolean a0() {
        return this.f40378d.f0();
    }

    public boolean b0() {
        return this.f40378d.b0();
    }

    public boolean c0() {
        return this.f40378d.p();
    }

    public boolean d0() {
        return this.f40378d.a0();
    }

    public boolean e0() {
        return this.f40378d.J();
    }

    public boolean f0() {
        return this.f40378d.X();
    }

    public boolean g0() {
        return this.f40378d.I();
    }

    public boolean h0() {
        return this.f40378d.g0();
    }

    public boolean i0(IotClientBean iotClientBean) {
        if (iotClientBean == null || iotClientBean.getType_name() == null) {
            return false;
        }
        String N0 = N0(iotClientBean.getType_name());
        return !TextUtils.isEmpty(N0) && this.f40388n.contains(N0.toLowerCase());
    }

    public boolean j0() {
        return this.f40378d.q();
    }

    public boolean k0(int i10) {
        return m0() ? this.f40378d.V().size() + i10 > this.f40378d.Z() : this.f40378d.j().size() + i10 > this.f40378d.n();
    }

    public boolean l0(IotClientBean iotClientBean) {
        if (iotClientBean == null || iotClientBean.getType_name() == null) {
            return false;
        }
        String N0 = N0(iotClientBean.getType_name());
        return !TextUtils.isEmpty(N0) && this.f40389o.contains(N0.toLowerCase());
    }

    public boolean m0() {
        return this.f40378d.h0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        C();
    }
}
