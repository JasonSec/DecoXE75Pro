package okhttp3;

import java.nio.charset.Charset;
import okhttp3.internal.c;
import okio.ByteString;

public final class o {
    private o() {
    }

    public static String a(String str, String str2) {
        return b(str, str2, c.f93492k);
    }

    public static String b(String str, String str2, Charset charset) {
        String base64 = ByteString.encodeString(str + ":" + str2, charset).base64();
        return "Basic " + base64;
    }
}
