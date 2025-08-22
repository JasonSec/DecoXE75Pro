package um;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class d {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final Charset f98365a = StandardCharsets.ISO_8859_1;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final Charset f98366b = StandardCharsets.US_ASCII;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final Charset f98367c = StandardCharsets.UTF_16;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public static final Charset f98368d = StandardCharsets.UTF_16BE;
    @Deprecated

    /* renamed from: e  reason: collision with root package name */
    public static final Charset f98369e = StandardCharsets.UTF_16LE;
    @Deprecated

    /* renamed from: f  reason: collision with root package name */
    public static final Charset f98370f = StandardCharsets.UTF_8;

    public static Charset a(String str) {
        return str == null ? Charset.defaultCharset() : Charset.forName(str);
    }

    public static Charset b(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
