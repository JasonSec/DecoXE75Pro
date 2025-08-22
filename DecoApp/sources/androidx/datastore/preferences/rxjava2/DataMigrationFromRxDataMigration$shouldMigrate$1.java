package androidx.datastore.preferences.rxjava2;

import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
@DebugMetadata(c = "androidx.datastore.preferences.rxjava2.DataMigrationFromRxDataMigration", f = "RxPreferenceDataStoreBuilder.kt", i = {}, l = {171}, m = "shouldMigrate", n = {}, s = {})
final class DataMigrationFromRxDataMigration$shouldMigrate$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DataMigrationFromRxDataMigration<T> this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DataMigrationFromRxDataMigration$shouldMigrate$1(DataMigrationFromRxDataMigration<T> dataMigrationFromRxDataMigration, c<? super DataMigrationFromRxDataMigration$shouldMigrate$1> cVar) {
        super(cVar);
        this.this$0 = dataMigrationFromRxDataMigration;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, this);
    }
}
