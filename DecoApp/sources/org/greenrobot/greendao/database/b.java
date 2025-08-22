package org.greenrobot.greendao.database;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import org.greenrobot.greendao.DaoException;

public abstract class b extends SQLiteOpenHelper {
    private final Context context;
    private a encryptedHelper;
    private boolean loadSQLCipherNativeLibs;
    private final String name;
    private final int version;

    interface a {
        a getEncryptedReadableDb(String str);

        a getEncryptedReadableDb(char[] cArr);

        a getEncryptedWritableDb(String str);

        a getEncryptedWritableDb(char[] cArr);
    }

    public b(Context context2, String str, int i10) {
        this(context2, str, (SQLiteDatabase.CursorFactory) null, i10);
    }

    public b(Context context2, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10) {
        super(context2, str, cursorFactory, i10);
        this.loadSQLCipherNativeLibs = true;
        this.context = context2;
        this.name = str;
        this.version = i10;
    }

    @SuppressLint({"NewApi"})
    public b(Context context2, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, DatabaseErrorHandler databaseErrorHandler) {
        super(context2, str, cursorFactory, i10, databaseErrorHandler);
        this.loadSQLCipherNativeLibs = true;
        this.context = context2;
        this.name = str;
        this.version = i10;
    }

    private a checkEncryptedHelper() {
        if (this.encryptedHelper == null) {
            try {
                Class.forName("net.sqlcipher.database.SQLiteOpenHelper");
                try {
                    this.encryptedHelper = (a) Class.forName("org.greenrobot.greendao.database.SqlCipherEncryptedHelper").getConstructor(new Class[]{b.class, Context.class, String.class, Integer.TYPE, Boolean.TYPE}).newInstance(new Object[]{this, this.context, this.name, Integer.valueOf(this.version), Boolean.valueOf(this.loadSQLCipherNativeLibs)});
                } catch (Exception e10) {
                    throw new DaoException((Throwable) e10);
                }
            } catch (ClassNotFoundException unused) {
                throw new DaoException("Using an encrypted database requires SQLCipher, make sure to add it to dependencies: https://greenrobot.org/greendao/documentation/database-encryption/");
            }
        }
        return this.encryptedHelper;
    }

    public a getEncryptedReadableDb(String str) {
        return checkEncryptedHelper().getEncryptedReadableDb(str);
    }

    public a getEncryptedReadableDb(char[] cArr) {
        return checkEncryptedHelper().getEncryptedReadableDb(cArr);
    }

    public a getEncryptedWritableDb(String str) {
        return checkEncryptedHelper().getEncryptedWritableDb(str);
    }

    public a getEncryptedWritableDb(char[] cArr) {
        return checkEncryptedHelper().getEncryptedWritableDb(cArr);
    }

    public a getReadableDb() {
        return wrap(getReadableDatabase());
    }

    public a getWritableDb() {
        return wrap(getWritableDatabase());
    }

    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onCreate(wrap(sQLiteDatabase));
    }

    public void onCreate(a aVar) {
    }

    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        onOpen(wrap(sQLiteDatabase));
    }

    public void onOpen(a aVar) {
    }

    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        onUpgrade(wrap(sQLiteDatabase), i10, i11);
    }

    public void onUpgrade(a aVar, int i10, int i11) {
    }

    public void setLoadSQLCipherNativeLibs(boolean z10) {
        this.loadSQLCipherNativeLibs = z10;
    }

    /* access modifiers changed from: protected */
    public a wrap(SQLiteDatabase sQLiteDatabase) {
        return new f(sQLiteDatabase);
    }
}
