package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import io.netty.util.internal.ObjectUtil;
import jcifs.internal.smb1.c;
import jcifs.internal.smb1.trans.a;
import kotlin.jvm.internal.n;

final class SpdyCodecUtil {
    static final byte SPDY_DATA_FLAG_FIN = 1;
    static final int SPDY_DATA_FRAME = 0;
    static final byte[] SPDY_DICT = {0, 0, 0, 7, 111, 112, c.f91095n1, 105, 111, 110, c.f91094m1, 0, 0, 0, 4, a.f91198h2, 101, 97, 100, 0, 0, 0, 4, 112, 111, c.f91094m1, c.f91095n1, 0, 0, 0, 3, 112, c.f91096o1, c.f91095n1, 0, 0, 0, 6, 100, 101, 108, 101, c.f91095n1, 101, 0, 0, 0, 5, c.f91095n1, c.f91093l1, 97, 99, 101, 0, 0, 0, 6, 97, 99, 99, 101, 112, c.f91095n1, 0, 0, 0, BinaryMemcacheOpcodes.APPEND, 97, 99, 99, 101, 112, c.f91095n1, c.f91087f1, 99, a.f91198h2, 97, c.f91093l1, c.f91094m1, 101, c.f91095n1, 0, 0, 0, BinaryMemcacheOpcodes.PREPEND, 97, 99, 99, 101, 112, c.f91095n1, c.f91087f1, 101, 110, 99, 111, 100, 105, 110, 103, 0, 0, 0, BinaryMemcacheOpcodes.PREPEND, 97, 99, 99, 101, 112, c.f91095n1, c.f91087f1, 108, 97, 110, 103, c.f91096o1, 97, 103, 101, 0, 0, 0, 13, 97, 99, 99, 101, 112, c.f91095n1, c.f91087f1, c.f91093l1, 97, 110, 103, 101, c.f91094m1, 0, 0, 0, 3, 97, 103, 101, 0, 0, 0, 5, 97, 108, 108, 111, 119, 0, 0, 0, 13, 97, c.f91096o1, c.f91095n1, a.f91198h2, 111, c.f91093l1, 105, 122, 97, c.f91095n1, 105, 111, 110, 0, 0, 0, 13, 99, 97, 99, a.f91198h2, 101, c.f91087f1, 99, 111, 110, c.f91095n1, c.f91093l1, 111, 108, 0, 0, 0, 10, 99, 111, 110, 110, 101, 99, c.f91095n1, 105, 111, 110, 0, 0, 0, 12, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 98, 97, c.f91094m1, 101, 0, 0, 0, 16, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 101, 110, 99, 111, 100, 105, 110, 103, 0, 0, 0, 16, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 108, 97, 110, 103, c.f91096o1, 97, 103, 101, 0, 0, 0, BinaryMemcacheOpcodes.APPEND, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 108, 101, 110, 103, c.f91095n1, a.f91198h2, 0, 0, 0, 16, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 108, 111, 99, 97, c.f91095n1, 105, 111, 110, 0, 0, 0, 11, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, 109, 100, 53, 0, 0, 0, 13, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, c.f91093l1, 97, 110, 103, 101, 0, 0, 0, 12, 99, 111, 110, c.f91095n1, 101, 110, c.f91095n1, c.f91087f1, c.f91095n1, 121, 112, 101, 0, 0, 0, 4, 100, 97, c.f91095n1, 101, 0, 0, 0, 4, 101, c.f91095n1, 97, 103, 0, 0, 0, 6, 101, 120, 112, 101, 99, c.f91095n1, 0, 0, 0, 7, 101, 120, 112, 105, c.f91093l1, 101, c.f91094m1, 0, 0, 0, 4, 102, c.f91093l1, 111, 109, 0, 0, 0, 4, a.f91198h2, 111, c.f91094m1, c.f91095n1, 0, 0, 0, 8, 105, 102, c.f91087f1, 109, 97, c.f91095n1, 99, a.f91198h2, 0, 0, 0, 17, 105, 102, c.f91087f1, 109, 111, 100, 105, 102, 105, 101, 100, c.f91087f1, c.f91094m1, 105, 110, 99, 101, 0, 0, 0, 13, 105, 102, c.f91087f1, 110, 111, 110, 101, c.f91087f1, 109, 97, c.f91095n1, 99, a.f91198h2, 0, 0, 0, 8, 105, 102, c.f91087f1, c.f91093l1, 97, 110, 103, 101, 0, 0, 0, BinaryMemcacheOpcodes.REPLACEQ, 105, 102, c.f91087f1, c.f91096o1, 110, 109, 111, 100, 105, 102, 105, 101, 100, c.f91087f1, c.f91094m1, 105, 110, 99, 101, 0, 0, 0, 13, 108, 97, c.f91094m1, c.f91095n1, c.f91087f1, 109, 111, 100, 105, 102, 105, 101, 100, 0, 0, 0, 8, 108, 111, 99, 97, c.f91095n1, 105, 111, 110, 0, 0, 0, 12, 109, 97, 120, c.f91087f1, 102, 111, c.f91093l1, 119, 97, c.f91093l1, 100, c.f91094m1, 0, 0, 0, 6, 112, c.f91093l1, 97, 103, 109, 97, 0, 0, 0, 18, 112, c.f91093l1, 111, 120, 121, c.f91087f1, 97, c.f91096o1, c.f91095n1, a.f91198h2, 101, 110, c.f91095n1, 105, 99, 97, c.f91095n1, 101, 0, 0, 0, BinaryMemcacheOpcodes.REPLACEQ, 112, c.f91093l1, 111, 120, 121, c.f91087f1, 97, c.f91096o1, c.f91095n1, a.f91198h2, 111, c.f91093l1, 105, 122, 97, c.f91095n1, 105, 111, 110, 0, 0, 0, 5, c.f91093l1, 97, 110, 103, 101, 0, 0, 0, 7, c.f91093l1, 101, 102, 101, c.f91093l1, 101, c.f91093l1, 0, 0, 0, 11, c.f91093l1, 101, c.f91095n1, c.f91093l1, 121, c.f91087f1, 97, 102, c.f91095n1, 101, c.f91093l1, 0, 0, 0, 6, c.f91094m1, 101, c.f91093l1, 118, 101, c.f91093l1, 0, 0, 0, 2, c.f91095n1, 101, 0, 0, 0, 7, c.f91095n1, c.f91093l1, 97, 105, 108, 101, c.f91093l1, 0, 0, 0, 17, c.f91095n1, c.f91093l1, 97, 110, c.f91094m1, 102, 101, c.f91093l1, c.f91087f1, 101, 110, 99, 111, 100, 105, 110, 103, 0, 0, 0, 7, c.f91096o1, 112, 103, c.f91093l1, 97, 100, 101, 0, 0, 0, 10, c.f91096o1, c.f91094m1, 101, c.f91093l1, c.f91087f1, 97, 103, 101, 110, c.f91095n1, 0, 0, 0, 4, 118, 97, c.f91093l1, 121, 0, 0, 0, 3, 118, 105, 97, 0, 0, 0, 7, 119, 97, c.f91093l1, 110, 105, 110, 103, 0, 0, 0, 16, 119, 119, 119, c.f91087f1, 97, c.f91096o1, c.f91095n1, a.f91198h2, 101, 110, c.f91095n1, 105, 99, 97, c.f91095n1, 101, 0, 0, 0, 6, 109, 101, c.f91095n1, a.f91198h2, 111, 100, 0, 0, 0, 3, 103, 101, c.f91095n1, 0, 0, 0, 6, c.f91094m1, c.f91095n1, 97, c.f91095n1, c.f91096o1, c.f91094m1, 0, 0, 0, 6, c.f91090i1, 48, 48, 32, 79, 75, 0, 0, 0, 7, 118, 101, c.f91093l1, c.f91094m1, 105, 111, 110, 0, 0, 0, 8, 72, a.f91202l2, a.f91202l2, 80, c.f91089h1, 49, c.f91088g1, 49, 0, 0, 0, 3, c.f91096o1, c.f91093l1, 108, 0, 0, 0, 6, 112, c.f91096o1, 98, 108, 105, 99, 0, 0, 0, 10, c.f91094m1, 101, c.f91095n1, c.f91087f1, 99, 111, 111, 107, 105, 101, 0, 0, 0, 10, 107, 101, 101, 112, c.f91087f1, 97, 108, 105, 118, 101, 0, 0, 0, 6, 111, c.f91093l1, 105, 103, 105, 110, 49, 48, 48, 49, 48, 49, c.f91090i1, 48, 49, c.f91090i1, 48, c.f91090i1, c.f91090i1, 48, 53, c.f91090i1, 48, 54, 51, 48, 48, 51, 48, c.f91090i1, 51, 48, 51, 51, 48, c.f91091j1, 51, 48, 53, 51, 48, 54, 51, 48, 55, c.f91091j1, 48, c.f91090i1, c.f91091j1, 48, 53, c.f91091j1, 48, 54, c.f91091j1, 48, 55, c.f91091j1, 48, 56, c.f91091j1, 48, 57, c.f91091j1, 49, 48, c.f91091j1, 49, 49, c.f91091j1, 49, c.f91090i1, c.f91091j1, 49, 51, c.f91091j1, 49, c.f91091j1, c.f91091j1, 49, 53, c.f91091j1, 49, 54, c.f91091j1, 49, 55, 53, 48, c.f91090i1, 53, 48, c.f91091j1, 53, 48, 53, c.f91090i1, 48, 51, 32, 78, 111, 110, c.f91087f1, 65, c.f91096o1, c.f91095n1, a.f91198h2, 111, c.f91093l1, 105, c.f91095n1, 97, c.f91095n1, 105, 118, 101, 32, 73, 110, 102, 111, c.f91093l1, 109, 97, c.f91095n1, 105, 111, 110, c.f91090i1, 48, c.f91091j1, 32, 78, 111, 32, 67, 111, 110, c.f91095n1, 101, 110, c.f91095n1, 51, 48, 49, 32, 77, 111, 118, 101, 100, 32, 80, 101, c.f91093l1, 109, 97, 110, 101, 110, c.f91095n1, 108, 121, c.f91091j1, 48, 48, 32, 66, 97, 100, 32, 82, 101, c.f91092k1, c.f91096o1, 101, c.f91094m1, c.f91095n1, c.f91091j1, 48, 49, 32, 85, 110, 97, c.f91096o1, c.f91095n1, a.f91198h2, 111, c.f91093l1, 105, 122, 101, 100, c.f91091j1, 48, 51, 32, 70, 111, c.f91093l1, 98, 105, 100, 100, 101, 110, c.f91091j1, 48, c.f91091j1, 32, 78, 111, c.f91095n1, 32, 70, 111, c.f91096o1, 110, 100, 53, 48, 48, 32, 73, 110, c.f91095n1, 101, c.f91093l1, 110, 97, 108, 32, a.f91201k2, 101, c.f91093l1, 118, 101, c.f91093l1, 32, 69, c.f91093l1, c.f91093l1, 111, c.f91093l1, 53, 48, 49, 32, 78, 111, c.f91095n1, 32, 73, 109, 112, 108, 101, 109, 101, 110, c.f91095n1, 101, 100, 53, 48, 51, 32, a.f91201k2, 101, c.f91093l1, 118, 105, 99, 101, 32, 85, 110, 97, 118, 97, 105, 108, 97, 98, 108, 101, 74, 97, 110, 32, 70, 101, 98, 32, 77, 97, c.f91093l1, 32, 65, 112, c.f91093l1, 32, 77, 97, 121, 32, 74, c.f91096o1, 110, 32, 74, c.f91096o1, 108, 32, 65, c.f91096o1, 103, 32, a.f91201k2, 101, 112, c.f91095n1, 32, 79, 99, c.f91095n1, 32, 78, 111, 118, 32, 68, 101, 99, 32, 48, 48, HttpConstants.COLON, 48, 48, HttpConstants.COLON, 48, 48, 32, 77, 111, 110, HttpConstants.COMMA, 32, a.f91202l2, c.f91096o1, 101, HttpConstants.COMMA, 32, 87, 101, 100, HttpConstants.COMMA, 32, a.f91202l2, a.f91198h2, c.f91096o1, HttpConstants.COMMA, 32, 70, c.f91093l1, 105, HttpConstants.COMMA, 32, a.f91201k2, 97, c.f91095n1, HttpConstants.COMMA, 32, a.f91201k2, c.f91096o1, 110, HttpConstants.COMMA, 32, 71, 77, a.f91202l2, 99, a.f91198h2, c.f91096o1, 110, 107, 101, 100, HttpConstants.COMMA, c.f91095n1, 101, 120, c.f91095n1, c.f91089h1, a.f91198h2, c.f91095n1, 109, 108, HttpConstants.COMMA, 105, 109, 97, 103, 101, c.f91089h1, 112, 110, 103, HttpConstants.COMMA, 105, 109, 97, 103, 101, c.f91089h1, 106, 112, 103, HttpConstants.COMMA, 105, 109, 97, 103, 101, c.f91089h1, 103, 105, 102, HttpConstants.COMMA, 97, 112, 112, 108, 105, 99, 97, c.f91095n1, 105, 111, 110, c.f91089h1, 120, 109, 108, HttpConstants.COMMA, 97, 112, 112, 108, 105, 99, 97, c.f91095n1, 105, 111, 110, c.f91089h1, 120, a.f91198h2, c.f91095n1, 109, 108, c.f91086e1, 120, 109, 108, HttpConstants.COMMA, c.f91095n1, 101, 120, c.f91095n1, c.f91089h1, 112, 108, 97, 105, 110, HttpConstants.COMMA, c.f91095n1, 101, 120, c.f91095n1, c.f91089h1, 106, 97, 118, 97, c.f91094m1, 99, c.f91093l1, 105, 112, c.f91095n1, HttpConstants.COMMA, 112, c.f91096o1, 98, 108, 105, 99, 112, c.f91093l1, 105, 118, 97, c.f91095n1, 101, 109, 97, 120, c.f91087f1, 97, 103, 101, HttpConstants.EQUALS, 103, 122, 105, 112, HttpConstants.COMMA, 100, 101, 102, 108, 97, c.f91095n1, 101, HttpConstants.COMMA, c.f91094m1, 100, 99, a.f91198h2, 99, a.f91198h2, 97, c.f91093l1, c.f91094m1, 101, c.f91095n1, HttpConstants.EQUALS, c.f91096o1, c.f91095n1, 102, c.f91087f1, 56, 99, a.f91198h2, 97, c.f91093l1, c.f91094m1, 101, c.f91095n1, HttpConstants.EQUALS, 105, c.f91094m1, 111, c.f91087f1, 56, 56, 53, 57, c.f91087f1, 49, HttpConstants.COMMA, c.f91096o1, c.f91095n1, 102, c.f91087f1, HttpConstants.COMMA, c.f91085d1, HttpConstants.COMMA, 101, 110, c.f91092k1, HttpConstants.EQUALS, 48, c.f91088g1};
    static final byte SPDY_FLAG_FIN = 1;
    static final byte SPDY_FLAG_UNIDIRECTIONAL = 2;
    static final int SPDY_GOAWAY_FRAME = 7;
    static final int SPDY_HEADERS_FRAME = 8;
    static final int SPDY_HEADER_FLAGS_OFFSET = 4;
    static final int SPDY_HEADER_LENGTH_OFFSET = 5;
    static final int SPDY_HEADER_SIZE = 8;
    static final int SPDY_HEADER_TYPE_OFFSET = 2;
    static final int SPDY_MAX_LENGTH = 16777215;
    static final int SPDY_MAX_NV_LENGTH = 65535;
    static final int SPDY_PING_FRAME = 6;
    static final int SPDY_PUSH_PROMISE_FRAME = 5;
    static final int SPDY_RST_STREAM_FRAME = 3;
    static final int SPDY_SESSION_STREAM_ID = 0;
    static final byte SPDY_SETTINGS_CLEAR = 1;
    static final int SPDY_SETTINGS_FRAME = 4;
    static final int SPDY_SETTINGS_MAX_ID = 16777215;
    static final byte SPDY_SETTINGS_PERSISTED = 2;
    static final byte SPDY_SETTINGS_PERSIST_VALUE = 1;
    static final int SPDY_SYN_REPLY_FRAME = 2;
    static final int SPDY_SYN_STREAM_FRAME = 1;
    static final int SPDY_WINDOW_UPDATE_FRAME = 9;

    private SpdyCodecUtil() {
    }

    static int getSignedInt(ByteBuf byteBuf, int i10) {
        return (byteBuf.getByte(i10 + 3) & 255) | ((byteBuf.getByte(i10) & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((byteBuf.getByte(i10 + 1) & 255) << 16) | ((byteBuf.getByte(i10 + 2) & 255) << 8);
    }

    static int getUnsignedInt(ByteBuf byteBuf, int i10) {
        return (byteBuf.getByte(i10 + 3) & 255) | ((byteBuf.getByte(i10) & n.f92537c) << BinaryMemcacheOpcodes.FLUSHQ) | ((byteBuf.getByte(i10 + 1) & 255) << 16) | ((byteBuf.getByte(i10 + 2) & 255) << 8);
    }

    static int getUnsignedMedium(ByteBuf byteBuf, int i10) {
        return (byteBuf.getByte(i10 + 2) & 255) | ((byteBuf.getByte(i10) & 255) << 16) | ((byteBuf.getByte(i10 + 1) & 255) << 8);
    }

    static int getUnsignedShort(ByteBuf byteBuf, int i10) {
        return (byteBuf.getByte(i10 + 1) & 255) | ((byteBuf.getByte(i10) & 255) << 8);
    }

    static boolean isServerId(int i10) {
        return i10 % 2 == 0;
    }

    static void validateHeaderName(CharSequence charSequence) {
        ObjectUtil.checkNonEmpty(charSequence, "name");
        if (charSequence.length() <= 65535) {
            int i10 = 0;
            while (i10 < charSequence.length()) {
                char charAt = charSequence.charAt(i10);
                if (charAt == 0) {
                    throw new IllegalArgumentException("name contains null character: " + charSequence);
                } else if (charAt >= 'A' && charAt <= 'Z') {
                    throw new IllegalArgumentException("name must be all lower case.");
                } else if (charAt <= 127) {
                    i10++;
                } else {
                    throw new IllegalArgumentException("name contains non-ascii character: " + charSequence);
                }
            }
            return;
        }
        throw new IllegalArgumentException("name exceeds allowable length: " + charSequence);
    }

    static void validateHeaderValue(CharSequence charSequence) {
        ObjectUtil.checkNotNull(charSequence, "value");
        int i10 = 0;
        while (i10 < charSequence.length()) {
            if (charSequence.charAt(i10) != 0) {
                i10++;
            } else {
                throw new IllegalArgumentException("value contains null character");
            }
        }
    }
}
