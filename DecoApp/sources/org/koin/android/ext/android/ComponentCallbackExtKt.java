package org.koin.android.ext.android;

import android.content.ComponentCallbacks;
import androidx.exifinterface.media.ExifInterface;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.p;
import kotlin.reflect.d;
import org.jetbrains.annotations.NotNull;
import org.koin.core.Koin;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001aC\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tH\b\u001aD\u0010\r\u001a\u00028\u0000\"\n\b\u0000\u0010\u0004\u0018\u0001*\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tH\b¢\u0006\u0004\b\r\u0010\u000e\u001a<\u0010\u0011\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u000f\u0018\u0001\"\u0006\b\u0001\u0010\u0010\u0018\u0001*\u00020\u00002\u0016\b\n\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\u0004\u0018\u0001`\tH\b¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/content/ComponentCallbacks;", "Lorg/koin/core/Koin;", "e", "", "T", "Lup/a;", "qualifier", "Lkotlin/Function0;", "Ltp/a;", "Lorg/koin/core/parameter/ParametersDefinition;", "parameters", "Lkotlin/p;", "f", "c", "(Landroid/content/ComponentCallbacks;Lup/a;Lgm/a;)Ljava/lang/Object;", "S", "P", "a", "(Landroid/content/ComponentCallbacks;Lgm/a;)Ljava/lang/Object;", "koin-android_release"}, k = 2, mv = {1, 4, 0})
public final class ComponentCallbackExtKt {
    private static final <S, P> S a(@NotNull ComponentCallbacks componentCallbacks, a<tp.a> aVar) {
        Scope y10 = e(componentCallbacks).y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar);
    }

    static /* synthetic */ Object b(ComponentCallbacks componentCallbacks, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        Scope y10 = e(componentCallbacks).y();
        f0.y(4, ExifInterface.LATITUDE_SOUTH);
        Class<Object> cls = Object.class;
        d d10 = n0.d(cls);
        f0.y(4, "P");
        return y10.c(n0.d(cls), d10, aVar);
    }

    private static final <T> T c(@NotNull ComponentCallbacks componentCallbacks, up.a aVar, a<tp.a> aVar2) {
        Scope y10 = e(componentCallbacks).y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar, aVar2);
    }

    static /* synthetic */ Object d(ComponentCallbacks componentCallbacks, up.a aVar, a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        Scope y10 = e(componentCallbacks).y();
        f0.y(4, ExifInterface.GPS_DIRECTION_TRUE);
        return y10.t(n0.d(Object.class), aVar, aVar2);
    }

    @NotNull
    public static final Koin e(@NotNull ComponentCallbacks componentCallbacks) {
        f0.q(componentCallbacks, "$this$getKoin");
        return componentCallbacks instanceof org.koin.core.a ? ((org.koin.core.a) componentCallbacks).getKoin() : qp.a.a().j();
    }

    private static final <T> p<T> f(@NotNull ComponentCallbacks componentCallbacks, up.a aVar, a<tp.a> aVar2) {
        f0.w();
        return r.a(new ComponentCallbackExtKt$inject$1(componentCallbacks, aVar, aVar2));
    }

    static /* synthetic */ p g(ComponentCallbacks componentCallbacks, up.a aVar, a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = null;
        }
        if ((i10 & 2) != 0) {
            aVar2 = null;
        }
        f0.w();
        return r.a(new ComponentCallbackExtKt$inject$1(componentCallbacks, aVar, aVar2));
    }
}
