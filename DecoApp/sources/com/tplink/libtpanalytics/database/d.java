package com.tplink.libtpanalytics.database;

import android.app.Application;
import androidx.room.q0;
import com.tplink.libtpanalytics.database.dao.a;
import com.tplink.libtpanalytics.database.dao.c;
import com.tplink.libtpanalytics.database.dao.e;
import com.tplink.libtpanalytics.utils.k;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.List;
import xc.b;

public class d implements b {

    /* renamed from: f  reason: collision with root package name */
    private static final String f55209f = "events.db";

    /* renamed from: a  reason: collision with root package name */
    private c f55210a;

    /* renamed from: b  reason: collision with root package name */
    private e f55211b;

    /* renamed from: c  reason: collision with root package name */
    private a f55212c;

    /* renamed from: d  reason: collision with root package name */
    private volatile boolean f55213d = false;

    /* renamed from: e  reason: collision with root package name */
    private AppDatabase f55214e;

    private void s() {
        if (!this.f55213d) {
            throw new DBException("please call init(...) first");
        }
    }

    private List<vc.b> t() {
        try {
            return this.f55210a.h();
        } catch (OutOfMemoryError e10) {
            k.b("----OutOfMemoryError----");
            o();
            e10.printStackTrace();
            return new ArrayList();
        } catch (Exception e11) {
            k.b("----getEventsAllByDes Failed----");
            o();
            e11.printStackTrace();
            return new ArrayList();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer u(Integer num) throws Exception {
        try {
            this.f55211b.a();
            this.f55214e.e();
            this.f55214e.s().getWritableDatabase().execSQL("insert into TEMP_EVENT SELECT EVENT_ID, LEN FROM EVENT Order by TIME Desc , EVENT_ID Desc");
            this.f55214e.O();
            this.f55214e.k();
            return Integer.valueOf(this.f55211b.count());
        } catch (Exception e10) {
            k.b("----copyEventsToTempTable Failed----");
            i();
            e10.printStackTrace();
            return -1;
        } catch (Throwable th2) {
            this.f55214e.k();
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Integer v(String str, Integer num) throws Exception {
        try {
            this.f55211b.a();
            this.f55214e.e();
            this.f55214e.s().getWritableDatabase().execSQL("insert into TEMP_EVENT SELECT EVENT_ID, LEN FROM EVENT WHERE ACCOUNT_ID = ? Order by TIME Desc , EVENT_ID Desc", new Object[]{str});
            this.f55214e.O();
            this.f55214e.k();
            return Integer.valueOf(this.f55211b.count());
        } catch (Exception e10) {
            k.b("----copyEventsToTempTable Failed----");
            i();
            e10.printStackTrace();
            return -1;
        } catch (Throwable th2) {
            this.f55214e.k();
            throw th2;
        }
    }

    public void a(vc.a aVar) {
        s();
        try {
            this.f55212c.d(aVar);
        } catch (Exception e10) {
            k.b("----addEncryptVersionOption Failed----");
            e10.printStackTrace();
        }
    }

    public List<vc.b> b(int i10) {
        s();
        try {
            return this.f55210a.i(this.f55211b.b(i10));
        } catch (Exception e10) {
            k.b("----getLimitEvent Failed----");
            e10.printStackTrace();
            return new ArrayList();
        }
    }

    public void c(Application application) {
        if (!this.f55213d) {
            this.f55213d = true;
            AppDatabase f10 = q0.a(application, AppDatabase.class, f55209f).n().c(a.f55202a, a.f55204c, a.f55203b, a.f55205d).f();
            this.f55214e = f10;
            this.f55210a = f10.R();
            this.f55211b = this.f55214e.S();
            this.f55212c = this.f55214e.Q();
        }
    }

    public List<String> d() {
        s();
        try {
            return this.f55210a.d();
        } catch (Exception e10) {
            k.b("----getDistinctAccount Failed----");
            e10.printStackTrace();
            return new ArrayList();
        }
    }

    public List<vc.c> e() {
        s();
        try {
            return this.f55211b.c();
        } catch (Exception e10) {
            k.b("----getTempAll Failed----");
            e10.printStackTrace();
            return new ArrayList();
        }
    }

    public z<Integer> f(String str) {
        s();
        return z.just(1).map(new c(this, str));
    }

    public void g(vc.b bVar) {
        s();
        try {
            this.f55210a.e(bVar);
        } catch (Exception e10) {
            k.b("----deleteEvent Failed----");
            o();
            e10.printStackTrace();
        }
    }

    public void h(vc.b bVar) {
        s();
        try {
            this.f55210a.j(bVar);
        } catch (Exception e10) {
            k.b("----addEvent Failed----");
            o();
            e10.printStackTrace();
        }
    }

    public void i() {
        s();
        try {
            this.f55211b.a();
        } catch (Exception e10) {
            k.b("----deleteTempAll Failed----");
            e10.printStackTrace();
        }
    }

    public void j(List<vc.b> list) {
        s();
        try {
            this.f55210a.g(list);
        } catch (Exception e10) {
            k.b("----deleteEventsWithTempTableAndRange Failed----");
            e10.printStackTrace();
            o();
            i();
        }
    }

    public List<vc.a> k() {
        s();
        try {
            return this.f55212c.c();
        } catch (Exception e10) {
            k.b("----getEncryptVersionOptionAll Failed----");
            e10.printStackTrace();
            return new ArrayList();
        }
    }

    public List<vc.b> l() {
        s();
        try {
            return this.f55210a.b(0);
        } catch (Exception e10) {
            k.b("----getLimitEvent Failed----");
            e10.printStackTrace();
            return new ArrayList();
        }
    }

    public void m() {
        s();
        try {
            this.f55212c.a();
        } catch (Exception e10) {
            k.b("----deleteEncryptVersionOptionAll Failed----");
            e10.printStackTrace();
        }
    }

    public long n() {
        s();
        try {
            return (long) this.f55210a.count();
        } catch (Exception e10) {
            k.b("----getEventsCount Failed----");
            o();
            e10.printStackTrace();
            return 0;
        }
    }

    public void o() {
        s();
        try {
            this.f55210a.a();
        } catch (Exception e10) {
            k.b("----deleteEventsAll Failed----");
            e10.printStackTrace();
        }
    }

    public z<Integer> p() {
        s();
        return z.just(1).map(new b(this));
    }
}
