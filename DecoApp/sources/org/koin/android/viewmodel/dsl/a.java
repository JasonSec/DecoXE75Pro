package org.koin.android.viewmodel.dsl;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.u0;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.definition.d;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a`\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052)\b\b\u0010\f\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0002\b\u000bH\b\u001a\u000e\u0010\u0010\u001a\u00020\u000f*\u0006\u0012\u0002\b\u00030\r\u001a\u000e\u0010\u0011\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\r\"\u0014\u0010\u0014\u001a\u00020\u00128\u0006XT¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Lorg/koin/core/module/a;", "Lup/a;", "qualifier", "", "override", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "c", "Lkotlin/d1;", "b", "a", "", "Ljava/lang/String;", "ATTRIBUTE_VIEW_MODEL", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f103493a = "isViewModel";

    public static final boolean a(@NotNull BeanDefinition<?> beanDefinition) {
        f0.q(beanDefinition, "$this$isViewModel");
        Boolean bool = (Boolean) beanDefinition.j().e(f103493a);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final void b(@NotNull BeanDefinition<?> beanDefinition) {
        f0.q(beanDefinition, "$this$setIsViewModel");
        beanDefinition.j().f(f103493a, Boolean.TRUE);
    }

    private static final <T extends u0> BeanDefinition<T> c(@NotNull org.koin.core.module.a aVar, up.a aVar2, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar2, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new d(false, z10, 1, (u) null));
        b(beanDefinition);
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition d(org.koin.core.module.a aVar, up.a aVar2, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c cVar = c.f103513a;
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar2, (up.a) null, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        aVar.a(beanDefinition, new d(false, z10, 1, (u) null));
        b(beanDefinition);
        return beanDefinition;
    }
}
