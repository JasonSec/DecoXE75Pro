package androidx.room.util;

import android.database.Cursor;
import android.database.CursorWrapper;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import gm.l;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0004\u001a\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0016\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0018\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002\u001a%\u0010\u0001\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0001\u0010\f\u001a1\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\r*\u00020\u00002\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u000eH\bø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0014\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0016"}, d2 = {"Landroid/database/Cursor;", "c", "a", "", "name", "", "d", "e", "cursor", "b", "", "columnNames", "([Ljava/lang/String;Ljava/lang/String;)I", "R", "Lkotlin/Function1;", "block", "f", "(Landroid/database/Cursor;Lgm/l;)Ljava/lang/Object;", "", "mapping", "g", "(Landroid/database/Cursor;[Ljava/lang/String;[I)Landroid/database/Cursor;", "room-runtime_release"}, k = 2, mv = {1, 7, 1})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
@JvmName(name = "CursorUtil")
public final class a {

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"androidx/room/util/a$a", "Landroid/database/CursorWrapper;", "", "columnName", "", "getColumnIndex", "room-runtime_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: androidx.room.util.a$a  reason: collision with other inner class name */
    public static final class C0134a extends CursorWrapper {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String[] f14115a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int[] f14116b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        C0134a(Cursor cursor, String[] strArr, int[] iArr) {
            super(cursor);
            this.f14115a = strArr;
            this.f14116b = iArr;
        }

        public int getColumnIndex(@NotNull String str) {
            f0.p(str, "columnName");
            String[] strArr = this.f14115a;
            int[] iArr = this.f14116b;
            int length = strArr.length;
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i11 + 1;
                if (u.K1(strArr[i10], str, true)) {
                    return iArr[i11];
                }
                i10++;
                i11 = i12;
            }
            return super.getColumnIndex(str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0071, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0072, code lost:
        kotlin.io.b.a(r7, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0075, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final android.database.Cursor a(@org.jetbrains.annotations.NotNull android.database.Cursor r7) {
        /*
            java.lang.String r0 = "c"
            kotlin.jvm.internal.f0.p(r7, r0)
            android.database.MatrixCursor r0 = new android.database.MatrixCursor     // Catch:{ all -> 0x006f }
            java.lang.String[] r1 = r7.getColumnNames()     // Catch:{ all -> 0x006f }
            int r2 = r7.getCount()     // Catch:{ all -> 0x006f }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x006f }
        L_0x0012:
            boolean r1 = r7.moveToNext()     // Catch:{ all -> 0x006f }
            r2 = 0
            if (r1 == 0) goto L_0x006b
            int r1 = r7.getColumnCount()     // Catch:{ all -> 0x006f }
            java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ all -> 0x006f }
            int r3 = r7.getColumnCount()     // Catch:{ all -> 0x006f }
            r4 = 0
        L_0x0024:
            if (r4 >= r3) goto L_0x0067
            int r5 = r7.getType(r4)     // Catch:{ all -> 0x006f }
            if (r5 == 0) goto L_0x0062
            r6 = 1
            if (r5 == r6) goto L_0x0057
            r6 = 2
            if (r5 == r6) goto L_0x004c
            r6 = 3
            if (r5 == r6) goto L_0x0045
            r6 = 4
            if (r5 != r6) goto L_0x003f
            byte[] r5 = r7.getBlob(r4)     // Catch:{ all -> 0x006f }
            r1[r4] = r5     // Catch:{ all -> 0x006f }
            goto L_0x0064
        L_0x003f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x006f }
            r0.<init>()     // Catch:{ all -> 0x006f }
            throw r0     // Catch:{ all -> 0x006f }
        L_0x0045:
            java.lang.String r5 = r7.getString(r4)     // Catch:{ all -> 0x006f }
            r1[r4] = r5     // Catch:{ all -> 0x006f }
            goto L_0x0064
        L_0x004c:
            double r5 = r7.getDouble(r4)     // Catch:{ all -> 0x006f }
            java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch:{ all -> 0x006f }
            r1[r4] = r5     // Catch:{ all -> 0x006f }
            goto L_0x0064
        L_0x0057:
            long r5 = r7.getLong(r4)     // Catch:{ all -> 0x006f }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x006f }
            r1[r4] = r5     // Catch:{ all -> 0x006f }
            goto L_0x0064
        L_0x0062:
            r1[r4] = r2     // Catch:{ all -> 0x006f }
        L_0x0064:
            int r4 = r4 + 1
            goto L_0x0024
        L_0x0067:
            r0.addRow(r1)     // Catch:{ all -> 0x006f }
            goto L_0x0012
        L_0x006b:
            kotlin.io.b.a(r7, r2)
            return r0
        L_0x006f:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0071 }
        L_0x0071:
            r1 = move-exception
            kotlin.io.b.a(r7, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.a.a(android.database.Cursor):android.database.Cursor");
    }

    private static final int b(Cursor cursor, String str) {
        if (Build.VERSION.SDK_INT > 25) {
            return -1;
        }
        if (str.length() == 0) {
            return -1;
        }
        String[] columnNames = cursor.getColumnNames();
        f0.o(columnNames, "columnNames");
        return c(columnNames, str);
    }

    @VisibleForTesting(otherwise = 2)
    public static final int c(@NotNull String[] strArr, @NotNull String str) {
        f0.p(strArr, "columnNames");
        f0.p(str, "name");
        String str2 = '.' + str;
        String str3 = '.' + str + '`';
        int length = strArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            String str4 = strArr[i10];
            int i12 = i11 + 1;
            if (str4.length() >= str.length() + 2) {
                if (u.J1(str4, str2, false, 2, (Object) null)) {
                    return i11;
                }
                if (str4.charAt(0) == '`' && u.J1(str4, str3, false, 2, (Object) null)) {
                    return i11;
                }
            }
            i10++;
            i11 = i12;
        }
        return -1;
    }

    public static final int d(@NotNull Cursor cursor, @NotNull String str) {
        f0.p(cursor, "c");
        f0.p(str, "name");
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        int columnIndex2 = cursor.getColumnIndex('`' + str + '`');
        return columnIndex2 >= 0 ? columnIndex2 : b(cursor, str);
    }

    public static final int e(@NotNull Cursor cursor, @NotNull String str) {
        String str2;
        f0.p(cursor, "c");
        f0.p(str, "name");
        int d10 = d(cursor, str);
        if (d10 >= 0) {
            return d10;
        }
        try {
            String[] columnNames = cursor.getColumnNames();
            f0.o(columnNames, "c.columnNames");
            str2 = ArraysKt___ArraysKt.Mh(columnNames, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 63, (Object) null);
        } catch (Exception e10) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e10);
            str2 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0026, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x001c, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x001d, code lost:
        kotlin.jvm.internal.c0.d(1);
        kotlin.io.b.a(r2, r3);
        kotlin.jvm.internal.c0.c(1);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final <R> R f(@org.jetbrains.annotations.NotNull android.database.Cursor r2, @org.jetbrains.annotations.NotNull gm.l<? super android.database.Cursor, ? extends R> r3) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r2, r0)
            java.lang.String r0 = "block"
            kotlin.jvm.internal.f0.p(r3, r0)
            r0 = 1
            java.lang.Object r3 = r3.invoke(r2)     // Catch:{ all -> 0x001a }
            kotlin.jvm.internal.c0.d(r0)
            r1 = 0
            kotlin.io.b.a(r2, r1)
            kotlin.jvm.internal.c0.c(r0)
            return r3
        L_0x001a:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x001c }
        L_0x001c:
            r1 = move-exception
            kotlin.jvm.internal.c0.d(r0)
            kotlin.io.b.a(r2, r3)
            kotlin.jvm.internal.c0.c(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.a.f(android.database.Cursor, gm.l):java.lang.Object");
    }

    @NotNull
    public static final Cursor g(@NotNull Cursor cursor, @NotNull String[] strArr, @NotNull int[] iArr) {
        f0.p(cursor, "cursor");
        f0.p(strArr, "columnNames");
        f0.p(iArr, "mapping");
        if (strArr.length == iArr.length) {
            return new C0134a(cursor, strArr, iArr);
        }
        throw new IllegalStateException("Expected columnNames.length == mapping.length".toString());
    }
}
