package androidx.sqlite.db.framework;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.android.gms.actions.SearchIntents;
import gm.r;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o1.c;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\b\u0000\u0018\u0000 b2\u00020\u0001:\u0002=BB\u000f\u0012\u0006\u0010?\u001a\u00020:¢\u0006\u0004\b`\u0010aJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0010\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J+\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0018\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0002H\u0016J)\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u00022\u0010\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001eH\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0017J \u0010&\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$H\u0016J5\u0010)\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0012\u0010(\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b)\u0010*JE\u0010+\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010\u00022\u0012\u0010(\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J)\u0010-\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0018\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00170\u0016H\u0016¢\u0006\u0004\b-\u0010\u001aJ\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\"H\u0016J\u0010\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u000200H\u0016J\u0010\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020\"H\u0016J\u0010\u00106\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u000fH\u0017J\b\u00107\u001a\u00020\u000fH\u0016J\b\u00108\u001a\u00020\u0006H\u0017J\b\u00109\u001a\u00020\u0006H\u0016J\u000e\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:R\u0014\u0010?\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R.\u0010F\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020A\u0018\u00010@8\u0016X\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER\u0014\u0010G\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bG\u0010HR$\u0010N\u001a\u00020\"2\u0006\u0010I\u001a\u00020\"8V@VX\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010S\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128V@VX\u000e¢\u0006\f\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bT\u0010HR$\u0010X\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00128V@VX\u000e¢\u0006\f\u001a\u0004\bV\u0010P\"\u0004\bW\u0010RR\u0014\u0010Y\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bY\u0010HR\u0014\u0010Z\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010HR\u0016\u0010]\u001a\u0004\u0018\u00010\u00028VX\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0014\u0010^\u001a\u00020\u000f8WX\u0004¢\u0006\u0006\u001a\u0004\b^\u0010HR\u0014\u0010_\u001a\u00020\u000f8VX\u0004¢\u0006\u0006\u001a\u0004\b_\u0010H¨\u0006c"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "compileStatement", "Lkotlin/d1;", "beginTransaction", "beginTransactionNonExclusive", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "beginTransactionWithListener", "beginTransactionWithListenerNonExclusive", "endTransaction", "setTransactionSuccessful", "", "inTransaction", "yieldIfContendedSafely", "", "sleepAfterYieldDelayMillis", "numBytes", "setMaximumSize", "", "", "bindArgs", "F1", "(Ljava/lang/String;[Ljava/lang/Object;)V", "query", "Landroid/database/Cursor;", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Landroid/os/CancellationSignal;", "cancellationSignal", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "insert", "whereClause", "whereArgs", "delete", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "update", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "execSQL", "newVersion", "needUpgrade", "Ljava/util/Locale;", "locale", "setLocale", "cacheSize", "setMaxSqlCacheSize", "enabled", "setForeignKeyConstraintsEnabled", "enableWriteAheadLogging", "disableWriteAheadLogging", "close", "Landroid/database/sqlite/SQLiteDatabase;", "sqLiteDatabase", "e", "a", "Landroid/database/sqlite/SQLiteDatabase;", "delegate", "", "Landroid/util/Pair;", "b", "Ljava/util/List;", "getAttachedDbs", "()Ljava/util/List;", "attachedDbs", "isDbLockedByCurrentThread", "()Z", "value", "getVersion", "()I", "setVersion", "(I)V", "version", "getMaximumSize", "()J", "j", "(J)V", "maximumSize", "Q0", "isExecPerConnectionSQLSupported", "getPageSize", "setPageSize", "pageSize", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "isWriteAheadLoggingEnabled", "isDatabaseIntegrityOk", "<init>", "(Landroid/database/sqlite/SQLiteDatabase;)V", "c", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
public final class FrameworkSQLiteDatabase implements SupportSQLiteDatabase {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f14276c = new b((u) null);
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f14277d = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f14278e = new String[0];
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SQLiteDatabase f14279a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final List<Pair<String, String>> f14280b;

    @RequiresApi(30)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase$a;", "", "Landroid/database/sqlite/SQLiteDatabase;", "sQLiteDatabase", "", "sql", "", "bindArgs", "Lkotlin/d1;", "a", "(Landroid/database/sqlite/SQLiteDatabase;Ljava/lang/String;[Ljava/lang/Object;)V", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f14281a = new a();

        private a() {
        }

        @DoNotInline
        public final void a(@NotNull SQLiteDatabase sQLiteDatabase, @NotNull String str, @Nullable Object[] objArr) {
            f0.p(sQLiteDatabase, "sQLiteDatabase");
            f0.p(str, "sql");
            sQLiteDatabase.execPerConnectionSQL(str, objArr);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005¨\u0006\t"}, d2 = {"Landroidx/sqlite/db/framework/FrameworkSQLiteDatabase$b;", "", "", "", "CONFLICT_VALUES", "[Ljava/lang/String;", "EMPTY_STRING_ARRAY", "<init>", "()V", "sqlite-framework_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(u uVar) {
            this();
        }
    }

    public FrameworkSQLiteDatabase(@NotNull SQLiteDatabase sQLiteDatabase) {
        f0.p(sQLiteDatabase, "delegate");
        this.f14279a = sQLiteDatabase;
        this.f14280b = sQLiteDatabase.getAttachedDbs();
    }

    /* access modifiers changed from: private */
    public static final Cursor g(r rVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        f0.p(rVar, "$tmp0");
        return (Cursor) rVar.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* access modifiers changed from: private */
    public static final Cursor h(SupportSQLiteQuery supportSQLiteQuery, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        f0.p(supportSQLiteQuery, "$query");
        f0.m(sQLiteQuery);
        supportSQLiteQuery.e(new f(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    public void F1(@NotNull String str, @Nullable Object[] objArr) {
        f0.p(str, "sql");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            a.f14281a.a(this.f14279a, str, objArr);
            return;
        }
        throw new UnsupportedOperationException("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: " + i10);
    }

    public boolean Q0() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public void beginTransaction() {
        this.f14279a.beginTransaction();
    }

    public void beginTransactionNonExclusive() {
        this.f14279a.beginTransactionNonExclusive();
    }

    public void beginTransactionWithListener(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
        f0.p(sQLiteTransactionListener, "transactionListener");
        this.f14279a.beginTransactionWithListener(sQLiteTransactionListener);
    }

    public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
        f0.p(sQLiteTransactionListener, "transactionListener");
        this.f14279a.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    public void close() throws IOException {
        this.f14279a.close();
    }

    @NotNull
    public SupportSQLiteStatement compileStatement(@NotNull String str) {
        f0.p(str, "sql");
        SQLiteStatement compileStatement = this.f14279a.compileStatement(str);
        f0.o(compileStatement, "delegate.compileStatement(sql)");
        return new g(compileStatement);
    }

    public int delete(@NotNull String str, @Nullable String str2, @Nullable Object[] objArr) {
        f0.p(str, "table");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM ");
        sb2.append(str);
        if (!(str2 == null || str2.length() == 0)) {
            sb2.append(" WHERE ");
            sb2.append(str2);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
        SupportSQLiteStatement compileStatement = compileStatement(sb3);
        o1.b.f16311c.b(compileStatement, objArr);
        return compileStatement.executeUpdateDelete();
    }

    @RequiresApi(api = 16)
    public void disableWriteAheadLogging() {
        c.a.d(this.f14279a);
    }

    public final boolean e(@NotNull SQLiteDatabase sQLiteDatabase) {
        f0.p(sQLiteDatabase, "sqLiteDatabase");
        return f0.g(this.f14279a, sQLiteDatabase);
    }

    public boolean enableWriteAheadLogging() {
        return this.f14279a.enableWriteAheadLogging();
    }

    public void endTransaction() {
        this.f14279a.endTransaction();
    }

    public void execSQL(@NotNull String str) throws SQLException {
        f0.p(str, "sql");
        this.f14279a.execSQL(str);
    }

    public void execSQL(@NotNull String str, @NotNull Object[] objArr) throws SQLException {
        f0.p(str, "sql");
        f0.p(objArr, "bindArgs");
        this.f14279a.execSQL(str, objArr);
    }

    @Nullable
    public List<Pair<String, String>> getAttachedDbs() {
        return this.f14280b;
    }

    public long getMaximumSize() {
        return this.f14279a.getMaximumSize();
    }

    public long getPageSize() {
        return this.f14279a.getPageSize();
    }

    @Nullable
    public String getPath() {
        return this.f14279a.getPath();
    }

    public int getVersion() {
        return this.f14279a.getVersion();
    }

    public boolean inTransaction() {
        return this.f14279a.inTransaction();
    }

    public long insert(@NotNull String str, int i10, @NotNull ContentValues contentValues) throws SQLException {
        f0.p(str, "table");
        f0.p(contentValues, com.tplink.tpresourceupdate.b.f79973j);
        return this.f14279a.insertWithOnConflict(str, (String) null, contentValues, i10);
    }

    public boolean isDatabaseIntegrityOk() {
        return this.f14279a.isDatabaseIntegrityOk();
    }

    public boolean isDbLockedByCurrentThread() {
        return this.f14279a.isDbLockedByCurrentThread();
    }

    public boolean isOpen() {
        return this.f14279a.isOpen();
    }

    public boolean isReadOnly() {
        return this.f14279a.isReadOnly();
    }

    @RequiresApi(api = 16)
    public boolean isWriteAheadLoggingEnabled() {
        return c.a.e(this.f14279a);
    }

    public void j(long j10) {
        this.f14279a.setMaximumSize(j10);
    }

    public boolean needUpgrade(int i10) {
        return this.f14279a.needUpgrade(i10);
    }

    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
        f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        Cursor rawQueryWithFactory = this.f14279a.rawQueryWithFactory(new b(new FrameworkSQLiteDatabase$query$cursorFactory$1(supportSQLiteQuery)), supportSQLiteQuery.c(), f14278e, (String) null);
        f0.o(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    @RequiresApi(16)
    @NotNull
    public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery, @Nullable CancellationSignal cancellationSignal) {
        f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        SQLiteDatabase sQLiteDatabase = this.f14279a;
        String c10 = supportSQLiteQuery.c();
        String[] strArr = f14278e;
        f0.m(cancellationSignal);
        return c.a.f(sQLiteDatabase, c10, strArr, (String) null, cancellationSignal, new a(supportSQLiteQuery));
    }

    @NotNull
    public Cursor query(@NotNull String str) {
        f0.p(str, SearchIntents.EXTRA_QUERY);
        return query((SupportSQLiteQuery) new o1.b(str));
    }

    @NotNull
    public Cursor query(@NotNull String str, @NotNull Object[] objArr) {
        f0.p(str, SearchIntents.EXTRA_QUERY);
        f0.p(objArr, "bindArgs");
        return query((SupportSQLiteQuery) new o1.b(str, objArr));
    }

    @RequiresApi(api = 16)
    public void setForeignKeyConstraintsEnabled(boolean z10) {
        c.a.g(this.f14279a, z10);
    }

    public void setLocale(@NotNull Locale locale) {
        f0.p(locale, a.e.f49632f);
        this.f14279a.setLocale(locale);
    }

    public void setMaxSqlCacheSize(int i10) {
        this.f14279a.setMaxSqlCacheSize(i10);
    }

    public long setMaximumSize(long j10) {
        this.f14279a.setMaximumSize(j10);
        return this.f14279a.getMaximumSize();
    }

    public void setPageSize(long j10) {
        this.f14279a.setPageSize(j10);
    }

    public void setTransactionSuccessful() {
        this.f14279a.setTransactionSuccessful();
    }

    public void setVersion(int i10) {
        this.f14279a.setVersion(i10);
    }

    public int update(@NotNull String str, int i10, @NotNull ContentValues contentValues, @Nullable String str2, @Nullable Object[] objArr) {
        f0.p(str, "table");
        f0.p(contentValues, com.tplink.tpresourceupdate.b.f79973j);
        int i11 = 0;
        if (contentValues.size() != 0) {
            int size = contentValues.size();
            int length = objArr == null ? size : objArr.length + size;
            Object[] objArr2 = new Object[length];
            StringBuilder sb2 = new StringBuilder();
            sb2.append("UPDATE ");
            sb2.append(f14277d[i10]);
            sb2.append(str);
            sb2.append(" SET ");
            for (String next : contentValues.keySet()) {
                sb2.append(i11 > 0 ? AppInfo.f17638o : "");
                sb2.append(next);
                objArr2[i11] = contentValues.get(next);
                sb2.append("=?");
                i11++;
            }
            if (objArr != null) {
                for (int i12 = size; i12 < length; i12++) {
                    objArr2[i12] = objArr[i12 - size];
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(" WHERE ");
                sb2.append(str2);
            }
            String sb3 = sb2.toString();
            f0.o(sb3, "StringBuilder().apply(builderAction).toString()");
            SupportSQLiteStatement compileStatement = compileStatement(sb3);
            o1.b.f16311c.b(compileStatement, objArr2);
            return compileStatement.executeUpdateDelete();
        }
        throw new IllegalArgumentException("Empty values".toString());
    }

    public boolean yieldIfContendedSafely() {
        return this.f14279a.yieldIfContendedSafely();
    }

    public boolean yieldIfContendedSafely(long j10) {
        return this.f14279a.yieldIfContendedSafely(j10);
    }
}
