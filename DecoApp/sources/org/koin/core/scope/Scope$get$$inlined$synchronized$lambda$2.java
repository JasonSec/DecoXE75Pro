package org.koin.core.scope;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.d;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;", "org/koin/core/scope/Scope$get$2$1"}, k = 3, mv = {1, 1, 15})
final class Scope$get$$inlined$synchronized$lambda$2 extends Lambda implements a<T> {
    final /* synthetic */ Class $clazz$inlined;
    final /* synthetic */ d $kClass;
    final /* synthetic */ a $parameters$inlined;
    final /* synthetic */ up.a $qualifier$inlined;
    final /* synthetic */ Scope this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    Scope$get$$inlined$synchronized$lambda$2(d dVar, Scope scope, Class cls, up.a aVar, a aVar2) {
        super(0);
        this.$kClass = dVar;
        this.this$0 = scope;
        this.$clazz$inlined = cls;
        this.$qualifier$inlined = aVar;
        this.$parameters$inlined = aVar2;
    }

    public final T invoke() {
        return this.this$0.X(this.$qualifier$inlined, this.$kClass, this.$parameters$inlined);
    }
}
