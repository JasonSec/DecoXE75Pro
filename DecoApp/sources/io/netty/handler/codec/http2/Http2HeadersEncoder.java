package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

public interface Http2HeadersEncoder {
    public static final SensitivityDetector ALWAYS_SENSITIVE = new SensitivityDetector() {
        public boolean isSensitive(CharSequence charSequence, CharSequence charSequence2) {
            return true;
        }
    };
    public static final SensitivityDetector NEVER_SENSITIVE = new SensitivityDetector() {
        public boolean isSensitive(CharSequence charSequence, CharSequence charSequence2) {
            return false;
        }
    };

    public interface Configuration {
        long maxHeaderListSize();

        void maxHeaderListSize(long j10) throws Http2Exception;

        long maxHeaderTableSize();

        void maxHeaderTableSize(long j10) throws Http2Exception;
    }

    public interface SensitivityDetector {
        boolean isSensitive(CharSequence charSequence, CharSequence charSequence2);
    }

    Configuration configuration();

    void encodeHeaders(int i10, Http2Headers http2Headers, ByteBuf byteBuf) throws Http2Exception;
}
