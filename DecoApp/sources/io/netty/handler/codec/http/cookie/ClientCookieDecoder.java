package io.netty.handler.codec.http.cookie;

import io.netty.handler.codec.DateFormatter;
import io.netty.handler.codec.http.cookie.CookieHeaderNames;
import io.netty.util.internal.ObjectUtil;
import java.util.Date;

public final class ClientCookieDecoder extends CookieDecoder {
    public static final ClientCookieDecoder LAX = new ClientCookieDecoder(false);
    public static final ClientCookieDecoder STRICT = new ClientCookieDecoder(true);

    private static class CookieBuilder {
        private final DefaultCookie cookie;
        private String domain;
        private int expiresEnd;
        private int expiresStart;
        private final String header;
        private boolean httpOnly;
        private long maxAge = Long.MIN_VALUE;
        private boolean partitioned;
        private String path;
        private CookieHeaderNames.SameSite sameSite;
        private boolean secure;

        CookieBuilder(DefaultCookie defaultCookie, String str) {
            this.cookie = defaultCookie;
            this.header = str;
        }

        private String computeValue(int i10, int i11) {
            if (isValueDefined(i10, i11)) {
                return this.header.substring(i10, i11);
            }
            return null;
        }

        private static boolean isValueDefined(int i10, int i11) {
            return (i10 == -1 || i10 == i11) ? false : true;
        }

        private long mergeMaxAgeAndExpires() {
            Date parseHttpDate;
            long j10 = this.maxAge;
            if (j10 != Long.MIN_VALUE) {
                return j10;
            }
            if (!isValueDefined(this.expiresStart, this.expiresEnd) || (parseHttpDate = DateFormatter.parseHttpDate(this.header, this.expiresStart, this.expiresEnd)) == null) {
                return Long.MIN_VALUE;
            }
            long time = parseHttpDate.getTime() - System.currentTimeMillis();
            return (time / 1000) + ((long) (time % 1000 != 0 ? 1 : 0));
        }

        private void parse11(int i10) {
            if (this.header.regionMatches(true, i10, CookieHeaderNames.PARTITIONED, 0, 11)) {
                this.partitioned = true;
            }
        }

        private void parse4(int i10, int i11, int i12) {
            if (this.header.regionMatches(true, i10, "Path", 0, 4)) {
                this.path = computeValue(i11, i12);
            }
        }

        private void parse6(int i10, int i11, int i12) {
            if (this.header.regionMatches(true, i10, "Domain", 0, 5)) {
                this.domain = computeValue(i11, i12);
            } else if (this.header.regionMatches(true, i10, "Secure", 0, 5)) {
                this.secure = true;
            }
        }

        private void parse7(int i10, int i11, int i12) {
            if (this.header.regionMatches(true, i10, "Expires", 0, 7)) {
                this.expiresStart = i11;
                this.expiresEnd = i12;
            } else if (this.header.regionMatches(true, i10, CookieHeaderNames.MAX_AGE, 0, 7)) {
                setMaxAge(computeValue(i11, i12));
            }
        }

        private void parse8(int i10, int i11, int i12) {
            if (this.header.regionMatches(true, i10, CookieHeaderNames.HTTPONLY, 0, 8)) {
                this.httpOnly = true;
            } else if (this.header.regionMatches(true, i10, CookieHeaderNames.SAMESITE, 0, 8)) {
                this.sameSite = CookieHeaderNames.SameSite.of(computeValue(i11, i12));
            }
        }

        private void setMaxAge(String str) {
            try {
                this.maxAge = Math.max(Long.parseLong(str), 0);
            } catch (NumberFormatException unused) {
            }
        }

        /* access modifiers changed from: package-private */
        public void appendAttribute(int i10, int i11, int i12, int i13) {
            int i14 = i11 - i10;
            if (i14 == 4) {
                parse4(i10, i12, i13);
            } else if (i14 == 6) {
                parse6(i10, i12, i13);
            } else if (i14 == 7) {
                parse7(i10, i12, i13);
            } else if (i14 == 8) {
                parse8(i10, i12, i13);
            } else if (i14 == 11) {
                parse11(i10);
            }
        }

        /* access modifiers changed from: package-private */
        public Cookie cookie() {
            this.cookie.setDomain(this.domain);
            this.cookie.setPath(this.path);
            this.cookie.setMaxAge(mergeMaxAgeAndExpires());
            this.cookie.setSecure(this.secure);
            this.cookie.setHttpOnly(this.httpOnly);
            this.cookie.setSameSite(this.sameSite);
            this.cookie.setPartitioned(this.partitioned);
            return this.cookie;
        }
    }

    private ClientCookieDecoder(boolean z10) {
        super(z10);
    }

    public Cookie decode(String str) {
        int i10;
        int i11;
        int i12;
        int i13;
        int length = ((String) ObjectUtil.checkNotNull(str, "header")).length();
        if (length == 0) {
            return null;
        }
        CookieBuilder cookieBuilder = null;
        int i14 = 0;
        while (i14 != length) {
            char charAt = str.charAt(i14);
            if (charAt == ',') {
                break;
            } else if (charAt == 9 || charAt == 10 || charAt == 11 || charAt == 12 || charAt == 13 || charAt == ' ' || charAt == ';') {
                i14++;
            } else {
                int i15 = i14;
                while (true) {
                    char charAt2 = str.charAt(i15);
                    if (charAt2 != ';') {
                        if (charAt2 != '=') {
                            i15++;
                            if (i15 == length) {
                                i10 = length;
                                i11 = -1;
                                i13 = i15;
                                i12 = -1;
                                break;
                            }
                        } else {
                            i11 = i15 + 1;
                            if (i11 == length) {
                                i10 = i15;
                                i13 = i11;
                                i12 = 0;
                                i11 = 0;
                            } else {
                                int indexOf = str.indexOf(59, i11);
                                i13 = indexOf > 0 ? indexOf : length;
                                i10 = i15;
                                i12 = i13;
                            }
                        }
                    } else {
                        i10 = i15;
                        i11 = -1;
                        i12 = -1;
                        i13 = i10;
                        break;
                    }
                }
                if (i12 > 0 && str.charAt(i12 - 1) == ',') {
                    i12--;
                }
                int i16 = i12;
                if (cookieBuilder == null) {
                    DefaultCookie initCookie = initCookie(str, i14, i10, i11, i16);
                    if (initCookie == null) {
                        return null;
                    }
                    cookieBuilder = new CookieBuilder(initCookie, str);
                } else {
                    cookieBuilder.appendAttribute(i14, i10, i11, i16);
                }
                i14 = i13;
            }
        }
        if (cookieBuilder != null) {
            return cookieBuilder.cookie();
        }
        return null;
    }
}
