package org.xbill.DNS;

import java.io.IOException;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.channels.SelectionKey;
import org.xbill.DNS.utils.hexdump;

class Client {
    private static PacketLogger packetLogger;
    protected long endTime;
    protected SelectionKey key;

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected Client(java.nio.channels.SelectableChannel r1, long r2) throws java.io.IOException {
        /*
            r0 = this;
            r0.<init>()
            r0.endTime = r2
            java.nio.channels.Selector r2 = java.nio.channels.Selector.open()     // Catch:{ all -> 0x0017 }
            r3 = 0
            r1.configureBlocking(r3)     // Catch:{ all -> 0x0015 }
            r3 = 1
            java.nio.channels.SelectionKey r3 = r1.register(r2, r3)     // Catch:{ all -> 0x0015 }
            r0.key = r3     // Catch:{ all -> 0x0015 }
            return
        L_0x0015:
            r3 = move-exception
            goto L_0x0019
        L_0x0017:
            r3 = move-exception
            r2 = 0
        L_0x0019:
            if (r2 == 0) goto L_0x001e
            r2.close()
        L_0x001e:
            r1.close()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xbill.DNS.Client.<init>(java.nio.channels.SelectableChannel, long):void");
    }

    protected static void blockUntil(SelectionKey selectionKey, long j10) throws IOException {
        long currentTimeMillis = j10 - System.currentTimeMillis();
        int i10 = (currentTimeMillis > 0 ? 1 : (currentTimeMillis == 0 ? 0 : -1));
        if ((i10 > 0 ? selectionKey.selector().select(currentTimeMillis) : i10 == 0 ? selectionKey.selector().selectNow() : 0) == 0) {
            throw new SocketTimeoutException();
        }
    }

    static void setPacketLogger(PacketLogger packetLogger2) {
        packetLogger = packetLogger2;
    }

    protected static void verboseLog(String str, SocketAddress socketAddress, SocketAddress socketAddress2, byte[] bArr) {
        if (Options.check("verbosemsg")) {
            System.err.println(hexdump.dump(str, bArr));
        }
        PacketLogger packetLogger2 = packetLogger;
        if (packetLogger2 != null) {
            packetLogger2.log(str, socketAddress, socketAddress2, bArr);
        }
    }

    /* access modifiers changed from: package-private */
    public void cleanup() throws IOException {
        this.key.selector().close();
        this.key.channel().close();
    }
}
