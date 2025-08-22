package com.tplink.tpm5.component.network.message.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.tplink.apps.network.cloud.basic.repo.app.TcAppUpdateIntegratedRepository;
import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import com.tplink.cloud.bean.update.result.AppVersionResult;
import com.tplink.libtpnetwork.cloud.basic.bean.CloudNotificationMsgType;
import com.tplink.libtpnetwork.cloud.basic.repository.TCMessagePushRepository;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.component.network.client.repository.bo.ClientAccessBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.message.repository.bo.EnumTMPMessageType;
import com.tplink.tpm5.component.network.message.repository.bo.TMPMessageBean;
import com.tplink.tpm5.component.network.message.repository.bo.content.AppVersionContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.content.ClientAccessContent;
import com.tplink.tpm5.component.network.message.repository.bo.content.LatestFirmwareContentV2;
import com.tplink.tpm5.component.network.message.repository.bo.result.MessageResult;
import com.tplink.tpm5.component.network.message.repository.bo.upgrade.MessageFactoryUtil;
import io.reactivex.a;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.w;
import io.reactivex.z;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

public class p extends d implements g0<AppVersionResult> {

    /* renamed from: l  reason: collision with root package name */
    private static final String f74142l = "MessageV2Model";

    /* renamed from: m  reason: collision with root package name */
    private static final String f74143m = "tmpMessageBeanList";

    /* renamed from: n  reason: collision with root package name */
    private static final String f74144n = "tmpGarbageMessageList";

    /* renamed from: o  reason: collision with root package name */
    private static final String f74145o = "cloudMessageStartTime";

    /* renamed from: a  reason: collision with root package name */
    private final List<TMPMessageBean> f74146a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final f0<Boolean> f74147b = new f0<>();

    /* renamed from: c  reason: collision with root package name */
    private final f0<List<TMPMessageBean>> f74148c = new f0<>();

    /* renamed from: d  reason: collision with root package name */
    private final f0<ClientBean> f74149d = new f0<>();

    /* renamed from: e  reason: collision with root package name */
    private final TCMessagePushRepository f74150e;

    /* renamed from: f  reason: collision with root package name */
    private final TcAppUpdateIntegratedRepository f74151f;

    /* renamed from: g  reason: collision with root package name */
    private List<TMPMessageBean> f74152g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private long f74153h = -1;

    /* renamed from: i  reason: collision with root package name */
    private boolean f74154i = false;

    /* renamed from: j  reason: collision with root package name */
    private final AtomicBoolean f74155j = new AtomicBoolean(false);

    /* renamed from: k  reason: collision with root package name */
    private boolean f74156k;

    protected p(c cVar) {
        super(cVar);
        this.f74150e = (TCMessagePushRepository) com.tplink.apps.network.cloud.c.a(cVar.g(), TCMessagePushRepository.class);
        this.f74151f = (TcAppUpdateIntegratedRepository) com.tplink.apps.network.cloud.c.a(cVar.g(), TcAppUpdateIntegratedRepository.class);
        a.w().r0(io.reactivex.android.schedulers.a.c()).K0(new j(this));
        g0().o1();
        N();
    }

    private z<List<TMPMessageBean>> A(boolean z10) {
        return !this.f74155j.compareAndSet(false, true) ? z.empty() : B(z10).a0(new g()).f0(new h(this)).doFinally(new i(this)).onErrorReturnItem(new ArrayList()).defaultIfEmpty(new ArrayList());
    }

    private q<Long> B(boolean z10) {
        return q.v0(Boolean.valueOf(z10)).b0(new a(this));
    }

    private List<String> C() {
        ArrayList arrayList = new ArrayList();
        if (((c) this.networkContext).Y3()) {
            arrayList.add(CloudNotificationMsgType.SECURITY_EVENTS);
            arrayList.add(CloudNotificationMsgType.WEBSITE_ACCESS_EVENT);
            arrayList.add(CloudNotificationMsgType.EXTRA_TIME_EVENT);
        }
        if (((c) this.networkContext).e4() || ((c) this.networkContext).d4()) {
            arrayList.add(CloudNotificationMsgType.SECURITY_EVENTS);
            arrayList.add(CloudNotificationMsgType.HOME_CARE_WEBSITE_ACCESS_REQUEST);
            arrayList.add(CloudNotificationMsgType.HOME_CARE_MORE_INTERNET_TIME);
        }
        arrayList.add("Deco.RenewalFail");
        arrayList.add(CloudNotificationMsgType.NEW_DEVICE_JOINED);
        arrayList.add(CloudNotificationMsgType.WEEK_REPORT);
        arrayList.add(CloudNotificationMsgType.MONTH_REPORT);
        arrayList.add("abnormalLogin");
        arrayList.add("SUBSCRIPTION_EXPIRED");
        if (((c) this.networkContext).N1()) {
            arrayList.add(CloudNotificationMsgType.CAMERA_SECURITY);
        }
        arrayList.add(CloudNotificationMsgType.REQUEST_SCREEN_TIME);
        arrayList.add(CloudNotificationMsgType.SKIP_TIME_CONTROL);
        arrayList.add(CloudNotificationMsgType.UNLOCK_TERMINAL);
        arrayList.add("RELIEVE_APP_LIMIT");
        arrayList.add("KIDS_CERTIFICATE_EXPIRED");
        arrayList.add("KIDS_ONLINE_STATUS");
        arrayList.add("brandPromotion");
        arrayList.add("marketPromotion");
        arrayList.add("announcement");
        arrayList.add("userResearch");
        arrayList.add("other");
        return arrayList;
    }

    private List<TMPMessageBean> J() {
        ArrayList arrayList;
        synchronized (this.f74146a) {
            arrayList = new ArrayList();
            for (TMPMessageBean next : this.f74146a) {
                if (EnumTMPMessageType.NEW_REPORT_V1 == next.getMessageType()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    private long L(NotificationMsgListResult notificationMsgListResult, long j10) {
        if (!(notificationMsgListResult == null || notificationMsgListResult.getNotifications() == null)) {
            for (NotificationMsgBean time : notificationMsgListResult.getNotifications()) {
                j10 = Math.max(j10, time.getTime());
            }
        }
        return j10;
    }

    private void N() {
        this.mNetworkDataStoreDAO.W().subscribeOn(b.d()).doOnNext(new b(this)).subscribe();
    }

    private z<List<TMPMessageBean>> O() {
        return postRequestForGet(r.R, null, MessageResult.class).x0(new d(this)).X0(new ArrayList()).N1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R() throws Exception {
        this.f74155j.compareAndSet(true, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean S(Long l10) throws Exception {
        return l10.longValue() != -1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List T(Long l10, NotificationMsgParam notificationMsgParam, NotificationMsgListResult notificationMsgListResult) throws Exception {
        long L = L(notificationMsgListResult, l10.longValue());
        notificationMsgParam.setObjectId(notificationMsgListResult.getObjectId());
        if (l10.longValue() != L) {
            this.f74153h = L;
            saveToDatabase(f74145o, Long.valueOf(L));
        }
        return MessageFactoryUtil.transformCloudData(notificationMsgListResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 U(Long l10) throws Exception {
        NotificationMsgParam notificationMsgParam = new NotificationMsgParam();
        notificationMsgParam.setMsgTypes(C());
        notificationMsgParam.setDeviceId(((c) this.networkContext).B());
        notificationMsgParam.setIndexTime(l10);
        notificationMsgParam.setToken(((c) this.networkContext).f44350a.d().getToken());
        notificationMsgParam.setLocale(ob.c.a(Locale.getDefault()));
        notificationMsgParam.setDirection(NotificationMsgParam.MessageQueryDirection.ASC);
        notificationMsgParam.setIndex(0);
        notificationMsgParam.setLimit(50);
        notificationMsgParam.setMsgCategories(Collections.singletonList(a.c.Y3));
        notificationMsgParam.setMsgBrand("deco");
        return this.f74150e.I0(notificationMsgParam).map(new l(this, l10, notificationMsgParam));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Long l10) throws Exception {
        this.f74153h = l10.longValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w W(Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return q.v0(-1L);
        }
        long j10 = this.f74153h;
        return j10 == -1 ? loadFromDatabase(f74145o, Long.class).F(0L).V(new k(this)) : q.v0(Long.valueOf(j10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List X(List list, List list2) throws Exception {
        list.addAll(list2);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TMPMessageBean tMPMessageBean = (TMPMessageBean) it2.next();
            if (tMPMessageBean != null && (this.f74156k || tMPMessageBean.getLowConnectionContent() == null)) {
                y(tMPMessageBean);
            }
        }
        n0();
        this.f74148c.n(this.f74146a);
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(Boolean bool) throws Exception {
        this.f74156k = bool.booleanValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List Z(MessageResult messageResult) throws Exception {
        return MessageFactoryUtil.transformData(messageResult.getMessageBeanList(), !((c) this.networkContext).s1() && ((c) this.networkContext).n6());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean a0(List list, List list2) throws Exception {
        synchronized (this.f74146a) {
            this.f74146a.clear();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                TMPMessageBean tMPMessageBean = (TMPMessageBean) it2.next();
                if (tMPMessageBean != null) {
                    this.f74146a.add(tMPMessageBean);
                }
            }
            this.f74152g.clear();
            this.f74152g.addAll(list2);
        }
        this.f74148c.n(this.f74146a);
        return Boolean.TRUE;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0() throws Exception {
        this.f74151f.G2().k(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0() throws Exception {
        this.f74151f.G2().o(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0(List list, List list2, Boolean bool) throws Exception {
        synchronized (this.f74146a) {
            List<TMPMessageBean> i02 = i0(list, this.f74146a, this.f74152g);
            List<TMPMessageBean> h02 = h0(list2, this.f74152g, this.f74146a);
            this.f74146a.clear();
            this.f74146a.addAll(i02);
            this.f74152g = h02;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ w e0(boolean z10, Boolean bool) throws Exception {
        if (!z10) {
            return q.X();
        }
        return g0().V(new c(this, z(this.f74146a), z(this.f74152g)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        saveToDatabase(f74143m, new ArrayList(this.f74146a));
        saveToDatabase(f74144n, new ArrayList(this.f74152g));
    }

    private q<Boolean> g0() {
        Class<TMPMessageBean> cls = TMPMessageBean.class;
        return q.c2(loadListFromDatabase(f74143m, cls).F(Collections.emptyList()), loadListFromDatabase(f74144n, cls).F(Collections.emptyList()), new n(this));
    }

    private List<TMPMessageBean> h0(List<TMPMessageBean> list, List<TMPMessageBean> list2, List<TMPMessageBean> list3) {
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList(list2);
        for (TMPMessageBean next : list) {
            Iterator<TMPMessageBean> it2 = list2.iterator();
            while (true) {
                z10 = true;
                if (it2.hasNext()) {
                    if (next.getMessageId().equals(it2.next().getMessageId())) {
                        z11 = true;
                        break;
                    }
                } else {
                    z11 = false;
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = list3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (next.getMessageId().equals(it3.next().getMessageId())) {
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z11 && !z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private List<TMPMessageBean> i0(List<TMPMessageBean> list, List<TMPMessageBean> list2, List<TMPMessageBean> list3) {
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList(list2);
        for (TMPMessageBean next : list) {
            Iterator<TMPMessageBean> it2 = list2.iterator();
            while (true) {
                z10 = true;
                if (it2.hasNext()) {
                    if (next.getMessageId().equals(it2.next().getMessageId())) {
                        z11 = true;
                        break;
                    }
                } else {
                    z11 = false;
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = list3.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (next.getMessageId().equals(it3.next().getMessageId())) {
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z11 && !z10) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private void u(String str, long j10, AppVersionContentV2 appVersionContentV2) {
        boolean z10;
        synchronized (this.f74146a) {
            TMPMessageBean tMPMessageBean = new TMPMessageBean();
            tMPMessageBean.setMessageId("app_upgrade_version_" + str);
            tMPMessageBean.setTimestamp(j10);
            tMPMessageBean.setMessageType(EnumTMPMessageType.NEW_APP);
            tMPMessageBean.setAppVersionContentV2(appVersionContentV2);
            Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = this.f74152g.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z10) {
                tMPMessageBean.setHasRead(false);
                tMPMessageBean.setClosed(false);
                this.f74146a.add(tMPMessageBean);
                s0(true);
            }
        }
    }

    private void u0(AppVersionResult appVersionResult) {
        u(String.valueOf(appVersionResult.getVersionCode()), new Timestamp(System.currentTimeMillis() / 1000).getTime(), new AppVersionContentV2(appVersionResult.getVersionLog(), appVersionResult.getVersionName(), appVersionResult.getVersionCode()));
        n0();
    }

    private void y(TMPMessageBean tMPMessageBean) {
        boolean z10;
        synchronized (this.f74146a) {
            Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = this.f74152g.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z10) {
                tMPMessageBean.setHasRead(false);
                tMPMessageBean.setClosed(false);
                tMPMessageBean.setGarbage(false);
                this.f74146a.add(tMPMessageBean);
                s0(true);
                if (EnumTMPMessageType.NEW_CLIENT.equals(tMPMessageBean.getMessageType())) {
                    this.f74149d.n(new ClientBean(tMPMessageBean.getNewClientContentV2().getClientName(), tMPMessageBean.getNewClientContentV2().getClientType().getName(), tMPMessageBean.getNewClientContentV2().getMac()));
                }
            }
        }
    }

    private List<TMPMessageBean> z(List<TMPMessageBean> list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            TMPMessageBean tMPMessageBean = (TMPMessageBean) com.tplink.libtputility.serialize.a.a((TMPMessageBean) it2.next());
            if (tMPMessageBean != null) {
                arrayList.add(tMPMessageBean);
            }
        }
        return arrayList;
    }

    public LiveData<ClientBean> D() {
        return this.f74149d;
    }

    public TMPMessageBean E(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (TMPMessageBean next : J()) {
                if (next.getMessageId().equals(str)) {
                    return next;
                }
            }
        }
        return null;
    }

    public List<TMPMessageBean> F() {
        return this.f74146a;
    }

    public TMPMessageBean G(String str) {
        synchronized (this.f74146a) {
            for (TMPMessageBean next : this.f74146a) {
                if (next.getMessageId().equals(str)) {
                    return next;
                }
            }
            return null;
        }
    }

    public z<List<TMPMessageBean>> H(boolean z10) {
        return z.zip(O(), A(z10), new m(this));
    }

    public LiveData<List<TMPMessageBean>> I() {
        return this.f74148c;
    }

    public TMPMessageBean K(String str) {
        synchronized (this.f74146a) {
            for (TMPMessageBean next : this.f74146a) {
                if (next.getMessageId().equals(str) && next.getMessageType() == EnumTMPMessageType.NEW_REPORT_V2) {
                    return next;
                }
            }
            return null;
        }
    }

    public LiveData<Boolean> M() {
        return this.f74147b;
    }

    public List<TMPMessageBean> P(EnumTMPMessageType enumTMPMessageType) {
        ArrayList arrayList;
        synchronized (this.f74146a) {
            arrayList = new ArrayList();
            if (enumTMPMessageType != null) {
                for (TMPMessageBean next : this.f74146a) {
                    if (!next.isHasRead() && next.getMessageType() == enumTMPMessageType) {
                        arrayList.add(next);
                    }
                }
            }
        }
        return arrayList;
    }

    public boolean Q() {
        return this.f74154i;
    }

    public String getModuleTag() {
        return f74142l;
    }

    /* renamed from: j0 */
    public void a(AppVersionResult appVersionResult) {
        u0(appVersionResult);
    }

    public void k0(List<String> list) {
        synchronized (this.f74146a) {
            ArrayList arrayList = new ArrayList();
            for (String next : list) {
                int i10 = 0;
                while (true) {
                    if (i10 >= this.f74146a.size()) {
                        break;
                    }
                    TMPMessageBean tMPMessageBean = this.f74146a.get(i10);
                    if (tMPMessageBean.getMessageId().equals(next)) {
                        tMPMessageBean.setGarbage(true);
                        arrayList.add(tMPMessageBean);
                        this.f74146a.remove(i10);
                        break;
                    }
                    i10++;
                }
            }
            this.f74152g.addAll(arrayList);
        }
    }

    public void l0() {
        this.f74149d.n(null);
    }

    public void m0(boolean z10) {
        q.v0(Boolean.valueOf(z10)).b0(new e(this, z10)).O(new f(this)).t1(b.d()).o1();
    }

    public void n0() {
        m0(true);
    }

    public void o0(String str, boolean z10, boolean z11) {
        Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                if (next.getClientAccessContent() != null) {
                    ClientAccessContent clientAccessContent = next.getClientAccessContent();
                    if (z10) {
                        clientAccessContent.setApproveLoading(z11);
                    } else {
                        clientAccessContent.setRejectLoading(z11);
                    }
                }
            }
        }
        m0(false);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        io.reactivex.a.w().r0(io.reactivex.android.schedulers.a.c()).K0(new o(this));
    }

    public void p0(String str, boolean z10, boolean z11) {
        Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                if (next.getClientAccessContent() != null) {
                    next.getClientAccessContent().setProcessed(z10);
                    next.getClientAccessContent().setApproved(z11);
                }
            }
        }
        m0(false);
    }

    public void q0(String str) {
        Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                next.getExtraTimeCloudContent().setProcessed(true);
                next.getExtraTimeCloudContent().setApproved(false);
                break;
            }
        }
        m0(false);
    }

    public void r0(String str, int i10) {
        Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                next.getExtraTimeCloudContent().setProcessed(true);
                next.getExtraTimeCloudContent().setApproved(true);
                next.getExtraTimeCloudContent().setExtraTime(i10);
                break;
            }
        }
        m0(false);
    }

    public void s0(boolean z10) {
        this.f74154i = z10;
        this.f74147b.n(Boolean.valueOf(z10));
    }

    public void t(String str, long j10, ClientAccessBean clientAccessBean) {
        synchronized (this.f74146a) {
            TMPMessageBean tMPMessageBean = new TMPMessageBean();
            tMPMessageBean.setMessageId(str);
            tMPMessageBean.setTimestamp(j10);
            tMPMessageBean.setMessageType(EnumTMPMessageType.CLIENT_ACCESS_EVENT);
            String mac = clientAccessBean.getMac();
            String clientType = clientAccessBean.getClientType();
            boolean z10 = false;
            tMPMessageBean.setClientAccessContent(new ClientAccessContent(mac, clientType, false, true));
            Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = this.f74152g.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z10) {
                this.f74146a.add(tMPMessageBean);
                s0(true);
            }
        }
    }

    public void t0(String str, boolean z10) {
        Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            TMPMessageBean next = it2.next();
            if (next.getMessageId().equals(str)) {
                if (next.getWebsiteAccessCloudContent() != null) {
                    next.getWebsiteAccessCloudContent().setProcessed(true);
                    next.getWebsiteAccessCloudContent().setApproved(z10);
                }
            }
        }
        m0(false);
    }

    public void v(String str, long j10, LatestFirmwareContentV2 latestFirmwareContentV2) {
        boolean z10;
        synchronized (this.f74146a) {
            TMPMessageBean tMPMessageBean = new TMPMessageBean();
            tMPMessageBean.setMessageId(str);
            tMPMessageBean.setTimestamp(j10);
            tMPMessageBean.setMessageType(EnumTMPMessageType.NEW_FIRMWARE);
            tMPMessageBean.setLatestFirmwareContentV2(latestFirmwareContentV2);
            Iterator<TMPMessageBean> it2 = this.f74146a.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            Iterator<TMPMessageBean> it3 = this.f74152g.iterator();
            while (true) {
                if (it3.hasNext()) {
                    if (it3.next().getMessageId().equals(tMPMessageBean.getMessageId())) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (!z10) {
                this.f74146a.add(tMPMessageBean);
                s0(true);
            }
        }
    }

    public void w() {
        synchronized (this.f74146a) {
            ArrayList arrayList = new ArrayList();
            for (TMPMessageBean messageId : this.f74146a) {
                arrayList.add(messageId.getMessageId());
            }
            k0(arrayList);
            m0(false);
        }
    }

    public void x() {
        synchronized (this.f74146a) {
            ArrayList arrayList = new ArrayList();
            for (TMPMessageBean next : this.f74146a) {
                if (!(EnumTMPMessageType.NEW_REPORT_V1 == next.getMessageType() || EnumTMPMessageType.NEW_REPORT_V2 == next.getMessageType())) {
                    arrayList.add(next);
                }
            }
            this.f74146a.clear();
            this.f74146a.addAll(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (TMPMessageBean next2 : this.f74152g) {
                if (!(EnumTMPMessageType.NEW_REPORT_V1 == next2.getMessageType() || EnumTMPMessageType.NEW_REPORT_V2 == next2.getMessageType())) {
                    arrayList2.add(next2);
                }
            }
            this.f74152g = arrayList2;
            m0(false);
        }
    }
}
