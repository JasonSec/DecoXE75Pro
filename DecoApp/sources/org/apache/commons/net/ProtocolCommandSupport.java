package org.apache.commons.net;

import java.io.Serializable;
import java.util.EventListener;
import java.util.Iterator;
import org.apache.commons.net.util.ListenerList;

public class ProtocolCommandSupport implements Serializable {
    private static final long serialVersionUID = -8017692739988399978L;
    private final ListenerList __listeners = new ListenerList();
    private final Object __source;

    public ProtocolCommandSupport(Object obj) {
        this.__source = obj;
    }

    public void addProtocolCommandListener(f fVar) {
        this.__listeners.addListener(fVar);
    }

    public void fireCommandSent(String str, String str2) {
        ProtocolCommandEvent protocolCommandEvent = new ProtocolCommandEvent(this.__source, str, str2);
        Iterator<EventListener> it2 = this.__listeners.iterator();
        while (it2.hasNext()) {
            ((f) it2.next()).c(protocolCommandEvent);
        }
    }

    public void fireReplyReceived(int i10, String str) {
        ProtocolCommandEvent protocolCommandEvent = new ProtocolCommandEvent(this.__source, i10, str);
        Iterator<EventListener> it2 = this.__listeners.iterator();
        while (it2.hasNext()) {
            ((f) it2.next()).a(protocolCommandEvent);
        }
    }

    public int getListenerCount() {
        return this.__listeners.getListenerCount();
    }

    public void removeProtocolCommandListener(f fVar) {
        this.__listeners.removeListener(fVar);
    }
}
