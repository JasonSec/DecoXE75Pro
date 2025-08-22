package org.greenrobot.greendao.test;

import android.app.Application;
import android.app.Instrumentation;
import android.database.sqlite.SQLiteDatabase;
import android.test.AndroidTestCase;
import java.util.Random;
import junit.framework.TestCase;
import org.greenrobot.greendao.d;
import org.greenrobot.greendao.database.a;
import org.greenrobot.greendao.e;

public abstract class f extends AndroidTestCase {

    /* renamed from: e  reason: collision with root package name */
    public static final String f102849e = "greendao-unittest-db.temp";

    /* renamed from: a  reason: collision with root package name */
    protected final Random f102850a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f102851b;

    /* renamed from: c  reason: collision with root package name */
    protected a f102852c;

    /* renamed from: d  reason: collision with root package name */
    private Application f102853d;

    public f() {
        this(true);
    }

    public f(boolean z10) {
        this.f102851b = z10;
        this.f102850a = new Random();
    }

    public <T extends Application> T a(Class<T> cls) {
        TestCase.assertNull("Application already created", this.f102853d);
        try {
            T newApplication = Instrumentation.newApplication(cls, getContext());
            newApplication.onCreate();
            this.f102853d = newApplication;
            return newApplication;
        } catch (Exception e10) {
            throw new RuntimeException("Could not create application " + cls, e10);
        }
    }

    /* access modifiers changed from: protected */
    public a b() {
        SQLiteDatabase sQLiteDatabase;
        if (this.f102851b) {
            sQLiteDatabase = SQLiteDatabase.create((SQLiteDatabase.CursorFactory) null);
        } else {
            getContext().deleteDatabase(f102849e);
            sQLiteDatabase = getContext().openOrCreateDatabase(f102849e, 0, (SQLiteDatabase.CursorFactory) null);
        }
        return new org.greenrobot.greendao.database.f(sQLiteDatabase);
    }

    public <T extends Application> T c() {
        TestCase.assertNotNull("Application not yet created", this.f102853d);
        return this.f102853d;
    }

    /* access modifiers changed from: protected */
    public void d(String str) {
        a aVar = this.f102852c;
        if (aVar instanceof org.greenrobot.greendao.database.f) {
            e.f(((org.greenrobot.greendao.database.f) aVar).c(), str);
            return;
        }
        d.l("Table dump unsupported for " + this.f102852c);
    }

    public void e() {
        TestCase.assertNotNull("Application not yet created", this.f102853d);
        this.f102853d.onTerminate();
        this.f102853d = null;
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
        f.super.setUp();
        this.f102852c = b();
    }

    /* access modifiers changed from: protected */
    public void tearDown() throws Exception {
        if (this.f102853d != null) {
            e();
        }
        this.f102852c.close();
        if (!this.f102851b) {
            getContext().deleteDatabase(f102849e);
        }
        f.super.tearDown();
    }
}
