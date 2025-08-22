package sf;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.repo.app.TcProtocolIntegratedRepository;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.libtpnetwork.cloud.basic.repository.TCAccountRepository;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent;
import com.tplink.libtpnetwork.utils.livedata.SingleLiveEvent2;
import com.tplink.libtputility.platform.PlatformUtils;
import com.tplink.tpm5.base.g;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.component.account.login.bean.RegionCode;
import com.tplink.tpm5.component.analysis.a;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import io.reactivex.disposables.b;
import mb.d;
import org.jetbrains.annotations.NotNull;

public class h extends g {

    /* renamed from: m  reason: collision with root package name */
    public static final int f67991m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f67992n = 1;

    /* renamed from: o  reason: collision with root package name */
    public static final int f67993o = 2;

    /* renamed from: b  reason: collision with root package name */
    private final TCAccountRepository f67994b;

    /* renamed from: c  reason: collision with root package name */
    private final TcProtocolIntegratedRepository f67995c;

    /* renamed from: d  reason: collision with root package name */
    private final MeshNetworkManager f67996d;

    /* renamed from: e  reason: collision with root package name */
    private final SingleLiveEvent<Boolean> f67997e = new SingleLiveEvent<>();

    /* renamed from: f  reason: collision with root package name */
    private final SingleLiveEvent<Integer> f67998f = new SingleLiveEvent<>();

    /* renamed from: g  reason: collision with root package name */
    private final SingleLiveEvent2<Boolean> f67999g = new SingleLiveEvent2<>();

    /* renamed from: h  reason: collision with root package name */
    private boolean f68000h = false;

    /* renamed from: i  reason: collision with root package name */
    private boolean f68001i = false;

    /* renamed from: j  reason: collision with root package name */
    private long f68002j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f68003k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f68004l;

    public h(@NotNull @NonNull Application application, m0 m0Var) {
        super(application, m0Var);
        d o10 = AppCloudNetworkService.o();
        this.f67995c = (TcProtocolIntegratedRepository) c.a(o10, TcProtocolIntegratedRepository.class);
        this.f67994b = (TCAccountRepository) c.a(o10, TCAccountRepository.class);
        this.f67996d = (MeshNetworkManager) c.a(o10, MeshNetworkManager.class);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A(Boolean bool) throws Exception {
        this.f68003k = bool.booleanValue();
        this.f67999g.n(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void B(b bVar) throws Exception {
        this.f68002j = System.currentTimeMillis();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C(b bVar) throws Exception {
        this.f67998f.q(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D() throws Exception {
        this.f68001i = false;
    }

    /* access modifiers changed from: private */
    public void I(Boolean bool) {
        this.f68002j = System.currentTimeMillis() - this.f68002j;
        sk.c.k().w(a.b.f59312s, a.C0470a.W0, Boolean.TRUE.equals(bool) ? "success" : "fail", Long.valueOf(this.f68002j));
    }

    private void k() {
        sk.c.k().u(a.b.f59265b, a.C0470a.f59178o);
        this.f67996d.L2();
    }

    /* access modifiers changed from: private */
    public void q(Throwable th2) {
        SingleLiveEvent<Integer> singleLiveEvent;
        int i10;
        if (th2 instanceof NetworkConnectException) {
            int errCode = ((NetworkConnectException) th2).getErrCode();
            if (errCode == 5) {
                singleLiveEvent = this.f67998f;
                i10 = 0;
            } else if (errCode == 4) {
                singleLiveEvent = this.f67998f;
                i10 = 2;
            }
            singleLiveEvent.n(Integer.valueOf(i10));
        }
        sk.c.k().u(a.b.f59265b, a.C0470a.f59178o);
        singleLiveEvent = this.f67998f;
        i10 = 1;
        singleLiveEvent.n(Integer.valueOf(i10));
    }

    /* access modifiers changed from: private */
    public void r() {
        this.f67998f.n(0);
        e.o(this.f67996d.j3(), false);
    }

    public void E() {
        this.f68001i = true;
        this.f68000h = true;
        boolean d12 = this.f67994b.d1();
        if (!v() || !d12) {
            if (!d12) {
                k();
            }
            this.f68000h = false;
            this.f67998f.q(1);
            return;
        }
        this.f67996d.K3(getApplication(), this.f67994b.i1(), (ba.a) null, this.f67996d.p3()).N0(io.reactivex.schedulers.b.d()).R(new d(this)).L(new e(this)).L0(new f(this), new g(this));
    }

    public void F() {
        this.f67994b.t5();
    }

    public void G() {
        if (!this.f68000h) {
            this.f67997e.q(Boolean.valueOf(this.f67994b.M0()));
        } else if (!this.f68001i) {
            this.f67997e.q(Boolean.FALSE);
        }
    }

    public void H(RegionCode regionCode) {
        this.f67994b.G(regionCode.getRegionCode()).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void i() {
        this.f67996d.q3().subscribeOn(io.reactivex.schedulers.b.d()).doOnNext(new c(this)).subscribe();
    }

    public void j() {
        this.f67994b.f5(TCAccountRepository.f56004u).N0(io.reactivex.schedulers.b.d()).J0();
    }

    public void l(boolean z10, boolean z11) {
        this.f67996d.O2(z10, z11);
        if (z10) {
            this.f67996d.X3(z11 ? 4 : 5);
        }
    }

    public LiveData<Boolean> m() {
        return this.f67999g;
    }

    public LiveData<Integer> n() {
        return this.f67998f;
    }

    public LiveData<Boolean> o() {
        return this.f67994b.j5();
    }

    public LiveData<Boolean> p() {
        return this.f67997e;
    }

    public boolean s() {
        TCAccountBean i12 = this.f67994b.i1();
        return i12 != null && !TextUtils.isEmpty(i12.getCloudUserName());
    }

    public void t() {
        this.f67995c.T2().doOnSubscribe(new a(this)).doOnNext(new b(this)).subscribeOn(io.reactivex.schedulers.b.d()).subscribe();
        i();
    }

    public boolean u() {
        return this.f67996d.f3();
    }

    public boolean v() {
        return this.f67996d.g3();
    }

    public boolean w() {
        return this.f68004l;
    }

    public boolean x(Context context) {
        int k10 = PlatformUtils.k(context);
        int P2 = this.f67995c.P2();
        this.f67995c.Y2(k10);
        this.f68004l = k10 != P2;
        if (P2 >= 400) {
            return false;
        }
        return k10 != P2;
    }

    public boolean y() {
        return this.f68003k;
    }

    public boolean z() {
        return ExtensionsKt.Q(getApplication());
    }
}
