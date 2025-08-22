package org.koin.core.definition;

import androidx.exifinterface.media.ExifInterface;
import gm.p;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import org.koin.core.scope.Scope;
import up.a;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014JZ\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032)\b\b\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\nH\bJZ\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032)\b\b\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\nH\bJZ\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0006\b\u0000\u0010\u0002\u0018\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032)\b\b\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\nH\bJ^\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0006\b\u0000\u0010\u0002\u0018\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032)\b\b\u0010\u000b\u001a#\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0006j\b\u0012\u0004\u0012\u00028\u0000`\t¢\u0006\u0002\b\n2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\b¨\u0006\u0015"}, d2 = {"Lorg/koin/core/definition/c;", "", "T", "Lup/a;", "qualifier", "scopeName", "Lkotlin/Function2;", "Lorg/koin/core/scope/Scope;", "Ltp/a;", "Lorg/koin/core/definition/Definition;", "Lkotlin/ExtensionFunctionType;", "definition", "Lorg/koin/core/definition/BeanDefinition;", "f", "d", "b", "Lorg/koin/core/definition/Kind;", "kind", "a", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f103513a = new c();

    private c() {
    }

    private final <T> BeanDefinition<T> a(a aVar, p<? super Scope, ? super tp.a, ? extends T> pVar, Kind kind, a aVar2) {
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    private final <T> BeanDefinition<T> b(a aVar, a aVar2, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition c(c cVar, a aVar, a aVar2, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Kind kind = Kind.Factory;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    private final <T> BeanDefinition<T> d(a aVar, a aVar2, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        Kind kind = Kind.Scoped;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition e(c cVar, a aVar, a aVar2, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Kind kind = Kind.Scoped;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    private final <T> BeanDefinition<T> f(a aVar, a aVar2, p<? super Scope, ? super tp.a, ? extends T> pVar) {
        Kind kind = Kind.Single;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition<T> beanDefinition = new BeanDefinition<>(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }

    static /* synthetic */ BeanDefinition g(c cVar, a aVar, a aVar2, p pVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Kind kind = Kind.Single;
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        BeanDefinition beanDefinition = new BeanDefinition(aVar, aVar2, n0.d(Object.class));
        beanDefinition.p(pVar);
        beanDefinition.r(kind);
        return beanDefinition;
    }
}
