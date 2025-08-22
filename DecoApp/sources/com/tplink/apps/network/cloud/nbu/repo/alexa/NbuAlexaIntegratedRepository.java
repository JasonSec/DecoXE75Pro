package com.tplink.apps.network.cloud.nbu.repo.alexa;

import ae.c;
import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.nbu.bean.alexa.AccountLinkStatusResult;
import com.tplink.nbu.bean.alexa.ActivateParams;
import gm.l;
import io.reactivex.schedulers.b;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0016R\u001b\u0010\u0011\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006!"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/alexa/NbuAlexaIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/alexa/b;", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/alexa/AccountLinkStatusResult;", "Y1", "Lcom/tplink/nbu/bean/alexa/ActivateParams;", "params", "Lio/reactivex/a;", "P1", "Landroidx/lifecycle/f0;", "Y", "Lae/c;", "e", "Lkotlin/p;", "O2", "()Lae/c;", "mAlexaApi", "f", "Landroidx/lifecycle/f0;", "mAccountLinkStatusData", "", "g", "Ljava/lang/String;", "mNbuAlexaCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "h", "a", "cloud_release"}, k = 1, mv = {1, 7, 1})
public class NbuAlexaIntegratedRepository extends AbstractNbuCloudStoreRepository implements b {
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final a f43868h = new a((u) null);
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f43869i = "nbu_alexa_cloud_url";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final p f43870e = r.a(new NbuAlexaIntegratedRepository$mAlexaApi$2(this));
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final f0<AccountLinkStatusResult> f43871f = new f0<>();
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final String f43872g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/alexa/NbuAlexaIntegratedRepository$a;", "", "", "NBU_ALEXA_CLOUD_URL", "Ljava/lang/String;", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuAlexaIntegratedRepository(@NotNull d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudCacheStore");
        String str = this.mAccountContext.i().i().get(f43869i);
        this.f43872g = (String) (str == null ? "" : str);
    }

    /* access modifiers changed from: private */
    public static final void N2(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final c O2() {
        Object value = this.f43870e.getValue();
        kotlin.jvm.internal.f0.o(value, "<get-mAlexaApi>(...)");
        return (c) value;
    }

    @NotNull
    public io.reactivex.a P1(@NotNull ActivateParams activateParams) {
        kotlin.jvm.internal.f0.p(activateParams, "params");
        io.reactivex.a N0 = O2().a(this.f43872g, activateParams).N0(b.d());
        kotlin.jvm.internal.f0.o(N0, "mAlexaApi.activateSkillW…scribeOn(Schedulers.io())");
        return N0;
    }

    @NotNull
    public f0<AccountLinkStatusResult> Y() {
        return this.f43871f;
    }

    @NotNull
    public z<AccountLinkStatusResult> Y1() {
        z<AccountLinkStatusResult> subscribeOn = O2().b(this.f43872g).doOnNext(new a(new NbuAlexaIntegratedRepository$getAccountLinkStatus$1(this))).subscribeOn(b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getAccountL…On(Schedulers.io())\n    }");
        return subscribeOn;
    }
}
