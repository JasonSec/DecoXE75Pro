package com.tplink.tpm5.component.account.accessibility;

import com.tplink.libtpnetwork.persistence.datastore.AppDataStoreDAO;
import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import p001if.a;
import rd.b;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lif/a;", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lif/a;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AccessibilityManager$saveLocalAccessibilityInfo$1 extends Lambda implements l<a, g> {
    final /* synthetic */ l<a, d1> $action;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AccessibilityManager$saveLocalAccessibilityInfo$1(l<? super a, d1> lVar) {
        super(1);
        this.$action = lVar;
    }

    /* renamed from: a */
    public final g invoke(@NotNull a aVar) {
        f0.p(aVar, "it");
        this.$action.invoke(aVar);
        return AppDataStoreDAO.A().J0(b.a().z(aVar));
    }
}
