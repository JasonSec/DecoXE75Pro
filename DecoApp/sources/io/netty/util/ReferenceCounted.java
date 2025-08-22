package io.netty.util;

public interface ReferenceCounted {
    int refCnt();

    boolean release();

    boolean release(int i10);

    ReferenceCounted retain();

    ReferenceCounted retain(int i10);

    ReferenceCounted touch();

    ReferenceCounted touch(Object obj);
}
