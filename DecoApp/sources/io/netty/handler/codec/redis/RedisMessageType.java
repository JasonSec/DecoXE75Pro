package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.http.HttpConstants;
import jcifs.internal.smb1.c;

public enum RedisMessageType {
    INLINE_COMMAND((String) null, true),
    SIMPLE_STRING(Byte.valueOf(c.f91086e1), true),
    ERROR(Byte.valueOf(c.f91087f1), true),
    INTEGER(Byte.valueOf(HttpConstants.COLON), true),
    BULK_STRING((byte) 36, false),
    ARRAY_HEADER(Byte.valueOf(c.f91085d1), false);
    
    private final boolean inline;
    private final Byte value;

    private RedisMessageType(Byte b10, boolean z10) {
        this.value = b10;
        this.inline = z10;
    }

    public static RedisMessageType readFrom(ByteBuf byteBuf, boolean z10) {
        int readerIndex = byteBuf.readerIndex();
        RedisMessageType valueOf = valueOf(byteBuf.readByte());
        if (valueOf == INLINE_COMMAND) {
            if (z10) {
                byteBuf.readerIndex(readerIndex);
            } else {
                throw new RedisCodecException("Decoding of inline commands is disabled");
            }
        }
        return valueOf;
    }

    private static RedisMessageType valueOf(byte b10) {
        return b10 != 36 ? b10 != 45 ? b10 != 58 ? b10 != 42 ? b10 != 43 ? INLINE_COMMAND : SIMPLE_STRING : ARRAY_HEADER : INTEGER : ERROR : BULK_STRING;
    }

    public boolean isInline() {
        return this.inline;
    }

    public int length() {
        return this.value != null ? 1 : 0;
    }

    public void writeTo(ByteBuf byteBuf) {
        Byte b10 = this.value;
        if (b10 != null) {
            byteBuf.writeByte(b10.byteValue());
        }
    }
}
