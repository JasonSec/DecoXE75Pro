package org.koin.core;

import androidx.exifinterface.media.ExifInterface;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.koin.core.scope.Scope;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0005\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0006\b\u0000\u0010\u0001\u0018\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;", "org/koin/core/scope/Scope$inject$1", "org/koin/core/KoinComponentKt$inject$$inlined$inject$1"}, k = 3, mv = {1, 1, 15})
public final class KoinComponentKt$inject$$inlined$inject$2 extends Lambda implements a<T> {
    final /* synthetic */ a $parameters;
    final /* synthetic */ up.a $qualifier;
    final /* synthetic */ Scope this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public KoinComponentKt$inject$$inlined$inject$2(Scope scope, up.a aVar, a aVar2) {
        super(0);
        this.this$0 = scope;
        this.$qualifier = aVar;
        this.$parameters = aVar2;
    }

    public final T invoke() {
        Scope scope = this.this$0;
        up.a aVar = this.$qualifier;
        a aVar2 = this.$parameters;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return scope.t(n0.d(Object.class), aVar, aVar2);
    }
}
