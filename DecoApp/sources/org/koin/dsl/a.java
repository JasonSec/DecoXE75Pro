package org.koin.dsl;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;

@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0004\u001a.\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0001*\u0006\u0012\u0002\b\u00030\u00012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0005H\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001e\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0000`\u000bH\u0004\u001a?\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001e\u0010\u000f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00028\u0000`\u000eH\u0004¨\u0006\u0011"}, d2 = {"T", "Lorg/koin/core/definition/BeanDefinition;", "Lkotlin/reflect/d;", "clazz", "a", "", "classes", "b", "(Lorg/koin/core/definition/BeanDefinition;[Lkotlin/reflect/d;)Lorg/koin/core/definition/BeanDefinition;", "Lkotlin/Function1;", "Lkotlin/d1;", "Lorg/koin/core/definition/OnReleaseCallback;", "onRelease", "d", "Lorg/koin/core/definition/OnCloseCallback;", "onClose", "c", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class a {
    @NotNull
    public static final <T> BeanDefinition<T> a(@NotNull BeanDefinition<T> beanDefinition, @NotNull d<?> dVar) {
        f0.q(beanDefinition, "$this$bind");
        f0.q(dVar, "clazz");
        beanDefinition.m().add(dVar);
        return beanDefinition;
    }

    @NotNull
    public static final BeanDefinition<?> b(@NotNull BeanDefinition<?> beanDefinition, @NotNull d<?>[] dVarArr) {
        f0.q(beanDefinition, "$this$binds");
        f0.q(dVarArr, "classes");
        boolean unused = z.q0(beanDefinition.m(), dVarArr);
        return beanDefinition;
    }

    @NotNull
    public static final <T> BeanDefinition<T> c(@NotNull BeanDefinition<T> beanDefinition, @NotNull l<? super T, d1> lVar) {
        f0.q(beanDefinition, "$this$onClose");
        f0.q(lVar, "onClose");
        beanDefinition.s(lVar);
        return beanDefinition;
    }

    @NotNull
    public static final <T> BeanDefinition<T> d(@NotNull BeanDefinition<T> beanDefinition, @NotNull l<? super T, d1> lVar) {
        f0.q(beanDefinition, "$this$onRelease");
        f0.q(lVar, "onRelease");
        beanDefinition.t(lVar);
        return beanDefinition;
    }
}
