package org.apache.commons.net.pop3;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.io.Reader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ListIterator;
import java.util.StringTokenizer;
import org.apache.commons.net.io.d;

public class b extends a {
    private static d k0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        if (!stringTokenizer.hasMoreElements()) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreElements()) {
                return null;
            }
            return new d(parseInt, Integer.parseInt(stringTokenizer.nextToken()));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    private static d l0(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str);
        if (!stringTokenizer.hasMoreElements()) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreElements()) {
                return null;
            }
            return new d(parseInt, stringTokenizer.nextToken());
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public boolean m0() throws IOException {
        if (f0(12) != 0) {
            return false;
        }
        a0();
        return true;
    }

    public boolean n0(int i10) throws IOException {
        return d0() == 1 && g0(6, Integer.toString(i10)) == 0;
    }

    public d o0(int i10) throws IOException {
        if (d0() == 1 && g0(4, Integer.toString(i10)) == 0) {
            return k0(this.f95193y.substring(3));
        }
        return null;
    }

    public d[] p0() throws IOException {
        if (d0() != 1 || f0(4) != 0) {
            return null;
        }
        a0();
        int size = this.f95194z.size() - 2;
        d[] dVarArr = new d[size];
        ListIterator<String> listIterator = this.f95194z.listIterator(1);
        for (int i10 = 0; i10 < size; i10++) {
            dVarArr[i10] = k0(listIterator.next());
        }
        return dVarArr;
    }

    public d q0(int i10) throws IOException {
        if (d0() == 1 && g0(11, Integer.toString(i10)) == 0) {
            return l0(this.f95193y.substring(3));
        }
        return null;
    }

    public d[] r0() throws IOException {
        if (d0() != 1 || f0(11) != 0) {
            return null;
        }
        a0();
        int size = this.f95194z.size() - 2;
        d[] dVarArr = new d[size];
        ListIterator<String> listIterator = this.f95194z.listIterator(1);
        for (int i10 = 0; i10 < size; i10++) {
            dVarArr[i10] = l0(listIterator.next());
        }
        return dVarArr;
    }

    public boolean s0(String str, String str2) throws IOException {
        if (d0() != 0 || g0(0, str) != 0 || g0(1, str2) != 0) {
            return false;
        }
        j0(1);
        return true;
    }

    public boolean t0(String str, String str2, String str3) throws IOException, NoSuchAlgorithmException {
        if (d0() != 0) {
            return false;
        }
        MessageDigest instance = MessageDigest.getInstance("MD5");
        byte[] digest = instance.digest((str2 + str3).getBytes(q()));
        StringBuilder sb2 = new StringBuilder(128);
        for (int i10 = 0; i10 < digest.length; i10++) {
            byte b10 = digest[i10] & 255;
            if (b10 <= 15) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(b10));
        }
        StringBuilder sb3 = new StringBuilder(256);
        sb3.append(str);
        sb3.append(' ');
        sb3.append(sb2.toString());
        if (g0(9, sb3.toString()) != 0) {
            return false;
        }
        j0(1);
        return true;
    }

    public boolean u0() throws IOException {
        if (d0() == 1) {
            j0(2);
        }
        f0(2);
        return this.f95192x == 0;
    }

    public boolean v0() throws IOException {
        return d0() == 1 && f0(7) == 0;
    }

    public boolean w0() throws IOException {
        return d0() == 1 && f0(8) == 0;
    }

    public Reader x0(int i10) throws IOException {
        if (d0() == 1 && g0(5, Integer.toString(i10)) == 0) {
            return new d(this.f95191w);
        }
        return null;
    }

    public Reader y0(int i10, int i11) throws IOException {
        if (i11 < 0 || d0() != 1) {
            return null;
        }
        if (g0(10, Integer.toString(i10) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + Integer.toString(i11)) != 0) {
            return null;
        }
        return new d(this.f95191w);
    }

    public d z0() throws IOException {
        if (d0() == 1 && f0(3) == 0) {
            return k0(this.f95193y.substring(3));
        }
        return null;
    }
}
