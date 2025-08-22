package androidx.datastore.preferences.rxjava2;

import androidx.datastore.core.c;
import androidx.datastore.rxjava2.b;
import io.reactivex.a;
import io.reactivex.g;
import io.reactivex.i0;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.rx2.RxAwaitKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0006J\u0013\u0010\t\u001a\u00020\bH@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Landroidx/datastore/preferences/rxjava2/DataMigrationFromRxDataMigration;", "T", "Landroidx/datastore/core/c;", "currentData", "", "a", "(Ljava/lang/Object;Lkotlin/coroutines/c;)Ljava/lang/Object;", "c", "Lkotlin/d1;", "b", "(Lkotlin/coroutines/c;)Ljava/lang/Object;", "Landroidx/datastore/rxjava2/b;", "Landroidx/datastore/rxjava2/b;", "migration", "<init>", "(Landroidx/datastore/rxjava2/b;)V", "datastore-preferences-rxjava2_release"}, k = 1, mv = {1, 5, 1})
public final class DataMigrationFromRxDataMigration<T> implements c<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b<T> f10952a;

    public DataMigrationFromRxDataMigration(@NotNull b<T> bVar) {
        f0.p(bVar, "migration");
        this.f10952a = bVar;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object a(T r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.c<? super java.lang.Boolean> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration$shouldMigrate$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration$shouldMigrate$1 r0 = (androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration$shouldMigrate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration$shouldMigrate$1 r0 = new androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration$shouldMigrate$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.b.h()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.d0.n(r6)
            goto L_0x0048
        L_0x0029:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0031:
            kotlin.d0.n(r6)
            androidx.datastore.rxjava2.b<T> r6 = r4.f10952a
            io.reactivex.i0 r5 = r6.p(r5)
            java.lang.String r6 = "migration.shouldMigrate(currentData)"
            kotlin.jvm.internal.f0.o(r5, r6)
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.rx2.RxAwaitKt.await(r5, r0)
            if (r6 != r1) goto L_0x0048
            return r1
        L_0x0048:
            java.lang.String r5 = "migration.shouldMigrate(currentData).await()"
            kotlin.jvm.internal.f0.o(r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration.a(java.lang.Object, kotlin.coroutines.c):java.lang.Object");
    }

    @Nullable
    public Object b(@NotNull kotlin.coroutines.c<? super d1> cVar) {
        a o10 = this.f10952a.o();
        f0.o(o10, "migration.cleanUp()");
        Object await = RxAwaitKt.await((g) o10, cVar);
        return await == b.h() ? await : d1.f92397a;
    }

    @Nullable
    public Object c(T t10, @NotNull kotlin.coroutines.c<? super T> cVar) {
        i0<T> q10 = this.f10952a.q(t10);
        f0.o(q10, "migration.migrate(currentData)");
        return RxAwaitKt.await(q10, cVar);
    }
}
