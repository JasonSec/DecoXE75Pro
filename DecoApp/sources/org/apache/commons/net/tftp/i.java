package org.apache.commons.net.tftp;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.net.DatagramPacket;
import java.net.InetAddress;

public final class i extends h {
    i(DatagramPacket datagramPacket) throws TFTPPacketException {
        super(2, datagramPacket);
    }

    public i(InetAddress inetAddress, int i10, String str, int i11) {
        super(inetAddress, i10, 2, str, i11);
    }

    public String toString() {
        return super.toString() + " WRQ " + i() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + a.u(j());
    }
}
