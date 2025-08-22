package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusDetail;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.d;
import com.tplink.apps.data.security.homeshield.model.e;
import com.tplink.apps.data.security.homeshield.model.k;
import com.tplink.apps.data.security.homeshield.model.l;
import com.tplink.apps.data.security.homeshield.repository.l0;
import com.tplink.apps.data.security.homeshield.repository.m0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent2;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.disposables.b;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;

@HiltViewModel
public class AntivirusSecurityViewModel extends BaseSavedStateViewModel {

    /* renamed from: q  reason: collision with root package name */
    private static final long f39513q = 604800000;

    /* renamed from: r  reason: collision with root package name */
    private static final long f39514r = 2592000000L;

    /* renamed from: s  reason: collision with root package name */
    private static final long f39515s = 31536000000L;

    /* renamed from: t  reason: collision with root package name */
    private static final Comparator<d> f39516t = new e1();

    /* renamed from: u  reason: collision with root package name */
    private static final Comparator<k> f39517u = new f1();

    /* renamed from: c  reason: collision with root package name */
    private final l0 f39518c;

    /* renamed from: d  reason: collision with root package name */
    private final m0 f39519d;

    /* renamed from: e  reason: collision with root package name */
    private final q4.a f39520e;

    /* renamed from: f  reason: collision with root package name */
    private final d0<List<n8.a>> f39521f;

    /* renamed from: g  reason: collision with root package name */
    private final d0<List<n8.a>> f39522g;

    /* renamed from: h  reason: collision with root package name */
    private final d0<List<n8.a>> f39523h;

    /* renamed from: i  reason: collision with root package name */
    private final d0<AntivirusDetail> f39524i;

    /* renamed from: j  reason: collision with root package name */
    private final d0<Boolean> f39525j = new d0<>();

    /* renamed from: k  reason: collision with root package name */
    private final d0<Boolean> f39526k = new d0<>();

    /* renamed from: l  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f39527l = new SingleLiveEvent2<>(Boolean.TRUE);

    /* renamed from: m  reason: collision with root package name */
    private l f39528m;

    /* renamed from: n  reason: collision with root package name */
    private e f39529n;

    /* renamed from: o  reason: collision with root package name */
    private AntivirusSecurityType f39530o;

    /* renamed from: p  reason: collision with root package name */
    private final io.reactivex.disposables.a f39531p = new io.reactivex.disposables.a();

    public enum SecurityDate {
        WEEK,
        MONTH,
        YEAR
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39532a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f39533b;

        /* JADX WARNING: Can't wrap try/catch for region: R(15:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|20) */
        /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0039 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0043 */
        static {
            /*
                com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate[] r0 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39533b = r0
                r1 = 1
                com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate r2 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate.WEEK     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f39533b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate r3 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate.MONTH     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f39533b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate r4 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate.YEAR     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r3 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r3 = r3.length
                int[] r3 = new int[r3]
                f39532a = r3
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r4 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0039 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0039 }
                r3[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0039 }
            L_0x0039:
                int[] r1 = f39532a     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r3 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r1[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                int[] r0 = f39532a     // Catch:{ NoSuchFieldError -> 0x004d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x004d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x004d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x004d }
            L_0x004d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.a.<clinit>():void");
        }
    }

    @Inject
    public AntivirusSecurityViewModel(@NonNull androidx.lifecycle.m0 m0Var, l0 l0Var, m0 m0Var2, q4.a aVar) {
        super(m0Var);
        d0<List<n8.a>> d0Var = new d0<>();
        this.f39521f = d0Var;
        d0<List<n8.a>> d0Var2 = new d0<>();
        this.f39522g = d0Var2;
        d0<List<n8.a>> d0Var3 = new d0<>();
        this.f39523h = d0Var3;
        d0<AntivirusDetail> d0Var4 = new d0<>();
        this.f39524i = d0Var4;
        this.f39518c = l0Var;
        this.f39519d = m0Var2;
        this.f39520e = aVar;
        d0Var4.n(null);
        LiveData<AntivirusDetail> A = l0Var.A();
        Objects.requireNonNull(d0Var4);
        d0Var4.r(A, new v0(d0Var4));
        d0Var.r(l0Var.D(), new w0(this));
        d0Var.r(m0Var2.e(), new x0(this));
        d0Var2.r(l0Var.p(), new z0(this));
        d0Var3.r(l0Var.E(), new a1(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B0(e eVar) throws Exception {
        this.f39529n = eVar;
        this.f39526k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 C0(List list) throws Exception {
        return this.f39518c.t0().doOnSubscribe(new o0(this)).doOnNext(new p0(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(e eVar) throws Exception {
        this.f39529n = eVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0() throws Exception {
        this.f39526k.n(Boolean.TRUE);
    }

    private boolean I() {
        e eVar = this.f39529n;
        return eVar != null && eVar.e();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void I0(e eVar) {
        this.f39521f.n(l0(eVar));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J0(List list) {
        this.f39521f.n(l0(this.f39529n));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void K(com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate r6, java.util.List<n8.a> r7, java.util.List<com.tplink.apps.data.security.homeshield.model.d> r8) {
        /*
            r5 = this;
            n8.a r0 = new n8.a
            r0.<init>()
            r1 = 1
            r0.D(r1)
            int[] r2 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.a.f39533b
            int r6 = r6.ordinal()
            r6 = r2[r6]
            if (r6 == r1) goto L_0x0020
            r1 = 2
            if (r6 == r1) goto L_0x001d
            r1 = 3
            if (r6 == r1) goto L_0x001a
            goto L_0x0025
        L_0x001a:
            int r6 = com.tplink.apps.feature.security.homeshield.c.f.security_antivirus_earlier
            goto L_0x0022
        L_0x001d:
            int r6 = com.tplink.apps.feature.security.homeshield.c.f.security_antivirus_last_month_days
            goto L_0x0022
        L_0x0020:
            int r6 = com.tplink.apps.feature.security.homeshield.c.f.web_protection_last_week_days
        L_0x0022:
            r0.E(r6)
        L_0x0025:
            r7.add(r0)
            java.util.Iterator r6 = r8.iterator()
        L_0x002c:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L_0x00a2
            java.lang.Object r8 = r6.next()
            com.tplink.apps.data.security.homeshield.model.d r8 = (com.tplink.apps.data.security.homeshield.model.d) r8
            n8.a r0 = new n8.a
            r0.<init>()
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION
            r0.q(r1)
            long r1 = r8.h()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.u(r1)
            java.lang.String r1 = r8.k()
            r0.y(r1)
            java.lang.String r1 = r8.k()
            r2 = 0
            java.lang.String r1 = r5.V(r1, r2)
            r0.z(r1)
            java.lang.String r1 = r0.j()
            if (r1 == 0) goto L_0x006f
            java.lang.String r1 = r0.j()
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L_0x0076
        L_0x006f:
            java.lang.String r1 = r8.l()
            r0.z(r1)
        L_0x0076:
            java.lang.String r1 = r8.i()
            r0.v(r1)
            java.lang.String r1 = r8.j()
            r0.w(r1)
            java.lang.String r1 = r8.k()
            java.lang.String r1 = r5.W(r1, r2)
            r0.t(r1)
            java.util.List r1 = r5.R()
            java.lang.String r8 = r8.i()
            boolean r8 = r1.contains(r8)
            r0.r(r8)
            r7.add(r0)
            goto L_0x002c
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.K(com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate, java.util.List, java.util.List):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K0(l lVar) {
        this.f39522g.n(m0(lVar, false));
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void L(com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.SecurityDate r5, java.util.List<n8.a> r6, java.util.List<com.tplink.apps.data.security.homeshield.model.k> r7, boolean r8) {
        /*
            r4 = this;
            n8.a r0 = new n8.a
            r0.<init>()
            r1 = 1
            r0.D(r1)
            int[] r2 = com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.a.f39533b
            int r5 = r5.ordinal()
            r5 = r2[r5]
            if (r5 == r1) goto L_0x0020
            r2 = 2
            if (r5 == r2) goto L_0x001d
            r2 = 3
            if (r5 == r2) goto L_0x001a
            goto L_0x0025
        L_0x001a:
            int r5 = com.tplink.apps.feature.security.homeshield.c.f.security_antivirus_earlier
            goto L_0x0022
        L_0x001d:
            int r5 = com.tplink.apps.feature.security.homeshield.c.f.security_antivirus_last_month_days
            goto L_0x0022
        L_0x0020:
            int r5 = com.tplink.apps.feature.security.homeshield.c.f.web_protection_last_week_days
        L_0x0022:
            r0.E(r5)
        L_0x0025:
            r6.add(r0)
            java.util.Iterator r5 = r7.iterator()
        L_0x002c:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x00a2
            java.lang.Object r7 = r5.next()
            com.tplink.apps.data.security.homeshield.model.k r7 = (com.tplink.apps.data.security.homeshield.model.k) r7
            n8.a r0 = new n8.a
            r0.<init>()
            if (r8 == 0) goto L_0x0042
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r2 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION
            goto L_0x0044
        L_0x0042:
            com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r2 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION
        L_0x0044:
            r0.q(r2)
            long r2 = r7.i()
            r0.u(r2)
            java.lang.String r2 = r7.h()
            r0.s(r2)
            java.lang.String r2 = r7.k()
            r0.y(r2)
            java.lang.String r2 = r7.j()
            r0.x(r2)
            java.lang.String r2 = r7.l()
            r0.C(r2)
            java.lang.String r2 = r7.k()
            java.lang.String r3 = r7.j()
            java.lang.String r2 = r4.V(r2, r3)
            r0.z(r2)
            java.lang.String r2 = r7.k()
            java.lang.String r7 = r7.j()
            java.lang.String r7 = r4.W(r2, r7)
            r0.t(r7)
            boolean r7 = r4.q0()
            if (r7 == 0) goto L_0x009a
            java.lang.String r7 = r0.k()
            boolean r7 = android.text.TextUtils.isEmpty(r7)
            if (r7 == 0) goto L_0x009a
            r7 = r1
            goto L_0x009b
        L_0x009a:
            r7 = 0
        L_0x009b:
            r0.B(r7)
            r6.add(r0)
            goto L_0x002c
        L_0x00a2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel.L(com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusSecurityViewModel$SecurityDate, java.util.List, java.util.List, boolean):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L0(l lVar) {
        this.f39523h.n(m0(lVar, true));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M0() throws Exception {
        this.f39525j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N0(Throwable th2) throws Exception {
        this.f39525j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O0() throws Exception {
        this.f39525j.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P0(Throwable th2) throws Exception {
        this.f39525j.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Q0(b bVar) throws Exception {
        this.f39527l.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R0() throws Exception {
        this.f39527l.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void S0(Throwable th2) throws Exception {
        this.f39527l.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int T0(d dVar, d dVar2) {
        if (dVar == null && dVar2 == null) {
            return 0;
        }
        if (dVar == null) {
            return -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        return Long.compare(dVar2.h(), dVar.h());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ int U0(k kVar, k kVar2) {
        if (kVar == null && kVar2 == null) {
            return 0;
        }
        if (kVar == null) {
            return -1;
        }
        if (kVar2 == null) {
            return 1;
        }
        return Long.compare(kVar2.i(), kVar.i());
    }

    private String V(@Nullable String str, @Nullable String str2) {
        return this.f39520e.g(str, str2);
    }

    private String W(@Nullable String str, @Nullable String str2) {
        return this.f39520e.e(str, str2);
    }

    private List<d> d0(SecurityDate securityDate, long j10, List<d> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (d next : list) {
            int i10 = a.f39533b[securityDate.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (!t0(j10, next.h() * 1000)) {
                        }
                    }
                } else if (!s0(j10, next.h() * 1000)) {
                }
            } else if (!r0(j10, next.h() * 1000)) {
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private List<k> i0(SecurityDate securityDate, long j10, List<k> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (k next : list) {
            int i10 = a.f39533b[securityDate.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (!t0(j10, next.i())) {
                        }
                    }
                } else if (!s0(j10, next.i())) {
                }
            } else if (!r0(j10, next.i())) {
            }
            arrayList.add(next);
        }
        return arrayList;
    }

    private List<n8.a> l0(e eVar) {
        if (eVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        SecurityDate securityDate = SecurityDate.WEEK;
        List<d> d02 = d0(securityDate, currentTimeMillis, eVar.f());
        SecurityDate securityDate2 = SecurityDate.MONTH;
        List<d> d03 = d0(securityDate2, currentTimeMillis, eVar.f());
        SecurityDate securityDate3 = SecurityDate.YEAR;
        List<d> d04 = d0(securityDate3, currentTimeMillis, eVar.f());
        Comparator<d> comparator = f39516t;
        Collections.sort(d02, comparator);
        Collections.sort(d03, comparator);
        Collections.sort(d04, comparator);
        if (!d02.isEmpty()) {
            K(securityDate, arrayList, d02);
        }
        if (!d03.isEmpty()) {
            K(securityDate2, arrayList, d03);
        }
        if (!d04.isEmpty()) {
            K(securityDate3, arrayList, d04);
        }
        return arrayList;
    }

    private List<n8.a> m0(l lVar, boolean z10) {
        this.f39528m = lVar;
        if (lVar == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        SecurityDate securityDate = SecurityDate.WEEK;
        List<k> i02 = i0(securityDate, currentTimeMillis, lVar.f());
        SecurityDate securityDate2 = SecurityDate.MONTH;
        List<k> i03 = i0(securityDate2, currentTimeMillis, lVar.f());
        SecurityDate securityDate3 = SecurityDate.YEAR;
        List<k> i04 = i0(securityDate3, currentTimeMillis, lVar.f());
        Comparator<k> comparator = f39517u;
        Collections.sort(i02, comparator);
        Collections.sort(i03, comparator);
        Collections.sort(i04, comparator);
        if (!i02.isEmpty()) {
            L(securityDate, arrayList, i02, z10);
        }
        if (!i03.isEmpty()) {
            L(securityDate2, arrayList, i03, z10);
        }
        if (!i04.isEmpty()) {
            L(securityDate3, arrayList, i04, z10);
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u0(Boolean bool) throws Exception {
        return bool.booleanValue() ? this.f39519d.k() : z.just(Collections.emptyList());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void w0(l lVar) throws Exception {
        this.f39526k.n(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void x0(b bVar) throws Exception {
        this.f39526k.n(Boolean.FALSE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y0(l lVar) throws Exception {
        this.f39526k.n(Boolean.TRUE);
    }

    public boolean H() {
        int i10 = a.f39532a[this.f39530o.ordinal()];
        if (i10 == 1) {
            return I();
        }
        if (i10 == 2 || i10 == 3) {
            return J();
        }
        return false;
    }

    public boolean J() {
        l lVar = this.f39528m;
        return lVar != null && lVar.e();
    }

    public LiveData<Boolean> M() {
        return this.f39526k;
    }

    public boolean N() {
        return this.f39518c.v();
    }

    public boolean O() {
        return this.f39518c.m0();
    }

    public LiveData<AntivirusDetail> P() {
        return this.f39524i;
    }

    public boolean Q() {
        return this.f39518c.H();
    }

    public List<String> R() {
        List<String> f10 = this.f39519d.e().f();
        return f10 == null ? Collections.emptyList() : f10;
    }

    public z<List<String>> S() {
        return z.fromCallable(new n0(this)).flatMap(new y0(this));
    }

    public int T() {
        return this.f39519d.c();
    }

    public LiveData<Boolean> U() {
        return this.f39525j;
    }

    public void V0(AntivirusSecurityType antivirusSecurityType) {
        this.f39530o = antivirusSecurityType;
        (p0() ? this.f39518c.V() : this.f39518c.S()).subscribe();
        int i10 = a.f39532a[antivirusSecurityType.ordinal()];
        if (i10 == 1) {
            b0();
        } else if (i10 == 2) {
            X();
        } else if (i10 == 3) {
            Z();
        }
    }

    public void W0(boolean z10) {
        this.f39518c.d0(z10).L0(new l1(this), new m1(this));
    }

    public void X() {
        this.f39531p.b(this.f39518c.J().doOnSubscribe(new t0(this)).doOnNext(new u0(this)).subscribe());
    }

    public void X0() {
        this.f39518c.r0();
    }

    public LiveData<List<n8.a>> Y() {
        return this.f39522g;
    }

    public void Y0() {
        this.f39518c.a0();
    }

    public void Z() {
        this.f39531p.b(this.f39518c.Y().doOnSubscribe(new b1(this)).doOnNext(new c1(this)).subscribe());
    }

    public void Z0(AntivirusSecurityType antivirusSecurityType, boolean z10) {
        this.f39518c.k(antivirusSecurityType, z10).L0(new n1(this), new o1(this));
    }

    public LiveData<List<n8.a>> a0() {
        return this.f39523h;
    }

    public void a1(AntivirusSecurityType antivirusSecurityType, boolean z10) {
        if (p0()) {
            Z0(antivirusSecurityType, z10);
        } else {
            W0(z10);
        }
    }

    public void b0() {
        this.f39531p.b(S().onErrorReturn(new g1()).flatMap(new h1(this)).subscribe());
    }

    public void b1() {
        this.f39518c.p0();
    }

    public LiveData<List<n8.a>> c0() {
        return this.f39521f;
    }

    public void c1(List<String> list) {
        this.f39519d.d(list).R(new q0(this)).M(new r0(this)).O(new s0(this)).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void e0() {
        this.f39531p.b(this.f39518c.l().R(new p1(this)).N0(io.reactivex.schedulers.b.d()).J0());
    }

    public void f0() {
        this.f39531p.b(this.f39518c.q().R(new d1(this)).N0(io.reactivex.schedulers.b.d()).J0());
    }

    public void g0() {
        this.f39531p.b(this.f39518c.s0().doOnSubscribe(new i1(this)).doOnNext(new j1(this)).doFinally(new k1(this)).subscribe());
    }

    public void h0() {
        int i10 = a.f39532a[this.f39530o.ordinal()];
        if (i10 == 1) {
            g0();
        } else if (i10 == 2) {
            e0();
        } else if (i10 == 3) {
            f0();
        }
    }

    public LiveData<List<String>> j0() {
        return this.f39519d.e();
    }

    public LiveData<Boolean> k0() {
        return this.f39527l;
    }

    public boolean n0() {
        return this.f39518c.T();
    }

    public boolean o0() {
        return this.f39518c.b0();
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f39531p.e();
    }

    public boolean p0() {
        return this.f39518c.I() || q0();
    }

    public boolean q0() {
        return this.f39518c.i();
    }

    public boolean r0(long j10, long j11) {
        return Math.abs(j10 - j11) <= f39513q;
    }

    public boolean s0(long j10, long j11) {
        long j12 = j10 - j11;
        return Math.abs(j12) <= f39514r && Math.abs(j12) > f39513q;
    }

    public boolean t0(long j10, long j11) {
        long j12 = j10 - j11;
        return Math.abs(j12) <= f39515s && Math.abs(j12) > f39514r;
    }
}
