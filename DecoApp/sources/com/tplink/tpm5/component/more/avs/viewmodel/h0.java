package com.tplink.tpm5.component.more.avs.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.api.authorization.AuthCancellation;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.api.authorization.AuthorizeResult;
import com.amazon.identity.auth.device.api.authorization.l;
import com.amazon.identity.auth.device.api.authorization.m;
import com.tplink.apps.network.cloud.nbu.repo.alexa.NbuAlexaIntegratedRepository;
import com.tplink.apps.network.cloud.nbu.repo.alexa.b;
import com.tplink.apps.network.tmp.exception.TMPException;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductMetaInfoBean;
import com.tplink.tpm5.component.more.avs.repository.bo.ProductMetadataBean;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductAuthParams;
import com.tplink.tpm5.component.more.avs.repository.bo.params.ProductDeviceListParams;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductActionResult;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductInfoResult;
import com.tplink.tpm5.component.more.avs.repository.bo.result.ProductMetadataResult;
import com.tplink.tpm5.component.more.avs.repository.c;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

public class h0 extends h {

    /* renamed from: l  reason: collision with root package name */
    private static final HashMap<String, Integer> f61301l = new HashMap<>();

    /* renamed from: e  reason: collision with root package name */
    private final com.amazon.identity.auth.device.api.workflow.a f61302e;

    /* renamed from: f  reason: collision with root package name */
    private final c f61303f;

    /* renamed from: g  reason: collision with root package name */
    private final b f61304g;

    /* renamed from: h  reason: collision with root package name */
    private final f0<Boolean> f61305h = new f0<>();

    /* renamed from: i  reason: collision with root package name */
    private final io.reactivex.disposables.a f61306i = new io.reactivex.disposables.a();

    /* renamed from: j  reason: collision with root package name */
    private final f0<ProductInfoResult> f61307j = new f0<>();
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public io.reactivex.subjects.c<AuthorizeResult> f61308k = PublishSubject.l();

    class a extends com.amazon.identity.auth.device.api.authorization.b {
        a() {
        }

        /* renamed from: b */
        public void a(AuthError authError) {
            if (h0.this.f61308k != null && !h0.this.f61308k.g() && !h0.this.f61308k.i()) {
                h0.this.f61308k.onError(authError);
                io.reactivex.subjects.c unused = h0.this.f61308k = PublishSubject.l();
            }
        }

        /* renamed from: l */
        public void e(AuthCancellation authCancellation) {
            if (h0.this.f61308k != null && !h0.this.f61308k.g() && !h0.this.f61308k.i()) {
                h0.this.f61308k.onError(new AvsException(1003));
                io.reactivex.subjects.c unused = h0.this.f61308k = PublishSubject.l();
            }
        }

        /* renamed from: m */
        public void onSuccess(AuthorizeResult authorizeResult) {
            if (h0.this.f61308k != null && !h0.this.f61308k.g() && !h0.this.f61308k.i()) {
                h0.this.f61308k.onNext(authorizeResult);
                h0.this.f61308k.onComplete();
                io.reactivex.subjects.c unused = h0.this.f61308k = PublishSubject.l();
            }
        }
    }

    public h0(@NotNull @NonNull Application application, m0 m0Var, com.tplink.libtpnetwork.mesh.context.c cVar) {
        super(application, m0Var, cVar);
        com.amazon.identity.auth.device.api.workflow.a g10 = com.amazon.identity.auth.device.api.workflow.a.g(getApplication());
        this.f61302e = g10;
        g10.t(new a());
        this.f61303f = (c) t.a(this.f60585c, c.class);
        this.f61304g = (b) com.tplink.apps.network.cloud.c.a(this.f60585c.g(), NbuAlexaIntegratedRepository.class);
    }

    private int B(String str) {
        Integer num = f61301l.get(str);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    /* access modifiers changed from: private */
    public void E(ProductActionResult productActionResult) {
        boolean z10;
        if (productActionResult != null) {
            Iterator<ProductActionResult.ResultBean> it2 = productActionResult.getResultList().iterator();
            while (true) {
                z10 = true;
                if (it2.hasNext()) {
                    if (it2.next().getErrorCode() == 1) {
                        z10 = false;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f61305h.n(Boolean.valueOf(z10));
        }
    }

    private ProductInfoBean F(ProductInfoResult productInfoResult, String str) {
        if (!(productInfoResult == null || productInfoResult.getProductList() == null || str == null)) {
            for (ProductInfoBean next : productInfoResult.getProductList()) {
                if (str.equals(next.getDeviceId())) {
                    return next;
                }
            }
        }
        return null;
    }

    private ProductMetaInfoBean G(ProductMetadataResult productMetadataResult, String str) {
        if (!(str == null || productMetadataResult == null)) {
            for (ProductMetaInfoBean next : productMetadataResult.getProductMetaInfoList()) {
                if (str.equals(next.getDeviceId())) {
                    return next;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public void H(Throwable th2) {
        if (TMPException.isCancelException(th2)) {
            return;
        }
        if (!(th2 instanceof AvsException) || 1001 != ((AvsException) th2).getErrorCode()) {
            this.f61305h.n(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(ProductMetaInfoBean productMetaInfoBean, io.reactivex.disposables.b bVar) throws Exception {
        f61301l.remove(productMetaInfoBean.getDeviceId());
        this.f61306i.b(bVar);
        com.amazon.identity.auth.device.api.authorization.a.a(new AuthorizeRequest.a(this.f61302e).c(r(productMetaInfoBean.getProductMetadata())).g(AuthorizeRequest.GrantType.AUTHORIZATION_CODE).j(productMetaInfoBean.getProductMetadata().getCodeChallenge(), "S256").a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L(Throwable th2) throws Exception {
        this.f61307j.n(null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M(Long l10) throws Exception {
        return this.f61303f.j();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean N(String str, ProductInfoResult productInfoResult) throws Exception {
        f61301l.put(str, Integer.valueOf(B(str) + 1));
        ProductInfoBean F = F(productInfoResult, str);
        if (F != null && ProductInfoBean.AvsStatus.LOGGED.equals(F.getStatus())) {
            throw new AvsException(1001);
        } else if (B(str) <= 6) {
            return Boolean.TRUE;
        } else {
            throw new AvsException(1002);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 P(String str, ProductMetadataResult productMetadataResult) throws Exception {
        ProductMetaInfoBean G = G(productMetadataResult, str);
        return G != null ? z.just(G) : z.empty();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void T(Boolean bool) throws Exception {
        this.f61305h.n(Boolean.TRUE);
    }

    private z<Boolean> V(String str) {
        return z.timer(2, TimeUnit.SECONDS).flatMap(new v(this)).map(new w(this, str)).repeatWhen(new x()).subscribeOn(io.reactivex.schedulers.b.d());
    }

    private l[] r(ProductMetadataBean productMetadataBean) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("deviceSerialNumber", productMetadataBean.getDsn());
        jSONObject.put("productInstanceAttributes", jSONObject2);
        jSONObject.put("productID", productMetadataBean.getProductId());
        return new l[]{m.a("alexa:voice_service:pre_auth"), m.b("alexa:all", jSONObject)};
    }

    private ProductDeviceListParams s(List<String> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new ProductDeviceListParams(list);
    }

    /* access modifiers changed from: private */
    /* renamed from: w */
    public z<ProductAuthParams> Q(ProductMetaInfoBean productMetaInfoBean, boolean z10) {
        return this.f61308k.doOnSubscribe(new s(this, productMetaInfoBean)).map(new y(productMetaInfoBean, z10));
    }

    public LiveData<Boolean> A() {
        return this.f61305h;
    }

    public LiveData<ProductInfoResult> C() {
        return this.f61307j;
    }

    public LiveData<List<ProductInfoBean>> D() {
        return this.f61303f.l();
    }

    public boolean I(String str) {
        return f61301l.containsKey(str);
    }

    public void U() {
        this.f61302e.q();
    }

    public void W(String str, boolean z10) {
        z<R> flatMap = this.f61303f.m(new ProductDeviceListParams(Collections.singletonList(str))).flatMap(new d0(this, str)).flatMap(new e0(this, z10));
        c cVar = this.f61303f;
        Objects.requireNonNull(cVar);
        flatMap.flatMapCompletable(new f0(cVar)).o(V(str)).doFinally(new g0(str)).doOnSubscribe(new t(str)).subscribe(new u(this), new c0(this));
    }

    public void X(String str, String str2, String str3, boolean z10, boolean z11) {
        W(str3, z11);
    }

    public void Y(String str, boolean z10) {
        W(str, z10);
    }

    public void Z(String str) {
        this.f61303f.q(new ProductDeviceListParams(Collections.singletonList(str))).subscribe(new b0(this), new c0(this));
    }

    public void t() {
        f61301l.clear();
    }

    public void u() {
        this.f61304g.Y1().subscribe();
    }

    public LiveData<AccountLinkStatusResult> v() {
        return this.f61304g.Y();
    }

    public Set<String> x() {
        return f61301l.keySet();
    }

    public void y() {
        if (this.f61306i.g() <= 0) {
            this.f61303f.j().subscribe();
            this.f61303f.w().J0();
        }
    }

    public void z(List<String> list) {
        if (this.f61306i.g() <= 0) {
            z<ProductInfoResult> k10 = this.f61303f.k(s(list));
            f0<ProductInfoResult> f0Var = this.f61307j;
            Objects.requireNonNull(f0Var);
            k10.subscribe(new z(f0Var), new a0(this));
        }
    }
}
