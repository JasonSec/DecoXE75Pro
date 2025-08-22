package androidx.room;

import android.database.sqlite.SQLiteConstraintException;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000 \u0012\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000#¢\u0006\u0004\b&\u0010'J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0015\u0010\b\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\f\u001a\u00020\u00052\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u0015\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0014\u0010\u0017\u001a\u00020\u00132\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00100\u00182\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016J%\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000 8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010!R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$¨\u0006("}, d2 = {"Landroidx/room/i;", "T", "", "Landroid/database/sqlite/SQLiteConstraintException;", "ex", "Lkotlin/d1;", "a", "entity", "c", "(Ljava/lang/Object;)V", "", "entities", "d", "([Ljava/lang/Object;)V", "", "b", "", "e", "(Ljava/lang/Object;)J", "", "g", "([Ljava/lang/Object;)[J", "", "f", "", "k", "([Ljava/lang/Object;)Ljava/util/List;", "j", "i", "([Ljava/lang/Object;)[Ljava/lang/Long;", "h", "(Ljava/util/Collection;)[Ljava/lang/Long;", "Landroidx/room/h;", "Landroidx/room/h;", "insertionAdapter", "Landroidx/room/g;", "Landroidx/room/g;", "updateAdapter", "<init>", "(Landroidx/room/h;Landroidx/room/g;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class i<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final h<T> f13966a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final g<T> f13967b;

    public i(@NotNull h<T> hVar, @NotNull g<T> gVar) {
        f0.p(hVar, "insertionAdapter");
        f0.p(gVar, "updateAdapter");
        this.f13966a = hVar;
        this.f13967b = gVar;
    }

    private final void a(SQLiteConstraintException sQLiteConstraintException) {
        String message = sQLiteConstraintException.getMessage();
        if (message == null) {
            throw sQLiteConstraintException;
        } else if (!StringsKt__StringsKt.S2(message, "1555", true)) {
            throw sQLiteConstraintException;
        }
    }

    public final void b(@NotNull Iterable<? extends T> iterable) {
        f0.p(iterable, "entities");
        for (Object next : iterable) {
            try {
                this.f13966a.k(next);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(next);
            }
        }
    }

    public final void c(T t10) {
        try {
            this.f13966a.k(t10);
        } catch (SQLiteConstraintException e10) {
            a(e10);
            this.f13967b.j(t10);
        }
    }

    public final void d(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        for (T t10 : tArr) {
            try {
                this.f13966a.k(t10);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(t10);
            }
        }
    }

    public final long e(T t10) {
        try {
            return this.f13966a.m(t10);
        } catch (SQLiteConstraintException e10) {
            a(e10);
            this.f13967b.j(t10);
            return -1;
        }
    }

    @NotNull
    public final long[] f(@NotNull Collection<? extends T> collection) {
        long j10;
        f0.p(collection, "entities");
        Iterator<? extends T> it2 = collection.iterator();
        int size = collection.size();
        long[] jArr = new long[size];
        for (int i10 = 0; i10 < size; i10++) {
            Object next = it2.next();
            try {
                j10 = this.f13966a.m(next);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(next);
                j10 = -1;
            }
            jArr[i10] = j10;
        }
        return jArr;
    }

    @NotNull
    public final long[] g(@NotNull T[] tArr) {
        long j10;
        f0.p(tArr, "entities");
        int length = tArr.length;
        long[] jArr = new long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                j10 = this.f13966a.m(tArr[i10]);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(tArr[i10]);
                j10 = -1;
            }
            jArr[i10] = j10;
        }
        return jArr;
    }

    @NotNull
    public final Long[] h(@NotNull Collection<? extends T> collection) {
        long j10;
        f0.p(collection, "entities");
        Iterator<? extends T> it2 = collection.iterator();
        int size = collection.size();
        Long[] lArr = new Long[size];
        for (int i10 = 0; i10 < size; i10++) {
            Object next = it2.next();
            try {
                j10 = this.f13966a.m(next);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(next);
                j10 = -1;
            }
            lArr[i10] = Long.valueOf(j10);
        }
        return lArr;
    }

    @NotNull
    public final Long[] i(@NotNull T[] tArr) {
        long j10;
        f0.p(tArr, "entities");
        int length = tArr.length;
        Long[] lArr = new Long[length];
        for (int i10 = 0; i10 < length; i10++) {
            try {
                j10 = this.f13966a.m(tArr[i10]);
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(tArr[i10]);
                j10 = -1;
            }
            lArr[i10] = Long.valueOf(j10);
        }
        return lArr;
    }

    @NotNull
    public final List<Long> j(@NotNull Collection<? extends T> collection) {
        f0.p(collection, "entities");
        List j10 = u.j();
        for (Object next : collection) {
            try {
                j10.add(Long.valueOf(this.f13966a.m(next)));
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(next);
                j10.add(-1L);
            }
        }
        return u.b(j10);
    }

    @NotNull
    public final List<Long> k(@NotNull T[] tArr) {
        f0.p(tArr, "entities");
        List j10 = u.j();
        for (T t10 : tArr) {
            try {
                j10.add(Long.valueOf(this.f13966a.m(t10)));
            } catch (SQLiteConstraintException e10) {
                a(e10);
                this.f13967b.j(t10);
                j10.add(-1L);
            }
        }
        return u.b(j10);
    }
}
