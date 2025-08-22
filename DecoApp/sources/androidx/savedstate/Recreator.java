package androidx.savedstate;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.u;
import androidx.lifecycle.x;
import androidx.savedstate.c;
import com.google.firebase.messaging.Constants;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00052\u00020\u0001:\u0002\f\u0005B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Landroidx/savedstate/Recreator;", "Landroidx/lifecycle/u;", "", "className", "Lkotlin/d1;", "b", "Landroidx/lifecycle/x;", "source", "Landroidx/lifecycle/Lifecycle$Event;", "event", "h", "Landroidx/savedstate/e;", "a", "Landroidx/savedstate/e;", "owner", "<init>", "(Landroidx/savedstate/e;)V", "savedstate_release"}, k = 1, mv = {1, 6, 0})
public final class Recreator implements u {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final a f14194b = new a((kotlin.jvm.internal.u) null);
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f14195c = "classes_to_restore";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f14196d = "androidx.savedstate.Restarter";
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e f14197a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Landroidx/savedstate/Recreator$a;", "", "", "CLASSES_KEY", "Ljava/lang/String;", "COMPONENT_KEY", "<init>", "()V", "savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\u000f"}, d2 = {"Landroidx/savedstate/Recreator$b;", "Landroidx/savedstate/c$c;", "Landroid/os/Bundle;", "a", "", "className", "Lkotlin/d1;", "b", "", "Ljava/util/Set;", "classes", "Landroidx/savedstate/c;", "registry", "<init>", "(Landroidx/savedstate/c;)V", "savedstate_release"}, k = 1, mv = {1, 6, 0})
    public static final class b implements c.C0137c {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Set<String> f14198a = new LinkedHashSet();

        public b(@NotNull c cVar) {
            f0.p(cVar, "registry");
            cVar.j(Recreator.f14196d, this);
        }

        @NotNull
        public Bundle a() {
            Bundle bundle = new Bundle();
            bundle.putStringArrayList(Recreator.f14195c, new ArrayList(this.f14198a));
            return bundle;
        }

        public final void b(@NotNull String str) {
            f0.p(str, "className");
            this.f14198a.add(str);
        }
    }

    public Recreator(@NotNull e eVar) {
        f0.p(eVar, "owner");
        this.f14197a = eVar;
    }

    private final void b(String str) {
        try {
            Class<? extends U> asSubclass = Class.forName(str, false, Recreator.class.getClassLoader()).asSubclass(c.a.class);
            f0.o(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Constructor<? extends U> declaredConstructor = asSubclass.getDeclaredConstructor(new Class[0]);
                declaredConstructor.setAccessible(true);
                try {
                    Object newInstance = declaredConstructor.newInstance(new Object[0]);
                    f0.o(newInstance, "{\n                constr…wInstance()\n            }");
                    ((c.a) newInstance).a(this.f14197a);
                } catch (Exception e10) {
                    throw new RuntimeException("Failed to instantiate " + str, e10);
                }
            } catch (NoSuchMethodException e11) {
                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new RuntimeException("Class " + str + " wasn't found", e12);
        }
    }

    public void h(@NotNull x xVar, @NotNull Lifecycle.Event event) {
        f0.p(xVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(event, NotificationCompat.f8192u0);
        if (event == Lifecycle.Event.ON_CREATE) {
            xVar.getLifecycle().c(this);
            Bundle b10 = this.f14197a.getSavedStateRegistry().b(f14196d);
            if (b10 != null) {
                ArrayList<String> stringArrayList = b10.getStringArrayList(f14195c);
                if (stringArrayList != null) {
                    for (String b11 : stringArrayList) {
                        b(b11);
                    }
                    return;
                }
                throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
            }
            return;
        }
        throw new AssertionError("Next event must be ON_CREATE");
    }
}
