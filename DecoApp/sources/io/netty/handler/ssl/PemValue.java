package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;

class PemValue extends AbstractReferenceCounted implements PemEncoded {
    private final ByteBuf content;
    private final boolean sensitive;

    PemValue(ByteBuf byteBuf, boolean z10) {
        this.content = (ByteBuf) ObjectUtil.checkNotNull(byteBuf, "content");
        this.sensitive = z10;
    }

    public ByteBuf content() {
        int refCnt = refCnt();
        if (refCnt > 0) {
            return this.content;
        }
        throw new IllegalReferenceCountException(refCnt);
    }

    public PemValue copy() {
        return replace(this.content.copy());
    }

    /* access modifiers changed from: protected */
    public void deallocate() {
        if (this.sensitive) {
            SslUtils.zeroout(this.content);
        }
        this.content.release();
    }

    public PemValue duplicate() {
        return replace(this.content.duplicate());
    }

    public boolean isSensitive() {
        return this.sensitive;
    }

    public PemValue replace(ByteBuf byteBuf) {
        return new PemValue(byteBuf, this.sensitive);
    }

    public PemValue retain() {
        return (PemValue) super.retain();
    }

    public PemValue retain(int i10) {
        return (PemValue) super.retain(i10);
    }

    public PemValue retainedDuplicate() {
        return replace(this.content.retainedDuplicate());
    }

    public PemValue touch() {
        return (PemValue) super.touch();
    }

    public PemValue touch(Object obj) {
        this.content.touch(obj);
        return this;
    }
}
