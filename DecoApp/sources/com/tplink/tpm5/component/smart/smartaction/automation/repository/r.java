package com.tplink.tpm5.component.smart.smartaction.automation.repository;

import androidx.lifecycle.LiveData;
import com.google.gson.l;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationHistoryResult;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationListResult;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTransformUtils;
import com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTriggerBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import io.reactivex.a;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class r extends d {

    /* renamed from: g  reason: collision with root package name */
    private static final String f79325g = "automationTaskListNewC";

    /* renamed from: h  reason: collision with root package name */
    private static final String f79326h = "automationHistoryListNewC";

    /* renamed from: i  reason: collision with root package name */
    private static final int f79327i = 3;

    /* renamed from: j  reason: collision with root package name */
    private static final int f79328j = 3;

    /* renamed from: k  reason: collision with root package name */
    private static final Map<Short, Object> f79329k;

    /* renamed from: a  reason: collision with root package name */
    private final List<AutomationTaskBean> f79330a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<AutomationTaskBean> f79331b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final List<AutomationHistoryBean> f79332c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private int f79333d = 3;

    /* renamed from: e  reason: collision with root package name */
    private int f79334e = 3;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<k<List<AutomationTaskBean>>> f79335f = new SingleLiveEvent<>();

    static {
        HashMap hashMap = new HashMap();
        f79329k = hashMap;
        ArrayList arrayList = new ArrayList();
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.X0), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.Y0), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.Z0), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56217a1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56229b1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56241c1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56253d1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56265e1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56277f1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56313i1), arrayList);
        hashMap.put(Short.valueOf(com.tplink.libtpnetwork.mesh.global.r.f56301h1), new ArrayList());
    }

    protected r(c cVar) {
        super(cVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(AutomationHistoryResult automationHistoryResult) throws Exception {
        this.f79332c.clear();
        if (!(automationHistoryResult == null || automationHistoryResult.getHistory_list() == null)) {
            this.f79332c.addAll(automationHistoryResult.getHistory_list());
        }
        m0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AutomationListResult H(AutomationListResult automationListResult) throws Exception {
        this.f79330a.clear();
        if (automationListResult != null) {
            this.f79333d = automationListResult.getTriggerCountMax();
            this.f79334e = automationListResult.getActionCountMax();
            if (automationListResult.getTaskList() != null) {
                this.f79330a.addAll(automationListResult.getTaskList());
            }
        }
        m0();
        return AutomationTransformUtils.transformAutomationList(automationListResult);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(AutomationListResult automationListResult) throws Exception {
        this.f79331b.clear();
        if (!(automationListResult == null || automationListResult.getTaskList() == null)) {
            this.f79331b.addAll(automationListResult.getTaskList());
        }
        this.f79335f.n(k.f29754e.g(this.f79331b));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f79335f.n(k.a(null, th2));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56265e1);
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.Y0);
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56313i1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56229b1);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List O(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(AutomationTransformUtils.transformAutomationTask((AutomationTaskBean) it2.next()));
            }
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f79331b.clear();
            this.f79331b.addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q(List list) throws Exception {
        if (!list.isEmpty()) {
            this.f79332c.clear();
            this.f79332c.addAll(list);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56277f1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56301h1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.Z0);
        a0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U(Throwable th2) throws Exception {
        l0(com.tplink.libtpnetwork.mesh.global.r.f56241c1);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V() throws Exception {
        saveToDatabase(f79325g, new ArrayList(this.f79330a));
        saveToDatabase(f79326h, new ArrayList(this.f79332c));
    }

    private void a0() {
        this.f79335f.n(k.m(this.f79331b));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0046, code lost:
        if (r5.getTask_mode().equals("period") != false) goto L_0x0048;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String b0(com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r5) {
        /*
            r4 = this;
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            if (r5 == 0) goto L_0x007f
            java.lang.String r1 = "task_id"
            java.lang.String r2 = r5.getTask_id()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = "task_name"
            java.lang.String r2 = r5.getTask_name()     // Catch:{ JSONException -> 0x007b }
            java.lang.String r2 = xd.a.e(r2)     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = r5.getTask_mode()     // Catch:{ JSONException -> 0x007b }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ JSONException -> 0x007b }
            if (r1 != 0) goto L_0x0064
            java.lang.String r1 = "task_mode"
            java.lang.String r2 = r5.getTask_mode()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = r5.getTask_mode()     // Catch:{ JSONException -> 0x007b }
            java.lang.String r2 = "certain_time"
            boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r2 = "period"
            if (r1 != 0) goto L_0x0048
            java.lang.String r1 = r5.getTask_mode()     // Catch:{ JSONException -> 0x007b }
            boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x007b }
            if (r1 == 0) goto L_0x0051
        L_0x0048:
            java.lang.String r1 = "from_time"
            int r3 = r5.getFrom_time()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r3)     // Catch:{ JSONException -> 0x007b }
        L_0x0051:
            java.lang.String r1 = r5.getTask_mode()     // Catch:{ JSONException -> 0x007b }
            boolean r1 = r1.equals(r2)     // Catch:{ JSONException -> 0x007b }
            if (r1 == 0) goto L_0x0064
            java.lang.String r1 = "to_time"
            int r2 = r5.getTo_time()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x007b }
        L_0x0064:
            java.lang.String r1 = "is_enable"
            boolean r2 = r5.is_enable()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r2)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r1 = "repeat_time"
            int r5 = r5.getRepeat_time()     // Catch:{ JSONException -> 0x007b }
            r0.put(r1, r5)     // Catch:{ JSONException -> 0x007b }
            java.lang.String r5 = r0.toString()     // Catch:{ JSONException -> 0x007b }
            goto L_0x0081
        L_0x007b:
            r5 = move-exception
            r5.printStackTrace()
        L_0x007f:
            java.lang.String r5 = ""
        L_0x0081:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.smartaction.automation.repository.r.b0(com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean):java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x007b, code lost:
        if (r9.get(r3).getTask_mode().equals("period") != false) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String c0(java.util.List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean> r9) {
        /*
            r8 = this;
            java.lang.String r0 = ""
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            r3 = 0
        L_0x000d:
            int r4 = r9.size()     // Catch:{ JSONException -> 0x00e0 }
            if (r3 >= r4) goto L_0x00d0
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x00e0 }
            r4.<init>()     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = "task_id"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = r6.getTask_id()     // Catch:{ JSONException -> 0x00e0 }
            r4.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = "task_name"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = r6.getTask_name()     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = xd.a.e(r6)     // Catch:{ JSONException -> 0x00e0 }
            r4.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.Object r5 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r5 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r5     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = r5.getTask_mode()     // Catch:{ JSONException -> 0x00e0 }
            boolean r5 = android.text.TextUtils.isEmpty(r5)     // Catch:{ JSONException -> 0x00e0 }
            if (r5 != 0) goto L_0x00ab
            java.lang.String r5 = "task_mode"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = r6.getTask_mode()     // Catch:{ JSONException -> 0x00e0 }
            r1.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.Object r5 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r5 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r5     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = r5.getTask_mode()     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = "certain_time"
            boolean r5 = r5.equals(r6)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r6 = "period"
            if (r5 != 0) goto L_0x007d
            java.lang.Object r5 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r5 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r5     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = r5.getTask_mode()     // Catch:{ JSONException -> 0x00e0 }
            boolean r5 = r5.equals(r6)     // Catch:{ JSONException -> 0x00e0 }
            if (r5 == 0) goto L_0x008c
        L_0x007d:
            java.lang.String r5 = "from_time"
            java.lang.Object r7 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r7 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r7     // Catch:{ JSONException -> 0x00e0 }
            int r7 = r7.getFrom_time()     // Catch:{ JSONException -> 0x00e0 }
            r1.put(r5, r7)     // Catch:{ JSONException -> 0x00e0 }
        L_0x008c:
            java.lang.Object r5 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r5 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r5     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = r5.getTask_mode()     // Catch:{ JSONException -> 0x00e0 }
            boolean r5 = r5.equals(r6)     // Catch:{ JSONException -> 0x00e0 }
            if (r5 == 0) goto L_0x00ab
            java.lang.String r5 = "to_time"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            int r6 = r6.getTo_time()     // Catch:{ JSONException -> 0x00e0 }
            r1.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
        L_0x00ab:
            java.lang.String r5 = "is_enable"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            boolean r6 = r6.is_enable()     // Catch:{ JSONException -> 0x00e0 }
            r4.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r5 = "repeat_time"
            java.lang.Object r6 = r9.get(r3)     // Catch:{ JSONException -> 0x00e0 }
            com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean r6 = (com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationTaskBean) r6     // Catch:{ JSONException -> 0x00e0 }
            int r6 = r6.getRepeat_time()     // Catch:{ JSONException -> 0x00e0 }
            r4.put(r5, r6)     // Catch:{ JSONException -> 0x00e0 }
            r2.put(r4)     // Catch:{ JSONException -> 0x00e0 }
            int r3 = r3 + 1
            goto L_0x000d
        L_0x00d0:
            int r9 = r2.length()     // Catch:{ JSONException -> 0x00e0 }
            if (r9 <= 0) goto L_0x00e4
            java.lang.String r9 = "task_list"
            r1.put(r9, r2)     // Catch:{ JSONException -> 0x00e0 }
            java.lang.String r0 = r1.toString()     // Catch:{ JSONException -> 0x00e0 }
            goto L_0x00e4
        L_0x00e0:
            r9 = move-exception
            r9.printStackTrace()
        L_0x00e4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.smartaction.automation.repository.r.c0(java.util.List):java.lang.String");
    }

    private String d0(String str, List<OneClickActionBean> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("task_id", str);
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

    private String e0(boolean z10, List<AutomationHistoryBean> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("remove_all", z10);
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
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

    private String f0(List<AutomationTaskBean> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        int i10 = 0;
        while (i10 < list.size()) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("task_id", list.get(i10).getTask_id());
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
        jSONObject.put("task_list", jSONArray);
        return jSONObject.toString();
    }

    private String g0(String str, List<AutomationTriggerBean> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("task_id", str);
            for (int i10 = 0; i10 < list.size(); i10++) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("trigger_id", list.get(i10).getTrigger_id());
                jSONArray.put(jSONObject2);
            }
            if (jSONArray.length() > 0) {
                jSONObject.put("trigger_list", jSONArray);
            }
            return jSONObject.toString();
        } catch (JSONException e10) {
            e10.printStackTrace();
            return "";
        }
    }

    private void m0() {
        a.V(new c(this)).N0(b.d()).J0();
    }

    public List<AutomationHistoryBean> A() {
        ArrayList arrayList = new ArrayList();
        for (AutomationHistoryBean clone : this.f79332c) {
            arrayList.add(clone.clone());
        }
        return arrayList;
    }

    public LiveData<k<List<AutomationTaskBean>>> B() {
        return this.f79335f;
    }

    public z<AutomationListResult> C() {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.W0, null, AutomationListResult.class).x0(new o(this)).N1().observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new p(this)).doOnError(new q(this));
    }

    public List<AutomationTaskBean> D() {
        ArrayList arrayList = new ArrayList();
        List<AutomationTaskBean> list = this.f79331b;
        if (list != null && list.size() > 0) {
            for (AutomationTaskBean clone : this.f79331b) {
                arrayList.add(clone.clone());
            }
        }
        return arrayList;
    }

    public int E() {
        return this.f79333d;
    }

    public boolean F() {
        return false;
    }

    public a W(OneClickActionBean oneClickActionBean) {
        x(com.tplink.libtpnetwork.mesh.global.r.f56265e1);
        AutomationTaskBean automationTaskBean = null;
        int i10 = -1;
        for (AutomationTaskBean next : this.f79331b) {
            if (Objects.equals(oneClickActionBean.getTask_id(), next.getTask_id())) {
                automationTaskBean = next.clone();
                automationTaskBean.getAction_list().set(0, oneClickActionBean);
                i10 = this.f79331b.indexOf(next);
            }
        }
        if (automationTaskBean != null && i10 >= 0) {
            this.f79331b.set(i10, automationTaskBean);
        }
        a0();
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56265e1, new l().c(oneClickActionBean.toString()), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new e(this));
    }

    public a X(AutomationTaskBean automationTaskBean) {
        x(com.tplink.libtpnetwork.mesh.global.r.Y0);
        List<AutomationTaskBean> list = this.f79331b;
        if (list != null && list.size() > 0) {
            int i10 = 0;
            while (true) {
                if (i10 >= this.f79331b.size()) {
                    break;
                }
                AutomationTaskBean automationTaskBean2 = this.f79331b.get(i10);
                if (automationTaskBean != null && automationTaskBean2.getTask_id() != null && automationTaskBean2.getTask_id().equals(automationTaskBean.getTask_id())) {
                    this.f79331b.set(i10, automationTaskBean);
                    break;
                }
                i10++;
            }
        }
        a0();
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.Y0, new l().c(b0(automationTaskBean)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new a(this));
    }

    public a Y(List<AutomationTaskBean> list) {
        List<AutomationTaskBean> list2;
        x(com.tplink.libtpnetwork.mesh.global.r.f56313i1);
        if (list != null && list.size() > 0 && (list2 = this.f79331b) != null && list2.size() > 0) {
            for (int i10 = 0; i10 < this.f79331b.size(); i10++) {
                AutomationTaskBean automationTaskBean = this.f79331b.get(i10);
                if (automationTaskBean != null && automationTaskBean.getTask_id() != null) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < list.size()) {
                            AutomationTaskBean automationTaskBean2 = list.get(i11);
                            if (automationTaskBean2 != null && automationTaskBean.getTask_id().equals(automationTaskBean2.getTask_id())) {
                                this.f79331b.set(i10, automationTaskBean2);
                                break;
                            }
                            i11++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56313i1, new l().c(c0(list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new h(this));
    }

    public a Z(AutomationTriggerBean automationTriggerBean) {
        x(com.tplink.libtpnetwork.mesh.global.r.f56229b1);
        List<AutomationTaskBean> list = this.f79331b;
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < this.f79331b.size(); i10++) {
                AutomationTaskBean automationTaskBean = this.f79331b.get(i10);
                if (automationTaskBean.getTask_id() != null && automationTaskBean.getTask_id().equals(automationTriggerBean.getTask_id())) {
                    List<AutomationTriggerBean> trigger_list = this.f79331b.get(i10).getTrigger_list();
                    int i11 = 0;
                    while (true) {
                        if (i11 < trigger_list.size()) {
                            AutomationTriggerBean automationTriggerBean2 = trigger_list.get(i11);
                            if (automationTriggerBean2 != null && automationTriggerBean2.getTrigger_id() != null && automationTriggerBean2.getTrigger_id().equals(automationTriggerBean.getTrigger_id())) {
                                this.f79331b.get(i10).getTrigger_list().set(i11, automationTriggerBean);
                                break;
                            }
                            i11++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56229b1, new l().c(automationTriggerBean.toString()), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new g(this));
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return "AutomationModel";
    }

    public a h0(String str, List<OneClickActionBean> list) {
        List<OneClickActionBean> action_list;
        x(com.tplink.libtpnetwork.mesh.global.r.f56277f1);
        List<AutomationTaskBean> list2 = this.f79331b;
        if (list2 != null && list2.size() > 0) {
            for (int i10 = 0; i10 < this.f79331b.size(); i10++) {
                AutomationTaskBean automationTaskBean = this.f79331b.get(i10);
                if (!(automationTaskBean == null || automationTaskBean.getTask_id() == null || !automationTaskBean.getTask_id().equals(str) || (action_list = automationTaskBean.getAction_list()) == null || action_list.size() <= 0 || list == null || list.size() <= 0)) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        OneClickActionBean oneClickActionBean = list.get(i11);
                        int i12 = 0;
                        while (true) {
                            if (i12 >= action_list.size()) {
                                break;
                            }
                            OneClickActionBean oneClickActionBean2 = action_list.get(i12);
                            if (oneClickActionBean != null && oneClickActionBean.getAction_id() != null && oneClickActionBean.getAction_id().equals(oneClickActionBean2.getAction_id())) {
                                this.f79331b.get(i10).getAction_list().remove(i12);
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56277f1, new l().c(d0(str, list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new m(this));
    }

    public a i0(boolean z10, List<AutomationHistoryBean> list) {
        x(com.tplink.libtpnetwork.mesh.global.r.f56301h1);
        if (z10) {
            this.f79332c.clear();
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56301h1, new l().c(e0(z10, list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new n(this));
    }

    public a j0(List<AutomationTaskBean> list) {
        List<AutomationTaskBean> list2;
        x(com.tplink.libtpnetwork.mesh.global.r.Z0);
        if (list != null && list.size() > 0) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                AutomationTaskBean automationTaskBean = list.get(i10);
                if (automationTaskBean != null && automationTaskBean.getTask_id() != null && (list2 = this.f79331b) != null && list2.size() > 0) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < this.f79331b.size()) {
                            AutomationTaskBean automationTaskBean2 = this.f79331b.get(i11);
                            if (automationTaskBean2 != null && automationTaskBean2.getTask_id() != null && automationTaskBean2.getTask_id().equals(automationTaskBean.getTask_id())) {
                                this.f79331b.remove(i11);
                                break;
                            }
                            i11++;
                        } else {
                            break;
                        }
                    }
                }
            }
        }
        a0();
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.Z0, new l().c(f0(list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new b(this));
    }

    public a k0(String str, List<AutomationTriggerBean> list) {
        List<AutomationTriggerBean> trigger_list;
        x(com.tplink.libtpnetwork.mesh.global.r.f56241c1);
        List<AutomationTaskBean> list2 = this.f79331b;
        if (list2 != null && list2.size() > 0) {
            for (int i10 = 0; i10 < this.f79331b.size(); i10++) {
                AutomationTaskBean automationTaskBean = this.f79331b.get(i10);
                if (!(automationTaskBean == null || automationTaskBean.getTask_id() == null || !automationTaskBean.getTask_id().equals(str) || (trigger_list = automationTaskBean.getTrigger_list()) == null || trigger_list.size() <= 0 || list == null || list.size() <= 0)) {
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        AutomationTriggerBean automationTriggerBean = list.get(i11);
                        int i12 = 0;
                        while (true) {
                            if (i12 >= trigger_list.size()) {
                                break;
                            }
                            AutomationTriggerBean automationTriggerBean2 = trigger_list.get(i12);
                            if (automationTriggerBean != null && automationTriggerBean.getTrigger_id() != null && automationTriggerBean.getTrigger_id().equals(automationTriggerBean2.getTrigger_id())) {
                                this.f79331b.get(i10).getTrigger_list().remove(i12);
                                break;
                            }
                            i12++;
                        }
                    }
                }
            }
        }
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56241c1, new l().c(g0(str, list)), Boolean.class).t0().r0(io.reactivex.android.schedulers.a.c()).O(new d(this));
    }

    public void l0(short s10) {
        List list;
        List list2;
        switch (s10) {
            case 16515:
            case 16516:
            case 16519:
            case 16520:
            case 16522:
            case 16523:
            case 16526:
                list = (List) f79329k.get(Short.valueOf(s10));
                this.f79331b.clear();
                list2 = this.f79331b;
                break;
            case 16525:
                list = (List) f79329k.get(Short.valueOf(s10));
                this.f79332c.clear();
                list2 = this.f79332c;
                break;
            default:
                return;
        }
        list2.addAll(list);
    }

    /* access modifiers changed from: protected */
    public void preloadCacheData() {
        super.preloadCacheData();
        loadListFromDatabase(f79325g, AutomationTaskBean.class).x0(new i()).N(new j(this)).o1();
        loadListFromDatabase(f79326h, AutomationHistoryBean.class).p1(new k(this));
    }

    public z<OneClickActionBean> u(OneClickActionBean oneClickActionBean) {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56253d1, new l().c(oneClickActionBean.toString()), OneClickActionBean.class).N1().observeOn(io.reactivex.android.schedulers.a.c());
    }

    public z<AutomationTaskBean> v(AutomationTaskBean automationTaskBean) {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.X0, new l().c(automationTaskBean.toString()), AutomationTaskBean.class).x0(new l()).N1().observeOn(io.reactivex.android.schedulers.a.c());
    }

    public z<AutomationTriggerBean> w(AutomationTriggerBean automationTriggerBean) {
        return postRequestForSet(com.tplink.libtpnetwork.mesh.global.r.f56217a1, new l().c(automationTriggerBean.toString()), AutomationTriggerBean.class).N1().observeOn(io.reactivex.android.schedulers.a.c());
    }

    public void x(short s10) {
        List list;
        Collection collection;
        switch (s10) {
            case 16515:
            case 16516:
            case 16519:
            case 16520:
            case 16522:
            case 16523:
            case 16526:
                list = (List) f79329k.get(Short.valueOf(s10));
                list.clear();
                collection = this.f79331b;
                break;
            case 16525:
                list = (List) f79329k.get(Short.valueOf(s10));
                list.clear();
                collection = this.f79332c;
                break;
            default:
                return;
        }
        list.addAll(collection);
    }

    public int y() {
        return this.f79334e;
    }

    public z<AutomationHistoryResult> z() {
        return postRequestForGet(com.tplink.libtpnetwork.mesh.global.r.f56289g1, null, AutomationHistoryResult.class).N1().observeOn(io.reactivex.android.schedulers.a.c()).doOnNext(new f(this));
    }
}
