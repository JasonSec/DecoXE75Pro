package com.tplink.tpm5.component.antivirus.avira.reposity;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.base.d;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.global.r;
import com.tplink.nbu.bean.homecare.DurationResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AllowedClientBean;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusSettingsResult;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusWhiteListBean;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.result.AntivirusWhiteListResult;
import io.reactivex.disposables.b;
import io.reactivex.q;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ol.g;
import ol.o;
import uf.c;

public class t extends d {

    /* renamed from: h  reason: collision with root package name */
    private static final int f59772h = 128;

    /* renamed from: i  reason: collision with root package name */
    private static final int f59773i = 256;

    /* renamed from: j  reason: collision with root package name */
    private static final String f59774j = "AviraAntivirusModel";

    /* renamed from: k  reason: collision with root package name */
    private static final String f59775k = "mAntivirusInfo";

    /* renamed from: l  reason: collision with root package name */
    private static final String f59776l = "DurationResult";

    /* renamed from: m  reason: collision with root package name */
    private static final String f59777m = "AntivirusDetailResult";

    /* renamed from: a  reason: collision with root package name */
    private AntivirusResult f59778a;

    /* renamed from: b  reason: collision with root package name */
    private AntivirusResult f59779b;

    /* renamed from: c  reason: collision with root package name */
    private AntivirusWhiteListResult f59780c;

    /* renamed from: d  reason: collision with root package name */
    private AntivirusWhiteListResult f59781d;

    /* renamed from: e  reason: collision with root package name */
    private vf.a f59782e;

    /* renamed from: f  reason: collision with root package name */
    private final f0<k<AntivirusResult>> f59783f = new f0<>();

    /* renamed from: g  reason: collision with root package name */
    private final f0<AntivirusWhiteListResult> f59784g = new f0<>();

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f59785a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f59785a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f59785a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f59785a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.avira.reposity.t.a.<clinit>():void");
        }
    }

    public t(c cVar) {
        super(cVar);
    }

    private void A0(AntivirusSecurityType antivirusSecurityType, List<String> list) {
        List<AllowedClientBean> z10 = z(antivirusSecurityType);
        if (z10 != null) {
            Iterator<AllowedClientBean> it2 = z10.iterator();
            while (it2.hasNext()) {
                if (list.contains(it2.next().getMac())) {
                    it2.remove();
                }
            }
            this.f59784g.n(this.f59780c);
        }
    }

    private void B0(List<AllowedClientBean> list, AntivirusSecurityType antivirusSecurityType) {
        List<AllowedClientBean> z10 = z(antivirusSecurityType);
        if (z10 != null) {
            z10.addAll(list);
            this.f59784g.n(this.f59780c);
        }
    }

    /* access modifiers changed from: private */
    public AntivirusResult S(AntivirusResult antivirusResult) {
        this.f59778a = antivirusResult;
        this.f59779b = (AntivirusResult) com.tplink.libtputility.serialize.a.a(antivirusResult);
        return this.f59778a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(List list) throws Exception {
        this.f59782e.f().addAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U() throws Exception {
        this.f59781d = (AntivirusWhiteListResult) com.tplink.libtputility.serialize.a.a(this.f59780c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V(Throwable th2) throws Exception {
        this.f59784g.n(this.f59781d);
        this.f59780c = (AntivirusWhiteListResult) com.tplink.libtputility.serialize.a.a(this.f59781d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W(List list, AntivirusSecurityType antivirusSecurityType, b bVar) throws Exception {
        B0(list, antivirusSecurityType);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ vf.a X(vf.a aVar) throws Exception {
        this.f59782e = aVar;
        return aVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y(AntivirusWhiteListResult antivirusWhiteListResult) throws Exception {
        this.f59780c = antivirusWhiteListResult;
        this.f59781d = (AntivirusWhiteListResult) com.tplink.libtputility.serialize.a.a(antivirusWhiteListResult);
        this.f59784g.n(this.f59780c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z(Throwable th2) throws Exception {
        f0<AntivirusWhiteListResult> f0Var = this.f59784g;
        AntivirusWhiteListResult antivirusWhiteListResult = this.f59780c;
        if (antivirusWhiteListResult == null) {
            antivirusWhiteListResult = new AntivirusWhiteListResult();
        }
        f0Var.n(antivirusWhiteListResult);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AntivirusSettingsResult a0(AntivirusSettingsResult antivirusSettingsResult) throws Exception {
        return antivirusSettingsResult;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b0(List list) throws Exception {
        this.f59782e.f().removeAll(list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c0(AntivirusSecurityType antivirusSecurityType, List list, b bVar) throws Exception {
        A0(antivirusSecurityType, list);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d0() throws Exception {
        this.f59781d = (AntivirusWhiteListResult) com.tplink.libtputility.serialize.a.a(this.f59780c);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e0(Throwable th2) throws Exception {
        this.f59784g.n(this.f59781d);
        this.f59780c = (AntivirusWhiteListResult) com.tplink.libtputility.serialize.a.a(this.f59781d);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntivirusResult f0() throws Exception {
        return this.f59778a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntivirusResult g0(Boolean bool) throws Exception {
        this.f59779b = (AntivirusResult) com.tplink.libtputility.serialize.a.a(this.f59778a);
        return this.f59778a;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ AntivirusResult h0(Throwable th2) throws Exception {
        return p0();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i0(boolean z10, b bVar) throws Exception {
        this.f59778a.setEnable(z10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AntivirusSettingsResult j0(AntivirusSettingsResult antivirusSettingsResult) throws Exception {
        return antivirusSettingsResult;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AntivirusSettingsResult k0(AntivirusSettingsResult antivirusSettingsResult, Boolean bool) throws Exception {
        return antivirusSettingsResult;
    }

    private AntivirusResult p0() {
        AntivirusResult antivirusResult = this.f59779b;
        if (antivirusResult != null) {
            this.f59778a = (AntivirusResult) com.tplink.libtputility.serialize.a.a(antivirusResult);
        }
        return this.f59778a;
    }

    private List<AllowedClientBean> z(AntivirusSecurityType antivirusSecurityType) {
        AntivirusWhiteListResult antivirusWhiteListResult = this.f59780c;
        if (!(antivirusWhiteListResult == null || antivirusWhiteListResult.getWhiteList() == null)) {
            int i10 = a.f59785a[antivirusSecurityType.ordinal()];
            if (i10 == 1) {
                return this.f59780c.getWhiteList().getWebProtection();
            }
            if (i10 == 2) {
                return this.f59780c.getWhiteList().getIntrusionPrevention();
            }
            if (i10 == 3) {
                return this.f59780c.getWhiteList().getIotProtection();
            }
        }
        return null;
    }

    public int A(AntivirusSecurityType antivirusSecurityType) {
        List<AllowedClientBean> z10 = z(antivirusSecurityType);
        if (z10 == null) {
            return 0;
        }
        return z10.size();
    }

    public z<Boolean> B() {
        return this.mNetworkDataStoreDAO.f();
    }

    public boolean C() {
        return this.mNetworkDataStoreDAO.g();
    }

    public z<Boolean> D() {
        return this.mNetworkDataStoreDAO.h();
    }

    public boolean E() {
        return this.mNetworkDataStoreDAO.i();
    }

    public z<Boolean> F() {
        return this.mNetworkDataStoreDAO.j();
    }

    public boolean G() {
        return this.mNetworkDataStoreDAO.k();
    }

    public z<vf.a> H() {
        return postRequestForGet(r.Y8, null, vf.a.class).x0(new c(this)).N1();
    }

    public List<String> I() {
        vf.a aVar = this.f59782e;
        return aVar == null ? new ArrayList() : aVar.f();
    }

    public z<AntivirusWhiteListResult> J() {
        return postRequestForGet(r.f56272e8, null, AntivirusWhiteListResult.class).V(new q(this)).S(new r(this)).N1();
    }

    public int K() {
        return 128;
    }

    public int L() {
        AntivirusWhiteListResult antivirusWhiteListResult = this.f59780c;
        if (antivirusWhiteListResult == null) {
            return 128;
        }
        return antivirusWhiteListResult.getIntrusionPreventionMaxCount();
    }

    public int M() {
        AntivirusWhiteListResult antivirusWhiteListResult = this.f59780c;
        if (antivirusWhiteListResult == null) {
            return 128;
        }
        return antivirusWhiteListResult.getIotProtectionMaxCount();
    }

    public z<AntivirusResult> N() {
        return postRequestForGet(r.f56350l3, null, AntivirusResult.class, new g(this), (g<Throwable>) null, f59775k, this.f59783f).N1();
    }

    public z<AntivirusSettingsResult> O() {
        return postRequestForGet(r.f56416r3, null, AntivirusSettingsResult.class, new h(), (g<Throwable>) null, (String) null, (f0) null).N1();
    }

    public int P() {
        AntivirusWhiteListResult antivirusWhiteListResult = this.f59780c;
        if (antivirusWhiteListResult == null) {
            return 128;
        }
        return antivirusWhiteListResult.getWebProtectionMaxCount();
    }

    public int Q() {
        vf.a aVar = this.f59782e;
        if (aVar == null) {
            return 256;
        }
        return aVar.e();
    }

    public LiveData<AntivirusWhiteListResult> R() {
        return this.f59784g;
    }

    /* access modifiers changed from: protected */
    public String getModuleTag() {
        return f59774j;
    }

    public q<AntivirusDetail> l0() {
        return loadFromDatabase(f59777m, AntivirusDetail.class);
    }

    public q<DurationResult> m0() {
        return loadFromDatabase(f59776l, DurationResult.class);
    }

    public io.reactivex.a n0(List<String> list) {
        return postRequestForSet(r.f56225a9, new uf.a(new ArrayList(list)), Boolean.class).t0().M(new b(this, list));
    }

    public io.reactivex.a o0(AntivirusSecurityType antivirusSecurityType, List<String> list) {
        c.a aVar = new c.a();
        int i10 = a.f59785a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            aVar.f(list);
        } else if (i10 == 2) {
            aVar.d(list);
        } else if (i10 == 3) {
            aVar.e(list);
        }
        return postRequestForSet(r.f56296g8, new uf.c(aVar), Boolean.class).U(new n(this, antivirusSecurityType, list)).Q(new o(this)).S(new p(this)).t0();
    }

    public void q0(AntivirusDetail antivirusDetail) {
        saveToDatabase(f59777m, antivirusDetail);
    }

    public void r0(DurationResult durationResult) {
        saveToDatabase(f59776l, durationResult);
    }

    public void s0() {
        this.mNetworkDataStoreDAO.r0();
    }

    public void t0() {
        this.mNetworkDataStoreDAO.s0();
    }

    public void u0() {
        this.mNetworkDataStoreDAO.t0();
    }

    public void v0() {
        this.mNetworkDataStoreDAO.u0();
    }

    public void w0() {
        this.mNetworkDataStoreDAO.w0();
    }

    public io.reactivex.a x(List<String> list) {
        return postRequestForSet(r.Z8, new uf.a(new ArrayList(list)), Boolean.class).t0().M(new s(this, list));
    }

    public void x0() {
        this.mNetworkDataStoreDAO.x0();
    }

    public io.reactivex.a y(AntivirusSecurityType antivirusSecurityType, List<AllowedClientBean> list) {
        AntivirusWhiteListBean antivirusWhiteListBean = new AntivirusWhiteListBean();
        int i10 = a.f59785a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            antivirusWhiteListBean.setWebProtection(list);
        } else if (i10 == 2) {
            antivirusWhiteListBean.setIntrusionPrevention(list);
        } else if (i10 == 3) {
            antivirusWhiteListBean.setIotProtection(list);
        }
        return postRequestForSet(r.f56284f8, new uf.b(antivirusWhiteListBean), Boolean.class).U(new d(this, list, antivirusSecurityType)).Q(new e(this)).S(new f(this)).t0();
    }

    public z<Boolean> y0(boolean z10) {
        return postRequestForSet(r.f56361m3, this.f59778a, Boolean.class, AntivirusResult.class, Boolean.TRUE, new a(this), new k(this), new l(this), f59775k, this.f59783f).N1().doOnSubscribe(new m(this, z10));
    }

    public z<Boolean> z0(boolean z10, boolean z11, boolean z12) {
        AntivirusSettingsResult antivirusSettingsResult = new AntivirusSettingsResult(z10, z11, z12);
        return postRequestForSet(r.f56427s3, antivirusSettingsResult, Boolean.class, AntivirusSettingsResult.class, Boolean.TRUE, new i(antivirusSettingsResult), new j(antivirusSettingsResult), (o) null, (String) null, (f0) null).N1();
    }
}
