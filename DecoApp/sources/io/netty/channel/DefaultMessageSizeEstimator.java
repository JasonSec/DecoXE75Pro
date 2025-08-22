package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.MessageSizeEstimator;
import io.netty.util.internal.ObjectUtil;

public final class DefaultMessageSizeEstimator implements MessageSizeEstimator {
    public static final MessageSizeEstimator DEFAULT = new DefaultMessageSizeEstimator(8);
    private final MessageSizeEstimator.Handle handle;

    private static final class HandleImpl implements MessageSizeEstimator.Handle {
        private final int unknownSize;

        private HandleImpl(int i10) {
            this.unknownSize = i10;
        }

        public int size(Object obj) {
            ByteBuf content;
            if (obj instanceof ByteBuf) {
                content = (ByteBuf) obj;
            } else if (obj instanceof ByteBufHolder) {
                content = ((ByteBufHolder) obj).content();
            } else if (obj instanceof FileRegion) {
                return 0;
            } else {
                return this.unknownSize;
            }
            return content.readableBytes();
        }
    }

    public DefaultMessageSizeEstimator(int i10) {
        ObjectUtil.checkPositiveOrZero(i10, "unknownSize");
        this.handle = new HandleImpl(i10);
    }

    public MessageSizeEstimator.Handle newHandle() {
        return this.handle;
    }
}
