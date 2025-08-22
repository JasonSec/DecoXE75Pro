package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteStatement;", "a", "()Landroidx/sqlite/db/SupportSQLiteStatement;"}, k = 3, mv = {1, 7, 1})
final class SharedSQLiteStatement$stmt$2 extends Lambda implements a<SupportSQLiteStatement> {
    final /* synthetic */ SharedSQLiteStatement this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    SharedSQLiteStatement$stmt$2(SharedSQLiteStatement sharedSQLiteStatement) {
        super(0);
        this.this$0 = sharedSQLiteStatement;
    }

    @NotNull
    /* renamed from: a */
    public final SupportSQLiteStatement invoke() {
        return this.this$0.d();
    }
}
