package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.apps.network.manager.repo.n1;
import com.tplink.cloud.define.CloudException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.subjects.CompletableSubject;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001aB\u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0000 \u0004*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00030\u0003 \u0004* \u0012\u001a\b\u0001\u0012\u0016\u0012\u0004\u0012\u00020\u0000 \u0004*\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/network/manager/repo/n1;", "connectPreference", "Lio/reactivex/e0;", "Lcom/tplink/apps/extensions/resource/k;", "kotlin.jvm.PlatformType", "c", "(Lcom/tplink/apps/network/manager/repo/n1;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$preConnectCloudAndLocalNetwork$1 extends Lambda implements l<n1, e0<? extends k<n1>>> {
    final /* synthetic */ CompletableSubject $preConnectResultSubject;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$preConnectCloudAndLocalNetwork$1(GenericNetworkManager genericNetworkManager, CompletableSubject completableSubject) {
        super(1);
        this.this$0 = genericNetworkManager;
        this.$preConnectResultSubject = completableSubject;
    }

    /* access modifiers changed from: private */
    public static final k d(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final k f(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (k) lVar.invoke(obj);
    }

    /* renamed from: c */
    public final e0<? extends k<n1>> invoke(@NotNull final n1 n1Var) {
        f0.p(n1Var, "connectPreference");
        GenericNetwork k10 = n1Var.k();
        if (this.this$0.f44325j.get() != null) {
            k10 = (GenericNetwork) this.this$0.f44325j.get();
        }
        if (k10 != null) {
            GenericDevice p10 = k10.p();
            boolean z10 = false;
            if (p10 != null && p10.hasCloudData()) {
                z10 = true;
            }
            if (!z10) {
                return f0.g(k10, this.this$0.f44325j.get()) ? this.$preConnectResultSubject.o(z.just(k.f29754e.g(n1Var))).onErrorReturn(new j1(new l<Throwable, k<n1>>() {
                    /* renamed from: a */
                    public final k<n1> invoke(@NotNull Throwable th2) {
                        f0.p(th2, "it");
                        return k.f29754e.b(n1Var, th2);
                    }
                })) : this.this$0.i5(k10).c().o(z.just(k.f29754e.g(n1Var))).onErrorReturn(new k1(new l<Throwable, k<n1>>() {
                    /* renamed from: a */
                    public final k<n1> invoke(@NotNull Throwable th2) {
                        f0.p(th2, "it");
                        return k.f29754e.b(n1Var, th2);
                    }
                }));
            }
        }
        return z.just(k.f29754e.b(n1Var, new CloudException()));
    }
}
