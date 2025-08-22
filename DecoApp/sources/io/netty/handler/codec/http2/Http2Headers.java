package io.netty.handler.codec.http2;

import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import java.util.Iterator;
import java.util.Map;
import okhttp3.internal.http2.a;

public interface Http2Headers extends Headers<CharSequence, CharSequence, Http2Headers> {

    public enum PseudoHeaderName {
        METHOD(a.f93718f, true),
        SCHEME(a.f93720h, true),
        AUTHORITY(a.f93721i, true),
        PATH(a.f93719g, true),
        STATUS(a.f93717e, false),
        PROTOCOL(":protocol", true);
        
        private static final char PSEUDO_HEADER_PREFIX = ':';
        private static final byte PSEUDO_HEADER_PREFIX_BYTE = 58;
        private final boolean requestOnly;
        private final AsciiString value;

        private PseudoHeaderName(String str, boolean z10) {
            this.value = AsciiString.cached(str);
            this.requestOnly = z10;
        }

        public static PseudoHeaderName getPseudoHeader(AsciiString asciiString) {
            int length = asciiString.length();
            if (length <= 0 || asciiString.charAt(0) != ':') {
                return null;
            }
            if (length == 5) {
                PseudoHeaderName pseudoHeaderName = PATH;
                if (pseudoHeaderName.value().equals(asciiString)) {
                    return pseudoHeaderName;
                }
                return null;
            } else if (length == 7) {
                PseudoHeaderName pseudoHeaderName2 = METHOD;
                if (asciiString == pseudoHeaderName2.value()) {
                    return pseudoHeaderName2;
                }
                PseudoHeaderName pseudoHeaderName3 = SCHEME;
                if (asciiString == pseudoHeaderName3.value()) {
                    return pseudoHeaderName3;
                }
                PseudoHeaderName pseudoHeaderName4 = STATUS;
                if (asciiString == pseudoHeaderName4.value()) {
                    return pseudoHeaderName4;
                }
                if (pseudoHeaderName2.value().equals(asciiString)) {
                    return pseudoHeaderName2;
                }
                if (pseudoHeaderName3.value().equals(asciiString)) {
                    return pseudoHeaderName3;
                }
                if (pseudoHeaderName4.value().equals(asciiString)) {
                    return pseudoHeaderName4;
                }
                return null;
            } else if (length == 9) {
                PseudoHeaderName pseudoHeaderName5 = PROTOCOL;
                if (pseudoHeaderName5.value().equals(asciiString)) {
                    return pseudoHeaderName5;
                }
                return null;
            } else if (length != 10) {
                return null;
            } else {
                PseudoHeaderName pseudoHeaderName6 = AUTHORITY;
                if (pseudoHeaderName6.value().equals(asciiString)) {
                    return pseudoHeaderName6;
                }
                return null;
            }
        }

        public static PseudoHeaderName getPseudoHeader(CharSequence charSequence) {
            return charSequence instanceof AsciiString ? getPseudoHeader((AsciiString) charSequence) : getPseudoHeaderName(charSequence);
        }

        private static PseudoHeaderName getPseudoHeaderName(CharSequence charSequence) {
            int length = charSequence.length();
            if (length <= 0 || charSequence.charAt(0) != ':') {
                return null;
            }
            if (length != 5) {
                if (length != 7) {
                    if (length != 9) {
                        if (length == 10 && a.f93721i.contentEquals(charSequence)) {
                            return AUTHORITY;
                        }
                        return null;
                    } else if (":protocol".contentEquals(charSequence)) {
                        return PROTOCOL;
                    } else {
                        return null;
                    }
                } else if (a.f93718f == charSequence) {
                    return METHOD;
                } else {
                    if (a.f93720h == charSequence) {
                        return SCHEME;
                    }
                    if (a.f93717e == charSequence) {
                        return STATUS;
                    }
                    if (a.f93718f.contentEquals(charSequence)) {
                        return METHOD;
                    }
                    if (a.f93720h.contentEquals(charSequence)) {
                        return SCHEME;
                    }
                    if (a.f93717e.contentEquals(charSequence)) {
                        return STATUS;
                    }
                    return null;
                }
            } else if (a.f93719g.contentEquals(charSequence)) {
                return PATH;
            } else {
                return null;
            }
        }

        public static boolean hasPseudoHeaderFormat(CharSequence charSequence) {
            if (!(charSequence instanceof AsciiString)) {
                return charSequence.length() > 0 && charSequence.charAt(0) == ':';
            }
            AsciiString asciiString = (AsciiString) charSequence;
            return asciiString.length() > 0 && asciiString.byteAt(0) == 58;
        }

        public static boolean isPseudoHeader(AsciiString asciiString) {
            return getPseudoHeader(asciiString) != null;
        }

        public static boolean isPseudoHeader(CharSequence charSequence) {
            return getPseudoHeader(charSequence) != null;
        }

        public static boolean isPseudoHeader(String str) {
            return getPseudoHeader((CharSequence) str) != null;
        }

        public boolean isRequestOnly() {
            return this.requestOnly;
        }

        public AsciiString value() {
            return this.value;
        }
    }

    Http2Headers authority(CharSequence charSequence);

    CharSequence authority();

    boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z10);

    Iterator<Map.Entry<CharSequence, CharSequence>> iterator();

    Http2Headers method(CharSequence charSequence);

    CharSequence method();

    Http2Headers path(CharSequence charSequence);

    CharSequence path();

    Http2Headers scheme(CharSequence charSequence);

    CharSequence scheme();

    Http2Headers status(CharSequence charSequence);

    CharSequence status();

    Iterator<CharSequence> valueIterator(CharSequence charSequence);
}
