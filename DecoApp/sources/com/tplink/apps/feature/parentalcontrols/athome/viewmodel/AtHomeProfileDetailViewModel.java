package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import androidx.lifecycle.m0;
import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppAllow;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiFilterCategory;
import com.tplink.apps.data.parentalcontrols.athome.model.d;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.data.parentalcontrols.athome.model.i;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import com.tplink.apps.feature.parentalcontrols.athome.bean.CategoryAndAppBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.bean.a;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.g;
import io.reactivex.z;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import javax.inject.Inject;

@HiltViewModel
public class AtHomeProfileDetailViewModel extends u {
    private final f0<a> A = new f0<>();
    private final f0<Boolean> B = new f0<>();
    private final SingleLiveEvent<Integer> C = new SingleLiveEvent<>();
    private d D = null;
    private i E = null;
    private boolean F = false;
    private final g0<List<ProfileAppMetadata>> G = new g0(this);
    private final g0<List<ProfileAppMetadata>> H = new p0(this);

    /* renamed from: r  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37279r = new SingleLiveEvent2<>();

    /* renamed from: s  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f37280s = new SingleLiveEvent2<>();

    /* renamed from: t  reason: collision with root package name */
    protected final SingleLiveEvent2<Boolean> f37281t = new SingleLiveEvent2<>();

    /* renamed from: u  reason: collision with root package name */
    protected final SingleLiveEvent2<Boolean> f37282u = new SingleLiveEvent2<>();

    /* renamed from: v  reason: collision with root package name */
    protected final Map<String, CategoryAndAppBean> f37283v = new LinkedHashMap();

    /* renamed from: w  reason: collision with root package name */
    protected final List<ProfileAppMetadata> f37284w = new ArrayList();

    /* renamed from: x  reason: collision with root package name */
    private final Map<String, CategoryAndAppBean> f37285x = new TreeMap();

    /* renamed from: y  reason: collision with root package name */
    private final f0<Map<String, CategoryAndAppBean>> f37286y = new d0();

    /* renamed from: z  reason: collision with root package name */
    private final f0<Map<String, CategoryAndAppBean>> f37287z = new d0();

    @Inject
    public AtHomeProfileDetailViewModel(@NonNull m0 m0Var, com.tplink.apps.data.parentalcontrols.athome.repository.g0 g0Var, q4.d dVar) {
        super(m0Var, g0Var, dVar);
        L2();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A3(String str, Throwable th2) throws Exception {
        this.f37282u.n(Boolean.FALSE);
        n1(c0(str), false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void B3(Context context, Uri uri, File file) throws Exception {
        FileOutputStream fileOutputStream;
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        try {
            fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            if (openInputStream != null) {
                while (true) {
                    int read = openInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                }
            }
            fileOutputStream.flush();
            fileOutputStream.close();
            if (openInputStream != null) {
                openInputStream.close();
                return;
            }
            return;
        } catch (Throwable th2) {
            if (openInputStream != null) {
                try {
                    openInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C3() throws Exception {
        this.C.n(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(Throwable th2) throws Exception {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if ((th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException)) {
            singleLiveEvent = this.C;
            i10 = 2;
        } else {
            singleLiveEvent = this.C;
            i10 = 1;
        }
        singleLiveEvent.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public void S3(List<ProfileAppMetadata> list) {
        if (list != null) {
            this.f37285x.clear();
            Collections.sort(list);
            for (ProfileAppMetadata next : list) {
                CategoryAndAppBean categoryAndAppBean = this.f37285x.get(next.getCategoryId());
                if (categoryAndAppBean == null) {
                    categoryAndAppBean = new CategoryAndAppBean(next.getCategoryId(), next.getCategoryName());
                }
                if (categoryAndAppBean.getAppList() == null) {
                    categoryAndAppBean.setAppList(new ArrayList());
                }
                if (categoryAndAppBean.getAppIdList() == null) {
                    categoryAndAppBean.setAppIdList(new ArrayList());
                }
                categoryAndAppBean.getAppList().add(next);
                categoryAndAppBean.getAppIdList().add(next.getAppId());
                this.f37285x.put(categoryAndAppBean.getCategoryId(), categoryAndAppBean);
            }
            this.f37286y.n(this.f37285x);
        }
    }

    /* access modifiers changed from: private */
    public void V3(List<ProfileAppMetadata> list) {
        if (list != null) {
            this.f37284w.clear();
            this.f37284w.addAll(list);
            Collections.sort(this.f37284w);
            this.f37283v.clear();
            for (ProfileAppMetadata next : list) {
                if (!S2(next.getCategoryId())) {
                    CategoryAndAppBean categoryAndAppBean = this.f37283v.get(next.getCategoryId());
                    if (categoryAndAppBean == null) {
                        categoryAndAppBean = new CategoryAndAppBean(next.getCategoryId(), next.getCategoryName());
                    }
                    if (categoryAndAppBean.getAppList() == null) {
                        categoryAndAppBean.setAppList(new ArrayList());
                    }
                    if (categoryAndAppBean.getAppIdList() == null) {
                        categoryAndAppBean.setAppIdList(new ArrayList());
                    }
                    categoryAndAppBean.getAppList().add(next);
                    categoryAndAppBean.getAppIdList().add(next.getAppId());
                    this.f37283v.put(categoryAndAppBean.getCategoryId(), categoryAndAppBean);
                }
            }
            this.f37287z.n(this.f37283v);
        }
    }

    private void Y3(String str, e eVar, boolean z10) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        aVar.W0(str);
        aVar.Q0(eVar);
        n1(aVar, z10);
    }

    private io.reactivex.a Z3(Context context, String str, String str2, String str3) {
        byte[] bArr;
        if (!TextUtils.isEmpty(str3) && "custom".equals(str2)) {
            File file = new File(str3);
            if (file.exists() && file.isFile()) {
                bArr = com.tplink.apps.feature.parentalcontrols.athome.utils.d.f(file, context, this.f37438c.W0());
                return this.f37438c.T0(str, str2, bArr).M(new q0(this)).O(new r0(this));
            }
        }
        bArr = null;
        return this.f37438c.T0(str, str2, bArr).M(new q0(this)).O(new r0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f3(String str, e eVar) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        Y3(str, eVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g3(String str, e eVar, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        this.F = this.f37438c.L0(th2);
        Y3(str, eVar, false);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ String h3(Throwable th2) throws Exception {
        return "";
    }

    /* access modifiers changed from: private */
    public /* synthetic */ g i3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, ProfileBasicInfoBean profileBasicInfoBean, Context context, String str, String str2) throws Exception {
        if (str2.isEmpty()) {
            this.f37441f.n(null);
            j1(aVar, profileBasicInfoBean, false);
            return io.reactivex.a.q0();
        }
        i1(str2, profileBasicInfoBean);
        this.f37441f.n(str2);
        j1(aVar, profileBasicInfoBean, true);
        return Z3(context, str2, profileBasicInfoBean.getAvatarType(), str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j3(String str) throws Exception {
        this.f37281t.n(Boolean.TRUE);
        n1(c0(str), true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k3(String str, Throwable th2) throws Exception {
        this.f37281t.n(Boolean.FALSE);
        n1(c0(str), false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l3(String str, e eVar) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        Y3(str, eVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m3(String str, e eVar, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        Y3(str, eVar, false);
    }

    private List<ParentControlClientModel> n2(List<ClientSampleModel> list) {
        ArrayList arrayList = new ArrayList();
        List<com.tplink.apps.data.parentalcontrols.athome.model.a> J = this.f37438c.J();
        HashMap hashMap = new HashMap();
        for (com.tplink.apps.data.parentalcontrols.athome.model.a next : J) {
            List<String> P = next.P();
            if (P != null && !P.isEmpty()) {
                for (String put : P) {
                    hashMap.put(put, next);
                }
            }
        }
        for (ClientSampleModel next2 : list) {
            ParentControlClientModel parentControlClientModel = new ParentControlClientModel(next2);
            com.tplink.apps.data.parentalcontrols.athome.model.a aVar = (com.tplink.apps.data.parentalcontrols.athome.model.a) hashMap.get(next2.T());
            if (aVar != null) {
                parentControlClientModel.setOwnerId(aVar.g0());
                parentControlClientModel.setProfileName(aVar.getName());
            }
            arrayList.add(parentControlClientModel);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void n3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        this.A.n(new a("", true, true));
        n1(aVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void o3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        this.A.n(new a("", true, false));
        n1(aVar, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, Throwable th2) throws Exception {
        n1(aVar, false);
        this.C.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) throws Exception {
        n1(aVar, true);
        this.C.n(3);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void r3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, Throwable th2) throws Exception {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if ((th2 instanceof ProtocolException) || (th2 instanceof UnknownHostException) || (th2 instanceof SocketException) || (th2 instanceof SocketTimeoutException)) {
            singleLiveEvent = this.C;
            i10 = 2;
        } else {
            singleLiveEvent = this.C;
            i10 = 1;
        }
        singleLiveEvent.n(Integer.valueOf(i10));
        n1(aVar, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) throws Exception {
        this.C.n(3);
        n1(aVar, true);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void t3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, Throwable th2) throws Exception {
        this.C.n(0);
        n1(aVar, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u3(Throwable th2) throws Exception {
        this.f37281t.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v3(b bVar) throws Exception {
        this.f37281t.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w3() throws Exception {
        this.f37281t.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x3(String str, List list) throws Exception {
        this.f37442g.n(Boolean.TRUE);
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        aVar.W0(str);
        m1(aVar, list, true);
    }

    private ParentControlClientModel y2(List<String> list, List<ParentControlClientModel> list2, List<ParentControlClientModel> list3) {
        List list4;
        HashMap hashMap = new HashMap();
        for (ParentControlClientModel next : list2) {
            List list5 = (List) hashMap.get(next.getName());
            if (list5 == null) {
                list5 = new ArrayList();
            }
            list5.add(next);
            hashMap.put(next.getName(), list5);
        }
        HashMap hashMap2 = new HashMap();
        for (ParentControlClientModel next2 : list3) {
            hashMap2.put(next2.getMac(), next2);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            ParentControlClientModel parentControlClientModel = (ParentControlClientModel) hashMap2.get(list.get(size));
            if (parentControlClientModel != null && (list4 = (List) hashMap.get(parentControlClientModel.getName())) != null && !list4.isEmpty()) {
                return parentControlClientModel;
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y3(String str, List list, Throwable th2) throws Exception {
        this.f37442g.n(Boolean.FALSE);
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a();
        aVar.W0(str);
        m1(aVar, list, false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void z3(String str) throws Exception {
        this.f37282u.n(Boolean.TRUE);
        n1(c0(str), true);
    }

    public List<ParentControlClientModel> A2(String str, List<ParentControlClientModel> list) {
        ArrayList arrayList = new ArrayList();
        ParentControlClientModel parentControlClientModel = null;
        for (ParentControlClientModel next : list) {
            if (next.getMac().equals(str)) {
                parentControlClientModel = next;
            } else {
                arrayList.add(next);
            }
        }
        if (parentControlClientModel != null) {
            arrayList.add(0, parentControlClientModel);
        }
        return arrayList;
    }

    public List<ClientSampleModel> B2(List<String> list) {
        List<ClientSampleModel> k10 = this.f37439d.k(list);
        Collections.sort(k10, com.tplink.apps.data.client.model.e.k());
        return k10;
    }

    public LiveData<Integer> C2() {
        return this.C;
    }

    public List<ClientSampleModel> D2(List<String> list) {
        List<ClientSampleModel> k10 = this.f37439d.k(list);
        Collections.sort(k10, com.tplink.apps.data.client.model.e.k());
        return k10;
    }

    public LiveData<Boolean> E2() {
        return this.f37279r;
    }

    public void E3(String str, List<ProfileDpiAppLimitRule> list, boolean z10) {
        e eVar = new e();
        eVar.i(list);
        eVar.h(Boolean.valueOf(z10));
        this.f37438c.S0(str, eVar).L0(new n0(this, str, eVar), new o0(this, str, eVar));
    }

    public String F2() {
        return this.f37438c.G();
    }

    public void F3(String str, ProfileDpiAppAllow profileDpiAppAllow) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(str);
        aVar.P0(profileDpiAppAllow);
        n(aVar);
    }

    public LiveData<Boolean> G2() {
        return this.f37280s;
    }

    public void G3(String str, ProfileDpiFilterCategory profileDpiFilterCategory) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(str);
        aVar.R0(profileDpiFilterCategory);
        this.f37438c.P0(aVar).L0(new w0(this, aVar), new w(this, aVar));
    }

    public LiveData<Boolean> H2() {
        return this.f37282u;
    }

    public void H3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        n(aVar);
    }

    public List<String> I2(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        return aVar == null ? Collections.emptyList() : this.f37438c.v0(aVar);
    }

    public void I3(String str, String str2, int i10, String str3, String str4, Context context) {
        byte[] bArr;
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(str, str2, Integer.valueOf(i10));
        if (!TextUtils.isEmpty(str4) && "custom".equals(str3)) {
            File file = new File(str4);
            if (file.exists() && file.isFile()) {
                bArr = com.tplink.apps.feature.parentalcontrols.athome.utils.d.f(file, context, this.f37438c.W0());
                this.f37438c.P0(aVar).O(new a0(this, aVar)).l(this.f37438c.T0(str, str3, bArr).M(new b0(this, aVar)).O(new c0(this, aVar))).N0(io.reactivex.schedulers.b.d()).J0();
            }
        }
        bArr = null;
        this.f37438c.P0(aVar).O(new a0(this, aVar)).l(this.f37438c.T0(str, str3, bArr).M(new b0(this, aVar)).O(new c0(this, aVar))).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public ParentControlClientModel J2(List<String> list, List<ParentControlClientModel> list2, ParentControlClientModel parentControlClientModel, List<ParentControlClientModel> list3) {
        ParentControlClientModel parentControlClientModel2;
        Iterator<ParentControlClientModel> it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                parentControlClientModel2 = null;
                break;
            }
            parentControlClientModel2 = it2.next();
            if (Objects.equals(parentControlClientModel2.getName(), parentControlClientModel.getName())) {
                break;
            }
        }
        if (parentControlClientModel2 == null) {
            parentControlClientModel2 = y2(list, list2, list3);
        }
        return parentControlClientModel2 == null ? list2.get(0) : parentControlClientModel2;
    }

    public void J3(String str, String str2, int i10) {
        com.tplink.apps.data.parentalcontrols.athome.model.a aVar = new com.tplink.apps.data.parentalcontrols.athome.model.a(str, str2, Integer.valueOf(i10));
        this.f37438c.P0(aVar).L0(new s0(this, aVar), new t0(this, aVar));
    }

    public List<ParentControlClientModel> K2(List<String> list) {
        List<ClientSampleModel> k10 = this.f37439d.k(list);
        Collections.sort(k10, com.tplink.apps.data.client.model.e.k());
        return n2(k10);
    }

    public void K3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        this.f37438c.P0(aVar).R(new i0(this)).L0(new j0(this), new k0(this));
    }

    /* access modifiers changed from: protected */
    public void L2() {
        if (w0()) {
            this.f37438c.X().k(this.G);
        }
        if (z0()) {
            this.f37438c.e().k(this.H);
        }
    }

    public void L3(String str, List<Integer> list) {
        this.f37438c.U(str, list).L0(new f0(this, str, list), new h0(this, str, list));
    }

    public boolean M2(String str) {
        ProfileAppMetadata i22 = i2(str);
        return i22 != null && S2(i22.getCategoryId());
    }

    public void M3(String str, String str2) {
        this.f37438c.m0(str, new ArrayList(Collections.singletonList(str2))).L0(new y(this, str), new z(this, str));
    }

    public boolean N2() {
        return this.F;
    }

    public void N3() {
        this.f37439d.p();
    }

    public boolean O2(ProfileBasicInfoBean profileBasicInfoBean, ProfileBasicInfoBean profileBasicInfoBean2) {
        if (profileBasicInfoBean.getProfileName() != null && profileBasicInfoBean2.getProfileName() != null && !profileBasicInfoBean.getProfileName().equals(profileBasicInfoBean2.getProfileName())) {
            return true;
        }
        if (profileBasicInfoBean.getAgeWheelPosition() == null || profileBasicInfoBean2.getAgeWheelPosition() == null || profileBasicInfoBean.getAgeWheelPosition().equals(profileBasicInfoBean2.getAgeWheelPosition())) {
            return (profileBasicInfoBean.getAvatarType() == null || profileBasicInfoBean2.getAvatarType() == null || profileBasicInfoBean.getAvatarType().equals(profileBasicInfoBean2.getAvatarType())) ? false : true;
        }
        return true;
    }

    public void O3() {
        this.f37439d.n();
    }

    public boolean P2(String str) {
        com.tplink.apps.data.parentalcontrols.athome.repository.g0 g0Var = this.f37438c;
        if (str == null) {
            str = "";
        }
        return g0Var.r1(str);
    }

    public void P3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        if (aVar != null) {
            this.f37438c.w0(aVar);
        }
    }

    public void Q1(String str, List<ProfileDpiAppLimitRule> list) {
        e eVar = new e();
        eVar.h(Boolean.TRUE);
        eVar.i(list);
        this.f37438c.K0(str, eVar).L0(new u0(this, str, eVar), new v0(this, str, eVar));
    }

    public boolean Q2() {
        return this.f37438c.z0();
    }

    public void Q3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        n(aVar);
    }

    public void R1(com.tplink.apps.data.parentalcontrols.athome.model.a aVar, ProfileBasicInfoBean profileBasicInfoBean, String str, Context context) {
        this.f37438c.O0(aVar).onErrorReturn(new d0()).flatMapCompletable(new e0(this, aVar, profileBasicInfoBean, context, str)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public boolean R2() {
        return this.f37438c.p();
    }

    public void R3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        n(aVar);
    }

    public void S1(String str, String str2) {
        this.f37438c.d0(str, new ArrayList(Collections.singletonList(str2))).L0(new l0(this, str), new m0(this, str));
    }

    public boolean S2(String str) {
        return Objects.equals(String.valueOf(0), str) || Objects.equals(String.valueOf(1), str);
    }

    public void T1() {
        if (D0()) {
            z<Boolean> subscribeOn = this.f37438c.k1().subscribeOn(io.reactivex.schedulers.b.d());
            f0<Boolean> f0Var = this.B;
            Objects.requireNonNull(f0Var);
            subscribeOn.subscribe((ol.g<? super Boolean>) new com.tplink.apps.feature.ecomode.general.viewmodel.d(f0Var));
        }
    }

    public boolean T2() {
        if (E0()) {
            return true;
        }
        return m();
    }

    public void T3(Context context, Uri uri, File file) {
        io.reactivex.a.V(new v(context, uri, file)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void U1() {
        this.D = null;
        this.E = null;
    }

    public boolean U2() {
        return this.f37438c.X0();
    }

    public void U3(String str, List<String> list, List<String> list2) {
        this.f37439d.q(str, list, list2).J0();
    }

    public void V1() {
        this.B.n(Boolean.FALSE);
        this.f37438c.b0();
    }

    public boolean V2() {
        return this.f37438c.F1();
    }

    public List<CategoryAndAppBean> W1(ProfileDpiAppAllow profileDpiAppAllow) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = new ArrayList(this.f37283v.values()).iterator();
        while (it2.hasNext()) {
            CategoryAndAppBean categoryAndAppBean = (CategoryAndAppBean) it2.next();
            if (categoryAndAppBean.isCategorySelect(profileDpiAppAllow)) {
                arrayList.add(categoryAndAppBean);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public boolean W2() {
        return this.f37438c.y();
    }

    public void W3(d dVar) {
        this.D = dVar;
    }

    public List<ProfileAppMetadata> X1(ProfileDpiAppAllow profileDpiAppAllow, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = new ArrayList(this.f37284w).iterator();
        while (it2.hasNext()) {
            ProfileAppMetadata profileAppMetadata = (ProfileAppMetadata) it2.next();
            if (!M2(profileAppMetadata.getAppId()) && (str == null || profileAppMetadata.getLocalizeAppName() == null || profileAppMetadata.getLocalizeAppName().toLowerCase().contains(str.toLowerCase()) || profileAppMetadata.getCategoryName() == null || profileAppMetadata.getCategoryName().toLowerCase().contains(str.toLowerCase()))) {
                if (profileAppMetadata.isAppSelect(profileDpiAppAllow)) {
                    arrayList.add(profileAppMetadata);
                } else {
                    arrayList2.add(profileAppMetadata);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public boolean X2(String str) {
        com.tplink.apps.data.parentalcontrols.athome.repository.g0 g0Var = this.f37438c;
        if (str == null) {
            str = "";
        }
        return g0Var.F(str);
    }

    public void X3(i iVar) {
        this.E = iVar;
    }

    public List<ProfileAppMetadata> Y1(ProfileDpiAppLimitRule profileDpiAppLimitRule, String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = new ArrayList(this.f37284w).iterator();
        while (it2.hasNext()) {
            ProfileAppMetadata profileAppMetadata = (ProfileAppMetadata) it2.next();
            if (!M2(profileAppMetadata.getAppId()) && (str == null || profileAppMetadata.getLocalizeAppName() == null || profileAppMetadata.getLocalizeAppName().toLowerCase().contains(str.toLowerCase()) || profileAppMetadata.getCategoryName() == null || profileAppMetadata.getCategoryName().toLowerCase().contains(str.toLowerCase()))) {
                if (profileAppMetadata.isAppSelect(profileDpiAppLimitRule)) {
                    arrayList.add(profileAppMetadata);
                } else {
                    arrayList2.add(profileAppMetadata);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public boolean Y2() {
        return this.f37438c.L();
    }

    public List<ParentControlClientModel> Z1(List<String> list) {
        List<ClientSampleModel> c10 = this.f37439d.c(list);
        Collections.sort(c10, com.tplink.apps.data.client.model.e.k());
        return n2(c10);
    }

    public boolean Z2() {
        return this.f37438c.A1();
    }

    public List<ParentControlClientModel> a2(List<ParentControlClientModel> list, ParentControlClientModel parentControlClientModel, String str) {
        if (parentControlClientModel.isNameDefault() || str.equalsIgnoreCase(parentControlClientModel.getName())) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (ParentControlClientModel next : list) {
            if (Objects.equals(parentControlClientModel.getName(), next.getName())) {
                arrayList.add(next);
            }
        }
        return arrayList.size() <= 1 ? new ArrayList() : arrayList;
    }

    public boolean a3(com.tplink.apps.data.parentalcontrols.athome.model.a aVar) {
        if (aVar == null) {
            return false;
        }
        return this.f37438c.D(aVar);
    }

    public void a4(String str, String str2, String str3, Context context) {
        Z3(context, str, str2, str3).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public List<ParentControlClientModel> b2(List<String> list, List<ParentControlClientModel> list2, String str) {
        ArrayList arrayList = new ArrayList();
        for (ParentControlClientModel next : list2) {
            if (!next.isNameDefault() && !str.equalsIgnoreCase(next.getName()) && list.contains(next.getMac()) && !arrayList.contains(next.getName())) {
                arrayList.add(next.getName());
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (ParentControlClientModel next2 : list2) {
            if (arrayList.contains(next2.getName()) && !list.contains(next2.getMac())) {
                arrayList2.add(next2);
            }
        }
        return arrayList2;
    }

    public boolean b3() {
        return this.f37438c.x0();
    }

    public LiveData<Boolean> c2() {
        return this.f37281t;
    }

    public boolean c3(String str) {
        com.tplink.apps.data.parentalcontrols.athome.repository.g0 g0Var = this.f37438c;
        if (str == null) {
            str = "";
        }
        return g0Var.N(str);
    }

    public List<ParentControlClientModel> d2() {
        return n2(e2());
    }

    public boolean d3() {
        return this.f37438c.B0();
    }

    public List<ClientSampleModel> e2() {
        List<ClientSampleModel> b10 = this.f37439d.b();
        Collections.sort(b10, com.tplink.apps.data.client.model.e.k());
        return b10;
    }

    public boolean e3() {
        return this.f37438c.j0();
    }

    public LiveData<Map<String, CategoryAndAppBean>> f2() {
        return this.f37286y;
    }

    public int g2(com.tplink.apps.data.parentalcontrols.athome.model.b bVar) {
        int i10 = 0;
        if (bVar == null) {
            return 0;
        }
        if (bVar.f() != null) {
            for (String str : bVar.f()) {
                CategoryAndAppBean categoryAndAppBean = this.f37285x.get(str);
                if (categoryAndAppBean != null) {
                    i10 += categoryAndAppBean.getAppList().size();
                }
            }
        }
        return bVar.e() != null ? i10 + bVar.e().size() : i10;
    }

    public String h2(String str) {
        ProfileAppMetadata i22 = i2(str);
        if (i22 != null) {
            return i22.getAppIcon();
        }
        return null;
    }

    public ProfileAppMetadata i2(String str) {
        for (ProfileAppMetadata next : this.f37284w) {
            if (Objects.equals(next.getAppId(), str)) {
                return next;
            }
        }
        return null;
    }

    public String j2(String str) {
        ProfileAppMetadata i22 = i2(str);
        if (i22 != null) {
            return i22.getLocalizeAppName();
        }
        return null;
    }

    public CategoryAndAppBean k2(String str) {
        return this.f37285x.get(str);
    }

    public String l2(String str) {
        ProfileAppMetadata i22 = i2(str);
        return i22 != null ? i22.getCategoryId() : "";
    }

    public String m2(String str) {
        ProfileAppMetadata i22 = i2(str);
        return i22 != null ? i22.getCategoryName() : "";
    }

    public int o2(ProfileDpiAppAllow profileDpiAppAllow) {
        int i10 = 0;
        if (profileDpiAppAllow == null) {
            return 0;
        }
        if (profileDpiAppAllow.getCategoryList() == null) {
            profileDpiAppAllow.setCategoryList(new ArrayList());
        }
        if (profileDpiAppAllow.getAppList() == null) {
            profileDpiAppAllow.setAppList(new ArrayList());
        }
        for (String str : profileDpiAppAllow.getCategoryList()) {
            CategoryAndAppBean categoryAndAppBean = this.f37283v.get(str);
            if (categoryAndAppBean != null) {
                i10 += categoryAndAppBean.getAppList().size();
            }
        }
        return i10 + profileDpiAppAllow.getAppList().size();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        if (w0()) {
            this.f37438c.X().o(this.G);
        }
        if (z0()) {
            this.f37438c.e().o(this.H);
        }
    }

    public LiveData<Map<String, CategoryAndAppBean>> p2() {
        return this.f37287z;
    }

    public void q() {
    }

    public int q2(ProfileDpiFilterCategory profileDpiFilterCategory) {
        int i10 = 0;
        if (profileDpiFilterCategory == null) {
            return 0;
        }
        if (profileDpiFilterCategory.getCategoryList() == null) {
            profileDpiFilterCategory.setCategoryList(new ArrayList());
        }
        for (String str : profileDpiFilterCategory.getCategoryList()) {
            CategoryAndAppBean categoryAndAppBean = this.f37283v.get(str);
            if (categoryAndAppBean != null) {
                i10 += categoryAndAppBean.getAppList().size();
            }
        }
        return profileDpiFilterCategory.getAppList() != null ? i10 + profileDpiFilterCategory.getAppList().size() : i10;
    }

    public Map<String, CategoryAndAppBean> r2() {
        return this.f37283v;
    }

    public CategoryAndAppBean s2(String str) {
        return this.f37283v.get(str);
    }

    public d t2() {
        return this.D;
    }

    public i u2() {
        return this.E;
    }

    public f0<Boolean> v2() {
        return this.B;
    }

    public void w2() {
        z<Boolean> s10 = this.f37439d.s();
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f37280s;
        Objects.requireNonNull(singleLiveEvent2);
        s10.subscribe((ol.g<? super Boolean>) new x(singleLiveEvent2));
    }

    public void x2() {
        z<Boolean> a10 = this.f37439d.a();
        SingleLiveEvent2<Boolean> singleLiveEvent2 = this.f37279r;
        Objects.requireNonNull(singleLiveEvent2);
        a10.subscribe((ol.g<? super Boolean>) new x(singleLiveEvent2));
    }

    public LiveData<a> z2() {
        return this.A;
    }
}
