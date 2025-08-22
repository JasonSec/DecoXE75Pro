package okhttp3.internal.http;

import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.Protocol;
import okhttp3.d0;

public final class k {

    /* renamed from: d  reason: collision with root package name */
    public static final int f93676d = 307;

    /* renamed from: e  reason: collision with root package name */
    public static final int f93677e = 308;

    /* renamed from: f  reason: collision with root package name */
    public static final int f93678f = 100;

    /* renamed from: a  reason: collision with root package name */
    public final Protocol f93679a;

    /* renamed from: b  reason: collision with root package name */
    public final int f93680b;

    /* renamed from: c  reason: collision with root package name */
    public final String f93681c;

    public k(Protocol protocol, int i10, String str) {
        this.f93679a = protocol;
        this.f93680b = i10;
        this.f93681c = str;
    }

    public static k a(d0 d0Var) {
        return new k(d0Var.F(), d0Var.h(), d0Var.z());
    }

    public static k b(String str) throws IOException {
        int i10;
        Protocol protocol;
        String str2;
        if (str.startsWith("HTTP/1.")) {
            i10 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int charAt = str.charAt(7) - '0';
            if (charAt == 0) {
                protocol = Protocol.HTTP_1_0;
            } else if (charAt == 1) {
                protocol = Protocol.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            protocol = Protocol.HTTP_1_0;
            i10 = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i11 = i10 + 3;
        if (str.length() >= i11) {
            try {
                int parseInt = Integer.parseInt(str.substring(i10, i11));
                if (str.length() <= i11) {
                    str2 = "";
                } else if (str.charAt(i11) == ' ') {
                    str2 = str.substring(i10 + 4);
                } else {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                return new k(protocol, parseInt, str2);
            } catch (NumberFormatException unused) {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f93679a == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb2.append(' ');
        sb2.append(this.f93680b);
        if (this.f93681c != null) {
            sb2.append(' ');
            sb2.append(this.f93681c);
        }
        return sb2.toString();
    }
}
