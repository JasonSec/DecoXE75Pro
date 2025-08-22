package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H$J\b\u0010\n\u001a\u00020\tH\u0014J\b\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002H\u0016R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u001b\u0010\u0018\u001a\u00020\u00028BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001b"}, d2 = {"Landroidx/room/SharedSQLiteStatement;", "", "Landroidx/sqlite/db/SupportSQLiteStatement;", "d", "", "canUseCached", "g", "", "e", "Lkotlin/d1;", "c", "b", "statement", "h", "Landroidx/room/RoomDatabase;", "a", "Landroidx/room/RoomDatabase;", "database", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "lock", "Lkotlin/p;", "f", "()Landroidx/sqlite/db/SupportSQLiteStatement;", "stmt", "<init>", "(Landroidx/room/RoomDatabase;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class SharedSQLiteStatement {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f13900a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f13901b = new AtomicBoolean(false);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final p f13902c = r.a(new SharedSQLiteStatement$stmt$2(this));

    public SharedSQLiteStatement(@NotNull RoomDatabase roomDatabase) {
        f0.p(roomDatabase, "database");
        this.f13900a = roomDatabase;
    }

    /* access modifiers changed from: private */
    public final SupportSQLiteStatement d() {
        return this.f13900a.h(e());
    }

    private final SupportSQLiteStatement f() {
        return (SupportSQLiteStatement) this.f13902c.getValue();
    }

    private final SupportSQLiteStatement g(boolean z10) {
        return z10 ? f() : d();
    }

    @NotNull
    public SupportSQLiteStatement b() {
        c();
        return g(this.f13901b.compareAndSet(false, true));
    }

    /* access modifiers changed from: protected */
    public void c() {
        this.f13900a.c();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String e();

    public void h(@NotNull SupportSQLiteStatement supportSQLiteStatement) {
        f0.p(supportSQLiteStatement, "statement");
        if (supportSQLiteStatement == f()) {
            this.f13901b.set(false);
        }
    }
}
