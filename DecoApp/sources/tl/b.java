package tl;

import java.net.InetAddress;
import java.net.UnknownHostException;

public interface b {
    InetAddress e() throws UnknownHostException;

    String g();

    String i();

    String k();

    String l(d dVar);

    <T extends b> T unwrap(Class<T> cls);
}
