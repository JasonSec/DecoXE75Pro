package io.netty.handler.codec.socks;

import io.netty.handler.codec.ReplayingDecoder;

public class SocksInitRequestDecoder extends ReplayingDecoder<State> {

    /* renamed from: io.netty.handler.codec.socks.SocksInitRequestDecoder$1  reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.netty.handler.codec.socks.SocksInitRequestDecoder$State[] r0 = io.netty.handler.codec.socks.SocksInitRequestDecoder.State.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State = r0
                io.netty.handler.codec.socks.SocksInitRequestDecoder$State r1 = io.netty.handler.codec.socks.SocksInitRequestDecoder.State.CHECK_PROTOCOL_VERSION     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State     // Catch:{ NoSuchFieldError -> 0x001d }
                io.netty.handler.codec.socks.SocksInitRequestDecoder$State r1 = io.netty.handler.codec.socks.SocksInitRequestDecoder.State.READ_AUTH_SCHEMES     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.socks.SocksInitRequestDecoder.AnonymousClass1.<clinit>():void");
        }
    }

    public enum State {
        CHECK_PROTOCOL_VERSION,
        READ_AUTH_SCHEMES
    }

    public SocksInitRequestDecoder() {
        super(State.CHECK_PROTOCOL_VERSION);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void decode(io.netty.channel.ChannelHandlerContext r5, io.netty.buffer.ByteBuf r6, java.util.List<java.lang.Object> r7) throws java.lang.Exception {
        /*
            r4 = this;
            int[] r0 = io.netty.handler.codec.socks.SocksInitRequestDecoder.AnonymousClass1.$SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State
            java.lang.Object r1 = r4.state()
            io.netty.handler.codec.socks.SocksInitRequestDecoder$State r1 = (io.netty.handler.codec.socks.SocksInitRequestDecoder.State) r1
            int r1 = r1.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L_0x001b
            r1 = 2
            if (r0 != r1) goto L_0x0015
            goto L_0x0032
        L_0x0015:
            java.lang.Error r5 = new java.lang.Error
            r5.<init>()
            throw r5
        L_0x001b:
            byte r0 = r6.readByte()
            io.netty.handler.codec.socks.SocksProtocolVersion r1 = io.netty.handler.codec.socks.SocksProtocolVersion.SOCKS5
            byte r1 = r1.byteValue()
            if (r0 == r1) goto L_0x002d
            io.netty.handler.codec.socks.SocksRequest r6 = io.netty.handler.codec.socks.SocksCommonUtils.UNKNOWN_SOCKS_REQUEST
        L_0x0029:
            r7.add(r6)
            goto L_0x0058
        L_0x002d:
            io.netty.handler.codec.socks.SocksInitRequestDecoder$State r0 = io.netty.handler.codec.socks.SocksInitRequestDecoder.State.READ_AUTH_SCHEMES
            r4.checkpoint(r0)
        L_0x0032:
            byte r0 = r6.readByte()
            if (r0 <= 0) goto L_0x004e
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r0)
            r2 = 0
        L_0x003e:
            if (r2 >= r0) goto L_0x0052
            byte r3 = r6.readByte()
            io.netty.handler.codec.socks.SocksAuthScheme r3 = io.netty.handler.codec.socks.SocksAuthScheme.valueOf((byte) r3)
            r1.add(r3)
            int r2 = r2 + 1
            goto L_0x003e
        L_0x004e:
            java.util.List r1 = java.util.Collections.emptyList()
        L_0x0052:
            io.netty.handler.codec.socks.SocksInitRequest r6 = new io.netty.handler.codec.socks.SocksInitRequest
            r6.<init>(r1)
            goto L_0x0029
        L_0x0058:
            io.netty.channel.ChannelPipeline r5 = r5.pipeline()
            r5.remove((io.netty.channel.ChannelHandler) r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.socks.SocksInitRequestDecoder.decode(io.netty.channel.ChannelHandlerContext, io.netty.buffer.ByteBuf, java.util.List):void");
    }
}
