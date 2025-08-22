package com.tplink.ssh2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class n extends MessageToByteEncoder<byte[]> {
    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void encode(ChannelHandlerContext channelHandlerContext, byte[] bArr, ByteBuf byteBuf) throws Exception {
        if (bArr != null) {
            ByteBuf ioBuffer = ByteBufAllocator.DEFAULT.ioBuffer(bArr.length);
            ioBuffer.writeBytes(bArr);
            byteBuf.writeBytes(ioBuffer);
        }
    }
}
