package org.koin.core.scope;

import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import tp.a;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "it", "invoke", "(Lorg/koin/core/scope/Scope;Ltp/a;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 4, 0})
public final class Scope$declare$definition$2 extends Lambda implements p<Scope, a, T> {
    final /* synthetic */ Object $instance;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Scope$declare$definition$2(Object obj) {
        super(2);
        this.$instance = obj;
    }

    public final T invoke(@NotNull Scope scope, @NotNull a aVar) {
        f0.q(scope, "$this$createScoped");
        f0.q(aVar, "it");
        return this.$instance;
    }
}
