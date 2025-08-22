package com.tplink.apps.feature.smart.management.scaffold.viewmodel;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;
import com.tplink.apps.data.smartaction.model.automation.AutomationTaskBean;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.smart.management.client.bean.analysis.SaveResultAnalysisBean;
import com.tplink.apps.feature.smart.management.client.bean.analysis.SaveResultType;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import k5.a;
import k5.b;
import k5.c;

@HiltViewModel
public class SmartClientListViewModel extends BaseSavedStateViewModel {

    /* renamed from: l  reason: collision with root package name */
    private static final Comparator<IotClientBean> f40646l = new r();

    /* renamed from: c  reason: collision with root package name */
    private a f40647c;

    /* renamed from: d  reason: collision with root package name */
    private c f40648d;

    /* renamed from: e  reason: collision with root package name */
    private p6.a f40649e;

    /* renamed from: f  reason: collision with root package name */
    private b f40650f;

    /* renamed from: g  reason: collision with root package name */
    private final List<AutomationTaskBean> f40651g = new ArrayList();

    /* renamed from: h  reason: collision with root package name */
    private final List<IotClientBean> f40652h = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    private final d0<List<IotClientBean>> f40653i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<List<AutomationTaskBean>> f40654j;

    /* renamed from: k  reason: collision with root package name */
    private final d0<Boolean> f40655k;

    @Inject
    public SmartClientListViewModel(m0 m0Var, a aVar, c cVar, p6.a aVar2, b bVar) {
        super(m0Var);
        d0<List<IotClientBean>> d0Var = new d0<>();
        this.f40653i = d0Var;
        d0<List<AutomationTaskBean>> d0Var2 = new d0<>();
        this.f40654j = d0Var2;
        d0<Boolean> d0Var3 = new d0<>();
        this.f40655k = d0Var3;
        this.f40647c = aVar;
        this.f40648d = cVar;
        this.f40649e = aVar2;
        this.f40650f = bVar;
        u();
        d0Var.r(aVar.j(), new o(this));
        d0Var2.r(aVar2.e(), new p(this));
        d0Var3.r(aVar.f(), new q(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(k kVar) {
        this.f40655k.n(Boolean.valueOf(kVar.j()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int B(IotClientBean iotClientBean, IotClientBean iotClientBean2) {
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

    private void m(List<AutomationTaskBean> list) {
        if (list != null) {
            this.f40651g.clear();
            for (AutomationTaskBean next : list) {
                if (next.isSubTypeSchedule()) {
                    this.f40651g.add(next);
                }
            }
        }
    }

    private void u() {
        List<IotClientBean> o10 = this.f40647c.o();
        Collections.sort(o10, f40646l);
        this.f40652h.clear();
        this.f40652h.addAll(o10);
        m(this.f40649e.o());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w() throws Exception {
        e("CategorySmart", "ActionTurnDevice", new SaveResultAnalysisBean(SaveResultType.SUCCESS).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(Throwable th2) throws Exception {
        e("CategorySmart", "ActionTurnDevice", new SaveResultAnalysisBean(SaveResultType.FAIL).toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(List list) {
        if (list != null) {
            Collections.sort(list, f40646l);
            this.f40652h.clear();
            this.f40652h.addAll(list);
            this.f40653i.n(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z(k kVar) {
        if (kVar != null) {
            m((List) kVar.c());
            this.f40654j.n(this.f40651g);
        }
    }

    public void C(IotClientBean iotClientBean) {
        this.f40647c.h(Arrays.asList(new IotClientBean[]{iotClientBean})).L0(new m(this), new n(this));
    }

    public void D() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f40647c.g());
        arrayList.add(this.f40648d.h());
        arrayList.add(this.f40649e.i());
        if (this.f40650f.f()) {
            arrayList.add(this.f40650f.D().d1());
        }
        z.mergeDelayError(arrayList, 1).subscribe();
    }

    public List<IotClientBean> n() {
        return this.f40652h;
    }

    public LiveData<List<AutomationTaskBean>> o() {
        return this.f40654j;
    }

    public List<AutomationTaskBean> p() {
        return this.f40651g;
    }

    public List<String> q() {
        return this.f40650f.e0();
    }

    public LiveData<Boolean> r() {
        return this.f40655k;
    }

    public LiveData<List<IotClientBean>> s() {
        return this.f40653i;
    }

    public List<SpaceBean> t() {
        return this.f40648d.d();
    }

    public boolean v() {
        return this.f40650f.J();
    }
}
