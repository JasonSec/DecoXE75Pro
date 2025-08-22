package io.netty.handler.codec.http;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.List;
import java.util.Set;

@Deprecated
public final class CookieDecoder {
    private static final String COMMENT = "Comment";
    private static final String COMMENTURL = "CommentURL";
    private static final String DISCARD = "Discard";
    private static final CookieDecoder LAX = new CookieDecoder(false);
    private static final String PORT = "Port";
    private static final CookieDecoder STRICT = new CookieDecoder(true);
    private static final String VERSION = "Version";
    private final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) CookieDecoder.class);
    private final boolean strict;

    private CookieDecoder(boolean z10) {
        this.strict = z10;
    }

    public static Set<Cookie> decode(String str) {
        return decode(str, true);
    }

    public static Set<Cookie> decode(String str, boolean z10) {
        return (z10 ? STRICT : LAX).doDecode(str);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r19v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.util.Set<io.netty.handler.codec.http.Cookie> doDecode(java.lang.String r26) {
        /*
            r25 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 8
            r0.<init>(r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>(r1)
            r1 = r26
            extractKeyValuePairs(r1, r0, r2)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L_0x001c
            java.util.Set r0 = java.util.Collections.emptySet()
            return r0
        L_0x001c:
            r1 = 0
            java.lang.Object r3 = r0.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "Version"
            boolean r3 = r3.equalsIgnoreCase(r4)
            if (r3 == 0) goto L_0x0039
            java.lang.Object r3 = r2.get(r1)     // Catch:{ NumberFormatException -> 0x0036 }
            java.lang.String r3 = (java.lang.String) r3     // Catch:{ NumberFormatException -> 0x0036 }
            int r3 = java.lang.Integer.parseInt(r3)     // Catch:{ NumberFormatException -> 0x0036 }
            goto L_0x0037
        L_0x0036:
            r3 = r1
        L_0x0037:
            r6 = 1
            goto L_0x003b
        L_0x0039:
            r3 = r1
            r6 = r3
        L_0x003b:
            int r7 = r0.size()
            if (r7 > r6) goto L_0x0046
            java.util.Set r0 = java.util.Collections.emptySet()
            return r0
        L_0x0046:
            java.util.TreeSet r7 = new java.util.TreeSet
            r7.<init>()
        L_0x004b:
            int r8 = r0.size()
            if (r6 >= r8) goto L_0x0194
            java.lang.Object r8 = r0.get(r6)
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r2.get(r6)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L_0x0061
            java.lang.String r9 = ""
        L_0x0061:
            r10 = r25
            io.netty.handler.codec.http.DefaultCookie r8 = r10.initCookie(r8, r9)
            if (r8 != 0) goto L_0x006b
            goto L_0x0194
        L_0x006b:
            java.util.ArrayList r9 = new java.util.ArrayList
            r11 = 2
            r9.<init>(r11)
            int r11 = r6 + 1
            r12 = 0
            r13 = -9223372036854775808
            r5 = r1
            r10 = r5
            r18 = r7
            r15 = r12
            r16 = r13
            r13 = r15
            r14 = r13
        L_0x007f:
            int r7 = r0.size()
            if (r11 >= r7) goto L_0x015b
            java.lang.Object r7 = r0.get(r11)
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r19 = r2.get(r11)
            r20 = r0
            r0 = r19
            java.lang.String r0 = (java.lang.String) r0
            r19 = r2
            java.lang.String r2 = "Discard"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00a2
            r1 = 1
            goto L_0x0151
        L_0x00a2:
            java.lang.String r2 = "Secure"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00ad
            r5 = 1
            goto L_0x0151
        L_0x00ad:
            java.lang.String r2 = "HTTPOnly"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00b8
            r10 = 1
            goto L_0x0151
        L_0x00b8:
            java.lang.String r2 = "Comment"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00c3
            r12 = r0
            goto L_0x0151
        L_0x00c3:
            java.lang.String r2 = "CommentURL"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00ce
            r13 = r0
            goto L_0x0151
        L_0x00ce:
            java.lang.String r2 = "Domain"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00d9
            r14 = r0
            goto L_0x0151
        L_0x00d9:
            java.lang.String r2 = "Path"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x00e4
            r15 = r0
            goto L_0x0151
        L_0x00e4:
            java.lang.String r2 = "Expires"
            boolean r2 = r2.equalsIgnoreCase(r7)
            if (r2 == 0) goto L_0x0112
            java.util.Date r0 = io.netty.handler.codec.DateFormatter.parseHttpDate(r0)
            if (r0 == 0) goto L_0x0110
            long r16 = r0.getTime()
            long r21 = java.lang.System.currentTimeMillis()
            long r16 = r16 - r21
            r21 = 1000(0x3e8, double:4.94E-321)
            long r23 = r16 / r21
            long r16 = r16 % r21
            r21 = 0
            int r0 = (r16 > r21 ? 1 : (r16 == r21 ? 0 : -1))
            r2 = r1
            if (r0 == 0) goto L_0x010b
            r0 = 1
            goto L_0x010c
        L_0x010b:
            r0 = 0
        L_0x010c:
            long r0 = (long) r0
            long r16 = r23 + r0
            goto L_0x0122
        L_0x0110:
            r2 = r1
            goto L_0x0122
        L_0x0112:
            r2 = r1
            java.lang.String r1 = "Max-Age"
            boolean r1 = r1.equalsIgnoreCase(r7)
            if (r1 == 0) goto L_0x0124
            int r0 = java.lang.Integer.parseInt(r0)
            long r0 = (long) r0
            r16 = r0
        L_0x0122:
            r1 = r2
            goto L_0x0151
        L_0x0124:
            boolean r1 = r4.equalsIgnoreCase(r7)
            if (r1 == 0) goto L_0x012f
            int r3 = java.lang.Integer.parseInt(r0)
            goto L_0x0122
        L_0x012f:
            java.lang.String r1 = "Port"
            boolean r1 = r1.equalsIgnoreCase(r7)
            if (r1 == 0) goto L_0x0160
            java.lang.String r1 = ","
            java.lang.String[] r0 = r0.split(r1)
            int r1 = r0.length
            r7 = 0
        L_0x013f:
            if (r7 >= r1) goto L_0x0122
            r21 = r0[r7]
            r22 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r21)     // Catch:{ NumberFormatException -> 0x014c }
            r9.add(r0)     // Catch:{ NumberFormatException -> 0x014c }
        L_0x014c:
            int r7 = r7 + 1
            r0 = r22
            goto L_0x013f
        L_0x0151:
            int r11 = r11 + 1
            int r6 = r6 + 1
            r2 = r19
            r0 = r20
            goto L_0x007f
        L_0x015b:
            r20 = r0
            r19 = r2
            r2 = r1
        L_0x0160:
            r8.setVersion(r3)
            r0 = r16
            r8.setMaxAge(r0)
            r8.setPath(r15)
            r8.setDomain(r14)
            r8.setSecure(r5)
            r8.setHttpOnly(r10)
            if (r3 <= 0) goto L_0x0179
            r8.setComment(r12)
        L_0x0179:
            r0 = 1
            if (r3 <= r0) goto L_0x0185
            r8.setCommentUrl(r13)
            r8.setPorts((java.lang.Iterable<java.lang.Integer>) r9)
            r8.setDiscard(r2)
        L_0x0185:
            r1 = r18
            r1.add(r8)
            int r6 = r6 + 1
            r7 = r1
            r2 = r19
            r0 = r20
            r1 = 0
            goto L_0x004b
        L_0x0194:
            r1 = r7
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.http.CookieDecoder.doDecode(java.lang.String):java.util.Set");
    }

    private static void extractKeyValuePairs(String str, List<String> list, List<String> list2) {
        String str2;
        String substring;
        String sb2;
        String str3;
        int length = str.length();
        int i10 = 0;
        while (i10 != length) {
            char charAt = str.charAt(i10);
            if (!(charAt == ' ' || charAt == ',' || charAt == ';')) {
                switch (charAt) {
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        break;
                    default:
                        while (i10 != length) {
                            if (str.charAt(i10) == '$') {
                                i10++;
                            } else {
                                String str4 = null;
                                if (i10 == length) {
                                    str2 = null;
                                } else {
                                    int i11 = i10;
                                    while (true) {
                                        char charAt2 = str.charAt(i11);
                                        if (charAt2 == ';') {
                                            substring = str.substring(i10, i11);
                                        } else if (charAt2 != '=') {
                                            i11++;
                                            if (i11 == length) {
                                                substring = str.substring(i10);
                                            }
                                        } else {
                                            String substring2 = str.substring(i10, i11);
                                            int i12 = i11 + 1;
                                            if (i12 == length) {
                                                sb2 = "";
                                            } else {
                                                char charAt3 = str.charAt(i12);
                                                if (charAt3 == '\"' || charAt3 == '\'') {
                                                    StringBuilder sb3 = new StringBuilder(str.length() - i12);
                                                    i12++;
                                                    while (true) {
                                                        boolean z10 = false;
                                                        while (i12 != length) {
                                                            if (z10) {
                                                                int i13 = i12 + 1;
                                                                char charAt4 = str.charAt(i12);
                                                                if (charAt4 == '\"' || charAt4 == '\'' || charAt4 == '\\') {
                                                                    sb3.setCharAt(sb3.length() - 1, charAt4);
                                                                } else {
                                                                    sb3.append(charAt4);
                                                                }
                                                                i12 = i13;
                                                            } else {
                                                                int i14 = i12 + 1;
                                                                char charAt5 = str.charAt(i12);
                                                                if (charAt5 == charAt3) {
                                                                    str2 = sb3.toString();
                                                                    str4 = substring2;
                                                                    i10 = i14;
                                                                } else {
                                                                    sb3.append(charAt5);
                                                                    if (charAt5 == '\\') {
                                                                        z10 = true;
                                                                    }
                                                                    i12 = i14;
                                                                }
                                                            }
                                                        }
                                                        sb2 = sb3.toString();
                                                    }
                                                } else {
                                                    i10 = str.indexOf(59, i12);
                                                    if (i10 > 0) {
                                                        str3 = str.substring(i12, i10);
                                                    } else {
                                                        str3 = str.substring(i12);
                                                        i10 = length;
                                                    }
                                                    str2 = str3;
                                                    str4 = substring2;
                                                }
                                            }
                                            str2 = sb2;
                                            i10 = i12;
                                            str4 = substring2;
                                        }
                                    }
                                    str2 = null;
                                    str4 = substring;
                                    i10 = i11;
                                }
                                list.add(str4);
                                list2.add(str2);
                                continue;
                            }
                        }
                        return;
                }
            }
            i10++;
        }
    }

    private DefaultCookie initCookie(String str, String str2) {
        int firstInvalidCookieValueOctet;
        int firstInvalidCookieNameOctet;
        if (str == null || str.length() == 0) {
            this.logger.debug("Skipping cookie with null name");
            return null;
        } else if (str2 == null) {
            this.logger.debug("Skipping cookie with null value");
            return null;
        } else {
            CharSequence unwrapValue = CookieUtil.unwrapValue(str2);
            if (unwrapValue == null) {
                this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", (Object) unwrapValue);
                return null;
            } else if (!this.strict || (firstInvalidCookieNameOctet = CookieUtil.firstInvalidCookieNameOctet(str)) < 0) {
                boolean z10 = unwrapValue.length() != str2.length();
                if (!this.strict || (firstInvalidCookieValueOctet = CookieUtil.firstInvalidCookieValueOctet(unwrapValue)) < 0) {
                    DefaultCookie defaultCookie = new DefaultCookie(str, unwrapValue.toString());
                    defaultCookie.setWrap(z10);
                    return defaultCookie;
                }
                if (this.logger.isDebugEnabled()) {
                    this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", unwrapValue, Character.valueOf(unwrapValue.charAt(firstInvalidCookieValueOctet)));
                }
                return null;
            } else {
                if (this.logger.isDebugEnabled()) {
                    this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", str, Character.valueOf(str.charAt(firstInvalidCookieNameOctet)));
                }
                return null;
            }
        }
    }
}
