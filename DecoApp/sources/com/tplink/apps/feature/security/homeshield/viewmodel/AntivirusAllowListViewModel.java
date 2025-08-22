package com.tplink.apps.feature.security.homeshield.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;
import androidx.lifecycle.f0;
import com.tplink.apps.architecture.BaseSavedStateViewModel;
import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelist;
import com.tplink.apps.data.security.homeshield.model.AntivirusWhitelistClient;
import com.tplink.apps.data.security.homeshield.repository.m0;
import com.tplink.apps.extensions.livedata.SingleLiveEvent;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.g0;
import dagger.hilt.android.lifecycle.HiltViewModel;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import n8.b;
import q4.c;

@HiltViewModel
public class AntivirusAllowListViewModel extends BaseSavedStateViewModel {

    /* renamed from: l  reason: collision with root package name */
    public static final int f39484l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f39485m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f39486n = -1;

    /* renamed from: c  reason: collision with root package name */
    private final m0 f39487c;

    /* renamed from: d  reason: collision with root package name */
    private final q4.a f39488d;

    /* renamed from: e  reason: collision with root package name */
    private final c f39489e;

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f39490f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f39491g = new SingleLiveEvent<>();

    /* renamed from: h  reason: collision with root package name */
    private final f0<List<b>> f39492h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final d0<List<b>> f39493i = new d0<>();

    /* renamed from: j  reason: collision with root package name */
    private AntivirusSecurityType f39494j = null;

    /* renamed from: k  reason: collision with root package name */
    private AntivirusWhitelist f39495k = null;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f39496a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType[] r0 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f39496a = r0
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.WEB_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f39496a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.INTRUSION_PREVENTION     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f39496a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType r1 = com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType.IOT_PROTECTION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.security.homeshield.viewmodel.AntivirusAllowListViewModel.a.<clinit>():void");
        }
    }

    @Inject
    public AntivirusAllowListViewModel(@NonNull androidx.lifecycle.m0 m0Var, m0 m0Var2, q4.a aVar, c cVar) {
        super(m0Var);
        this.f39487c = m0Var2;
        this.f39488d = aVar;
        this.f39489e = cVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F() throws Exception {
        this.f39490f.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G(Throwable th2) throws Exception {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if (this.f39487c.b(th2)) {
            singleLiveEvent = this.f39490f;
            i10 = -1;
        } else {
            singleLiveEvent = this.f39490f;
            i10 = 1;
        }
        singleLiveEvent.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List H(AntivirusSecurityType antivirusSecurityType) throws Exception {
        List<AntivirusWhitelistClient> v10 = v(antivirusSecurityType);
        for (AntivirusWhitelistClient next : v10) {
            String b10 = next.getIot() ? this.f39489e.b(next.getMac()) : this.f39488d.r(next.getMac());
            if (b10 != null) {
                next.setName(b10);
            }
        }
        return r(v10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ AntivirusSecurityType I(AntivirusSecurityType antivirusSecurityType) throws Exception {
        return antivirusSecurityType;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J(AntivirusSecurityType antivirusSecurityType) throws Exception {
        HashSet hashSet = new HashSet();
        List<String> x10 = x(antivirusSecurityType);
        if (x10 != null) {
            hashSet.addAll(x10);
        }
        return this.f39487c.l(hashSet);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(AntivirusSecurityType antivirusSecurityType, AntivirusWhitelist antivirusWhitelist) {
        this.f39495k = antivirusWhitelist;
        s(antivirusSecurityType);
        L(antivirusSecurityType);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() throws Exception {
        this.f39491g.n(0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(Throwable th2) throws Exception {
        this.f39491g.n(1);
    }

    /* access modifiers changed from: private */
    public List<b> r(List<AntivirusWhitelistClient> list) {
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet(this.f39488d.v());
        hashSet.addAll(this.f39489e.a());
        HashSet hashSet2 = new HashSet();
        for (AntivirusWhitelistClient next : list) {
            if (!hashSet2.contains(next.getMac())) {
                arrayList.add(new b(next, hashSet.contains(next.getMac()), this.f39488d.m(next.getMac())));
                hashSet2.add(next.getMac());
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private void s(AntivirusSecurityType antivirusSecurityType) {
        z subscribeOn = z.fromCallable(new g(this, antivirusSecurityType)).subscribeOn(io.reactivex.schedulers.b.d());
        d0<List<b>> d0Var = this.f39493i;
        Objects.requireNonNull(d0Var);
        subscribeOn.subscribe(new h(d0Var));
    }

    /* access modifiers changed from: private */
    /* renamed from: t */
    public void L(AntivirusSecurityType antivirusSecurityType) {
        z subscribeOn = z.fromCallable(new a(antivirusSecurityType)).flatMap(new c(this)).map(new d(this)).subscribeOn(io.reactivex.schedulers.b.d());
        f0<List<b>> f0Var = this.f39492h;
        Objects.requireNonNull(f0Var);
        subscribeOn.subscribe(new g0(f0Var));
    }

    private List<AntivirusWhitelistClient> v(AntivirusSecurityType antivirusSecurityType) {
        if (this.f39495k != null) {
            int i10 = a.f39496a[antivirusSecurityType.ordinal()];
            if (i10 == 1) {
                return this.f39495k.getWebProtection();
            }
            if (i10 == 2) {
                return this.f39495k.getIntrusionPrevention();
            }
            if (i10 == 3) {
                return this.f39495k.getIotProtection();
            }
        }
        return null;
    }

    private List<String> x(AntivirusSecurityType antivirusSecurityType) {
        List<AntivirusWhitelistClient> v10 = v(antivirusSecurityType);
        if (v10 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AntivirusWhitelistClient mac : v10) {
            arrayList.add(mac.getMac());
        }
        return arrayList;
    }

    public LiveData<List<b>> A() {
        return this.f39492h;
    }

    public LiveData<List<b>> B() {
        return this.f39493i;
    }

    public boolean C(AntivirusSecurityType antivirusSecurityType, String str) {
        List<String> x10 = x(antivirusSecurityType);
        return x10 != null && x10.contains(str);
    }

    public boolean D(AntivirusSecurityType antivirusSecurityType, int i10) {
        return i10 + this.f39487c.f(antivirusSecurityType) > w(antivirusSecurityType);
    }

    public boolean E() {
        return this.f39495k != null;
    }

    public void O(AntivirusSecurityType antivirusSecurityType, List<String> list) {
        this.f39487c.h(antivirusSecurityType, list).N0(io.reactivex.schedulers.b.d()).L0(new k(this), new b(this));
    }

    public void q(AntivirusSecurityType antivirusSecurityType, List<AntivirusWhitelistClient> list) {
        this.f39487c.a(antivirusSecurityType, list).N0(io.reactivex.schedulers.b.d()).L0(new i(this), new j(this));
    }

    public LiveData<Integer> u() {
        return this.f39490f;
    }

    public int w(AntivirusSecurityType antivirusSecurityType) {
        return this.f39487c.j(antivirusSecurityType);
    }

    public void y(AntivirusSecurityType antivirusSecurityType) {
        if (this.f39494j == null) {
            this.f39494j = antivirusSecurityType;
            this.f39493i.r(this.f39487c.g(), new e(this, antivirusSecurityType));
        }
        this.f39487c.i().doFinally(new f(this, antivirusSecurityType)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
    }

    public LiveData<Integer> z() {
        return this.f39491g;
    }
}
