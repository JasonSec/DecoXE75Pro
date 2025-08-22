package com.google.android.datatransport.runtime.scheduling.persistence;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.datatransport.runtime.firebase.transport.a;
import com.google.android.datatransport.runtime.firebase.transport.e;
import com.google.android.datatransport.runtime.i;
import com.google.android.datatransport.runtime.j;
import com.google.android.datatransport.runtime.r;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import com.google.android.datatransport.runtime.time.Monotonic;
import com.google.android.datatransport.runtime.time.WallTime;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import t2.a;

@Singleton
@WorkerThread
public class n0 implements d, t2.a, c {

    /* renamed from: f  reason: collision with root package name */
    private static final String f21377f = "SQLiteEventStore";

    /* renamed from: g  reason: collision with root package name */
    static final int f21378g = 16;

    /* renamed from: h  reason: collision with root package name */
    private static final int f21379h = 50;

    /* renamed from: i  reason: collision with root package name */
    private static final com.google.android.datatransport.c f21380i = com.google.android.datatransport.c.b("proto");

    /* renamed from: a  reason: collision with root package name */
    private final u0 f21381a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f21382b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.android.datatransport.runtime.time.a f21383c;

    /* renamed from: d  reason: collision with root package name */
    private final e f21384d;

    /* renamed from: e  reason: collision with root package name */
    private final sl.a<String> f21385e;

    interface b<T, U> {
        U apply(T t10);
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        final String f21386a;

        /* renamed from: b  reason: collision with root package name */
        final String f21387b;

        private c(String str, String str2) {
            this.f21386a = str;
            this.f21387b = str2;
        }
    }

    interface d<T> {
        T a();
    }

    @Inject
    n0(@WallTime com.google.android.datatransport.runtime.time.a aVar, @Monotonic com.google.android.datatransport.runtime.time.a aVar2, e eVar, u0 u0Var, @Named("PACKAGE_NAME") sl.a<String> aVar3) {
        this.f21381a = u0Var;
        this.f21382b = aVar;
        this.f21383c = aVar2;
        this.f21384d = eVar;
        this.f21385e = aVar3;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object C3(Map map, Cursor cursor) {
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            Set set = (Set) map.get(Long.valueOf(j10));
            if (set == null) {
                set = new HashSet();
                map.put(Long.valueOf(j10), set);
            }
            set.add(new c(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Long F3(j jVar, r rVar, SQLiteDatabase sQLiteDatabase) {
        if (j2()) {
            g(1, LogEventDropped.Reason.CACHE_FULL, jVar.l());
            return -1L;
        }
        long g12 = g1(sQLiteDatabase, rVar);
        int e10 = this.f21384d.e();
        byte[] a10 = jVar.e().a();
        boolean z10 = a10.length <= e10;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(g12));
        contentValues.put("transport_name", jVar.l());
        contentValues.put("timestamp_ms", Long.valueOf(jVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(jVar.m()));
        contentValues.put("payload_encoding", jVar.e().b().a());
        contentValues.put(e.f17505f, jVar.d());
        contentValues.put("num_attempts", 0);
        contentValues.put("inline", Boolean.valueOf(z10));
        contentValues.put("payload", z10 ? a10 : new byte[0]);
        long insert = sQLiteDatabase.insert("events", (String) null, contentValues);
        if (!z10) {
            int ceil = (int) Math.ceil(((double) a10.length) / ((double) e10));
            for (int i10 = 1; i10 <= ceil; i10++) {
                byte[] copyOfRange = Arrays.copyOfRange(a10, (i10 - 1) * e10, Math.min(i10 * e10, a10.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(insert));
                contentValues2.put("sequence_num", Integer.valueOf(i10));
                contentValues2.put("bytes", copyOfRange);
                sQLiteDatabase.insert("event_payloads", (String) null, contentValues2);
            }
        }
        for (Map.Entry next : jVar.i().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(insert));
            contentValues3.put("name", (String) next.getKey());
            contentValues3.put("value", (String) next.getValue());
            sQLiteDatabase.insert("event_metadata", (String) null, contentValues3);
        }
        return Long.valueOf(insert);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ byte[] G3(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            i10 += blob.length;
        }
        byte[] bArr = new byte[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            byte[] bArr2 = (byte[]) arrayList.get(i12);
            System.arraycopy(bArr2, 0, bArr, i11, bArr2.length);
            i11 += bArr2.length;
        }
        return bArr;
    }

    private long H1() {
        return v1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object J2(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th2);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ SQLiteDatabase K2(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to open db.", th2);
    }

    private LogEventDropped.Reason L0(int i10) {
        LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
        if (i10 == reason.getNumber()) {
            return reason;
        }
        LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
        if (i10 == reason2.getNumber()) {
            return reason2;
        }
        LogEventDropped.Reason reason3 = LogEventDropped.Reason.CACHE_FULL;
        if (i10 == reason3.getNumber()) {
            return reason3;
        }
        LogEventDropped.Reason reason4 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
        if (i10 == reason4.getNumber()) {
            return reason4;
        }
        LogEventDropped.Reason reason5 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
        if (i10 == reason5.getNumber()) {
            return reason5;
        }
        LogEventDropped.Reason reason6 = LogEventDropped.Reason.INVALID_PAYLOD;
        if (i10 == reason6.getNumber()) {
            return reason6;
        }
        LogEventDropped.Reason reason7 = LogEventDropped.Reason.SERVER_ERROR;
        if (i10 == reason7.getNumber()) {
            return reason7;
        }
        r2.a.c(f21377f, "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i10));
        return reason;
    }

    private e L1() {
        return (e) X1(new h0(this.f21382b.a()));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long M2(Cursor cursor) {
        return Long.valueOf(cursor.moveToNext() ? cursor.getLong(0) : 0);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object N3(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            g((long) i10, LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ e P2(long j10, SQLiteDatabase sQLiteDatabase) {
        return (e) h4(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new d0(j10));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object R3(String str, String str2, SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement(str).execute();
        h4(sQLiteDatabase.rawQuery(str2, (String[]) null), new q(this));
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean T3(Cursor cursor) {
        return Boolean.valueOf(cursor.getCount() > 0);
    }

    @Nullable
    private Long W1(SQLiteDatabase sQLiteDatabase, r rVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(new String[]{rVar.b(), String.valueOf(u2.a.a(rVar.d()))}));
        if (rVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(rVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) h4(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), (String) null, (String) null, (String) null), new e0());
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object W3(String str, LogEventDropped.Reason reason, long j10, SQLiteDatabase sQLiteDatabase) {
        if (!((Boolean) h4(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())}), new k0())).booleanValue()) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put("reason", Integer.valueOf(reason.getNumber()));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", (String) null, contentValues);
        } else {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j10 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(reason.getNumber())});
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object X3(long j10, r rVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j10));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{rVar.b(), String.valueOf(u2.a.a(rVar.d()))}) < 1) {
            contentValues.put("backend_name", rVar.b());
            contentValues.put("priority", Integer.valueOf(u2.a.a(rVar.d())));
            sQLiteDatabase.insert("transport_contexts", (String) null, contentValues);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object Y3(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + this.f21382b.a()).execute();
        return null;
    }

    private List<k> Z3(SQLiteDatabase sQLiteDatabase, r rVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long W1 = W1(sQLiteDatabase, rVar);
        if (W1 == null) {
            return arrayList;
        }
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        h4(sQLiteDatabase2.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", e.f17505f, "inline"}, "context_id = ?", new String[]{W1.toString()}, (String) null, (String) null, (String) null, String.valueOf(i10)), new t(this, arrayList, rVar));
        return arrayList;
    }

    private void a1(SQLiteDatabase sQLiteDatabase) {
        e4(new v(sQLiteDatabase), new x());
    }

    private Map<Long, Set<c>> a4(SQLiteDatabase sQLiteDatabase, List<k> list) {
        HashMap hashMap = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb2.append(list.get(i10).c());
            if (i10 < list.size() - 1) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        h4(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), (String[]) null, (String) null, (String) null, (String) null), new w(hashMap));
        return hashMap;
    }

    private static byte[] b4(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Long c3(Cursor cursor) {
        if (!cursor.moveToNext()) {
            return null;
        }
        return Long.valueOf(cursor.getLong(0));
    }

    private void c4(a.C0242a aVar, Map<String, List<LogEventDropped>> map) {
        for (Map.Entry next : map.entrySet()) {
            aVar.a(com.google.android.datatransport.runtime.firebase.transport.c.d().d((String) next.getKey()).c((List) next.getValue()).b());
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Boolean d3(r rVar, SQLiteDatabase sQLiteDatabase) {
        Long W1 = W1(sQLiteDatabase, rVar);
        if (W1 == null) {
            return Boolean.FALSE;
        }
        return (Boolean) h4(v1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{W1.toString()}), new y());
    }

    private byte[] d4(long j10) {
        return (byte[]) h4(v1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j10)}, (String) null, (String) null, "sequence_num"), new f0());
    }

    private <T> T e4(d<T> dVar, b<Throwable, T> bVar) {
        long a10 = this.f21383c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e10) {
                if (this.f21383c.a() >= ((long) this.f21384d.b()) + a10) {
                    return bVar.apply(e10);
                }
                SystemClock.sleep(50);
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List f3(SQLiteDatabase sQLiteDatabase) {
        return (List) h4(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new a0());
    }

    private static com.google.android.datatransport.c f4(@Nullable String str) {
        return str == null ? f21380i : com.google.android.datatransport.c.b(str);
    }

    private long g1(SQLiteDatabase sQLiteDatabase, r rVar) {
        Long W1 = W1(sQLiteDatabase, rVar);
        if (W1 != null) {
            return W1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", rVar.b());
        contentValues.put("priority", Integer.valueOf(u2.a.a(rVar.d())));
        contentValues.put("next_request_ms", 0);
        if (rVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(rVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", (String) null, contentValues);
    }

    private static String g4(Iterable<k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<k> it2 = iterable.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next().c());
            if (it2.hasNext()) {
                sb2.append(StringUtil.COMMA);
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    private long getPageSize() {
        return v1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    @VisibleForTesting
    static <T> T h4(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    private boolean j2() {
        return H1() * getPageSize() >= this.f21384d.f();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List m3(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(r.a().b(cursor.getString(1)).d(u2.a.b(cursor.getInt(2))).c(b4(cursor.getString(3))).a());
        }
        return arrayList;
    }

    private List<k> o2(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                j.a n10 = next.b().n();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    n10.c(cVar.f21386a, cVar.f21387b);
                }
                listIterator.set(k.a(next.c(), next.d(), n10.d()));
            }
        }
        return list;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ List p3(r rVar, SQLiteDatabase sQLiteDatabase) {
        List<k> Z3 = Z3(sQLiteDatabase, rVar, this.f21384d.d());
        for (Priority priority : Priority.values()) {
            if (priority != rVar.d()) {
                int d10 = this.f21384d.d() - Z3.size();
                if (d10 <= 0) {
                    break;
                }
                Z3.addAll(Z3(sQLiteDatabase, rVar.f(priority), d10));
            }
        }
        return o2(Z3, a4(sQLiteDatabase, Z3));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a r3(Map map, a.C0242a aVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            LogEventDropped.Reason L0 = L0(cursor.getInt(1));
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(LogEventDropped.d().c(L0).b(j10).a());
        }
        c4(aVar, map);
        aVar.f(L1());
        aVar.d(x1());
        aVar.c(this.f21385e.get());
        return aVar.b();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object u2(Cursor cursor) {
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(0);
            g((long) i10, LogEventDropped.Reason.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer w2(long j10, SQLiteDatabase sQLiteDatabase) {
        String[] strArr = {String.valueOf(j10)};
        h4(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new c0(this));
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ com.google.android.datatransport.runtime.firebase.transport.a w3(String str, Map map, a.C0242a aVar, SQLiteDatabase sQLiteDatabase) {
        return (com.google.android.datatransport.runtime.firebase.transport.a) h4(sQLiteDatabase.rawQuery(str, new String[0]), new i0(this, map, aVar));
    }

    private com.google.android.datatransport.runtime.firebase.transport.b x1() {
        return com.google.android.datatransport.runtime.firebase.transport.b.d().b(com.google.android.datatransport.runtime.firebase.transport.d.d().b(l1()).c(e.f21355f.f()).a()).a();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Object z2(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.delete("events", (String) null, new String[0]);
        sQLiteDatabase.delete("transport_contexts", (String) null, new String[0]);
        return null;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object z3(List list, r rVar, Cursor cursor) {
        while (cursor.moveToNext()) {
            boolean z10 = false;
            long j10 = cursor.getLong(0);
            if (cursor.getInt(7) != 0) {
                z10 = true;
            }
            j.a k10 = j.a().j(cursor.getString(1)).i(cursor.getLong(2)).k(cursor.getLong(3));
            k10.h(z10 ? new i(f4(cursor.getString(4)), cursor.getBlob(5)) : new i(f4(cursor.getString(4)), d4(j10)));
            if (!cursor.isNull(6)) {
                k10.g(Integer.valueOf(cursor.getInt(6)));
            }
            list.add(k.a(j10, rVar, k10.d()));
        }
        return null;
    }

    @Nullable
    public k A3(r rVar, j jVar) {
        r2.a.e(f21377f, "Storing event with priority=%s, name=%s for destination %s", rVar.d(), jVar.l(), rVar.b());
        long longValue = ((Long) X1(new m0(this, jVar, rVar))).longValue();
        if (longValue < 1) {
            return null;
        }
        return k.a(longValue, rVar, jVar);
    }

    @RestrictTo({RestrictTo.Scope.TESTS})
    public void E0() {
        X1(new l());
    }

    public void E1(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            X1(new b0(this, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + g4(iterable), "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name"));
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public <T> T X1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase v12 = v1();
        v12.beginTransaction();
        try {
            T apply = bVar.apply(v12);
            v12.setTransactionSuccessful();
            return apply;
        } finally {
            v12.endTransaction();
        }
    }

    public void Y(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            v1().compileStatement("DELETE FROM events WHERE _id in " + g4(iterable)).execute();
        }
    }

    public void a() {
        X1(new s(this));
    }

    public <T> T c(a.C0250a<T> aVar) {
        SQLiteDatabase v12 = v1();
        a1(v12);
        try {
            T execute = aVar.execute();
            v12.setTransactionSuccessful();
            return execute;
        } finally {
            v12.endTransaction();
        }
    }

    public void close() {
        this.f21381a.close();
    }

    public com.google.android.datatransport.runtime.firebase.transport.a e() {
        return (com.google.android.datatransport.runtime.firebase.transport.a) X1(new g0(this, "SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new HashMap(), com.google.android.datatransport.runtime.firebase.transport.a.h()));
    }

    public void g(long j10, LogEventDropped.Reason reason, String str) {
        X1(new m(str, reason, j10));
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public long l1() {
        return H1() * getPageSize();
    }

    public void n0(r rVar, long j10) {
        X1(new r(j10, rVar));
    }

    public Iterable<k> n2(r rVar) {
        return (Iterable) X1(new z(this, rVar));
    }

    public int o() {
        return ((Integer) X1(new u(this, this.f21382b.a() - this.f21384d.c()))).intValue();
    }

    public Iterable<r> r0() {
        return (Iterable) X1(new j0());
    }

    public long r1(r rVar) {
        return ((Long) h4(v1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{rVar.b(), String.valueOf(u2.a.a(rVar.d()))}), new p())).longValue();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public SQLiteDatabase v1() {
        u0 u0Var = this.f21381a;
        Objects.requireNonNull(u0Var);
        return (SQLiteDatabase) e4(new n(u0Var), new o());
    }

    public boolean w1(r rVar) {
        return ((Boolean) X1(new l0(this, rVar))).booleanValue();
    }
}
