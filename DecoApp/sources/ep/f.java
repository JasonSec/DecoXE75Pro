package ep;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import kl.a;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.encoders.c;

public class f extends BufferedWriter {

    /* renamed from: c  reason: collision with root package name */
    private static final int f98747c = 64;

    /* renamed from: a  reason: collision with root package name */
    private final int f98748a;

    /* renamed from: b  reason: collision with root package name */
    private char[] f98749b = new char[64];

    public f(Writer writer) {
        super(writer);
        String e10 = Strings.e();
        this.f98748a = e10 != null ? e10.length() : 2;
    }

    private void c(byte[] bArr) throws IOException {
        char[] cArr;
        int i10;
        byte[] g10 = c.g(bArr);
        int i11 = 0;
        while (i11 < g10.length) {
            int i12 = 0;
            while (true) {
                cArr = this.f98749b;
                if (i12 == cArr.length || (i10 = i11 + i12) >= g10.length) {
                    write(cArr, 0, i12);
                    newLine();
                    i11 += this.f98749b.length;
                } else {
                    cArr[i12] = (char) g10[i10];
                    i12++;
                }
            }
            write(cArr, 0, i12);
            newLine();
            i11 += this.f98749b.length;
        }
    }

    private void g(String str) throws IOException {
        write("-----END " + str + "-----");
        newLine();
    }

    private void h(String str) throws IOException {
        write("-----BEGIN " + str + "-----");
        newLine();
    }

    public int a(b bVar) {
        int length = ((bVar.d().length() + 10 + this.f98748a) * 2) + 6 + 4;
        if (!bVar.c().isEmpty()) {
            for (a aVar : bVar.c()) {
                length += aVar.b().length() + 2 + aVar.c().length() + this.f98748a;
            }
            length += this.f98748a;
        }
        int length2 = ((bVar.b().length + 2) / 3) * 4;
        return length + length2 + ((((length2 + 64) - 1) / 64) * this.f98748a);
    }

    public void e(c cVar) throws IOException {
        b a10 = cVar.a();
        h(a10.d());
        if (!a10.c().isEmpty()) {
            for (a aVar : a10.c()) {
                write(aVar.b());
                write(a.f87086c);
                write(aVar.c());
                newLine();
            }
            newLine();
        }
        c(a10.b());
        g(a10.d());
    }
}
