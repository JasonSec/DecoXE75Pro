package androidx.datastore.core;

import androidx.datastore.core.SingleProcessDataStore;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\n"}, d2 = {"T", "", "it", "Lkotlin/d1;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
final class SingleProcessDataStore$actor$1 extends Lambda implements l<Throwable, d1> {
    final /* synthetic */ SingleProcessDataStore<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SingleProcessDataStore$actor$1(SingleProcessDataStore<T> singleProcessDataStore) {
        super(1);
        this.this$0 = singleProcessDataStore;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return d1.f92397a;
    }

    public final void invoke(@Nullable Throwable th2) {
        if (th2 != null) {
            this.this$0.f10380h.setValue(new f(th2));
        }
        SingleProcessDataStore.a aVar = SingleProcessDataStore.f10370k;
        Object b10 = aVar.b();
        SingleProcessDataStore<T> singleProcessDataStore = this.this$0;
        synchronized (b10) {
            aVar.a().remove(singleProcessDataStore.r().getAbsolutePath());
            d1 d1Var = d1.f92397a;
        }
    }
}
