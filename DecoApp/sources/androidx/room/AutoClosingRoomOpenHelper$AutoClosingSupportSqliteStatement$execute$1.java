package androidx.room;

import androidx.sqlite.db.SupportSQLiteStatement;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteStatement;", "statement", "", "a", "(Landroidx/sqlite/db/SupportSQLiteStatement;)Ljava/lang/Object;"}, k = 3, mv = {1, 7, 1})
final class AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 extends Lambda implements l<SupportSQLiteStatement, Object> {

    /* renamed from: a  reason: collision with root package name */
    public static final AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1 f13795a = new AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1();

    AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1() {
        super(1);
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull SupportSQLiteStatement supportSQLiteStatement) {
        f0.p(supportSQLiteStatement, "statement");
        supportSQLiteStatement.execute();
        return null;
    }
}
