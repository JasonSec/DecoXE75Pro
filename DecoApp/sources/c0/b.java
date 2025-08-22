package c0;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.a;
import gm.l;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00020\u0003H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00028\u00000\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\b\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lc0/b;", "T", "Landroidx/datastore/core/a;", "Landroidx/datastore/core/CorruptionException;", "ex", "a", "(Landroidx/datastore/core/CorruptionException;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lkotlin/Function1;", "Lgm/l;", "produceNewData", "<init>", "(Lgm/l;)V", "datastore-core"}, k = 1, mv = {1, 5, 1})
public final class b<T> implements a<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final l<CorruptionException, T> f15495a;

    public b(@NotNull l<? super CorruptionException, ? extends T> lVar) {
        f0.p(lVar, "produceNewData");
        this.f15495a = lVar;
    }

    @Nullable
    public Object a(@NotNull CorruptionException corruptionException, @NotNull c<? super T> cVar) throws IOException {
        return this.f15495a.invoke(corruptionException);
    }
}
