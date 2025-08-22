package io.netty.util;

import io.netty.handler.codec.http.HttpConstants;

public interface ByteProcessor {
    public static final ByteProcessor FIND_ASCII_SPACE = new IndexOfProcessor((byte) 32);
    public static final ByteProcessor FIND_COMMA = new IndexOfProcessor(HttpConstants.COMMA);
    public static final ByteProcessor FIND_CR = new IndexOfProcessor((byte) 13);
    public static final ByteProcessor FIND_CRLF = new ByteProcessor() {
        public boolean process(byte b10) {
            return (b10 == 13 || b10 == 10) ? false : true;
        }
    };
    public static final ByteProcessor FIND_LF = new IndexOfProcessor((byte) 10);
    public static final ByteProcessor FIND_LINEAR_WHITESPACE = new ByteProcessor() {
        public boolean process(byte b10) {
            return (b10 == 32 || b10 == 9) ? false : true;
        }
    };
    public static final ByteProcessor FIND_NON_CR = new IndexNotOfProcessor((byte) 13);
    public static final ByteProcessor FIND_NON_CRLF = new ByteProcessor() {
        public boolean process(byte b10) {
            return b10 == 13 || b10 == 10;
        }
    };
    public static final ByteProcessor FIND_NON_LF = new IndexNotOfProcessor((byte) 10);
    public static final ByteProcessor FIND_NON_LINEAR_WHITESPACE = new ByteProcessor() {
        public boolean process(byte b10) {
            return b10 == 32 || b10 == 9;
        }
    };
    public static final ByteProcessor FIND_NON_NUL = new IndexNotOfProcessor((byte) 0);
    public static final ByteProcessor FIND_NUL = new IndexOfProcessor((byte) 0);
    public static final ByteProcessor FIND_SEMI_COLON = new IndexOfProcessor(HttpConstants.SEMICOLON);

    public static class IndexNotOfProcessor implements ByteProcessor {
        private final byte byteToNotFind;

        public IndexNotOfProcessor(byte b10) {
            this.byteToNotFind = b10;
        }

        public boolean process(byte b10) {
            return b10 == this.byteToNotFind;
        }
    }

    public static class IndexOfProcessor implements ByteProcessor {
        private final byte byteToFind;

        public IndexOfProcessor(byte b10) {
            this.byteToFind = b10;
        }

        public boolean process(byte b10) {
            return b10 != this.byteToFind;
        }
    }

    boolean process(byte b10) throws Exception;
}
