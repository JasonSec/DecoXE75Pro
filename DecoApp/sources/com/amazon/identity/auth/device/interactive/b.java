package com.amazon.identity.auth.device.interactive;

import android.os.Bundle;
import com.amazon.identity.auth.device.api.workflow.a;
import com.amazon.identity.auth.device.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;

final class b implements g {

    /* renamed from: g  reason: collision with root package name */
    private static final String f17897g = "com.amazon.identity.auth.device.interactive.b";

    /* renamed from: h  reason: collision with root package name */
    static final String f17898h = (g.class.getName() + ".instanceState");

    /* renamed from: i  reason: collision with root package name */
    static final String f17899i = "interactiveStateId";

    /* renamed from: j  reason: collision with root package name */
    static final String f17900j = "requestRecords";

    /* renamed from: b  reason: collision with root package name */
    private final f f17901b;

    /* renamed from: c  reason: collision with root package name */
    private final g f17902c;

    /* renamed from: d  reason: collision with root package name */
    private final Set<InteractiveRequestRecord> f17903d;

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<h> f17904e;

    /* renamed from: f  reason: collision with root package name */
    private UUID f17905f;

    b(h hVar) {
        this(hVar, g.a(), f.a());
    }

    b(h hVar, g gVar, f fVar) {
        this.f17904e = new WeakReference<>(hVar);
        this.f17902c = gVar;
        this.f17901b = fVar;
        this.f17903d = new HashSet();
        this.f17905f = UUID.randomUUID();
    }

    public synchronized void a(a aVar) {
        if (i()) {
            c(aVar);
        } else {
            String str = f17897g;
            com.amazon.identity.auth.map.device.utils.a.a(str, "InteractiveState " + this.f17905f + ": No responses to process");
        }
    }

    public synchronized void b(InteractiveRequestRecord interactiveRequestRecord) {
        String str = interactiveRequestRecord.b() == null ? "activity" : "fragment";
        String str2 = f17897g;
        com.amazon.identity.auth.map.device.utils.a.a(str2, "InteractiveState " + this.f17905f + ": Recording " + str + " request " + interactiveRequestRecord.d());
        this.f17903d.add(interactiveRequestRecord);
    }

    /* access modifiers changed from: package-private */
    public void c(a aVar) {
        a e10;
        LinkedList linkedList = new LinkedList();
        for (InteractiveRequestRecord next : this.f17903d) {
            String d10 = next.d();
            if (this.f17902c.b(d10) && (e10 = e(next)) == aVar) {
                String str = f17897g;
                com.amazon.identity.auth.map.device.utils.a.a(str, "InteractiveState " + this.f17905f + ": Processing request " + d10);
                e10.s(next, this.f17902c.d(d10));
                linkedList.add(next);
            }
        }
        this.f17903d.removeAll(linkedList);
    }

    /* access modifiers changed from: package-private */
    public String d() {
        return this.f17905f.toString();
    }

    /* access modifiers changed from: package-private */
    public a e(InteractiveRequestRecord interactiveRequestRecord) {
        return this.f17901b.b(f(interactiveRequestRecord));
    }

    /* access modifiers changed from: package-private */
    public Object f(InteractiveRequestRecord interactiveRequestRecord) {
        Bundle b10 = interactiveRequestRecord.b();
        Object X = b10 != null ? this.f17904e.get().X(b10) : null;
        if (X == null) {
            X = this.f17904e.get().n0();
        }
        return X == null ? this.f17904e.get().K() : X;
    }

    /* access modifiers changed from: package-private */
    public Set<InteractiveRequestRecord> g() {
        return this.f17903d;
    }

    public void h(Bundle bundle) {
        Bundle bundle2;
        if (bundle != null && (bundle2 = bundle.getBundle(f17898h)) != null) {
            String str = f17897g;
            com.amazon.identity.auth.map.device.utils.a.a(str, "Restoring interactive state from saved instance state");
            String string = bundle2.getString(f17899i);
            if (string == null) {
                com.amazon.identity.auth.map.device.utils.a.q(str, "Restoring interactive state from instance state but no state ID found");
            } else {
                com.amazon.identity.auth.map.device.utils.a.a(str, "Reassigning interactive state " + this.f17905f + " to " + string);
                this.f17905f = UUID.fromString(string);
            }
            ArrayList parcelableArrayList = bundle2.getParcelableArrayList(f17900j);
            if (parcelableArrayList != null) {
                this.f17903d.addAll(parcelableArrayList);
            }
        }
    }

    public boolean i() {
        return (this.f17903d.size() > 0) && (this.f17902c.e() > 0);
    }

    public void j(Bundle bundle) {
        if (this.f17903d.size() > 0) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(f17899i, this.f17905f.toString());
            bundle2.putParcelableArrayList(f17900j, new ArrayList(this.f17903d));
            bundle.putBundle(f17898h, bundle2);
            String str = f17897g;
            com.amazon.identity.auth.map.device.utils.a.a(str, "InteractiveState " + this.f17905f + ": writing to save instance state");
        }
    }
}
