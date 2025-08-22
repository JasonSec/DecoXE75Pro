package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteStatement;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/sqlite/db/framework/g;", "Landroidx/sqlite/db/framework/f;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "Lkotlin/d1;", "execute", "", "executeUpdateDelete", "", "executeInsert", "simpleQueryForLong", "", "simpleQueryForString", "Landroid/database/sqlite/SQLiteStatement;", "b", "Landroid/database/sqlite/SQLiteStatement;", "delegate", "<init>", "(Landroid/database/sqlite/SQLiteStatement;)V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public final class g extends f implements SupportSQLiteStatement {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final SQLiteStatement f14306b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(@NotNull SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        f0.p(sQLiteStatement, "delegate");
        this.f14306b = sQLiteStatement;
    }

    public void execute() {
        this.f14306b.execute();
    }

    public long executeInsert() {
        return this.f14306b.executeInsert();
    }

    public int executeUpdateDelete() {
        return this.f14306b.executeUpdateDelete();
    }

    public long simpleQueryForLong() {
        return this.f14306b.simpleQueryForLong();
    }

    @Nullable
    public String simpleQueryForString() {
        return this.f14306b.simpleQueryForString();
    }
}
