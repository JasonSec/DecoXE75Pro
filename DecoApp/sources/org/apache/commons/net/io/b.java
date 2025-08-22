package org.apache.commons.net.io;

import java.util.EventListener;
import java.util.Iterator;
import org.apache.commons.net.util.ListenerList;

public class b implements c {

    /* renamed from: a  reason: collision with root package name */
    private final ListenerList f95036a = new ListenerList();

    public void b(long j10, int i10, long j11) {
        Iterator<EventListener> it2 = this.f95036a.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).b(j10, i10, j11);
        }
    }

    public void d(CopyStreamEvent copyStreamEvent) {
        Iterator<EventListener> it2 = this.f95036a.iterator();
        while (it2.hasNext()) {
            ((c) it2.next()).d(copyStreamEvent);
        }
    }

    public void e(c cVar) {
        this.f95036a.addListener(cVar);
    }

    public void f(c cVar) {
        this.f95036a.removeListener(cVar);
    }
}
