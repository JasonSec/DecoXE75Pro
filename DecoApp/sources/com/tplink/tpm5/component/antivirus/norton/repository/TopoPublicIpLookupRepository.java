package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.apps.data.security.norton.model.k;
import com.tplink.apps.data.security.norton.repository.PublicIpLookupCloudRepository;
import com.tplink.libtpnetwork.mesh.context.c;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import mb.d;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00072\u00020\u0001:\u0001\u000bB\u0019\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0018\u0010\u0019J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoPublicIpLookupRepository;", "Lcom/tplink/apps/data/security/norton/repository/PublicIpLookupCloudRepository;", "", "b", "Lcom/tplink/apps/data/security/norton/model/k;", "history", "Lio/reactivex/a;", "e", "Lio/reactivex/z;", "c", "", "a", "Lcom/tplink/libtpnetwork/mesh/context/c;", "Lcom/tplink/libtpnetwork/mesh/context/c;", "networkContext", "Lmb/d;", "Lmb/d;", "accountContext", "Lcom/tplink/tpm5/component/antivirus/norton/repository/d;", "d", "Lkotlin/p;", "m", "()Lcom/tplink/tpm5/component/antivirus/norton/repository/d;", "publicIpLookupHistoryRepository", "<init>", "(Lcom/tplink/libtpnetwork/mesh/context/c;Lmb/d;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class TopoPublicIpLookupRepository extends PublicIpLookupCloudRepository {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f59826e = new a((u) null);

    /* renamed from: f  reason: collision with root package name */
    public static final int f59827f = 20;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final c f59828b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final d f59829c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final p f59830d = r.a(new TopoPublicIpLookupRepository$publicIpLookupHistoryRepository$2(this));

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/TopoPublicIpLookupRepository$a;", "", "", "HISTORY_LIMIT_NUM", "I", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @javax.inject.Inject
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public TopoPublicIpLookupRepository(@org.jetbrains.annotations.NotNull com.tplink.libtpnetwork.mesh.context.c r3, @org.jetbrains.annotations.NotNull mb.d r4) {
        /*
            r2 = this;
            java.lang.String r0 = "networkContext"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "accountContext"
            kotlin.jvm.internal.f0.p(r4, r0)
            kb.b r0 = r4.h()
            java.lang.Class<lb.l> r1 = lb.l.class
            java.lang.Object r0 = r0.m(r1)
            java.lang.String r1 = "accountContext.cloudClie…tworkToolApi::class.java)"
            kotlin.jvm.internal.f0.o(r0, r1)
            lb.l r0 = (lb.l) r0
            r2.<init>(r0)
            r2.f59828b = r3
            r2.f59829c = r4
            com.tplink.tpm5.component.antivirus.norton.repository.TopoPublicIpLookupRepository$publicIpLookupHistoryRepository$2 r3 = new com.tplink.tpm5.component.antivirus.norton.repository.TopoPublicIpLookupRepository$publicIpLookupHistoryRepository$2
            r3.<init>(r2)
            kotlin.p r3 = kotlin.r.a(r3)
            r2.f59830d = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.antivirus.norton.repository.TopoPublicIpLookupRepository.<init>(com.tplink.libtpnetwork.mesh.context.c, mb.d):void");
    }

    private final d m() {
        Object value = this.f59830d.getValue();
        f0.o(value, "<get-publicIpLookupHistoryRepository>(...)");
        return (d) value;
    }

    /* access modifiers changed from: private */
    public static final d1 n(TopoPublicIpLookupRepository topoPublicIpLookupRepository, k kVar) {
        f0.p(topoPublicIpLookupRepository, "this$0");
        f0.p(kVar, "$history");
        topoPublicIpLookupRepository.m().f(kVar);
        return d1.f92397a;
    }

    public int a() {
        return 20;
    }

    @NotNull
    public String b() {
        String m10 = this.f59829c.i().m();
        f0.o(m10, "accountContext.cloudEnvironment.host");
        return m10;
    }

    @NotNull
    public z<k> c() {
        return m().e();
    }

    @NotNull
    public io.reactivex.a e(@NotNull k kVar) {
        f0.p(kVar, "history");
        io.reactivex.a W = io.reactivex.a.W(new s(this, kVar));
        f0.o(W, "fromCallable {\n         …istory(history)\n        }");
        return W;
    }
}
