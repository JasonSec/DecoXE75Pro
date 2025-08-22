package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.IntRange;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.SupportSQLiteQuery;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.google.android.gms.actions.SearchIntents;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmSuppressWildcards;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import o1.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b&\u0018\u0000 \r2\u00020\u0001:\u0007CI$}%4\"B\u0007¢\u0006\u0004\b|\u0010FJ-\u0010\u0007\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\u000f\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0012H\u0017J*\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u001a\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0003\u0012\u0004\u0012\u00020\u00160\u0015H\u0017J\u0010\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0012H$J\b\u0010\u001e\u001a\u00020\u001dH$J\"\u0010\u001f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00180\u0015H\u0015J\u0016\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u00030 H\u0017J\b\u0010\"\u001a\u00020\tH'J\b\u0010#\u001a\u00020\tH\u0016J\b\u0010$\u001a\u00020\tH\u0017J\b\u0010%\u001a\u00020\tH\u0017J+\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0012\u0010)\u001a\u000e\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u0001\u0018\u00010(H\u0016¢\u0006\u0004\b+\u0010,J\u001c\u00100\u001a\u00020*2\u0006\u0010'\u001a\u00020-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010.H\u0017J\u0010\u00103\u001a\u0002022\u0006\u00101\u001a\u00020&H\u0016J\b\u00104\u001a\u00020\tH\u0017J\b\u00105\u001a\u00020\tH\u0017J\b\u00106\u001a\u00020\tH\u0017J\u0010\u00109\u001a\u00020\t2\u0006\u00108\u001a\u000207H\u0016J#\u0010<\u001a\u00028\u0000\"\u0004\b\u0000\u0010:2\f\u00108\u001a\b\u0012\u0004\u0012\u00028\u00000;H\u0016¢\u0006\u0004\b<\u0010=J\u0010\u0010@\u001a\u00020\t2\u0006\u0010?\u001a\u00020>H\u0014J\b\u0010B\u001a\u00020AH\u0016R\u001e\u0010G\u001a\u0004\u0018\u00010>8\u0004@\u0004X\u000e¢\u0006\f\n\u0004\bC\u0010D\u0012\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010L\u001a\u00020H8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b$\u0010JR\u0016\u0010N\u001a\u00020\u00058\u0002@\u0002X.¢\u0006\u0006\n\u0004\b%\u0010MR\u001a\u0010R\u001a\u00020\u001d8\u0016X\u0004¢\u0006\f\n\u0004\b4\u0010O\u001a\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010SR\u0016\u0010U\u001a\u00020A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010SR$\u0010Y\u001a\n\u0012\u0004\u0012\u00020V\u0018\u00010\u00188\u0004@\u0004X\u000e¢\u0006\f\n\u0004\b3\u0010W\u0012\u0004\bX\u0010FR6\u0010\u0017\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00160\u0003\u0012\u0004\u0012\u00020\u00160Z8\u0004@\u0004X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0014\u0010b\u001a\u00020`8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010aR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010dR\u001d\u0010k\u001a\b\u0012\u0004\u0012\u00020g0f8G¢\u0006\f\n\u0004\b\\\u0010h\u001a\u0004\bi\u0010jR#\u0010m\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u00010Z8G¢\u0006\f\n\u0004\b\u001a\u0010[\u001a\u0004\bl\u0010]R$\u0010n\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00020\u00010Z8\u0002X\u0004¢\u0006\u0006\n\u0004\bl\u0010[R\u0014\u0010q\u001a\u00020H8VX\u0004¢\u0006\u0006\u001a\u0004\bo\u0010pR\u0014\u0010s\u001a\u00020H8VX\u0004¢\u0006\u0006\u001a\u0004\br\u0010pR\u0014\u0010\u0006\u001a\u00020\u00058VX\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u001a\u0010y\u001a\u00020A8VX\u0004¢\u0006\f\u0012\u0004\bx\u0010F\u001a\u0004\bv\u0010wR\u0014\u0010{\u001a\u00020A8@X\u0004¢\u0006\u0006\u001a\u0004\bz\u0010w¨\u0006~"}, d2 = {"Landroidx/room/RoomDatabase;", "", "T", "Ljava/lang/Class;", "clazz", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "openHelper", "P", "(Ljava/lang/Class;Landroidx/sqlite/db/SupportSQLiteOpenHelper;)Ljava/lang/Object;", "Lkotlin/d1;", "B", "C", "Ljava/util/concurrent/locks/Lock;", "o", "()Ljava/util/concurrent/locks/Lock;", "klass", "y", "(Ljava/lang/Class;)Ljava/lang/Object;", "Landroidx/room/e;", "configuration", "A", "", "Lk1/a;", "autoMigrationSpecs", "", "Lk1/b;", "m", "config", "j", "Landroidx/room/o;", "i", "v", "", "u", "f", "g", "c", "d", "", "query", "", "args", "Landroid/database/Cursor;", "J", "(Ljava/lang/String;[Ljava/lang/Object;)Landroid/database/Cursor;", "Landroidx/sqlite/db/SupportSQLiteQuery;", "Landroid/os/CancellationSignal;", "signal", "I", "sql", "Landroidx/sqlite/db/SupportSQLiteStatement;", "h", "e", "k", "O", "Ljava/lang/Runnable;", "body", "M", "V", "Ljava/util/concurrent/Callable;", "L", "(Ljava/util/concurrent/Callable;)Ljava/lang/Object;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "D", "", "z", "a", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getMDatabase$annotations", "()V", "mDatabase", "Ljava/util/concurrent/Executor;", "b", "Ljava/util/concurrent/Executor;", "internalQueryExecutor", "internalTransactionExecutor", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "internalOpenHelper", "Landroidx/room/o;", "p", "()Landroidx/room/o;", "invalidationTracker", "Z", "allowMainThreadQueries", "writeAheadLoggingEnabled", "Landroidx/room/RoomDatabase$b;", "Ljava/util/List;", "getMCallbacks$annotations", "mCallbacks", "", "Ljava/util/Map;", "l", "()Ljava/util/Map;", "N", "(Ljava/util/Map;)V", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "readWriteLock", "Landroidx/room/c;", "Landroidx/room/c;", "autoCloser", "Ljava/lang/ThreadLocal;", "", "Ljava/lang/ThreadLocal;", "w", "()Ljava/lang/ThreadLocal;", "suspendingTransactionId", "n", "backingFieldMap", "typeConverters", "t", "()Ljava/util/concurrent/Executor;", "queryExecutor", "x", "transactionExecutor", "s", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "F", "()Z", "isOpen$annotations", "isOpen", "E", "isMainThread", "<init>", "JournalMode", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public abstract class RoomDatabase {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final c f13840o = new c((u) null);
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: p  reason: collision with root package name */
    public static final int f13841p = 999;
    @Nullable
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    protected volatile SupportSQLiteDatabase f13842a;

    /* renamed from: b  reason: collision with root package name */
    private Executor f13843b;

    /* renamed from: c  reason: collision with root package name */
    private Executor f13844c;

    /* renamed from: d  reason: collision with root package name */
    private SupportSQLiteOpenHelper f13845d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final o f13846e = i();

    /* renamed from: f  reason: collision with root package name */
    private boolean f13847f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f13848g;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @JvmField

    /* renamed from: h  reason: collision with root package name */
    protected List<? extends b> f13849h;
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: i  reason: collision with root package name */
    private Map<Class<? extends k1.a>, k1.a> f13850i = new LinkedHashMap();
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private final ReentrantReadWriteLock f13851j = new ReentrantReadWriteLock();
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private c f13852k;
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private final ThreadLocal<Integer> f13853l = new ThreadLocal<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final Map<String, Object> f13854m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final Map<Class<?>, Object> f13855n;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tH\u0000¢\u0006\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Landroidx/room/RoomDatabase$JournalMode;", "", "(Ljava/lang/String;I)V", "isLowRamDevice", "", "activityManager", "Landroid/app/ActivityManager;", "resolve", "context", "Landroid/content/Context;", "resolve$room_runtime_release", "AUTOMATIC", "TRUNCATE", "WRITE_AHEAD_LOGGING", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum JournalMode {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        private final boolean isLowRamDevice(ActivityManager activityManager) {
            return c.b.b(activityManager);
        }

        @NotNull
        public final JournalMode resolve$room_runtime_release(@NotNull Context context) {
            f0.p(context, "context");
            if (this != AUTOMATIC) {
                return this;
            }
            Object systemService = context.getSystemService("activity");
            f0.n(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            return !isLowRamDevice((ActivityManager) systemService) ? WRITE_AHEAD_LOGGING : TRUNCATE;
        }
    }

    @Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\r\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B)\b\u0000\u0012\u0006\u0010@\u001a\u00020>\u0012\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000A\u0012\b\u0010E\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bk\u0010lJ\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u001e\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0017J$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\b\u001a\u00020\u0007H\u0017J\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010 \u001a\u00020\u001fH\u0016J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010#\u001a\u00020\"H\u0016J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010#\u001a\u00020\"H\u0016J\u000e\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010(\u001a\u00020'H\u0017J\u000e\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0016J\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\u0010.\u001a\u00020,\"\u00020-H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\b\u001a\u000200H\u0016J\u001e\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00103\u001a\u0002022\u0006\u0010#\u001a\u00020\"H\u0016J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00105\u001a\u00020\u0003H\u0016J \u0010;\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0001\u00108\u001a\u0002072\u0006\u0010:\u001a\u000209H\u0017J\u000f\u0010<\u001a\u00028\u0000H\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020>8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010?R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000A8\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u0010BR\u0016\u0010E\u001a\u0004\u0018\u00010\u00048\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010DR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u0002000F8\u0002X\u0004¢\u0006\u0006\n\u0004\b6\u0010GR\u0018\u0010J\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010IR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010KR\u0018\u0010M\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010LR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030F8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010GR\u001c\u0010O\u001a\b\u0012\u0004\u0012\u00020\u001b0F8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010GR\u0018\u0010P\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010LR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0016\u0010U\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010TR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010VR\u0018\u0010X\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b/\u0010WR\u0016\u0010Y\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010TR\u0016\u0010Z\u001a\u00020S8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0016\u00108\u001a\u0002078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010[R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\\R\u0014\u0010_\u001a\u00020]8\u0002X\u0004¢\u0006\u0006\n\u0004\b)\u0010^R\u001c\u0010b\u001a\b\u0012\u0004\u0012\u00020-0`8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u0010aR\u001e\u0010c\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010`8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010aR\u0018\u0010d\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010DR\u0018\u0010g\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u001e\u0010j\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bh\u0010i¨\u0006m"}, d2 = {"Landroidx/room/RoomDatabase$a;", "Landroidx/room/RoomDatabase;", "T", "", "", "databaseFilePath", "g", "Landroidx/room/RoomDatabase$e;", "callback", "h", "Ljava/io/File;", "databaseFile", "i", "j", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "inputStreamCallable", "k", "l", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "factory", "q", "", "Lk1/b;", "migrations", "c", "([Lk1/b;)Landroidx/room/RoomDatabase$a;", "Lk1/a;", "autoMigrationSpec", "a", "e", "Landroidx/room/RoomDatabase$JournalMode;", "journalMode", "s", "Ljava/util/concurrent/Executor;", "executor", "v", "w", "m", "Landroid/content/Intent;", "invalidationServiceIntent", "t", "n", "p", "", "", "startVersions", "o", "Landroidx/room/RoomDatabase$b;", "b", "Landroidx/room/RoomDatabase$f;", "queryCallback", "u", "typeConverter", "d", "", "autoCloseTimeout", "Ljava/util/concurrent/TimeUnit;", "autoCloseTimeUnit", "r", "f", "()Landroidx/room/RoomDatabase;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Ljava/lang/Class;", "Ljava/lang/Class;", "klass", "Ljava/lang/String;", "name", "", "Ljava/util/List;", "callbacks", "Landroidx/room/RoomDatabase$e;", "prepackagedDatabaseCallback", "Landroidx/room/RoomDatabase$f;", "Ljava/util/concurrent/Executor;", "queryCallbackExecutor", "typeConverters", "autoMigrationSpecs", "queryExecutor", "transactionExecutor", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "", "Z", "allowMainThreadQueries", "Landroidx/room/RoomDatabase$JournalMode;", "Landroid/content/Intent;", "multiInstanceInvalidationIntent", "requireMigration", "allowDestructiveMigrationOnDowngrade", "J", "Ljava/util/concurrent/TimeUnit;", "Landroidx/room/RoomDatabase$d;", "Landroidx/room/RoomDatabase$d;", "migrationContainer", "", "Ljava/util/Set;", "migrationsNotRequiredFrom", "migrationStartAndEndVersions", "copyFromAssetPath", "x", "Ljava/io/File;", "copyFromFile", "y", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "<init>", "(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static class a<T extends RoomDatabase> {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f13856a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final Class<T> f13857b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f13858c;
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        private final List<b> f13859d = new ArrayList();
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private e f13860e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private f f13861f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private Executor f13862g;
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        private final List<Object> f13863h = new ArrayList();
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        private List<k1.a> f13864i = new ArrayList();
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private Executor f13865j;
        @Nullable

        /* renamed from: k  reason: collision with root package name */
        private Executor f13866k;
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private SupportSQLiteOpenHelper.b f13867l;

        /* renamed from: m  reason: collision with root package name */
        private boolean f13868m;
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        private JournalMode f13869n = JournalMode.AUTOMATIC;
        @Nullable

        /* renamed from: o  reason: collision with root package name */
        private Intent f13870o;

        /* renamed from: p  reason: collision with root package name */
        private boolean f13871p = true;

        /* renamed from: q  reason: collision with root package name */
        private boolean f13872q;

        /* renamed from: r  reason: collision with root package name */
        private long f13873r = -1;
        @Nullable

        /* renamed from: s  reason: collision with root package name */
        private TimeUnit f13874s;
        @NotNull

        /* renamed from: t  reason: collision with root package name */
        private final d f13875t = new d();
        @NotNull

        /* renamed from: u  reason: collision with root package name */
        private Set<Integer> f13876u = new LinkedHashSet();
        @Nullable

        /* renamed from: v  reason: collision with root package name */
        private Set<Integer> f13877v;
        @Nullable

        /* renamed from: w  reason: collision with root package name */
        private String f13878w;
        @Nullable

        /* renamed from: x  reason: collision with root package name */
        private File f13879x;
        @Nullable

        /* renamed from: y  reason: collision with root package name */
        private Callable<InputStream> f13880y;

        public a(@NotNull Context context, @NotNull Class<T> cls, @Nullable String str) {
            f0.p(context, "context");
            f0.p(cls, "klass");
            this.f13856a = context;
            this.f13857b = cls;
            this.f13858c = str;
        }

        @NotNull
        public a<T> a(@NotNull k1.a aVar) {
            f0.p(aVar, "autoMigrationSpec");
            this.f13864i.add(aVar);
            return this;
        }

        @NotNull
        public a<T> b(@NotNull b bVar) {
            f0.p(bVar, "callback");
            this.f13859d.add(bVar);
            return this;
        }

        @NotNull
        public a<T> c(@NotNull k1.b... bVarArr) {
            f0.p(bVarArr, "migrations");
            if (this.f13877v == null) {
                this.f13877v = new HashSet();
            }
            for (k1.b bVar : bVarArr) {
                Set<Integer> set = this.f13877v;
                f0.m(set);
                set.add(Integer.valueOf(bVar.f16217a));
                Set<Integer> set2 = this.f13877v;
                f0.m(set2);
                set2.add(Integer.valueOf(bVar.f16218b));
            }
            this.f13875t.c((k1.b[]) Arrays.copyOf(bVarArr, bVarArr.length));
            return this;
        }

        @NotNull
        public a<T> d(@NotNull Object obj) {
            f0.p(obj, "typeConverter");
            this.f13863h.add(obj);
            return this;
        }

        @NotNull
        public a<T> e() {
            this.f13868m = true;
            return this;
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0026  */
        /* JADX WARNING: Removed duplicated region for block: B:23:0x006a  */
        /* JADX WARNING: Removed duplicated region for block: B:26:0x0073  */
        /* JADX WARNING: Removed duplicated region for block: B:70:0x0100  */
        /* JADX WARNING: Removed duplicated region for block: B:72:0x0103  */
        /* JADX WARNING: Removed duplicated region for block: B:93:0x018b  */
        @org.jetbrains.annotations.NotNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public T f() {
            /*
                r23 = this;
                r0 = r23
                java.util.concurrent.Executor r1 = r0.f13865j
                if (r1 != 0) goto L_0x0013
                java.util.concurrent.Executor r2 = r0.f13866k
                if (r2 != 0) goto L_0x0013
                java.util.concurrent.Executor r1 = androidx.arch.core.executor.a.e()
                r0.f13866k = r1
            L_0x0010:
                r0.f13865j = r1
                goto L_0x0021
            L_0x0013:
                if (r1 == 0) goto L_0x001c
                java.util.concurrent.Executor r2 = r0.f13866k
                if (r2 != 0) goto L_0x001c
                r0.f13866k = r1
                goto L_0x0021
            L_0x001c:
                if (r1 != 0) goto L_0x0021
                java.util.concurrent.Executor r1 = r0.f13866k
                goto L_0x0010
            L_0x0021:
                java.util.Set<java.lang.Integer> r1 = r0.f13877v
                r2 = 1
                if (r1 == 0) goto L_0x0066
                kotlin.jvm.internal.f0.m(r1)
                java.util.Iterator r1 = r1.iterator()
            L_0x002d:
                boolean r3 = r1.hasNext()
                if (r3 == 0) goto L_0x0066
                java.lang.Object r3 = r1.next()
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.util.Set<java.lang.Integer> r4 = r0.f13876u
                java.lang.Integer r5 = java.lang.Integer.valueOf(r3)
                boolean r4 = r4.contains(r5)
                r4 = r4 ^ r2
                if (r4 == 0) goto L_0x004b
                goto L_0x002d
            L_0x004b:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: "
                r1.append(r2)
                r1.append(r3)
                java.lang.String r1 = r1.toString()
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r1 = r1.toString()
                r2.<init>(r1)
                throw r2
            L_0x0066:
                androidx.sqlite.db.SupportSQLiteOpenHelper$b r1 = r0.f13867l
                if (r1 != 0) goto L_0x006f
                androidx.sqlite.db.framework.e r1 = new androidx.sqlite.db.framework.e
                r1.<init>()
            L_0x006f:
                java.lang.String r3 = "Required value was null."
                if (r1 == 0) goto L_0x0100
                long r4 = r0.f13873r
                r6 = 0
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 <= 0) goto L_0x00b5
                java.lang.String r4 = r0.f13858c
                if (r4 == 0) goto L_0x00a9
                androidx.room.c r4 = new androidx.room.c
                long r5 = r0.f13873r
                java.util.concurrent.TimeUnit r7 = r0.f13874s
                if (r7 == 0) goto L_0x009f
                java.util.concurrent.Executor r8 = r0.f13865j
                if (r8 == 0) goto L_0x0095
                r4.<init>(r5, r7, r8)
                androidx.room.d r5 = new androidx.room.d
                r5.<init>(r1, r4)
                r1 = r5
                goto L_0x00b5
            L_0x0095:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x009f:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x00a9:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Cannot create auto-closing database for an in-memory database."
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L_0x00b5:
                java.lang.String r4 = r0.f13878w
                if (r4 != 0) goto L_0x00c1
                java.io.File r5 = r0.f13879x
                if (r5 != 0) goto L_0x00c1
                java.util.concurrent.Callable<java.io.InputStream> r5 = r0.f13880y
                if (r5 == 0) goto L_0x0101
            L_0x00c1:
                java.lang.String r5 = r0.f13858c
                if (r5 == 0) goto L_0x00f4
                r5 = 0
                if (r4 != 0) goto L_0x00ca
                r6 = r5
                goto L_0x00cb
            L_0x00ca:
                r6 = r2
            L_0x00cb:
                java.io.File r7 = r0.f13879x
                if (r7 != 0) goto L_0x00d1
                r8 = r5
                goto L_0x00d2
            L_0x00d1:
                r8 = r2
            L_0x00d2:
                java.util.concurrent.Callable<java.io.InputStream> r9 = r0.f13880y
                if (r9 != 0) goto L_0x00d8
                r10 = r5
                goto L_0x00d9
            L_0x00d8:
                r10 = r2
            L_0x00d9:
                int r6 = r6 + r8
                int r6 = r6 + r10
                if (r6 != r2) goto L_0x00de
                goto L_0x00df
            L_0x00de:
                r2 = r5
            L_0x00df:
                if (r2 == 0) goto L_0x00e8
                androidx.room.z0 r2 = new androidx.room.z0
                r2.<init>(r4, r7, r9, r1)
                r1 = r2
                goto L_0x0101
            L_0x00e8:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations."
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L_0x00f4:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = "Cannot create from asset or file for an in-memory database."
                java.lang.String r2 = r2.toString()
                r1.<init>(r2)
                throw r1
            L_0x0100:
                r1 = 0
            L_0x0101:
                if (r1 == 0) goto L_0x018b
                androidx.room.RoomDatabase$f r2 = r0.f13861f
                if (r2 == 0) goto L_0x0128
                androidx.room.h0 r4 = new androidx.room.h0
                java.util.concurrent.Executor r5 = r0.f13862g
                if (r5 == 0) goto L_0x011e
                if (r2 == 0) goto L_0x0114
                r4.<init>(r1, r5, r2)
                r6 = r4
                goto L_0x0129
            L_0x0114:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x011e:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x0128:
                r6 = r1
            L_0x0129:
                androidx.room.e r1 = new androidx.room.e
                android.content.Context r4 = r0.f13856a
                java.lang.String r5 = r0.f13858c
                androidx.room.RoomDatabase$d r7 = r0.f13875t
                java.util.List<androidx.room.RoomDatabase$b> r8 = r0.f13859d
                boolean r9 = r0.f13868m
                androidx.room.RoomDatabase$JournalMode r2 = r0.f13869n
                androidx.room.RoomDatabase$JournalMode r10 = r2.resolve$room_runtime_release(r4)
                java.util.concurrent.Executor r11 = r0.f13865j
                if (r11 == 0) goto L_0x0181
                java.util.concurrent.Executor r12 = r0.f13866k
                if (r12 == 0) goto L_0x0177
                android.content.Intent r13 = r0.f13870o
                boolean r14 = r0.f13871p
                boolean r15 = r0.f13872q
                java.util.Set<java.lang.Integer> r2 = r0.f13876u
                r16 = r2
                java.lang.String r2 = r0.f13878w
                r17 = r2
                java.io.File r2 = r0.f13879x
                r18 = r2
                java.util.concurrent.Callable<java.io.InputStream> r2 = r0.f13880y
                r19 = r2
                androidx.room.RoomDatabase$e r2 = r0.f13860e
                r20 = r2
                java.util.List<java.lang.Object> r2 = r0.f13863h
                r21 = r2
                java.util.List<k1.a> r2 = r0.f13864i
                r22 = r2
                r3 = r1
                r3.<init>((android.content.Context) r4, (java.lang.String) r5, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r6, (androidx.room.RoomDatabase.d) r7, (java.util.List<? extends androidx.room.RoomDatabase.b>) r8, (boolean) r9, (androidx.room.RoomDatabase.JournalMode) r10, (java.util.concurrent.Executor) r11, (java.util.concurrent.Executor) r12, (android.content.Intent) r13, (boolean) r14, (boolean) r15, (java.util.Set<java.lang.Integer>) r16, (java.lang.String) r17, (java.io.File) r18, (java.util.concurrent.Callable<java.io.InputStream>) r19, (androidx.room.RoomDatabase.e) r20, (java.util.List<? extends java.lang.Object>) r21, (java.util.List<? extends k1.a>) r22)
                java.lang.Class<T> r2 = r0.f13857b
                java.lang.String r3 = "_Impl"
                java.lang.Object r2 = androidx.room.q0.b(r2, r3)
                androidx.room.RoomDatabase r2 = (androidx.room.RoomDatabase) r2
                r2.A(r1)
                return r2
            L_0x0177:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x0181:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            L_0x018b:
                java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
                java.lang.String r2 = r3.toString()
                r1.<init>(r2)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.a.f():androidx.room.RoomDatabase");
        }

        @NotNull
        public a<T> g(@NotNull String str) {
            f0.p(str, "databaseFilePath");
            this.f13878w = str;
            return this;
        }

        @NotNull
        @SuppressLint({"BuilderSetStyle"})
        public a<T> h(@NotNull String str, @NotNull e eVar) {
            f0.p(str, "databaseFilePath");
            f0.p(eVar, "callback");
            this.f13860e = eVar;
            this.f13878w = str;
            return this;
        }

        @NotNull
        public a<T> i(@NotNull File file) {
            f0.p(file, "databaseFile");
            this.f13879x = file;
            return this;
        }

        @NotNull
        @SuppressLint({"BuilderSetStyle", "StreamFiles"})
        public a<T> j(@NotNull File file, @NotNull e eVar) {
            f0.p(file, "databaseFile");
            f0.p(eVar, "callback");
            this.f13860e = eVar;
            this.f13879x = file;
            return this;
        }

        @NotNull
        @SuppressLint({"BuilderSetStyle"})
        public a<T> k(@NotNull Callable<InputStream> callable) {
            f0.p(callable, "inputStreamCallable");
            this.f13880y = callable;
            return this;
        }

        @NotNull
        @SuppressLint({"BuilderSetStyle", "LambdaLast"})
        public a<T> l(@NotNull Callable<InputStream> callable, @NotNull e eVar) {
            f0.p(callable, "inputStreamCallable");
            f0.p(eVar, "callback");
            this.f13860e = eVar;
            this.f13880y = callable;
            return this;
        }

        @NotNull
        public a<T> m() {
            this.f13870o = this.f13858c != null ? new Intent(this.f13856a, MultiInstanceInvalidationService.class) : null;
            return this;
        }

        @NotNull
        public a<T> n() {
            this.f13871p = false;
            this.f13872q = true;
            return this;
        }

        @NotNull
        public a<T> o(@NotNull int... iArr) {
            f0.p(iArr, "startVersions");
            for (int valueOf : iArr) {
                this.f13876u.add(Integer.valueOf(valueOf));
            }
            return this;
        }

        @NotNull
        public a<T> p() {
            this.f13871p = true;
            this.f13872q = true;
            return this;
        }

        @NotNull
        public a<T> q(@Nullable SupportSQLiteOpenHelper.b bVar) {
            this.f13867l = bVar;
            return this;
        }

        @ExperimentalRoomApi
        @NotNull
        public a<T> r(@IntRange(from = 0) long j10, @NotNull TimeUnit timeUnit) {
            f0.p(timeUnit, "autoCloseTimeUnit");
            if (j10 >= 0) {
                this.f13873r = j10;
                this.f13874s = timeUnit;
                return this;
            }
            throw new IllegalArgumentException("autoCloseTimeout must be >= 0".toString());
        }

        @NotNull
        public a<T> s(@NotNull JournalMode journalMode) {
            f0.p(journalMode, "journalMode");
            this.f13869n = journalMode;
            return this;
        }

        @ExperimentalRoomApi
        @NotNull
        public a<T> t(@NotNull Intent intent) {
            f0.p(intent, "invalidationServiceIntent");
            if (this.f13858c == null) {
                intent = null;
            }
            this.f13870o = intent;
            return this;
        }

        @NotNull
        public a<T> u(@NotNull f fVar, @NotNull Executor executor) {
            f0.p(fVar, "queryCallback");
            f0.p(executor, "executor");
            this.f13861f = fVar;
            this.f13862g = executor;
            return this;
        }

        @NotNull
        public a<T> v(@NotNull Executor executor) {
            f0.p(executor, "executor");
            this.f13865j = executor;
            return this;
        }

        @NotNull
        public a<T> w(@NotNull Executor executor) {
            f0.p(executor, "executor");
            this.f13866k = executor;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\n"}, d2 = {"Landroidx/room/RoomDatabase$b;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "Lkotlin/d1;", "a", "c", "b", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class b {
        public void a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
        }

        public void b(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
        }

        public void c(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/room/RoomDatabase$c;", "", "", "MAX_BIND_PARAMETER_CNT", "I", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J6\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002J#\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u000f\"\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0016J \u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u00140\u0014H\u0016J \u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0016\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\nR,\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00020\u001b0\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001c¨\u0006\u001f"}, d2 = {"Landroidx/room/RoomDatabase$d;", "", "Lk1/b;", "migration", "Lkotlin/d1;", "a", "", "result", "", "upgrade", "", "start", "end", "", "f", "", "migrations", "c", "([Lk1/b;)V", "b", "", "g", "e", "startVersion", "endVersion", "d", "", "Ljava/util/TreeMap;", "Ljava/util/Map;", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static class d {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Map<Integer, TreeMap<Integer, k1.b>> f13881a = new LinkedHashMap();

        private final void a(k1.b bVar) {
            int i10 = bVar.f16217a;
            int i11 = bVar.f16218b;
            Map<Integer, TreeMap<Integer, k1.b>> map = this.f13881a;
            Integer valueOf = Integer.valueOf(i10);
            TreeMap<Integer, k1.b> treeMap = map.get(valueOf);
            if (treeMap == null) {
                treeMap = new TreeMap<>();
                map.put(valueOf, treeMap);
            }
            TreeMap treeMap2 = treeMap;
            if (treeMap2.containsKey(Integer.valueOf(i11))) {
                Log.w(q0.f14043b, "Overriding migration " + treeMap2.get(Integer.valueOf(i11)) + " with " + bVar);
            }
            treeMap2.put(Integer.valueOf(i11), bVar);
        }

        /* JADX WARNING: Code restructure failed: missing block: B:20:0x0048, code lost:
            if (r6 <= r12) goto L_0x0056;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
            if (r6 < r11) goto L_0x0056;
         */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x005b A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.util.List<k1.b> f(java.util.List<k1.b> r9, boolean r10, int r11, int r12) {
            /*
                r8 = this;
            L_0x0000:
                r0 = 1
                r1 = 0
                if (r10 == 0) goto L_0x0007
                if (r11 >= r12) goto L_0x000b
                goto L_0x0009
            L_0x0007:
                if (r11 <= r12) goto L_0x000b
            L_0x0009:
                r2 = r0
                goto L_0x000c
            L_0x000b:
                r2 = r1
            L_0x000c:
                if (r2 == 0) goto L_0x006e
                java.util.Map<java.lang.Integer, java.util.TreeMap<java.lang.Integer, k1.b>> r2 = r8.f13881a
                java.lang.Integer r3 = java.lang.Integer.valueOf(r11)
                java.lang.Object r2 = r2.get(r3)
                java.util.TreeMap r2 = (java.util.TreeMap) r2
                r3 = 0
                if (r2 != 0) goto L_0x001e
                return r3
            L_0x001e:
                if (r10 == 0) goto L_0x0025
                java.util.NavigableSet r4 = r2.descendingKeySet()
                goto L_0x0029
            L_0x0025:
                java.util.Set r4 = r2.keySet()
            L_0x0029:
                java.util.Iterator r4 = r4.iterator()
            L_0x002d:
                boolean r5 = r4.hasNext()
                if (r5 == 0) goto L_0x006a
                java.lang.Object r5 = r4.next()
                java.lang.Integer r5 = (java.lang.Integer) r5
                java.lang.String r6 = "targetVersion"
                if (r10 == 0) goto L_0x004b
                int r7 = r11 + 1
                kotlin.jvm.internal.f0.o(r5, r6)
                int r6 = r5.intValue()
                if (r7 > r6) goto L_0x0058
                if (r6 > r12) goto L_0x0058
                goto L_0x0056
            L_0x004b:
                kotlin.jvm.internal.f0.o(r5, r6)
                int r6 = r5.intValue()
                if (r12 > r6) goto L_0x0058
                if (r6 >= r11) goto L_0x0058
            L_0x0056:
                r6 = r0
                goto L_0x0059
            L_0x0058:
                r6 = r1
            L_0x0059:
                if (r6 == 0) goto L_0x002d
                java.lang.Object r11 = r2.get(r5)
                kotlin.jvm.internal.f0.m(r11)
                r9.add(r11)
                int r11 = r5.intValue()
                goto L_0x006b
            L_0x006a:
                r0 = r1
            L_0x006b:
                if (r0 != 0) goto L_0x0000
                return r3
            L_0x006e:
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.room.RoomDatabase.d.f(java.util.List, boolean, int, int):java.util.List");
        }

        public void b(@NotNull List<? extends k1.b> list) {
            f0.p(list, "migrations");
            for (k1.b a10 : list) {
                a(a10);
            }
        }

        public void c(@NotNull k1.b... bVarArr) {
            f0.p(bVarArr, "migrations");
            for (k1.b a10 : bVarArr) {
                a(a10);
            }
        }

        public final boolean d(int i10, int i11) {
            Map<Integer, Map<Integer, k1.b>> g10 = g();
            if (!g10.containsKey(Integer.valueOf(i10))) {
                return false;
            }
            Map map = g10.get(Integer.valueOf(i10));
            if (map == null) {
                map = u0.z();
            }
            return map.containsKey(Integer.valueOf(i11));
        }

        @Nullable
        public List<k1.b> e(int i10, int i11) {
            if (i10 == i11) {
                return CollectionsKt__CollectionsKt.F();
            }
            return f(new ArrayList(), i11 > i10, i10, i11);
        }

        @NotNull
        public Map<Integer, Map<Integer, k1.b>> g() {
            return this.f13881a;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Landroidx/room/RoomDatabase$e;", "", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "Lkotlin/d1;", "a", "<init>", "()V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static abstract class e {
        public void a(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004H&ø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/room/RoomDatabase$f;", "", "", "sqlQuery", "", "bindArgs", "Lkotlin/d1;", "a", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public interface f {
        void a(@NotNull String str, @NotNull List<? extends Object> list);
    }

    public RoomDatabase() {
        Map<String, Object> synchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        f0.o(synchronizedMap, "synchronizedMap(mutableMapOf())");
        this.f13854m = synchronizedMap;
        this.f13855n = new LinkedHashMap();
    }

    /* access modifiers changed from: private */
    public final void B() {
        c();
        SupportSQLiteDatabase writableDatabase = s().getWritableDatabase();
        p().B(writableDatabase);
        if (writableDatabase.isWriteAheadLoggingEnabled()) {
            writableDatabase.beginTransactionNonExclusive();
        } else {
            writableDatabase.beginTransaction();
        }
    }

    /* access modifiers changed from: private */
    public final void C() {
        s().getWritableDatabase().endTransaction();
        if (!z()) {
            p().q();
        }
    }

    public static /* synthetic */ void G() {
    }

    public static /* synthetic */ Cursor K(RoomDatabase roomDatabase, SupportSQLiteQuery supportSQLiteQuery, CancellationSignal cancellationSignal, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                cancellationSignal = null;
            }
            return roomDatabase.I(supportSQLiteQuery, cancellationSignal);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: query");
    }

    private final <T> T P(Class<T> cls, SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        if (cls.isInstance(supportSQLiteOpenHelper)) {
            return supportSQLiteOpenHelper;
        }
        if (supportSQLiteOpenHelper instanceof f) {
            return P(cls, ((f) supportSQLiteOpenHelper).getDelegate());
        }
        return null;
    }

    @Deprecated(message = "Will be hidden in a future release.")
    protected static /* synthetic */ void q() {
    }

    @Deprecated(message = "Will be hidden in the next release.")
    protected static /* synthetic */ void r() {
    }

    @CallSuper
    public void A(@NotNull e eVar) {
        f0.p(eVar, "configuration");
        this.f13845d = j(eVar);
        Set<Class<? extends k1.a>> u10 = u();
        BitSet bitSet = new BitSet();
        Iterator<Class<? extends k1.a>> it2 = u10.iterator();
        while (true) {
            boolean z10 = true;
            int i10 = -1;
            if (it2.hasNext()) {
                Class next = it2.next();
                int size = eVar.f13952s.size() - 1;
                if (size >= 0) {
                    while (true) {
                        int i11 = size - 1;
                        if (next.isAssignableFrom(eVar.f13952s.get(size).getClass())) {
                            bitSet.set(size);
                            i10 = size;
                            break;
                        } else if (i11 < 0) {
                            break;
                        } else {
                            size = i11;
                        }
                    }
                }
                if (i10 < 0) {
                    z10 = false;
                }
                if (z10) {
                    this.f13850i.put(next, eVar.f13952s.get(i10));
                } else {
                    throw new IllegalArgumentException(("A required auto migration spec (" + next.getCanonicalName() + ") is missing in the database configuration.").toString());
                }
            } else {
                int size2 = eVar.f13952s.size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i12 = size2 - 1;
                        if (!bitSet.get(size2)) {
                            throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.".toString());
                        } else if (i12 < 0) {
                            break;
                        } else {
                            size2 = i12;
                        }
                    }
                }
                for (k1.b next2 : m(this.f13850i)) {
                    if (!eVar.f13937d.d(next2.f16217a, next2.f16218b)) {
                        eVar.f13937d.c(next2);
                    }
                }
                y0 y0Var = (y0) P(y0.class, s());
                if (y0Var != null) {
                    y0Var.g(eVar);
                }
                AutoClosingRoomOpenHelper autoClosingRoomOpenHelper = (AutoClosingRoomOpenHelper) P(AutoClosingRoomOpenHelper.class, s());
                if (autoClosingRoomOpenHelper != null) {
                    this.f13852k = autoClosingRoomOpenHelper.f13776b;
                    p().u(autoClosingRoomOpenHelper.f13776b);
                }
                boolean z11 = eVar.f13940g == JournalMode.WRITE_AHEAD_LOGGING;
                s().setWriteAheadLoggingEnabled(z11);
                this.f13849h = eVar.f13938e;
                this.f13843b = eVar.f13941h;
                this.f13844c = new b1(eVar.f13942i);
                this.f13847f = eVar.f13939f;
                this.f13848g = z11;
                if (eVar.f13943j != null) {
                    if (eVar.f13935b != null) {
                        p().w(eVar.f13934a, eVar.f13935b, eVar.f13943j);
                    } else {
                        throw new IllegalArgumentException("Required value was null.".toString());
                    }
                }
                Map<Class<?>, List<Class<?>>> v10 = v();
                BitSet bitSet2 = new BitSet();
                for (Map.Entry next3 : v10.entrySet()) {
                    Class cls = (Class) next3.getKey();
                    Iterator it3 = ((List) next3.getValue()).iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Class cls2 = (Class) it3.next();
                            int size3 = eVar.f13951r.size() - 1;
                            if (size3 >= 0) {
                                while (true) {
                                    int i13 = size3 - 1;
                                    if (cls2.isAssignableFrom(eVar.f13951r.get(size3).getClass())) {
                                        bitSet2.set(size3);
                                        break;
                                    } else if (i13 < 0) {
                                        break;
                                    } else {
                                        size3 = i13;
                                    }
                                }
                            }
                            size3 = -1;
                            if (size3 >= 0) {
                                this.f13855n.put(cls2, eVar.f13951r.get(size3));
                            } else {
                                throw new IllegalArgumentException(("A required type converter (" + cls2 + ") for " + cls.getCanonicalName() + " is missing in the database configuration.").toString());
                            }
                        }
                    }
                }
                int size4 = eVar.f13951r.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i14 = size4 - 1;
                        if (!bitSet2.get(size4)) {
                            throw new IllegalArgumentException("Unexpected type converter " + eVar.f13951r.get(size4) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
                        } else if (i14 >= 0) {
                            size4 = i14;
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void D(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
        f0.p(supportSQLiteDatabase, "db");
        p().n(supportSQLiteDatabase);
    }

    public final boolean E() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public boolean F() {
        Boolean bool;
        boolean isOpen;
        c cVar = this.f13852k;
        if (cVar != null) {
            isOpen = cVar.p();
        } else {
            SupportSQLiteDatabase supportSQLiteDatabase = this.f13842a;
            if (supportSQLiteDatabase != null) {
                isOpen = supportSQLiteDatabase.isOpen();
            } else {
                bool = null;
                return f0.g(bool, Boolean.TRUE);
            }
        }
        bool = Boolean.valueOf(isOpen);
        return f0.g(bool, Boolean.TRUE);
    }

    @NotNull
    @JvmOverloads
    public final Cursor H(@NotNull SupportSQLiteQuery supportSQLiteQuery) {
        f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        return K(this, supportSQLiteQuery, (CancellationSignal) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public Cursor I(@NotNull SupportSQLiteQuery supportSQLiteQuery, @Nullable CancellationSignal cancellationSignal) {
        f0.p(supportSQLiteQuery, SearchIntents.EXTRA_QUERY);
        c();
        d();
        return cancellationSignal != null ? s().getWritableDatabase().query(supportSQLiteQuery, cancellationSignal) : s().getWritableDatabase().query(supportSQLiteQuery);
    }

    @NotNull
    public Cursor J(@NotNull String str, @Nullable Object[] objArr) {
        f0.p(str, SearchIntents.EXTRA_QUERY);
        return s().getWritableDatabase().query((SupportSQLiteQuery) new o1.b(str, objArr));
    }

    public <V> V L(@NotNull Callable<V> callable) {
        f0.p(callable, "body");
        e();
        try {
            V call = callable.call();
            O();
            return call;
        } finally {
            k();
        }
    }

    public void M(@NotNull Runnable runnable) {
        f0.p(runnable, "body");
        e();
        try {
            runnable.run();
            O();
        } finally {
            k();
        }
    }

    /* access modifiers changed from: protected */
    public final void N(@NotNull Map<Class<? extends k1.a>, k1.a> map) {
        f0.p(map, "<set-?>");
        this.f13850i = map;
    }

    @Deprecated(message = "setTransactionSuccessful() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void O() {
        s().getWritableDatabase().setTransactionSuccessful();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void c() {
        if (!this.f13847f && !(!E())) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void d() {
        if (!(z() || this.f13853l.get() == null)) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    @Deprecated(message = "beginTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void e() {
        c();
        c cVar = this.f13852k;
        if (cVar == null) {
            B();
        } else {
            cVar.g(new RoomDatabase$beginTransaction$1(this));
        }
    }

    @WorkerThread
    public abstract void f();

    public void g() {
        if (F()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.f13851j.writeLock();
            f0.o(writeLock, "readWriteLock.writeLock()");
            writeLock.lock();
            try {
                p().y();
                s().close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    @NotNull
    public SupportSQLiteStatement h(@NotNull String str) {
        f0.p(str, "sql");
        c();
        d();
        return s().getWritableDatabase().compileStatement(str);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract o i();

    /* access modifiers changed from: protected */
    @NotNull
    public abstract SupportSQLiteOpenHelper j(@NotNull e eVar);

    @Deprecated(message = "endTransaction() is deprecated", replaceWith = @ReplaceWith(expression = "runInTransaction(Runnable)", imports = {}))
    public void k() {
        c cVar = this.f13852k;
        if (cVar == null) {
            C();
        } else {
            cVar.g(new RoomDatabase$endTransaction$1(this));
        }
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Map<Class<? extends k1.a>, k1.a> l() {
        return this.f13850i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @JvmSuppressWildcards
    @NotNull
    public List<k1.b> m(@NotNull Map<Class<? extends k1.a>, k1.a> map) {
        f0.p(map, "autoMigrationSpecs");
        return CollectionsKt__CollectionsKt.F();
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Map<String, Object> n() {
        return this.f13854m;
    }

    @NotNull
    public final Lock o() {
        ReentrantReadWriteLock.ReadLock readLock = this.f13851j.readLock();
        f0.o(readLock, "readWriteLock.readLock()");
        return readLock;
    }

    @NotNull
    public o p() {
        return this.f13846e;
    }

    @NotNull
    public SupportSQLiteOpenHelper s() {
        SupportSQLiteOpenHelper supportSQLiteOpenHelper = this.f13845d;
        if (supportSQLiteOpenHelper != null) {
            return supportSQLiteOpenHelper;
        }
        f0.S("internalOpenHelper");
        return null;
    }

    @NotNull
    public Executor t() {
        Executor executor = this.f13843b;
        if (executor != null) {
            return executor;
        }
        f0.S("internalQueryExecutor");
        return null;
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Set<Class<? extends k1.a>> u() {
        return f1.k();
    }

    /* access modifiers changed from: protected */
    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public Map<Class<?>, List<Class<?>>> v() {
        return u0.z();
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final ThreadLocal<Integer> w() {
        return this.f13853l;
    }

    @NotNull
    public Executor x() {
        Executor executor = this.f13844c;
        if (executor != null) {
            return executor;
        }
        f0.S("internalTransactionExecutor");
        return null;
    }

    @Nullable
    public <T> T y(@NotNull Class<T> cls) {
        f0.p(cls, "klass");
        return this.f13855n.get(cls);
    }

    public boolean z() {
        return s().getWritableDatabase().inTransaction();
    }
}
