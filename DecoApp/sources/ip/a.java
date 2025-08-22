package ip;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.jsoup.Connection;
import org.jsoup.nodes.Document;
import org.jsoup.parser.e;
import org.jsoup.safety.b;

public class a {
    private a() {
    }

    public static String a(String str, String str2, b bVar) {
        return new org.jsoup.safety.a(bVar).c(o(str, str2)).k2().r1();
    }

    public static String b(String str, String str2, b bVar, Document.OutputSettings outputSettings) {
        Document c10 = new org.jsoup.safety.a(bVar).c(o(str, str2));
        c10.A2(outputSettings);
        return c10.k2().r1();
    }

    public static String c(String str, b bVar) {
        return a(str, "", bVar);
    }

    public static Connection d(String str) {
        return org.jsoup.helper.b.I(str);
    }

    public static boolean e(String str, b bVar) {
        return new org.jsoup.safety.a(bVar).g(str);
    }

    public static Document f(File file, String str) throws IOException {
        return org.jsoup.helper.a.e(file, str, file.getAbsolutePath());
    }

    public static Document g(File file, String str, String str2) throws IOException {
        return org.jsoup.helper.a.e(file, str, str2);
    }

    public static Document h(InputStream inputStream, String str, String str2) throws IOException {
        return org.jsoup.helper.a.f(inputStream, str, str2);
    }

    public static Document i(InputStream inputStream, String str, String str2, e eVar) throws IOException {
        return org.jsoup.helper.a.g(inputStream, str, str2, eVar);
    }

    public static Document j(String str) {
        return e.e(str, "");
    }

    public static Document k(String str, String str2) {
        return e.e(str, str2);
    }

    public static Document l(String str, String str2, e eVar) {
        return eVar.l(str, str2);
    }

    public static Document m(URL url, int i10) throws IOException {
        Connection J = org.jsoup.helper.b.J(url);
        J.d(i10);
        return J.get();
    }

    public static Document n(String str) {
        return e.f(str, "");
    }

    public static Document o(String str, String str2) {
        return e.f(str, str2);
    }
}
