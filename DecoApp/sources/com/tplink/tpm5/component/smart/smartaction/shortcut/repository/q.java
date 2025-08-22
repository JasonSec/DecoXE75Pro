package com.tplink.tpm5.component.smart.smartaction.shortcut.repository;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import com.google.gson.l;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickHistoryBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickHistoryResult;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickListResult;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSetResultBean;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xd.a;

public class q extends d {

    /* renamed from: f  reason: collision with root package name */
    private static final String f79353f = "oneClickListNewC";

    /* renamed from: g  reason: collision with root package name */
    private static final String f79354g = "oneClickHistoryListNewC";

    /* renamed from: h  reason: collision with root package name */
    private static final Map<Short, Object> f79355h;

    /* renamed from: a  reason: collision with root package name */
    private final List<OneClickSceneBean> f79356a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<OneClickSceneBean> f79357b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<OneClickHistoryBean> f79358c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f79359d = new SingleLiveEvent<>();

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f79360e = new SingleLiveEvent<>();

    static {
        HashMap hashMap = new HashMap();
        f79355h = hashMap;
        ArrayList arrayList = new ArrayList();
        hashMap.put(Short.valueOf(r.N0), arrayList);
        hashMap.put(Short.valueOf(r.O0), arrayList);
        hashMap.put(Short.valueOf(r.P0), arrayList);
        hashMap.put(Short.valueOf(r.Q0), arrayList);
        hashMap.put(Short.valueOf(r.R0), arrayList);
        hashMap.put(Short.valueOf(r.S0), arrayList);
        hashMap.put(Short.valueOf(r.T0), arrayList);
        hashMap.put(Short.valueOf(r.V0), new ArrayList());
    }

    protected q(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D(OneClickHistoryResult oneClickHistoryResult) throws Exception {
        this.f79358c.clear();
        if (!(oneClickHistoryResult == null || oneClickHistoryResult.getHistory_list() == null)) {
            this.f79358c.addAll(oneClickHistoryResult.getHistory_list());
        }
        d0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ OneClickListResult E(OneClickListResult oneClickListResult) throws Exception {
        this.f79356a.clear();
        if (!(oneClickListResult == null || oneClickListResult.getSceneList() == null)) {
            this.f79356a.addAll(oneClickListResult.getSceneList());
        }
        d0();
        return AutomationTransformUtils.transformShortcutList(oneClickListResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F(OneClickListResult oneClickListResult) throws Exception {
        this.f79357b.clear();
        if (!(oneClickListResult == null || oneClickListResult.getSceneList() == null)) {
            this.f79357b.addAll(oneClickListResult.getSceneList());
        }
        this.f79360e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        this.f79360e.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H(Throwable th2) throws Exception {
        c0(r.P0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List I(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(AutomationTransformUtils.transformOneClickScene((OneClickSceneBean) it2.next()));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f79357b.clear();
            this.f79357b.addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f79358c.clear();
            this.f79358c.addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Boolean bool) throws Exception {
        this.f79359d.n(Boolean.valueOf(!Boolean.FALSE.equals(bool)));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        c0(r.T0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        c0(r.V0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        c0(r.Q0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P() throws Exception {
        saveToDatabase(f79353f, new ArrayList(this.f79356a));
        saveToDatabase(f79354g, new ArrayList(this.f79358c));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(String str, OneClickSetResultBean oneClickSetResultBean) throws Exception {
        if (oneClickSetResultBean != null) {
            oneClickSetResultBean.setScene_id(str);
        } else {
            new OneClickSetResultBean(str);
        }
        this.f79360e.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(String str, Throwable th2) throws Exception {
        new OneClickSetResultBean(str);
        this.f79360e.n(Boolean.FALSE);
    }

    private String U(OneClickSceneBean oneClickSceneBean) {
        JSONObject jSONObject = new JSONObject();
        if (oneClickSceneBean == null) {
            return "";
        }
        try {
            String scene_id = oneClickSceneBean.getScene_id();
            EnumSceneAvatar avatar = oneClickSceneBean.getAvatar();
            String scene_name = oneClickSceneBean.getScene_name();
            EnumSceneType scene_type = oneClickSceneBean.getScene_type();
            if (TextUtils.isEmpty(scene_id)) {
                return "";
            }
            jSONObject.put("scene_id", scene_id);
            if (avatar != null) {
                jSONObject.put("avatar", avatar.toString());
            }
            if (!TextUtils.isEmpty(scene_name)) {
                jSONObject.put("scene_name", a.e(scene_name));
            }
            if (scene_type != null) {
                jSONObject.put("scene_type", scene_type.toString());
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private String V(String str, List<OneClickActionBean> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("scene_id", str);
            JSONArray jSONArray = new JSONArray();
            for (int i10 = 0; i10 < list.size(); i10++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("action_id", list.get(i10).getAction_id());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put("action_list", jSONArray);
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private String W(boolean z10, List<OneClickHistoryBean> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("remove_all", z10);
            if (!z10) {
                JSONArray jSONArray = new JSONArray();
                for (int i10 = 0; i10 < list.size(); i10++) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("history_id", list.get(i10).getHistory_id());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("history_list", jSONArray);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private String X(List<String> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < list.size()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("scene_id", list.get(i10));
                jSONArray.put(jSONObject2);
                i10++;
            } catch (JSONException e10) {
                e10.printStackTrace();
                return "";
            }
        }
        if (jSONArray.length() <= 0) {
            return "";
        }
        jSONObject.put("scene_list", jSONArray);
        return jSONObject.toString();
    }

    private String Y(String str) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("scene_id", str);
            jSONObject.put("cur_scene", jSONObject2);
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private void d0() {
        io.reactivex.a.V(new o(this)).N0(b.d()).J0();
    }

    public LiveData<Boolean> A() {
        return this.f79360e;
    }

    public LiveData<Boolean> B() {
        return this.f79359d;
    }

    public boolean C() {
        return false;
    }

    public io.reactivex.a S(OneClickActionBean oneClickActionBean) {
        v(r.S0);
        String scene_id = oneClickActionBean.getScene_id();
        String action_id = oneClickActionBean.getAction_id();
        for (OneClickSceneBean next : this.f79357b) {
            if (next.getScene_id().equals(scene_id) && next.getAction_list() != null) {
                int i10 = 0;
                while (true) {
                    if (i10 >= next.getAction_list().size()) {
                        break;
                    } else if (next.getAction_list().get(i10).getAction_id().equals(action_id)) {
                        next.getAction_list().set(i10, oneClickActionBean);
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        return postRequestForSet(r.S0, new l().c(oneClickActionBean.toString()), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c());
    }

    public io.reactivex.a T(OneClickSceneBean oneClickSceneBean) {
        OneClickSceneBean oneClickSceneBean2;
        v(r.P0);
        String scene_id = oneClickSceneBean.getScene_id();
        EnumSceneAvatar avatar = oneClickSceneBean.getAvatar();
        String scene_name = oneClickSceneBean.getScene_name();
        Iterator<OneClickSceneBean> it2 = this.f79357b.iterator();
        while (true) {
            if (!it2.hasNext()) {
                oneClickSceneBean2 = null;
                break;
            }
            oneClickSceneBean2 = it2.next();
            if (oneClickSceneBean2.getScene_id().equals(scene_id)) {
                break;
            }
        }
        if (oneClickSceneBean2 != null) {
            if (avatar != null) {
                oneClickSceneBean2.setAvatar(avatar);
            }
            if (!TextUtils.isEmpty(scene_name)) {
                oneClickSceneBean2.setScene_name(scene_name);
            }
        }
        return postRequestForSet(r.P0, new l().c(U(oneClickSceneBean)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new a(this));
    }

    public io.reactivex.a Z(String str, List<OneClickActionBean> list) {
        v(r.T0);
        for (OneClickActionBean action_id : list) {
            String action_id2 = action_id.getAction_id();
            for (OneClickSceneBean next : this.f79357b) {
                if (next.getScene_id().equals(str) && next.getAction_list() != null) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= next.getAction_list().size()) {
                            break;
                        } else if (next.getAction_list().get(i10).getAction_id().equals(action_id2)) {
                            next.getAction_list().remove(i10);
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        return postRequestForSet(r.T0, new l().c(V(str, list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new k(this));
    }

    public io.reactivex.a a0(boolean z10, List<OneClickHistoryBean> list) {
        v(r.V0);
        if (z10) {
            this.f79358c.clear();
        }
        return postRequestForSet(r.V0, new l().c(W(z10, list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new h(this));
    }

    public io.reactivex.a b0(List<String> list) {
        v(r.Q0);
        for (String next : list) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f79357b.size()) {
                    break;
                } else if (this.f79357b.get(i10).getScene_id().equals(next)) {
                    this.f79357b.remove(i10);
                    break;
                } else {
                    i10++;
                }
            }
        }
        return postRequestForSet(r.Q0, new l().c(X(list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new l(this));
    }

    public void c0(short s10) {
        List list;
        List list2;
        if (s10 != 16497) {
            if (s10 == 16506) {
                list = (List) f79355h.get(Short.valueOf(s10));
                this.f79358c.clear();
                list2 = this.f79358c;
                list2.addAll(list);
            } else if (!(s10 == 16500 || s10 == 16501 || s10 == 16503 || s10 == 16504)) {
                return;
            }
        }
        list = (List) f79355h.get(Short.valueOf(s10));
        this.f79357b.clear();
        list2 = this.f79357b;
        list2.addAll(list);
    }

    public z<OneClickSetResultBean> e0(String str) {
        return postRequestForSet(r.N0, new l().c(Y(str)), OneClickSetResultBean.class).N1().observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new m(this, str)).doOnError(new n(this, str));
    }

    public void f0() {
        this.mAppDataStoreDAO.A1();
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return "ShortCutModel";
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
        super.preloadCacheData();
        loadListFromDatabase(f79353f, OneClickSceneBean.class).x0(new d()).N(new e(this)).o1();
        loadListFromDatabase(f79354g, OneClickHistoryBean.class).p1(new f(this));
        this.mAppDataStoreDAO.v0().doOnNext(new g(this)).subscribe();
    }

    public z<OneClickActionBean> t(OneClickActionBean oneClickActionBean) {
        return postRequestForSet(r.R0, new l().c(oneClickActionBean.toString()), OneClickActionBean.class).N1().observeOn(io.reactivex.android.schedulers.a.c());
    }

    public z<OneClickSceneBean> u(OneClickSceneBean oneClickSceneBean) {
        return postRequestForSet(r.O0, new l().c(oneClickSceneBean.toString()), OneClickSceneBean.class).x0(new j()).N1().observeOn(io.reactivex.android.schedulers.a.c());
    }

    public void v(short s10) {
        List list;
        Collection collection;
        if (s10 != 16497) {
            if (s10 == 16506) {
                list = (List) f79355h.get(Short.valueOf(s10));
                list.clear();
                collection = this.f79358c;
                list.addAll(collection);
            } else if (!(s10 == 16500 || s10 == 16501 || s10 == 16503 || s10 == 16504)) {
                return;
            }
        }
        list = (List) f79355h.get(Short.valueOf(s10));
        list.clear();
        collection = this.f79357b;
        list.addAll(collection);
    }

    public List<OneClickSceneBean> w() {
        ArrayList arrayList = new ArrayList();
        ArrayList<OneClickSceneBean> arrayList2 = new ArrayList<>(this.f79357b);
        if (!arrayList2.isEmpty()) {
            for (OneClickSceneBean oneClickSceneBean : arrayList2) {
                if (oneClickSceneBean != null) {
                    arrayList.add(oneClickSceneBean.clone());
                }
            }
        }
        return arrayList;
    }

    public z<OneClickHistoryResult> x() {
        return postRequestForGet(r.U0, null, OneClickHistoryResult.class).N1().observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new i(this));
    }

    public List<OneClickHistoryBean> y() {
        ArrayList arrayList = new ArrayList();
        List<OneClickHistoryBean> list = this.f79358c;
        if (list != null && list.size() > 0) {
            for (OneClickHistoryBean next : this.f79358c) {
                if (next != null) {
                    arrayList.add(next.clone());
                }
            }
        }
        return arrayList;
    }

    public z<OneClickListResult> z() {
        return postRequestForGet(r.M0, null, OneClickListResult.class).x0(new p(this)).N1().observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new b(this)).doOnError(new c(this));
    }
}
