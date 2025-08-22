package io.netty.handler.codec.http;

import cb.d;
import io.netty.util.AsciiString;

public enum HttpStatusClass {
    INFORMATIONAL(100, 200, "Informational"),
    SUCCESS(200, 300, d.f35629a),
    REDIRECTION(300, 400, "Redirection"),
    CLIENT_ERROR(400, 500, "Client Error"),
    SERVER_ERROR(500, 600, "Server Error"),
    UNKNOWN(0, 0, "Unknown Status") {
        public boolean contains(int i10) {
            return i10 < 100 || i10 >= 600;
        }
    };
    
    private static final HttpStatusClass[] statusArray = null;
    private final AsciiString defaultReasonPhrase;
    private final int max;
    private final int min;

    static {
        HttpStatusClass httpStatusClass;
        HttpStatusClass httpStatusClass2;
        HttpStatusClass httpStatusClass3;
        HttpStatusClass httpStatusClass4;
        HttpStatusClass httpStatusClass5;
        HttpStatusClass[] httpStatusClassArr = new HttpStatusClass[6];
        statusArray = httpStatusClassArr;
        httpStatusClassArr[1] = httpStatusClass;
        httpStatusClassArr[2] = httpStatusClass2;
        httpStatusClassArr[3] = httpStatusClass3;
        httpStatusClassArr[4] = httpStatusClass4;
        httpStatusClassArr[5] = httpStatusClass5;
    }

    private HttpStatusClass(int i10, int i11, String str) {
        this.min = i10;
        this.max = i11;
        this.defaultReasonPhrase = AsciiString.cached(str);
    }

    private static int digit(char c10) {
        return c10 - '0';
    }

    private static int fast_div100(int i10) {
        return (int) ((((long) i10) * 1374389535) >> 37);
    }

    private static boolean isDigit(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static HttpStatusClass valueOf(int i10) {
        HttpStatusClass httpStatusClass = UNKNOWN;
        return httpStatusClass.contains(i10) ? httpStatusClass : statusArray[fast_div100(i10)];
    }

    public static HttpStatusClass valueOf(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() != 3) {
            return UNKNOWN;
        }
        char charAt = charSequence.charAt(0);
        return (!isDigit(charAt) || !isDigit(charSequence.charAt(1)) || !isDigit(charSequence.charAt(2))) ? UNKNOWN : valueOf(digit(charAt) * 100);
    }

    public boolean contains(int i10) {
        return i10 >= this.min && i10 < this.max;
    }

    /* access modifiers changed from: package-private */
    public AsciiString defaultReasonPhrase() {
        return this.defaultReasonPhrase;
    }
}
