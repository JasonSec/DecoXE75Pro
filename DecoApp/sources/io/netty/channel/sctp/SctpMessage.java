package io.netty.channel.sctp;

import com.sun.nio.sctp.MessageInfo;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.util.internal.ObjectUtil;

public final class SctpMessage extends DefaultByteBufHolder {
    private final MessageInfo msgInfo;
    private final int protocolIdentifier;
    private final int streamIdentifier;
    private final boolean unordered;

    public SctpMessage(int i10, int i11, ByteBuf byteBuf) {
        this(i10, i11, false, byteBuf);
    }

    public SctpMessage(int i10, int i11, boolean z10, ByteBuf byteBuf) {
        super(byteBuf);
        this.protocolIdentifier = i10;
        this.streamIdentifier = i11;
        this.unordered = z10;
        this.msgInfo = null;
    }

    public SctpMessage(MessageInfo messageInfo, ByteBuf byteBuf) {
        super(byteBuf);
        this.msgInfo = (MessageInfo) ObjectUtil.checkNotNull(messageInfo, "msgInfo");
        this.streamIdentifier = messageInfo.streamNumber();
        this.protocolIdentifier = messageInfo.payloadProtocolID();
        this.unordered = messageInfo.isUnordered();
    }

    public SctpMessage copy() {
        return (SctpMessage) super.copy();
    }

    public SctpMessage duplicate() {
        return (SctpMessage) super.duplicate();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SctpMessage.class != obj.getClass()) {
            return false;
        }
        SctpMessage sctpMessage = (SctpMessage) obj;
        if (this.protocolIdentifier == sctpMessage.protocolIdentifier && this.streamIdentifier == sctpMessage.streamIdentifier && this.unordered == sctpMessage.unordered) {
            return content().equals(sctpMessage.content());
        }
        return false;
    }

    public int hashCode() {
        return (((((this.streamIdentifier * 31) + this.protocolIdentifier) * 31) + (this.unordered ? 1231 : 1237)) * 31) + content().hashCode();
    }

    public boolean isComplete() {
        MessageInfo messageInfo = this.msgInfo;
        if (messageInfo != null) {
            return messageInfo.isComplete();
        }
        return true;
    }

    public boolean isUnordered() {
        return this.unordered;
    }

    public MessageInfo messageInfo() {
        return this.msgInfo;
    }

    public int protocolIdentifier() {
        return this.protocolIdentifier;
    }

    public SctpMessage replace(ByteBuf byteBuf) {
        MessageInfo messageInfo = this.msgInfo;
        return messageInfo == null ? new SctpMessage(this.protocolIdentifier, this.streamIdentifier, this.unordered, byteBuf) : new SctpMessage(messageInfo, byteBuf);
    }

    public SctpMessage retain() {
        super.retain();
        return this;
    }

    public SctpMessage retain(int i10) {
        super.retain(i10);
        return this;
    }

    public SctpMessage retainedDuplicate() {
        return (SctpMessage) super.retainedDuplicate();
    }

    public int streamIdentifier() {
        return this.streamIdentifier;
    }

    public String toString() {
        return "SctpFrame{streamIdentifier=" + this.streamIdentifier + ", protocolIdentifier=" + this.protocolIdentifier + ", unordered=" + this.unordered + ", data=" + contentToString() + '}';
    }

    public SctpMessage touch() {
        super.touch();
        return this;
    }

    public SctpMessage touch(Object obj) {
        super.touch(obj);
        return this;
    }
}
