package org.bouncycastle.asn1.eac;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Enumeration;
import java.util.Hashtable;

public class j {

    /* renamed from: a  reason: collision with root package name */
    int f96246a;

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        String f96247a;

        /* renamed from: b  reason: collision with root package name */
        boolean f96248b = true;

        /* renamed from: c  reason: collision with root package name */
        StringBuffer f96249c = new StringBuffer();

        public a(String str) {
            this.f96247a = str;
        }

        public void a(String str) {
            if (this.f96248b) {
                this.f96248b = false;
            } else {
                this.f96249c.append(this.f96247a);
            }
            this.f96249c.append(str);
        }

        public String toString() {
            return this.f96249c.toString();
        }
    }

    public j() {
        this.f96246a = 0;
    }

    public j(int i10) {
        this.f96246a = i10;
    }

    /* access modifiers changed from: package-private */
    public String a(Hashtable hashtable) {
        a aVar = new a(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        Enumeration keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            Integer num = (Integer) keys.nextElement();
            if (c(num.intValue())) {
                aVar.a((String) hashtable.get(num));
            }
        }
        return aVar.toString();
    }

    public int b() {
        return this.f96246a;
    }

    public boolean c(int i10) {
        return (i10 & this.f96246a) != 0;
    }

    public void d(int i10) {
        this.f96246a = i10 | this.f96246a;
    }
}
