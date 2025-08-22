package com.tplink.tpm5.component.parentalcontrol.tm.viewmodel;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.client.model.e;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileUpdateBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.network.repo.g;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.network.client.di.ClientModule;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import com.tplink.tpm5.component.network.client.repository.k0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPClientType;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerClientBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.u0;
import io.reactivex.disposables.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.SortedMap;
import java.util.TreeMap;
import q4.a;

public class o0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final u0 f76271e;

    /* renamed from: f  reason: collision with root package name */
    private final k0 f76272f;

    /* renamed from: g  reason: collision with root package name */
    private final a f76273g;

    /* renamed from: h  reason: collision with root package name */
    private final SortedMap<com.tplink.apps.data.parentalcontrols.athome.model.a, List<ClientSampleModel>> f76274h = new TreeMap();

    /* renamed from: i  reason: collision with root package name */
    private final SingleLiveEvent2<Pair<com.tplink.apps.data.parentalcontrols.athome.model.a, Integer>> f76275i = new SingleLiveEvent2<>();

    public o0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        g c10 = t.c(this.f60585c);
        this.f76271e = (u0) c10.a(this.f60585c, u0.class);
        this.f76272f = (k0) c10.a(this.f60585c, k0.class);
        this.f76273g = ClientModule.f72455a.a(this.f60585c);
    }

    private List<ClientSampleModel> B(List<ClientSampleModel> list, List<ClientSampleModel> list2) {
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

    private void C(String str, List<ClientSampleModel> list, List<ClientSampleModel> list2) {
        io.reactivex.a.V(new j0(this, list, this.f76272f.c0(), str, list2)).L(new k0(this)).J0();
    }

    private g.a i(String str) {
        g.a aVar = new g.a();
        String j02 = this.f76271e.j0(str);
        if (j02 != null) {
            aVar.f(j02);
            if ("custom".equals(j02) || "default".equals(j02)) {
                aVar.h(this.f76271e.r0(str));
            }
        }
        return aVar;
    }

    private List<ClientSampleModel> j(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f76272f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (Objects.equals(clientBean.getOwnerId(), aVar.g0())) {
                arrayList.add(this.f76273g.m(clientBean.getMac()));
            }
        }
        return arrayList;
    }

    private List<String> k(String str) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f76272f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (Objects.equals(clientBean.getOwnerId(), str)) {
                arrayList.add(clientBean.getMac());
            }
        }
        return arrayList;
    }

    private List<com.tplink.apps.data.parentalcontrols.athome.model.a> m() {
        ArrayList arrayList = new ArrayList();
        for (OwnerBean next : this.f76271e.F0()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
            List<String> k10 = k(next.getOwnerId());
            aVar.W0(next.getOwnerId());
            aVar.T0(next.getName());
            aVar.O0(k10);
            arrayList.add(aVar);
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private ProfileUpdateBean n(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ProfileUpdateBean profileUpdateBean = new ProfileUpdateBean(2);
        profileUpdateBean.setOwnerBean(aVar);
        return profileUpdateBean;
    }

    private List<ProfileUpdateBean> o(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List<ClientSampleModel> list) {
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

    private ProfileUpdateBean q(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        ProfileUpdateBean profileUpdateBean = new ProfileUpdateBean(0);
        profileUpdateBean.setOwnerBean(aVar);
        profileUpdateBean.setAvatar(i(aVar.g0()));
        return profileUpdateBean;
    }

    private List<ClientSampleModel> t(List<ClientSampleModel> list, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (ClientSampleModel next : list) {
            arrayList.add(next.T());
            arrayList2.add(next.V());
        }
        Iterator it2 = new ArrayList(this.f76272f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (!clientBean.isUnknownClient(str) && !arrayList.contains(clientBean.getMac()) && TextUtils.isEmpty(clientBean.getOwnerId()) && arrayList2.contains(clientBean.getName())) {
                arrayList3.add(this.f76273g.m(clientBean.getMac()));
            }
        }
        return arrayList3;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, b bVar) throws Exception {
        this.f76275i.n(new Pair(aVar, (Object) null));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List list, List list2, String str) throws Exception {
        C(aVar.g0(), list, list2);
        this.f76275i.n(new Pair(aVar, 0));
        OwnerBean ownerBean = new OwnerBean();
        ownerBean.setOwnerId(str);
        this.f76271e.P0(ownerBean);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, Throwable th2) throws Exception {
        if (th2 instanceof TMPException) {
            this.f76275i.n(new Pair(aVar, Integer.valueOf(((TMPException) th2).getErrCode())));
        } else {
            this.f76275i.n(new Pair(aVar, 1));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y(List list, Map map, String str, List list2) throws Exception {
        HashMap hashMap = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ClientSampleModel clientSampleModel = (ClientSampleModel) it2.next();
            ClientBean clientBean = (ClientBean) map.get(clientSampleModel.T());
            if (clientBean != null) {
                clientBean.setOwnerId(str);
                this.f76272f.j2(clientBean);
            }
            hashMap.put(clientSampleModel.T(), clientSampleModel);
        }
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            ClientSampleModel clientSampleModel2 = (ClientSampleModel) it3.next();
            ClientBean clientBean2 = (ClientBean) map.get(clientSampleModel2.T());
            ClientSampleModel clientSampleModel3 = (ClientSampleModel) hashMap.get(clientSampleModel2.T());
            if (clientBean2 != null && clientSampleModel3 == null) {
                clientBean2.setOwnerId("");
                this.f76272f.j2(clientBean2);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z() throws Exception {
        this.f76272f.l0().subscribe();
    }

    public void A(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, List<ClientSampleModel> list) {
        String g02 = aVar.g0();
        List<ClientSampleModel> j10 = j(aVar);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(j10);
        arrayList.addAll(list);
        ArrayList arrayList2 = new ArrayList();
        for (ClientSampleModel next : j10) {
            if (!arrayList2.contains(next.T())) {
                arrayList2.add(next.T());
            }
        }
        for (ClientSampleModel next2 : list) {
            if (!arrayList2.contains(next2.T())) {
                arrayList2.add(next2.T());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = new ArrayList(this.f76272f.d0()).iterator();
        while (it2.hasNext()) {
            ClientBean clientBean = (ClientBean) it2.next();
            if (TextUtils.isEmpty(clientBean.getOwnerId()) && arrayList2.contains(clientBean.getMac())) {
                arrayList3.add(new OwnerClientBean(clientBean.getMac(), clientBean.getName(), EnumTMPClientType.value(clientBean.getClientType())));
            }
        }
        this.f76271e.a0(g02, arrayList3).R(new l0(this, aVar)).L0(new m0(this, aVar, arrayList, j10, g02), new n0(this, aVar));
    }

    public void D(List<ClientSampleModel> list) {
        HashMap hashMap = new HashMap();
        for (Map.Entry next : this.f76274h.entrySet()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) next.getKey();
            List<ClientSampleModel> B = B(list, (List) next.getValue());
            if (!B.isEmpty()) {
                aVar.O0(k(aVar.g0()));
                hashMap.put(aVar, B);
            }
        }
        this.f76274h.clear();
        this.f76274h.putAll(hashMap);
    }

    public List<ProfileUpdateBean> h() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry next : this.f76274h.entrySet()) {
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) next.getKey();
            ProfileUpdateBean q10 = q(aVar);
            List<ProfileUpdateBean> o10 = o(aVar, (List) next.getValue());
            ProfileUpdateBean n10 = n(aVar);
            arrayList.add(q10);
            arrayList.addAll(o10);
            arrayList.add(n10);
        }
        return arrayList;
    }

    public int l() {
        return 16;
    }

    public LiveData<Pair<com.tplink.apps.data.parentalcontrols.athome.model.a, Integer>> p() {
        return this.f76275i;
    }

    public String r(List<ProfileUpdateBean> list) {
        if (this.f76274h.size() == 1) {
            return list.get(0).getProfileName();
        }
        return null;
    }

    public void s(Context context) {
        String string = context.getString(R.string.unknown_client_name);
        List<com.tplink.apps.data.parentalcontrols.athome.model.a> m10 = m();
        TreeMap treeMap = new TreeMap();
        for (com.tplink.apps.data.parentalcontrols.athome.model.a next : m10) {
            List<ClientSampleModel> t10 = t(j(next), string);
            if (!t10.isEmpty()) {
                Collections.sort(t10, e.i());
                treeMap.put(next, t10);
            }
        }
        this.f76274h.clear();
        this.f76274h.putAll(treeMap);
    }

    public Map<com.tplink.apps.data.parentalcontrols.athome.model.a, List<ClientSampleModel>> u() {
        return this.f76274h;
    }
}
