package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import com.tplink.apps.data.parentalcontrols.athome.repository.a;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import dagger.hilt.android.lifecycle.HiltViewModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class ParentControlFamilyTimeViewModel extends BaseSavedStateViewModel {

    /* renamed from: c  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37296c = new SingleLiveEvent2<>();

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37297d = new SingleLiveEvent2<>();

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37298e = new SingleLiveEvent2<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37299f = new SingleLiveEvent2<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<FamilyTime> f37300g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37301h = new SingleLiveEvent2<>();

    /* renamed from: i  reason: collision with root package name */
    private final a f37302i;

    /* renamed from: j  reason: collision with root package name */
    private final d f37303j;

    /* renamed from: k  reason: collision with root package name */
    private final List<String> f37304k = new ArrayList();

    /* renamed from: l  reason: collision with root package name */
    private final FamilyTime f37305l = new FamilyTime();

    @Inject
    public ParentControlFamilyTimeViewModel(@NonNull m0 m0Var, a aVar, d dVar) {
        super(m0Var);
        this.f37302i = aVar;
        this.f37303j = dVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(List list) throws Exception {
        this.f37305l.merge(new FamilyTime((List<String>) list));
        this.f37300g.n(this.f37305l);
        this.f37304k.addAll(list);
        this.f37298e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(Throwable th2) throws Exception {
        this.f37298e.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(FamilyTime familyTime) throws Exception {
        this.f37305l.merge(familyTime);
        this.f37300g.n(familyTime);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        this.f37300g.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(List list) throws Exception {
        this.f37305l.merge(new FamilyTime((List<String>) list));
        this.f37300g.n(this.f37305l);
        this.f37299f.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Throwable th2) throws Exception {
        this.f37299f.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(int i10) throws Exception {
        FamilyTime familyTime = this.f37305l;
        Boolean bool = Boolean.TRUE;
        familyTime.merge(new FamilyTime(bool, Integer.valueOf(i10)));
        this.f37300g.n(this.f37305l);
        this.f37297d.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K() throws Exception {
        this.f37305l.merge(new FamilyTime(Boolean.FALSE));
        this.f37300g.n(this.f37305l);
        this.f37296c.n(Boolean.TRUE);
    }

    private void r(List<com.tplink.apps.feature.parentalcontrols.athome.bean.d> list, String str, List<String> list2) {
        int i10 = 0;
        while (i10 < list2.size()) {
            ClientSampleModel m10 = this.f37303j.m(list2.get(i10));
            boolean z10 = true;
            boolean z11 = i10 == 0;
            if (i10 != list2.size() - 1) {
                z10 = false;
            }
            list.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.d(str, m10, z11, z10));
            i10++;
        }
    }

    private void s(List<com.tplink.apps.feature.parentalcontrols.athome.bean.d> list, List<ClientSampleModel> list2) {
        int i10 = 0;
        while (i10 < list2.size()) {
            ClientSampleModel clientSampleModel = list2.get(i10);
            boolean z10 = true;
            boolean z11 = i10 == 0;
            if (i10 != list2.size() - 1) {
                z10 = false;
            }
            list.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.d("", clientSampleModel, z11, z10));
            i10++;
        }
    }

    public LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> A() {
        return this.f37302i.k();
    }

    public LiveData<Boolean> B() {
        return this.f37297d;
    }

    public LiveData<Boolean> C() {
        return this.f37296c;
    }

    public void L(List<String> list) {
        this.f37302i.n(new FamilyTime(list)).L0(new n2(this, list), new o2(this));
    }

    public void M() {
        this.f37301h.n(Boolean.TRUE);
    }

    public void N(int i10) {
        this.f37302i.n(new FamilyTime(Boolean.TRUE, Integer.valueOf(i10))).K0(new m2(this, i10));
    }

    public void O() {
        this.f37302i.n(new FamilyTime(Boolean.FALSE)).K0(new p2(this));
    }

    public void o(List<String> list) {
        this.f37304k.clear();
        this.f37302i.n(new FamilyTime(list)).L0(new k2(this, list), new l2(this));
    }

    public List<com.tplink.apps.feature.parentalcontrols.athome.bean.d> p(Context context, List<com.tplink.apps.data.parentalcontrols.athome.model.a> list) {
        Collections.sort(list);
        ArrayList arrayList = new ArrayList();
        for (com.tplink.apps.data.parentalcontrols.athome.model.a next : list) {
            List<String> P = next.P();
            if (P != null && !P.isEmpty()) {
                arrayList.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.d(context.getString(c.h.family_care_add_owner_devices, new Object[]{next.getName()}), P));
                r(arrayList, next.g0(), P);
            }
        }
        List<ClientSampleModel> t10 = this.f37303j.t();
        if (!t10.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (ClientSampleModel T : t10) {
                arrayList2.add(T.T());
            }
            arrayList.add(new com.tplink.apps.feature.parentalcontrols.athome.bean.d(context.getString(c.h.parent_control_family_time_other_devices), arrayList2));
            s(arrayList, t10);
        }
        return arrayList;
    }

    public List<ClientSampleModel> q(List<String> list) {
        List<ClientSampleModel> k10 = this.f37303j.k(list);
        Collections.sort(k10, e.k());
        return k10;
    }

    public LiveData<Boolean> t() {
        return this.f37298e;
    }

    public List<String> u() {
        return this.f37304k;
    }

    public void v() {
        this.f37302i.f().subscribe();
    }

    public void w() {
        if (this.f37302i.m()) {
            this.f37302i.l().doOnNext(new q2(this)).doOnError(new r2(this)).subscribe();
        }
    }

    public LiveData<FamilyTime> x() {
        return this.f37300g;
    }

    public LiveData<Boolean> y() {
        return this.f37301h;
    }

    public LiveData<Boolean> z() {
        return this.f37299f;
    }
}
