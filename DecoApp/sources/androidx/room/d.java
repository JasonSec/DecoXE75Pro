package androidx.room;

import androidx.sqlite.db.SupportSQLiteOpenHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0001\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/room/d;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$Configuration;", "configuration", "Landroidx/room/AutoClosingRoomOpenHelper;", "a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class d implements SupportSQLiteOpenHelper.b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteOpenHelper.b f13931a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final c f13932b;

    public d(@NotNull SupportSQLiteOpenHelper.b bVar, @NotNull c cVar) {
        f0.p(bVar, "delegate");
        f0.p(cVar, "autoCloser");
        this.f13931a = bVar;
        this.f13932b = cVar;
    }

    @NotNull
    /* renamed from: a */
    public AutoClosingRoomOpenHelper create(@NotNull SupportSQLiteOpenHelper.Configuration configuration) {
        f0.p(configuration, "configuration");
        return new AutoClosingRoomOpenHelper(this.f13931a.create(configuration), this.f13932b);
    }
}
