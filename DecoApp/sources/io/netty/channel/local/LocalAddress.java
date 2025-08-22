package io.netty.channel.local;

import i.c;
import io.netty.channel.Channel;
import io.netty.util.internal.ObjectUtil;
import java.net.SocketAddress;
import java.util.UUID;

public final class LocalAddress extends SocketAddress implements Comparable<LocalAddress> {
    public static final LocalAddress ANY = new LocalAddress("ANY");
    private static final long serialVersionUID = 4644331421130916435L;

    /* renamed from: id  reason: collision with root package name */
    private final String f33214id;
    private final String strVal;

    LocalAddress(Channel channel) {
        StringBuilder sb2 = new StringBuilder(16);
        sb2.append("local:E");
        sb2.append(Long.toHexString((((long) channel.hashCode()) & 4294967295L) | 4294967296L));
        sb2.setCharAt(7, ':');
        this.f33214id = sb2.substring(6);
        this.strVal = sb2.toString();
    }

    public LocalAddress(Class<?> cls) {
        this(cls.getSimpleName() + c.f16177b + UUID.randomUUID());
    }

    public LocalAddress(String str) {
        String lowerCase = ObjectUtil.checkNonEmptyAfterTrim(str, "id").toLowerCase();
        this.f33214id = lowerCase;
        this.strVal = "local:" + lowerCase;
    }

    public int compareTo(LocalAddress localAddress) {
        return this.f33214id.compareTo(localAddress.f33214id);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocalAddress)) {
            return false;
        }
        return this.f33214id.equals(((LocalAddress) obj).f33214id);
    }

    public int hashCode() {
        return this.f33214id.hashCode();
    }

    public String id() {
        return this.f33214id;
    }

    public String toString() {
        return this.strVal;
    }
}
