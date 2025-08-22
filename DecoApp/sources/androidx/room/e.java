package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RestrictTo;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import k1.a;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001BÏ\u0001\b\u0007\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\b\u0010,\u001a\u0004\u0018\u00010)\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;\u0012\b\u0010C\u001a\u0004\u0018\u00010@\u0012\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017\u0012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020F0\u0017¢\u0006\u0004\bK\u0010LBk\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101¢\u0006\u0004\bK\u0010MB\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101¢\u0006\u0004\bK\u0010NB\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107¢\u0006\u0004\bK\u0010OB§\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;¢\u0006\u0004\bK\u0010PB±\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;\u0012\b\u0010C\u001a\u0004\u0018\u00010@¢\u0006\u0004\bK\u0010QB¿\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;\u0012\b\u0010C\u001a\u0004\u0018\u00010@\u0012\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017¢\u0006\u0004\bK\u0010RBÍ\u0001\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\u0006\u0010&\u001a\u00020#\u0012\u0006\u0010(\u001a\u00020#\u0012\u0006\u0010J\u001a\u00020\u0004\u0012\u0006\u0010.\u001a\u00020\u0004\u0012\u0006\u00100\u001a\u00020\u0004\u0012\u000e\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u000101\u0012\b\u00106\u001a\u0004\u0018\u00010\f\u0012\b\u0010:\u001a\u0004\u0018\u000107\u0012\u000e\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;\u0012\b\u0010C\u001a\u0004\u0018\u00010@\u0012\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u0017\u0012\f\u0010H\u001a\b\u0012\u0004\u0012\u00020F0\u0017¢\u0006\u0004\bK\u0010SJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017J\u0018\u0010\b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016R\u0014\u0010\u000b\u001a\u00020\t8\u0006X\u0004¢\u0006\u0006\n\u0004\b\b\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8\u0006X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0006X\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020#8\u0006X\u0004¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u0004\u0018\u00010)8\u0006X\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010.\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b-\u0010\u001dR\u0014\u00100\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\b/\u0010\u001dR\u001c\u00104\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001018\u0002X\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0004\u0018\u00010\f8\u0006X\u0004¢\u0006\u0006\n\u0004\b5\u0010\rR\u0016\u0010:\u001a\u0004\u0018\u0001078\u0006X\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001c\u0010?\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;8\u0006X\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u0004\u0018\u00010@8\u0006X\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010\u00178\u0006X\u0004¢\u0006\u0006\n\u0004\bD\u0010\u001aR\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020F0\u00178\u0006X\u0004¢\u0006\u0006\n\u0004\bG\u0010\u001aR\u0014\u0010J\u001a\u00020\u00048\u0006X\u0004¢\u0006\u0006\n\u0004\bI\u0010\u001d¨\u0006T"}, d2 = {"Landroidx/room/e;", "", "", "version", "", "b", "fromVersion", "toVersion", "a", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "Ljava/lang/String;", "name", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "c", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;", "sqliteOpenHelperFactory", "Landroidx/room/RoomDatabase$d;", "d", "Landroidx/room/RoomDatabase$d;", "migrationContainer", "", "Landroidx/room/RoomDatabase$b;", "e", "Ljava/util/List;", "callbacks", "f", "Z", "allowMainThreadQueries", "Landroidx/room/RoomDatabase$JournalMode;", "g", "Landroidx/room/RoomDatabase$JournalMode;", "journalMode", "Ljava/util/concurrent/Executor;", "h", "Ljava/util/concurrent/Executor;", "queryExecutor", "i", "transactionExecutor", "Landroid/content/Intent;", "j", "Landroid/content/Intent;", "multiInstanceInvalidationServiceIntent", "k", "requireMigration", "l", "allowDestructiveMigrationOnDowngrade", "", "m", "Ljava/util/Set;", "migrationNotRequiredFrom", "n", "copyFromAssetPath", "Ljava/io/File;", "o", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "p", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "Landroidx/room/RoomDatabase$e;", "q", "Landroidx/room/RoomDatabase$e;", "prepackagedDatabaseCallback", "r", "typeConverters", "Lk1/a;", "s", "autoMigrationSpecs", "t", "multiInstanceInvalidation", "<init>", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Landroid/content/Intent;ZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$e;Ljava/util/List;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;ZLjava/util/Set;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$e;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$e;Ljava/util/List;)V", "(Landroid/content/Context;Ljava/lang/String;Landroidx/sqlite/db/SupportSQLiteOpenHelper$b;Landroidx/room/RoomDatabase$d;Ljava/util/List;ZLandroidx/room/RoomDatabase$JournalMode;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZZLjava/util/Set;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;Landroidx/room/RoomDatabase$e;Ljava/util/List;Ljava/util/List;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public class e {
    @NotNull
    @JvmField

    /* renamed from: a  reason: collision with root package name */
    public final Context f13934a;
    @Nullable
    @JvmField

    /* renamed from: b  reason: collision with root package name */
    public final String f13935b;
    @NotNull
    @JvmField

    /* renamed from: c  reason: collision with root package name */
    public final SupportSQLiteOpenHelper.b f13936c;
    @NotNull
    @JvmField

    /* renamed from: d  reason: collision with root package name */
    public final RoomDatabase.d f13937d;
    @Nullable
    @JvmField

    /* renamed from: e  reason: collision with root package name */
    public final List<RoomDatabase.b> f13938e;
    @JvmField

    /* renamed from: f  reason: collision with root package name */
    public final boolean f13939f;
    @NotNull
    @JvmField

    /* renamed from: g  reason: collision with root package name */
    public final RoomDatabase.JournalMode f13940g;
    @NotNull
    @JvmField

    /* renamed from: h  reason: collision with root package name */
    public final Executor f13941h;
    @NotNull
    @JvmField

    /* renamed from: i  reason: collision with root package name */
    public final Executor f13942i;
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @JvmField

    /* renamed from: j  reason: collision with root package name */
    public final Intent f13943j;
    @JvmField

    /* renamed from: k  reason: collision with root package name */
    public final boolean f13944k;
    @JvmField

    /* renamed from: l  reason: collision with root package name */
    public final boolean f13945l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final Set<Integer> f13946m;
    @Nullable
    @JvmField

    /* renamed from: n  reason: collision with root package name */
    public final String f13947n;
    @Nullable
    @JvmField

    /* renamed from: o  reason: collision with root package name */
    public final File f13948o;
    @Nullable
    @JvmField

    /* renamed from: p  reason: collision with root package name */
    public final Callable<InputStream> f13949p;
    @Nullable
    @JvmField

    /* renamed from: q  reason: collision with root package name */
    public final RoomDatabase.e f13950q;
    @NotNull
    @JvmField

    /* renamed from: r  reason: collision with root package name */
    public final List<Object> f13951r;
    @NotNull
    @JvmField

    /* renamed from: s  reason: collision with root package name */
    public final List<a> f13952s;
    @JvmField

    /* renamed from: t  reason: collision with root package name */
    public final boolean f13953t;

    @SuppressLint({"LambdaLast"})
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public e(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.b bVar, @NotNull RoomDatabase.d dVar, @Nullable List<? extends RoomDatabase.b> list, boolean z10, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor executor, @NotNull Executor executor2, @Nullable Intent intent, boolean z11, boolean z12, @Nullable Set<Integer> set, @Nullable String str2, @Nullable File file, @Nullable Callable<InputStream> callable, @Nullable RoomDatabase.e eVar, @NotNull List<? extends Object> list2, @NotNull List<? extends a> list3) {
        RoomDatabase.JournalMode journalMode2 = journalMode;
        Executor executor3 = executor;
        Executor executor4 = executor2;
        Intent intent2 = intent;
        List<? extends Object> list4 = list2;
        List<? extends a> list5 = list3;
        f0.p(context, "context");
        f0.p(bVar, "sqliteOpenHelperFactory");
        f0.p(dVar, "migrationContainer");
        f0.p(journalMode2, "journalMode");
        f0.p(executor3, "queryExecutor");
        f0.p(executor4, "transactionExecutor");
        f0.p(list4, "typeConverters");
        f0.p(list5, "autoMigrationSpecs");
        this.f13934a = context;
        this.f13935b = str;
        this.f13936c = bVar;
        this.f13937d = dVar;
        this.f13938e = list;
        this.f13939f = z10;
        this.f13940g = journalMode2;
        this.f13941h = executor3;
        this.f13942i = executor4;
        this.f13943j = intent2;
        this.f13944k = z11;
        this.f13945l = z12;
        this.f13946m = set;
        this.f13947n = str2;
        this.f13948o = file;
        this.f13949p = callable;
        this.f13950q = eVar;
        this.f13951r = list4;
        this.f13952s = list5;
        this.f13953t = intent2 != null;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            if (r30 == 0) goto L_0x0034
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            r10 = r0
            java.util.List r18 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            java.util.List r19 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33, @org.jetbrains.annotations.Nullable java.lang.String r34, @org.jetbrains.annotations.Nullable java.io.File r35) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            if (r30 == 0) goto L_0x0034
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            r10 = r0
            java.util.List r18 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            java.util.List r19 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            r16 = 0
            r17 = 0
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r15 = r35
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set, java.lang.String, java.io.File):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33, @org.jetbrains.annotations.Nullable java.lang.String r34, @org.jetbrains.annotations.Nullable java.io.File r35, @org.jetbrains.annotations.Nullable java.util.concurrent.Callable<java.io.InputStream> r36) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            if (r30 == 0) goto L_0x0034
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            r10 = r0
            java.util.List r18 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            java.util.List r19 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            r17 = 0
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r15 = r35
            r16 = r36
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set, java.lang.String, java.io.File, java.util.concurrent.Callable):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @android.annotation.SuppressLint({"LambdaLast"})
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33, @org.jetbrains.annotations.Nullable java.lang.String r34, @org.jetbrains.annotations.Nullable java.io.File r35, @org.jetbrains.annotations.Nullable java.util.concurrent.Callable<java.io.InputStream> r36, @org.jetbrains.annotations.Nullable androidx.room.RoomDatabase.e r37) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            if (r30 == 0) goto L_0x0034
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x0035
        L_0x0034:
            r0 = 0
        L_0x0035:
            r10 = r0
            java.util.List r18 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            java.util.List r19 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r15 = r35
            r16 = r36
            r17 = r37
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set, java.lang.String, java.io.File, java.util.concurrent.Callable, androidx.room.RoomDatabase$e):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @android.annotation.SuppressLint({"LambdaLast"})
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33, @org.jetbrains.annotations.Nullable java.lang.String r34, @org.jetbrains.annotations.Nullable java.io.File r35, @org.jetbrains.annotations.Nullable java.util.concurrent.Callable<java.io.InputStream> r36, @org.jetbrains.annotations.Nullable androidx.room.RoomDatabase.e r37, @org.jetbrains.annotations.NotNull java.util.List<? extends java.lang.Object> r38) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "typeConverters"
            r15 = r38
            kotlin.jvm.internal.f0.p(r15, r0)
            if (r30 == 0) goto L_0x003b
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x003c
        L_0x003b:
            r0 = 0
        L_0x003c:
            r10 = r0
            java.util.List r19 = kotlin.collections.CollectionsKt__CollectionsKt.F()
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r15 = r35
            r16 = r36
            r17 = r37
            r18 = r38
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set, java.lang.String, java.io.File, java.util.concurrent.Callable, androidx.room.RoomDatabase$e, java.util.List):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    @android.annotation.SuppressLint({"LambdaLast"})
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @kotlin.Deprecated(message = "This constructor is deprecated.", replaceWith = @kotlin.ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public e(@org.jetbrains.annotations.NotNull android.content.Context r21, @org.jetbrains.annotations.Nullable java.lang.String r22, @org.jetbrains.annotations.NotNull androidx.sqlite.db.SupportSQLiteOpenHelper.b r23, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.d r24, @org.jetbrains.annotations.Nullable java.util.List<? extends androidx.room.RoomDatabase.b> r25, boolean r26, @org.jetbrains.annotations.NotNull androidx.room.RoomDatabase.JournalMode r27, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r28, @org.jetbrains.annotations.NotNull java.util.concurrent.Executor r29, boolean r30, boolean r31, boolean r32, @org.jetbrains.annotations.Nullable java.util.Set<java.lang.Integer> r33, @org.jetbrains.annotations.Nullable java.lang.String r34, @org.jetbrains.annotations.Nullable java.io.File r35, @org.jetbrains.annotations.Nullable java.util.concurrent.Callable<java.io.InputStream> r36, @org.jetbrains.annotations.Nullable androidx.room.RoomDatabase.e r37, @org.jetbrains.annotations.NotNull java.util.List<? extends java.lang.Object> r38, @org.jetbrains.annotations.NotNull java.util.List<? extends k1.a> r39) {
        /*
            r20 = this;
            r1 = r21
            java.lang.String r0 = "context"
            kotlin.jvm.internal.f0.p(r1, r0)
            java.lang.String r0 = "sqliteOpenHelperFactory"
            r3 = r23
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "migrationContainer"
            r4 = r24
            kotlin.jvm.internal.f0.p(r4, r0)
            java.lang.String r0 = "journalMode"
            r7 = r27
            kotlin.jvm.internal.f0.p(r7, r0)
            java.lang.String r0 = "queryExecutor"
            r8 = r28
            kotlin.jvm.internal.f0.p(r8, r0)
            java.lang.String r0 = "transactionExecutor"
            r9 = r29
            kotlin.jvm.internal.f0.p(r9, r0)
            java.lang.String r0 = "typeConverters"
            r15 = r38
            kotlin.jvm.internal.f0.p(r15, r0)
            java.lang.String r0 = "autoMigrationSpecs"
            r14 = r39
            kotlin.jvm.internal.f0.p(r14, r0)
            if (r30 == 0) goto L_0x0042
            android.content.Intent r0 = new android.content.Intent
            java.lang.Class<androidx.room.MultiInstanceInvalidationService> r2 = androidx.room.MultiInstanceInvalidationService.class
            r0.<init>(r1, r2)
            goto L_0x0043
        L_0x0042:
            r0 = 0
        L_0x0043:
            r10 = r0
            r17 = 0
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = r23
            r4 = r24
            r5 = r25
            r6 = r26
            r7 = r27
            r8 = r28
            r9 = r29
            r11 = r31
            r12 = r32
            r13 = r33
            r14 = r34
            r15 = r35
            r16 = r36
            r18 = r38
            r19 = r39
            r0.<init>((android.content.Context) r1, (java.lang.String) r2, (androidx.sqlite.db.SupportSQLiteOpenHelper.b) r3, (androidx.room.RoomDatabase.d) r4, (java.util.List<? extends androidx.room.RoomDatabase.b>) r5, (boolean) r6, (androidx.room.RoomDatabase.JournalMode) r7, (java.util.concurrent.Executor) r8, (java.util.concurrent.Executor) r9, (android.content.Intent) r10, (boolean) r11, (boolean) r12, (java.util.Set<java.lang.Integer>) r13, (java.lang.String) r14, (java.io.File) r15, (java.util.concurrent.Callable<java.io.InputStream>) r16, (androidx.room.RoomDatabase.e) r17, (java.util.List<? extends java.lang.Object>) r18, (java.util.List<? extends k1.a>) r19)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.e.<init>(android.content.Context, java.lang.String, androidx.sqlite.db.SupportSQLiteOpenHelper$b, androidx.room.RoomDatabase$d, java.util.List, boolean, androidx.room.RoomDatabase$JournalMode, java.util.concurrent.Executor, java.util.concurrent.Executor, boolean, boolean, boolean, java.util.Set, java.lang.String, java.io.File, java.util.concurrent.Callable, androidx.room.RoomDatabase$e, java.util.List, java.util.List):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "This constructor is deprecated.", replaceWith = @ReplaceWith(expression = "DatabaseConfiguration(Context, String, SupportSQLiteOpenHelper.Factory, RoomDatabase.MigrationContainer, List, boolean, RoomDatabase.JournalMode, Executor, Executor, Intent, boolean, boolean, Set, String, File, Callable, RoomDatabase.PrepackagedDatabaseCallback, List, List)", imports = {}))
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public e(@NotNull Context context, @Nullable String str, @NotNull SupportSQLiteOpenHelper.b bVar, @NotNull RoomDatabase.d dVar, @Nullable List<? extends RoomDatabase.b> list, boolean z10, @NotNull RoomDatabase.JournalMode journalMode, @NotNull Executor executor, boolean z11, @Nullable Set<Integer> set) {
        this(context, str, bVar, dVar, list, z10, journalMode, executor, executor, (Intent) null, z11, false, set, (String) null, (File) null, (Callable<InputStream>) null, (RoomDatabase.e) null, (List<? extends Object>) CollectionsKt__CollectionsKt.F(), (List<? extends a>) CollectionsKt__CollectionsKt.F());
        f0.p(context, "context");
        f0.p(bVar, "sqliteOpenHelperFactory");
        f0.p(dVar, "migrationContainer");
        f0.p(journalMode, "journalMode");
        f0.p(executor, "queryExecutor");
    }

    public boolean a(int i10, int i11) {
        Set<Integer> set;
        if (!(i10 > i11) || !this.f13945l) {
            return this.f13944k && ((set = this.f13946m) == null || !set.contains(Integer.valueOf(i10)));
        }
        return false;
    }

    @Deprecated(message = "Use [isMigrationRequired(int, int)] which takes\n      [allowDestructiveMigrationOnDowngrade] into account.", replaceWith = @ReplaceWith(expression = "isMigrationRequired(version, version + 1)", imports = {}))
    public boolean b(int i10) {
        return a(i10, i10 + 1);
    }
}
