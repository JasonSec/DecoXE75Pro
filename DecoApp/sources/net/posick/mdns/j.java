package net.posick.mdns;

import java.io.Closeable;
import java.io.IOException;
import org.xbill.DNS.Message;
import org.xbill.DNS.Name;
import org.xbill.DNS.Resolver;
import org.xbill.DNS.ResolverListener;

public interface j extends Resolver, Closeable {
    public static final int C3 = 512;
    public static final int D3 = 6000;
    public static final int F3 = 500;
    public static final int G3 = 1000;

    void D1(int i10);

    boolean G();

    boolean G0();

    Name[] G2();

    ResolverListener S3(ResolverListener resolverListener);

    void Z1(int i10, int i11);

    boolean Z2();

    ResolverListener c2(ResolverListener resolverListener);

    void y1(Message message, boolean z10) throws IOException;
}
