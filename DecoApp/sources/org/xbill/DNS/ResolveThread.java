package org.xbill.DNS;

class ResolveThread extends Thread {

    /* renamed from: id  reason: collision with root package name */
    private Object f103654id;
    private ResolverListener listener;
    private Message query;
    private Resolver res;

    public ResolveThread(Resolver resolver, Message message, Object obj, ResolverListener resolverListener) {
        this.res = resolver;
        this.query = message;
        this.f103654id = obj;
        this.listener = resolverListener;
    }

    public void run() {
        try {
            this.listener.receiveMessage(this.f103654id, this.res.send(this.query));
        } catch (Exception e10) {
            this.listener.handleException(this.f103654id, e10);
        }
    }
}
