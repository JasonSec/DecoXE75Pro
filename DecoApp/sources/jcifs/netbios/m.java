package jcifs.netbios;

import java.net.InetAddress;
import java.net.UnknownHostException;
import tl.b;
import tl.d;

public class m implements b {

    /* renamed from: a  reason: collision with root package name */
    Object f91704a;

    /* renamed from: b  reason: collision with root package name */
    String f91705b;

    public m(Object obj) {
        if (obj != null) {
            this.f91704a = obj;
            return;
        }
        throw new IllegalArgumentException();
    }

    public static boolean o(String str) {
        if (Character.isDigit(str.charAt(0))) {
            int length = str.length();
            char[] charArray = str.toCharArray();
            int i10 = 0;
            int i11 = 0;
            while (i10 < length) {
                int i12 = i10 + 1;
                if (!Character.isDigit(charArray[i10])) {
                    break;
                } else if (i12 == length && i11 == 3) {
                    return true;
                } else {
                    if (i12 >= length || charArray[i12] != '.') {
                        i10 = i12;
                    } else {
                        i11++;
                        i10 = i12 + 1;
                    }
                }
            }
        }
        return false;
    }

    public InetAddress e() throws UnknownHostException {
        Object obj = this.f91704a;
        if (obj instanceof b) {
            return ((b) obj).e();
        }
        if (obj instanceof InetAddress) {
            return (InetAddress) obj;
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof m) && this.f91704a.equals(((m) obj).f91704a);
    }

    public String g() {
        Object obj = this.f91704a;
        return obj instanceof g ? ((g) obj).g() : ((InetAddress) obj).getHostAddress();
    }

    public int hashCode() {
        return this.f91704a.hashCode();
    }

    public String i() {
        Object obj = this.f91704a;
        return obj instanceof g ? ((g) obj).i() : ((InetAddress) obj).getHostName();
    }

    public String k() {
        String str;
        Object obj = this.f91704a;
        if (obj instanceof g) {
            return ((g) obj).k();
        }
        String hostName = ((InetAddress) obj).getHostName();
        this.f91705b = hostName;
        if (!o(hostName)) {
            int indexOf = this.f91705b.indexOf(46);
            if (indexOf > 1 && indexOf < 15) {
                str = this.f91705b.substring(0, indexOf);
            } else if (this.f91705b.length() <= 15) {
                str = this.f91705b;
            }
            this.f91705b = str.toUpperCase();
            return this.f91705b;
        }
        this.f91705b = g.f91674n;
        return this.f91705b;
    }

    public String l(d dVar) {
        Object obj = this.f91704a;
        if (obj instanceof g) {
            return ((g) obj).l(dVar);
        }
        if (this.f91705b == g.f91674n) {
            return null;
        }
        this.f91705b = g.f91674n;
        return g.f91674n;
    }

    public Object n() {
        return this.f91704a;
    }

    public String toString() {
        return this.f91704a.toString();
    }

    public <T extends b> T unwrap(Class<T> cls) {
        Object obj = this.f91704a;
        if (obj instanceof b) {
            return ((b) obj).unwrap(cls);
        }
        if (getClass().isAssignableFrom(cls)) {
            return this;
        }
        return null;
    }
}
