package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0016\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J!\u0010\u0007\u001a\u00020\u00062\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0014\u0010\u0010\u001a\u00020\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0016\u001a\u00020\u00152\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014J\u001d\u0010\u0017\u001a\u00020\u00152\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u000b2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u001d2\u000e\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u000b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00110\u001d2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014¨\u0006%"}, d2 = {"Landroidx/room/h;", "T", "Landroidx/room/SharedSQLiteStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "statement", "entity", "Lkotlin/d1;", "i", "(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/Object;)V", "k", "(Ljava/lang/Object;)V", "", "entities", "l", "([Ljava/lang/Object;)V", "", "j", "", "m", "(Ljava/lang/Object;)J", "", "", "n", "o", "([Ljava/lang/Object;)[J", "p", "(Ljava/util/Collection;)[Ljava/lang/Long;", "q", "([Ljava/lang/Object;)[Ljava/lang/Long;", "", "s", "([Ljava/lang/Object;)Ljava/util/List;", "r", "Landroidx/room/RoomDatabase;", "database", "<init>", "(Landroidx/room/RoomDatabase;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class h<T> extends SharedSQLiteStatement {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(@NotNull RoomDatabase roomDatabase) {
        super(roomDatabase);
        f0.p(roomDatabase, "database");
    }

    /* access modifiers changed from: protected */
    public abstract void i(@Nullable SupportSQLiteStatement supportSQLiteStatement, T t10);

    public final void j(@NotNull Iterable<? extends T> iterable) {
        f0.p(iterable, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            for (Object i10 : iterable) {
                i(b10, i10);
                b10.executeInsert();
            }
        } finally {
            h(b10);
        }
    }

    public final void k(T t10) {
        SupportSQLiteStatement b10 = b();
        try {
            i(b10, t10);
            b10.executeInsert();
        } finally {
            h(b10);
        }
    }

    public final void l(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            for (T i10 : tArr) {
                i(b10, i10);
                b10.executeInsert();
            }
        } finally {
            h(b10);
        }
    }

    public final long m(T t10) {
        SupportSQLiteStatement b10 = b();
        try {
            i(b10, t10);
            return b10.executeInsert();
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final long[] n(@NotNull Collection<? extends T> collection) {
        f0.p(collection, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            long[] jArr = new long[collection.size()];
            int i10 = 0;
            for (Object next : collection) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                i(b10, next);
                jArr[i10] = b10.executeInsert();
                i10 = i11;
            }
            return jArr;
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final long[] o(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            long[] jArr = new long[tArr.length];
            int length = tArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                i(b10, tArr[i10]);
                jArr[i11] = b10.executeInsert();
                i10++;
                i11 = i12;
            }
            return jArr;
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final Long[] p(@NotNull Collection<? extends T> collection) {
        f0.p(collection, "entities");
        SupportSQLiteStatement b10 = b();
        Iterator<? extends T> it2 = collection.iterator();
        try {
            int size = collection.size();
            Long[] lArr = new Long[size];
            for (int i10 = 0; i10 < size; i10++) {
                i(b10, it2.next());
                lArr[i10] = Long.valueOf(b10.executeInsert());
            }
            return lArr;
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final Long[] q(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        SupportSQLiteStatement b10 = b();
        Iterator a10 = kotlin.jvm.internal.h.a(tArr);
        try {
            int length = tArr.length;
            Long[] lArr = new Long[length];
            for (int i10 = 0; i10 < length; i10++) {
                i(b10, a10.next());
                lArr[i10] = Long.valueOf(b10.executeInsert());
            }
            return lArr;
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final List<Long> r(@NotNull Collection<? extends T> collection) {
        f0.p(collection, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            List j10 = u.j();
            for (Object i10 : collection) {
                i(b10, i10);
                j10.add(Long.valueOf(b10.executeInsert()));
            }
            return u.b(j10);
        } finally {
            h(b10);
        }
    }

    @NotNull
    public final List<Long> s(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        SupportSQLiteStatement b10 = b();
        try {
            List j10 = u.j();
            for (T i10 : tArr) {
                i(b10, i10);
                j10.add(Long.valueOf(b10.executeInsert()));
            }
            return u.b(j10);
        } finally {
            h(b10);
        }
    }
}
