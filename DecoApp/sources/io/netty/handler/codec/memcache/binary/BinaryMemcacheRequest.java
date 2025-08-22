package io.netty.handler.codec.memcache.binary;

public interface BinaryMemcacheRequest extends BinaryMemcacheMessage {
    short reserved();

    BinaryMemcacheRequest retain();

    BinaryMemcacheRequest retain(int i10);

    BinaryMemcacheRequest setReserved(short s10);

    BinaryMemcacheRequest touch();

    BinaryMemcacheRequest touch(Object obj);
}
