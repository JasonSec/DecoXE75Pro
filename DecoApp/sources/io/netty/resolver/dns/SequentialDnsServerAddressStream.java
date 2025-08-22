package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.Collection;
import java.util.List;

final class SequentialDnsServerAddressStream implements DnsServerAddressStream {
    private final List<? extends InetSocketAddress> addresses;

    /* renamed from: i  reason: collision with root package name */
    private int f87918i;

    SequentialDnsServerAddressStream(List<? extends InetSocketAddress> list, int i10) {
        this.addresses = list;
        this.f87918i = i10;
    }

    static String toString(String str, int i10, Collection<? extends InetSocketAddress> collection) {
        StringBuilder sb2 = new StringBuilder(str.length() + 2 + (collection.size() * 16));
        sb2.append(str);
        sb2.append("(index: ");
        sb2.append(i10);
        sb2.append(", addrs: (");
        for (InetSocketAddress append : collection) {
            sb2.append(append);
            sb2.append(", ");
        }
        sb2.setLength(sb2.length() - 2);
        sb2.append("))");
        return sb2.toString();
    }

    public SequentialDnsServerAddressStream duplicate() {
        return new SequentialDnsServerAddressStream(this.addresses, this.f87918i);
    }

    public InetSocketAddress next() {
        int i10 = this.f87918i;
        InetSocketAddress inetSocketAddress = (InetSocketAddress) this.addresses.get(i10);
        int i11 = i10 + 1;
        if (i11 >= this.addresses.size()) {
            i11 = 0;
        }
        this.f87918i = i11;
        return inetSocketAddress;
    }

    public int size() {
        return this.addresses.size();
    }

    public String toString() {
        return toString("sequential", this.f87918i, this.addresses);
    }
}
