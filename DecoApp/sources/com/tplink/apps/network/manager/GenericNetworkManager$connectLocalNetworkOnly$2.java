package com.tplink.apps.network.manager;

import com.tplink.apps.network.manager.exception.NetworkConnectException;
import com.tplink.apps.network.manager.model.GenericNetwork;
import gm.l;
import io.reactivex.g;
import io.reactivex.subjects.CompletableSubject;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "preConnect", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "b", "(Ljava/lang/Boolean;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$connectLocalNetworkOnly$2 extends Lambda implements l<Boolean, g> {
    final /* synthetic */ Map<String, GenericNetwork> $accountNetworkMap;
    final /* synthetic */ Throwable $cloudLoginException;
    final /* synthetic */ String $filterDeviceKey;
    final /* synthetic */ CompletableSubject $preConnectResultSubject;
    final /* synthetic */ GenericNetworkManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GenericNetworkManager$connectLocalNetworkOnly$2(CompletableSubject completableSubject, GenericNetworkManager genericNetworkManager, Map<String, GenericNetwork> map, String str, Throwable th2) {
        super(1);
        this.$preConnectResultSubject = completableSubject;
        this.this$0 = genericNetworkManager;
        this.$accountNetworkMap = map;
        this.$filterDeviceKey = str;
        this.$cloudLoginException = th2;
    }

    /* access modifiers changed from: private */
    public static final g c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final g invoke(@NotNull Boolean bool) {
        f0.p(bool, "preConnect");
        if (!bool.booleanValue()) {
            return this.this$0.q4(this.$accountNetworkMap, (String) null, this.$filterDeviceKey, this.$cloudLoginException, (Object) null);
        }
        CompletableSubject completableSubject = this.$preConnectResultSubject;
        final GenericNetworkManager genericNetworkManager = this.this$0;
        final Map<String, GenericNetwork> map = this.$accountNetworkMap;
        final String str = this.$filterDeviceKey;
        final Throwable th2 = this.$cloudLoginException;
        return completableSubject.u0(new h1(new l<Throwable, g>() {
            /* renamed from: a */
            public final g invoke(@NotNull Throwable th2) {
                f0.p(th2, "it");
                return genericNetworkManager.q4(map, (String) null, str, th2, th2 instanceof NetworkConnectException ? ((NetworkConnectException) th2).getTag() : null);
            }
        }));
    }
}
