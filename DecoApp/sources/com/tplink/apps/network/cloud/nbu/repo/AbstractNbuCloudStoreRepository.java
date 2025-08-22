package com.tplink.apps.network.cloud.nbu.repo;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.Gson;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.basic.model.account.AccountCacheInfo;
import com.tplink.apps.network.cloud.basic.repo.a;
import com.tplink.apps.network.cloud.basic.repo.account.TcAccountIntegratedRepository;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.AbstractNbuCloudRepository;
import com.tplink.nbu.https.u;
import io.reactivex.q;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010'\u001a\u00020\"¢\u0006\u0004\b*\u0010+B!\b\u0016\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010'\u001a\u00020\"¢\u0006\u0004\b*\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016JB\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u0004\b\u0000\u0010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bH\u0004JF\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\r\"\u0004\b\u0000\u0010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0004J=\u0010\u0012\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J&\u0010\u0014\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0004J)\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u001f\u0010\u0018J-\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0016\u001a\u00028\u0000H\u0004¢\u0006\u0004\b \u0010\u001bJ'\u0010!\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001c\u001a\u00028\u0000H\u0004¢\u0006\u0004\b!\u0010\u001eR\u001a\u0010'\u001a\u00020\"8\u0004X\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006/"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/nbu/AbstractNbuCloudRepository;", "", "s2", "Lkotlin/d1;", "x2", "R", "", "accountKey", "moduleTag", "extrasTag", "Ljava/lang/Class;", "resultTypeClass", "Lio/reactivex/q;", "B2", "", "C2", "result", "H2", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "z2", "tag", "defaultValue", "F2", "(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;", "Lio/reactivex/z;", "G2", "(Ljava/lang/String;Ljava/lang/Object;)Lio/reactivex/z;", "info", "J2", "(Ljava/lang/String;Ljava/lang/Object;)V", "D2", "E2", "I2", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "d", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "A2", "()Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudCacheStore", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "Lcom/tplink/nbu/https/u;", "listener", "(Lmb/d;Lcom/tplink/nbu/https/u;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "cloud_release"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractNbuCloudStoreRepository extends AbstractNbuCloudRepository {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final a f43830d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AbstractNbuCloudStoreRepository(@NotNull d dVar, @NotNull a aVar) {
        super(dVar);
        f0.p(dVar, "accountContext");
        f0.p(aVar, "cloudCacheStore");
        this.f43830d = aVar;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AbstractNbuCloudStoreRepository(@NotNull d dVar, @NotNull u uVar, @NotNull a aVar) {
        super(dVar, uVar);
        f0.p(dVar, "accountContext");
        f0.p(uVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f0.p(aVar, "cloudCacheStore");
        this.f43830d = aVar;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final a A2() {
        return this.f43830d;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> q<R> B2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Class<R> cls) {
        return this.f43830d.h(str, str2, str3, cls);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> q<List<R>> C2(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull Class<R> cls) {
        f0.p(cls, "resultTypeClass");
        return this.f43830d.j(str, str2, str3, cls);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final <R> R D2(@Nullable String str, R r10) {
        return this.f43830d.d(str, r10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> z<R> E2(@Nullable String str, R r10) {
        return this.f43830d.b(str, r10);
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final <R> R F2(@Nullable String str, R r10) {
        return this.f43830d.a(str, r10);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final <R> z<R> G2(@Nullable String str, R r10) {
        return this.f43830d.f(str, r10);
    }

    /* access modifiers changed from: protected */
    public final <R> void H2(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable R r10) {
        if (r10 != null && str != null && str2 != null && str3 != null) {
            this.f43830d.k(str, str2, str3, r10);
        }
    }

    /* access modifiers changed from: protected */
    public final <R> void I2(@Nullable String str, R r10) {
        this.f43830d.c(str, r10);
    }

    /* access modifiers changed from: protected */
    public final <R> void J2(@Nullable String str, R r10) {
        this.f43830d.e(str, r10);
    }

    public boolean s2() {
        return true;
    }

    public void x2() {
        com.tplink.libtputility.security.a g10 = this.f43830d.g();
        if (this.mAccountContext.d() != null && g10 != null) {
            String cloudUserName = this.mAccountContext.d().getCloudUserName();
            TCAccountBean d10 = AppCloudNetworkService.k().d();
            if (!f0.g(cloudUserName, d10 != null ? d10.getCloudUserName() : null)) {
                String c10 = TcAccountIntegratedRepository.f43623e.c();
                Gson a10 = b.a();
                TCAccountBean d11 = this.mAccountContext.d();
                f0.o(d11, "mAccountContext.account");
                J2(c10, a10.z(new AccountCacheInfo(d11, g10)));
            }
        }
    }

    /* access modifiers changed from: protected */
    public final void z2(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        if (str != null && str2 != null && str3 != null) {
            this.f43830d.i(str, str2, str3);
        }
    }
}
