package net.posick.mdns;

import org.xbill.DNS.Message;

public interface c {
    void a(Object obj, ServiceInstance serviceInstance);

    void b(Object obj, ServiceInstance serviceInstance);

    void handleException(Object obj, Exception exc);

    void receiveMessage(Object obj, Message message);
}
