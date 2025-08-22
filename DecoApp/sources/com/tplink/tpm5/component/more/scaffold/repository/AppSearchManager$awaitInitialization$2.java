package com.tplink.tpm5.component.more.scaffold.repository;

import gm.p;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.a;
import kotlin.d0;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H@"}, d2 = {"", "it", "<anonymous>"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "com.tplink.tpm5.component.more.scaffold.repository.AppSearchManager$awaitInitialization$2", f = "AppSearchManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AppSearchManager$awaitInitialization$2 extends SuspendLambda implements p<Boolean, c<? super Boolean>, Object> {
    /* synthetic */ boolean Z$0;
    int label;

    AppSearchManager$awaitInitialization$2(c<? super AppSearchManager$awaitInitialization$2> cVar) {
        super(2, cVar);
    }

    @Nullable
    public final Object a(boolean z10, @Nullable c<? super Boolean> cVar) {
        return ((AppSearchManager$awaitInitialization$2) create(Boolean.valueOf(z10), cVar)).invokeSuspend(d1.f92397a);
    }

    @NotNull
    public final c<d1> create(@Nullable Object obj, @NotNull c<?> cVar) {
        AppSearchManager$awaitInitialization$2 appSearchManager$awaitInitialization$2 = new AppSearchManager$awaitInitialization$2(cVar);
        appSearchManager$awaitInitialization$2.Z$0 = ((Boolean) obj).booleanValue();
        return appSearchManager$awaitInitialization$2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return a(((Boolean) obj).booleanValue(), (c) obj2);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = b.h();
        if (this.label == 0) {
            d0.n(obj);
            return a.a(this.Z$0);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
