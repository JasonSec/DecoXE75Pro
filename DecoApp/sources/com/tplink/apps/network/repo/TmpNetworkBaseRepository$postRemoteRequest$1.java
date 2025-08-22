package com.tplink.apps.network.repo;

import com.tplink.apps.network.tmp.exception.TMPException;
import gm.l;
import io.reactivex.e0;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00018\u00018\u0001 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00018\u00018\u0001\u0018\u00010\u00060\u0006\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\b\b\u0002\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"P", "R", "Lcom/tplink/apps/network/tmp/v;", "T", "", "throwable", "Lio/reactivex/e0;", "kotlin.jvm.PlatformType", "a", "(Ljava/lang/Throwable;)Lio/reactivex/e0;"}, k = 3, mv = {1, 7, 1})
final class TmpNetworkBaseRepository$postRemoteRequest$1 extends Lambda implements l<Throwable, e0<? extends R>> {

    /* renamed from: a  reason: collision with root package name */
    public static final TmpNetworkBaseRepository$postRemoteRequest$1 f44665a = new TmpNetworkBaseRepository$postRemoteRequest$1();

    TmpNetworkBaseRepository$postRemoteRequest$1() {
        super(1);
    }

    /* renamed from: a */
    public final e0<? extends R> invoke(@NotNull Throwable th2) {
        f0.p(th2, "throwable");
        return TMPException.Companion.a(th2) ? z.empty() : z.error(th2);
    }
}
