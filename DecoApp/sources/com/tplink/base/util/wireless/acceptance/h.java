package com.tplink.base.util.wireless.acceptance;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class h {

    /* renamed from: a  reason: collision with root package name */
    private static a f45603a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static b f45604b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static ArrayBlockingQueue<b> f45605c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static b f45606d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static int f45607e;

    static class a extends Thread {
        a() {
        }

        public void run() {
            try {
                if (h.f45605c != null) {
                    Iterator it2 = h.f45605c.iterator();
                    while (it2.hasNext()) {
                        b bVar = (b) it2.next();
                        if (h.f45605c != null && h.f45604b != null) {
                            if (!h.f45604b.isInterrupted()) {
                                h.f45605c.put(bVar);
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    static class b extends Thread {
        b() {
        }

        public void run() {
            while (h.f45605c != null && h.f45604b != null && !h.f45604b.isInterrupted() && h.f45607e < h.f45605c.size()) {
                try {
                    b bVar = (b) h.f45605c.take();
                    b unused = h.f45606d = bVar;
                    bVar.b();
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e10) {
                        e10.printStackTrace();
                    }
                    h.d();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    public h(@NonNull List<b> list) {
        f45607e = 0;
        if (!list.isEmpty()) {
            ArrayBlockingQueue<b> arrayBlockingQueue = new ArrayBlockingQueue<>(list.size());
            f45605c = arrayBlockingQueue;
            arrayBlockingQueue.addAll(list);
        }
    }

    static /* synthetic */ int d() {
        int i10 = f45607e;
        f45607e = i10 + 1;
        return i10;
    }

    public void f() {
        f45604b = new b();
        f45603a = new a();
        f45604b.start();
        f45603a.start();
    }

    public b g() {
        return f45606d;
    }

    public void h() {
        b bVar = f45606d;
        if (bVar != null) {
            bVar.a();
        }
        ArrayBlockingQueue<b> arrayBlockingQueue = f45605c;
        if (arrayBlockingQueue != null) {
            arrayBlockingQueue.clear();
            f45605c = null;
        }
        b bVar2 = f45604b;
        if (bVar2 != null) {
            bVar2.interrupt();
            f45604b = null;
        }
        a aVar = f45603a;
        if (aVar != null) {
            aVar.interrupt();
            f45603a = null;
        }
    }
}
