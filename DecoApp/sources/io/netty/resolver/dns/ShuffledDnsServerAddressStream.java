package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;

final class ShuffledDnsServerAddressStream implements DnsServerAddressStream {
    private final List<InetSocketAddress> addresses;

    /* renamed from: i  reason: collision with root package name */
    private int f87919i;

    ShuffledDnsServerAddressStream(List<InetSocketAddress> list) {
        this.addresses = list;
        shuffle();
    }

    private ShuffledDnsServerAddressStream(List<InetSocketAddress> list, int i10) {
        this.addresses = list;
        this.f87919i = i10;
    }

    private void shuffle() {
        Collections.shuffle(this.addresses, PlatformDependent.threadLocalRandom());
    }

    public ShuffledDnsServerAddressStream duplicate() {
        return new ShuffledDnsServerAddressStream(this.addresses, this.f87919i);
    }

    public InetSocketAddress next() {
        int i10 = this.f87919i;
        InetSocketAddress inetSocketAddress = this.addresses.get(i10);
        int i11 = i10 + 1;
        if (i11 < this.addresses.size()) {
            this.f87919i = i11;
        } else {
            this.f87919i = 0;
            shuffle();
        }
        return inetSocketAddress;
    }

    public int size() {
        return this.addresses.size();
    }

    public String toString() {
        return SequentialDnsServerAddressStream.toString("shuffled", this.f87919i, this.addresses);
    }
}
