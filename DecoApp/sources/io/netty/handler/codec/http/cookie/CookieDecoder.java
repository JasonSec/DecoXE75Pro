package io.netty.handler.codec.http.cookie;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.CharBuffer;

public abstract class CookieDecoder {
    private final InternalLogger logger = InternalLoggerFactory.getInstance(getClass());
    private final boolean strict;

    protected CookieDecoder(boolean z10) {
        this.strict = z10;
    }

    /* access modifiers changed from: protected */
    public DefaultCookie initCookie(String str, int i10, int i11, int i12, int i13) {
        int firstInvalidCookieValueOctet;
        int firstInvalidCookieNameOctet;
        if (i10 == -1 || i10 == i11) {
            this.logger.debug("Skipping cookie with null name");
            return null;
        } else if (i12 == -1) {
            this.logger.debug("Skipping cookie with null value");
            return null;
        } else {
            CharBuffer wrap = CharBuffer.wrap(str, i12, i13);
            CharSequence unwrapValue = CookieUtil.unwrapValue(wrap);
            if (unwrapValue == null) {
                this.logger.debug("Skipping cookie because starting quotes are not properly balanced in '{}'", (Object) wrap);
                return null;
            }
            String substring = str.substring(i10, i11);
            if (!this.strict || (firstInvalidCookieNameOctet = CookieUtil.firstInvalidCookieNameOctet(substring)) < 0) {
                boolean z10 = unwrapValue.length() != i13 - i12;
                if (!this.strict || (firstInvalidCookieValueOctet = CookieUtil.firstInvalidCookieValueOctet(unwrapValue)) < 0) {
                    DefaultCookie defaultCookie = new DefaultCookie(substring, unwrapValue.toString());
                    defaultCookie.setWrap(z10);
                    return defaultCookie;
                }
                if (this.logger.isDebugEnabled()) {
                    this.logger.debug("Skipping cookie because value '{}' contains invalid char '{}'", unwrapValue, Character.valueOf(unwrapValue.charAt(firstInvalidCookieValueOctet)));
                }
                return null;
            }
            if (this.logger.isDebugEnabled()) {
                this.logger.debug("Skipping cookie because name '{}' contains invalid char '{}'", substring, Character.valueOf(substring.charAt(firstInvalidCookieNameOctet)));
            }
            return null;
        }
    }
}
