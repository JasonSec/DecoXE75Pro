package net.posick.mdns.utils;

import org.xbill.DNS.Options;

public class d {
    public static void a(Iterable iterable) {
        synchronized (iterable) {
            long c10 = c();
            while (!iterable.iterator().hasNext() && System.currentTimeMillis() < c10) {
                try {
                    iterable.wait(c10 - System.currentTimeMillis());
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static void b(Object obj) {
        synchronized (obj) {
            long c10 = c();
            while (System.currentTimeMillis() < c10) {
                try {
                    obj.wait(c10 - System.currentTimeMillis());
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public static long c() {
        int intValue = Options.intValue("mdns_resolve_wait");
        long currentTimeMillis = System.currentTimeMillis();
        if (intValue <= 0) {
            intValue = 500;
        }
        return currentTimeMillis + ((long) intValue);
    }
}
