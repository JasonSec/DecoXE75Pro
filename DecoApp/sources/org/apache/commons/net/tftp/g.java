package org.apache.commons.net.tftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class g extends h {
    g(DatagramPacket datagramPacket) throws TFTPPacketException {
        super(1, datagramPacket);
    }

    public g(InetAddress inetAddress, int i10, String str, int i11) {
        super(inetAddress, i10, 1, str, i11);
    }

    public String toString() {
        return super.toString() + " RRQ " + i() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + a.u(j());
    }
}
