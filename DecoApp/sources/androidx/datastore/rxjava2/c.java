package androidx.datastore.rxjava2;

import androidx.datastore.migrations.b;
import io.reactivex.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00028\u0000H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/datastore/rxjava2/c;", "T", "", "currentData", "Lio/reactivex/i0;", "", "p", "(Ljava/lang/Object;)Lio/reactivex/i0;", "Landroidx/datastore/migrations/b;", "sharedPreferencesView", "a", "(Landroidx/datastore/migrations/b;Ljava/lang/Object;)Lio/reactivex/i0;", "datastore-rxjava2_release"}, k = 1, mv = {1, 5, 1})
public interface c<T> {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class a {
        @NotNull
        public static <T> i0<Boolean> a(@NotNull c<T> cVar, T t10) {
            f0.p(cVar, "this");
            i0<Boolean> q02 = i0.q0(Boolean.TRUE);
            f0.o(q02, "just(true)");
            return q02;
        }
    }

    @NotNull
    i0<T> a(@NotNull b bVar, T t10);

    @NotNull
    i0<Boolean> p(T t10);
}
