package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.lifecycle.LiveData;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 )2\u00020\u0001:\u0005:#$47BX\b\u0007\u0012\u0006\u0010\u0014\u001a\u000209\u0012\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0>\u0012\u001d\u0010C\u001a\u0019\u0012\u0004\u0012\u00020\n\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\n0A¢\u0006\u0002\bB0>\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\bq\u0010rB%\b\u0017\u0012\u0006\u0010\u0014\u001a\u000209\u0012\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0004\bq\u0010sJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J'\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u000e\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0000¢\u0006\u0004\b \u0010\u0018J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0017J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0017J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0017J\u000f\u0010'\u001a\u00020&H\u0000¢\u0006\u0004\b'\u0010(J\b\u0010)\u001a\u00020\u0006H\u0016J\b\u0010*\u001a\u00020\u0006H\u0017J#\u0010,\u001a\u00020\u00062\u0012\u0010+\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\nH\u0007¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0002H\u0000¢\u0006\u0004\b.\u0010\u0016J\u000f\u0010/\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u0010\u0018J9\u00104\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u001002\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001H\u0017¢\u0006\u0004\b4\u00105JA\u00107\u001a\b\u0012\u0004\u0012\u00028\u000003\"\u0004\b\u0000\u001002\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t2\u0006\u00106\u001a\u00020&2\f\u00102\u001a\b\u0012\u0004\u0012\u00028\u000001H\u0017¢\u0006\u0004\b7\u00108R\u001a\u0010\u0014\u001a\u0002098\u0000X\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R \u0010@\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0>8\u0002X\u0004¢\u0006\u0006\n\u0004\b#\u0010?R+\u0010C\u001a\u0019\u0012\u0004\u0012\u00020\n\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\n0A¢\u0006\u0002\bB0>8\u0002X\u0004¢\u0006\u0006\n\u0004\b$\u0010?R&\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00040>8\u0000X\u0004¢\u0006\f\n\u0004\b4\u0010?\u001a\u0004\bD\u0010ER\"\u0010J\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t8\u0000X\u0004¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010KR\u001a\u0010Q\u001a\u00020L8GX\u0004¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010RR$\u0010Z\u001a\u0004\u0018\u00010T8\u0000@\u0000X\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bM\u0010W\"\u0004\bX\u0010YR\u0014\u0010]\u001a\u00020[8\u0002X\u0004¢\u0006\u0006\n\u0004\bO\u0010\\R\u0014\u0010a\u001a\u00020^8\u0002X\u0004¢\u0006\u0006\n\u0004\b_\u0010`R&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020c0b8\u0000X\u0004¢\u0006\f\n\u0004\bD\u0010d\u001a\u0004\bU\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010g8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bH\u0010hR\u0014\u0010k\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010jR\u0014\u0010l\u001a\u00020\u00018\u0002X\u0004¢\u0006\u0006\n\u0004\b,\u0010jR\u001a\u0010p\u001a\u00020m8\u0006X\u0004¢\u0006\f\n\u0004\b\u0017\u0010n\u0012\u0004\bo\u0010\u0018¨\u0006t"}, d2 = {"Landroidx/room/o;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "", "tableId", "Lkotlin/d1;", "z", "x", "", "", "tableNames", "C", "([Ljava/lang/String;)[Ljava/lang/String;", "names", "t", "Landroidx/room/c;", "autoCloser", "u", "(Landroidx/room/c;)V", "database", "n", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "p", "()V", "Landroid/content/Context;", "context", "name", "Landroid/content/Intent;", "serviceIntent", "w", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)V", "y", "Landroidx/room/o$c;", "observer", "b", "c", "s", "", "f", "()Z", "q", "r", "tables", "o", "([Ljava/lang/String;)V", "B", "A", "T", "Ljava/util/concurrent/Callable;", "computeFunction", "Landroidx/lifecycle/LiveData;", "d", "([Ljava/lang/String;Ljava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData;", "inTransaction", "e", "([Ljava/lang/String;ZLjava/util/concurrent/Callable;)Landroidx/lifecycle/LiveData;", "Landroidx/room/RoomDatabase;", "a", "Landroidx/room/RoomDatabase;", "h", "()Landroidx/room/RoomDatabase;", "", "Ljava/util/Map;", "shadowTablesMap", "", "Lkotlin/jvm/JvmSuppressWildcards;", "viewTables", "l", "()Ljava/util/Map;", "tableIdLookup", "[Ljava/lang/String;", "m", "()[Ljava/lang/String;", "tablesNames", "Landroidx/room/c;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "pendingRefresh", "Z", "initialized", "Landroidx/sqlite/db/SupportSQLiteStatement;", "i", "Landroidx/sqlite/db/SupportSQLiteStatement;", "()Landroidx/sqlite/db/SupportSQLiteStatement;", "v", "(Landroidx/sqlite/db/SupportSQLiteStatement;)V", "cleanupStatement", "Landroidx/room/o$b;", "Landroidx/room/o$b;", "observedTableTracker", "Landroidx/room/m;", "k", "Landroidx/room/m;", "invalidationLiveDataContainer", "Landroidx/arch/core/internal/b;", "Landroidx/room/o$d;", "Landroidx/arch/core/internal/b;", "()Landroidx/arch/core/internal/b;", "observerMap", "Landroidx/room/r;", "Landroidx/room/r;", "multiInstanceInvalidationClient", "Ljava/lang/Object;", "syncTriggersLock", "trackerLock", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getRefreshRunnable$annotations", "refreshRunnable", "<init>", "(Landroidx/room/RoomDatabase;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V", "(Landroidx/room/RoomDatabase;[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public class o {
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final a f13987q = new a((u) null);
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    private static final String[] f13988r = {"UPDATE", kl.c.f87122e, "INSERT"};
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    private static final String f13989s = "room_table_modification_log";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    private static final String f13990t = "table_id";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    private static final String f13991u = "invalidated";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    private static final String f13992v = "CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)";
    @NotNull

    /* renamed from: w  reason: collision with root package name */
    public static final String f13993w = "UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1";
    @NotNull

    /* renamed from: x  reason: collision with root package name */
    public static final String f13994x = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final RoomDatabase f13995a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, String> f13996b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<String>> f13997c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, Integer> f13998d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final String[] f13999e;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    public c f14000f;
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: g  reason: collision with root package name */
    private final AtomicBoolean f14001g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f14002h;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private volatile SupportSQLiteStatement f14003i;
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final b f14004j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private final m f14005k;
    @NotNull
    @GuardedBy("observerMap")

    /* renamed from: l  reason: collision with root package name */
    private final androidx.arch.core.internal.b<c, d> f14006l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private r f14007m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Object f14008n;
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    private final Object f14009o;
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @JvmField

    /* renamed from: p  reason: collision with root package name */
    public final Runnable f14010p;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u001f\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u001a\u0010\u000f\u001a\u00020\u00028\u0000XT¢\u0006\f\n\u0004\b\u000f\u0010\r\u0012\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u00028\u0000XT¢\u0006\f\n\u0004\b\u0012\u0010\r\u0012\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0014\u0010\rR\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0018\u0010\r¨\u0006\u001a"}, d2 = {"Landroidx/room/o$a;", "", "", "tableName", "triggerType", "d", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "Lkotlin/d1;", "a", "(Landroidx/sqlite/db/SupportSQLiteDatabase;)V", "CREATE_TRACKING_TABLE_SQL", "Ljava/lang/String;", "INVALIDATED_COLUMN_NAME", "RESET_UPDATED_TABLES_SQL", "getRESET_UPDATED_TABLES_SQL$room_runtime_release$annotations", "()V", "SELECT_UPDATED_TABLES_SQL", "getSELECT_UPDATED_TABLES_SQL$room_runtime_release$annotations", "TABLE_ID_COLUMN_NAME", "", "TRIGGERS", "[Ljava/lang/String;", "UPDATE_TABLE_NAME", "<init>", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @VisibleForTesting
        public static /* synthetic */ void b() {
        }

        @VisibleForTesting
        public static /* synthetic */ void c() {
        }

        public final void a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "database");
            if (supportSQLiteDatabase.isWriteAheadLoggingEnabled()) {
                supportSQLiteDatabase.beginTransactionNonExclusive();
            } else {
                supportSQLiteDatabase.beginTransaction();
            }
        }

        @NotNull
        public final String d(@NotNull String str, @NotNull String str2) {
            f0.p(str, "tableName");
            f0.p(str2, "triggerType");
            return "`room_table_modification_trigger_" + str + '_' + str2 + '`';
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0005\n\u0002\u0010\u0018\n\u0002\b\r\b\u0000\u0018\u0000 \u00072\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u001b\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0006\u001a\u00020\u00052\n\u0010\u0004\u001a\u00020\u0002\"\u00020\u0003J\u0012\u0010\u0007\u001a\u00020\u00052\n\u0010\u0004\u001a\u00020\u0002\"\u00020\u0003J\u0006\u0010\t\u001a\u00020\bJ\n\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0007R\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0014R\"\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\f\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, d2 = {"Landroidx/room/o$b;", "", "", "", "tableIds", "", "d", "e", "Lkotlin/d1;", "f", "c", "", "a", "[J", "b", "()[J", "tableObservers", "", "[Z", "triggerStates", "[I", "triggerStateChanges", "Z", "()Z", "g", "(Z)V", "needsSync", "tableCount", "<init>", "(I)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final a f14011e = new a((u) null);

        /* renamed from: f  reason: collision with root package name */
        public static final int f14012f = 0;

        /* renamed from: g  reason: collision with root package name */
        public static final int f14013g = 1;

        /* renamed from: h  reason: collision with root package name */
        public static final int f14014h = 2;
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final long[] f14015a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final boolean[] f14016b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final int[] f14017c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f14018d;

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Landroidx/room/o$b$a;", "", "", "ADD", "I", "NO_OP", "REMOVE", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }
        }

        public b(int i10) {
            this.f14015a = new long[i10];
            this.f14016b = new boolean[i10];
            this.f14017c = new int[i10];
        }

        public final boolean a() {
            return this.f14018d;
        }

        @NotNull
        public final long[] b() {
            return this.f14015a;
        }

        @VisibleForTesting
        @Nullable
        @JvmName(name = "getTablesToSync")
        public final int[] c() {
            synchronized (this) {
                if (!this.f14018d) {
                    return null;
                }
                long[] jArr = this.f14015a;
                int length = jArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    int i13 = 1;
                    boolean z10 = jArr[i10] > 0;
                    boolean[] zArr = this.f14016b;
                    if (z10 != zArr[i11]) {
                        int[] iArr = this.f14017c;
                        if (!z10) {
                            i13 = 2;
                        }
                        iArr[i11] = i13;
                    } else {
                        this.f14017c[i11] = 0;
                    }
                    zArr[i11] = z10;
                    i10++;
                    i11 = i12;
                }
                this.f14018d = false;
                int[] iArr2 = (int[]) this.f14017c.clone();
                return iArr2;
            }
        }

        public final boolean d(@NotNull int... iArr) {
            boolean z10;
            f0.p(iArr, "tableIds");
            synchronized (this) {
                z10 = false;
                for (int i10 : iArr) {
                    long[] jArr = this.f14015a;
                    long j10 = jArr[i10];
                    jArr[i10] = 1 + j10;
                    if (j10 == 0) {
                        z10 = true;
                        this.f14018d = true;
                    }
                }
                d1 d1Var = d1.f92397a;
            }
            return z10;
        }

        public final boolean e(@NotNull int... iArr) {
            boolean z10;
            f0.p(iArr, "tableIds");
            synchronized (this) {
                z10 = false;
                for (int i10 : iArr) {
                    long[] jArr = this.f14015a;
                    long j10 = jArr[i10];
                    jArr[i10] = j10 - 1;
                    if (j10 == 1) {
                        z10 = true;
                        this.f14018d = true;
                    }
                }
                d1 d1Var = d1.f92397a;
            }
            return z10;
        }

        public final void f() {
            synchronized (this) {
                Arrays.fill(this.f14016b, false);
                this.f14018d = true;
                d1 d1Var = d1.f92397a;
            }
        }

        public final void g(boolean z10) {
            this.f14018d = z10;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0007¢\u0006\u0004\b\u000f\u0010\u0010B%\b\u0014\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u0007\"\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0013J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&R\"\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u00078\u0000X\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8PX\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0014"}, d2 = {"Landroidx/room/o$c;", "", "", "", "tables", "Lkotlin/d1;", "c", "", "a", "[Ljava/lang/String;", "()[Ljava/lang/String;", "", "b", "()Z", "isRemote", "<init>", "([Ljava/lang/String;)V", "firstTable", "rest", "(Ljava/lang/String;[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final String[] f14019a;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        protected c(@org.jetbrains.annotations.NotNull java.lang.String r3, @org.jetbrains.annotations.NotNull java.lang.String... r4) {
            /*
                r2 = this;
                java.lang.String r0 = "firstTable"
                kotlin.jvm.internal.f0.p(r3, r0)
                java.lang.String r0 = "rest"
                kotlin.jvm.internal.f0.p(r4, r0)
                java.util.List r0 = kotlin.collections.u.j()
                r1 = r0
                java.util.Collection r1 = (java.util.Collection) r1
                boolean unused = kotlin.collections.z.q0(r1, r4)
                r0.add(r3)
                java.util.List r3 = kotlin.collections.u.b(r0)
                java.util.Collection r3 = (java.util.Collection) r3
                r4 = 0
                java.lang.String[] r4 = new java.lang.String[r4]
                java.lang.Object[] r3 = r3.toArray(r4)
                java.lang.String r4 = "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"
                kotlin.jvm.internal.f0.n(r3, r4)
                java.lang.String[] r3 = (java.lang.String[]) r3
                r2.<init>(r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.o.c.<init>(java.lang.String, java.lang.String[]):void");
        }

        public c(@NotNull String[] strArr) {
            f0.p(strArr, "tables");
            this.f14019a = strArr;
        }

        @NotNull
        public final String[] a() {
            return this.f14019a;
        }

        public boolean b() {
            return false;
        }

        public abstract void c(@NotNull Set<String> set);
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0016\u001a\u00020\u0012\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u0006\u001a\u00020\u00052\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\bH\u0000¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0000X\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0016\u001a\u00020\u00128\u0000X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001c\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019¨\u0006\u001d"}, d2 = {"Landroidx/room/o$d;", "", "", "", "invalidatedTablesIds", "Lkotlin/d1;", "c", "(Ljava/util/Set;)V", "", "", "tables", "d", "([Ljava/lang/String;)V", "Landroidx/room/o$c;", "a", "Landroidx/room/o$c;", "()Landroidx/room/o$c;", "observer", "", "b", "[I", "()[I", "tableIds", "[Ljava/lang/String;", "tableNames", "Ljava/util/Set;", "singleTableSet", "<init>", "(Landroidx/room/o$c;[I[Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final c f14020a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final int[] f14021b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final String[] f14022c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final Set<String> f14023d;

        public d(@NotNull c cVar, @NotNull int[] iArr, @NotNull String[] strArr) {
            f0.p(cVar, "observer");
            f0.p(iArr, "tableIds");
            f0.p(strArr, "tableNames");
            this.f14020a = cVar;
            this.f14021b = iArr;
            this.f14022c = strArr;
            boolean z10 = true;
            this.f14023d = (strArr.length == 0) ^ true ? e1.f(strArr[0]) : f1.k();
            if (!(iArr.length != strArr.length ? false : z10)) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }

        @NotNull
        public final c a() {
            return this.f14020a;
        }

        @NotNull
        public final int[] b() {
            return this.f14021b;
        }

        /* JADX WARNING: Removed duplicated region for block: B:17:0x0050  */
        /* JADX WARNING: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void c(@org.jetbrains.annotations.NotNull java.util.Set<java.lang.Integer> r9) {
            /*
                r8 = this;
                java.lang.String r0 = "invalidatedTablesIds"
                kotlin.jvm.internal.f0.p(r9, r0)
                int[] r0 = r8.f14021b
                int r1 = r0.length
                r2 = 1
                if (r1 == 0) goto L_0x0045
                r3 = 0
                if (r1 == r2) goto L_0x0036
                java.util.Set r0 = kotlin.collections.e1.d()
                int[] r1 = r8.f14021b
                int r4 = r1.length
                r5 = r3
            L_0x0016:
                if (r3 >= r4) goto L_0x0031
                r6 = r1[r3]
                int r7 = r5 + 1
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                boolean r6 = r9.contains(r6)
                if (r6 == 0) goto L_0x002d
                java.lang.String[] r6 = r8.f14022c
                r5 = r6[r5]
                r0.add(r5)
            L_0x002d:
                int r3 = r3 + 1
                r5 = r7
                goto L_0x0016
            L_0x0031:
                java.util.Set r9 = kotlin.collections.e1.a(r0)
                goto L_0x0049
            L_0x0036:
                r0 = r0[r3]
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                boolean r9 = r9.contains(r0)
                if (r9 == 0) goto L_0x0045
                java.util.Set<java.lang.String> r9 = r8.f14023d
                goto L_0x0049
            L_0x0045:
                java.util.Set r9 = kotlin.collections.f1.k()
            L_0x0049:
                boolean r0 = r9.isEmpty()
                r0 = r0 ^ r2
                if (r0 == 0) goto L_0x0055
                androidx.room.o$c r0 = r8.f14020a
                r0.c(r9)
            L_0x0055:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.o.d.c(java.util.Set):void");
        }

        /* JADX WARNING: Removed duplicated region for block: B:25:0x0059  */
        /* JADX WARNING: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void d(@org.jetbrains.annotations.NotNull java.lang.String[] r12) {
            /*
                r11 = this;
                java.lang.String r0 = "tables"
                kotlin.jvm.internal.f0.p(r12, r0)
                java.lang.String[] r0 = r11.f14022c
                int r0 = r0.length
                r1 = 1
                if (r0 == 0) goto L_0x004e
                r2 = 0
                if (r0 == r1) goto L_0x0034
                java.util.Set r0 = kotlin.collections.e1.d()
                int r3 = r12.length
                r4 = r2
            L_0x0014:
                if (r4 >= r3) goto L_0x002f
                r5 = r12[r4]
                java.lang.String[] r6 = r11.f14022c
                int r7 = r6.length
                r8 = r2
            L_0x001c:
                if (r8 >= r7) goto L_0x002c
                r9 = r6[r8]
                boolean r10 = kotlin.text.u.K1(r9, r5, r1)
                if (r10 == 0) goto L_0x0029
                r0.add(r9)
            L_0x0029:
                int r8 = r8 + 1
                goto L_0x001c
            L_0x002c:
                int r4 = r4 + 1
                goto L_0x0014
            L_0x002f:
                java.util.Set r12 = kotlin.collections.e1.a(r0)
                goto L_0x0052
            L_0x0034:
                int r0 = r12.length
                r3 = r2
            L_0x0036:
                if (r3 >= r0) goto L_0x0049
                r4 = r12[r3]
                java.lang.String[] r5 = r11.f14022c
                r5 = r5[r2]
                boolean r4 = kotlin.text.u.K1(r4, r5, r1)
                if (r4 == 0) goto L_0x0046
                r2 = r1
                goto L_0x0049
            L_0x0046:
                int r3 = r3 + 1
                goto L_0x0036
            L_0x0049:
                if (r2 == 0) goto L_0x004e
                java.util.Set<java.lang.String> r12 = r11.f14023d
                goto L_0x0052
            L_0x004e:
                java.util.Set r12 = kotlin.collections.f1.k()
            L_0x0052:
                boolean r0 = r12.isEmpty()
                r0 = r0 ^ r1
                if (r0 == 0) goto L_0x005e
                androidx.room.o$c r0 = r11.f14020a
                r0.c(r12)
            L_0x005e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.o.d.d(java.lang.String[]):void");
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016R\u0017\u0010\f\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\r8\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Landroidx/room/o$e;", "Landroidx/room/o$c;", "", "", "tables", "Lkotlin/d1;", "c", "Landroidx/room/o;", "b", "Landroidx/room/o;", "e", "()Landroidx/room/o;", "tracker", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "d", "()Ljava/lang/ref/WeakReference;", "delegateRef", "delegate", "<init>", "(Landroidx/room/o;Landroidx/room/o$c;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class e extends c {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final o f14024b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final WeakReference<c> f14025c;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public e(@NotNull o oVar, @NotNull c cVar) {
            super(cVar.a());
            f0.p(oVar, "tracker");
            f0.p(cVar, "delegate");
            this.f14024b = oVar;
            this.f14025c = new WeakReference<>(cVar);
        }

        public void c(@NotNull Set<String> set) {
            f0.p(set, "tables");
            c cVar = this.f14025c.get();
            if (cVar == null) {
                this.f14024b.s(this);
            } else {
                cVar.c(set);
            }
        }

        @NotNull
        public final WeakReference<c> d() {
            return this.f14025c;
        }

        @NotNull
        public final o e() {
            return this.f14024b;
        }
    }

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"androidx/room/o$f", "Ljava/lang/Runnable;", "", "", "a", "Lkotlin/d1;", "run", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ o f14026a;

        f(o oVar) {
            this.f14026a = oVar;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x0068, code lost:
            r2 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0069, code lost:
            kotlin.io.b.a(r0, r1);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x006c, code lost:
            throw r2;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.Set<java.lang.Integer> a() {
            /*
                r5 = this;
                androidx.room.o r0 = r5.f14026a
                java.util.Set r1 = kotlin.collections.e1.d()
                androidx.room.RoomDatabase r0 = r0.h()
                o1.b r2 = new o1.b
                java.lang.String r3 = "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"
                r2.<init>(r3)
                r3 = 2
                r4 = 0
                android.database.Cursor r0 = androidx.room.RoomDatabase.K(r0, r2, r4, r3, r4)
            L_0x0017:
                boolean r2 = r0.moveToNext()     // Catch:{ all -> 0x0066 }
                if (r2 == 0) goto L_0x002a
                r2 = 0
                int r2 = r0.getInt(r2)     // Catch:{ all -> 0x0066 }
                java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ all -> 0x0066 }
                r1.add(r2)     // Catch:{ all -> 0x0066 }
                goto L_0x0017
            L_0x002a:
                kotlin.d1 r2 = kotlin.d1.f92397a     // Catch:{ all -> 0x0066 }
                kotlin.io.b.a(r0, r4)
                java.util.Set r0 = kotlin.collections.e1.a(r1)
                boolean r1 = r0.isEmpty()
                r1 = r1 ^ 1
                if (r1 == 0) goto L_0x0065
                androidx.room.o r1 = r5.f14026a
                androidx.sqlite.db.SupportSQLiteStatement r1 = r1.g()
                java.lang.String r2 = "Required value was null."
                if (r1 == 0) goto L_0x005b
                androidx.room.o r1 = r5.f14026a
                androidx.sqlite.db.SupportSQLiteStatement r1 = r1.g()
                if (r1 == 0) goto L_0x0051
                r1.executeUpdateDelete()
                goto L_0x0065
            L_0x0051:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L_0x005b:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = r2.toString()
                r0.<init>(r1)
                throw r0
            L_0x0065:
                return r0
            L_0x0066:
                r1 = move-exception
                throw r1     // Catch:{ all -> 0x0068 }
            L_0x0068:
                r2 = move-exception
                kotlin.io.b.a(r0, r1)
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.o.f.a():java.util.Set");
        }

        /* JADX WARNING: Code restructure failed: missing block: B:26:0x0080, code lost:
            if (r0 != null) goto L_0x0082;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x0082, code lost:
            r0.e();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a2, code lost:
            if (r0 == null) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:44:0x00ba, code lost:
            if (r0 == null) goto L_0x00bd;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:46:0x00c2, code lost:
            if ((!r3.isEmpty()) == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:47:0x00c4, code lost:
            r0 = r5.f14026a.i();
            r1 = r5.f14026a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:48:0x00cc, code lost:
            monitor-enter(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
            r1 = r1.i().iterator();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d9, code lost:
            if (r1.hasNext() == false) goto L_0x00eb;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:53:0x00db, code lost:
            ((androidx.room.o.d) ((java.util.Map.Entry) r1.next()).getValue()).c(r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:0x00eb, code lost:
            r1 = kotlin.d1.f92397a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:55:0x00ed, code lost:
            monitor-exit(r0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
                androidx.room.o r0 = r5.f14026a
                androidx.room.RoomDatabase r0 = r0.h()
                java.util.concurrent.locks.Lock r0 = r0.o()
                r0.lock()
                r1 = 1
                androidx.room.o r2 = r5.f14026a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                boolean r2 = r2.f()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 != 0) goto L_0x0025
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x0024
                r0.e()
            L_0x0024:
                return
            L_0x0025:
                androidx.room.o r2 = r5.f14026a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                java.util.concurrent.atomic.AtomicBoolean r2 = r2.j()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r3 = 0
                boolean r2 = r2.compareAndSet(r1, r3)     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 != 0) goto L_0x0041
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x0040
                r0.e()
            L_0x0040:
                return
            L_0x0041:
                androidx.room.o r2 = r5.f14026a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.room.RoomDatabase r2 = r2.h()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                boolean r2 = r2.z()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                if (r2 == 0) goto L_0x005c
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x005b
                r0.e()
            L_0x005b:
                return
            L_0x005c:
                androidx.room.o r2 = r5.f14026a     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.room.RoomDatabase r2 = r2.h()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.sqlite.db.SupportSQLiteOpenHelper r2 = r2.s()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                androidx.sqlite.db.SupportSQLiteDatabase r2 = r2.getWritableDatabase()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r2.beginTransactionNonExclusive()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                java.util.Set r3 = r5.a()     // Catch:{ all -> 0x0086 }
                r2.setTransactionSuccessful()     // Catch:{ all -> 0x0086 }
                r2.endTransaction()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x00bd
            L_0x0082:
                r0.e()
                goto L_0x00bd
            L_0x0086:
                r3 = move-exception
                r2.endTransaction()     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
                throw r3     // Catch:{ IllegalStateException -> 0x00a5, SQLiteException -> 0x008d }
            L_0x008b:
                r1 = move-exception
                goto L_0x00f3
            L_0x008d:
                r2 = move-exception
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch:{ all -> 0x008b }
                java.util.Set r3 = kotlin.collections.f1.k()     // Catch:{ all -> 0x008b }
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x00bd
                goto L_0x0082
            L_0x00a5:
                r2 = move-exception
                java.lang.String r3 = "ROOM"
                java.lang.String r4 = "Cannot run invalidation tracker. Is the db closed?"
                android.util.Log.e(r3, r4, r2)     // Catch:{ all -> 0x008b }
                java.util.Set r3 = kotlin.collections.f1.k()     // Catch:{ all -> 0x008b }
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x00bd
                goto L_0x0082
            L_0x00bd:
                boolean r0 = r3.isEmpty()
                r0 = r0 ^ r1
                if (r0 == 0) goto L_0x00f2
                androidx.room.o r0 = r5.f14026a
                androidx.arch.core.internal.b r0 = r0.i()
                androidx.room.o r1 = r5.f14026a
                monitor-enter(r0)
                androidx.arch.core.internal.b r1 = r1.i()     // Catch:{ all -> 0x00ef }
                java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x00ef }
            L_0x00d5:
                boolean r2 = r1.hasNext()     // Catch:{ all -> 0x00ef }
                if (r2 == 0) goto L_0x00eb
                java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x00ef }
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch:{ all -> 0x00ef }
                java.lang.Object r2 = r2.getValue()     // Catch:{ all -> 0x00ef }
                androidx.room.o$d r2 = (androidx.room.o.d) r2     // Catch:{ all -> 0x00ef }
                r2.c(r3)     // Catch:{ all -> 0x00ef }
                goto L_0x00d5
            L_0x00eb:
                kotlin.d1 r1 = kotlin.d1.f92397a     // Catch:{ all -> 0x00ef }
                monitor-exit(r0)
                goto L_0x00f2
            L_0x00ef:
                r1 = move-exception
                monitor-exit(r0)
                throw r1
            L_0x00f2:
                return
            L_0x00f3:
                r0.unlock()
                androidx.room.o r0 = r5.f14026a
                androidx.room.c r0 = r0.f14000f
                if (r0 == 0) goto L_0x0101
                r0.e()
            L_0x0101:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.o.f.run():void");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public o(@NotNull RoomDatabase roomDatabase, @NotNull Map<String, String> map, @NotNull Map<String, Set<String>> map2, @NotNull String... strArr) {
        String str;
        f0.p(roomDatabase, "database");
        f0.p(map, "shadowTablesMap");
        f0.p(map2, "viewTables");
        f0.p(strArr, "tableNames");
        this.f13995a = roomDatabase;
        this.f13996b = map;
        this.f13997c = map2;
        this.f14001g = new AtomicBoolean(false);
        this.f14004j = new b(strArr.length);
        this.f14005k = new m(roomDatabase);
        this.f14006l = new androidx.arch.core.internal.b<>();
        this.f14008n = new Object();
        this.f14009o = new Object();
        this.f13998d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String lowerCase = str2.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            this.f13998d.put(lowerCase, Integer.valueOf(i10));
            String str3 = this.f13996b.get(strArr[i10]);
            if (str3 != null) {
                f0.o(locale, "US");
                str = str3.toLowerCase(locale);
                f0.o(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                lowerCase = str;
            }
            strArr2[i10] = lowerCase;
        }
        this.f13999e = strArr2;
        for (Map.Entry next : this.f13996b.entrySet()) {
            Locale locale2 = Locale.US;
            f0.o(locale2, "US");
            String lowerCase2 = ((String) next.getValue()).toLowerCase(locale2);
            f0.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f13998d.containsKey(lowerCase2)) {
                f0.o(locale2, "US");
                String lowerCase3 = ((String) next.getKey()).toLowerCase(locale2);
                f0.o(lowerCase3, "this as java.lang.String).toLowerCase(locale)");
                Map<String, Integer> map3 = this.f13998d;
                map3.put(lowerCase3, u0.K(map3, lowerCase2));
            }
        }
        this.f14010p = new f(this);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public o(@NotNull RoomDatabase roomDatabase, @NotNull String... strArr) {
        this(roomDatabase, u0.z(), u0.z(), (String[]) Arrays.copyOf(strArr, strArr.length));
        f0.p(roomDatabase, "database");
        f0.p(strArr, "tableNames");
    }

    private final String[] C(String[] strArr) {
        String[] t10 = t(strArr);
        int length = t10.length;
        int i10 = 0;
        while (i10 < length) {
            String str = t10[i10];
            Map<String, Integer> map = this.f13998d;
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                i10++;
            } else {
                throw new IllegalArgumentException(("There is no table with name " + str).toString());
            }
        }
        return t10;
    }

    @VisibleForTesting
    public static /* synthetic */ void k() {
    }

    private final String[] t(String[] strArr) {
        Set d10 = e1.d();
        for (String str : strArr) {
            Map<String, Set<String>> map = this.f13997c;
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (map.containsKey(lowerCase)) {
                Map<String, Set<String>> map2 = this.f13997c;
                f0.o(locale, "US");
                String lowerCase2 = str.toLowerCase(locale);
                f0.o(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                Set<String> set = map2.get(lowerCase2);
                f0.m(set);
                d10.addAll(set);
            } else {
                d10.add(str);
            }
        }
        Object[] array = e1.a(d10).toArray(new String[0]);
        f0.n(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (String[]) array;
    }

    private final void x(SupportSQLiteDatabase supportSQLiteDatabase, int i10) {
        supportSQLiteDatabase.execSQL("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f13999e[i10];
        for (String str2 : f13988r) {
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + f13987q.d(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE " + f13989s + " SET " + f13991u + " = 1" + " WHERE " + f13990t + " = " + i10 + " AND " + f13991u + " = 0" + "; END";
            f0.o(str3, "StringBuilder().apply(builderAction).toString()");
            supportSQLiteDatabase.execSQL(str3);
        }
    }

    private final void z(SupportSQLiteDatabase supportSQLiteDatabase, int i10) {
        String str = this.f13999e[i10];
        for (String str2 : f13988r) {
            String str3 = "DROP TRIGGER IF EXISTS " + f13987q.d(str, str2);
            f0.o(str3, "StringBuilder().apply(builderAction).toString()");
            supportSQLiteDatabase.execSQL(str3);
        }
    }

    public final void A() {
        if (this.f13995a.F()) {
            B(this.f13995a.s().getWritableDatabase());
        }
    }

    /* JADX INFO: finally extract failed */
    public final void B(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "database");
        if (!supportSQLiteDatabase.inTransaction()) {
            try {
                Lock o10 = this.f13995a.o();
                o10.lock();
                try {
                    synchronized (this.f14008n) {
                        int[] c10 = this.f14004j.c();
                        if (c10 != null) {
                            f13987q.a(supportSQLiteDatabase);
                            try {
                                int length = c10.length;
                                int i10 = 0;
                                int i11 = 0;
                                while (i10 < length) {
                                    int i12 = c10[i10];
                                    int i13 = i11 + 1;
                                    if (i12 == 1) {
                                        x(supportSQLiteDatabase, i11);
                                    } else if (i12 == 2) {
                                        z(supportSQLiteDatabase, i11);
                                    }
                                    i10++;
                                    i11 = i13;
                                }
                                supportSQLiteDatabase.setTransactionSuccessful();
                                supportSQLiteDatabase.endTransaction();
                                d1 d1Var = d1.f92397a;
                                o10.unlock();
                            } catch (Throwable th2) {
                                supportSQLiteDatabase.endTransaction();
                                throw th2;
                            }
                        }
                    }
                } finally {
                    o10.unlock();
                }
            } catch (SQLiteException | IllegalStateException e10) {
                Log.e(q0.f14043b, "Cannot run invalidation tracker. Is the db closed?", e10);
            }
        }
    }

    @WorkerThread
    @SuppressLint({"RestrictedApi"})
    public void b(@NotNull c cVar) {
        d k10;
        f0.p(cVar, "observer");
        String[] t10 = t(cVar.a());
        ArrayList arrayList = new ArrayList(t10.length);
        int length = t10.length;
        int i10 = 0;
        while (i10 < length) {
            String str = t10[i10];
            Map<String, Integer> map = this.f13998d;
            Locale locale = Locale.US;
            f0.o(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            Integer num = map.get(lowerCase);
            if (num != null) {
                arrayList.add(Integer.valueOf(num.intValue()));
                i10++;
            } else {
                throw new IllegalArgumentException("There is no table with name " + str);
            }
        }
        int[] P5 = CollectionsKt___CollectionsKt.P5(arrayList);
        d dVar = new d(cVar, P5, t10);
        synchronized (this.f14006l) {
            k10 = this.f14006l.k(cVar, dVar);
        }
        if (k10 == null && this.f14004j.d(Arrays.copyOf(P5, P5.length))) {
            A();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void c(@NotNull c cVar) {
        f0.p(cVar, "observer");
        b(new e(this, cVar));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @NotNull
    @Deprecated(message = "Use [createLiveData(String[], boolean, Callable)]")
    public <T> LiveData<T> d(@NotNull String[] strArr, @NotNull Callable<T> callable) {
        f0.p(strArr, "tableNames");
        f0.p(callable, "computeFunction");
        return e(strArr, false, callable);
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public <T> LiveData<T> e(@NotNull String[] strArr, boolean z10, @NotNull Callable<T> callable) {
        f0.p(strArr, "tableNames");
        f0.p(callable, "computeFunction");
        return this.f14005k.a(C(strArr), z10, callable);
    }

    public final boolean f() {
        if (!this.f13995a.F()) {
            return false;
        }
        if (!this.f14002h) {
            this.f13995a.s().getWritableDatabase();
        }
        if (this.f14002h) {
            return true;
        }
        Log.e(q0.f14043b, "database is not initialized even though it is open");
        return false;
    }

    @Nullable
    public final SupportSQLiteStatement g() {
        return this.f14003i;
    }

    @NotNull
    public final RoomDatabase h() {
        return this.f13995a;
    }

    @NotNull
    public final androidx.arch.core.internal.b<c, d> i() {
        return this.f14006l;
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final AtomicBoolean j() {
        return this.f14001g;
    }

    @NotNull
    public final Map<String, Integer> l() {
        return this.f13998d;
    }

    @NotNull
    public final String[] m() {
        return this.f13999e;
    }

    public final void n(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "database");
        synchronized (this.f14009o) {
            if (this.f14002h) {
                Log.e(q0.f14043b, "Invalidation tracker is initialized twice :/.");
                return;
            }
            supportSQLiteDatabase.execSQL("PRAGMA temp_store = MEMORY;");
            supportSQLiteDatabase.execSQL("PRAGMA recursive_triggers='ON';");
            supportSQLiteDatabase.execSQL(f13992v);
            B(supportSQLiteDatabase);
            this.f14003i = supportSQLiteDatabase.compileStatement(f13993w);
            this.f14002h = true;
            d1 d1Var = d1.f92397a;
        }
    }

    @VisibleForTesting(otherwise = 3)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void o(@NotNull String... strArr) {
        f0.p(strArr, "tables");
        synchronized (this.f14006l) {
            Iterator<T> it2 = this.f14006l.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                f0.o(entry, "(observer, wrapper)");
                d dVar = (d) entry.getValue();
                if (!((c) entry.getKey()).b()) {
                    dVar.d(strArr);
                }
            }
            d1 d1Var = d1.f92397a;
        }
    }

    public final void p() {
        synchronized (this.f14009o) {
            this.f14002h = false;
            this.f14004j.f();
            d1 d1Var = d1.f92397a;
        }
    }

    public void q() {
        if (this.f14001g.compareAndSet(false, true)) {
            c cVar = this.f14000f;
            if (cVar != null) {
                cVar.n();
            }
            this.f13995a.t().execute(this.f14010p);
        }
    }

    @WorkerThread
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void r() {
        c cVar = this.f14000f;
        if (cVar != null) {
            cVar.n();
        }
        A();
        this.f14010p.run();
    }

    @WorkerThread
    @SuppressLint({"RestrictedApi"})
    public void s(@NotNull c cVar) {
        d m10;
        f0.p(cVar, "observer");
        synchronized (this.f14006l) {
            m10 = this.f14006l.m(cVar);
        }
        if (m10 != null) {
            b bVar = this.f14004j;
            int[] b10 = m10.b();
            if (bVar.e(Arrays.copyOf(b10, b10.length))) {
                A();
            }
        }
    }

    public final void u(@NotNull c cVar) {
        f0.p(cVar, "autoCloser");
        this.f14000f = cVar;
        cVar.q(new n(this));
    }

    public final void v(@Nullable SupportSQLiteStatement supportSQLiteStatement) {
        this.f14003i = supportSQLiteStatement;
    }

    public final void w(@NotNull Context context, @NotNull String str, @NotNull Intent intent) {
        f0.p(context, "context");
        f0.p(str, "name");
        f0.p(intent, "serviceIntent");
        this.f14007m = new r(context, str, intent, this, this.f13995a.t());
    }

    public final void y() {
        r rVar = this.f14007m;
        if (rVar != null) {
            rVar.s();
        }
        this.f14007m = null;
    }
}
