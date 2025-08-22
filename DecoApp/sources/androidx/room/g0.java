package androidx.room;

import androidx.annotation.RequiresApi;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\f\u001a\u00020\u0001\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\t\u0010\u0004\u001a\u00020\u0003H\u0001J\u0011\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0001R\u001a\u0010\f\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198VX\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006!"}, d2 = {"Landroidx/room/g0;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Landroidx/room/f;", "Lkotlin/d1;", "close", "", "enabled", "setWriteAheadLoggingEnabled", "a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "getDelegate", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$f;", "c", "Landroidx/room/RoomDatabase$f;", "queryCallback", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getWritableDatabase", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$f;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class g0 implements SupportSQLiteOpenHelper, f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteOpenHelper f13960a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f13961b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final RoomDatabase.f f13962c;

    public g0(@NotNull SupportSQLiteOpenHelper supportSQLiteOpenHelper, @NotNull Executor executor, @NotNull RoomDatabase.f fVar) {
        f0.p(supportSQLiteOpenHelper, "delegate");
        f0.p(executor, "queryCallbackExecutor");
        f0.p(fVar, "queryCallback");
        this.f13960a = supportSQLiteOpenHelper;
        this.f13961b = executor;
        this.f13962c = fVar;
    }

    public void close() {
        this.f13960a.close();
    }

    @Nullable
    public String getDatabaseName() {
        return this.f13960a.getDatabaseName();
    }

    @NotNull
    public SupportSQLiteOpenHelper getDelegate() {
        return this.f13960a;
    }

    @NotNull
    public SupportSQLiteDatabase getReadableDatabase() {
        return new f0(getDelegate().getReadableDatabase(), this.f13961b, this.f13962c);
    }

    @NotNull
    public SupportSQLiteDatabase getWritableDatabase() {
        return new f0(getDelegate().getWritableDatabase(), this.f13961b, this.f13962c);
    }

    @RequiresApi(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f13960a.setWriteAheadLoggingEnabled(z10);
    }
}
