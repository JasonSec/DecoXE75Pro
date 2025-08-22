package com.tplink.tpm5.component.more.speedtest.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.tplink.apps.extensions.resource.ResourceStatus;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.component.analysis.p;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.speedtest.repository.bo.EnumTMPSpeedTestStatus;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.SpeedTestServerBean;
import com.tplink.tpm5.component.more.speedtest.repository.bo.params.SpeedTestServerParams;
import com.tplink.tpm5.component.more.speedtest.repository.bo.results.SpeedTestServerResult;
import com.tplink.tpm5.component.more.speedtest.repository.o;
import com.tplink.tpm5.component.network.dpiqos.di.DpiQosModule;
import com.tplink.tpm5.component.network.qos.repository.bo.BandWidthBean;
import com.tplink.tpm5.component.network.qos.repository.e;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import td.a;

public class q extends h {

    /* renamed from: p  reason: collision with root package name */
    public static final int f65383p = 0;

    /* renamed from: q  reason: collision with root package name */
    public static final int f65384q = 1;

    /* renamed from: r  reason: collision with root package name */
    public static final int f65385r = 2;

    /* renamed from: s  reason: collision with root package name */
    public static final int f65386s = 3;

    /* renamed from: t  reason: collision with root package name */
    private static final String f65387t = "SpeedTestDebug";

    /* renamed from: u  reason: collision with root package name */
    private static final Comparator<SpeedTestServerBean> f65388u = new e();

    /* renamed from: e  reason: collision with root package name */
    private final o f65389e = ((o) t.a(this.f60585c, o.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f65390f = ((e) t.a(this.f60585c, e.class));

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Integer> f65391g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private SpeedTestServerResult f65392h;

    /* renamed from: i  reason: collision with root package name */
    private b f65393i;

    /* renamed from: j  reason: collision with root package name */
    private b f65394j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f65395k = true;

    /* renamed from: l  reason: collision with root package name */
    private boolean f65396l = false;

    /* renamed from: m  reason: collision with root package name */
    private final SingleLiveEvent2<Void> f65397m = new SingleLiveEvent2<>();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f65398n = new SingleLiveEvent2<>();

    /* renamed from: o  reason: collision with root package name */
    private final SingleLiveEvent2<Uri> f65399o = new SingleLiveEvent2<>();

    public q(@NotNull @NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        r();
    }

    private z<Integer> J() {
        return this.f65389e.z().flatMap(new i(this)).repeatWhen(new j()).doOnError(new k(this)).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private boolean S(SpeedTestBean speedTestBean) {
        return this.f65389e.w() == null ? speedTestBean != null && speedTestBean.getLastSpeedTestTime() > 0 && (speedTestBean.getDownloadSpeed() > 0 || speedTestBean.getUploadSpeed() > 0) : speedTestBean != null && speedTestBean.getLastSpeedTestTime() > 0 && (speedTestBean.getDownloadSpeed() > 0 || speedTestBean.getUploadSpeed() > 0) && this.f65389e.w().getLastSpeedTestTime() != speedTestBean.getLastSpeedTestTime();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(int i10, Integer num) throws Exception {
        boolean z10 = i10 == num.intValue();
        this.f65395k = z10;
        this.f65398n.n(Boolean.valueOf(z10));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SpeedTestBean W(k kVar) {
        if (kVar == null || !kVar.j()) {
            return null;
        }
        return (SpeedTestBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SpeedTestBean X(k kVar) {
        if (kVar == null) {
            return null;
        }
        return (SpeedTestBean) kVar.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(SpeedTestServerResult speedTestServerResult) throws Exception {
        this.f65392h = speedTestServerResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SpeedTestServerResult Z(k kVar) {
        if (kVar != null && ResourceStatus.ERROR.equals(kVar.e())) {
            return new SpeedTestServerResult();
        }
        if (kVar == null || kVar.c() == null) {
            return null;
        }
        SpeedTestServerResult speedTestServerResult = (SpeedTestServerResult) kVar.c();
        ArrayList arrayList = new ArrayList(((SpeedTestServerResult) kVar.c()).getServerList());
        Comparator<SpeedTestServerBean> comparator = f65388u;
        Collections.sort(arrayList, comparator);
        speedTestServerResult.setServerList(arrayList);
        ArrayList arrayList2 = new ArrayList(((SpeedTestServerResult) kVar.c()).getSingleServerList());
        Collections.sort(arrayList2, comparator);
        speedTestServerResult.setSingleServerList(arrayList2);
        ArrayList arrayList3 = new ArrayList(((SpeedTestServerResult) kVar.c()).getMultiServerList());
        Collections.sort(arrayList3, comparator);
        speedTestServerResult.setMultiServerList(arrayList3);
        return speedTestServerResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a0(Throwable th2) throws Exception {
        if (!TMPException.isCancelException(th2)) {
            if (!"finish status".equals(th2.getMessage())) {
                this.f65391g.n(2);
                a.e(f65387t, "startSpeedTest failed: " + th2.toString());
            }
            this.f65389e.Z(false);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 b0(SpeedTestBean speedTestBean) throws Exception {
        if (EnumTMPSpeedTestStatus.IDLE != speedTestBean.getStatus()) {
            return z.just(1);
        }
        if (S(speedTestBean)) {
            this.f65389e.Y(speedTestBean);
            this.f65391g.n(0);
        } else {
            this.f65391g.n(3);
            a.e(f65387t, "startSpeedTest failed: SpeedTestResultValid");
        }
        return z.error((Throwable) new Exception("finish status"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f0() throws Exception {
        this.f65396l = true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g0(Throwable th2) throws Exception {
        this.f65389e.Z(false);
        if (!"finish status".equals(th2.getMessage())) {
            this.f65391g.n(1);
            a.e(f65387t, "startSpeedTest failed: " + th2.toString());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int h0(SpeedTestServerBean speedTestServerBean, SpeedTestServerBean speedTestServerBean2) {
        if (speedTestServerBean != null && speedTestServerBean2 != null) {
            Integer delayTime = speedTestServerBean.getDelayTime();
            Integer delayTime2 = speedTestServerBean2.getDelayTime();
            return (delayTime == null || delayTime2 == null) ? (delayTime == null && delayTime2 == null) ? speedTestServerBean.getHostName().compareTo(speedTestServerBean2.getHostName()) : delayTime == null ? -1 : 1 : delayTime.compareTo(delayTime2) != 0 ? delayTime.compareTo(delayTime2) : speedTestServerBean.getHostName().compareTo(speedTestServerBean2.getHostName());
        } else if (speedTestServerBean == null && speedTestServerBean2 == null) {
            return 0;
        } else {
            return speedTestServerBean == null ? 1 : -1;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: i0 */
    public Uri e0(Bitmap bitmap) {
        BufferedOutputStream bufferedOutputStream;
        Uri uri = null;
        if (bitmap != null) {
            File file = new File(getApplication().getCacheDir() + "/image_cache/");
            if (!file.exists()) {
                file.mkdir();
            }
            File file2 = new File(file + File.separator + ("share_" + System.currentTimeMillis() + ".png"));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    fileOutputStream.flush();
                    uri = FileProvider.f(getApplication(), getApplication().getPackageName() + ".provider", file2);
                    bufferedOutputStream.close();
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    fileOutputStream.close();
                    throw th2;
                }
            } catch (Exception e10) {
                a.f(e10.getMessage());
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
        }
        return uri;
        throw th;
    }

    private String w() {
        if (this.f60585c.j() == null) {
            return null;
        }
        return this.f60585c.j().getFirmwareVersion();
    }

    private String x() {
        if (this.f60585c.j() == null) {
            return null;
        }
        return this.f60585c.j().getHardwareVersion();
    }

    public BandWidthBean A(Context context) {
        if (!this.f60585c.g3()) {
            return this.f65390f.j();
        }
        com.tplink.apps.data.qos.dpi.model.b g10 = DpiQosModule.f74027a.a(context, this.f60585c).g();
        if (!this.f60585c.j1() || this.f65390f.j() == null) {
            return this.f65390f.k(g10, new BandWidthBean());
        }
        e eVar = this.f65390f;
        return eVar.k(g10, eVar.j());
    }

    public LiveData<Void> B() {
        return this.f65397m;
    }

    public LiveData<Integer> C() {
        return this.f65391g;
    }

    public LiveData<SpeedTestBean> D() {
        return r0.b(this.f65389e.A(), new g());
    }

    public LiveData<Boolean> E() {
        return this.f65398n;
    }

    public LiveData<SpeedTestBean> F() {
        return r0.b(this.f65389e.A(), new l());
    }

    public void G() {
        if (T()) {
            this.f65389e.B().doOnNext(new f(this)).subscribe();
        }
    }

    public SpeedTestServerResult H() {
        return this.f65392h;
    }

    public LiveData<SpeedTestServerResult> I() {
        return r0.b(this.f65389e.C(), new c());
    }

    public boolean K() {
        return this.f65395k;
    }

    public boolean L() {
        return this.f60585c.j1() || this.f60585c.g3() || this.f60585c.E1(2);
    }

    public boolean M() {
        return this.f60585c.E1(1);
    }

    public boolean N() {
        return this.f60585c.s2();
    }

    public boolean O() {
        return this.f65396l;
    }

    public boolean P() {
        return ((c) this.f65389e.getNetworkContext()).q6();
    }

    public boolean Q() {
        return this.f60585c.m7();
    }

    public boolean R() {
        return this.f60585c.U7();
    }

    public boolean T() {
        return this.f60585c.W7();
    }

    public boolean U() {
        return this.f65389e.G();
    }

    public void j0(Bitmap bitmap) {
        z subscribeOn = z.fromCallable(new m(this, bitmap)).subscribeOn(io.reactivex.schedulers.b.d());
        SingleLiveEvent2<Uri> singleLiveEvent2 = this.f65399o;
        Objects.requireNonNull(singleLiveEvent2);
        subscribeOn.subscribe(new n(singleLiveEvent2));
    }

    public void k0() {
        this.f65397m.n(null);
    }

    public void l0(SpeedTestServerParams speedTestServerParams) {
        if (!this.f65389e.G()) {
            this.f65394j = this.f65389e.b0(speedTestServerParams).L(new p(this)).S0(90, TimeUnit.SECONDS).o(J()).doOnError(new d(this)).subscribe();
            p.t().j1(this.f60585c.r(), x(), w());
        }
    }

    public void m0() {
        SpeedTestServerResult speedTestServerResult;
        c cVar;
        p pVar;
        SpeedTestBean w10 = this.f65389e.w();
        if (!T() || this.f65392h == null) {
            pVar = p.t();
            cVar = (c) this.f65389e.getNetworkContext();
            speedTestServerResult = null;
        } else {
            pVar = p.t();
            cVar = (c) this.f65389e.getNetworkContext();
            speedTestServerResult = this.f65392h;
        }
        pVar.G3(cVar, w10, speedTestServerResult, false);
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        b bVar = this.f65393i;
        if (bVar != null && !bVar.isDisposed()) {
            this.f65393i.dispose();
            this.f65393i = null;
        }
        b bVar2 = this.f65394j;
        if (bVar2 != null && !bVar2.isDisposed()) {
            this.f65394j.dispose();
            this.f65394j = null;
        }
    }

    public void p() {
        this.f65389e.W(PlatformUtils.k(getApplication()));
    }

    public void q() {
        this.f65389e.t();
    }

    public void r() {
        this.f65389e.D().m6(io.reactivex.schedulers.b.d()).e2(new o(this, PlatformUtils.k(getApplication()))).f6();
    }

    public void s() {
        this.f65389e.u();
    }

    public void t() {
        q();
        this.f65394j = J().subscribe();
    }

    public void u() {
        this.f65389e.v();
    }

    public LiveData<Uri> v() {
        return this.f65399o;
    }

    public SpeedTestBean y() {
        return this.f65389e.x();
    }

    public String z() {
        return this.f60585c.u().L();
    }
}
