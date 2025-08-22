package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.data.parentalcontrols.athome.repository.f0;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import javax.inject.Inject;
import q4.d;

@HiltViewModel
public class ParentControlProfileUpdateViewModel extends u {

    /* renamed from: r  reason: collision with root package name */
    private final SortedMap<a, List<ClientSampleModel>> f37306r = new TreeMap();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<Pair<a, Boolean>> f37307s = new SingleLiveEvent2<>();

    @Inject
    public ParentControlProfileUpdateViewModel(@NonNull m0 m0Var, f0 f0Var, d dVar) {
        super(m0Var, f0Var, dVar);
    }

    private ProfileUpdateBean A1(a aVar) {
        ProfileUpdateBean profileUpdateBean = new ProfileUpdateBean(0);
        profileUpdateBean.setOwnerBean(aVar);
        profileUpdateBean.setAvatar(t1(aVar.g0()));
        return profileUpdateBean;
    }

    private List<ClientSampleModel> D1(List<ClientSampleModel> list, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Map<String, a> u12 = u1();
        for (ClientSampleModel next : list) {
            arrayList.add(next.T());
            arrayList2.add(next.V());
        }
        Iterator it2 = new ArrayList(this.f37439d.b()).iterator();
        while (it2.hasNext()) {
            ClientSampleModel clientSampleModel = (ClientSampleModel) it2.next();
            if (!clientSampleModel.W() && !str.equalsIgnoreCase(clientSampleModel.V()) && !arrayList.contains(clientSampleModel.T()) && u12.get(clientSampleModel.T()) == null && arrayList2.contains(clientSampleModel.V())) {
                arrayList3.add(clientSampleModel);
            }
        }
        return arrayList3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(a aVar, b bVar) throws Exception {
        this.f37307s.n(new Pair(aVar, (Object) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G1(a aVar, List list, List list2) throws Exception {
        this.f37439d.q(aVar.g0(), list, list2).J0();
        this.f37307s.n(new Pair(aVar, Boolean.TRUE));
        this.f37438c.w0(aVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(a aVar, Throwable th2) throws Exception {
        this.f37307s.n(new Pair(aVar, Boolean.FALSE));
    }

    private List<ClientSampleModel> J1(List<ClientSampleModel> list, List<ClientSampleModel> list2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = new ArrayList(list).iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ClientSampleModel) it2.next()).T());
        }
        for (ClientSampleModel next : list2) {
            if (!arrayList2.contains(next.T())) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    private g.a t1(String str) {
        g.a aVar = new g.a();
        String Q = Q(str);
        if (Q != null) {
            aVar.f(Q);
            if ("custom".equals(Q) || "default".equals(Q)) {
                aVar.h(X(str));
                aVar.g(W(str));
            }
        }
        return aVar;
    }

    private Map<String, a> u1() {
        List<a> J = this.f37438c.J();
        HashMap hashMap = new HashMap();
        for (a next : J) {
            List<String> P = next.P();
            if (P != null && !P.isEmpty()) {
                for (String put : P) {
                    hashMap.put(put, next);
                }
            }
        }
        return hashMap;
    }

    private List<ClientSampleModel> v1(List<String> list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f37439d.b()).iterator();
        while (it2.hasNext()) {
            ClientSampleModel clientSampleModel = (ClientSampleModel) it2.next();
            if (list.contains(clientSampleModel.T())) {
                arrayList.add(clientSampleModel);
            }
        }
        return arrayList;
    }

    private ProfileUpdateBean x1(a aVar) {
        ProfileUpdateBean profileUpdateBean = new ProfileUpdateBean(2);
        profileUpdateBean.setOwnerBean(aVar);
        return profileUpdateBean;
    }

    private List<ProfileUpdateBean> y1(a aVar, List<ClientSampleModel> list) {
        ArrayList arrayList = new ArrayList();
        ArrayList<ClientSampleModel> arrayList2 = new ArrayList<>(list);
        for (ClientSampleModel client : arrayList2) {
            ProfileUpdateBean profileUpdateBean = new ProfileUpdateBean(1);
            profileUpdateBean.setOwnerBean(aVar);
            profileUpdateBean.setClient(client);
            profileUpdateBean.setClients(arrayList2);
            arrayList.add(profileUpdateBean);
        }
        return arrayList;
    }

    public String B1(List<ProfileUpdateBean> list) {
        if (this.f37306r.size() == 1) {
            return list.get(0).getProfileName();
        }
        return null;
    }

    public void C1(Context context) {
        String string = context.getString(c.k.unknown_client_name);
        List<a> J = this.f37438c.J();
        Collections.sort(J);
        TreeMap treeMap = new TreeMap();
        for (a next : J) {
            List<ClientSampleModel> D1 = D1(v1(next.P()), string);
            if (!D1.isEmpty()) {
                Collections.sort(D1, e.i());
                treeMap.put(next, D1);
            }
        }
        this.f37306r.clear();
        this.f37306r.putAll(treeMap);
    }

    public Map<a, List<ClientSampleModel>> E1() {
        return this.f37306r;
    }

    public void I1(a aVar, List<ClientSampleModel> list) {
        ArrayList arrayList = aVar.P() == null ? new ArrayList() : new ArrayList(aVar.P());
        ArrayList arrayList2 = new ArrayList();
        for (ClientSampleModel next : list) {
            if (!arrayList.contains(next.T())) {
                arrayList2.add(next.T());
            }
        }
        ArrayList arrayList3 = new ArrayList(arrayList);
        arrayList3.addAll(arrayList2);
        a aVar2 = new a();
        aVar2.W0(aVar.g0());
        aVar2.O0(arrayList3);
        this.f37438c.P0(aVar2).R(new v2(this, aVar)).L0(new w2(this, aVar, arrayList3, arrayList), new x2(this, aVar));
    }

    public void K1(List<ClientSampleModel> list) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f37306r.entrySet()) {
            a aVar = (a) next.getKey();
            List<ClientSampleModel> J1 = J1(list, (List) next.getValue());
            if (!J1.isEmpty()) {
                hashMap.put(aVar, J1);
            }
        }
        this.f37306r.clear();
        this.f37306r.putAll(hashMap);
    }

    public void q() {
    }

    public List<ProfileUpdateBean> s1() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f37306r.entrySet()) {
            a aVar = (a) next.getKey();
            ProfileUpdateBean A1 = A1(aVar);
            List<ProfileUpdateBean> y12 = y1(aVar, (List) next.getValue());
            ProfileUpdateBean x12 = x1(aVar);
            arrayList.add(A1);
            arrayList.addAll(y12);
            arrayList.add(x12);
        }
        return arrayList;
    }

    public LiveData<List<a>> w1() {
        return this.f37438c.k();
    }

    public LiveData<Pair<a, Boolean>> z1() {
        return this.f37307s;
    }
}
