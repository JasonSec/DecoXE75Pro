package vm;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Locale;
import org.apache.commons.codec.binary.o;
import org.apache.commons.codec.digest.c;
import org.apache.commons.codec.digest.f;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f98429a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f98430b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f98431c;

    private a(String[] strArr) {
        if (strArr == null) {
            throw new IllegalArgumentException("args");
        } else if (strArr.length != 0) {
            this.f98430b = strArr;
            this.f98429a = strArr[0];
            if (strArr.length <= 1) {
                this.f98431c = null;
                return;
            }
            String[] strArr2 = new String[(strArr.length - 1)];
            this.f98431c = strArr2;
            System.arraycopy(strArr, 1, strArr2, 0, strArr2.length);
        } else {
            throw new IllegalArgumentException(String.format("Usage: java %s [algorithm] [FILE|DIRECTORY|string] ...", new Object[]{a.class.getName()}));
        }
    }

    public static void a(String[] strArr) throws IOException {
        new a(strArr).d();
    }

    private void b(String str, byte[] bArr) {
        c(str, bArr, (String) null);
    }

    private void c(String str, byte[] bArr, String str2) {
        String str3;
        PrintStream printStream = System.out;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(o.v(bArr));
        if (str2 != null) {
            str3 = "  " + str2;
        } else {
            str3 = "";
        }
        sb2.append(str3);
        printStream.println(sb2.toString());
    }

    private void d() throws IOException {
        if (this.f98429a.equalsIgnoreCase("ALL") || this.f98429a.equals("*")) {
            h(f.a());
            return;
        }
        MessageDigest t10 = c.t(this.f98429a, (MessageDigest) null);
        if (t10 == null) {
            t10 = c.s(this.f98429a.toUpperCase(Locale.ROOT));
        }
        f("", t10);
    }

    private void e(String str, String str2) throws IOException {
        f(str, c.s(str2));
    }

    private void f(String str, MessageDigest messageDigest) throws IOException {
        String[] strArr = this.f98431c;
        if (strArr == null) {
            b(str, c.g(messageDigest, System.in));
            return;
        }
        for (String str2 : strArr) {
            File file = new File(str2);
            if (file.isFile()) {
                c(str, c.f(messageDigest, file), str2);
            } else if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    g(str, messageDigest, listFiles);
                }
            } else {
                b(str, c.k(messageDigest, str2.getBytes(Charset.defaultCharset())));
            }
        }
    }

    private void g(String str, MessageDigest messageDigest, File[] fileArr) throws IOException {
        for (File file : fileArr) {
            if (file.isFile()) {
                c(str, c.f(messageDigest, file), file.getName());
            }
        }
    }

    private void h(String[] strArr) throws IOException {
        for (String str : strArr) {
            if (c.I(str)) {
                e(str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, str);
            }
        }
    }

    public String toString() {
        return String.format(com.tplink.apps.feature.ecomode.advanced.widget.a.f31077a, new Object[]{super.toString(), Arrays.toString(this.f98430b)});
    }
}
