package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.memcache.MemcacheMessage;

public interface BinaryMemcacheMessage extends MemcacheMessage {
    long cas();

    byte dataType();

    ByteBuf extras();

    byte extrasLength();

    ByteBuf key();

    short keyLength();

    byte magic();

    int opaque();

    byte opcode();

    BinaryMemcacheMessage retain();

    BinaryMemcacheMessage retain(int i10);

    BinaryMemcacheMessage setCas(long j10);

    BinaryMemcacheMessage setDataType(byte b10);

    BinaryMemcacheMessage setExtras(ByteBuf byteBuf);

    BinaryMemcacheMessage setKey(ByteBuf byteBuf);

    BinaryMemcacheMessage setMagic(byte b10);

    BinaryMemcacheMessage setOpaque(int i10);

    BinaryMemcacheMessage setOpcode(byte b10);

    BinaryMemcacheMessage setTotalBodyLength(int i10);

    int totalBodyLength();

    BinaryMemcacheMessage touch();

    BinaryMemcacheMessage touch(Object obj);
}
