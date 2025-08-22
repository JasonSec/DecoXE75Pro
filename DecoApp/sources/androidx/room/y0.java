package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.room.util.b;
import androidx.room.util.c;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.e;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c\u0012\u0006\u0010#\u001a\u00020!\u0012\u0006\u0010(\u001a\u00020\u0001¢\u0006\u0004\b5\u00106J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\f\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0003H\u0017J\b\u0010\u000f\u001a\u00020\u0005H\u0016J\u000e\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0010R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u0004\u0018\u00010\u00078\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001aR\u001c\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001a\u0010(\u001a\u00020\u00018\u0016X\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010)R\u0016\u0010+\u001a\u00020\u00038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010\u00168VX\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00102\u001a\u00020/8VX\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00104\u001a\u00020/8VX\u0004¢\u0006\u0006\u001a\u0004\b3\u00101¨\u00067"}, d2 = {"Landroidx/room/y0;", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "Landroidx/room/f;", "", "writable", "Lkotlin/d1;", "h", "Ljava/io/File;", "destinationFile", "a", "databaseFile", "e", "c", "enabled", "setWriteAheadLoggingEnabled", "close", "Landroidx/room/e;", "databaseConfiguration", "g", "Landroid/content/Context;", "Landroid/content/Context;", "context", "", "b", "Ljava/lang/String;", "copyFromAssetPath", "Ljava/io/File;", "copyFromFile", "Ljava/util/concurrent/Callable;", "Ljava/io/InputStream;", "d", "Ljava/util/concurrent/Callable;", "copyFromInputStream", "", "I", "databaseVersion", "f", "Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "getDelegate", "()Landroidx/sqlite/db/SupportSQLiteOpenHelper;", "delegate", "Landroidx/room/e;", "Z", "verified", "getDatabaseName", "()Ljava/lang/String;", "databaseName", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "getWritableDatabase", "()Landroidx/sqlite/db/SupportSQLiteDatabase;", "writableDatabase", "getReadableDatabase", "readableDatabase", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILandroidx/sqlite/db/SupportSQLiteOpenHelper;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
public final class y0 implements SupportSQLiteOpenHelper, f {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f14180a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f14181b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final File f14182c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Callable<InputStream> f14183d;

    /* renamed from: e  reason: collision with root package name */
    private final int f14184e;
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final SupportSQLiteOpenHelper f14185f;

    /* renamed from: g  reason: collision with root package name */
    private e f14186g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f14187h;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, d2 = {"androidx/room/y0$a", "Landroidx/sqlite/db/SupportSQLiteOpenHelper$a;", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db", "Lkotlin/d1;", "d", "", "oldVersion", "newVersion", "g", "f", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    public static final class a extends SupportSQLiteOpenHelper.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f14188d;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(int i10, int i11) {
            super(i11);
            this.f14188d = i10;
        }

        public void d(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
        }

        public void f(@NotNull SupportSQLiteDatabase supportSQLiteDatabase) {
            f0.p(supportSQLiteDatabase, "db");
            int i10 = this.f14188d;
            if (i10 < 1) {
                supportSQLiteDatabase.setVersion(i10);
            }
        }

        public void g(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, int i10, int i11) {
            f0.p(supportSQLiteDatabase, "db");
        }
    }

    public y0(@NotNull Context context, @Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, int i10, @NotNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        f0.p(context, "context");
        f0.p(supportSQLiteOpenHelper, "delegate");
        this.f14180a = context;
        this.f14181b = str;
        this.f14182c = file;
        this.f14183d = callable;
        this.f14184e = i10;
        this.f14185f = supportSQLiteOpenHelper;
    }

    private final void a(File file, boolean z10) throws IOException {
        ReadableByteChannel newChannel;
        String str;
        if (this.f14181b != null) {
            newChannel = Channels.newChannel(this.f14180a.getAssets().open(this.f14181b));
            str = "newChannel(context.assets.open(copyFromAssetPath))";
        } else if (this.f14182c != null) {
            newChannel = new FileInputStream(this.f14182c).getChannel();
            str = "FileInputStream(copyFromFile).channel";
        } else {
            Callable<InputStream> callable = this.f14183d;
            if (callable != null) {
                try {
                    newChannel = Channels.newChannel(callable.call());
                    str = "newChannel(inputStream)";
                } catch (Exception e10) {
                    throw new IOException("inputStreamCallable exception on call", e10);
                }
            } else {
                throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
            }
        }
        f0.o(newChannel, str);
        File createTempFile = File.createTempFile("room-copy-helper", ".tmp", this.f14180a.getCacheDir());
        createTempFile.deleteOnExit();
        FileChannel channel = new FileOutputStream(createTempFile).getChannel();
        f0.o(channel, "output");
        c.a(newChannel, channel);
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            f0.o(createTempFile, "intermediateFile");
            e(createTempFile, z10);
            if (!createTempFile.renameTo(file)) {
                throw new IOException("Failed to move intermediate file (" + createTempFile.getAbsolutePath() + ") to destination (" + file.getAbsolutePath() + ").");
            }
            return;
        }
        throw new IOException("Failed to create directories for " + file.getAbsolutePath());
    }

    private final SupportSQLiteOpenHelper c(File file) {
        try {
            int g10 = b.g(file);
            return new e().create(SupportSQLiteOpenHelper.Configuration.f14262f.a(this.f14180a).d(file.getAbsolutePath()).c(new a(g10, u.u(g10, 1))).b());
        } catch (IOException e10) {
            throw new RuntimeException("Malformed database file, unable to read version.", e10);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0037, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0038, code lost:
        kotlin.io.b.a(r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003b, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void e(java.io.File r4, boolean r5) {
        /*
            r3 = this;
            androidx.room.e r0 = r3.f14186g
            java.lang.String r1 = "databaseConfiguration"
            r2 = 0
            if (r0 != 0) goto L_0x000b
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x000b:
            androidx.room.RoomDatabase$e r0 = r0.f13950q
            if (r0 != 0) goto L_0x0010
            return
        L_0x0010:
            androidx.sqlite.db.SupportSQLiteOpenHelper r4 = r3.c(r4)
            if (r5 == 0) goto L_0x001b
            androidx.sqlite.db.SupportSQLiteDatabase r5 = r4.getWritableDatabase()     // Catch:{ all -> 0x0035 }
            goto L_0x001f
        L_0x001b:
            androidx.sqlite.db.SupportSQLiteDatabase r5 = r4.getReadableDatabase()     // Catch:{ all -> 0x0035 }
        L_0x001f:
            androidx.room.e r0 = r3.f14186g     // Catch:{ all -> 0x0035 }
            if (r0 != 0) goto L_0x0027
            kotlin.jvm.internal.f0.S(r1)     // Catch:{ all -> 0x0035 }
            r0 = r2
        L_0x0027:
            androidx.room.RoomDatabase$e r0 = r0.f13950q     // Catch:{ all -> 0x0035 }
            kotlin.jvm.internal.f0.m(r0)     // Catch:{ all -> 0x0035 }
            r0.a(r5)     // Catch:{ all -> 0x0035 }
            kotlin.d1 r5 = kotlin.d1.f92397a     // Catch:{ all -> 0x0035 }
            kotlin.io.b.a(r4, r2)
            return
        L_0x0035:
            r5 = move-exception
            throw r5     // Catch:{ all -> 0x0037 }
        L_0x0037:
            r0 = move-exception
            kotlin.io.b.a(r4, r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.y0.e(java.io.File, boolean):void");
    }

    private final void h(boolean z10) {
        String databaseName = getDatabaseName();
        if (databaseName != null) {
            File databasePath = this.f14180a.getDatabasePath(databaseName);
            e eVar = this.f14186g;
            e eVar2 = null;
            if (eVar == null) {
                f0.S("databaseConfiguration");
                eVar = null;
            }
            boolean z11 = eVar.f13953t;
            File filesDir = this.f14180a.getFilesDir();
            f0.o(filesDir, "context.filesDir");
            p1.a aVar = new p1.a(databaseName, filesDir, z11);
            try {
                p1.a.c(aVar, false, 1, (Object) null);
                if (!databasePath.exists()) {
                    f0.o(databasePath, "databaseFile");
                    a(databasePath, z10);
                    aVar.d();
                    return;
                }
                try {
                    f0.o(databasePath, "databaseFile");
                    int g10 = b.g(databasePath);
                    if (g10 == this.f14184e) {
                        aVar.d();
                        return;
                    }
                    e eVar3 = this.f14186g;
                    if (eVar3 == null) {
                        f0.S("databaseConfiguration");
                    } else {
                        eVar2 = eVar3;
                    }
                    if (eVar2.a(g10, this.f14184e)) {
                        aVar.d();
                        return;
                    }
                    if (this.f14180a.deleteDatabase(databaseName)) {
                        try {
                            a(databasePath, z10);
                        } catch (IOException e10) {
                            Log.w(q0.f14043b, "Unable to copy database file.", e10);
                        }
                    } else {
                        Log.w(q0.f14043b, "Failed to delete database file (" + databaseName + ") for a copy destructive migration.");
                    }
                    aVar.d();
                } catch (IOException e11) {
                    Log.w(q0.f14043b, "Unable to read database version.", e11);
                    aVar.d();
                }
            } catch (IOException e12) {
                throw new RuntimeException("Unable to copy database file.", e12);
            } catch (Throwable th2) {
                aVar.d();
                throw th2;
            }
        } else {
            throw new IllegalStateException("Required value was null.".toString());
        }
    }

    public synchronized void close() {
        getDelegate().close();
        this.f14187h = false;
    }

    public final void g(@NotNull e eVar) {
        f0.p(eVar, "databaseConfiguration");
        this.f14186g = eVar;
    }

    @Nullable
    public String getDatabaseName() {
        return getDelegate().getDatabaseName();
    }

    @NotNull
    public SupportSQLiteOpenHelper getDelegate() {
        return this.f14185f;
    }

    @NotNull
    public SupportSQLiteDatabase getReadableDatabase() {
        if (!this.f14187h) {
            h(false);
            this.f14187h = true;
        }
        return getDelegate().getReadableDatabase();
    }

    @NotNull
    public SupportSQLiteDatabase getWritableDatabase() {
        if (!this.f14187h) {
            h(true);
            this.f14187h = true;
        }
        return getDelegate().getWritableDatabase();
    }

    @RequiresApi(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z10) {
        getDelegate().setWriteAheadLoggingEnabled(z10);
    }
}
