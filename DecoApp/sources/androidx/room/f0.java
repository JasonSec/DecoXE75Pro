package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.tpresourceupdate.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010<\u001a\u00020\u0001\u0012\u0006\u0010@\u001a\u00020=\u0012\u0006\u0010D\u001a\u00020A¢\u0006\u0004\ba\u0010bJ\t\u0010\u0003\u001a\u00020\u0002H\u0001J6\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\r\u001a\u00020\u0002H\u0001J\t\u0010\u000f\u001a\u00020\u000eH\u0001J.\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0014\b\u0001\u0010\u0011\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0014\u001a\u00020\u000eH\u0001J!\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001J\u0011\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\nH\u0001J\u0011\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u000eH\u0001J\u0011\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0001J\u0011\u0010\"\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\nH\u0001J\u0011\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0018H\u0001JF\u0010%\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007H\u0001¢\u0006\u0004\b%\u0010&J\t\u0010'\u001a\u00020\u000eH\u0001J\u0011\u0010'\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020\u0018H\u0001J\u0010\u0010*\u001a\u00020)2\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010+\u001a\u00020\u0002H\u0016J\b\u0010,\u001a\u00020\u0002H\u0016J\u0010\u0010/\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0016J\u0010\u00100\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-H\u0016J\b\u00101\u001a\u00020\u0002H\u0016J\b\u00102\u001a\u00020\u0002H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00103\u001a\u00020\u0004H\u0016J)\u00103\u001a\u0002042\u0006\u00103\u001a\u00020\u00042\u0010\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b3\u00105J\u0010\u00103\u001a\u0002042\u0006\u00103\u001a\u000206H\u0016J\u001a\u00103\u001a\u0002042\u0006\u00103\u001a\u0002062\b\u00108\u001a\u0004\u0018\u000107H\u0016J\u0010\u00109\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J)\u00109\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00042\u0010\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0004\b9\u0010\u0013R\u0014\u0010<\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR(\u0010I\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040F\u0018\u00010E8VX\u0005¢\u0006\u0006\u001a\u0004\bG\u0010HR\u0014\u0010J\u001a\u00020\u000e8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020\u000e8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bL\u0010KR\u0014\u0010N\u001a\u00020\u000e8VX\u0005¢\u0006\u0006\u001a\u0004\bM\u0010KR\u0014\u0010O\u001a\u00020\u000e8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bO\u0010KR\u0014\u0010P\u001a\u00020\u000e8\u0016X\u0005¢\u0006\u0006\u001a\u0004\bP\u0010KR\u0014\u0010Q\u001a\u00020\u000e8WX\u0005¢\u0006\u0006\u001a\u0004\bQ\u0010KR\u0014\u0010T\u001a\u00020\u00188\u0016X\u0005¢\u0006\u0006\u001a\u0004\bR\u0010SR\u001c\u0010X\u001a\u00020\u00188\u0016@\u0016X\u000f¢\u0006\f\u001a\u0004\bU\u0010S\"\u0004\bV\u0010WR\u0016\u0010[\u001a\u0004\u0018\u00010\u00048\u0016X\u0005¢\u0006\u0006\u001a\u0004\bY\u0010ZR\u001c\u0010`\u001a\u00020\n8\u0016@\u0016X\u000f¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006c"}, d2 = {"Landroidx/room/f0;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Lkotlin/d1;", "close", "", "table", "whereClause", "", "", "whereArgs", "", "delete", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "disableWriteAheadLogging", "", "enableWriteAheadLogging", "sql", "bindArgs", "F1", "(Ljava/lang/String;[Ljava/lang/Object;)V", "inTransaction", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "", "insert", "newVersion", "needUpgrade", "enabled", "setForeignKeyConstraintsEnabled", "Ljava/util/Locale;", "locale", "setLocale", "cacheSize", "setMaxSqlCacheSize", "numBytes", "setMaximumSize", "update", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "yieldIfContendedSafely", "sleepAfterYieldDelayMillis", "Landroidx/sqlite/db/SupportSQLiteStatement;", "compileStatement", "beginTransaction", "beginTransactionNonExclusive", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "beginTransactionWithListener", "beginTransactionWithListenerNonExclusive", "endTransaction", "setTransactionSuccessful", "query", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Landroid/os/CancellationSignal;", "cancellationSignal", "execSQL", "a", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "delegate", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "Landroidx/room/RoomDatabase$f;", "c", "Landroidx/room/RoomDatabase$f;", "queryCallback", "", "Landroid/util/Pair;", "getAttachedDbs", "()Ljava/util/List;", "attachedDbs", "isDatabaseIntegrityOk", "()Z", "isDbLockedByCurrentThread", "Q0", "isExecPerConnectionSQLSupported", "isOpen", "isReadOnly", "isWriteAheadLoggingEnabled", "getMaximumSize", "()J", "maximumSize", "getPageSize", "setPageSize", "(J)V", "pageSize", "getPath", "()Ljava/lang/String;", "path", "getVersion", "()I", "setVersion", "(I)V", "version", "<init>", "(Landroidx/sqlite/db/SupportSQLiteDatabase;Ljava/util/concurrent/Executor;Landroidx/room/RoomDatabase$f;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class f0 implements SupportSQLiteDatabase {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteDatabase f13957a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Executor f13958b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final RoomDatabase.f f13959c;

    public f0(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull Executor executor, @NotNull RoomDatabase.f fVar) {
        kotlin.jvm.internal.f0.p(supportSQLiteDatabase, "delegate");
        kotlin.jvm.internal.f0.p(executor, "queryCallbackExecutor");
        kotlin.jvm.internal.f0.p(fVar, "queryCallback");
        this.f13957a = supportSQLiteDatabase;
        this.f13958b = executor;
        this.f13959c = fVar;
    }

    /* access modifiers changed from: private */
    public static final void A(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("BEGIN DEFERRED TRANSACTION", CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void B(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("BEGIN EXCLUSIVE TRANSACTION", CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void C(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("BEGIN DEFERRED TRANSACTION", CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void D(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("END TRANSACTION", CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void F(f0 f0Var, String str) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(str, "$sql");
        f0Var.f13959c.a(str, CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void I(f0 f0Var, String str, List list) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(str, "$sql");
        kotlin.jvm.internal.f0.p(list, "$inputArguments");
        f0Var.f13959c.a(str, list);
    }

    /* access modifiers changed from: private */
    public static final void M(f0 f0Var, String str) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(str, "$query");
        f0Var.f13959c.a(str, CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void N(f0 f0Var, String str, Object[] objArr) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(str, "$query");
        kotlin.jvm.internal.f0.p(objArr, "$bindArgs");
        f0Var.f13959c.a(str, ArraysKt___ArraysKt.kz(objArr));
    }

    /* access modifiers changed from: private */
    public static final void O(f0 f0Var, SupportSQLiteQuery supportSQLiteQuery, i0 i0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(supportSQLiteQuery, "$query");
        kotlin.jvm.internal.f0.p(i0Var, "$queryInterceptorProgram");
        f0Var.f13959c.a(supportSQLiteQuery.c(), i0Var.a());
    }

    /* access modifiers changed from: private */
    public static final void P(f0 f0Var, SupportSQLiteQuery supportSQLiteQuery, i0 i0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        kotlin.jvm.internal.f0.p(supportSQLiteQuery, "$query");
        kotlin.jvm.internal.f0.p(i0Var, "$queryInterceptorProgram");
        f0Var.f13959c.a(supportSQLiteQuery.c(), i0Var.a());
    }

    /* access modifiers changed from: private */
    public static final void R(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("TRANSACTION SUCCESSFUL", CollectionsKt__CollectionsKt.F());
    }

    /* access modifiers changed from: private */
    public static final void z(f0 f0Var) {
        kotlin.jvm.internal.f0.p(f0Var, "this$0");
        f0Var.f13959c.a("BEGIN EXCLUSIVE TRANSACTION", CollectionsKt__CollectionsKt.F());
    }

    public void F1(@NotNull String str, @Nullable @SuppressLint({"ArrayReturn"}) Object[] objArr) {
        kotlin.jvm.internal.f0.p(str, "sql");
        this.f13957a.F1(str, objArr);
    }

    public boolean Q0() {
        return this.f13957a.Q0();
    }

    public void beginTransaction() {
        this.f13958b.execute(new b0(this));
        this.f13957a.beginTransaction();
    }

    public void beginTransactionNonExclusive() {
        this.f13958b.execute(new t(this));
        this.f13957a.beginTransactionNonExclusive();
    }

    public void beginTransactionWithListener(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
        kotlin.jvm.internal.f0.p(sQLiteTransactionListener, "transactionListener");
        this.f13958b.execute(new v(this));
        this.f13957a.beginTransactionWithListener(sQLiteTransactionListener);
    }

    public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
        kotlin.jvm.internal.f0.p(sQLiteTransactionListener, "transactionListener");
        this.f13958b.execute(new z(this));
        this.f13957a.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    public void close() {
        this.f13957a.close();
    }

    @NotNull
    public SupportSQLiteStatement compileStatement(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "sql");
        return new o0(this.f13957a.compileStatement(str), str, this.f13958b, this.f13959c);
    }

    public int delete(@NotNull String str, @Nullable String str2, @Nullable Object[] objArr) {
        kotlin.jvm.internal.f0.p(str, "table");
        return this.f13957a.delete(str, str2, objArr);
    }

    @RequiresApi(api = 16)
    public void disableWriteAheadLogging() {
        this.f13957a.disableWriteAheadLogging();
    }

    public boolean enableWriteAheadLogging() {
        return this.f13957a.enableWriteAheadLogging();
    }

    public void endTransaction() {
        this.f13958b.execute(new d0(this));
        this.f13957a.endTransaction();
    }

    public void execSQL(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "sql");
        this.f13958b.execute(new u(this, str));
        this.f13957a.execSQL(str);
    }

    public void execSQL(@NotNull String str, @NotNull Object[] objArr) {
        kotlin.jvm.internal.f0.p(str, "sql");
        kotlin.jvm.internal.f0.p(objArr, "bindArgs");
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(u.l(objArr));
        this.f13958b.execute(new e0(this, str, arrayList));
        this.f13957a.execSQL(str, new List[]{arrayList});
    }

    @Nullable
    public List<Pair<String, String>> getAttachedDbs() {
        return this.f13957a.getAttachedDbs();
    }

    public long getMaximumSize() {
        return this.f13957a.getMaximumSize();
    }

    public long getPageSize() {
        return this.f13957a.getPageSize();
    }

    @Nullable
    public String getPath() {
        return this.f13957a.getPath();
    }

    public int getVersion() {
        return this.f13957a.getVersion();
    }

    public boolean inTransaction() {
        return this.f13957a.inTransaction();
    }

    public long insert(@NotNull String str, int i10, @NotNull ContentValues contentValues) {
        kotlin.jvm.internal.f0.p(str, "table");
        kotlin.jvm.internal.f0.p(contentValues, b.f79973j);
        return this.f13957a.insert(str, i10, contentValues);
    }

    public boolean isDatabaseIntegrityOk() {
        return this.f13957a.isDatabaseIntegrityOk();
    }

    public boolean isDbLockedByCurrentThread() {
        return this.f13957a.isDbLockedByCurrentThread();
    }

    public boolean isOpen() {
        return this.f13957a.isOpen();
    }

    public boolean isReadOnly() {
        return this.f13957a.isReadOnly();
    }

    @RequiresApi(api = 16)
    public boolean isWriteAheadLoggingEnabled() {
        return this.f13957a.isWriteAheadLoggingEnabled();
    }

    public boolean needUpgrade(int i10) {
        return this.f13957a.needUpgrade(i10);
    }

    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
        kotlin.jvm.internal.f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        i0 i0Var = new i0();
        supportSQLiteQuery.e(i0Var);
        this.f13958b.execute(new a0(this, supportSQLiteQuery, i0Var));
        return this.f13957a.query(supportSQLiteQuery);
    }

    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery, @Nullable CancellationSignal cancellationSignal) {
        kotlin.jvm.internal.f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        i0 i0Var = new i0();
        supportSQLiteQuery.e(i0Var);
        this.f13958b.execute(new w(this, supportSQLiteQuery, i0Var));
        return this.f13957a.query(supportSQLiteQuery);
    }

    @NotNull
    public Cursor query(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, SearchIntents.EXTRA_QUERY);
        this.f13958b.execute(new c0(this, str));
        return this.f13957a.query(str);
    }

    @NotNull
    public Cursor query(@NotNull String str, @NotNull Object[] objArr) {
        kotlin.jvm.internal.f0.p(str, SearchIntents.EXTRA_QUERY);
        kotlin.jvm.internal.f0.p(objArr, "bindArgs");
        this.f13958b.execute(new x(this, str, objArr));
        return this.f13957a.query(str, objArr);
    }

    @RequiresApi(api = 16)
    public void setForeignKeyConstraintsEnabled(boolean z10) {
        this.f13957a.setForeignKeyConstraintsEnabled(z10);
    }

    public void setLocale(@NotNull Locale locale) {
        kotlin.jvm.internal.f0.p(locale, a.e.f49632f);
        this.f13957a.setLocale(locale);
    }

    public void setMaxSqlCacheSize(int i10) {
        this.f13957a.setMaxSqlCacheSize(i10);
    }

    public long setMaximumSize(long j10) {
        return this.f13957a.setMaximumSize(j10);
    }

    public void setPageSize(long j10) {
        this.f13957a.setPageSize(j10);
    }

    public void setTransactionSuccessful() {
        this.f13958b.execute(new y(this));
        this.f13957a.setTransactionSuccessful();
    }

    public void setVersion(int i10) {
        this.f13957a.setVersion(i10);
    }

    public int update(@NotNull String str, int i10, @NotNull ContentValues contentValues, @Nullable String str2, @Nullable Object[] objArr) {
        kotlin.jvm.internal.f0.p(str, "table");
        kotlin.jvm.internal.f0.p(contentValues, b.f79973j);
        return this.f13957a.update(str, i10, contentValues, str2, objArr);
    }

    public boolean yieldIfContendedSafely() {
        return this.f13957a.yieldIfContendedSafely();
    }

    public boolean yieldIfContendedSafely(long j10) {
        return this.f13957a.yieldIfContendedSafely(j10);
    }
}
