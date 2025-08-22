package org.jsoup.helper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.k;
import org.jsoup.nodes.o;
import org.jsoup.parser.e;
import um.c;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final Pattern f102902a = Pattern.compile("(?i)\\bcharset=\\s*(?:[\"'])?([^\\s,;\"']*)");

    /* renamed from: b  reason: collision with root package name */
    static final String f102903b = "UTF-8";

    /* renamed from: c  reason: collision with root package name */
    private static final int f102904c = 5120;

    /* renamed from: d  reason: collision with root package name */
    static final int f102905d = 32768;

    /* renamed from: e  reason: collision with root package name */
    private static final char[] f102906e = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: f  reason: collision with root package name */
    static final int f102907f = 32;

    /* renamed from: org.jsoup.helper.a$a  reason: collision with other inner class name */
    private static class C0702a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final String f102908a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public final boolean f102909b;

        public C0702a(String str, boolean z10) {
            this.f102908a = str;
            this.f102909b = z10;
        }
    }

    private a() {
    }

    static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[32768];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    private static C0702a b(ByteBuffer byteBuffer) {
        byteBuffer.mark();
        byte[] bArr = new byte[4];
        if (byteBuffer.remaining() >= 4) {
            byteBuffer.get(bArr);
            byteBuffer.rewind();
        }
        byte b10 = bArr[0];
        if ((b10 == 0 && bArr[1] == 0 && bArr[2] == -2 && bArr[3] == -1) || (b10 == -1 && bArr[1] == -2 && bArr[2] == 0 && bArr[3] == 0)) {
            return new C0702a("UTF-32", false);
        }
        if ((b10 == -2 && bArr[1] == -1) || (b10 == -1 && bArr[1] == -2)) {
            return new C0702a(c.f98361c, false);
        }
        if (b10 == -17 && bArr[1] == -69 && bArr[2] == -65) {
            return new C0702a("UTF-8", true);
        }
        return null;
    }

    static ByteBuffer c() {
        return ByteBuffer.allocate(0);
    }

    static String d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f102902a.matcher(str);
        if (matcher.find()) {
            return k(matcher.group(1).trim().replace("charset=", ""));
        }
        return null;
    }

    public static Document e(File file, String str, String str2) throws IOException {
        return i(new FileInputStream(file), str, str2, e.c());
    }

    public static Document f(InputStream inputStream, String str, String str2) throws IOException {
        return i(inputStream, str, str2, e.c());
    }

    public static Document g(InputStream inputStream, String str, String str2, e eVar) throws IOException {
        return i(inputStream, str, str2, eVar);
    }

    static String h() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        Random random = new Random();
        for (int i10 = 0; i10 < 32; i10++) {
            char[] cArr = f102906e;
            b10.append(cArr[random.nextInt(cArr.length)]);
        }
        return org.jsoup.internal.c.o(b10);
    }

    static Document i(InputStream inputStream, String str, String str2, e eVar) throws IOException {
        o oVar;
        if (inputStream == null) {
            return new Document(str2);
        }
        org.jsoup.internal.a g10 = org.jsoup.internal.a.g(inputStream, 32768, 0);
        g10.mark(32768);
        ByteBuffer j10 = j(g10, 5119);
        boolean z10 = g10.read() == -1;
        g10.reset();
        C0702a b10 = b(j10);
        if (b10 != null) {
            str = b10.f102908a;
        }
        Document document = null;
        if (str == null) {
            try {
                Document l10 = eVar.l(Charset.forName("UTF-8").decode(j10).toString(), str2);
                Iterator it2 = l10.T1("meta[http-equiv=content-type], meta[charset]").iterator();
                String str3 = null;
                while (it2.hasNext()) {
                    Element element = (Element) it2.next();
                    if (element.A("http-equiv")) {
                        str3 = d(element.h("content"));
                    }
                    if (str3 == null && element.A("charset")) {
                        str3 = element.h("charset");
                        continue;
                    }
                    if (str3 != null) {
                        break;
                    }
                }
                if (str3 == null && l10.p() > 0) {
                    k o10 = l10.o(0);
                    if (o10 instanceof o) {
                        oVar = (o) o10;
                    } else {
                        if (o10 instanceof org.jsoup.nodes.e) {
                            org.jsoup.nodes.e eVar2 = (org.jsoup.nodes.e) o10;
                            if (eVar2.p0()) {
                                oVar = eVar2.n0();
                            }
                        }
                        oVar = null;
                    }
                    if (oVar != null && oVar.p0().equalsIgnoreCase("xml")) {
                        str3 = oVar.h("encoding");
                    }
                }
                String k10 = k(str3);
                if (k10 != null && !k10.equalsIgnoreCase("UTF-8")) {
                    str = k10.trim().replaceAll("[\"']", "");
                } else if (z10) {
                    document = l10;
                }
            } catch (UncheckedIOException e10) {
                throw e10.ioException();
            }
        } else {
            c.i(str, "Must set charset arg to character set of file to parse. Set to null to attempt to detect from HTML");
        }
        if (document == null) {
            if (str == null) {
                str = "UTF-8";
            }
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(g10, str), 32768);
            if (b10 != null && b10.f102909b) {
                bufferedReader.skip(1);
            }
            try {
                document = eVar.k(bufferedReader, str2);
                Charset forName = Charset.forName(str);
                document.z2().d(forName);
                if (!forName.canEncode()) {
                    document.m2(Charset.forName("UTF-8"));
                }
            } catch (UncheckedIOException e11) {
                throw e11.ioException();
            }
        }
        g10.close();
        return document;
    }

    public static ByteBuffer j(InputStream inputStream, int i10) throws IOException {
        c.e(i10 >= 0, "maxSize must be 0 (unlimited) or larger");
        return org.jsoup.internal.a.g(inputStream, 32768, i10).c(i10);
    }

    private static String k(String str) {
        if (!(str == null || str.length() == 0)) {
            String replaceAll = str.trim().replaceAll("[\"']", "");
            try {
                if (Charset.isSupported(replaceAll)) {
                    return replaceAll;
                }
                String upperCase = replaceAll.toUpperCase(Locale.ENGLISH);
                if (Charset.isSupported(upperCase)) {
                    return upperCase;
                }
            } catch (IllegalCharsetNameException unused) {
            }
        }
        return null;
    }
}
