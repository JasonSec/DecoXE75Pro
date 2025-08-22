package kotlin;

import gm.a;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.f0;

@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\u0001\n\u0002\b\u0002\u001a\u001c\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\b\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a-\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a1\u0010\t\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\b\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\t\u0010\n\u001aB\u0010\u000b\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\r\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\b\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a-\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a1\u0010\u000f\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00018\u0000H\b\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u000f\u0010\n\u001aB\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00018\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\bø\u0001\u0000\u0002\n\n\b\b\u0000\u001a\u0004\b\u0003\u0010\u0001¢\u0006\u0004\b\u0010\u0010\f\u001a\u0011\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\b\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0014"}, d2 = {"", "value", "Lkotlin/d1;", "h", "Lkotlin/Function0;", "", "lazyMessage", "i", "T", "j", "(Ljava/lang/Object;)Ljava/lang/Object;", "k", "(Ljava/lang/Object;Lgm/a;)Ljava/lang/Object;", "c", "d", "e", "f", "message", "", "g", "kotlin-stdlib"}, k = 5, mv = {1, 7, 1}, xs = "kotlin/PreconditionsKt")
class b0 extends a0 {
    @InlineOnly
    private static final void c(boolean z10) {
        if (!z10) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    @InlineOnly
    private static final void d(boolean z10, a<? extends Object> aVar) {
        f0.p(aVar, "lazyMessage");
        if (!z10) {
            throw new IllegalStateException(aVar.invoke().toString());
        }
    }

    @InlineOnly
    private static final <T> T e(T t10) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @InlineOnly
    private static final <T> T f(T t10, a<? extends Object> aVar) {
        f0.p(aVar, "lazyMessage");
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException(aVar.invoke().toString());
    }

    @InlineOnly
    private static final Void g(Object obj) {
        f0.p(obj, "message");
        throw new IllegalStateException(obj.toString());
    }

    @InlineOnly
    private static final void h(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    @InlineOnly
    private static final void i(boolean z10, a<? extends Object> aVar) {
        f0.p(aVar, "lazyMessage");
        if (!z10) {
            throw new IllegalArgumentException(aVar.invoke().toString());
        }
    }

    @InlineOnly
    private static final <T> T j(T t10) {
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    @InlineOnly
    private static final <T> T k(T t10, a<? extends Object> aVar) {
        f0.p(aVar, "lazyMessage");
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException(aVar.invoke().toString());
    }
}
