package androidx.sqlite.db.framework;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelper;

public final /* synthetic */ class d implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SupportSQLiteOpenHelper.a f14303a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FrameworkSQLiteOpenHelper.b f14304b;

    public /* synthetic */ d(SupportSQLiteOpenHelper.a aVar, FrameworkSQLiteOpenHelper.b bVar) {
        this.f14303a = aVar;
        this.f14304b = bVar;
    }

    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        FrameworkSQLiteOpenHelper.OpenHelper.c(this.f14303a, this.f14304b, sQLiteDatabase);
    }
}
