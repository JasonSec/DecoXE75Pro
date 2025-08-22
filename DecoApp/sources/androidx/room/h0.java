package androidx.room;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\b\u001a\u00020\u0001\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\b\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Landroidx/room/h0;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;", "configuration", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "create", "a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$f;", "c", "Landroidx/room/RoomDatabase$f;", "queryCallback", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$f;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class h0 implements SupportSQLiteOpenHelper.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteOpenHelper.b f13963a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f13964b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final RoomDatabase.f f13965c;

    public h0(@NotNull SupportSQLiteOpenHelper.b bVar, @NotNull Executor executor, @NotNull RoomDatabase.f fVar) {
        f0.p(bVar, "delegate");
        f0.p(executor, "queryCallbackExecutor");
        f0.p(fVar, "queryCallback");
        this.f13963a = bVar;
        this.f13964b = executor;
        this.f13965c = fVar;
    }

    @NotNull
    public SupportSQLiteOpenHelper create(@NotNull SupportSQLiteOpenHelper.Configuration configuration) {
        f0.p(configuration, "configuration");
        return new g0(this.f13963a.create(configuration), this.f13964b, this.f13965c);
    }
}
