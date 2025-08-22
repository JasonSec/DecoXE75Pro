package com.amazon.identity.auth.device.api.workflow;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.amazon.identity.auth.device.endpoint.x;
import com.amazon.identity.auth.device.f;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.c;
import com.amazon.identity.auth.device.interactive.d;
import com.amazon.identity.auth.device.interactive.e;
import com.amazon.identity.auth.device.interactive.g;
import com.amazon.identity.auth.device.interactive.i;
import com.amazon.identity.auth.device.interactive.j;
import com.amazon.identity.auth.device.interactive.k;
import com.amazon.identity.auth.device.interactive.l;
import com.amazon.identity.auth.device.interactive.m;
import com.amazon.identity.auth.device.interactive.n;
import com.amazon.identity.auth.device.interactive.o;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public final class a {
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final String f17427d = "com.amazon.identity.auth.device.api.workflow.a";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final UUID f17428a;

    /* renamed from: b  reason: collision with root package name */
    private final j f17429b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Set<d<?, ?, ?>>> f17430c;

    /* renamed from: com.amazon.identity.auth.device.api.workflow.a$a  reason: collision with other inner class name */
    class C0199a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Uri f17431a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f17432b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ InteractiveRequestRecord f17433c;

        C0199a(Uri uri, Context context, InteractiveRequestRecord interactiveRequestRecord) {
            this.f17431a = uri;
            this.f17432b = context;
            this.f17433c = interactiveRequestRecord;
        }

        public void run() {
            try {
                if (!f.c().g(this.f17431a, this.f17432b, a.this)) {
                    for (i g10 : a.this.o(new x(this.f17431a).a().get(LWAConstants.f17943b), i.class)) {
                        g10.g(this.f17432b, this.f17433c, this.f17431a);
                    }
                }
            } catch (Exception e10) {
                String b10 = a.f17427d;
                com.amazon.identity.auth.map.device.utils.a.d(b10, "RequestContext " + a.this.f17428a + ": Unable to handle activity result", e10);
            }
        }
    }

    a(j jVar) {
        if (jVar != null) {
            this.f17429b = jVar;
            this.f17428a = UUID.randomUUID();
            this.f17430c = new HashMap();
            return;
        }
        throw new IllegalArgumentException("requestSource must be non-null");
    }

    @Deprecated
    public static a e(Activity activity) {
        return j(new k(activity));
    }

    public static a f(Fragment fragment) {
        return j(new n(fragment));
    }

    public static a g(Context context) {
        return context instanceof FragmentActivity ? i((FragmentActivity) context) : context instanceof Activity ? e((Activity) context) : j(new l(context));
    }

    public static a h(androidx.fragment.app.Fragment fragment) {
        return j(new o(fragment));
    }

    @Deprecated
    public static a i(FragmentActivity fragmentActivity) {
        return j(new m(fragmentActivity));
    }

    private static a j(j jVar) {
        StringBuilder sb2;
        String str;
        String str2;
        Object c10 = jVar.c();
        a b10 = com.amazon.identity.auth.device.interactive.f.a().b(c10);
        if (b10 == null) {
            b10 = new a(jVar);
            com.amazon.identity.auth.device.interactive.f.a().c(c10, b10);
            str2 = f17427d;
            str = "Created RequestContext " + b10.f17428a;
            sb2 = new StringBuilder();
        } else {
            str2 = f17427d;
            str = "Reusing RequestContext " + b10.f17428a;
            sb2 = new StringBuilder();
        }
        sb2.append("requestSource=");
        sb2.append(jVar.c());
        com.amazon.identity.auth.map.device.utils.a.l(str2, str, sb2.toString());
        return b10;
    }

    /* access modifiers changed from: private */
    public <T> Set<T> o(String str, Class<T> cls) throws ListenerNotFoundException {
        Set<d> set;
        if (str != null) {
            synchronized (this.f17430c) {
                set = this.f17430c.get(str);
            }
            if (set == null || set.isEmpty()) {
                throw new ListenerNotFoundException("No listeners were registered with type \"" + str + "\" for RequestContext " + this.f17428a + ". Listener types present: " + this.f17430c.keySet());
            } else if (cls == null) {
                return null;
            } else {
                HashSet hashSet = new HashSet(set.size());
                for (d cast : set) {
                    try {
                        hashSet.add(cls.cast(cast));
                    } catch (ClassCastException e10) {
                        throw new ListenerNotFoundException("Failed to retrieve listener of class type \"" + cls.toString() + "\" for request type \"" + str + "\"", e10);
                    }
                }
                return hashSet;
            }
        } else {
            throw new IllegalArgumentException("requestType must be non-null");
        }
    }

    public void d(c cVar) throws ListenerNotFoundException {
        if (cVar != null) {
            o(cVar.h(), (Class) null);
            return;
        }
        throw new IllegalArgumentException("api must be non-null");
    }

    public <T extends d<S, U, V>, S, U, V> d<S, U, V> k(e<T, S, U, V> eVar) throws ListenerNotFoundException {
        return new com.amazon.identity.auth.device.interactive.a(eVar.h(), n(eVar, eVar.m()));
    }

    public Context l() {
        return this.f17429b.getContext();
    }

    /* access modifiers changed from: package-private */
    public String m() {
        return this.f17428a.toString();
    }

    public <T> Set<T> n(c cVar, Class<T> cls) {
        if (cVar == null) {
            throw new IllegalArgumentException("api must be non-null");
        } else if (cls != null) {
            return o(cVar.h(), cls);
        } else {
            throw new IllegalArgumentException("listenerClass must be non-null");
        }
    }

    public boolean p() {
        return this.f17429b.d();
    }

    public void q() {
        String str = f17427d;
        com.amazon.identity.auth.map.device.utils.a.a(str, "RequestContext " + this.f17428a + ": onResume");
        g a10 = this.f17429b.a();
        if (a10 != null) {
            a10.a(this);
            return;
        }
        com.amazon.identity.auth.map.device.utils.a.c(str, "RequestContext " + this.f17428a + ": could not retrieve interactive state to process pending responses");
    }

    public void r(InteractiveRequestRecord interactiveRequestRecord) {
        if (interactiveRequestRecord != null) {
            String str = f17427d;
            com.amazon.identity.auth.map.device.utils.a.a(str, "RequestContext " + this.f17428a + ": onStartRequest for request ID " + interactiveRequestRecord.d());
            this.f17429b.b(interactiveRequestRecord);
            return;
        }
        throw new IllegalArgumentException("request must be non-null");
    }

    public void s(InteractiveRequestRecord interactiveRequestRecord, Uri uri) {
        if (interactiveRequestRecord == null) {
            throw new IllegalArgumentException("request must be non-null");
        } else if (uri != null) {
            com.amazon.identity.auth.map.device.utils.a.l(f17427d, "RequestContext " + this.f17428a + ": processing response", "uri=" + uri.toString());
            com.amazon.identity.auth.device.thread.d.f17936b.execute(new C0199a(uri, this.f17429b.getContext(), interactiveRequestRecord));
        } else {
            throw new IllegalArgumentException("uri must be non-null");
        }
    }

    public void t(d<?, ?, ?> dVar) {
        if (dVar != null) {
            String h10 = dVar.h();
            com.amazon.identity.auth.map.device.utils.a.l(f17427d, "RequestContext " + this.f17428a + ": registerListener for of request type " + h10, "listener=" + dVar);
            synchronized (this.f17430c) {
                Set set = this.f17430c.get(h10);
                if (set == null) {
                    set = new HashSet();
                    this.f17430c.put(h10, set);
                }
                set.add(dVar);
            }
            return;
        }
        throw new IllegalArgumentException("listener must be non-null");
    }

    public boolean u(d<?, ?, ?> dVar) {
        if (dVar != null) {
            String h10 = dVar.h();
            com.amazon.identity.auth.map.device.utils.a.l(f17427d, "RequestContext " + this.f17428a + ": unregisterListener for listener of request type " + h10, "listener=" + dVar);
            synchronized (this.f17430c) {
                Set set = this.f17430c.get(h10);
                if (set == null) {
                    return false;
                }
                boolean remove = set.remove(dVar);
                return remove;
            }
        }
        throw new IllegalArgumentException("listener must be non-null");
    }
}
