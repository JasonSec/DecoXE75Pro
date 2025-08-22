package fr.bmartel.protocol.http.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

public class a {

    /* renamed from: fr.bmartel.protocol.http.utils.a$a  reason: collision with other inner class name */
    static class C0537a extends OutputStream {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StringBuilder f80365a;

        C0537a(StringBuilder sb2) {
            this.f80365a = sb2;
        }

        public void write(int i10) throws IOException {
            this.f80365a.append((char) i10);
        }
    }

    public static String a(Exception exc) {
        StringBuilder sb2 = new StringBuilder();
        exc.printStackTrace(new PrintStream(new C0537a(sb2)));
        return sb2.toString();
    }
}
