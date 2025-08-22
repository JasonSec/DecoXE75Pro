package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteStatement;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0004\u001a\u00020\u0003H$J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u0010\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u001d\u0010\u0012\u001a\u00020\u000b2\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0011¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Landroidx/room/g;", "T", "Landroidx/room/SharedSQLiteStatement;", "", "e", "Landroidx/sqlite/db/SupportSQLiteStatement;", "statement", "entity", "Lkotlin/d1;", "i", "(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V", "", "j", "(Ljava/lang/Object;)I", "", "entities", "k", "", "l", "([Ljava/lang/Object;)I", "Landroidx/room/RoomDatabase;", "database", "<init>", "(Landroidx/room/RoomDatabase;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class g<T> extends SharedSQLiteStatement {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(@NotNull RoomDatabase roomDatabase) {
        super(roomDatabase);
        f0.p(roomDatabase, "database");
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String e();

    /* access modifiers changed from: protected */
    public abstract void i(@NotNull SupportSQLiteStatement supportSQLiteStatement, T t10);

    public final int j(T t10) {
        SupportSQLiteStatement b10 = b();
        try {
            i(b10, t10);
            return b10.executeUpdateDelete();
        } finally {
            h(b10);
        }
    }

    public final int k(@NotNull Iterable<? extends T> iterable) {
        f0.p(iterable, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            int i10 = 0;
            for (Object i11 : iterable) {
                i(b10, i11);
                i10 += b10.executeUpdateDelete();
            }
            return i10;
        } finally {
            h(b10);
        }
    }

    public final int l(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            int i10 = 0;
            for (T i11 : tArr) {
                i(b10, i11);
                i10 += b10.executeUpdateDelete();
            }
            return i10;
        } finally {
            h(b10);
        }
    }
}
