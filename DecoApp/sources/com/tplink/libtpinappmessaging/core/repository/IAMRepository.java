package com.tplink.libtpinappmessaging.core.repository;

import android.annotation.SuppressLint;
import android.app.Application;
import android.text.TextUtils;
import com.google.android.gms.common.util.CollectionUtils;
import com.tplink.cloud.bean.common.CloudResult;
import com.tplink.cloud.bean.webservice.AppServiceUrlBean;
import com.tplink.cloud.bean.webservice.params.AppServiceUrlParams;
import com.tplink.cloud.bean.webservice.result.AppServiceUrlListResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.DiscoverEntranceResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Task;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import com.tplink.libtpinappmessaging.utils.i;
import com.tplink.libtpinappmessaging.utils.j;
import com.tplink.nbu.AbstractNbuCloudRepository;
import dd.h;
import io.netty.util.internal.StringUtil;
import io.reactivex.b0;
import io.reactivex.e0;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import lb.u;
import ol.o;
import retrofit2.s;

public class IAMRepository extends AbstractNbuCloudRepository {
    /* access modifiers changed from: private */
    public static final String C = "IAMRepository";
    private static final String D = "iamCache";
    private static final String E = "iamOtherCache";
    public static final Integer F = -1;
    private static final String G = "nbu.iac.";
    private static final AtomicBoolean H = new AtomicBoolean(false);
    private static final AtomicBoolean I = new AtomicBoolean(false);
    private static final io.reactivex.subjects.c<String> J = PublishSubject.l();
    private static final io.reactivex.subjects.c<TokenInfo> K = PublishSubject.l();
    /* access modifiers changed from: private */
    public String A;
    private u B;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public h f55439d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public dd.g f55440e;

    /* renamed from: f  reason: collision with root package name */
    private List<HitTask> f55441f = Collections.synchronizedList(new ArrayList());

    /* renamed from: g  reason: collision with root package name */
    private List<HitTask> f55442g = Collections.synchronizedList(new ArrayList());

    /* renamed from: h  reason: collision with root package name */
    private Map<String, String> f55443h;

    /* renamed from: i  reason: collision with root package name */
    private Map<String, String> f55444i;

    /* renamed from: j  reason: collision with root package name */
    private Map<String, Integer> f55445j;

    /* renamed from: k  reason: collision with root package name */
    private Map<String, Integer> f55446k = new HashMap();

    /* renamed from: l  reason: collision with root package name */
    private io.reactivex.disposables.a f55447l = new io.reactivex.disposables.a();
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public String f55448m = "";

    /* renamed from: n  reason: collision with root package name */
    private String f55449n = "";

    /* renamed from: o  reason: collision with root package name */
    private String f55450o = "";

    /* renamed from: p  reason: collision with root package name */
    private boolean f55451p = false;

    /* renamed from: q  reason: collision with root package name */
    private boolean f55452q = false;

    /* renamed from: r  reason: collision with root package name */
    private boolean f55453r = false;

    /* renamed from: s  reason: collision with root package name */
    private long f55454s = 0;

    /* renamed from: t  reason: collision with root package name */
    private int f55455t = 0;

    /* renamed from: u  reason: collision with root package name */
    private int f55456u = 0;

    /* renamed from: v  reason: collision with root package name */
    private final List<dd.f> f55457v = new ArrayList();

    /* renamed from: w  reason: collision with root package name */
    private List<String> f55458w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public String f55459x = "";

    /* renamed from: y  reason: collision with root package name */
    private TokenInfo f55460y;

    /* renamed from: z  reason: collision with root package name */
    private String f55461z;

    class a implements o<CloudResult<AppServiceUrlListResult>, e0<String>> {
        a() {
        }

        /* renamed from: a */
        public e0<String> apply(CloudResult<AppServiceUrlListResult> cloudResult) throws Exception {
            if (cloudResult == null || cloudResult.getResult() == null || cloudResult.getResult().getServiceList() == null || cloudResult.getResult().getServiceList().isEmpty()) {
                return z.just("");
            }
            AppServiceUrlBean appServiceUrlBean = cloudResult.getResult().getServiceList().get(0);
            if (appServiceUrlBean == null || appServiceUrlBean.getServiceUrl() == null || appServiceUrlBean.getServiceUrl().isEmpty()) {
                return z.just("");
            }
            String serviceUrl = appServiceUrlBean.getServiceUrl();
            String unused = IAMRepository.this.f55459x = serviceUrl;
            IAMRepository.this.f55439d.g(serviceUrl);
            IAMRepository.this.f55440e.r(IAMRepository.this.A, IAMRepository.this.f55448m, serviceUrl);
            return z.just(serviceUrl);
        }
    }

    class b implements ol.g<Throwable> {
        b() {
        }

        /* renamed from: a */
        public void accept(Throwable th2) throws Exception {
            j.b(IAMRepository.C + " loadOtherMessageList error: " + th2.getMessage());
            th2.printStackTrace();
        }
    }

    class c implements dd.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f55464a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f55465b;

        c(boolean z10, b0 b0Var) {
            this.f55464a = z10;
            this.f55465b = b0Var;
        }

        public void a(String str) {
        }

        public void b(String str, String str2) {
            j.b(IAMRepository.C + " downloadSuccess \n[materialId]:" + str + " \n[fileName]:" + str2);
            if (this.f55464a) {
                IAMRepository.this.a6(str, str2);
            } else {
                IAMRepository.this.Y5(str, str2);
            }
            com.tplink.libtpinappmessaging.model.c cVar = new com.tplink.libtpinappmessaging.model.c();
            cVar.f(true);
            cVar.d(str2);
            cVar.e(str);
            this.f55465b.onNext(cVar);
        }

        public void c(String str) {
            com.tplink.libtpinappmessaging.model.c cVar = new com.tplink.libtpinappmessaging.model.c();
            cVar.f(false);
            this.f55465b.onNext(cVar);
        }
    }

    class d implements dd.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f55467a;

        d(boolean z10) {
            this.f55467a = z10;
        }

        public void a(String str) {
        }

        public void b(String str, String str2) {
            j.a(IAMRepository.C + " downloadSuccess \n[materialId]:" + str + " \n[fileName]:" + str2);
            if (this.f55467a) {
                IAMRepository.this.a6(str, str2);
            } else {
                IAMRepository.this.Y5(str, str2);
            }
        }

        public void c(String str) {
        }
    }

    class e implements dd.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f55469a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b0 f55470b;

        e(int i10, b0 b0Var) {
            this.f55469a = i10;
            this.f55470b = b0Var;
        }

        public void a(String str) {
        }

        public void b(String str, String str2) {
            j.b(IAMRepository.C + " downloadBannerResources \n[materialId]:" + str + " \n[fileName]:" + str2);
            IAMRepository.this.Y5(str, str2);
            IAMRepository.this.W5(str, this.f55469a);
            com.tplink.libtpinappmessaging.model.c cVar = new com.tplink.libtpinappmessaging.model.c();
            cVar.f(true);
            cVar.d(str2);
            cVar.e(str);
            this.f55470b.onNext(cVar);
        }

        public void c(String str) {
            com.tplink.libtpinappmessaging.model.c cVar = new com.tplink.libtpinappmessaging.model.c();
            cVar.f(false);
            this.f55470b.onNext(cVar);
        }
    }

    class f implements dd.e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f55472a;

        f(int i10) {
            this.f55472a = i10;
        }

        public void a(String str) {
        }

        public void b(String str, String str2) {
            j.a(IAMRepository.C + " downloadBannerResource \n[materialId]:" + str + " \n[fileName]:" + str2);
            IAMRepository.this.Y5(str, str2);
            IAMRepository.this.W5(str, this.f55472a);
        }

        public void c(String str) {
        }
    }

    class g implements ol.g<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f55474a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f55475b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ int f55476c;

        g(String str, String str2, int i10) {
            this.f55474a = str;
            this.f55475b = str2;
            this.f55476c = i10;
        }

        /* renamed from: a */
        public void accept(Boolean bool) throws Exception {
            if (bool.booleanValue()) {
                IAMRepository.this.U3(this.f55474a, this.f55475b, this.f55476c);
            } else {
                j.a("IAC tokenInfo is not prepared!!");
            }
        }
    }

    public IAMRepository(mb.d dVar) {
        super(dVar);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void A5(String str, s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
            ShowedTaskResult showedTaskResult = (ShowedTaskResult) sVar.a();
            if (showedTaskResult != null) {
                X5(str, showedTaskResult.isShow());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 B5(String str, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
        }
        z<s<ShowedTaskResult>> c10 = this.f55439d.c(str, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return c10.doOnSubscribe(new l(aVar)).doOnNext(new s0(this, str)).map(new w0()).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    private boolean C4() {
        TokenInfo tokenInfo = this.f55460y;
        return (tokenInfo == null || tokenInfo.getTtl() == null || System.currentTimeMillis() >= this.f55460y.getTtl().longValue()) ? false : true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean E4(Integer num) throws Exception {
        return !H.get();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 F4(Integer num) throws Exception {
        H.set(true);
        return p4(this.A);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void G4(String str) throws Exception {
        H.set(false);
        J.onNext(str);
    }

    private void H3() {
        String str;
        try {
            j.b("IAC -> checkOtherCacheFile: start check");
            Map<String, String> map = this.f55444i;
            if (map != null && !map.isEmpty()) {
                Iterator<String> it2 = this.f55444i.keySet().iterator();
                if (it2.hasNext() && (str = this.f55444i.get(it2.next())) != null && !com.tplink.libtpinappmessaging.utils.e.b(str)) {
                    j.c("IAC -> checkOtherCacheFile: clean");
                    this.f55444i.clear();
                    this.f55440e.f(this.f55444i);
                }
            }
        } catch (Exception e10) {
            j.a("IAC -> checkOtherCacheFile: error=" + e10.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void H4(Throwable th2) throws Exception {
        H.set(false);
        J.onNext("");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean I4(Integer num) throws Exception {
        return !I.get();
    }

    private z<Boolean> I5() {
        return J.take(1).doOnSubscribe(new n(this)).observeOn(io.reactivex.schedulers.b.d()).flatMap(new o(this));
    }

    private z<Boolean> J3() {
        if (!this.f55460y.equals(this.f55440e.j(this.A, this.f55448m))) {
            return x4();
        }
        if (!com.tplink.libtpinappmessaging.utils.d.b(com.tplink.libtpinappmessaging.utils.d.a(), this.f55460y.getTtl().toString(), 7)) {
            x4().subscribe();
        }
        this.f55439d.m(this.f55460y.getToken());
        return z.just(Boolean.TRUE);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 J4(Integer num) throws Exception {
        I.set(true);
        return y4();
    }

    private z<Boolean> K3() {
        Boolean bool;
        if (this.A == null || TextUtils.isEmpty(this.f55448m) || TextUtils.isEmpty(this.f55461z)) {
            bool = Boolean.FALSE;
        } else {
            TokenInfo tokenInfo = this.f55460y;
            if (tokenInfo == null || tokenInfo.getTtl() == null || this.f55460y.getToken() == null) {
                return x4();
            }
            bool = Boolean.TRUE;
        }
        return z.just(bool);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void K4(TokenInfo tokenInfo) throws Exception {
        I.set(false);
        K.onNext(tokenInfo);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void L4(Throwable th2) throws Exception {
        I.set(false);
        K.onNext(new TokenInfo());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 M4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    private void M5(List<String> list, List<String> list2) {
        Long l10 = null;
        String str = list.isEmpty() ? null : list.get(0);
        try {
            if (!list2.isEmpty()) {
                l10 = Long.valueOf(Long.parseLong(list2.get(0)));
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        TokenInfo tokenInfo = this.f55460y;
        if (!(tokenInfo == null || l10 == null || str == null)) {
            tokenInfo.setToken(str);
            this.f55460y.setTtl(l10);
        }
        this.f55440e.s(this.A, this.f55448m, this.f55460y);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 N4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 O4(String str, String str2, int i10, Boolean bool) throws Exception {
        return bool.booleanValue() ? W3(str, str2, i10) : z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P4(String str, String str2, int i10, b0 b0Var) throws Exception {
        this.f55439d.i(str, str2, new e(i10, b0Var), false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Q4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    @SuppressLint({"CheckResult"})
    private void R3() {
        z.just(1).subscribeOn(io.reactivex.schedulers.b.g()).filter(new x0()).flatMap(new y0(this)).observeOn(io.reactivex.schedulers.b.g()).subscribe(new z0(), new a1());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void R4(String str, String str2, boolean z10, Boolean bool) throws Exception {
        if (bool.booleanValue()) {
            Y3(str, str2, z10);
        } else {
            j.a("IAC tokenInfo is not prepared!!");
        }
    }

    @SuppressLint({"CheckResult"})
    private void S3() {
        z.just(1).subscribeOn(io.reactivex.schedulers.b.g()).filter(new c0()).flatMap(new d0(this)).observeOn(io.reactivex.schedulers.b.g()).subscribe(new e0(), new f0());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 S4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 T4(String str, String str2, boolean z10, Boolean bool) throws Exception {
        return bool.booleanValue() ? a4(str, str2, z10) : z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U4(String str, String str2, boolean z10, b0 b0Var) throws Exception {
        this.f55439d.i(str, str2, new c(z10, b0Var), z10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 V4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    private void V5(String str) {
        this.f55459x = this.f55440e.a(str, this.f55448m);
        this.f55460y = this.f55440e.j(str, this.f55448m);
        this.f55439d.a(this.f55448m);
        i.g().p(this.f55448m);
        i.g().s(this.f55439d);
        this.f55439d.m(this.f55460y.getToken());
        this.f55439d.b(this.mAccountContext.d().getCountryCode());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void W4(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 X4(String str, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
        }
        z<s<CanaryUserStatus>> h10 = this.f55439d.h(str, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return h10.doOnSubscribe(new l(aVar)).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).doOnNext(new z(this)).map(new a0()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    private void X5(String str, boolean z10) {
        List<HitTask> list = this.f55441f;
        if (list != null) {
            for (HitTask taskList : list) {
                for (Task next : taskList.getTaskList()) {
                    if (next.getTaskId().equals(str)) {
                        next.setShow(z10);
                    }
                }
            }
        }
        if (this.f55442g != null && !TextUtils.isEmpty(str)) {
            for (HitTask next2 : this.f55442g) {
                if (!CollectionUtils.isEmpty(next2.getTaskList())) {
                    for (Task next3 : next2.getTaskList()) {
                        if (!TextUtils.isEmpty(next3.getTaskId()) && next3.getTaskId().equals(str)) {
                            next3.setShow(z10);
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 Y4(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public void Y5(String str, String str2) {
        this.f55444i.put(str, str2);
        this.f55440e.f(this.f55444i);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z4(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 a5(List list, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
        }
        z<s<CanaryUserStatus>> o10 = this.f55439d.o(list, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return o10.doOnSubscribe(new l(aVar)).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).doOnNext(new b0(this)).map(new a0()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    /* access modifiers changed from: private */
    public void a6(String str, String str2) {
        this.f55443h.put(str, str2);
        this.f55440e.n(this.f55443h);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b5(io.reactivex.disposables.b bVar) throws Exception {
        S3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 c5(TokenInfo tokenInfo) throws Exception {
        Boolean bool;
        if (tokenInfo != null) {
            bool = Boolean.TRUE;
        } else {
            j.a("获取IAC tokenInfo 失败，appEnvironment是" + this.A);
            bool = Boolean.FALSE;
        }
        return z.just(bool);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d5(TokenInfo tokenInfo) throws Exception {
        this.f55460y = tokenInfo;
        if (tokenInfo != null) {
            this.f55439d.m(tokenInfo.getToken());
        }
        this.f55440e.s(this.A, this.f55448m, tokenInfo);
    }

    private String e4() {
        return this.f55440e.getAccountId();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 e5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f5(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
            DiscoverEntranceResult discoverEntranceResult = (DiscoverEntranceResult) sVar.a();
            if (discoverEntranceResult != null) {
                this.f55450o = discoverEntranceResult.getDiscoveryUrl();
                this.f55451p = discoverEntranceResult.isEntranceEnable();
                this.f55452q = discoverEntranceResult.isHasNewMessage();
                this.f55454s = discoverEntranceResult.getLastShowTime();
                this.f55456u = discoverEntranceResult.getNewMessageCount();
                this.f55455t = (discoverEntranceResult.getTestUser() == null || !discoverEntranceResult.getTestUser().booleanValue()) ? 0 : 1;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 h5(String str, long j10, int i10, Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return z.error((Throwable) new Exception("IAC server url is not prepared!!"));
        }
        z<s<DiscoverEntranceResult>> k10 = this.f55439d.k(str, j10, i10, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return k10.doOnSubscribe(new l(aVar)).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).doOnNext(new w(this)).map(new h0()).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).observeOn(com.tplink.libtpinappmessaging.utils.c.a());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 i5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 j5(Boolean bool) throws Exception {
        return bool.booleanValue() ? E5() : z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List k5(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) sVar.a();
            if (!(materialsResult == null || materialsResult.getHitTaskList() == null)) {
                return materialsResult.getHitTaskList();
            }
        }
        return new ArrayList();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l5(List list) throws Exception {
        j.b(C + " loadNotificationMessageList" + com.tplink.libtpinappmessaging.utils.f.f55640a.z(list));
        ArrayList arrayList = new ArrayList();
        for (HitTask next : this.f55442g) {
            if (!TextUtils.equals(next.getPushType(), HitTask.PushType.NOTIFICATION_WEB_PAGE) && !TextUtils.equals(next.getPushType(), HitTask.PushType.NOTIFICATION_MODAL)) {
                arrayList.add(next);
            }
        }
        arrayList.addAll(list);
        this.f55442g = arrayList;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m5(Throwable th2) throws Exception {
        j.b(C + " loadNotificationMessageList error: " + th2.getMessage());
        th2.printStackTrace();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 n5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 o5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? G5() : z.error((Throwable) new Exception("IAC tokenInfo is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p5(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) sVar.a();
            if (materialsResult != null && materialsResult.getHitTaskList() != null) {
                j.b(C + " loadOtherMessageList" + com.tplink.libtpinappmessaging.utils.f.f55640a.z(materialsResult));
                this.f55442g.clear();
                this.f55442g.addAll(materialsResult.getHitTaskList());
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 r5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void s5(s sVar) throws Exception {
        if (sVar != null) {
            M5(sVar.f().o("x-authorization-jwt"), sVar.f().o("x-authorization-jwt-ttl"));
            MaterialsResult materialsResult = (MaterialsResult) sVar.a();
            j.b("loadSplashMessageList" + com.tplink.libtpinappmessaging.utils.f.f55640a.z(materialsResult));
            if (materialsResult != null && materialsResult.getHitTaskList() != null) {
                this.f55441f.clear();
                this.f55441f.addAll(materialsResult.getHitTaskList());
                this.f55440e.q(this.f55448m, materialsResult);
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 u5(Boolean bool) throws Exception {
        if (!Boolean.TRUE.equals(bool)) {
            return z.error((Throwable) new Exception("IAC server url is not prepared!!"));
        }
        z<s<MaterialsResult>> n10 = this.f55439d.n(HitTask.PushType.SPLASH, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return n10.doOnSubscribe(new l(aVar)).doOnNext(new f(this)).map(new g()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void v5(io.reactivex.disposables.b bVar) throws Exception {
        R3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 w5(String str) throws Exception {
        Boolean bool;
        if (!TextUtils.isEmpty(str)) {
            bool = Boolean.TRUE;
        } else {
            j.a("获取IAC service Url 失败，appEnvironment是" + this.A);
            bool = Boolean.FALSE;
        }
        return z.just(bool);
    }

    private z<Boolean> x4() {
        return K.take(1).doOnSubscribe(new u0(this)).observeOn(io.reactivex.schedulers.b.d()).flatMap(new v0(this));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e0 x5(List list) throws Exception {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            HitTask hitTask = (HitTask) it2.next();
            if (HitTask.PushType.NOTIFICATION_MODAL.equals(hitTask.getPushType())) {
                arrayList.add(hitTask);
            }
        }
        return z.fromIterable(arrayList);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void y5(HitTask hitTask) throws Exception {
        List<Task> taskList = hitTask.getTaskList();
        if (taskList != null) {
            for (Task next : taskList) {
                if (!TextUtils.isEmpty(next.getMaterialId()) && !this.f55444i.containsKey(next.getMaterialId()) && next.getMaterial() != null && next.isShow()) {
                    X3(next.getMaterialId(), next.getMaterial().getImageUrl(), false);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ e0 z5(Boolean bool) throws Exception {
        return Boolean.TRUE.equals(bool) ? C4() ? J3() : K3() : z.error((Throwable) new Exception("IAC server url is not prepared!!"));
    }

    public boolean A4() {
        return this.f55451p;
    }

    public boolean B4() {
        return this.f55452q;
    }

    public z<Boolean> C5(String str, long j10, int i10, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = this.f55461z;
        }
        this.f55461z = str2;
        return I3().flatMap(new l0(this)).flatMap(new m0(this, str, j10, i10));
    }

    public boolean D4(String str) {
        return !this.f55446k.containsKey(str) || this.f55446k.get(str).intValue() != Integer.MAX_VALUE;
    }

    public z<List<HitTask>> D5() {
        return I3().flatMap(new b(this)).flatMap(new c(this));
    }

    public z<List<HitTask>> E5() {
        z<s<MaterialsResult>> n10 = this.f55439d.n("notification+webpage,notification+modal", C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return n10.doOnSubscribe(new l(aVar)).map(new j(this)).doOnNext(new k(this)).doOnError(new m()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    public void F3(dd.f fVar) {
        if (!this.f55457v.contains(fVar)) {
            this.f55457v.add(fVar);
        }
    }

    public z<Boolean> F5() {
        return I3().flatMap(new d(this)).flatMap(new e(this));
    }

    public boolean G3() {
        List<HitTask> hitTaskList;
        List<Task> taskList;
        MaterialsResult p10 = this.f55440e.p(this.f55448m);
        if (!(p10 == null || (hitTaskList = p10.getHitTaskList()) == null || hitTaskList.size() <= 0 || (taskList = hitTaskList.get(0).getTaskList()) == null)) {
            for (Task next : taskList) {
                if (next.getStartTime() == 0 && next.getEndTime() == 0) {
                    return true;
                }
                long currentTimeMillis = System.currentTimeMillis();
                if (next.getStartTime() <= currentTimeMillis && next.getEndTime() >= currentTimeMillis) {
                    return true;
                }
            }
        }
        return false;
    }

    public z<Boolean> G5() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f55458w.size(); i10++) {
            String str = this.f55458w.get(i10);
            if (!HitTask.PushType.SPLASH.equals(str)) {
                sb2.append(str);
                sb2.append(StringUtil.COMMA);
            }
        }
        String substring = sb2.length() != 0 ? sb2.substring(0, sb2.length() - 1) : "";
        if (substring.length() == 0) {
            return z.just(Boolean.TRUE);
        }
        z<s<MaterialsResult>> n10 = this.f55439d.n(substring, C4() ? null : this.f55461z);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return n10.doOnSubscribe(new l(aVar)).doOnNext(new j0(this)).map(new k0()).doOnError(new b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    public z<Boolean> H5() {
        return I3().flatMap(new h(this)).flatMap(new i(this));
    }

    public z<Boolean> I3() {
        Boolean bool;
        String str;
        if (this.A == null || (str = this.f55448m) == null || str.isEmpty()) {
            j.a("获取IAC service Url 失败，appEnvironment为空或者 mAccountId 为空");
            bool = Boolean.FALSE;
        } else {
            String str2 = this.f55459x;
            if (str2 == null || str2.isEmpty()) {
                return I5();
            }
            if (!this.f55459x.equals(this.f55440e.a(this.A, this.f55448m))) {
                return I5();
            }
            this.f55439d.g(this.f55459x);
            bool = Boolean.TRUE;
        }
        return z.just(bool);
    }

    public void J5() {
        s4().flatMap(new u()).doOnNext(new v(this)).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a())).subscribe();
    }

    public void K5() {
        this.f55457v.clear();
    }

    public boolean L3(String str) {
        loop0:
        for (HitTask next : this.f55442g) {
            if (Objects.equals(next.getPushType(), HitTask.PushType.RATING)) {
                for (Task next2 : next.getTaskList()) {
                    if (next2.getPageList().contains(str)) {
                        if (!next2.isShow() || (this.f55446k.containsKey(next2.getTaskId()) && this.f55446k.get(next2.getTaskId()).intValue() == Integer.MAX_VALUE)) {
                            break loop0;
                        }
                        long currentTimeMillis = System.currentTimeMillis();
                        if (next2.getStartTime() <= currentTimeMillis && next2.getEndTime() >= currentTimeMillis) {
                            return true;
                        }
                    }
                }
                continue;
            }
        }
        return false;
    }

    public void L5(dd.f fVar) {
        this.f55457v.remove(fVar);
    }

    public boolean M3(String str) {
        List<HitTask> list = this.f55442g;
        if (list != null && !list.isEmpty()) {
            for (HitTask next : this.f55442g) {
                if ((TextUtils.equals(next.getPushType(), HitTask.PushType.NOTIFICATION_MODAL) || TextUtils.equals(next.getPushType(), HitTask.PushType.NOTIFICATION_WEB_PAGE)) && !CollectionUtils.isEmpty(next.getTaskList())) {
                    for (Task taskId : next.getTaskList()) {
                        if (TextUtils.equals(taskId.getTaskId(), str)) {
                            return true;
                        }
                    }
                    continue;
                }
            }
        }
        return false;
    }

    public void N3() {
        this.f55440e.b();
        this.f55444i.clear();
        this.f55440e.f(this.f55444i);
    }

    public void N5(String str) {
        this.f55440e.i(str);
        this.f55439d.a(str);
        this.f55448m = str;
        V5(this.A);
    }

    public void O3(List<String> list) {
        for (String next : list) {
            this.f55440e.c(next);
            this.f55444i.remove(next);
        }
        this.f55440e.f(this.f55444i);
    }

    public void O5(String str) {
        this.A = str;
    }

    public void P3() {
        this.f55440e.m();
        this.f55443h.clear();
        this.f55440e.n(this.f55443h);
    }

    public void P5(String str) {
        this.f55461z = str;
    }

    public void Q3(List<String> list) {
        for (String next : list) {
            this.f55440e.l(next);
            this.f55443h.remove(next);
        }
        this.f55440e.n(this.f55443h);
    }

    public void Q5(boolean z10) {
        this.f55453r = z10;
    }

    public void R5(String str) {
        this.f55459x = str;
    }

    public void S5(Application application, String str, List<String> list, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(application.getCacheDir().getAbsolutePath());
        String str4 = File.separator;
        sb2.append(str4);
        sb2.append(D);
        String sb3 = sb2.toString();
        String str5 = application.getCacheDir().getAbsolutePath() + str4 + E;
        this.f55440e = new com.tplink.libtpinappmessaging.cache.e(application, sb3, str5);
        this.f55448m = e4();
        this.A = str;
        this.f55461z = str2;
        this.f55449n = str3;
        this.B = (u) this.mAccountContext.h().m(u.class);
        this.f55439d = new com.tplink.libtpinappmessaging.cloud.c((zc.a) this.f57358a.m(zc.a.class), sb3, str5);
        V5(str);
        this.f55444i = new ConcurrentHashMap();
        this.f55443h = new ConcurrentHashMap();
        this.f55445j = new ConcurrentHashMap();
        this.f55444i.putAll(this.f55440e.h());
        this.f55443h.putAll(this.f55440e.g());
        this.f55445j.putAll(this.f55440e.k());
        this.f55458w = list;
        H3();
    }

    public void T3(String str, String str2, int i10) {
        I3().flatMap(new a(this)).doOnNext(new g(str, str2, i10)).subscribe();
    }

    public void T5(int i10) {
        this.f55456u = i10;
    }

    public void U3(String str, String str2, int i10) {
        this.f55439d.i(str2, str, new f(i10), false);
    }

    public void U5(int i10) {
        this.f55455t = i10;
    }

    public z<com.tplink.libtpinappmessaging.model.c> V3(String str, String str2, int i10) {
        return I3().flatMap(new r(this)).flatMap(new s(this, str, str2, i10));
    }

    public z<com.tplink.libtpinappmessaging.model.c> W3(String str, String str2, int i10) {
        return z.create(new t(this, str2, str, i10));
    }

    public void W5(String str, int i10) {
        this.f55445j.put(str, Integer.valueOf(i10));
        this.f55440e.d(this.f55445j);
    }

    public void X3(String str, String str2, boolean z10) {
        I3().flatMap(new p(this)).doOnNext(new q(this, str, str2, z10)).subscribe();
    }

    public void Y3(String str, String str2, boolean z10) {
        this.f55439d.i(str2, str, new d(z10), z10);
    }

    public z<com.tplink.libtpinappmessaging.model.c> Z3(String str, String str2, boolean z10) {
        return I3().flatMap(new n0(this)).flatMap(new o0(this, str, str2, z10));
    }

    public void Z5(String str, int i10) {
        Map<String, Integer> map;
        int i11;
        int i12 = Integer.MAX_VALUE;
        if (!this.f55446k.containsKey(str)) {
            Map<String, Integer> map2 = this.f55446k;
            if (i10 > 1) {
                i12 = 1;
            }
            map2.put(str, Integer.valueOf(i12));
            return;
        }
        if (this.f55446k.get(str).intValue() >= i10 - 1) {
            map = this.f55446k;
            i11 = Integer.MAX_VALUE;
        } else {
            map = this.f55446k;
            i11 = Integer.valueOf(map.get(str).intValue() + 1);
        }
        map.put(str, i11);
    }

    public z<com.tplink.libtpinappmessaging.model.c> a4(String str, String str2, boolean z10) {
        return z.create(new t0(this, str2, str, z10));
    }

    public String b4() {
        return this.f55448m;
    }

    public void b6(String str) {
        I3().flatMap(new p0(this)).flatMap(new q0(this, str)).subscribe();
    }

    public String c4() {
        return this.A;
    }

    public void clear() {
        this.f55440e.clear(this.f55448m);
        this.f55439d.clear();
        this.f55448m = "";
        this.f55441f.clear();
        this.f55442g.clear();
    }

    public Map<String, Integer> d4() {
        return this.f55445j;
    }

    public Map<String, String> f4() {
        return this.f55444i;
    }

    public Map<String, String> g4() {
        return this.f55443h;
    }

    public z<CanaryUserStatus> h4(String str) {
        return I3().flatMap(new x(this)).flatMap(new y(this, str));
    }

    public z<CanaryUserStatus> i4(String str, String str2, String str3) {
        z<CanaryUserStatus> f10 = this.f55439d.f(str, str2, this.f55449n, str3);
        io.reactivex.disposables.a aVar = this.f55447l;
        Objects.requireNonNull(aVar);
        return f10.doOnSubscribe(new l(aVar)).doOnError(new com.tplink.libtpinappmessaging.cloud.b()).subscribeOn(io.reactivex.schedulers.b.b(cd.a.a()));
    }

    public z<CanaryUserStatus> j4(List<String> list) {
        return I3().flatMap(new g0(this)).flatMap(new i0(this, list));
    }

    public String k4() {
        return this.f55461z;
    }

    public String l4() {
        return this.f55450o;
    }

    public List<dd.f> m4() {
        return this.f55457v;
    }

    public String n4(String str) {
        return G + str;
    }

    public String o4() {
        return this.f55459x;
    }

    public z<String> p4(String str) {
        AppServiceUrlParams appServiceUrlParams = new AppServiceUrlParams();
        appServiceUrlParams.setServiceIds(Collections.singletonList(n4(str)));
        appServiceUrlParams.setAccountId(this.f55448m);
        return this.B.m(this.mAccountContext.g(), appServiceUrlParams).flatMap(new a()).subscribeOn(io.reactivex.schedulers.b.e());
    }

    public long q4() {
        return this.f55454s;
    }

    public int r4() {
        return this.f55456u;
    }

    public z<List<HitTask>> s4() {
        return z.just(this.f55442g);
    }

    public List<String> t4() {
        return this.f55458w;
    }

    public List<HitTask> u4() {
        return this.f55441f;
    }

    public int v4() {
        return this.f55455t;
    }

    public String w4() {
        TokenInfo tokenInfo = this.f55460y;
        return tokenInfo != null ? tokenInfo.getToken() : "";
    }

    public z<TokenInfo> y4() {
        return this.f55439d.j(this.f55461z).subscribeOn(io.reactivex.schedulers.b.e()).doOnNext(new r0(this));
    }

    public boolean z4() {
        return this.f55453r;
    }
}
