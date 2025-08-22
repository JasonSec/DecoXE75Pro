package com.tplink.tpm5.component.more.trafficusage.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.ClientTrafficUsageBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.TrafficUsagePeriodMode;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.TrafficUsageSettingBean;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.params.TrafficUsageInfoParam;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageClientInfoResult;
import com.tplink.tpm5.component.more.trafficusage.repository.bo.result.TrafficUsageInfoResult;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import pd.a;

public class r extends d {

    /* renamed from: d  reason: collision with root package name */
    private static final String f65543d = "trafficUsageModule";

    /* renamed from: e  reason: collision with root package name */
    private static final String f65544e = "trafficUsageCache";

    /* renamed from: f  reason: collision with root package name */
    private static final String f65545f = "trafficUsageClientCache";

    /* renamed from: g  reason: collision with root package name */
    private static final String f65546g = "trafficUsageClientAppCache";

    /* renamed from: h  reason: collision with root package name */
    private static final String f65547h = "trafficUsageClientDetailEnable";

    /* renamed from: i  reason: collision with root package name */
    private static final String f65548i = "trafficUsageClientDetailTip";

    /* renamed from: j  reason: collision with root package name */
    private static final int f65549j = 16;

    /* renamed from: a  reason: collision with root package name */
    private final f0<Boolean> f65550a = new f0<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f65551b = false;

    /* renamed from: c  reason: collision with root package name */
    private long f65552c = 0;

    protected r(c cVar) {
        super(cVar);
        loadFromDatabase(f65547h, Boolean.class).p1(new n(this));
        loadFromDatabase(f65548i, Long.class).p1(new o(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ TrafficUsageClientInfoResult H(TrafficUsageClientInfoResult trafficUsageClientInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, TrafficUsageClientInfoResult trafficUsageClientInfoResult2) throws Exception {
        b0(trafficUsageClientInfoResult, trafficUsageClientInfoResult2);
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() * 16 >= trafficUsageClientInfoResult2.getSum()) {
            atomicBoolean.set(false);
        }
        return trafficUsageClientInfoResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean I(AtomicBoolean atomicBoolean) throws Exception {
        return !atomicBoolean.get();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ TrafficUsageClientInfoResult J(TrafficUsageClientInfoResult trafficUsageClientInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, TrafficUsageClientInfoResult trafficUsageClientInfoResult2) throws Exception {
        b0(trafficUsageClientInfoResult, trafficUsageClientInfoResult2);
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() * 16 >= trafficUsageClientInfoResult2.getSum()) {
            atomicBoolean.set(false);
        }
        return trafficUsageClientInfoResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean K(AtomicBoolean atomicBoolean) throws Exception {
        return !atomicBoolean.get();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ClientTrafficUsageBean L(String str, TrafficUsageInfoResult trafficUsageInfoResult) throws Exception {
        ClientTrafficUsageBean clientTrafficUsageBean = new ClientTrafficUsageBean();
        for (ClientTrafficUsageBean next : trafficUsageInfoResult.getClientTrafficUsageList()) {
            if (Objects.equals(next.getClientMac(), str)) {
                return next;
            }
        }
        return clientTrafficUsageBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean M(TrafficUsageSettingBean trafficUsageSettingBean) throws Exception {
        this.f65551b = trafficUsageSettingBean.isEnable();
        this.f65550a.n(Boolean.valueOf(trafficUsageSettingBean.isEnable()));
        saveToDatabase(f65547h, Boolean.valueOf(trafficUsageSettingBean.isEnable()));
        return Boolean.valueOf(trafficUsageSettingBean.isEnable());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ TrafficUsageInfoResult N(TrafficUsageInfoResult trafficUsageInfoResult, AtomicInteger atomicInteger, AtomicBoolean atomicBoolean, TrafficUsageInfoResult trafficUsageInfoResult2) throws Exception {
        c0(trafficUsageInfoResult, trafficUsageInfoResult2);
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() * 16 >= trafficUsageInfoResult2.getSum()) {
            atomicBoolean.set(false);
        }
        return trafficUsageInfoResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean O(AtomicBoolean atomicBoolean) throws Exception {
        return !atomicBoolean.get();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(Boolean bool) throws Exception {
        this.f65551b = bool.booleanValue();
        this.f65550a.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(Long l10) throws Exception {
        this.f65552c = l10.longValue();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(String str, Long l10, Long l11, String str2, TrafficUsageClientInfoResult trafficUsageClientInfoResult) throws Exception {
        saveToDatabase(v(str, l10, l11, f65546g) + "_" + str2, trafficUsageClientInfoResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(String str, Long l10, Long l11, String str2, ClientTrafficUsageBean clientTrafficUsageBean) throws Exception {
        saveToDatabase(v(str, l10, l11, f65545f) + "_" + str2, clientTrafficUsageBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        saveToDatabase(f65548i, Long.valueOf(this.f65552c));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(String str, Long l10, Long l11, TrafficUsageInfoResult trafficUsageInfoResult) throws Exception {
        saveToDatabase(v(str, l10, l11, f65544e), trafficUsageInfoResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(boolean z10, b bVar) throws Exception {
        this.f65551b = z10;
        this.f65550a.n(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(boolean z10, Boolean bool) throws Exception {
        saveToDatabase(f65547h, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X(boolean z10, Throwable th2) throws Exception {
        this.f65551b = z10;
        this.f65550a.n(Boolean.valueOf(z10));
    }

    private void b0(TrafficUsageClientInfoResult trafficUsageClientInfoResult, TrafficUsageClientInfoResult trafficUsageClientInfoResult2) {
        trafficUsageClientInfoResult.setSum(trafficUsageClientInfoResult2.getSum());
        trafficUsageClientInfoResult.setTrafficUsageDownload(trafficUsageClientInfoResult2.getTrafficUsageDownload());
        trafficUsageClientInfoResult.setTrafficUsageUpload(trafficUsageClientInfoResult2.getTrafficUsageUpload());
        trafficUsageClientInfoResult.setTotalTrafficUsedListDownload(trafficUsageClientInfoResult2.getTotalTrafficUsedListDownload());
        trafficUsageClientInfoResult.setTotalTrafficUsedListUpload(trafficUsageClientInfoResult2.getTotalTrafficUsedListUpload());
        trafficUsageClientInfoResult.getAppTrafficUsageList().addAll(trafficUsageClientInfoResult2.getAppTrafficUsageList());
        trafficUsageClientInfoResult.getCategoryTrafficUsageList().addAll(trafficUsageClientInfoResult2.getCategoryTrafficUsageList());
    }

    private void c0(TrafficUsageInfoResult trafficUsageInfoResult, TrafficUsageInfoResult trafficUsageInfoResult2) {
        trafficUsageInfoResult.setSum(trafficUsageInfoResult2.getSum());
        trafficUsageInfoResult.setTotalTrafficUsageDownload(trafficUsageInfoResult2.getTotalTrafficUsageDownload());
        trafficUsageInfoResult.setTotalTrafficUsageUpload(trafficUsageInfoResult2.getTotalTrafficUsageUpload());
        trafficUsageInfoResult.setTotalTrafficUsedListDownload(trafficUsageInfoResult2.getTotalTrafficUsedListDownload());
        trafficUsageInfoResult.setTotalTrafficUsedListUpload(trafficUsageInfoResult2.getTotalTrafficUsedListUpload());
        trafficUsageInfoResult.getClientTrafficUsageList().addAll(trafficUsageInfoResult2.getClientTrafficUsageList());
    }

    private String v(String str, Long l10, Long l11, String str2) {
        long j10;
        StringBuilder sb2;
        if ("day".equals(str)) {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            j10 = l10.longValue();
        } else {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("_");
            sb2.append(a.j("yyyyMMdd", l10.longValue()));
            sb2.append("_");
            j10 = l11.longValue();
        }
        sb2.append(a.j("yyyyMMdd", j10));
        return sb2.toString();
    }

    public z<ClientTrafficUsageBean> A(String str, Long l10, Long l11, String str2) {
        return z.concat(a0(str, l10, l11), E(str, l10, l11)).map(new h(str2));
    }

    public long B() {
        return this.f65552c;
    }

    public z<Boolean> C() {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.Y9, null, TrafficUsageSettingBean.class).x0(new g(this)).N1();
    }

    public LiveData<Boolean> D() {
        return this.f65550a;
    }

    public z<TrafficUsageInfoResult> E(String str, Long l10, Long l11) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicInteger atomicInteger = new AtomicInteger();
        return F(str, l10, l11, atomicInteger.get()).map(new p(this, new TrafficUsageInfoResult(), atomicInteger, atomicBoolean)).repeatUntil(new q(atomicBoolean));
    }

    public z<TrafficUsageInfoResult> F(String str, Long l10, Long l11, int i10) {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.X9, new TrafficUsageInfoParam(str, Long.valueOf(l10.longValue() / 1000), l11 == null ? null : Long.valueOf(l11.longValue() / 1000), i10, 16), TrafficUsageInfoResult.class).N1();
    }

    public boolean G() {
        return this.f65551b;
    }

    public z<TrafficUsageClientInfoResult> Y(@TrafficUsagePeriodMode String str, Long l10, Long l11, String str2) {
        return loadFromDatabase(v(str, l10, l11, f65546g) + "_" + str2, TrafficUsageClientInfoResult.class).N1();
    }

    public z<ClientTrafficUsageBean> Z(@TrafficUsagePeriodMode String str, Long l10, Long l11, String str2) {
        return loadFromDatabase(v(str, l10, l11, f65545f) + "_" + str2, ClientTrafficUsageBean.class).N1();
    }

    public z<TrafficUsageInfoResult> a0(@TrafficUsagePeriodMode String str, Long l10, Long l11) {
        return loadFromDatabase(v(str, l10, l11, f65544e), TrafficUsageInfoResult.class).N1();
    }

    public void d0(String str, Long l10, Long l11, TrafficUsageClientInfoResult trafficUsageClientInfoResult, String str2) {
        io.reactivex.a.V(new b(this, str, l10, l11, str2, trafficUsageClientInfoResult)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void e0(String str, Long l10, Long l11, ClientTrafficUsageBean clientTrafficUsageBean, String str2) {
        io.reactivex.a.V(new l(this, str, l10, l11, str2, clientTrafficUsageBean)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void f0(long j10) {
        this.f65552c = j10;
        io.reactivex.a.V(new m(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void g0(String str, Long l10, Long l11, TrafficUsageInfoResult trafficUsageInfoResult) {
        io.reactivex.a.V(new c(this, str, l10, l11, trafficUsageInfoResult)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f65543d;
    }

    public io.reactivex.a h0(boolean z10) {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.Z9, new TrafficUsageSettingBean(z10), Boolean.class).U(new d(this, z10)).V(new e(this, z10)).S(new f(this, this.f65551b)).t0();
    }

    public z<TrafficUsageClientInfoResult> w(String str, Long l10, Long l11, String str2) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicInteger atomicInteger = new AtomicInteger();
        return x(str, l10, l11, atomicInteger.get(), str2).map(new a(this, new TrafficUsageClientInfoResult(), atomicInteger, atomicBoolean)).repeatUntil(new i(atomicBoolean));
    }

    public z<TrafficUsageClientInfoResult> x(String str, Long l10, Long l11, int i10, String str2) {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.f56226aa, new TrafficUsageInfoParam(str, str2, Long.valueOf(l10.longValue() / 1000), l11 == null ? null : Long.valueOf(l11.longValue() / 1000), i10, 16), TrafficUsageClientInfoResult.class).N1();
    }

    public z<TrafficUsageClientInfoResult> y(String str, Long l10, Long l11, String str2) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        AtomicInteger atomicInteger = new AtomicInteger();
        return z(str, l10, l11, atomicInteger.get(), str2).map(new j(this, new TrafficUsageClientInfoResult(), atomicInteger, atomicBoolean)).repeatUntil(new k(atomicBoolean));
    }

    public z<TrafficUsageClientInfoResult> z(String str, Long l10, Long l11, int i10, String str2) {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.f56238ba, new TrafficUsageInfoParam(str, str2, Long.valueOf(l10.longValue() / 1000), l11 == null ? null : Long.valueOf(l11.longValue() / 1000), i10, 16), TrafficUsageClientInfoResult.class).N1();
    }
}
