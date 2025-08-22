package org.koin.core;

import androidx.exifinterface.media.ExifInterface;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a@\u0010\b\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\b\n\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0004\u0018\u0001`\u0006H\b¢\u0006\u0004\b\b\u0010\t\u001a?\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0016\b\n\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0004\u0018\u0001`\u0006H\b\u001a<\u0010\u000e\u001a\u00028\u0000\"\u0006\b\u0000\u0010\f\u0018\u0001\"\u0006\b\u0001\u0010\r\u0018\u0001*\u00020\u00012\u0016\b\n\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004j\u0004\u0018\u0001`\u0006H\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"T", "Lorg/koin/core/a;", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "c", "(Lorg/koin/core/a;Lup/a;Lgm/a;)Ljava/lang/Object;", "Lkotlin/p;", "e", "S", "P", "a", "(Lorg/koin/core/a;Lgm/a;)Ljava/lang/Object;", "koin-core"}, k = 2, mv = {1, 4, 0})
public final class KoinComponentKt {
    private static final <S, P> S a(@NotNull a aVar, a<tp.a> aVar2) {
        Scope y10 = aVar.getKoin().y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar2);
    }

    static /* synthetic */ Object b(a aVar, a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        Scope y10 = aVar.getKoin().y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar2);
    }

    private static final <T> T c(@NotNull a aVar, up.a aVar2, a<tp.a> aVar3) {
        Scope y10 = aVar.getKoin().y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar2, aVar3);
    }

    static /* synthetic */ Object d(a aVar, up.a aVar2, a aVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            aVar3 = null;
        }
        Scope y10 = aVar.getKoin().y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar2, aVar3);
    }

    private static final <T> p<T> e(@NotNull a aVar, up.a aVar2, a<tp.a> aVar3) {
        Scope y10 = aVar.getKoin().y();
        f0.w();
        return r.a(new KoinComponentKt$inject$$inlined$inject$2(y10, aVar2, aVar3));
    }

    static /* synthetic */ p f(a aVar, up.a aVar2, a aVar3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar2 = null;
        }
        if ((i10 & 2) != 0) {
            aVar3 = null;
        }
        Scope y10 = aVar.getKoin().y();
        f0.w();
        return r.a(new KoinComponentKt$inject$$inlined$inject$4(y10, aVar2, aVar3));
    }
}
