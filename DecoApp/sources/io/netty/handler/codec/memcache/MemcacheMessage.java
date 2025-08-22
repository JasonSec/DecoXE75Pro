package io.netty.handler.codec.memcache;

import io.netty.util.ReferenceCounted;

public interface MemcacheMessage extends a, ReferenceCounted {
    MemcacheMessage retain();

    MemcacheMessage retain(int i10);

    MemcacheMessage touch();

    MemcacheMessage touch(Object obj);
}
