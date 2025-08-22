package com.tplink.tls.session;

import com.tplink.nbu.bean.provider.DeviceBindStatusResult;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.logging.ByteBufFormat;
import io.netty.util.internal.StringUtil;
import java.net.SocketAddress;
import kl.a;

class f extends ChannelDuplexHandler {

    /* renamed from: b  reason: collision with root package name */
    private static final String f57755b = "TlaLogHandler";

    /* renamed from: a  reason: collision with root package name */
    private final ByteBufFormat f57756a = ByteBufFormat.HEX_DUMP;

    private String formatByteBuf(ChannelHandlerContext channelHandlerContext, String str, ByteBuf byteBuf) {
        String obj = channelHandlerContext.channel().toString();
        int readableBytes = byteBuf.readableBytes();
        int i10 = 1;
        if (readableBytes == 0) {
            StringBuilder sb2 = new StringBuilder(obj.length() + 1 + str.length() + 4);
            sb2.append(obj);
            sb2.append(' ');
            sb2.append(str);
            sb2.append(": 0B");
            return sb2.toString();
        }
        int length = obj.length() + 1 + str.length() + 2 + 10 + 1;
        ByteBufFormat byteBufFormat = this.f57756a;
        ByteBufFormat byteBufFormat2 = ByteBufFormat.HEX_DUMP;
        if (byteBufFormat == byteBufFormat2) {
            int i11 = readableBytes / 16;
            if (readableBytes % 15 == 0) {
                i10 = 0;
            }
            length += ((i11 + i10 + 4) * 80) + 2;
        }
        StringBuilder sb3 = new StringBuilder(length);
        sb3.append(obj);
        sb3.append(' ');
        sb3.append(str);
        sb3.append(a.f87086c);
        sb3.append(readableBytes);
        sb3.append('B');
        if (this.f57756a == byteBufFormat2) {
            sb3.append(StringUtil.NEWLINE);
            ByteBufUtil.appendPrettyHexDump(sb3, byteBuf);
        }
        return sb3.toString();
    }

    private String formatByteBufHolder(ChannelHandlerContext channelHandlerContext, String str, ByteBufHolder byteBufHolder) {
        String obj = channelHandlerContext.channel().toString();
        String obj2 = byteBufHolder.toString();
        ByteBuf content = byteBufHolder.content();
        int readableBytes = content.readableBytes();
        int i10 = 1;
        if (readableBytes == 0) {
            StringBuilder sb2 = new StringBuilder(obj.length() + 1 + str.length() + 2 + obj2.length() + 4);
            sb2.append(obj);
            sb2.append(' ');
            sb2.append(str);
            sb2.append(", ");
            sb2.append(obj2);
            sb2.append(", 0B");
            return sb2.toString();
        }
        int length = obj.length() + 1 + str.length() + 2 + obj2.length() + 2 + 10 + 1;
        ByteBufFormat byteBufFormat = this.f57756a;
        ByteBufFormat byteBufFormat2 = ByteBufFormat.HEX_DUMP;
        if (byteBufFormat == byteBufFormat2) {
            int i11 = readableBytes / 16;
            if (readableBytes % 15 == 0) {
                i10 = 0;
            }
            length += ((i11 + i10 + 4) * 80) + 2;
        }
        StringBuilder sb3 = new StringBuilder(length);
        sb3.append(obj);
        sb3.append(' ');
        sb3.append(str);
        sb3.append(a.f87086c);
        sb3.append(obj2);
        sb3.append(", ");
        sb3.append(readableBytes);
        sb3.append('B');
        if (this.f57756a == byteBufFormat2) {
            sb3.append(StringUtil.NEWLINE);
            ByteBufUtil.appendPrettyHexDump(sb3, content);
        }
        return sb3.toString();
    }

    private static String formatSimple(ChannelHandlerContext channelHandlerContext, String str, Object obj) {
        String obj2 = channelHandlerContext.channel().toString();
        String valueOf = String.valueOf(obj);
        StringBuilder sb2 = new StringBuilder(obj2.length() + 1 + str.length() + 2 + valueOf.length());
        sb2.append(obj2);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(a.f87086c);
        sb2.append(valueOf);
        return sb2.toString();
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, DeviceBindStatusResult.DeviceBindStatus.BIND, socketAddress));
        }
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "ACTIVE"));
        }
        channelHandlerContext.fireChannelActive();
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "INACTIVE"));
        }
        channelHandlerContext.fireChannelInactive();
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (g.a(0)) {
            g.b(0, f57755b, format(channelHandlerContext, "READ", obj));
        }
        channelHandlerContext.fireChannelRead(obj);
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "READ COMPLETE"));
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "REGISTERED"));
        }
        channelHandlerContext.fireChannelRegistered();
    }

    public void channelUnregistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "UNREGISTERED"));
        }
        channelHandlerContext.fireChannelUnregistered();
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "WRITABILITY CHANGED"));
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "CLOSE"));
        }
        channelHandlerContext.close(channelPromise);
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "CONNECT", socketAddress, socketAddress2));
        }
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "DEREGISTER"));
        }
        channelHandlerContext.deregister(channelPromise);
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "DISCONNECT"));
        }
        channelHandlerContext.disconnect(channelPromise);
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th2) throws Exception {
        if (g.a(0)) {
            g.b(0, f57755b, format(channelHandlerContext, "EXCEPTION", th2));
        }
        channelHandlerContext.fireExceptionCaught(th2);
    }

    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "FLUSH"));
        }
        channelHandlerContext.flush();
    }

    /* access modifiers changed from: protected */
    public String format(ChannelHandlerContext channelHandlerContext, String str) {
        String obj = channelHandlerContext.channel().toString();
        StringBuilder sb2 = new StringBuilder(obj.length() + 1 + str.length());
        sb2.append(obj);
        sb2.append(' ');
        sb2.append(str);
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    public String format(ChannelHandlerContext channelHandlerContext, String str, Object obj) {
        return obj instanceof ByteBuf ? formatByteBuf(channelHandlerContext, str, (ByteBuf) obj) : obj instanceof ByteBufHolder ? formatByteBufHolder(channelHandlerContext, str, (ByteBufHolder) obj) : formatSimple(channelHandlerContext, str, obj);
    }

    /* access modifiers changed from: protected */
    public String format(ChannelHandlerContext channelHandlerContext, String str, Object obj, Object obj2) {
        if (obj2 == null) {
            return formatSimple(channelHandlerContext, str, obj);
        }
        String obj3 = channelHandlerContext.channel().toString();
        String valueOf = String.valueOf(obj);
        String obj4 = obj2.toString();
        StringBuilder sb2 = new StringBuilder(obj3.length() + 1 + str.length() + 2 + valueOf.length() + 2 + obj4.length());
        sb2.append(obj3);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(a.f87086c);
        sb2.append(valueOf);
        sb2.append(", ");
        sb2.append(obj4);
        return sb2.toString();
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (g.a(1)) {
            g.b(1, f57755b, format(channelHandlerContext, "USER_EVENT", obj));
        }
        channelHandlerContext.fireUserEventTriggered(obj);
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        if (g.a(0)) {
            g.b(0, f57755b, format(channelHandlerContext, "WRITE", obj));
        }
        channelHandlerContext.write(obj, channelPromise);
    }
}
