package org.koin.android.viewmodel.dsl;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.u0;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.c;
import org.koin.core.error.DefinitionOverrideException;
import org.koin.core.scope.Scope;
import org.koin.dsl.d;
import up.a;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a`\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052)\b\b\u0010\f\u001a#\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\n¢\u0006\u0002\b\u000bH\b¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/u0;", "T", "Lorg/koin/dsl/d;", "Lup/a;", "qualifier", "", "override", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "a", "koin-android-viewmodel_release"}, k = 2, mv = {1, 4, 0})
public final class b {
    private static final <T extends u0> BeanDefinition<T> a(@NotNull d dVar, a aVar, boolean z10, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        c cVar = c.f103513a;
        a i10 = dVar.i();
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, i10, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        dVar.e(beanDefinition, new org.koin.core.definition.d(false, z10));
        a.b(beanDefinition);
        if (!dVar.h().contains(beanDefinition)) {
            dVar.h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + dVar.i() + " as it already exists");
    }

    static /* synthetic */ BeanDefinition b(d dVar, a aVar, boolean z10, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        c cVar = c.f103513a;
        a i11 = dVar.i();
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, i11, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        dVar.e(beanDefinition, new org.koin.core.definition.d(false, z10));
        a.b(beanDefinition);
        if (!dVar.h().contains(beanDefinition)) {
            dVar.h().add(beanDefinition);
            return beanDefinition;
        }
        throw new DefinitionOverrideException("Can't add definition " + beanDefinition + " for scope " + dVar.i() + " as it already exists");
    }
}
