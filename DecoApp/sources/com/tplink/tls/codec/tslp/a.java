package com.tplink.tls.codec.tslp;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

public class a extends ByteToMessageDecoder {
    /* access modifiers changed from: protected */
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        while (byteBuf.isReadable() && byteBuf.readableBytes() >= 24) {
            ve.a aVar = new ve.a(byteBuf);
            if (aVar.A()) {
                list.add(aVar);
            } else {
                return;
            }
        }
    }
}
