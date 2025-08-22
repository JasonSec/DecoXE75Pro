package com.tplink.tls.server;

import com.tplink.tls.codec.tslp.bo.TslpResponse;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToMessageEncoder;
import java.util.List;

public class e extends MessageToMessageEncoder<TslpResponse> {
    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void encode(ChannelHandlerContext channelHandlerContext, TslpResponse tslpResponse, List<Object> list) throws Exception {
        list.add(tslpResponse.buildPacket());
    }
}
