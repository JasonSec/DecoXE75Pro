package org.bouncycastle.oer.its;

import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.j2;

class i2 {

    static class a implements PrivilegedAction<List<T>> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f0 f100697a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f100698b;

        a(f0 f0Var, Class cls) {
            this.f100697a = f0Var;
            this.f100698b = cls;
        }

        /* renamed from: a */
        public List<T> run() {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator<h> it2 = this.f100697a.iterator();
                while (it2.hasNext()) {
                    Method method = this.f100698b.getMethod("getInstance", new Class[]{Object.class});
                    arrayList.add(this.f100698b.cast(method.invoke((Object) null, new Object[]{it2.next()})));
                }
                return arrayList;
            } catch (Exception e10) {
                throw new IllegalStateException("could not invoke getInstance on type " + e10.getMessage(), e10);
            }
        }
    }

    i2() {
    }

    static <T> List<T> a(Class<T> cls, f0 f0Var) {
        return (List) AccessController.doPrivileged(new a(f0Var, cls));
    }

    static byte[] b(byte[] bArr) {
        if (bArr.length >= 1 && bArr.length <= 32) {
            return org.bouncycastle.util.a.p(bArr);
        }
        throw new IllegalArgumentException("octet string out of range");
    }

    static byte[] c(byte[] bArr, int i10) {
        if (bArr.length == i10) {
            return bArr;
        }
        throw new IllegalArgumentException("octet string out of range");
    }

    static f0 d(List list) {
        return new j2((h[]) list.toArray(new h[0]));
    }

    static f0 e(h... hVarArr) {
        return new j2(hVarArr);
    }
}
