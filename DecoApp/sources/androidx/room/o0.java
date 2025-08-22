package androidx.room;

import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u001b\u001a\u00020\u0001\u0012\u0006\u0010\u001e\u001a\u00020\u000e\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#¢\u0006\u0004\b+\u0010,J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\t\u0010\b\u001a\u00020\u0006H\u0001J\b\u0010\t\u001a\u00020\u0006H\u0016J\b\u0010\n\u001a\u00020\u0002H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\n\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0002H\u0016J\u0018\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000bH\u0016J\u0018\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000eH\u0016J\u0018\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0016R\u0014\u0010\u001b\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040'8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006-"}, d2 = {"Landroidx/room/o0;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "", "bindIndex", "", "value", "Lkotlin/d1;", "q", "close", "execute", "executeUpdateDelete", "", "executeInsert", "simpleQueryForLong", "", "simpleQueryForString", "index", "bindNull", "bindLong", "", "bindDouble", "bindString", "", "bindBlob", "clearBindings", "a", "Landroidx/sqlite/db/SupportSQLiteStatement;", "delegate", "b", "Ljava/lang/String;", "sqlStatement", "Ljava/util/concurrent/Executor;", "c", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$f;", "d", "Landroidx/room/RoomDatabase$f;", "queryCallback", "", "e", "Ljava/util/List;", "bindArgsCache", "<init>", "(Landroidx/sqlite/db/SupportSQLiteStatement;Ljava/lang/String;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$f;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class o0 implements SupportSQLiteStatement {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteStatement f14027a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f14028b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f14029c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final RoomDatabase.f f14030d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final List<Object> f14031e = new ArrayList();

    public o0(@NotNull SupportSQLiteStatement supportSQLiteStatement, @NotNull String str, @NotNull Executor executor, @NotNull RoomDatabase.f fVar) {
        f0.p(supportSQLiteStatement, "delegate");
        f0.p(str, "sqlStatement");
        f0.p(executor, "queryCallbackExecutor");
        f0.p(fVar, "queryCallback");
        this.f14027a = supportSQLiteStatement;
        this.f14028b = str;
        this.f14029c = executor;
        this.f14030d = fVar;
    }

    /* access modifiers changed from: private */
    public static final void j(o0 o0Var) {
        f0.p(o0Var, "this$0");
        o0Var.f14030d.a(o0Var.f14028b, o0Var.f14031e);
    }

    /* access modifiers changed from: private */
    public static final void l(o0 o0Var) {
        f0.p(o0Var, "this$0");
        o0Var.f14030d.a(o0Var.f14028b, o0Var.f14031e);
    }

    /* access modifiers changed from: private */
    public static final void m(o0 o0Var) {
        f0.p(o0Var, "this$0");
        o0Var.f14030d.a(o0Var.f14028b, o0Var.f14031e);
    }

    private final void q(int i10, Object obj) {
        int i11 = i10 - 1;
        if (i11 >= this.f14031e.size()) {
            int size = (i11 - this.f14031e.size()) + 1;
            for (int i12 = 0; i12 < size; i12++) {
                this.f14031e.add((Object) null);
            }
        }
        this.f14031e.set(i11, obj);
    }

    /* access modifiers changed from: private */
    public static final void r(o0 o0Var) {
        f0.p(o0Var, "this$0");
        o0Var.f14030d.a(o0Var.f14028b, o0Var.f14031e);
    }

    /* access modifiers changed from: private */
    public static final void x(o0 o0Var) {
        f0.p(o0Var, "this$0");
        o0Var.f14030d.a(o0Var.f14028b, o0Var.f14031e);
    }

    public void bindBlob(int i10, @NotNull byte[] bArr) {
        f0.p(bArr, "value");
        q(i10, bArr);
        this.f14027a.bindBlob(i10, bArr);
    }

    public void bindDouble(int i10, double d10) {
        q(i10, Double.valueOf(d10));
        this.f14027a.bindDouble(i10, d10);
    }

    public void bindLong(int i10, long j10) {
        q(i10, Long.valueOf(j10));
        this.f14027a.bindLong(i10, j10);
    }

    public void bindNull(int i10) {
        Object[] array = this.f14031e.toArray(new Object[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        q(i10, Arrays.copyOf(array, array.length));
        this.f14027a.bindNull(i10);
    }

    public void bindString(int i10, @NotNull String str) {
        f0.p(str, "value");
        q(i10, str);
        this.f14027a.bindString(i10, str);
    }

    public void clearBindings() {
        this.f14031e.clear();
        this.f14027a.clearBindings();
    }

    public void close() {
        this.f14027a.close();
    }

    public void execute() {
        this.f14029c.execute(new k0(this));
        this.f14027a.execute();
    }

    public long executeInsert() {
        this.f14029c.execute(new l0(this));
        return this.f14027a.executeInsert();
    }

    public int executeUpdateDelete() {
        this.f14029c.execute(new j0(this));
        return this.f14027a.executeUpdateDelete();
    }

    public long simpleQueryForLong() {
        this.f14029c.execute(new n0(this));
        return this.f14027a.simpleQueryForLong();
    }

    @Nullable
    public String simpleQueryForString() {
        this.f14029c.execute(new m0(this));
        return this.f14027a.simpleQueryForString();
    }
}
