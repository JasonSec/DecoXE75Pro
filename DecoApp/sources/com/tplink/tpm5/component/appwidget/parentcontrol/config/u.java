package com.tplink.tpm5.component.appwidget.parentcontrol.config;

import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.context.NetworkManageMode;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.NetworkTrait;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.component.dashboard.view.MainActivity;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.OwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.bo.result.OwnerListResult;
import com.tplink.tpm5.component.parentalcontrol.avira.athome.repository.u0;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.HomeCareOwnerBean;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.bo.result.HomeCareOwnerListResult;
import com.tplink.tpm5.component.parentalcontrol.avira.homecare.repository.n0;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.result.OwnerListObtainResult;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import mb.d;

public class u extends com.tplink.tpm5.component.core.a {

    /* renamed from: c  reason: collision with root package name */
    private n0 f60210c;

    /* renamed from: d  reason: collision with root package name */
    private u0 f60211d;

    /* renamed from: e  reason: collision with root package name */
    private com.tplink.tpm5.component.parentalcontrol.tm.repository.u0 f60212e;

    /* renamed from: f  reason: collision with root package name */
    private final TCAccountRepository f60213f;

    /* renamed from: g  reason: collision with root package name */
    private final MeshNetworkManager f60214g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<List<a>> f60215h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final f0<Boolean> f60216i = new f0<>();

    class a extends com.google.gson.reflect.a<Map<String, NetworkTrait>> {
        a() {
        }
    }

    public u(@NonNull Application application, m0 m0Var, d dVar) {
        super(application, m0Var, dVar);
        this.f60213f = (TCAccountRepository) c.c(dVar).a(TCAccountRepository.class);
        this.f60214g = (MeshNetworkManager) c.c(dVar).a(MeshNetworkManager.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E(b bVar) throws Exception {
        this.f60216i.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        y();
        this.f60216i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        Q();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 H(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            this.f60216i.n(Boolean.FALSE);
            return z.just(Boolean.TRUE);
        }
        return this.f60214g.N2(getApplication(), q(str).u()).d1();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I(Boolean bool) throws Exception {
        y();
        this.f60216i.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(Throwable th2) throws Exception {
        this.f60216i.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(Throwable th2) throws Exception {
        this.f60215h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M(Throwable th2) throws Exception {
        this.f60215h.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(Throwable th2) throws Exception {
        this.f60215h.n(null);
    }

    private void Q() {
        o();
        u0 u0Var = this.f60211d;
        if (u0Var == null) {
            this.f60216i.n(Boolean.FALSE);
        } else {
            u0Var.M0().subscribeOn(io.reactivex.schedulers.b.d()).flatMap(new n(this)).subscribe(new o(this), new p(this));
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: U */
    public void P(OwnerListResult ownerListResult) {
        f0<List<a>> f0Var;
        ArrayList arrayList;
        if (ownerListResult == null || ownerListResult.getOwnerList() == null || ownerListResult.getOwnerList().isEmpty()) {
            f0Var = this.f60215h;
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            ArrayList<OwnerBean> arrayList2 = new ArrayList<>(ownerListResult.getOwnerList());
            Collections.sort(arrayList2);
            for (OwnerBean ownerBean : arrayList2) {
                arrayList.add(new a(ownerBean.getOwnerId(), ownerBean.getName(), jk.a.a0(getApplication().getApplicationContext(), ownerBean.getTodayOnlineTime() == null ? 0 : ownerBean.getTodayOnlineTime().intValue()), x(ownerBean.getOwnerId())));
            }
            f0Var = this.f60215h;
        }
        f0Var.n(arrayList);
    }

    /* access modifiers changed from: private */
    /* renamed from: V */
    public void N(HomeCareOwnerListResult homeCareOwnerListResult) {
        f0<List<a>> f0Var;
        ArrayList arrayList;
        if (homeCareOwnerListResult == null || homeCareOwnerListResult.getOwnerList() == null || homeCareOwnerListResult.getOwnerList().isEmpty()) {
            f0Var = this.f60215h;
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            ArrayList<HomeCareOwnerBean> arrayList2 = new ArrayList<>(homeCareOwnerListResult.getOwnerList());
            Collections.sort(arrayList2);
            for (HomeCareOwnerBean homeCareOwnerBean : arrayList2) {
                arrayList.add(new a(homeCareOwnerBean.getOwnerId(), homeCareOwnerBean.getName(), jk.a.a0(getApplication().getApplicationContext(), homeCareOwnerBean.getTodayOnlineTime() == null ? 0 : homeCareOwnerBean.getTodayOnlineTime().intValue()), x(homeCareOwnerBean.getOwnerId())));
            }
            f0Var = this.f60215h;
        }
        f0Var.n(arrayList);
    }

    /* access modifiers changed from: private */
    /* renamed from: W */
    public void L(OwnerListObtainResult ownerListObtainResult) {
        f0<List<a>> f0Var;
        ArrayList arrayList;
        if (ownerListObtainResult == null || ownerListObtainResult.getOwnerBeanList() == null || ownerListObtainResult.getOwnerBeanList().isEmpty()) {
            f0Var = this.f60215h;
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            ArrayList<com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean> arrayList2 = new ArrayList<>(ownerListObtainResult.getOwnerBeanList());
            Collections.sort(arrayList2);
            for (com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean ownerBean : arrayList2) {
                Bitmap x10 = x(ownerBean.getOwnerId());
                arrayList.add(new a(ownerBean.getOwnerId(), ownerBean.getName(), jk.a.a0(getApplication().getApplicationContext(), ownerBean.getInsightTimes()), x10));
            }
            f0Var = this.f60215h;
        }
        f0Var.n(arrayList);
    }

    private void n() {
        this.f60214g.K3(getApplication(), this.f60213f.i1(), (ba.a) null, this.f60214g.p3()).N0(io.reactivex.schedulers.b.d()).R(new i(this)).L0(new l(this), new m(this));
    }

    private void o() {
        if (this.f60211d == null || this.f60212e == null || this.f60210c == null) {
            y();
        }
    }

    private GenericNetwork q(String str) {
        String str2;
        String str3;
        List<GenericNetwork> b32 = this.f60214g.b3();
        NetworkTrait networkTrait = (NetworkTrait) ((Map) rd.b.a().o(str, new a().getType())).get(this.f60392b.d().getCloudUserName());
        GenericNetwork genericNetwork = null;
        if (networkTrait != null) {
            str3 = networkTrait.getGroupId();
            str2 = networkTrait.getMasterDeviceId();
        } else {
            str2 = null;
            str3 = null;
        }
        GenericNetwork genericNetwork2 = null;
        for (GenericNetwork next : b32) {
            if (next.U(this.f60392b.d())) {
                String w10 = next.w();
                if (Objects.equals(str3, next.H()) && Objects.equals(str2, next.w())) {
                    genericNetwork = next;
                }
                if (genericNetwork2 == null || !(w10 == null || genericNetwork2.w() == null || genericNetwork2.w().compareTo(w10) <= 0)) {
                    genericNetwork2 = next;
                }
            }
        }
        return genericNetwork == null ? genericNetwork2 : genericNetwork;
    }

    private String r(String str) {
        return B() ? this.f60210c.b0(str) : D() ? this.f60211d.i0(str) : this.f60212e.j0(str);
    }

    private g.a s(String str) {
        String u10;
        g.a aVar = new g.a();
        String r10 = r(str);
        if (r10 != null) {
            aVar.f(r10);
            if (("custom".equals(r10) || "default".equals(r10)) && (u10 = u(str)) != null) {
                aVar.h(u10);
            }
        }
        return aVar;
    }

    private String u(String str) {
        return B() ? this.f60210c.j0(str) : D() ? this.f60211d.y0(str) : this.f60212e.r0(str);
    }

    private Bitmap x(String str) {
        g.a s10 = s(str);
        return !TextUtils.isEmpty(s10.c()) ? p(f7.a.c(getApplication().getApplicationContext(), new File(s10.c()))) : s10.a() != null ? BitmapFactory.decodeResource(getApplication().getApplicationContext().getResources(), com.tplink.apps.feature.parentalcontrols.athome.utils.a.i(s10.a())) : BitmapFactory.decodeResource(getApplication().getApplicationContext().getResources(), com.tplink.apps.feature.parentalcontrols.athome.utils.a.i("default"));
    }

    public boolean A() {
        return this.f60214g.T2() != null && !NetworkManageMode.NONE.equals(this.f60214g.T2().A());
    }

    public boolean B() {
        com.tplink.apps.network.manager.context.a U2 = this.f60214g.U2();
        if (U2 instanceof com.tplink.libtpnetwork.mesh.context.c) {
            com.tplink.libtpnetwork.mesh.context.c cVar = (com.tplink.libtpnetwork.mesh.context.c) U2;
            if (cVar.e4() || cVar.d4()) {
                return true;
            }
        }
        return false;
    }

    public boolean C() {
        return this.f60214g.T2().p1();
    }

    public boolean D() {
        com.tplink.libtpnetwork.mesh.context.c T2 = this.f60214g.T2();
        return T2.q1() || T2.p1();
    }

    public void R() {
        z<OwnerListObtainResult> doOnError;
        ol.g kVar;
        o();
        if (this.f60211d == null) {
            this.f60216i.n(Boolean.FALSE);
            return;
        }
        if (B()) {
            doOnError = this.f60210c.G0().subscribeOn(io.reactivex.schedulers.b.d()).doOnError(new q(this));
            kVar = new r(this);
        } else if (D()) {
            doOnError = this.f60211d.Z0().subscribeOn(io.reactivex.schedulers.b.d()).doOnError(new s(this));
            kVar = new t(this);
        } else {
            doOnError = this.f60212e.J0().subscribeOn(io.reactivex.schedulers.b.d()).doOnError(new j(this));
            kVar = new k(this);
        }
        doOnError.subscribe((ol.g<? super OwnerListObtainResult>) kVar);
    }

    public void S(int i10, String str) {
        o();
        u0 u0Var = this.f60211d;
        if (u0Var != null) {
            u0Var.S2(i10, str);
        }
    }

    public void T(int i10, boolean z10) {
        o();
        u0 u0Var = this.f60211d;
        if (u0Var != null) {
            u0Var.V2(i10, z10);
        }
    }

    public Bitmap p(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        int min = Math.min(bitmap.getWidth(), bitmap.getHeight());
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap createBitmap = Bitmap.createBitmap(min, min, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        float f10 = ((float) min) / 2.0f;
        canvas.drawCircle(f10, f10, f10, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return createBitmap;
    }

    public LiveData<Boolean> t() {
        return this.f60216i;
    }

    public LiveData<List<a>> v() {
        return this.f60215h;
    }

    public void w() {
        if (A() || e7.c.m(getApplication(), MainActivity.class)) {
            y();
            this.f60216i.n(Boolean.TRUE);
            return;
        }
        n();
    }

    public void y() {
        com.tplink.libtpnetwork.mesh.context.c T2 = this.f60214g.T2();
        if (T2 != null) {
            this.f60211d = (u0) t.a(T2, u0.class);
            this.f60212e = (com.tplink.tpm5.component.parentalcontrol.tm.repository.u0) t.a(T2, com.tplink.tpm5.component.parentalcontrol.tm.repository.u0.class);
            this.f60210c = (n0) t.a(T2, n0.class);
        }
    }

    public boolean z() {
        return this.f60213f.M0();
    }
}
