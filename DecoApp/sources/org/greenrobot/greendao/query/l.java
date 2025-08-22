package org.greenrobot.greendao.query;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import org.greenrobot.greendao.DaoException;
import org.greenrobot.greendao.a;
import org.greenrobot.greendao.h;
import org.greenrobot.greendao.query.m;

class l<T> {

    /* renamed from: a  reason: collision with root package name */
    private final a<T, ?> f102775a;

    /* renamed from: b  reason: collision with root package name */
    private final List<m> f102776b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private final String f102777c;

    l(a<T, ?> aVar, String str) {
        this.f102775a = aVar;
        this.f102777c = str;
    }

    /* access modifiers changed from: package-private */
    public void a(m mVar, m... mVarArr) {
        d(mVar);
        this.f102776b.add(mVar);
        for (m mVar2 : mVarArr) {
            d(mVar2);
            this.f102776b.add(mVar2);
        }
    }

    /* access modifiers changed from: package-private */
    public void b(StringBuilder sb2, List<Object> list, m mVar) {
        d(mVar);
        mVar.b(sb2, this.f102777c);
        mVar.a(list);
    }

    /* access modifiers changed from: package-private */
    public void c(StringBuilder sb2, String str, List<Object> list) {
        ListIterator<m> listIterator = this.f102776b.listIterator();
        while (listIterator.hasNext()) {
            if (listIterator.hasPrevious()) {
                sb2.append(" AND ");
            }
            m next = listIterator.next();
            next.b(sb2, str);
            next.a(list);
        }
    }

    /* access modifiers changed from: package-private */
    public void d(m mVar) {
        if (mVar instanceof m.b) {
            e(((m.b) mVar).f102781d);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(h hVar) {
        a<T, ?> aVar = this.f102775a;
        if (aVar != null) {
            h[] properties = aVar.getProperties();
            int length = properties.length;
            boolean z10 = false;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                } else if (hVar == properties[i10]) {
                    z10 = true;
                    break;
                } else {
                    i10++;
                }
            }
            if (!z10) {
                throw new DaoException("Property '" + hVar.f102690c + "' is not part of " + this.f102775a);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public m f(String str, m mVar, m mVar2, m... mVarArr) {
        StringBuilder sb2 = new StringBuilder("(");
        ArrayList arrayList = new ArrayList();
        b(sb2, arrayList, mVar);
        sb2.append(str);
        b(sb2, arrayList, mVar2);
        for (m b10 : mVarArr) {
            sb2.append(str);
            b(sb2, arrayList, b10);
        }
        sb2.append(')');
        return new m.c(sb2.toString(), arrayList.toArray());
    }

    /* access modifiers changed from: package-private */
    public boolean g() {
        return this.f102776b.isEmpty();
    }
}
