package org.koin.android.ext.koin;

import android.app.Application;
import android.content.Context;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.Scope;
import tp.a;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lorg/koin/core/scope/Scope;", "Ltp/a;", "it", "Landroid/app/Application;", "a", "(Lorg/koin/core/scope/Scope;Ltp/a;)Landroid/app/Application;"}, k = 3, mv = {1, 4, 0})
final class KoinExtKt$androidContext$2 extends Lambda implements p<Scope, a, Application> {
    final /* synthetic */ Context $androidContext;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    KoinExtKt$androidContext$2(Context context) {
        super(2);
        this.$androidContext = context;
    }

    @NotNull
    /* renamed from: a */
    public final Application invoke(@NotNull Scope scope, @NotNull a aVar) {
        f0.q(scope, "$receiver");
        f0.q(aVar, "it");
        return (Application) this.$androidContext;
    }
}
