package io.netty.channel.epoll;

import io.netty.channel.unix.Buffer;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

public final class EpollEventArray {
    private static final int EPOLL_DATA_OFFSET = Native.offsetofEpollData();
    private static final int EPOLL_EVENT_SIZE = Native.sizeofEpollEvent();
    private int length;
    private ByteBuffer memory;
    private long memoryAddress;

    EpollEventArray(int i10) {
        if (i10 >= 1) {
            this.length = i10;
            ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i10));
            this.memory = allocateDirectWithNativeOrder;
            this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
            return;
        }
        throw new IllegalArgumentException("length must be >= 1 but was " + i10);
    }

    private static int calculateBufferCapacity(int i10) {
        return i10 * EPOLL_EVENT_SIZE;
    }

    private int getInt(int i10, int i11) {
        if (!PlatformDependent.hasUnsafe()) {
            return this.memory.getInt((i10 * EPOLL_EVENT_SIZE) + i11);
        }
        return PlatformDependent.getInt(this.memoryAddress + (((long) i10) * ((long) EPOLL_EVENT_SIZE)) + ((long) i11));
    }

    /* access modifiers changed from: package-private */
    public int events(int i10) {
        return getInt(i10, 0);
    }

    /* access modifiers changed from: package-private */
    public int fd(int i10) {
        return getInt(i10, EPOLL_DATA_OFFSET);
    }

    /* access modifiers changed from: package-private */
    public void free() {
        Buffer.free(this.memory);
        this.memoryAddress = 0;
    }

    /* access modifiers changed from: package-private */
    public void increase() {
        int i10 = this.length << 1;
        this.length = i10;
        ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i10));
        Buffer.free(this.memory);
        this.memory = allocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
    }

    /* access modifiers changed from: package-private */
    public int length() {
        return this.length;
    }

    /* access modifiers changed from: package-private */
    public long memoryAddress() {
        return this.memoryAddress;
    }
}
