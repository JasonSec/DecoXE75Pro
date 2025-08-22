package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.CompositeByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;

public final class CoalescingBufferQueue extends AbstractCoalescingBufferQueue {
    private final Channel channel;

    public CoalescingBufferQueue(Channel channel2) {
        this(channel2, 4);
    }

    public CoalescingBufferQueue(Channel channel2, int i10) {
        this(channel2, i10, false);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoalescingBufferQueue(Channel channel2, int i10, boolean z10) {
        super(z10 ? channel2 : null, i10);
        this.channel = (Channel) ObjectUtil.checkNotNull(channel2, "channel");
    }

    /* access modifiers changed from: protected */
    public ByteBuf compose(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, ByteBuf byteBuf2) {
        if (!(byteBuf instanceof CompositeByteBuf)) {
            return composeIntoComposite(byteBufAllocator, byteBuf, byteBuf2);
        }
        CompositeByteBuf compositeByteBuf = (CompositeByteBuf) byteBuf;
        compositeByteBuf.addComponent(true, byteBuf2);
        return compositeByteBuf;
    }

    public void releaseAndFailAll(Throwable th2) {
        releaseAndFailAll(this.channel, th2);
    }

    public ByteBuf remove(int i10, ChannelPromise channelPromise) {
        return remove(this.channel.alloc(), i10, channelPromise);
    }

    /* access modifiers changed from: protected */
    public ByteBuf removeEmptyValue() {
        return Unpooled.EMPTY_BUFFER;
    }
}
