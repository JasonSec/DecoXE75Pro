package nh;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean;
import com.tplink.tpm5.component.more.ecomode.advanced.repository.m;
import com.tplink.tpm5.component.more.led.bean.LedScheduleDeviceBean;
import com.tplink.tpm5.component.more.led.repository.bo.DeviceResultBean;
import com.tplink.tpm5.component.more.led.repository.bo.LEDBean;
import com.tplink.tpm5.component.more.led.repository.g;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import td.a;

public class n extends h {

    /* renamed from: m  reason: collision with root package name */
    private static final String f67410m = "LED_LEDSettingViewModel";

    /* renamed from: n  reason: collision with root package name */
    public static final int f67411n = 1320;

    /* renamed from: o  reason: collision with root package name */
    public static final int f67412o = 420;

    /* renamed from: e  reason: collision with root package name */
    private final g f67413e;

    /* renamed from: f  reason: collision with root package name */
    private final m f67414f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<LEDBean> f67415g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f67416h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final Map<String, LEDBean.LEDSchedule> f67417i = new HashMap();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, LEDBean.LEDSchedule> f67418j = new HashMap();

    /* renamed from: k  reason: collision with root package name */
    private List<DeviceResultBean.DeviceBean> f67419k;

    /* renamed from: l  reason: collision with root package name */
    private b f67420l;

    public n(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        d0<LEDBean> d0Var = new d0<>();
        this.f67415g = d0Var;
        g gVar = (g) t.a(this.f60585c, g.class);
        this.f67413e = gVar;
        this.f67414f = (m) t.a(this.f60585c, m.class);
        d0Var.r(gVar.p(), new b(this));
    }

    private List<String> B() {
        ArrayList arrayList = new ArrayList();
        for (DeviceResultBean.DeviceBean next : this.f67419k) {
            if (next.isLedScheduleSupport()) {
                arrayList.add(next.getDeviceId());
            }
        }
        return arrayList;
    }

    private void C(List<DeviceResultBean.DeviceBean> list, LEDBean lEDBean) {
        if (lEDBean != null) {
            this.f67419k = list;
            this.f67417i.clear();
            this.f67418j.clear();
            this.f67418j.putAll(p(lEDBean, list));
            this.f67415g.n(lEDBean);
        }
    }

    private boolean K(LEDBean.LEDSchedule lEDSchedule, LEDBean.LEDSchedule lEDSchedule2) {
        if (!Objects.equals(lEDSchedule2.getEnable(), lEDSchedule.getEnable())) {
            return true;
        }
        boolean booleanValue = lEDSchedule2.getEnable().booleanValue();
        Boolean enableNightMode = lEDSchedule2.getEnableNightMode();
        Integer timeBegin = lEDSchedule2.getTimeBegin();
        Integer timeEnd = lEDSchedule2.getTimeEnd();
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(Boolean.valueOf(booleanValue))) {
            return false;
        }
        if (!Objects.equals(enableNightMode, lEDSchedule.getEnableNightMode())) {
            return true;
        }
        if (bool.equals(enableNightMode)) {
            return !Objects.equals(timeBegin, lEDSchedule.getTimeBegin()) || !Objects.equals(timeEnd, lEDSchedule.getTimeEnd());
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean N(List list, LEDBean lEDBean) throws Exception {
        C(list, lEDBean);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000b, code lost:
        r0 = r2.f67419k;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void O(com.tplink.apps.extensions.resource.k r3) {
        /*
            r2 = this;
            if (r3 != 0) goto L_0x0003
            return
        L_0x0003:
            java.lang.Object r3 = r3.c()
            com.tplink.tpm5.component.more.led.repository.bo.LEDBean r3 = (com.tplink.tpm5.component.more.led.repository.bo.LEDBean) r3
            if (r3 == 0) goto L_0x0018
            java.util.List<com.tplink.tpm5.component.more.led.repository.bo.DeviceResultBean$DeviceBean> r0 = r2.f67419k
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x0016
            goto L_0x0018
        L_0x0016:
            r0 = 0
            goto L_0x0019
        L_0x0018:
            r0 = 1
        L_0x0019:
            boolean r1 = r2.H()
            if (r1 == 0) goto L_0x0022
            if (r0 == 0) goto L_0x0022
            return
        L_0x0022:
            boolean r0 = r2.H()
            if (r0 == 0) goto L_0x002e
            java.util.List<com.tplink.tpm5.component.more.led.repository.bo.DeviceResultBean$DeviceBean> r0 = r2.f67419k
            r2.C(r0, r3)
            goto L_0x0033
        L_0x002e:
            androidx.lifecycle.d0<com.tplink.tpm5.component.more.led.repository.bo.LEDBean> r0 = r2.f67415g
            r0.n(r3)
        L_0x0033:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.n.O(com.tplink.apps.extensions.resource.k):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        this.f67416h.n(Boolean.TRUE);
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f67416h.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(b bVar) throws Exception {
        this.f67416h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S() throws Exception {
        this.f67416h.n(Boolean.TRUE);
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f67416h.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(b bVar) throws Exception {
        this.f67416h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(b bVar) throws Exception {
        this.f67416h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W() throws Exception {
        this.f67416h.n(Boolean.TRUE);
        f0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            this.f67416h.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int Y(LedScheduleDeviceBean ledScheduleDeviceBean, LedScheduleDeviceBean ledScheduleDeviceBean2) {
        String displayNickname;
        String displayNickname2;
        if (Objects.equals(ledScheduleDeviceBean.getDisplayNickname(), ledScheduleDeviceBean2.getDisplayNickname())) {
            displayNickname = ledScheduleDeviceBean.getMac();
            displayNickname2 = ledScheduleDeviceBean2.getMac();
        } else {
            displayNickname = ledScheduleDeviceBean.getDisplayNickname();
            displayNickname2 = ledScheduleDeviceBean2.getDisplayNickname();
        }
        return displayNickname.compareToIgnoreCase(displayNickname2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0113  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a0(com.tplink.tpm5.component.more.led.repository.bo.LEDBean r6) {
        /*
            r5 = this;
            com.tplink.tpm5.component.more.led.repository.bo.LEDBean r0 = new com.tplink.tpm5.component.more.led.repository.bo.LEDBean
            r0.<init>()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            java.lang.Boolean r2 = r6.getEnable()
            boolean r1 = r1.equals(r2)
            com.tplink.tpm5.component.more.led.repository.bo.LEDBean r2 = r5.r()
            if (r2 != 0) goto L_0x0040
            java.lang.Boolean r2 = r6.getEnable()
            r0.setEnable(r2)
            if (r1 == 0) goto L_0x00dc
            boolean r1 = r5.G()
            if (r1 != 0) goto L_0x00dc
            com.tplink.tpm5.component.more.led.repository.bo.LEDBean r1 = new com.tplink.tpm5.component.more.led.repository.bo.LEDBean
            r1.<init>()
        L_0x0029:
            java.lang.Boolean r2 = r6.getEnableNightMode()
            r1.setEnableNightMode(r2)
            java.lang.Integer r2 = r6.getTimeBegin()
            r1.setTimeBegin(r2)
            java.lang.Integer r6 = r6.getTimeEnd()
            r1.setTimeEnd(r6)
            goto L_0x00dd
        L_0x0040:
            java.lang.Boolean r3 = r2.getEnable()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 != 0) goto L_0x008d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r1)
            r0.setEnable(r3)
            if (r1 == 0) goto L_0x00dc
            boolean r1 = r5.G()
            if (r1 != 0) goto L_0x00dc
            java.lang.Boolean r1 = r2.getEnableNightMode()
            java.lang.Boolean r3 = r6.getEnableNightMode()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L_0x0087
            java.lang.Integer r1 = r2.getTimeBegin()
            java.lang.Integer r3 = r6.getTimeBegin()
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L_0x0087
            java.lang.Integer r1 = r2.getTimeEnd()
            java.lang.Integer r2 = r6.getTimeEnd()
            boolean r1 = java.util.Objects.equals(r1, r2)
            if (r1 != 0) goto L_0x00dc
        L_0x0087:
            com.tplink.tpm5.component.more.led.repository.bo.LEDBean r1 = new com.tplink.tpm5.component.more.led.repository.bo.LEDBean
            r1.<init>()
            goto L_0x0029
        L_0x008d:
            if (r1 == 0) goto L_0x00d5
            boolean r3 = r5.G()
            if (r3 != 0) goto L_0x00d5
            java.lang.Boolean r3 = r2.getEnableNightMode()
            java.lang.Boolean r4 = r6.getEnableNightMode()
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L_0x00bf
            java.lang.Integer r3 = r2.getTimeBegin()
            java.lang.Integer r4 = r6.getTimeBegin()
            boolean r3 = java.util.Objects.equals(r3, r4)
            if (r3 == 0) goto L_0x00bf
            java.lang.Integer r2 = r2.getTimeEnd()
            java.lang.Integer r3 = r6.getTimeEnd()
            boolean r2 = java.util.Objects.equals(r2, r3)
            if (r2 != 0) goto L_0x00d5
        L_0x00bf:
            java.lang.Boolean r1 = r6.getEnableNightMode()
            r0.setEnableNightMode(r1)
            java.lang.Integer r1 = r6.getTimeBegin()
            r0.setTimeBegin(r1)
            java.lang.Integer r6 = r6.getTimeEnd()
            r0.setTimeEnd(r6)
            goto L_0x00dc
        L_0x00d5:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            r0.setEnable(r6)
        L_0x00dc:
            r1 = 0
        L_0x00dd:
            io.reactivex.disposables.b r6 = r5.f67420l
            if (r6 == 0) goto L_0x00ec
            boolean r6 = r6.isDisposed()
            if (r6 != 0) goto L_0x00ec
            io.reactivex.disposables.b r6 = r5.f67420l
            r6.dispose()
        L_0x00ec:
            com.tplink.tpm5.component.more.led.repository.g r6 = r5.f67413e
            io.reactivex.a r6 = r6.y(r0)
            if (r1 != 0) goto L_0x0113
            nh.g r0 = new nh.g
            r0.<init>(r5)
            io.reactivex.a r6 = r6.R(r0)
            nh.h r0 = new nh.h
            r0.<init>(r5)
            io.reactivex.a r6 = r6.M(r0)
            nh.i r0 = new nh.i
            r0.<init>(r5)
            io.reactivex.a r6 = r6.O(r0)
            r6.J0()
            goto L_0x0143
        L_0x0113:
            io.reactivex.z r6 = r6.d1()
            com.tplink.tpm5.component.more.led.repository.g r0 = r5.f67413e
            io.reactivex.a r0 = r0.y(r1)
            io.reactivex.z r0 = r0.d1()
            io.reactivex.z r6 = io.reactivex.z.concat(r6, r0)
            nh.j r0 = new nh.j
            r0.<init>(r5)
            io.reactivex.z r6 = r6.doOnSubscribe(r0)
            nh.k r0 = new nh.k
            r0.<init>(r5)
            io.reactivex.z r6 = r6.doOnComplete(r0)
            nh.l r0 = new nh.l
            r0.<init>(r5)
            io.reactivex.z r6 = r6.doOnError(r0)
            r6.subscribe()
        L_0x0143:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.n.a0(com.tplink.tpm5.component.more.led.repository.bo.LEDBean):void");
    }

    private void b0(LEDBean lEDBean) {
        this.f67413e.y(o(lEDBean)).R(new a(this)).M(new e(this)).O(new f(this)).J0();
    }

    private void c0(List<LedScheduleDeviceBean> list) {
        Collections.sort(list, new d());
    }

    private void f0() {
        p.t().U2(H(), d0(), this.f67413e.o());
    }

    private LEDBean o(LEDBean lEDBean) {
        LEDBean lEDBean2 = new LEDBean();
        Boolean bool = Boolean.TRUE;
        if (!bool.equals(lEDBean.getLedIndividualControl()) || !d0()) {
            Boolean bool2 = Boolean.FALSE;
            lEDBean2.setLedIndividualControl(bool2);
            boolean equals = bool.equals(lEDBean.getEnable());
            lEDBean2.setEnable(Boolean.valueOf(equals));
            if (!G() && equals) {
                if (!bool.equals(lEDBean.getEnableNightMode())) {
                    lEDBean2.setEnableNightMode(bool2);
                } else {
                    lEDBean2.setEnableNightMode(bool);
                    lEDBean2.setTimeBegin(lEDBean.getTimeBegin());
                    lEDBean2.setTimeEnd(lEDBean.getTimeEnd());
                }
            }
        } else {
            lEDBean2.setLedIndividualControl(bool);
            lEDBean2.setSchedule(z(lEDBean.getSchedule()));
        }
        return lEDBean2;
    }

    private Map<String, LEDBean.LEDSchedule> p(LEDBean lEDBean, List<DeviceResultBean.DeviceBean> list) {
        HashMap hashMap = new HashMap();
        if (!(lEDBean == null || lEDBean.getSchedule() == null)) {
            for (LEDBean.LEDSchedule next : lEDBean.getSchedule()) {
                hashMap.put(next.getDeviceId(), next.copy());
            }
            String x10 = x();
            LEDBean.LEDSchedule lEDSchedule = (LEDBean.LEDSchedule) hashMap.get(x10);
            if (lEDSchedule == null) {
                lEDSchedule = new LEDBean.LEDSchedule(x10, lEDBean.getEnable(), lEDBean.getEnableNightMode(), lEDBean.getTimeBegin(), lEDBean.getTimeEnd());
            }
            for (DeviceResultBean.DeviceBean next2 : list) {
                if (next2.isLedScheduleSupport()) {
                    String deviceId = next2.getDeviceId();
                    if (((LEDBean.LEDSchedule) hashMap.get(deviceId)) == null) {
                        LEDBean.LEDSchedule lEDSchedule2 = new LEDBean.LEDSchedule(lEDSchedule);
                        lEDSchedule2.setDeviceId(deviceId);
                        hashMap.put(deviceId, lEDSchedule2);
                    }
                }
            }
        }
        return hashMap;
    }

    private List<LedScheduleDeviceBean> v(List<LedScheduleDeviceBean> list, List<LedScheduleDeviceBean> list2, LedScheduleDeviceBean ledScheduleDeviceBean) {
        ArrayList arrayList = new ArrayList(list);
        if (!list2.isEmpty()) {
            LedScheduleDeviceBean ledScheduleDeviceBean2 = new LedScheduleDeviceBean();
            ledScheduleDeviceBean2.setNotSupportTip(true);
            if (ledScheduleDeviceBean != null) {
                ledScheduleDeviceBean2.setGatewayDeviceName(ledScheduleDeviceBean.getDisplayNickname());
            }
            arrayList.add(ledScheduleDeviceBean2);
            arrayList.addAll(list2);
        }
        if (ledScheduleDeviceBean != null) {
            arrayList.add(0, ledScheduleDeviceBean);
        }
        return arrayList;
    }

    private GenericDevice w(String str) {
        return this.f60585c.u().g(str);
    }

    private String x() {
        return this.f60585c.u().u();
    }

    private LEDBean.LEDSchedule y(LEDBean.LEDSchedule lEDSchedule) {
        LEDBean.LEDSchedule lEDSchedule2 = new LEDBean.LEDSchedule();
        Boolean bool = Boolean.TRUE;
        boolean equals = bool.equals(lEDSchedule.getEnable());
        lEDSchedule2.setDeviceId(lEDSchedule.getDeviceId());
        lEDSchedule2.setEnable(Boolean.valueOf(equals));
        if (G()) {
            return lEDSchedule2;
        }
        if (!equals || !bool.equals(lEDSchedule.getEnableNightMode())) {
            lEDSchedule2.setEnableNightMode(Boolean.FALSE);
        } else {
            lEDSchedule2.setEnableNightMode(bool);
            lEDSchedule2.setTimeBegin(lEDSchedule.getTimeBegin());
            lEDSchedule2.setTimeEnd(lEDSchedule.getTimeEnd());
        }
        return lEDSchedule2;
    }

    private List<LEDBean.LEDSchedule> z(List<LEDBean.LEDSchedule> list) {
        LEDBean.LEDSchedule lEDSchedule;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry<String, LEDBean.LEDSchedule> value : this.f67417i.entrySet()) {
            LEDBean.LEDSchedule lEDSchedule2 = (LEDBean.LEDSchedule) value.getValue();
            LEDBean.LEDSchedule y10 = y(lEDSchedule2);
            if (y10.getEnableNightMode() != null && y10.getEnable() == null) {
                y10.setEnable(Boolean.TRUE);
            }
            arrayList.add(y10);
            arrayList2.add(lEDSchedule2.getDeviceId());
        }
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList arrayList4 = new ArrayList();
        for (LEDBean.LEDSchedule deviceId : list) {
            arrayList4.add(deviceId.getDeviceId());
        }
        for (DeviceResultBean.DeviceBean next : this.f67419k) {
            if (next.isLedScheduleSupport() && !arrayList4.contains(next.getDeviceId())) {
                arrayList3.add(next.getDeviceId());
            }
        }
        for (String str : arrayList3) {
            if (!arrayList2.contains(str) && (lEDSchedule = this.f67418j.get(str)) != null) {
                LEDBean.LEDSchedule y11 = y(lEDSchedule);
                y11.setTimeBegin(lEDSchedule.getTimeBegin());
                y11.setTimeEnd(lEDSchedule.getTimeEnd());
                arrayList.add(y11);
            }
        }
        return arrayList;
    }

    public LiveData<Boolean> A() {
        return this.f67416h;
    }

    public boolean D() {
        k f10 = this.f67414f.w().f();
        return (f10 == null || f10.c() == null || ((EcoModeAdvancedBean) f10.c()).getPowerModeBean() == null || !"always".equals(((EcoModeAdvancedBean) f10.c()).getPowerModeBean().getScheduleMode())) ? false : true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000a, code lost:
        r0 = r4.f67414f.w().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean E() {
        /*
            r4 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r4.f60585c
            boolean r0 = r0.z3()
            r1 = 0
            if (r0 == 0) goto L_0x000a
            return r1
        L_0x000a:
            com.tplink.tpm5.component.more.ecomode.advanced.repository.m r0 = r4.f67414f
            androidx.lifecycle.LiveData r0 = r0.w()
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            if (r0 == 0) goto L_0x003d
            java.lang.Object r2 = r0.c()
            if (r2 == 0) goto L_0x003d
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            java.lang.Object r3 = r0.c()
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean r3 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean) r3
            java.lang.Boolean r3 = r3.getActive()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x003d
            java.lang.Object r0 = r0.c()
            com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean r0 = (com.tplink.tpm5.component.more.ecomode.advanced.repository.bo.EcoModeAdvancedBean) r0
            boolean r0 = r0.isEcoLevel3()
            if (r0 == 0) goto L_0x003d
            r1 = 1
        L_0x003d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nh.n.E():boolean");
    }

    public boolean F() {
        return this.f60585c.Q5(3);
    }

    public boolean G() {
        return this.f60585c.O5();
    }

    public boolean H() {
        return this.f60585c.Q5(4);
    }

    public boolean I() {
        return this.f60585c.Q5(2);
    }

    public boolean J() {
        return this.f60585c.U5();
    }

    public boolean L(LEDBean lEDBean) {
        if (lEDBean == null) {
            return false;
        }
        LEDBean r10 = r();
        if (r10 == null) {
            return !Objects.equals(Boolean.FALSE, lEDBean.getEnable());
        }
        Boolean enable = r10.getEnable();
        Boolean enableNightMode = r10.getEnableNightMode();
        Integer timeBegin = r10.getTimeBegin();
        Integer timeEnd = r10.getTimeEnd();
        if (G()) {
            return !Objects.equals(enable, lEDBean.getEnable());
        }
        if (enable == null) {
            return !Objects.equals(enableNightMode, lEDBean.getEnableNightMode()) || !Objects.equals(timeBegin, lEDBean.getTimeBegin()) || !Objects.equals(timeEnd, lEDBean.getTimeEnd());
        }
        if (enable.equals(lEDBean.getEnable())) {
            if (!enable.booleanValue()) {
                return false;
            }
            if (Objects.equals(enableNightMode, lEDBean.getEnableNightMode()) && Objects.equals(timeBegin, lEDBean.getTimeBegin()) && Objects.equals(timeEnd, lEDBean.getTimeEnd())) {
                return false;
            }
        }
        return true;
    }

    public boolean M(LEDBean lEDBean) {
        if (lEDBean == null) {
            return false;
        }
        LEDBean r10 = r();
        if (r10 == null) {
            return !Objects.equals(Boolean.FALSE, lEDBean.getEnable());
        }
        if (!Objects.equals(lEDBean.getLedIndividualControl(), r10.getLedIndividualControl())) {
            return true;
        }
        return (!Boolean.TRUE.equals(r10.getLedIndividualControl()) || !d0()) ? L(lEDBean) : !this.f67417i.isEmpty();
    }

    public void Z(LEDBean lEDBean) {
        if (H()) {
            b0(lEDBean);
        } else {
            a0(lEDBean);
        }
    }

    public boolean d0() {
        return H() && B().size() > 1;
    }

    public void e0(LEDBean lEDBean, LEDBean.LEDSchedule lEDSchedule) {
        if (lEDBean != null && lEDSchedule != null) {
            String deviceId = lEDSchedule.getDeviceId();
            LEDBean.LEDSchedule lEDSchedule2 = this.f67418j.get(deviceId);
            LEDBean.LEDSchedule lEDSchedule3 = this.f67417i.get(deviceId);
            if (lEDSchedule2 != null) {
                if (K(lEDSchedule2, lEDSchedule)) {
                    this.f67417i.put(deviceId, lEDSchedule.copy());
                } else if (lEDSchedule3 != null) {
                    this.f67417i.remove(deviceId);
                }
                List<LEDBean.LEDSchedule> schedule = lEDBean.getSchedule();
                int i10 = 0;
                while (true) {
                    if (i10 >= schedule.size()) {
                        break;
                    } else if (Objects.equals(schedule.get(i10).getDeviceId(), deviceId)) {
                        schedule.set(i10, lEDSchedule);
                        break;
                    } else {
                        i10++;
                    }
                }
                lEDBean.setSchedule(schedule);
            }
        }
    }

    public void q() {
        z<LEDBean> n10 = this.f67413e.n();
        d0<LEDBean> d0Var = this.f67415g;
        Objects.requireNonNull(d0Var);
        this.f67420l = n10.subscribe((ol.g<? super LEDBean>) new m(d0Var));
    }

    public LEDBean r() {
        return this.f67413e.o();
    }

    public void s() {
        z.zip(this.f67413e.l(), this.f67413e.n(), new c(this)).subscribe();
    }

    public LiveData<LEDBean> t() {
        return this.f67415g;
    }

    public List<LedScheduleDeviceBean> u(LEDBean lEDBean) {
        if (lEDBean == null) {
            a.e(f67410m, "led_schedule_-ledBean-is-null");
            return new ArrayList();
        } else if (this.f67419k == null) {
            a.e(f67410m, "led_schedule_-mDevices-is-null");
            return new ArrayList();
        } else {
            List<LEDBean.LEDSchedule> schedule = lEDBean.getSchedule();
            HashMap hashMap = new HashMap();
            for (LEDBean.LEDSchedule next : schedule) {
                hashMap.put(next.getDeviceId(), next);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LedScheduleDeviceBean ledScheduleDeviceBean = null;
            for (DeviceResultBean.DeviceBean next2 : this.f67419k) {
                GenericDevice w10 = w(next2.getDeviceId());
                if (w10 != null) {
                    LEDBean.LEDSchedule lEDSchedule = (LEDBean.LEDSchedule) hashMap.get(next2.getDeviceId());
                    if (lEDSchedule == null) {
                        lEDSchedule = this.f67418j.get(next2.getDeviceId());
                    }
                    LedScheduleDeviceBean ledScheduleDeviceBean2 = new LedScheduleDeviceBean(lEDSchedule, w10, next2.isLedScheduleSupport());
                    if (w10.isMasterDevice()) {
                        ledScheduleDeviceBean = ledScheduleDeviceBean2;
                    } else if (next2.isLedScheduleSupport()) {
                        arrayList.add(ledScheduleDeviceBean2);
                    } else {
                        arrayList2.add(ledScheduleDeviceBean2);
                    }
                }
            }
            c0(arrayList);
            c0(arrayList2);
            return v(arrayList, arrayList2, ledScheduleDeviceBean);
        }
    }
}
