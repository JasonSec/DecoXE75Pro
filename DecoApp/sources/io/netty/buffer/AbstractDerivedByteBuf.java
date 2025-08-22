package io.netty.buffer;

import java.nio.ByteBuffer;

@Deprecated
public abstract class AbstractDerivedByteBuf extends AbstractByteBuf {
    protected AbstractDerivedByteBuf(int i10) {
        super(i10);
    }

    public ByteBuffer internalNioBuffer(int i10, int i11) {
        return nioBuffer(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public final boolean isAccessible() {
        return isAccessible0();
    }

    /* access modifiers changed from: package-private */
    public boolean isAccessible0() {
        return unwrap().isAccessible();
    }

    public boolean isContiguous() {
        return unwrap().isContiguous();
    }

    public boolean isReadOnly() {
        return unwrap().isReadOnly();
    }

    public ByteBuffer nioBuffer(int i10, int i11) {
        return unwrap().nioBuffer(i10, i11);
    }

    public final int refCnt() {
        return refCnt0();
    }

    /* access modifiers changed from: package-private */
    public int refCnt0() {
        return unwrap().refCnt();
    }

    public final boolean release() {
        return release0();
    }

    public final boolean release(int i10) {
        return release0(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean release0() {
        return unwrap().release();
    }

    /* access modifiers changed from: package-private */
    public boolean release0(int i10) {
        return unwrap().release(i10);
    }

    public final ByteBuf retain() {
        return retain0();
    }

    public final ByteBuf retain(int i10) {
        return retain0(i10);
    }

    /* access modifiers changed from: package-private */
    public ByteBuf retain0() {
        unwrap().retain();
        return this;
    }

    /* access modifiers changed from: package-private */
    public ByteBuf retain0(int i10) {
        unwrap().retain(i10);
        return this;
    }

    public final ByteBuf touch() {
        return touch0();
    }

    public final ByteBuf touch(Object obj) {
        return touch0(obj);
    }

    /* access modifiers changed from: package-private */
    public ByteBuf touch0() {
        unwrap().touch();
        return this;
    }

    /* access modifiers changed from: package-private */
    public ByteBuf touch0(Object obj) {
        unwrap().touch(obj);
        return this;
    }
}
