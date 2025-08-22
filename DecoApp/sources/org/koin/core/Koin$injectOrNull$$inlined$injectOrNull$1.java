package org.koin.core;

import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.Nullable;
import org.koin.core.scope.Scope;
import sp.b;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;", "org/koin/core/scope/Scope$injectOrNull$1"}, k = 3, mv = {1, 1, 15})
public final class Koin$injectOrNull$$inlined$injectOrNull$1 extends Lambda implements a<T> {
    final /* synthetic */ a $parameters;
    final /* synthetic */ up.a $qualifier;
    final /* synthetic */ Scope this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Koin$injectOrNull$$inlined$injectOrNull$1(Scope scope, up.a aVar, a aVar2) {
        super(0);
        this.this$0 = scope;
        this.$qualifier = aVar;
        this.$parameters = aVar2;
    }

    @Nullable
    public final T invoke() {
        Class<Object> cls = Object.class;
        Scope scope = this.this$0;
        up.a aVar = this.$qualifier;
        a aVar2 = this.$parameters;
        try {
            f0.y(4, "T?");
            return scope.t(n0.d(cls), aVar, aVar2);
        } catch (Exception unused) {
            b b10 = KoinApplication.f103498c.b();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't get instance for ");
            f0.y(4, "T?");
            sb2.append(xp.a.a(n0.d(cls)));
            b10.b(sb2.toString());
            return null;
        }
    }
}
