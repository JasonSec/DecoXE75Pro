package kotlin;

import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.a;
import gm.l;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.u;

@Metadata(d1 = {"\u0000:\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u001a\t\u0010\u0001\u001a\u00020\u0000H\b\u001a\u0011\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\b\u001a4\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\b\u0010\t\u001aI\u0010\r\u001a\u00028\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0005*\u00028\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0002\b\fH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\r\u0010\u000e\u001aM\u0010\u0010\u001a\u00028\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u00052\u0006\u0010\u000f\u001a\u00028\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0002\b\fH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\u0010\u0010\u000e\u001aC\u0010\u0012\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\u00028\u00002\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u000b¢\u0006\u0002\b\fH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0012\u0010\u000e\u001a>\u0010\u0013\u001a\u00028\u0000\"\u0004\b\u0000\u0010\n*\u00028\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00110\u000bH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0013\u0010\u000e\u001aD\u0010\u0014\u001a\u00028\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u0005*\u00028\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0014\u0010\u000e\u001a@\u0010\u0017\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n*\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u000bH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0017\u0010\u000e\u001a@\u0010\u0018\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\n*\u00028\u00002\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00150\u000bH\bø\u0001\u0000\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0004\b\u0018\u0010\u000e\u001a3\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00192\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00110\u000bH\bø\u0001\u0000\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0002\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001d"}, d2 = {"", "a", "", "reason", "b", "R", "Lkotlin/Function0;", "block", "g", "(Lgm/a;)Ljava/lang/Object;", "T", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "h", "(Ljava/lang/Object;Lgm/l;)Ljava/lang/Object;", "receiver", "k", "Lkotlin/d1;", "d", "c", "e", "", "predicate", "i", "j", "", "times", "action", "f", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/StandardKt")
class f0 {
    @InlineOnly
    private static final Void a() {
        throw new NotImplementedError((String) null, 1, (u) null);
    }

    @InlineOnly
    private static final Void b(String str) {
        kotlin.jvm.internal.f0.p(str, "reason");
        throw new NotImplementedError("An operation is not implemented: " + str);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> T c(T t10, l<? super T, d1> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "block");
        lVar.invoke(t10);
        return t10;
    }

    @InlineOnly
    private static final <T> T d(T t10, l<? super T, d1> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "block");
        lVar.invoke(t10);
        return t10;
    }

    @InlineOnly
    private static final <T, R> R e(T t10, l<? super T, ? extends R> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "block");
        return lVar.invoke(t10);
    }

    @InlineOnly
    private static final void f(int i10, l<? super Integer, d1> lVar) {
        kotlin.jvm.internal.f0.p(lVar, h.f54092e);
        for (int i11 = 0; i11 < i10; i11++) {
            lVar.invoke(Integer.valueOf(i11));
        }
    }

    @InlineOnly
    private static final <R> R g(a<? extends R> aVar) {
        kotlin.jvm.internal.f0.p(aVar, "block");
        return aVar.invoke();
    }

    @InlineOnly
    private static final <T, R> R h(T t10, l<? super T, ? extends R> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "block");
        return lVar.invoke(t10);
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> T i(T t10, l<? super T, Boolean> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "predicate");
        if (lVar.invoke(t10).booleanValue()) {
            return t10;
        }
        return null;
    }

    @SinceKotlin(version = "1.1")
    @InlineOnly
    private static final <T> T j(T t10, l<? super T, Boolean> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "predicate");
        if (!lVar.invoke(t10).booleanValue()) {
            return t10;
        }
        return null;
    }

    @InlineOnly
    private static final <T, R> R k(T t10, l<? super T, ? extends R> lVar) {
        kotlin.jvm.internal.f0.p(lVar, "block");
        return lVar.invoke(t10);
    }
}
