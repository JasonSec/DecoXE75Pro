package com.tplink.apps.network.manager;

import com.tplink.apps.extensions.resource.k;
import com.tplink.tpresourceupdate.b;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/apps/extensions/resource/k;", "", "resource", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/extensions/resource/k;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class GenericNetworkManager$loginNetwork$1 extends Lambda implements l<k<Boolean>, g> {

    /* renamed from: a  reason: collision with root package name */
    public static final GenericNetworkManager$loginNetwork$1 f44335a = new GenericNetworkManager$loginNetwork$1();

    GenericNetworkManager$loginNetwork$1() {
        super(1);
    }

    /* renamed from: a */
    public final g invoke(@NotNull k<Boolean> kVar) {
        f0.p(kVar, b.f79972i);
        return kVar.g() ? a.T(kVar.d()) : a.w();
    }
}
