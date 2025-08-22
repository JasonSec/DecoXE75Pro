package androidx.datastore.rxjava2;

import androidx.datastore.migrations.b;
import gm.q;
import io.reactivex.i0;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.d0;
import kotlin.d1;
import kotlinx.coroutines.rx2.RxAwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H@"}, d2 = {"T", "Landroidx/datastore/migrations/b;", "spView", "curData", "<anonymous>"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.datastore.rxjava2.RxSharedPreferencesMigrationBuilder$build$4", f = "RxSharedPreferencesMigration.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
final class RxSharedPreferencesMigrationBuilder$build$4 extends SuspendLambda implements q<b, T, c<? super T>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ RxSharedPreferencesMigrationBuilder<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RxSharedPreferencesMigrationBuilder$build$4(RxSharedPreferencesMigrationBuilder<T> rxSharedPreferencesMigrationBuilder, c<? super RxSharedPreferencesMigrationBuilder$build$4> cVar) {
        super(3, cVar);
        this.this$0 = rxSharedPreferencesMigrationBuilder;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull b bVar, T t10, @Nullable c<? super T> cVar) {
        RxSharedPreferencesMigrationBuilder$build$4 rxSharedPreferencesMigrationBuilder$build$4 = new RxSharedPreferencesMigrationBuilder$build$4(this.this$0, cVar);
        rxSharedPreferencesMigrationBuilder$build$4.L$0 = bVar;
        rxSharedPreferencesMigrationBuilder$build$4.L$1 = t10;
        return rxSharedPreferencesMigrationBuilder$build$4.invokeSuspend(d1.f92397a);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object h10 = b.h();
        int i10 = this.label;
        if (i10 == 0) {
            d0.n(obj);
            Object obj2 = this.L$1;
            i0 a10 = this.this$0.f10988c.a((b) this.L$0, obj2);
            this.L$0 = null;
            this.label = 1;
            obj = RxAwaitKt.await(a10, this);
            if (obj == h10) {
                return h10;
            }
        } else if (i10 == 1) {
            d0.n(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
