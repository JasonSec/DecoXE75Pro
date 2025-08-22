package com.tplink.apps.data.security.homeshield.repository;

import androidx.lifecycle.f0;
import gm.l;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Pair;", "", "it", "kotlin.jvm.PlatformType", "a", "(Lkotlin/Pair;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 7, 1})
final class AntivirusIntegratedCloudRepository$checkFSecurePpState$1 extends Lambda implements l<Pair<? extends Boolean, ? extends Boolean>, Boolean> {
    final /* synthetic */ AntivirusIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AntivirusIntegratedCloudRepository$checkFSecurePpState$1(AntivirusIntegratedCloudRepository antivirusIntegratedCloudRepository) {
        super(1);
        this.this$0 = antivirusIntegratedCloudRepository;
    }

    /* renamed from: a */
    public final Boolean invoke(@NotNull Pair<Boolean, Boolean> pair) {
        Pair pair2;
        f0<Pair<Boolean, Boolean>> f0Var;
        kotlin.jvm.internal.f0.p(pair, "it");
        if (pair.getFirst().booleanValue()) {
            f0Var = this.this$0.P1();
            pair2 = new Pair(Boolean.TRUE, pair.getSecond());
        } else {
            f0Var = this.this$0.P1();
            pair2 = new Pair(Boolean.TRUE, null);
        }
        f0Var.n(pair2);
        return pair.getFirst();
    }
}
