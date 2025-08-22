package io.netty.handler.codec.memcache.binary;

public interface BinaryMemcacheResponse extends BinaryMemcacheMessage {
    BinaryMemcacheResponse retain();

    BinaryMemcacheResponse retain(int i10);

    BinaryMemcacheResponse setStatus(short s10);

    short status();

    BinaryMemcacheResponse touch();

    BinaryMemcacheResponse touch(Object obj);
}
