package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import org.xbill.DNS.TTL;

class n3 {

    /* renamed from: a  reason: collision with root package name */
    private static final long f96571a = Runtime.getRuntime().maxMemory();

    n3() {
    }

    static int a(InputStream inputStream) {
        if (inputStream instanceof l3) {
            return ((l3) inputStream).a();
        }
        if (inputStream instanceof s) {
            return ((s) inputStream).l();
        }
        if (inputStream instanceof ByteArrayInputStream) {
            return ((ByteArrayInputStream) inputStream).available();
        }
        if (inputStream instanceof FileInputStream) {
            try {
                FileChannel channel = ((FileInputStream) inputStream).getChannel();
                long size = channel != null ? channel.size() : 2147483647L;
                if (size < TTL.MAX_VALUE) {
                    return (int) size;
                }
            } catch (IOException unused) {
            }
        }
        long j10 = f96571a;
        if (j10 > TTL.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        return (int) j10;
    }
}
