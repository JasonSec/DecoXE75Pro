package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

final class u0 extends SQLiteOpenHelper {

    /* renamed from: c  reason: collision with root package name */
    static final String f21402c = "com.google.android.datatransport.events";

    /* renamed from: d  reason: collision with root package name */
    private static final String f21403d = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)";

    /* renamed from: e  reason: collision with root package name */
    private static final String f21404e = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)";

    /* renamed from: f  reason: collision with root package name */
    private static final String f21405f = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)";

    /* renamed from: g  reason: collision with root package name */
    private static final String f21406g = "CREATE INDEX events_backend_id on events(context_id)";

    /* renamed from: h  reason: collision with root package name */
    private static final String f21407h = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)";

    /* renamed from: i  reason: collision with root package name */
    private static final String f21408i = "DROP TABLE events";

    /* renamed from: j  reason: collision with root package name */
    private static final String f21409j = "DROP TABLE event_metadata";

    /* renamed from: k  reason: collision with root package name */
    private static final String f21410k = "DROP TABLE transport_contexts";

    /* renamed from: l  reason: collision with root package name */
    private static final String f21411l = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))";

    /* renamed from: m  reason: collision with root package name */
    private static final String f21412m = "DROP TABLE IF EXISTS event_payloads";

    /* renamed from: n  reason: collision with root package name */
    private static final String f21413n = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))";

    /* renamed from: o  reason: collision with root package name */
    private static final String f21414o = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)";

    /* renamed from: p  reason: collision with root package name */
    private static final String f21415p = ("INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + ")");

    /* renamed from: q  reason: collision with root package name */
    private static final String f21416q = "DROP TABLE IF EXISTS log_event_dropped";

    /* renamed from: r  reason: collision with root package name */
    private static final String f21417r = "DROP TABLE IF EXISTS global_log_event_state";

    /* renamed from: s  reason: collision with root package name */
    static int f21418s = 5;

    /* renamed from: t  reason: collision with root package name */
    private static final a f21419t;

    /* renamed from: u  reason: collision with root package name */
    private static final a f21420u;

    /* renamed from: v  reason: collision with root package name */
    private static final a f21421v;

    /* renamed from: w  reason: collision with root package name */
    private static final a f21422w;

    /* renamed from: x  reason: collision with root package name */
    private static final a f21423x;

    /* renamed from: y  reason: collision with root package name */
    private static final List<a> f21424y;

    /* renamed from: a  reason: collision with root package name */
    private final int f21425a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f21426b = false;

    public interface a {
        void a(SQLiteDatabase sQLiteDatabase);
    }

    static {
        p0 p0Var = new p0();
        f21419t = p0Var;
        q0 q0Var = new q0();
        f21420u = q0Var;
        r0 r0Var = new r0();
        f21421v = r0Var;
        s0 s0Var = new s0();
        f21422w = s0Var;
        t0 t0Var = new t0();
        f21423x = t0Var;
        f21424y = Arrays.asList(new a[]{p0Var, q0Var, r0Var, s0Var, t0Var});
    }

    @Inject
    u0(Context context, @Named("SQLITE_DB_NAME") String str, @Named("SCHEMA_VERSION") int i10) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i10);
        this.f21425a = i10;
    }

    private void j(SQLiteDatabase sQLiteDatabase) {
        if (!this.f21426b) {
            onConfigure(sQLiteDatabase);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void l(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f21403d);
        sQLiteDatabase.execSQL(f21404e);
        sQLiteDatabase.execSQL(f21405f);
        sQLiteDatabase.execSQL(f21406g);
        sQLiteDatabase.execSQL(f21407h);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void m(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void r(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL(f21412m);
        sQLiteDatabase.execSQL(f21411l);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void x(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(f21416q);
        sQLiteDatabase.execSQL(f21417r);
        sQLiteDatabase.execSQL(f21413n);
        sQLiteDatabase.execSQL(f21414o);
        sQLiteDatabase.execSQL(f21415p);
    }

    private void y(SQLiteDatabase sQLiteDatabase, int i10) {
        j(sQLiteDatabase);
        z(sQLiteDatabase, 0, i10);
    }

    private void z(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        List<a> list = f21424y;
        if (i11 <= list.size()) {
            while (i10 < i11) {
                f21424y.get(i10).a(sQLiteDatabase);
                i10++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i10 + " to " + i11 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f21426b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        y(sQLiteDatabase, this.f21425a);
    }

    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL(f21408i);
        sQLiteDatabase.execSQL(f21409j);
        sQLiteDatabase.execSQL(f21410k);
        sQLiteDatabase.execSQL(f21412m);
        sQLiteDatabase.execSQL(f21416q);
        sQLiteDatabase.execSQL(f21417r);
        y(sQLiteDatabase, i11);
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        j(sQLiteDatabase);
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        j(sQLiteDatabase);
        z(sQLiteDatabase, i10, i11);
    }
}
