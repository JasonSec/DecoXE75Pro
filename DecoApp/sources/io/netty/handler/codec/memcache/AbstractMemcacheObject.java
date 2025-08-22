package io.netty.handler.codec.memcache;

import io.netty.handler.codec.DecoderResult;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.internal.ObjectUtil;

public abstract class AbstractMemcacheObject extends AbstractReferenceCounted implements a {
    private DecoderResult decoderResult = DecoderResult.SUCCESS;

    protected AbstractMemcacheObject() {
    }

    public DecoderResult decoderResult() {
        return this.decoderResult;
    }

    public void setDecoderResult(DecoderResult decoderResult2) {
        this.decoderResult = (DecoderResult) ObjectUtil.checkNotNull(decoderResult2, "DecoderResult should not be null.");
    }
}
