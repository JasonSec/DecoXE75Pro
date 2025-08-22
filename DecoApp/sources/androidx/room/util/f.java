package androidx.room.util;

import android.database.Cursor;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.io.b;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000\u001a\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002\u001a$\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a \u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002\u001a\"\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¨\u0006\u0017"}, d2 = {"Landroidx/sqlite/db/SupportSQLiteDatabase;", "database", "", "tableName", "Landroidx/room/util/TableInfo;", "f", "", "Landroidx/room/util/TableInfo$c;", "c", "Landroid/database/Cursor;", "cursor", "", "Landroidx/room/util/TableInfo$d;", "b", "", "Landroidx/room/util/TableInfo$a;", "a", "Landroidx/room/util/TableInfo$e;", "e", "name", "", "unique", "d", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
public final class f {
    private static final Map<String, TableInfo.a> a(SupportSQLiteDatabase supportSQLiteDatabase, String str) {
        Throwable th2;
        Cursor query = supportSQLiteDatabase.query("PRAGMA table_info(`" + str + "`)");
        try {
            if (query.getColumnCount() <= 0) {
                Map<String, TableInfo.a> z10 = u0.z();
                b.a(query, (Throwable) null);
                return z10;
            }
            int columnIndex = query.getColumnIndex("name");
            int columnIndex2 = query.getColumnIndex("type");
            int columnIndex3 = query.getColumnIndex("notnull");
            int columnIndex4 = query.getColumnIndex("pk");
            int columnIndex5 = query.getColumnIndex("dflt_value");
            Map g10 = t0.g();
            while (query.moveToNext()) {
                String string = query.getString(columnIndex);
                String string2 = query.getString(columnIndex2);
                boolean z11 = query.getInt(columnIndex3) != 0;
                int i10 = query.getInt(columnIndex4);
                String string3 = query.getString(columnIndex5);
                f0.o(string, "name");
                f0.o(string2, "type");
                TableInfo.a aVar = r11;
                TableInfo.a aVar2 = new TableInfo.a(string, string2, z11, i10, string3, 2);
                g10.put(string, aVar);
            }
            Map<String, TableInfo.a> d10 = t0.d(g10);
            b.a(query, (Throwable) null);
            return d10;
        } catch (Throwable th3) {
            Throwable th4 = th3;
            b.a(query, th2);
            throw th4;
        }
    }

    private static final List<TableInfo.d> b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex(RtspHeaders.Values.SEQ);
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex(v.h.f6268d);
        List j10 = u.j();
        while (cursor.moveToNext()) {
            int i10 = cursor.getInt(columnIndex);
            int i11 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            f0.o(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            f0.o(string2, "cursor.getString(toColumnIndex)");
            j10.add(new TableInfo.d(i10, i11, string, string2));
        }
        return CollectionsKt___CollectionsKt.l5(u.b(j10));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00d7, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00d8, code lost:
        kotlin.io.b.a(r13, r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00db, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.util.Set<androidx.room.util.TableInfo.c> c(androidx.sqlite.db.SupportSQLiteDatabase r13, java.lang.String r14) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA foreign_key_list(`"
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = "`)"
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            android.database.Cursor r13 = r13.query((java.lang.String) r14)
            java.lang.String r14 = "id"
            int r14 = r13.getColumnIndex(r14)     // Catch:{ all -> 0x00d5 }
            java.lang.String r0 = "seq"
            int r0 = r13.getColumnIndex(r0)     // Catch:{ all -> 0x00d5 }
            java.lang.String r1 = "table"
            int r1 = r13.getColumnIndex(r1)     // Catch:{ all -> 0x00d5 }
            java.lang.String r2 = "on_delete"
            int r2 = r13.getColumnIndex(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r3 = "on_update"
            int r3 = r13.getColumnIndex(r3)     // Catch:{ all -> 0x00d5 }
            java.util.List r4 = b(r13)     // Catch:{ all -> 0x00d5 }
            r5 = -1
            r13.moveToPosition(r5)     // Catch:{ all -> 0x00d5 }
            java.util.Set r5 = kotlin.collections.e1.d()     // Catch:{ all -> 0x00d5 }
        L_0x0044:
            boolean r6 = r13.moveToNext()     // Catch:{ all -> 0x00d5 }
            if (r6 == 0) goto L_0x00cc
            int r6 = r13.getInt(r0)     // Catch:{ all -> 0x00d5 }
            if (r6 == 0) goto L_0x0051
            goto L_0x0044
        L_0x0051:
            int r6 = r13.getInt(r14)     // Catch:{ all -> 0x00d5 }
            java.util.ArrayList r11 = new java.util.ArrayList     // Catch:{ all -> 0x00d5 }
            r11.<init>()     // Catch:{ all -> 0x00d5 }
            java.util.ArrayList r12 = new java.util.ArrayList     // Catch:{ all -> 0x00d5 }
            r12.<init>()     // Catch:{ all -> 0x00d5 }
            r7 = r4
            java.lang.Iterable r7 = (java.lang.Iterable) r7     // Catch:{ all -> 0x00d5 }
            java.util.ArrayList r8 = new java.util.ArrayList     // Catch:{ all -> 0x00d5 }
            r8.<init>()     // Catch:{ all -> 0x00d5 }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ all -> 0x00d5 }
        L_0x006b:
            boolean r9 = r7.hasNext()     // Catch:{ all -> 0x00d5 }
            if (r9 == 0) goto L_0x0087
            java.lang.Object r9 = r7.next()     // Catch:{ all -> 0x00d5 }
            r10 = r9
            androidx.room.util.TableInfo$d r10 = (androidx.room.util.TableInfo.d) r10     // Catch:{ all -> 0x00d5 }
            int r10 = r10.e()     // Catch:{ all -> 0x00d5 }
            if (r10 != r6) goto L_0x0080
            r10 = 1
            goto L_0x0081
        L_0x0080:
            r10 = 0
        L_0x0081:
            if (r10 == 0) goto L_0x006b
            r8.add(r9)     // Catch:{ all -> 0x00d5 }
            goto L_0x006b
        L_0x0087:
            java.util.Iterator r6 = r8.iterator()     // Catch:{ all -> 0x00d5 }
        L_0x008b:
            boolean r7 = r6.hasNext()     // Catch:{ all -> 0x00d5 }
            if (r7 == 0) goto L_0x00a6
            java.lang.Object r7 = r6.next()     // Catch:{ all -> 0x00d5 }
            androidx.room.util.TableInfo$d r7 = (androidx.room.util.TableInfo.d) r7     // Catch:{ all -> 0x00d5 }
            java.lang.String r8 = r7.c()     // Catch:{ all -> 0x00d5 }
            r11.add(r8)     // Catch:{ all -> 0x00d5 }
            java.lang.String r7 = r7.h()     // Catch:{ all -> 0x00d5 }
            r12.add(r7)     // Catch:{ all -> 0x00d5 }
            goto L_0x008b
        L_0x00a6:
            androidx.room.util.TableInfo$c r6 = new androidx.room.util.TableInfo$c     // Catch:{ all -> 0x00d5 }
            java.lang.String r8 = r13.getString(r1)     // Catch:{ all -> 0x00d5 }
            java.lang.String r7 = "cursor.getString(tableColumnIndex)"
            kotlin.jvm.internal.f0.o(r8, r7)     // Catch:{ all -> 0x00d5 }
            java.lang.String r9 = r13.getString(r2)     // Catch:{ all -> 0x00d5 }
            java.lang.String r7 = "cursor.getString(onDeleteColumnIndex)"
            kotlin.jvm.internal.f0.o(r9, r7)     // Catch:{ all -> 0x00d5 }
            java.lang.String r10 = r13.getString(r3)     // Catch:{ all -> 0x00d5 }
            java.lang.String r7 = "cursor.getString(onUpdateColumnIndex)"
            kotlin.jvm.internal.f0.o(r10, r7)     // Catch:{ all -> 0x00d5 }
            r7 = r6
            r7.<init>(r8, r9, r10, r11, r12)     // Catch:{ all -> 0x00d5 }
            r5.add(r6)     // Catch:{ all -> 0x00d5 }
            goto L_0x0044
        L_0x00cc:
            java.util.Set r14 = kotlin.collections.e1.a(r5)     // Catch:{ all -> 0x00d5 }
            r0 = 0
            kotlin.io.b.a(r13, r0)
            return r14
        L_0x00d5:
            r14 = move-exception
            throw r14     // Catch:{ all -> 0x00d7 }
        L_0x00d7:
            r0 = move-exception
            kotlin.io.b.a(r13, r14)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.f.c(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x00a8, code lost:
        r14 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x00a9, code lost:
        kotlin.io.b.a(r12, r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00ac, code lost:
        throw r14;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final androidx.room.util.TableInfo.e d(androidx.sqlite.db.SupportSQLiteDatabase r12, java.lang.String r13, boolean r14) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "PRAGMA index_xinfo(`"
            r0.append(r1)
            r0.append(r13)
            java.lang.String r1 = "`)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.database.Cursor r12 = r12.query((java.lang.String) r0)
            java.lang.String r0 = "seqno"
            int r0 = r12.getColumnIndex(r0)     // Catch:{ all -> 0x00a6 }
            java.lang.String r1 = "cid"
            int r1 = r12.getColumnIndex(r1)     // Catch:{ all -> 0x00a6 }
            java.lang.String r2 = "name"
            int r2 = r12.getColumnIndex(r2)     // Catch:{ all -> 0x00a6 }
            java.lang.String r3 = "desc"
            int r3 = r12.getColumnIndex(r3)     // Catch:{ all -> 0x00a6 }
            r4 = 0
            r5 = -1
            if (r0 == r5) goto L_0x00a2
            if (r1 == r5) goto L_0x00a2
            if (r2 == r5) goto L_0x00a2
            if (r3 != r5) goto L_0x003d
            goto L_0x00a2
        L_0x003d:
            java.util.TreeMap r5 = new java.util.TreeMap     // Catch:{ all -> 0x00a6 }
            r5.<init>()     // Catch:{ all -> 0x00a6 }
            java.util.TreeMap r6 = new java.util.TreeMap     // Catch:{ all -> 0x00a6 }
            r6.<init>()     // Catch:{ all -> 0x00a6 }
        L_0x0047:
            boolean r7 = r12.moveToNext()     // Catch:{ all -> 0x00a6 }
            if (r7 == 0) goto L_0x007b
            int r7 = r12.getInt(r1)     // Catch:{ all -> 0x00a6 }
            if (r7 >= 0) goto L_0x0054
            goto L_0x0047
        L_0x0054:
            int r7 = r12.getInt(r0)     // Catch:{ all -> 0x00a6 }
            java.lang.String r8 = r12.getString(r2)     // Catch:{ all -> 0x00a6 }
            int r9 = r12.getInt(r3)     // Catch:{ all -> 0x00a6 }
            if (r9 <= 0) goto L_0x0065
            java.lang.String r9 = "DESC"
            goto L_0x0067
        L_0x0065:
            java.lang.String r9 = "ASC"
        L_0x0067:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00a6 }
            java.lang.String r11 = "columnName"
            kotlin.jvm.internal.f0.o(r8, r11)     // Catch:{ all -> 0x00a6 }
            r5.put(r10, r8)     // Catch:{ all -> 0x00a6 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ all -> 0x00a6 }
            r6.put(r7, r9)     // Catch:{ all -> 0x00a6 }
            goto L_0x0047
        L_0x007b:
            java.util.Collection r0 = r5.values()     // Catch:{ all -> 0x00a6 }
            java.lang.String r1 = "columnsMap.values"
            kotlin.jvm.internal.f0.o(r0, r1)     // Catch:{ all -> 0x00a6 }
            java.lang.Iterable r0 = (java.lang.Iterable) r0     // Catch:{ all -> 0x00a6 }
            java.util.List r0 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r0)     // Catch:{ all -> 0x00a6 }
            java.util.Collection r1 = r6.values()     // Catch:{ all -> 0x00a6 }
            java.lang.String r2 = "ordersMap.values"
            kotlin.jvm.internal.f0.o(r1, r2)     // Catch:{ all -> 0x00a6 }
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch:{ all -> 0x00a6 }
            java.util.List r1 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r1)     // Catch:{ all -> 0x00a6 }
            androidx.room.util.TableInfo$e r2 = new androidx.room.util.TableInfo$e     // Catch:{ all -> 0x00a6 }
            r2.<init>(r13, r14, r0, r1)     // Catch:{ all -> 0x00a6 }
            kotlin.io.b.a(r12, r4)
            return r2
        L_0x00a2:
            kotlin.io.b.a(r12, r4)
            return r4
        L_0x00a6:
            r13 = move-exception
            throw r13     // Catch:{ all -> 0x00a8 }
        L_0x00a8:
            r14 = move-exception
            kotlin.io.b.a(r12, r13)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.f.d(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String, boolean):androidx.room.util.TableInfo$e");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0078, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0079, code lost:
        kotlin.io.b.a(r10, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x007c, code lost:
        throw r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final java.util.Set<androidx.room.util.TableInfo.e> e(androidx.sqlite.db.SupportSQLiteDatabase r9, java.lang.String r10) {
        /*
            java.lang.String r0 = "name"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "PRAGMA index_list(`"
            r1.append(r2)
            r1.append(r10)
            java.lang.String r10 = "`)"
            r1.append(r10)
            java.lang.String r10 = r1.toString()
            android.database.Cursor r10 = r9.query((java.lang.String) r10)
            int r1 = r10.getColumnIndex(r0)     // Catch:{ all -> 0x0076 }
            java.lang.String r2 = "origin"
            int r2 = r10.getColumnIndex(r2)     // Catch:{ all -> 0x0076 }
            java.lang.String r3 = "unique"
            int r3 = r10.getColumnIndex(r3)     // Catch:{ all -> 0x0076 }
            r4 = -1
            r5 = 0
            if (r1 == r4) goto L_0x0072
            if (r2 == r4) goto L_0x0072
            if (r3 != r4) goto L_0x0035
            goto L_0x0072
        L_0x0035:
            java.util.Set r4 = kotlin.collections.e1.d()     // Catch:{ all -> 0x0076 }
        L_0x0039:
            boolean r6 = r10.moveToNext()     // Catch:{ all -> 0x0076 }
            if (r6 == 0) goto L_0x006a
            java.lang.String r6 = r10.getString(r2)     // Catch:{ all -> 0x0076 }
            java.lang.String r7 = "c"
            boolean r6 = kotlin.jvm.internal.f0.g(r7, r6)     // Catch:{ all -> 0x0076 }
            if (r6 != 0) goto L_0x004c
            goto L_0x0039
        L_0x004c:
            java.lang.String r6 = r10.getString(r1)     // Catch:{ all -> 0x0076 }
            int r7 = r10.getInt(r3)     // Catch:{ all -> 0x0076 }
            r8 = 1
            if (r7 != r8) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r8 = 0
        L_0x0059:
            kotlin.jvm.internal.f0.o(r6, r0)     // Catch:{ all -> 0x0076 }
            androidx.room.util.TableInfo$e r6 = d(r9, r6, r8)     // Catch:{ all -> 0x0076 }
            if (r6 != 0) goto L_0x0066
            kotlin.io.b.a(r10, r5)
            return r5
        L_0x0066:
            r4.add(r6)     // Catch:{ all -> 0x0076 }
            goto L_0x0039
        L_0x006a:
            java.util.Set r9 = kotlin.collections.e1.a(r4)     // Catch:{ all -> 0x0076 }
            kotlin.io.b.a(r10, r5)
            return r9
        L_0x0072:
            kotlin.io.b.a(r10, r5)
            return r5
        L_0x0076:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0078 }
        L_0x0078:
            r0 = move-exception
            kotlin.io.b.a(r10, r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.f.e(androidx.sqlite.db.SupportSQLiteDatabase, java.lang.String):java.util.Set");
    }

    @NotNull
    public static final TableInfo f(@NotNull SupportSQLiteDatabase supportSQLiteDatabase, @NotNull String str) {
        f0.p(supportSQLiteDatabase, "database");
        f0.p(str, "tableName");
        return new TableInfo(str, a(supportSQLiteDatabase, str), c(supportSQLiteDatabase, str), e(supportSQLiteDatabase, str));
    }
}
