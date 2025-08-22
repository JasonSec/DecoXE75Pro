package com.tplink.lib.networktoolsbox.common.di;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.module.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lorg/koin/core/module/a;", "Lkotlin/d1;", "invoke", "(Lorg/koin/core/module/a;)V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AccountContextKt$accountContextModule$1 extends Lambda implements l<a, d1> {
    public static final AccountContextKt$accountContextModule$1 INSTANCE = new AccountContextKt$accountContextModule$1();

    AccountContextKt$accountContextModule$1() {
        super(1);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((a) obj);
        return d1.f92397a;
    }

    public final void invoke(@NotNull a aVar) {
        f0.p(aVar, "$this$module");
        AnonymousClass1 r02 = AnonymousClass1.INSTANCE;
        c cVar = c.f103513a;
        Kind kind = Kind.Single;
        BeanDefinition beanDefinition = new BeanDefinition((up.a) null, (up.a) null, n0.d(d.class));
        beanDefinition.p(r02);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new org.koin.core.definition.d(false, false));
    }
}
