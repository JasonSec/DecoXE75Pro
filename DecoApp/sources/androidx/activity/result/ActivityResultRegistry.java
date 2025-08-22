package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.i;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

public abstract class ActivityResultRegistry {

    /* renamed from: i  reason: collision with root package name */
    private static final String f124i = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";

    /* renamed from: j  reason: collision with root package name */
    private static final String f125j = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";

    /* renamed from: k  reason: collision with root package name */
    private static final String f126k = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";

    /* renamed from: l  reason: collision with root package name */
    private static final String f127l = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";

    /* renamed from: m  reason: collision with root package name */
    private static final String f128m = "KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT";

    /* renamed from: n  reason: collision with root package name */
    private static final String f129n = "ActivityResultRegistry";

    /* renamed from: o  reason: collision with root package name */
    private static final int f130o = 65536;

    /* renamed from: a  reason: collision with root package name */
    private Random f131a = new Random();

    /* renamed from: b  reason: collision with root package name */
    private final Map<Integer, String> f132b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final Map<String, Integer> f133c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Map<String, d> f134d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    ArrayList<String> f135e = new ArrayList<>();

    /* renamed from: f  reason: collision with root package name */
    final transient Map<String, c<?>> f136f = new HashMap();

    /* renamed from: g  reason: collision with root package name */
    final Map<String, Object> f137g = new HashMap();

    /* renamed from: h  reason: collision with root package name */
    final Bundle f138h = new Bundle();

    class a extends g<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f143a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b.a f144b;

        a(String str, b.a aVar) {
            this.f143a = str;
            this.f144b = aVar;
        }

        @NonNull
        public b.a<I, ?> a() {
            return this.f144b;
        }

        public void c(I i10, @Nullable i iVar) {
            Integer num = ActivityResultRegistry.this.f133c.get(this.f143a);
            if (num != null) {
                ActivityResultRegistry.this.f135e.add(this.f143a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f144b, i10, iVar);
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f135e.remove(this.f143a);
                    throw e10;
                }
            } else {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f144b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }
        }

        public void d() {
            ActivityResultRegistry.this.l(this.f143a);
        }
    }

    class b extends g<I> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f146a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ b.a f147b;

        b(String str, b.a aVar) {
            this.f146a = str;
            this.f147b = aVar;
        }

        @NonNull
        public b.a<I, ?> a() {
            return this.f147b;
        }

        public void c(I i10, @Nullable i iVar) {
            Integer num = ActivityResultRegistry.this.f133c.get(this.f146a);
            if (num != null) {
                ActivityResultRegistry.this.f135e.add(this.f146a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f147b, i10, iVar);
                } catch (Exception e10) {
                    ActivityResultRegistry.this.f135e.remove(this.f146a);
                    throw e10;
                }
            } else {
                throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f147b + " and input " + i10 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            }
        }

        public void d() {
            ActivityResultRegistry.this.l(this.f146a);
        }
    }

    private static class c<O> {

        /* renamed from: a  reason: collision with root package name */
        final a<O> f149a;

        /* renamed from: b  reason: collision with root package name */
        final b.a<?, O> f150b;

        c(a<O> aVar, b.a<?, O> aVar2) {
            this.f149a = aVar;
            this.f150b = aVar2;
        }
    }

    private static class d {

        /* renamed from: a  reason: collision with root package name */
        final Lifecycle f151a;

        /* renamed from: b  reason: collision with root package name */
        private final ArrayList<u> f152b = new ArrayList<>();

        d(@NonNull Lifecycle lifecycle) {
            this.f151a = lifecycle;
        }

        /* access modifiers changed from: package-private */
        public void a(@NonNull u uVar) {
            this.f151a.a(uVar);
            this.f152b.add(uVar);
        }

        /* access modifiers changed from: package-private */
        public void b() {
            Iterator<u> it2 = this.f152b.iterator();
            while (it2.hasNext()) {
                this.f151a.c(it2.next());
            }
            this.f152b.clear();
        }
    }

    private void a(int i10, String str) {
        this.f132b.put(Integer.valueOf(i10), str);
        this.f133c.put(str, Integer.valueOf(i10));
    }

    private <O> void d(String str, int i10, @Nullable Intent intent, @Nullable c<O> cVar) {
        if (cVar == null || cVar.f149a == null || !this.f135e.contains(str)) {
            this.f137g.remove(str);
            this.f138h.putParcelable(str, new ActivityResult(i10, intent));
            return;
        }
        cVar.f149a.a(cVar.f150b.c(i10, intent));
        this.f135e.remove(str);
    }

    private int e() {
        int nextInt = this.f131a.nextInt(2147418112);
        while (true) {
            int i10 = nextInt + 65536;
            if (!this.f132b.containsKey(Integer.valueOf(i10))) {
                return i10;
            }
            nextInt = this.f131a.nextInt(2147418112);
        }
    }

    private void k(String str) {
        if (this.f133c.get(str) == null) {
            a(e(), str);
        }
    }

    @MainThread
    public final boolean b(int i10, int i11, @Nullable Intent intent) {
        String str = this.f132b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        d(str, i11, intent, this.f136f.get(str));
        return true;
    }

    @MainThread
    public final <O> boolean c(int i10, @SuppressLint({"UnknownNullness"}) O o10) {
        a<O> aVar;
        String str = this.f132b.get(Integer.valueOf(i10));
        if (str == null) {
            return false;
        }
        c cVar = this.f136f.get(str);
        if (cVar == null || (aVar = cVar.f149a) == null) {
            this.f138h.remove(str);
            this.f137g.put(str, o10);
            return true;
        } else if (!this.f135e.remove(str)) {
            return true;
        } else {
            aVar.a(o10);
            return true;
        }
    }

    @MainThread
    public abstract <I, O> void f(int i10, @NonNull b.a<I, O> aVar, @SuppressLint({"UnknownNullness"}) I i11, @Nullable i iVar);

    public final void g(@Nullable Bundle bundle) {
        if (bundle != null) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f124i);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(f125j);
            if (stringArrayList != null && integerArrayList != null) {
                this.f135e = bundle.getStringArrayList(f126k);
                this.f131a = (Random) bundle.getSerializable(f128m);
                this.f138h.putAll(bundle.getBundle(f127l));
                for (int i10 = 0; i10 < stringArrayList.size(); i10++) {
                    String str = stringArrayList.get(i10);
                    if (this.f133c.containsKey(str)) {
                        Integer remove = this.f133c.remove(str);
                        if (!this.f138h.containsKey(str)) {
                            this.f132b.remove(remove);
                        }
                    }
                    a(integerArrayList.get(i10).intValue(), stringArrayList.get(i10));
                }
            }
        }
    }

    public final void h(@NonNull Bundle bundle) {
        bundle.putIntegerArrayList(f124i, new ArrayList(this.f133c.values()));
        bundle.putStringArrayList(f125j, new ArrayList(this.f133c.keySet()));
        bundle.putStringArrayList(f126k, new ArrayList(this.f135e));
        bundle.putBundle(f127l, (Bundle) this.f138h.clone());
        bundle.putSerializable(f128m, this.f131a);
    }

    @NonNull
    public final <I, O> g<I> i(@NonNull final String str, @NonNull x xVar, @NonNull final b.a<I, O> aVar, @NonNull final a<O> aVar2) {
        Lifecycle lifecycle = xVar.getLifecycle();
        if (!lifecycle.b().isAtLeast(Lifecycle.State.STARTED)) {
            k(str);
            d dVar = this.f134d.get(str);
            if (dVar == null) {
                dVar = new d(lifecycle);
            }
            dVar.a(new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    if (Lifecycle.Event.ON_START.equals(event)) {
                        ActivityResultRegistry.this.f136f.put(str, new c(aVar2, aVar));
                        if (ActivityResultRegistry.this.f137g.containsKey(str)) {
                            Object obj = ActivityResultRegistry.this.f137g.get(str);
                            ActivityResultRegistry.this.f137g.remove(str);
                            aVar2.a(obj);
                        }
                        ActivityResult activityResult = (ActivityResult) ActivityResultRegistry.this.f138h.getParcelable(str);
                        if (activityResult != null) {
                            ActivityResultRegistry.this.f138h.remove(str);
                            aVar2.a(aVar.c(activityResult.c(), activityResult.b()));
                        }
                    } else if (Lifecycle.Event.ON_STOP.equals(event)) {
                        ActivityResultRegistry.this.f136f.remove(str);
                    } else if (Lifecycle.Event.ON_DESTROY.equals(event)) {
                        ActivityResultRegistry.this.l(str);
                    }
                }
            });
            this.f134d.put(str, dVar);
            return new a(str, aVar);
        }
        throw new IllegalStateException("LifecycleOwner " + xVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
    }

    @NonNull
    public final <I, O> g<I> j(@NonNull String str, @NonNull b.a<I, O> aVar, @NonNull a<O> aVar2) {
        k(str);
        this.f136f.put(str, new c(aVar2, aVar));
        if (this.f137g.containsKey(str)) {
            Object obj = this.f137g.get(str);
            this.f137g.remove(str);
            aVar2.a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f138h.getParcelable(str);
        if (activityResult != null) {
            this.f138h.remove(str);
            aVar2.a(aVar.c(activityResult.c(), activityResult.b()));
        }
        return new b(str, aVar);
    }

    /* access modifiers changed from: package-private */
    @MainThread
    public final void l(@NonNull String str) {
        Integer remove;
        if (!this.f135e.contains(str) && (remove = this.f133c.remove(str)) != null) {
            this.f132b.remove(remove);
        }
        this.f136f.remove(str);
        if (this.f137g.containsKey(str)) {
            Log.w(f129n, "Dropping pending result for request " + str + kl.a.f87086c + this.f137g.get(str));
            this.f137g.remove(str);
        }
        if (this.f138h.containsKey(str)) {
            Log.w(f129n, "Dropping pending result for request " + str + kl.a.f87086c + this.f138h.getParcelable(str));
            this.f138h.remove(str);
        }
        d dVar = this.f134d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f134d.remove(str);
        }
    }
}
