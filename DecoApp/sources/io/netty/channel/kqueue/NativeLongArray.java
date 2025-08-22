package io.netty.channel.kqueue;

import io.netty.channel.unix.Buffer;
import io.netty.channel.unix.Limits;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

final class NativeLongArray {
    private int capacity;
    private ByteBuffer memory;
    private long memoryAddress;
    private int size;

    NativeLongArray(int i10) {
        this.capacity = ObjectUtil.checkPositive(i10, "capacity");
        ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i10));
        this.memory = allocateDirectWithNativeOrder;
        this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
    }

    private static int calculateBufferCapacity(int i10) {
        return i10 * Limits.SIZEOF_JLONG;
    }

    private static int idx(int i10) {
        return i10 * Limits.SIZEOF_JLONG;
    }

    private long memoryOffset(int i10) {
        return this.memoryAddress + ((long) idx(i10));
    }

    private void reallocIfNeeded() {
        int i10 = this.size;
        int i11 = this.capacity;
        if (i10 == i11) {
            int i12 = i11 <= 65536 ? i11 << 1 : (i11 + i11) >> 1;
            ByteBuffer allocateDirectWithNativeOrder = Buffer.allocateDirectWithNativeOrder(calculateBufferCapacity(i12));
            this.memory.position(0).limit(this.size);
            allocateDirectWithNativeOrder.put(this.memory);
            allocateDirectWithNativeOrder.position(0);
            Buffer.free(this.memory);
            this.memory = allocateDirectWithNativeOrder;
            this.memoryAddress = Buffer.memoryAddress(allocateDirectWithNativeOrder);
            this.capacity = i12;
        }
    }

    /* access modifiers changed from: package-private */
    public void add(long j10) {
        reallocIfNeeded();
        if (PlatformDependent.hasUnsafe()) {
            PlatformDependent.putLong(memoryOffset(this.size), j10);
        } else {
            this.memory.putLong(idx(this.size), j10);
        }
        this.size++;
    }

    /* access modifiers changed from: package-private */
    public void clear() {
        this.size = 0;
    }

    /* access modifiers changed from: package-private */
    public void free() {
        Buffer.free(this.memory);
        this.memoryAddress = 0;
    }

    /* access modifiers changed from: package-private */
    public boolean isEmpty() {
        return this.size == 0;
    }

    /* access modifiers changed from: package-private */
    public long memoryAddress() {
        return this.memoryAddress;
    }

    /* access modifiers changed from: package-private */
    public long memoryAddressEnd() {
        return memoryOffset(this.size);
    }

    /* access modifiers changed from: package-private */
    public int size() {
        return this.size;
    }

    public String toString() {
        return "memoryAddress: " + this.memoryAddress + " capacity: " + this.capacity + " size: " + this.size;
    }
}
