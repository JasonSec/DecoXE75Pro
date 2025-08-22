package com.tplink.lib.networktoolsbox.common.base;

import com.github.florent37.runtimepermission.c;
import gm.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "T", "Lt1/c;", "Lcom/github/florent37/runtimepermission/c;", "it", "Lkotlin/d1;", "a", "(Lcom/github/florent37/runtimepermission/c;)V"}, k = 3, mv = {1, 7, 1})
final class BaseActivity$doPositiveAction$1 extends Lambda implements l<c, d1> {
    final /* synthetic */ a<d1> $successBlock;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BaseActivity$doPositiveAction$1(a<d1> aVar) {
        super(1);
        this.$successBlock = aVar;
    }

    public final void a(@NotNull c cVar) {
        f0.p(cVar, "it");
        this.$successBlock.invoke();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((c) obj);
        return d1.f92397a;
    }
}
