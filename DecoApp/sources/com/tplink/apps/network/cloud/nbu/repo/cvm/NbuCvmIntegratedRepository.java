package com.tplink.apps.network.cloud.nbu.repo.cvm;

import ae.e;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.nbu.bean.cert.NocCertificateParams;
import com.tplink.nbu.bean.cert.NocCertificateResult;
import gm.l;
import gm.r;
import io.reactivex.e0;
import io.reactivex.q;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.c;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001+B\u0017\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\n\u001a\u00020\b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u000b\u001a\u00020\bH\u0014J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0016R#\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006,"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/cvm/NbuCvmIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/cvm/h;", "Lio/reactivex/z;", "Lee/a;", "Y2", "nocMetadata", "Z2", "Lkotlin/d1;", "k3", "j3", "onCleared", "x", "w0", "Lio/reactivex/q;", "t", "Lae/e;", "kotlin.jvm.PlatformType", "e", "Lkotlin/p;", "g3", "()Lae/e;", "certificateApi", "", "f", "h3", "()Ljava/lang/String;", "cvmCloudUrl", "Ljava/util/concurrent/atomic/AtomicReference;", "g", "Ljava/util/concurrent/atomic/AtomicReference;", "nocMetadataCache", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "nocMetadataFetching", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "i", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class NbuCvmIntegratedRepository extends AbstractNbuCloudStoreRepository implements h {
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final a f43940i = new a((u) null);
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f43941j = "nbu_cvm";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f43942k = "nbu_cvm_cloud_url";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f43943l = "tls_root_certificate";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f43944m = "noc_root_certificate";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f43945n = "noc_private_key";
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final String f43946o = "noc_public_key";
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final String f43947p = "noc_request";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f43948q = "noc_certificate";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f43949e = r.a(new NbuCvmIntegratedRepository$certificateApi$2(this));
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final p f43950f = r.a(new NbuCvmIntegratedRepository$cvmCloudUrl$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public final AtomicReference<ee.a> f43951g = new AtomicReference<>((Object) null);
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final AtomicBoolean f43952h = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/cvm/NbuCvmIntegratedRepository$a;", "", "", "EXTRA_TAG_NOC_CERTIFICATE", "Ljava/lang/String;", "EXTRA_TAG_NOC_PRIVATE_KEY", "EXTRA_TAG_NOC_PUBLIC_KEY", "EXTRA_TAG_NOC_REQUEST", "EXTRA_TAG_NOC_ROOT_CERTIFICATE", "MODULE_TAG", "NBU_CVM_CLOUD_URL", "TLS_ROOT_CERTIFICATE", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuCvmIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
    }

    private final z<ee.a> Y2() {
        z<ee.a> doFinally;
        String str;
        if (this.f43952h.get()) {
            doFinally = z.empty();
            str = "empty()";
        } else {
            doFinally = z.fromCallable(new d()).flatMap(new e(new NbuCvmIntegratedRepository$fetchAppNocCertificate$2(this))).doOnSubscribe(new f(new NbuCvmIntegratedRepository$fetchAppNocCertificate$3(this))).doFinally(new g(this));
            str = "private fun fetchAppNocC…dSet(true, false) }\n    }";
        }
        f0.o(doFinally, str);
        return doFinally;
    }

    /* access modifiers changed from: private */
    public final z<ee.a> Z2(ee.a aVar) {
        aVar.g().setUserToken(this.mAccountContext.d().getToken());
        z<R> subscribeOn = g3().a(h3(), aVar.g()).map(new a(new NbuCvmIntegratedRepository$fetchAppNocCertificate$5(aVar, this))).subscribeOn(b.d());
        f0.o(subscribeOn, "private fun fetchAppNocC…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final ee.a a3() {
        return ee.a.a();
    }

    /* access modifiers changed from: private */
    public static final e0 b3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void c3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void d3(NbuCvmIntegratedRepository nbuCvmIntegratedRepository) {
        f0.p(nbuCvmIntegratedRepository, "this$0");
        nbuCvmIntegratedRepository.f43952h.compareAndSet(true, false);
    }

    /* access modifiers changed from: private */
    public static final ee.a e3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ee.a) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean f3(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final e g3() {
        return (e) this.f43949e.getValue();
    }

    private final String h3() {
        return (String) this.f43950f.getValue();
    }

    /* access modifiers changed from: private */
    public static final ee.a i3(r rVar, Object obj, Object obj2, Object obj3, Object obj4) {
        f0.p(rVar, "$tmp0");
        return (ee.a) rVar.invoke(obj, obj2, obj3, obj4);
    }

    /* access modifiers changed from: private */
    public final void j3(ee.a aVar) {
        String str;
        NocCertificateResult h10;
        NocCertificateResult h11;
        String certificateChain;
        c i10 = this.mAccountContext.i();
        String str2 = null;
        if (aVar == null || (h11 = aVar.h()) == null || (certificateChain = h11.getCertificateChain()) == null) {
            str = null;
        } else {
            NocCertificateResult h12 = aVar.h();
            String certificate = h12 != null ? h12.getCertificate() : null;
            if (certificate == null) {
                certificate = "";
            }
            str = u.k2(certificateChain, certificate, "", false, 4, (Object) null);
        }
        i10.I(f43944m, str);
        this.mAccountContext.i().I(f43945n, aVar != null ? aVar.i() : null);
        c i11 = this.mAccountContext.i();
        if (!(aVar == null || (h10 = aVar.h()) == null)) {
            str2 = h10.getCertificate();
        }
        i11.I(f43948q, str2);
    }

    /* access modifiers changed from: private */
    public final void k3(ee.a aVar) {
        j3(aVar);
        String str = this.mAccountContext.d().getCloudUserName() + '_' + this.mAccountContext.d().getCloudUserName();
        if (aVar == null) {
            z2(str, f43941j, f43945n);
            z2(str, f43941j, f43946o);
            z2(str, f43941j, f43947p);
            z2(str, f43941j, f43948q);
            return;
        }
        H2(str, f43941j, f43945n, aVar.i());
        H2(str, f43941j, f43946o, aVar.j());
        H2(str, f43941j, f43947p, aVar.g());
        H2(str, f43941j, f43948q, aVar.h());
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        w0();
    }

    @NotNull
    public q<ee.a> t() {
        String str;
        q<ee.a> qVar;
        ee.a aVar = this.f43951g.get();
        if (aVar == null) {
            String str2 = this.mAccountContext.d().getCloudUserName() + '_' + this.mAccountContext.d().getCloudUserName();
            Class<String> cls = String.class;
            qVar = q.a2(B2(str2, f43941j, f43945n, cls), B2(str2, f43941j, f43946o, cls), B2(str2, f43941j, f43947p, NocCertificateParams.class), B2(str2, f43941j, f43948q, NocCertificateResult.class), new b(new NbuCvmIntegratedRepository$loadNocConfigCache$1(this)));
            str = "override fun loadNocConf…Metadata)\n        }\n    }";
        } else {
            qVar = q.v0(aVar);
            str = "{\n            Maybe.just(nocMetadata)\n        }";
        }
        f0.o(qVar, str);
        return qVar;
    }

    public void w0() {
        this.f43951g.set((Object) null);
        k3((ee.a) null);
    }

    @NotNull
    public z<ee.a> x() {
        z<ee.a> switchIfEmpty;
        String str;
        ee.a aVar = this.f43951g.get();
        boolean z10 = false;
        if (aVar != null && aVar.k()) {
            z10 = true;
        }
        if (z10) {
            switchIfEmpty = z.empty();
            str = "empty()";
        } else {
            switchIfEmpty = t().N1().filter(new c(new NbuCvmIntegratedRepository$getAppNocCertificate$1(this))).switchIfEmpty(Y2());
            str = "override fun getAppNocCe…ppNocCertificate())\n    }";
        }
        f0.o(switchIfEmpty, str);
        return switchIfEmpty;
    }
}
