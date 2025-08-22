package com.tplink.apps.network.manager.repo;

import android.content.Context;
import android.net.Network;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.apps.network.tdp.bean.TDPGenericDevice;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001aZ\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003 \u0006*,\u0012&\b\u0001\u0012\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005 \u0006*\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "enableTDP", "Lio/reactivex/e0;", "", "", "Lcom/tplink/apps/network/tdp/bean/TDPGenericDevice;", "kotlin.jvm.PlatformType", "c", "(Ljava/lang/Boolean;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class AbstractNetworkLocalRepository$refreshLocalNetworks$2 extends Lambda implements l<Boolean, e0<? extends Map<String, ? extends TDPGenericDevice>>> {
    final /* synthetic */ String $accountKey;
    final /* synthetic */ Context $context;
    final /* synthetic */ AbstractNetworkLocalRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbstractNetworkLocalRepository$refreshLocalNetworks$2(AbstractNetworkLocalRepository abstractNetworkLocalRepository, Context context, String str) {
        super(1);
        this.this$0 = abstractNetworkLocalRepository;
        this.$context = context;
        this.$accountKey = str;
    }

    /* access modifiers changed from: private */
    public static final String d(String str) {
        return str;
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends Map<String, TDPGenericDevice>> invoke(@NotNull Boolean bool) {
        f0.p(bool, "enableTDP");
        if (!bool.booleanValue()) {
            return z.just(this.this$0.V());
        }
        this.this$0.W().Z(new h1(this.$accountKey));
        z v02 = TDPNetworkService.v0(this.this$0.W(), this.$context, this.this$0.U(), 5, 500, 1000, (String) null, (Network) null, 96, (Object) null);
        final AbstractNetworkLocalRepository abstractNetworkLocalRepository = this.this$0;
        return v02.doOnNext(new i1(new l<Map<String, ? extends TDPGenericDevice>, d1>() {
            public final void a(Map<String, ? extends TDPGenericDevice> map) {
                abstractNetworkLocalRepository.V().clear();
                Map<String, TDPGenericDevice> V = abstractNetworkLocalRepository.V();
                f0.o(map, "it");
                V.putAll(map);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Map) obj);
                return d1.f92397a;
            }
        }));
    }
}
