package com.google.zxing.client.result;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    private final ParsedResultType f26975a;

    protected q(ParsedResultType parsedResultType) {
        this.f26975a = parsedResultType;
    }

    public static void c(String str, StringBuilder sb2) {
        if (str != null && !str.isEmpty()) {
            if (sb2.length() > 0) {
                sb2.append(10);
            }
            sb2.append(str);
        }
    }

    public static void d(String[] strArr, StringBuilder sb2) {
        if (strArr != null) {
            for (String c10 : strArr) {
                c(c10, sb2);
            }
        }
    }

    public abstract String a();

    public final ParsedResultType b() {
        return this.f26975a;
    }

    public final String toString() {
        return a();
    }
}
