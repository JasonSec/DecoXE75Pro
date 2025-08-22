package io.netty.handler.codec.spdy;

import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.internal.http2.a;

public interface SpdyHeaders extends Headers<CharSequence, CharSequence, SpdyHeaders> {

    public static final class HttpNames {
        public static final AsciiString HOST = AsciiString.cached(":host");
        public static final AsciiString METHOD = AsciiString.cached(a.f93718f);
        public static final AsciiString PATH = AsciiString.cached(a.f93719g);
        public static final AsciiString SCHEME = AsciiString.cached(a.f93720h);
        public static final AsciiString STATUS = AsciiString.cached(a.f93717e);
        public static final AsciiString VERSION = AsciiString.cached(":version");

        private HttpNames() {
        }
    }

    boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z10);

    List<String> getAllAsString(CharSequence charSequence);

    String getAsString(CharSequence charSequence);

    Iterator<Map.Entry<String, String>> iteratorAsString();
}
