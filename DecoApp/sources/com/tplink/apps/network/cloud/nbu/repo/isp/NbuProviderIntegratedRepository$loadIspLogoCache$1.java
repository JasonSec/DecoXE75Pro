package com.tplink.apps.network.cloud.nbu.repo.isp;

import com.tplink.cloud.context.TCAccountBean;
import ga.a;
import ga.b;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "s", "Lio/reactivex/e0;", "Lga/a;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/String;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class NbuProviderIntegratedRepository$loadIspLogoCache$1 extends Lambda implements l<String, e0<? extends a>> {
    final /* synthetic */ String $networkId;
    final /* synthetic */ NbuProviderIntegratedRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    NbuProviderIntegratedRepository$loadIspLogoCache$1(NbuProviderIntegratedRepository nbuProviderIntegratedRepository, String str) {
        super(1);
        this.this$0 = nbuProviderIntegratedRepository;
        this.$networkId = str;
    }

    /* access modifiers changed from: private */
    public static final a c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (a) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final e0<? extends a> invoke(@Nullable String str) {
        String str2;
        a aVar = this.this$0.f43999g.containsKey(str) ? (a) this.this$0.f43999g.get(this.$networkId) : null;
        TCAccountBean d10 = this.this$0.mAccountContext.d();
        if (d10 == null) {
            aVar = new a((String) null, (String) null, (String) null, 0, 15, (u) null);
            str2 = null;
        } else {
            str2 = d10.getCloudUserName();
            if (str2 == null || str2.length() == 0) {
                aVar = new a((String) null, (String) null, (String) null, 0, 15, (u) null);
            }
        }
        if (aVar != null) {
            return z.just(aVar);
        }
        z N1 = this.this$0.B2(str2 + '_' + str2, "ispLogoInfo", "ispLogoInfoBean", b.class).F(new b((HashMap) null, 1, (u) null)).N1();
        final NbuProviderIntegratedRepository nbuProviderIntegratedRepository = this.this$0;
        final String str3 = this.$networkId;
        return N1.map(new n(new l<b, a>() {
            /* renamed from: a */
            public final a invoke(@NotNull b bVar) {
                f0.p(bVar, "ispLogoInfoBean");
                nbuProviderIntegratedRepository.f43999g.clear();
                nbuProviderIntegratedRepository.f43999g.putAll(bVar.d());
                a aVar = (a) nbuProviderIntegratedRepository.f43999g.get(str3);
                return aVar == null ? new a((String) null, (String) null, (String) null, 0, 15, (u) null) : aVar;
            }
        }));
    }
}
