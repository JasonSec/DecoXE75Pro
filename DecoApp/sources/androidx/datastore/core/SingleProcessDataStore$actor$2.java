package androidx.datastore.core;

import androidx.core.app.NotificationCompat;
import androidx.datastore.core.SingleProcessDataStore;
import gm.p;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.CompletableDeferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"T", "Landroidx/datastore/core/SingleProcessDataStore$b;", "msg", "", "ex", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class SingleProcessDataStore$actor$2 extends Lambda implements p<SingleProcessDataStore.b<T>, Throwable, d1> {

    /* renamed from: a  reason: collision with root package name */
    public static final SingleProcessDataStore$actor$2 f10385a = new SingleProcessDataStore$actor$2();

    SingleProcessDataStore$actor$2() {
        super(2);
    }

    public final void a(@NotNull SingleProcessDataStore.b<T> bVar, @Nullable Throwable th2) {
        f0.p(bVar, NotificationCompat.f8188s0);
        if (bVar instanceof SingleProcessDataStore.b.C0087b) {
            CompletableDeferred b10 = ((SingleProcessDataStore.b.C0087b) bVar).b();
            if (th2 == null) {
                th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            b10.completeExceptionally(th2);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((SingleProcessDataStore.b) obj, (Throwable) obj2);
        return d1.f92397a;
    }
}
