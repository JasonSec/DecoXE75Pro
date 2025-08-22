package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.smart.management.client.bean.analysis.SmartAnalysisBean;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import k5.a;
import k5.b;
import k5.c;

@HiltViewModel
public class SmartClientListCardViewModel extends BaseSavedStateViewModel {

    /* renamed from: p  reason: collision with root package name */
    private static final int f40631p = 30;

    /* renamed from: q  reason: collision with root package name */
    private static final Comparator<IotClientBean> f40632q = new a();

    /* renamed from: c  reason: collision with root package name */
    private b f40633c;

    /* renamed from: d  reason: collision with root package name */
    private a f40634d;

    /* renamed from: e  reason: collision with root package name */
    private p6.b f40635e;

    /* renamed from: f  reason: collision with root package name */
    private c f40636f;

    /* renamed from: g  reason: collision with root package name */
    private p6.a f40637g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f40638h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f40639i = false;

    /* renamed from: j  reason: collision with root package name */
    private boolean f40640j = false;

    /* renamed from: k  reason: collision with root package name */
    private final List<IotClientBean> f40641k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final io.reactivex.disposables.a f40642l = new io.reactivex.disposables.a();

    /* renamed from: m  reason: collision with root package name */
    private final io.reactivex.disposables.a f40643m = new io.reactivex.disposables.a();

    /* renamed from: n  reason: collision with root package name */
    private final SingleLiveEvent<List<IotClientBean>> f40644n = new SingleLiveEvent<>();

    /* renamed from: o  reason: collision with root package name */
    private final d0<List<IotClientBean>> f40645o;

    @Inject
    public SmartClientListCardViewModel(m0 m0Var, b bVar, a aVar, p6.b bVar2, c cVar, p6.a aVar2) {
        super(m0Var);
        d0<List<IotClientBean>> d0Var = new d0<>();
        this.f40645o = d0Var;
        this.f40633c = bVar;
        this.f40634d = aVar;
        this.f40635e = bVar2;
        this.f40636f = cVar;
        this.f40637g = aVar2;
        d0Var.r(aVar.j(), new d(this));
    }

    private boolean A() {
        return this.f40633c.H();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(List list) {
        if (list != null) {
            Collections.sort(list, f40632q);
            this.f40641k.clear();
            this.f40641k.addAll(list);
            this.f40645o.n(list);
            this.f40638h = true;
            p();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C() throws Exception {
        this.f40644n.n(new ArrayList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 D(Long l10) throws Exception {
        return this.f40634d.g();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 G(z zVar) throws Exception {
        return zVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int H(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
        if (iotClientBean == null && iotClientBean2 == null) {
            return 0;
        }
        if (iotClientBean != null && TextUtils.isEmpty(iotClientBean.getName()) && iotClientBean2 != null && TextUtils.isEmpty(iotClientBean2.getName())) {
            return 0;
        }
        if (iotClientBean == null || TextUtils.isEmpty(iotClientBean.getName())) {
            return 1;
        }
        if (iotClientBean2 == null || TextUtils.isEmpty(iotClientBean2.getName())) {
            return -1;
        }
        if (iotClientBean.isOnline() && !iotClientBean2.isOnline()) {
            return -1;
        }
        if (!iotClientBean.isOnline() && iotClientBean2.isOnline()) {
            return 1;
        }
        if (iotClientBean.getCategory().getValue() < iotClientBean2.getCategory().getValue()) {
            return -1;
        }
        if (iotClientBean.getCategory().getValue() > iotClientBean2.getCategory().getValue()) {
            return 1;
        }
        return iotClientBean.getName().compareToIgnoreCase(iotClientBean2.getName());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(SmartAnalysisBean smartAnalysisBean, Long l10) throws Exception {
        long longValue = l10.longValue();
        long currentTimeMillis = System.currentTimeMillis();
        if (q(new Date(longValue), new Date(currentTimeMillis)) >= 1) {
            this.f40634d.y(currentTimeMillis);
            e("CategorySmart", "ActionEntry", smartAnalysisBean.toString());
        }
    }

    /* access modifiers changed from: private */
    public void N() {
    }

    private void p() {
        if (this.f40638h && this.f40639i && !this.f40640j) {
            this.f40640j = true;
            if (!A()) {
                return;
            }
            if (this.f40634d.m().size() > 0) {
                this.f40644n.n(this.f40634d.o());
            } else {
                J(false);
            }
        }
    }

    private int q(Date date, Date date2) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(date);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTime(date2);
        int i10 = instance.get(6);
        int i11 = instance2.get(6);
        int i12 = instance.get(1);
        int i13 = instance2.get(1);
        if (i12 == i13) {
            return i11 - i10;
        }
        int i14 = 0;
        while (i12 < i13) {
            i14 = ((i12 % 4 != 0 || i12 % 100 == 0) && i12 % 400 != 0) ? i14 + 365 : i14 + 366;
            i12++;
        }
        return i14 + (i11 - i10);
    }

    public void J(boolean z10) {
        if (z10) {
            this.f40644n.n(null);
        }
        this.f40642l.b(this.f40634d.i().doFinally(new b(this)).subscribe());
    }

    public void K() {
        M();
        this.f40643m.b(z.timer(30, TimeUnit.SECONDS).flatMap(new f(this)).retryWhen(new g()).repeatWhen(new h()).subscribeOn(io.reactivex.schedulers.b.d()).subscribe());
    }

    public void L(Boolean bool) {
        this.f40639i = bool.booleanValue();
        p();
    }

    public void M() {
        this.f40643m.e();
    }

    public void O(SmartAnalysisBean smartAnalysisBean) {
        this.f40634d.n().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new e(this, smartAnalysisBean)).subscribe();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f40642l.e();
        M();
    }

    public List<IotClientBean> r() {
        return this.f40641k;
    }

    public List<AutomationTaskBean> s() {
        return this.f40637g.o();
    }

    public void t() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(this.f40634d.g());
        arrayList.add(this.f40636f.h());
        arrayList.add(this.f40637g.i());
        arrayList.add(this.f40635e.c());
        z.mergeDelayError(arrayList, 1).doFinally(new c(this)).subscribe();
    }

    public LiveData<List<IotClientBean>> u() {
        return this.f40645o;
    }

    public List<ShortcutSceneBean> v() {
        return this.f40635e.h();
    }

    public SmartAnalysisBean w() {
        ArrayList arrayList = new ArrayList();
        if (r().isEmpty() && v().isEmpty() && s().isEmpty()) {
            return new SmartAnalysisBean(false);
        }
        for (IotClientBean next : this.f40634d.o()) {
            IotClientBean iotClientBean = new IotClientBean();
            iotClientBean.setCategory(next.getCategory());
            iotClientBean.setModule(next.getModule());
            iotClientBean.setType_name(next.getType_name());
            arrayList.add(iotClientBean);
        }
        return new SmartAnalysisBean(true, v().size(), s().size(), arrayList);
    }

    public List<SpaceBean> x() {
        return this.f40636f.d();
    }

    public LiveData<List<IotClientBean>> y() {
        return this.f40644n;
    }

    public boolean z() {
        return this.f40633c.z();
    }
}
