package io.netty.buffer;

import io.netty.util.ByteProcessor;

@Deprecated
public interface ByteBufProcessor extends ByteProcessor {
    @Deprecated
    public static final ByteBufProcessor FIND_CR = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 != 13;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_CRLF = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return (b10 == 13 || b10 == 10) ? false : true;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_LF = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 != 10;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_LINEAR_WHITESPACE = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return (b10 == 32 || b10 == 9) ? false : true;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NON_CR = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 == 13;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NON_CRLF = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 == 13 || b10 == 10;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NON_LF = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 == 10;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NON_LINEAR_WHITESPACE = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 == 32 || b10 == 9;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NON_NUL = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 == 0;
        }
    };
    @Deprecated
    public static final ByteBufProcessor FIND_NUL = new ByteBufProcessor() {
        public boolean process(byte b10) throws Exception {
            return b10 != 0;
        }
    };
}
