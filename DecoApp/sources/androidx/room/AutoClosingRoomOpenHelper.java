package androidx.room;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.android.gms.actions.SearchIntents;
import com.tplink.tpresourceupdate.b;
import gm.l;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import o1.c;
import ob.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0003!\"\bB\u0017\u0012\u0006\u0010\f\u001a\u00020\u0001\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0001J\b\u0010\u0007\u001a\u00020\u0005H\u0016R\u001a\u0010\f\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\r8\u0000X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0016X\u0005¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198WX\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198WX\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001b¨\u0006#"}, d2 = {"Landroidx/room/AutoClosingRoomOpenHelper;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Landroidx/room/f;", "", "enabled", "Lkotlin/d1;", "setWriteAheadLoggingEnabled", "close", "a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "getDelegate", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase;", "c", "Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase;", "autoClosingDb", "", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getWritableDatabase", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Landroidx/sqlite/db/SupportSQLiteOpenHelper;Landroidx/room/c;)V", "AutoClosingSupportSQLiteDatabase", "AutoClosingSupportSqliteStatement", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class AutoClosingRoomOpenHelper implements SupportSQLiteOpenHelper, f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final SupportSQLiteOpenHelper f13775a;
    @NotNull
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public final c f13776b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final AutoClosingSupportSQLiteDatabase f13777c;

    @Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010<\u001a\u00020:¢\u0006\u0004\bW\u0010XJ\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\b\u0010\u0011\u001a\u00020\u0010H\u0016J\b\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0004H\u0016J)\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00042\u0010\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001dH\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0017J \u0010%\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016J5\u0010(\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010\u00042\u0012\u0010'\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b(\u0010)JE\u0010*\u001a\u00020!2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\b\u0010&\u001a\u0004\u0018\u00010\u00042\u0012\u0010'\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019H\u0016¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J)\u0010,\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u001b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u001a0\u0019H\u0016¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020\u00102\u0006\u0010.\u001a\u00020!H\u0016J\u0010\u00102\u001a\u00020\u00022\u0006\u00101\u001a\u000200H\u0016J\u0010\u00104\u001a\u00020\u00022\u0006\u00103\u001a\u00020!H\u0016J\u0010\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u0010H\u0017J\b\u00107\u001a\u00020\u0010H\u0016J\b\u00108\u001a\u00020\u0002H\u0016J\b\u00109\u001a\u00020\u0002H\u0016R\u0014\u0010<\u001a\u00020:8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0014\u0010=\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R$\u0010?\u001a\u00020!2\u0006\u0010?\u001a\u00020!8V@VX\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020\u00138VX\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER$\u0010J\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00138V@VX\u000e¢\u0006\f\u001a\u0004\bG\u0010E\"\u0004\bH\u0010IR\u0014\u0010K\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\bK\u0010>R\u0014\u0010L\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\bL\u0010>R\u0016\u0010O\u001a\u0004\u0018\u00010\u00048VX\u0004¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0014\u0010P\u001a\u00020\u00108WX\u0004¢\u0006\u0006\u001a\u0004\bP\u0010>R(\u0010U\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040R\u0018\u00010Q8VX\u0004¢\u0006\u0006\u001a\u0004\bS\u0010TR\u0014\u0010V\u001a\u00020\u00108VX\u0004¢\u0006\u0006\u001a\u0004\bV\u0010>¨\u0006Y"}, d2 = {"Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "Lkotlin/d1;", "a", "", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "compileStatement", "beginTransaction", "beginTransactionNonExclusive", "Landroid/database/sqlite/SQLiteTransactionListener;", "transactionListener", "beginTransactionWithListener", "beginTransactionWithListenerNonExclusive", "endTransaction", "setTransactionSuccessful", "", "inTransaction", "yieldIfContendedSafely", "", "sleepAfterYieldDelayMillis", "numBytes", "setMaximumSize", "query", "Landroid/database/Cursor;", "", "", "bindArgs", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Landroid/os/CancellationSignal;", "cancellationSignal", "table", "", "conflictAlgorithm", "Landroid/content/ContentValues;", "values", "insert", "whereClause", "whereArgs", "delete", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)I", "update", "(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I", "execSQL", "(Ljava/lang/String;[Ljava/lang/Object;)V", "newVersion", "needUpgrade", "Ljava/util/Locale;", "locale", "setLocale", "cacheSize", "setMaxSqlCacheSize", "enabled", "setForeignKeyConstraintsEnabled", "enableWriteAheadLogging", "disableWriteAheadLogging", "close", "Landroidx/room/c;", "Landroidx/room/c;", "autoCloser", "isDbLockedByCurrentThread", "()Z", "version", "getVersion", "()I", "setVersion", "(I)V", "getMaximumSize", "()J", "maximumSize", "getPageSize", "setPageSize", "(J)V", "pageSize", "isReadOnly", "isOpen", "getPath", "()Ljava/lang/String;", "path", "isWriteAheadLoggingEnabled", "", "Landroid/util/Pair;", "getAttachedDbs", "()Ljava/util/List;", "attachedDbs", "isDatabaseIntegrityOk", "<init>", "(Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class AutoClosingSupportSQLiteDatabase implements SupportSQLiteDatabase {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f13778a;

        public AutoClosingSupportSQLiteDatabase(@NotNull c cVar) {
            f0.p(cVar, "autoCloser");
            this.f13778a = cVar;
        }

        public final void a() {
            this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pokeOpen$1.f13788a);
        }

        public void beginTransaction() {
            try {
                this.f13778a.n().beginTransaction();
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        public void beginTransactionNonExclusive() {
            try {
                this.f13778a.n().beginTransactionNonExclusive();
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        public void beginTransactionWithListener(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
            f0.p(sQLiteTransactionListener, "transactionListener");
            try {
                this.f13778a.n().beginTransactionWithListener(sQLiteTransactionListener);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        public void beginTransactionWithListenerNonExclusive(@NotNull SQLiteTransactionListener sQLiteTransactionListener) {
            f0.p(sQLiteTransactionListener, "transactionListener");
            try {
                this.f13778a.n().beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        public void close() throws IOException {
            this.f13778a.d();
        }

        @NotNull
        public SupportSQLiteStatement compileStatement(@NotNull String str) {
            f0.p(str, "sql");
            return new AutoClosingSupportSqliteStatement(str, this.f13778a);
        }

        public int delete(@NotNull String str, @Nullable String str2, @Nullable Object[] objArr) {
            f0.p(str, "table");
            return ((Number) this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$delete$1(str, str2, objArr))).intValue();
        }

        public void disableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        public boolean enableWriteAheadLogging() {
            throw new UnsupportedOperationException("Enable/disable write ahead logging on the OpenHelper instead of on the database directly.");
        }

        public void endTransaction() {
            if (this.f13778a.h() != null) {
                try {
                    SupportSQLiteDatabase h10 = this.f13778a.h();
                    f0.m(h10);
                    h10.endTransaction();
                } finally {
                    this.f13778a.e();
                }
            } else {
                throw new IllegalStateException("End transaction called but delegateDb is null".toString());
            }
        }

        public void execSQL(@NotNull String str) throws SQLException {
            f0.p(str, "sql");
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$1(str));
        }

        public void execSQL(@NotNull String str, @NotNull Object[] objArr) throws SQLException {
            f0.p(str, "sql");
            f0.p(objArr, "bindArgs");
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$execSQL$2(str, objArr));
        }

        @Nullable
        public List<Pair<String, String>> getAttachedDbs() {
            return (List) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$attachedDbs$1.f13779a);
        }

        public long getMaximumSize() {
            return ((Number) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$maximumSize$1.f13785a)).longValue();
        }

        public long getPageSize() {
            return ((Number) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$1.f13786a)).longValue();
        }

        @Nullable
        public String getPath() {
            return (String) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$path$1.f13787a);
        }

        public int getVersion() {
            return ((Number) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$1.f13789a)).intValue();
        }

        public boolean inTransaction() {
            if (this.f13778a.h() == null) {
                return false;
            }
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$inTransaction$1.f13780a)).booleanValue();
        }

        public long insert(@NotNull String str, int i10, @NotNull ContentValues contentValues) throws SQLException {
            f0.p(str, "table");
            f0.p(contentValues, b.f79973j);
            return ((Number) this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$insert$1(str, i10, contentValues))).longValue();
        }

        public boolean isDatabaseIntegrityOk() {
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDatabaseIntegrityOk$1.f13781a)).booleanValue();
        }

        public boolean isDbLockedByCurrentThread() {
            if (this.f13778a.h() == null) {
                return false;
            }
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isDbLockedByCurrentThread$1.f13782a)).booleanValue();
        }

        public boolean isOpen() {
            SupportSQLiteDatabase h10 = this.f13778a.h();
            if (h10 == null) {
                return false;
            }
            return h10.isOpen();
        }

        public boolean isReadOnly() {
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isReadOnly$1.f13783a)).booleanValue();
        }

        @RequiresApi(api = 16)
        public boolean isWriteAheadLoggingEnabled() {
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$isWriteAheadLoggingEnabled$1.f13784a)).booleanValue();
        }

        public boolean needUpgrade(int i10) {
            return ((Boolean) this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$needUpgrade$1(i10))).booleanValue();
        }

        @NotNull
        public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
            f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
            try {
                return new a(this.f13778a.n().query(supportSQLiteQuery), this.f13778a);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        @RequiresApi(api = 24)
        @NotNull
        public Cursor query(@NotNull SupportSQLiteQuery supportSQLiteQuery, @Nullable CancellationSignal cancellationSignal) {
            f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
            try {
                return new a(this.f13778a.n().query(supportSQLiteQuery, cancellationSignal), this.f13778a);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        @NotNull
        public Cursor query(@NotNull String str) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            try {
                return new a(this.f13778a.n().query(str), this.f13778a);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        @NotNull
        public Cursor query(@NotNull String str, @NotNull Object[] objArr) {
            f0.p(str, SearchIntents.EXTRA_QUERY);
            f0.p(objArr, "bindArgs");
            try {
                return new a(this.f13778a.n().query(str, objArr), this.f13778a);
            } catch (Throwable th2) {
                this.f13778a.e();
                throw th2;
            }
        }

        @RequiresApi(api = 16)
        public void setForeignKeyConstraintsEnabled(boolean z10) {
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setForeignKeyConstraintsEnabled$1(z10));
        }

        public void setLocale(@NotNull Locale locale) {
            f0.p(locale, a.e.f49632f);
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setLocale$1(locale));
        }

        public void setMaxSqlCacheSize(int i10) {
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaxSqlCacheSize$1(i10));
        }

        public long setMaximumSize(long j10) {
            return ((Number) this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$setMaximumSize$1(j10))).longValue();
        }

        public void setPageSize(long j10) {
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$pageSize$2(j10));
        }

        public void setTransactionSuccessful() {
            d1 d1Var;
            SupportSQLiteDatabase h10 = this.f13778a.h();
            if (h10 != null) {
                h10.setTransactionSuccessful();
                d1Var = d1.f92397a;
            } else {
                d1Var = null;
            }
            if (d1Var == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null".toString());
            }
        }

        public void setVersion(int i10) {
            this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$version$2(i10));
        }

        public int update(@NotNull String str, int i10, @NotNull ContentValues contentValues, @Nullable String str2, @Nullable Object[] objArr) {
            f0.p(str, "table");
            f0.p(contentValues, b.f79973j);
            return ((Number) this.f13778a.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$update$1(str, i10, contentValues, str2, objArr))).intValue();
        }

        public boolean yieldIfContendedSafely() {
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$1.f13790a)).booleanValue();
        }

        public boolean yieldIfContendedSafely(long j10) {
            return ((Boolean) this.f13778a.g(AutoClosingRoomOpenHelper$AutoClosingSupportSQLiteDatabase$yieldIfContendedSafely$2.f13791a)).booleanValue();
        }
    }

    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\"\u001a\u00020\u0015\u0012\u0006\u0010&\u001a\u00020#¢\u0006\u0004\b,\u0010-J)\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u00000\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0001H\u0002J\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\nH\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\nH\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0012H\u0016J\u0018\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u001aH\u0016J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0015H\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u001dH\u0016J\b\u0010\u001f\u001a\u00020\bH\u0016R\u0014\u0010\"\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R(\u0010+\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\f0'j\n\u0012\u0006\u0012\u0004\u0018\u00010\f`(8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Landroidx/room/AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement;", "Landroidx/sqlite/db/SupportSQLiteStatement;", "T", "Lkotlin/Function1;", "block", "g", "(Lgm/l;)Ljava/lang/Object;", "supportSQLiteStatement", "Lkotlin/d1;", "e", "", "bindIndex", "", "value", "h", "close", "execute", "executeUpdateDelete", "", "executeInsert", "simpleQueryForLong", "", "simpleQueryForString", "index", "bindNull", "bindLong", "", "bindDouble", "bindString", "", "bindBlob", "clearBindings", "a", "Ljava/lang/String;", "sql", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "c", "Ljava/util/ArrayList;", "binds", "<init>", "(Ljava/lang/String;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    private static final class AutoClosingSupportSqliteStatement implements SupportSQLiteStatement {
        /* access modifiers changed from: private */
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public final String f13792a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c f13793b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final ArrayList<Object> f13794c = new ArrayList<>();

        public AutoClosingSupportSqliteStatement(@NotNull String str, @NotNull c cVar) {
            f0.p(str, "sql");
            f0.p(cVar, "autoCloser");
            this.f13792a = str;
            this.f13793b = cVar;
        }

        /* access modifiers changed from: private */
        public final void e(SupportSQLiteStatement supportSQLiteStatement) {
            Iterator<T> it2 = this.f13794c.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                it2.next();
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                Object obj = this.f13794c.get(i10);
                if (obj == null) {
                    supportSQLiteStatement.bindNull(i11);
                } else if (obj instanceof Long) {
                    supportSQLiteStatement.bindLong(i11, ((Number) obj).longValue());
                } else if (obj instanceof Double) {
                    supportSQLiteStatement.bindDouble(i11, ((Number) obj).doubleValue());
                } else if (obj instanceof String) {
                    supportSQLiteStatement.bindString(i11, (String) obj);
                } else if (obj instanceof byte[]) {
                    supportSQLiteStatement.bindBlob(i11, (byte[]) obj);
                }
                i10 = i11;
            }
        }

        private final <T> T g(l<? super SupportSQLiteStatement, ? extends T> lVar) {
            return this.f13793b.g(new AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeSqliteStatementWithRefCount$1(this, lVar));
        }

        private final void h(int i10, Object obj) {
            int size;
            int i11 = i10 - 1;
            if (i11 >= this.f13794c.size() && (size = this.f13794c.size()) <= i11) {
                while (true) {
                    this.f13794c.add((Object) null);
                    if (size == i11) {
                        break;
                    }
                    size++;
                }
            }
            this.f13794c.set(i11, obj);
        }

        public void bindBlob(int i10, @NotNull byte[] bArr) {
            f0.p(bArr, "value");
            h(i10, bArr);
        }

        public void bindDouble(int i10, double d10) {
            h(i10, Double.valueOf(d10));
        }

        public void bindLong(int i10, long j10) {
            h(i10, Long.valueOf(j10));
        }

        public void bindNull(int i10) {
            h(i10, (Object) null);
        }

        public void bindString(int i10, @NotNull String str) {
            f0.p(str, "value");
            h(i10, str);
        }

        public void clearBindings() {
            this.f13794c.clear();
        }

        public void close() throws IOException {
        }

        public void execute() {
            g(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$execute$1.f13795a);
        }

        public long executeInsert() {
            return ((Number) g(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeInsert$1.f13796a)).longValue();
        }

        public int executeUpdateDelete() {
            return ((Number) g(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$executeUpdateDelete$1.f13797a)).intValue();
        }

        public long simpleQueryForLong() {
            return ((Number) g(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForLong$1.f13798a)).longValue();
        }

        @Nullable
        public String simpleQueryForString() {
            return (String) g(AutoClosingRoomOpenHelper$AutoClosingSupportSqliteStatement$simpleQueryForString$1.f13799a);
        }
    }

    @Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010G\u001a\u00020\u0001\u0012\u0006\u0010K\u001a\u00020H¢\u0006\u0004\bL\u0010MJ!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\u0001J\t\u0010\t\u001a\u00020\u0007H\u0001J\u0019\u0010\u000b\u001a\n \u0005*\u0004\u0018\u00010\n0\n2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\f\u001a\u00020\u0002H\u0001J\u0019\u0010\u000e\u001a\u00020\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0001J\u0019\u0010\u000f\u001a\u00020\u00022\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\r0\rH\u0001J\u0019\u0010\u0010\u001a\n \u0005*\u0004\u0018\u00010\r0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J6\u0010\u0012\u001a(\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\r0\r \u0005*\u0014\u0012\u000e\b\u0001\u0012\n \u0005*\u0004\u0018\u00010\r0\r\u0018\u00010\u00110\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0014\u001a\u00020\u0002H\u0001J\u0011\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u0018\u001a\n \u0005*\u0004\u0018\u00010\u00170\u0017H\u0001J\u0011\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010\u001e\u001a\u00020\u0002H\u0001J\u0011\u0010 \u001a\u00020\u001f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0019\u0010!\u001a\n \u0005*\u0004\u0018\u00010\r0\r2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010$\u001a\u00020#H\u0001J\t\u0010%\u001a\u00020#H\u0001J\t\u0010&\u001a\u00020#H\u0001J\t\u0010'\u001a\u00020#H\u0001J\t\u0010(\u001a\u00020#H\u0001J\t\u0010)\u001a\u00020#H\u0001J\u0011\u0010*\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\u0011\u0010+\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u0010,\u001a\u00020#H\u0001J\t\u0010-\u001a\u00020#H\u0001J\t\u0010.\u001a\u00020#H\u0001J\u0011\u0010/\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001J\t\u00100\u001a\u00020#H\u0001J\u0019\u00102\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010101H\u0001J\u0019\u00104\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010303H\u0001J\t\u00105\u001a\u00020#H\u0001J!\u00106\u001a\n \u0005*\u0004\u0018\u00010\u00170\u00172\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00170\u0017H\u0001J)\u00109\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u000107072\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010808H\u0001J\u0019\u0010:\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010101H\u0001J\u0019\u0010;\u001a\u00020\u00072\u000e\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010303H\u0001J\b\u0010<\u001a\u00020\u0007H\u0016J\u001e\u0010@\u001a\u00020\u00072\u0006\u0010=\u001a\u0002072\f\u0010?\u001a\b\u0012\u0004\u0012\u0002080>H\u0017J\b\u0010A\u001a\u000208H\u0017J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u0002080>H\u0017J\u0010\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020\u0017H\u0017R\u0014\u0010G\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006N"}, d2 = {"Landroidx/room/AutoClosingRoomOpenHelper$a;", "Landroid/database/Cursor;", "", "p0", "Landroid/database/CharArrayBuffer;", "kotlin.jvm.PlatformType", "p1", "Lkotlin/d1;", "copyStringToBuffer", "deactivate", "", "getBlob", "getColumnCount", "", "getColumnIndex", "getColumnIndexOrThrow", "getColumnName", "", "getColumnNames", "()[Ljava/lang/String;", "getCount", "", "getDouble", "Landroid/os/Bundle;", "getExtras", "", "getFloat", "getInt", "", "getLong", "getPosition", "", "getShort", "getString", "getType", "", "getWantsAllOnMoveCalls", "isAfterLast", "isBeforeFirst", "isClosed", "isFirst", "isLast", "isNull", "move", "moveToFirst", "moveToLast", "moveToNext", "moveToPosition", "moveToPrevious", "Landroid/database/ContentObserver;", "registerContentObserver", "Landroid/database/DataSetObserver;", "registerDataSetObserver", "requery", "respond", "Landroid/content/ContentResolver;", "Landroid/net/Uri;", "setNotificationUri", "unregisterContentObserver", "unregisterDataSetObserver", "close", "cr", "", "uris", "setNotificationUris", "getNotificationUri", "getNotificationUris", "extras", "setExtras", "a", "Landroid/database/Cursor;", "delegate", "Landroidx/room/c;", "b", "Landroidx/room/c;", "autoCloser", "<init>", "(Landroid/database/Cursor;Landroidx/room/c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    private static final class a implements Cursor {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Cursor f13800a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final c f13801b;

        public a(@NotNull Cursor cursor, @NotNull c cVar) {
            f0.p(cursor, "delegate");
            f0.p(cVar, "autoCloser");
            this.f13800a = cursor;
            this.f13801b = cVar;
        }

        public void close() {
            this.f13800a.close();
            this.f13801b.e();
        }

        public void copyStringToBuffer(int i10, CharArrayBuffer charArrayBuffer) {
            this.f13800a.copyStringToBuffer(i10, charArrayBuffer);
        }

        @Deprecated(message = "Deprecated in Java")
        public void deactivate() {
            this.f13800a.deactivate();
        }

        public byte[] getBlob(int i10) {
            return this.f13800a.getBlob(i10);
        }

        public int getColumnCount() {
            return this.f13800a.getColumnCount();
        }

        public int getColumnIndex(String str) {
            return this.f13800a.getColumnIndex(str);
        }

        public int getColumnIndexOrThrow(String str) {
            return this.f13800a.getColumnIndexOrThrow(str);
        }

        public String getColumnName(int i10) {
            return this.f13800a.getColumnName(i10);
        }

        public String[] getColumnNames() {
            return this.f13800a.getColumnNames();
        }

        public int getCount() {
            return this.f13800a.getCount();
        }

        public double getDouble(int i10) {
            return this.f13800a.getDouble(i10);
        }

        public Bundle getExtras() {
            return this.f13800a.getExtras();
        }

        public float getFloat(int i10) {
            return this.f13800a.getFloat(i10);
        }

        public int getInt(int i10) {
            return this.f13800a.getInt(i10);
        }

        public long getLong(int i10) {
            return this.f13800a.getLong(i10);
        }

        @RequiresApi(api = 19)
        @NotNull
        public Uri getNotificationUri() {
            return c.b.a(this.f13800a);
        }

        @RequiresApi(api = 29)
        @NotNull
        public List<Uri> getNotificationUris() {
            return c.e.a(this.f13800a);
        }

        public int getPosition() {
            return this.f13800a.getPosition();
        }

        public short getShort(int i10) {
            return this.f13800a.getShort(i10);
        }

        public String getString(int i10) {
            return this.f13800a.getString(i10);
        }

        public int getType(int i10) {
            return this.f13800a.getType(i10);
        }

        public boolean getWantsAllOnMoveCalls() {
            return this.f13800a.getWantsAllOnMoveCalls();
        }

        public boolean isAfterLast() {
            return this.f13800a.isAfterLast();
        }

        public boolean isBeforeFirst() {
            return this.f13800a.isBeforeFirst();
        }

        public boolean isClosed() {
            return this.f13800a.isClosed();
        }

        public boolean isFirst() {
            return this.f13800a.isFirst();
        }

        public boolean isLast() {
            return this.f13800a.isLast();
        }

        public boolean isNull(int i10) {
            return this.f13800a.isNull(i10);
        }

        public boolean move(int i10) {
            return this.f13800a.move(i10);
        }

        public boolean moveToFirst() {
            return this.f13800a.moveToFirst();
        }

        public boolean moveToLast() {
            return this.f13800a.moveToLast();
        }

        public boolean moveToNext() {
            return this.f13800a.moveToNext();
        }

        public boolean moveToPosition(int i10) {
            return this.f13800a.moveToPosition(i10);
        }

        public boolean moveToPrevious() {
            return this.f13800a.moveToPrevious();
        }

        public void registerContentObserver(ContentObserver contentObserver) {
            this.f13800a.registerContentObserver(contentObserver);
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.f13800a.registerDataSetObserver(dataSetObserver);
        }

        @Deprecated(message = "Deprecated in Java")
        public boolean requery() {
            return this.f13800a.requery();
        }

        public Bundle respond(Bundle bundle) {
            return this.f13800a.respond(bundle);
        }

        @RequiresApi(api = 23)
        public void setExtras(@NotNull Bundle bundle) {
            f0.p(bundle, "extras");
            c.d.a(this.f13800a, bundle);
        }

        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.f13800a.setNotificationUri(contentResolver, uri);
        }

        @RequiresApi(api = 29)
        public void setNotificationUris(@NotNull ContentResolver contentResolver, @NotNull List<? extends Uri> list) {
            f0.p(contentResolver, "cr");
            f0.p(list, "uris");
            c.e.b(this.f13800a, contentResolver, list);
        }

        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.f13800a.unregisterContentObserver(contentObserver);
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.f13800a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    public AutoClosingRoomOpenHelper(@NotNull SupportSQLiteOpenHelper supportSQLiteOpenHelper, @NotNull c cVar) {
        f0.p(supportSQLiteOpenHelper, "delegate");
        f0.p(cVar, "autoCloser");
        this.f13775a = supportSQLiteOpenHelper;
        this.f13776b = cVar;
        cVar.o(getDelegate());
        this.f13777c = new AutoClosingSupportSQLiteDatabase(cVar);
    }

    public void close() {
        this.f13777c.close();
    }

    @Nullable
    public String getDatabaseName() {
        return this.f13775a.getDatabaseName();
    }

    @NotNull
    public SupportSQLiteOpenHelper getDelegate() {
        return this.f13775a;
    }

    @RequiresApi(api = 24)
    @NotNull
    public SupportSQLiteDatabase getReadableDatabase() {
        this.f13777c.a();
        return this.f13777c;
    }

    @RequiresApi(api = 24)
    @NotNull
    public SupportSQLiteDatabase getWritableDatabase() {
        this.f13777c.a();
        return this.f13777c;
    }

    @RequiresApi(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z10) {
        this.f13775a.setWriteAheadLoggingEnabled(z10);
    }
}
