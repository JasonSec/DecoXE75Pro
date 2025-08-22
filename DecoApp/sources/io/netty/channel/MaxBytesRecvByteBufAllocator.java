package io.netty.channel;

import java.util.Map;

public interface MaxBytesRecvByteBufAllocator extends RecvByteBufAllocator {
    int maxBytesPerIndividualRead();

    MaxBytesRecvByteBufAllocator maxBytesPerIndividualRead(int i10);

    int maxBytesPerRead();

    MaxBytesRecvByteBufAllocator maxBytesPerRead(int i10);

    MaxBytesRecvByteBufAllocator maxBytesPerReadPair(int i10, int i11);

    Map.Entry<Integer, Integer> maxBytesPerReadPair();
}
