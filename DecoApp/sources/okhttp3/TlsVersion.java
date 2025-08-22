package okhttp3;

import io.netty.handler.ssl.SslProtocols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public enum TlsVersion {
    TLS_1_3(SslProtocols.TLS_v1_3),
    TLS_1_2(SslProtocols.TLS_v1_2),
    TLS_1_1(SslProtocols.TLS_v1_1),
    TLS_1_0(SslProtocols.TLS_v1),
    SSL_3_0(SslProtocols.SSL_v3);
    
    final String javaName;

    private TlsVersion(String str) {
        this.javaName = str;
    }

    public static TlsVersion forJavaName(String str) {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -503070503:
                if (str.equals(SslProtocols.TLS_v1_1)) {
                    c10 = 0;
                    break;
                }
                break;
            case -503070502:
                if (str.equals(SslProtocols.TLS_v1_2)) {
                    c10 = 1;
                    break;
                }
                break;
            case -503070501:
                if (str.equals(SslProtocols.TLS_v1_3)) {
                    c10 = 2;
                    break;
                }
                break;
            case 79201641:
                if (str.equals(SslProtocols.SSL_v3)) {
                    c10 = 3;
                    break;
                }
                break;
            case 79923350:
                if (str.equals(SslProtocols.TLS_v1)) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return TLS_1_1;
            case 1:
                return TLS_1_2;
            case 2:
                return TLS_1_3;
            case 3:
                return SSL_3_0;
            case 4:
                return TLS_1_0;
            default:
                throw new IllegalArgumentException("Unexpected TLS version: " + str);
        }
    }

    static List<TlsVersion> forJavaNames(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String forJavaName : strArr) {
            arrayList.add(forJavaName(forJavaName));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public String javaName() {
        return this.javaName;
    }
}
