package org.greenrobot.greendao.test;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.SQLException;
import androidx.exifinterface.media.ExifInterface;
import androidx.room.r0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import junit.framework.TestCase;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.h;

public abstract class d<D extends a<T, K>, T, K> extends b<D, T, K> {

    /* renamed from: k  reason: collision with root package name */
    protected Set<K> f102847k = new HashSet();

    /* renamed from: l  reason: collision with root package name */
    private h f102848l;

    public d(Class<D> cls) {
        super(cls);
    }

    public void A() {
        this.f102843g.deleteAll();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 15; i10++) {
            arrayList.add(k(n()));
        }
        this.f102843g.insertInTx(arrayList);
        TestCase.assertEquals(arrayList.size(), this.f102843g.loadAll().size());
    }

    public void B() {
        p(0);
    }

    public void C() {
        p(10);
    }

    public void D() {
        this.f102843g.insert(l());
        Object n10 = n();
        this.f102843g.insert(k(n10));
        this.f102843g.insert(l());
        List queryRaw = this.f102843g.queryRaw("WHERE " + this.f102843g.getPkColumns()[0] + "=?", n10.toString());
        TestCase.assertEquals(1, queryRaw.size());
        TestCase.assertEquals(n10, (Object) this.f102844h.b(queryRaw.get(0)));
    }

    public void E() {
        Object n10 = n();
        this.f102843g.insert(k(n10));
        Cursor o10 = o(5, r0.f14066f, n10);
        try {
            TestCase.assertEquals(n10, (Object) this.f102844h.b(this.f102844h.e(o10, 5)));
        } finally {
            o10.close();
        }
    }

    public void F() {
        TestCase.assertTrue(this.f102843g.insert(l()) != this.f102843g.insert(l()));
    }

    public void G() {
        if (j()) {
            this.f102843g.deleteAll();
            Object k10 = k((Object) null);
            if (k10 != null) {
                this.f102843g.save(k10);
                this.f102843g.save(k10);
                TestCase.assertEquals(1, this.f102843g.count());
            }
        }
    }

    public void H() {
        if (j()) {
            this.f102843g.deleteAll();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < 20; i10++) {
                Object k10 = k((Object) null);
                if (i10 % 2 == 0) {
                    arrayList.add(k10);
                }
                arrayList2.add(k10);
            }
            this.f102843g.saveInTx(arrayList);
            this.f102843g.saveInTx(arrayList2);
            TestCase.assertEquals((long) arrayList2.size(), this.f102843g.count());
        }
    }

    public void I() {
        this.f102843g.deleteAll();
        Object l10 = l();
        this.f102843g.insert(l10);
        this.f102843g.update(l10);
        TestCase.assertEquals(1, this.f102843g.count());
    }

    /* access modifiers changed from: protected */
    public boolean j() {
        if (k((Object) null) != null) {
            return true;
        }
        org.greenrobot.greendao.d.a("Test is not available for entities with non-null keys");
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract T k(K k10);

    /* access modifiers changed from: protected */
    public T l() {
        return k(n());
    }

    /* access modifiers changed from: protected */
    public abstract K m();

    /* access modifiers changed from: protected */
    public K n() {
        for (int i10 = 0; i10 < 100000; i10++) {
            K m10 = m();
            if (this.f102847k.add(m10)) {
                return m10;
            }
        }
        throw new IllegalStateException("Could not find a new PK");
    }

    /* access modifiers changed from: protected */
    public Cursor o(int i10, String str, K k10) {
        StringBuilder sb2 = new StringBuilder("SELECT ");
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            sb2.append(str);
            sb2.append(AppInfo.f17638o);
        }
        org.greenrobot.greendao.internal.d.c(sb2, ExifInterface.GPS_DIRECTION_TRUE, this.f102843g.getAllColumns()).append(" FROM ");
        sb2.append('\"');
        sb2.append(this.f102843g.getTablename());
        sb2.append('\"');
        sb2.append(" T");
        if (k10 != null) {
            sb2.append(" WHERE ");
            TestCase.assertEquals(1, this.f102843g.getPkColumns().length);
            sb2.append(this.f102843g.getPkColumns()[0]);
            sb2.append("=");
            DatabaseUtils.appendValueToSql(sb2, k10);
        }
        Cursor b10 = this.f102852c.b(sb2.toString(), (String[]) null);
        TestCase.assertTrue(b10.moveToFirst());
        while (i11 < i10) {
            try {
                TestCase.assertEquals(str, b10.getString(i11));
                i11++;
            } catch (RuntimeException e10) {
                b10.close();
                throw e10;
            }
        }
        if (k10 != null) {
            TestCase.assertEquals(1, b10.getCount());
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public void p(int i10) {
        Object n10 = n();
        this.f102843g.insert(k(n10));
        Cursor o10 = o(i10, r0.f14066f, n10);
        try {
            TestCase.assertEquals(n10, (Object) this.f102844h.f(o10, i10));
        } finally {
            o10.close();
        }
    }

    public void q() {
        this.f102843g.deleteAll();
        TestCase.assertEquals(0, this.f102843g.count());
        this.f102843g.insert(l());
        TestCase.assertEquals(1, this.f102843g.count());
        this.f102843g.insert(l());
        TestCase.assertEquals(2, this.f102843g.count());
    }

    public void r() {
        Object n10 = n();
        this.f102843g.deleteByKey(n10);
        this.f102843g.insert(k(n10));
        TestCase.assertNotNull(this.f102843g.load(n10));
        this.f102843g.deleteByKey(n10);
        TestCase.assertNull(this.f102843g.load(n10));
    }

    public void s() {
        ArrayList<Object> arrayList = new ArrayList<>();
        for (int i10 = 0; i10 < 10; i10++) {
            arrayList.add(l());
        }
        this.f102843g.insertInTx(arrayList);
        this.f102843g.deleteAll();
        TestCase.assertEquals(0, this.f102843g.count());
        for (Object b10 : arrayList) {
            K b11 = this.f102844h.b(b10);
            TestCase.assertNotNull(b11);
            TestCase.assertNull(this.f102843g.load(b11));
        }
    }

    /* access modifiers changed from: protected */
    public void setUp() throws Exception {
        super.setUp();
        for (h hVar : this.f102844h.c()) {
            if (hVar.f102691d) {
                if (this.f102848l == null) {
                    this.f102848l = hVar;
                } else {
                    throw new RuntimeException("Test does not work with multiple PK columns");
                }
            }
        }
        if (this.f102848l == null) {
            throw new RuntimeException("Test does not work without a PK column");
        }
    }

    public void t() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 10; i10++) {
            arrayList.add(l());
        }
        this.f102843g.insertInTx(arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(this.f102844h.b(arrayList.get(0)));
        arrayList2.add(this.f102844h.b(arrayList.get(3)));
        arrayList2.add(this.f102844h.b(arrayList.get(4)));
        arrayList2.add(this.f102844h.b(arrayList.get(8)));
        this.f102843g.deleteByKeyInTx(arrayList2);
        TestCase.assertEquals((long) (arrayList.size() - arrayList2.size()), this.f102843g.count());
        for (Object next : arrayList2) {
            TestCase.assertNotNull(next);
            TestCase.assertNull(this.f102843g.load(next));
        }
    }

    public void u() {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 10; i10++) {
            arrayList.add(l());
        }
        this.f102843g.insertInTx(arrayList);
        ArrayList<Object> arrayList2 = new ArrayList<>();
        arrayList2.add(arrayList.get(0));
        arrayList2.add(arrayList.get(3));
        arrayList2.add(arrayList.get(4));
        arrayList2.add(arrayList.get(8));
        this.f102843g.deleteInTx(arrayList2);
        TestCase.assertEquals((long) (arrayList.size() - arrayList2.size()), this.f102843g.count());
        for (Object b10 : arrayList2) {
            K b11 = this.f102844h.b(b10);
            TestCase.assertNotNull(b11);
            TestCase.assertNull(this.f102843g.load(b11));
        }
    }

    public void v() {
        Object n10 = n();
        Object k10 = k(n10);
        this.f102843g.insert(k10);
        TestCase.assertEquals(n10, (Object) this.f102844h.b(k10));
        Object load = this.f102843g.load(n10);
        TestCase.assertNotNull(load);
        TestCase.assertEquals((Object) this.f102844h.b(k10), (Object) this.f102844h.b(load));
    }

    public void w() {
        this.f102843g.deleteAll();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 20; i10++) {
            arrayList.add(l());
        }
        this.f102843g.insertInTx(arrayList);
        TestCase.assertEquals((long) arrayList.size(), this.f102843g.count());
    }

    public void x() {
        this.f102843g.deleteAll();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < 20; i10++) {
            Object l10 = l();
            if (i10 % 2 == 0) {
                arrayList.add(l10);
            }
            arrayList2.add(l10);
        }
        this.f102843g.insertOrReplaceInTx(arrayList);
        this.f102843g.insertOrReplaceInTx(arrayList2);
        TestCase.assertEquals((long) arrayList2.size(), this.f102843g.count());
    }

    public void y() {
        Object l10 = l();
        long insert = this.f102843g.insert(l10);
        long insertOrReplace = this.f102843g.insertOrReplace(l10);
        if (this.f102843g.getPkProperty().f102689b == Long.class) {
            TestCase.assertEquals(insert, insertOrReplace);
        }
    }

    public void z() {
        Object k10 = k(n());
        this.f102843g.insert(k10);
        try {
            this.f102843g.insert(k10);
            TestCase.fail("Inserting twice should not work");
        } catch (SQLException unused) {
        }
    }
}
