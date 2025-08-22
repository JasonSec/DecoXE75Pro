package org.greenrobot.greendao;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.greenrobot.greendao.database.a;

public class e {
    public static int a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        int i10 = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                return i10;
            }
            outputStream.write(bArr, 0, read);
            i10 += read;
        }
    }

    public static int b(Context context, a aVar, String str) throws IOException {
        return c(context, aVar, str, true);
    }

    public static int c(Context context, a aVar, String str, boolean z10) throws IOException {
        String[] split = new String(h(context, str), "UTF-8").split(";(\\s)*[\n\r]");
        int e10 = z10 ? e(aVar, split) : d(aVar, split);
        d.f("Executed " + e10 + " statements from SQL script '" + str + "'");
        return e10;
    }

    public static int d(a aVar, String[] strArr) {
        int i10 = 0;
        for (String trim : strArr) {
            String trim2 = trim.trim();
            if (trim2.length() > 0) {
                aVar.execSQL(trim2);
                i10++;
            }
        }
        return i10;
    }

    public static int e(a aVar, String[] strArr) {
        aVar.beginTransaction();
        try {
            int d10 = d(aVar, strArr);
            aVar.setTransactionSuccessful();
            return d10;
        } finally {
            aVar.endTransaction();
        }
    }

    public static void f(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor query = sQLiteDatabase.query(str, (String[]) null, (String) null, (String[]) null, (String) null, (String) null, (String) null);
        try {
            d.a(DatabaseUtils.dumpCursorToString(query));
        } finally {
            query.close();
        }
    }

    public static byte[] g(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] h(Context context, String str) throws IOException {
        InputStream open = context.getResources().getAssets().open(str);
        try {
            return g(open);
        } finally {
            open.close();
        }
    }

    public static void i(a aVar) {
        aVar.execSQL("VACUUM");
    }
}
