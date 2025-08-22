package com.tplink.apps.feature.ecomode.general.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.ecomode.general.model.LedControlBean;
import com.tplink.apps.data.ecomode.general.model.PowerModeGeneralBean;
import com.tplink.apps.data.ecomode.general.model.WifiScheduleBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.ecomode.analysis.EcoModeGeneralAnalysisBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Objects;
import javax.inject.Inject;
import s4.a;

@HiltViewModel
public class EcoModeGeneralViewModel extends BaseSavedStateViewModel {

    /* renamed from: m  reason: collision with root package name */
    public static final String f31245m = "low_power";

    /* renamed from: n  reason: collision with root package name */
    public static final String f31246n = "all_day";

    /* renamed from: o  reason: collision with root package name */
    public static final int f31247o = 1320;

    /* renamed from: p  reason: collision with root package name */
    public static final int f31248p = 420;

    /* renamed from: q  reason: collision with root package name */
    public static final int f31249q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f31250r = 420;

    /* renamed from: c  reason: collision with root package name */
    private final a f31251c;

    /* renamed from: d  reason: collision with root package name */
    private final PowerModeGeneralBean f31252d = new PowerModeGeneralBean();

    /* renamed from: e  reason: collision with root package name */
    private final WifiScheduleBean f31253e = new WifiScheduleBean();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f31254f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f31255g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f31256h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final d0<Void> f31257i;

    /* renamed from: j  reason: collision with root package name */
    private com.tplink.apps.data.ecomode.general.model.a f31258j;

    /* renamed from: k  reason: collision with root package name */
    private WifiScheduleBean f31259k;

    /* renamed from: l  reason: collision with root package name */
    private LedControlBean f31260l;

    @Inject
    public EcoModeGeneralViewModel(m0 m0Var, a aVar) {
        super(m0Var);
        d0<Void> d0Var = new d0<>();
        this.f31257i = d0Var;
        this.f31251c = aVar;
        z();
        d0Var.r(aVar.q(), new l(this));
        d0Var.r(aVar.f(), new m(this));
        d0Var.r(aVar.p(), new n(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(b bVar) throws Exception {
        this.f31255g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Object obj) throws Exception {
        this.f31255g.n(Boolean.TRUE);
        d0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f31255g.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(com.tplink.apps.data.ecomode.general.model.a aVar) {
        this.f31258j = aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(WifiScheduleBean wifiScheduleBean) {
        this.f31259k = wifiScheduleBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(LedControlBean ledControlBean) {
        this.f31260l = ledControlBean;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(b bVar) throws Exception {
        this.f31255g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T() throws Exception {
        this.f31255g.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        this.f31255g.n(Boolean.FALSE);
    }

    private z<Boolean> X(com.tplink.apps.data.ecomode.general.model.a aVar) {
        return this.f31251c.n(aVar).d1();
    }

    private z<Boolean> Z(LedControlBean ledControlBean) {
        return ledControlBean != null ? this.f31251c.t(ledControlBean).d1() : z.empty();
    }

    private z<Boolean> a0(WifiScheduleBean wifiScheduleBean) {
        return wifiScheduleBean != null ? this.f31251c.k(wifiScheduleBean).d1() : z.empty();
    }

    /* access modifiers changed from: private */
    /* renamed from: c0 */
    public void R(com.tplink.apps.data.ecomode.general.model.a aVar) {
        if (aVar != null && Boolean.TRUE.equals(aVar.i())) {
            d0();
        }
    }

    private void d0() {
        e("CategoryEcoMode", "ActionEnter", new EcoModeGeneralAnalysisBean(this.f31258j, this.f31259k, this.f31260l, 1).toString());
    }

    public LiveData<LedControlBean> A() {
        return this.f31251c.p();
    }

    public PowerModeGeneralBean B() {
        return this.f31252d;
    }

    public WifiScheduleBean C() {
        return this.f31253e;
    }

    public LiveData<WifiScheduleBean> D() {
        return this.f31251c.f();
    }

    public boolean E(PowerModeGeneralBean powerModeGeneralBean) {
        PowerModeGeneralBean j10;
        com.tplink.apps.data.ecomode.general.model.a aVar = this.f31258j;
        if (aVar != null && (j10 = aVar.j()) != null && TextUtils.equals(powerModeGeneralBean.getType(), j10.getType()) && TextUtils.equals(powerModeGeneralBean.getScheduleMode(), j10.getScheduleMode()) && Objects.equals(powerModeGeneralBean.getTimeBegin(), j10.getTimeBegin())) {
            return !Objects.equals(powerModeGeneralBean.getTimeEnd(), j10.getTimeEnd());
        }
        return true;
    }

    public boolean F() {
        return this.f31251c.a();
    }

    public boolean G() {
        return this.f31251c.g();
    }

    public boolean H() {
        return this.f31251c.c();
    }

    public Boolean I() {
        return this.f31256h.f();
    }

    public boolean J() {
        return this.f31251c.l();
    }

    public boolean K() {
        return this.f31251c.o();
    }

    public void V() {
        this.f31251c.b().subscribe(new e(this));
        this.f31251c.d().subscribe();
        this.f31251c.s().subscribe();
    }

    public void W(int i10) {
        this.f31254f.n(Integer.valueOf(i10));
    }

    public void Y(com.tplink.apps.data.ecomode.general.model.a aVar) {
        this.f31251c.n(aVar).R(new f(this)).M(new g(this)).O(new h(this)).J0();
    }

    public void b0(WifiScheduleBean wifiScheduleBean) {
        this.f31251c.k(wifiScheduleBean).J0();
    }

    public void q(com.tplink.apps.data.ecomode.general.model.a aVar, WifiScheduleBean wifiScheduleBean, LedControlBean ledControlBean) {
        r(aVar, wifiScheduleBean, ledControlBean);
        e("CategoryEcoMode", "ActionComplete", new EcoModeGeneralAnalysisBean(aVar != null ? aVar.j() : null, wifiScheduleBean, ledControlBean).toString());
    }

    public void r(com.tplink.apps.data.ecomode.general.model.a aVar, WifiScheduleBean wifiScheduleBean, LedControlBean ledControlBean) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(X(aVar));
        arrayList.add(a0(wifiScheduleBean));
        arrayList.add(Z(ledControlBean));
        z.mergeDelayError(arrayList, 1).doOnSubscribe(new i(this)).subscribe(new j(this), new k(this));
    }

    public Integer s() {
        return Integer.valueOf(this.f31251c.r());
    }

    public Integer t() {
        return Integer.valueOf(this.f31251c.j());
    }

    public LiveData<Integer> u() {
        return this.f31254f;
    }

    public LiveData<com.tplink.apps.data.ecomode.general.model.a> v() {
        return this.f31251c.q();
    }

    public LiveData<Boolean> w() {
        return this.f31255g;
    }

    public LiveData<Void> x() {
        return this.f31257i;
    }

    public LiveData<Boolean> y() {
        return this.f31256h;
    }

    public void z() {
        z<Boolean> subscribeOn = this.f31251c.m().subscribeOn(io.reactivex.schedulers.b.d());
        f0<Boolean> f0Var = this.f31256h;
        Objects.requireNonNull(f0Var);
        subscribeOn.doOnNext(new d(f0Var)).subscribe();
    }
}
