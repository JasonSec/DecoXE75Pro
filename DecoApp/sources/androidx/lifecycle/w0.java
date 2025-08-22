package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y0.a;
import y0.e;
import y0.g;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001:\u0004\u0006\n\u0013\u001cB#\b\u0007\u0012\u0006\u0010\u000e\u001a\u00020\f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0016\u0010\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u0011\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u001bJ(\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J0\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u001d"}, d2 = {"Landroidx/lifecycle/w0;", "", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "", "key", "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Landroidx/lifecycle/z0;", "Landroidx/lifecycle/z0;", "store", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/w0$b;", "factory", "Ly0/a;", "c", "Ly0/a;", "defaultCreationExtras", "<init>", "(Landroidx/lifecycle/z0;Landroidx/lifecycle/w0$b;Ly0/a;)V", "Landroidx/lifecycle/a1;", "owner", "(Landroidx/lifecycle/a1;)V", "(Landroidx/lifecycle/a1;Landroidx/lifecycle/w0$b;)V", "d", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
public class w0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final z0 f12053a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final b f12054b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final y0.a f12055c;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u000eB\u001b\b\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016B\t\b\u0016¢\u0006\u0004\b\u0015\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0018J/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ/\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u001a"}, d2 = {"Landroidx/lifecycle/w0$a;", "Landroidx/lifecycle/w0$c;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "Landroid/app/Application;", "app", "i", "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/u0;", "Ly0/a;", "extras", "b", "(Ljava/lang/Class;Ly0/a;)Landroidx/lifecycle/u0;", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "e", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "f", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
    public static class a extends c {
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final C0103a f12056f = new C0103a((u) null);
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f12057g = "androidx.lifecycle.ViewModelProvider.DefaultKey";
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        public static a f12058h;
        @NotNull
        @JvmField

        /* renamed from: i  reason: collision with root package name */
        public static final a.b<Application> f12059i = C0103a.C0104a.f12061a;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private final Application f12060e;

        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b8\u0006X\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0000XT¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Landroidx/lifecycle/w0$a$a;", "", "Landroidx/lifecycle/a1;", "owner", "Landroidx/lifecycle/w0$b;", "a", "(Landroidx/lifecycle/a1;)Landroidx/lifecycle/w0$b;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/w0$a;", "b", "Ly0/a$b;", "APPLICATION_KEY", "Ly0/a$b;", "", "DEFAULT_KEY", "Ljava/lang/String;", "sInstance", "Landroidx/lifecycle/w0$a;", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: androidx.lifecycle.w0$a$a  reason: collision with other inner class name */
        public static final class C0103a {

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/w0$a$a$a;", "Ly0/a$b;", "Landroid/app/Application;", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
            /* renamed from: androidx.lifecycle.w0$a$a$a  reason: collision with other inner class name */
            private static final class C0104a implements a.b<Application> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final C0104a f12061a = new C0104a();

                private C0104a() {
                }
            }

            private C0103a() {
            }

            public /* synthetic */ C0103a(u uVar) {
                this();
            }

            @NotNull
            public final b a(@NotNull a1 a1Var) {
                f0.p(a1Var, "owner");
                if (!(a1Var instanceof q)) {
                    return c.f12064b.a();
                }
                b defaultViewModelProviderFactory = ((q) a1Var).getDefaultViewModelProviderFactory();
                f0.o(defaultViewModelProviderFactory, "owner.defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }

            @JvmStatic
            @NotNull
            public final a b(@NotNull Application application) {
                f0.p(application, "application");
                if (a.f12058h == null) {
                    a.f12058h = new a(application);
                }
                a g10 = a.f12058h;
                f0.m(g10);
                return g10;
            }
        }

        public a() {
            this((Application) null, 0);
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public a(@NotNull Application application) {
            this(application, 0);
            f0.p(application, "application");
        }

        private a(Application application, int i10) {
            this.f12060e = application;
        }

        private final <T extends u0> T i(Class<T> cls, Application application) {
            if (!b.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            try {
                T t10 = (u0) cls.getConstructor(new Class[]{Application.class}).newInstance(new Object[]{application});
                f0.o(t10, "{\n                try {\n…          }\n            }");
                return t10;
            } catch (NoSuchMethodException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InstantiationException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }

        @JvmStatic
        @NotNull
        public static final a j(@NotNull Application application) {
            return f12056f.b(application);
        }

        @NotNull
        public <T extends u0> T a(@NotNull Class<T> cls) {
            f0.p(cls, "modelClass");
            Application application = this.f12060e;
            if (application != null) {
                return i(cls, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }

        @NotNull
        public <T extends u0> T b(@NotNull Class<T> cls, @NotNull y0.a aVar) {
            f0.p(cls, "modelClass");
            f0.p(aVar, "extras");
            if (this.f12060e != null) {
                return a(cls);
            }
            Application application = (Application) aVar.a(f12059i);
            if (application != null) {
                return i(cls, application);
            }
            if (!b.class.isAssignableFrom(cls)) {
                return super.a(cls);
            }
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/lifecycle/w0$b;", "", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "Ly0/a;", "extras", "b", "(Ljava/lang/Class;Ly0/a;)Landroidx/lifecycle/u0;", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
    public interface b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        public static final a f12062a = a.f12063a;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0006\u001a\u00020\u00052\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Landroidx/lifecycle/w0$b$a;", "", "", "Ly0/g;", "initializers", "Landroidx/lifecycle/w0$b;", "a", "([Ly0/g;)Landroidx/lifecycle/w0$b;", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            static final /* synthetic */ a f12063a = new a();

            private a() {
            }

            @JvmStatic
            @NotNull
            public final b a(@NotNull g<?>... gVarArr) {
                f0.p(gVarArr, "initializers");
                return new y0.b((g[]) Arrays.copyOf(gVarArr, gVarArr.length));
            }
        }

        @JvmStatic
        @NotNull
        static b c(@NotNull g<?>... gVarArr) {
            return f12062a.a(gVarArr);
        }

        @NotNull
        <T extends u0> T a(@NotNull Class<T> cls) {
            f0.p(cls, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        @NotNull
        <T extends u0> T b(@NotNull Class<T> cls, @NotNull y0.a aVar) {
            f0.p(cls, "modelClass");
            f0.p(aVar, "extras");
            return a(cls);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \n2\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/lifecycle/w0$c;", "Landroidx/lifecycle/w0$b;", "Landroidx/lifecycle/u0;", "T", "Ljava/lang/Class;", "modelClass", "a", "(Ljava/lang/Class;)Landroidx/lifecycle/u0;", "<init>", "()V", "b", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
    public static class c implements b {
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final a f12064b = new a((u) null);
        /* access modifiers changed from: private */
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public static c f12065c;
        @NotNull
        @JvmField

        /* renamed from: d  reason: collision with root package name */
        public static final a.b<String> f12066d = a.C0105a.f12067a;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028GX\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/lifecycle/w0$c$a;", "", "Landroidx/lifecycle/w0$c;", "a", "()Landroidx/lifecycle/w0$c;", "getInstance$annotations", "()V", "instance", "Ly0/a$b;", "", "VIEW_MODEL_KEY", "Ly0/a$b;", "sInstance", "Landroidx/lifecycle/w0$c;", "<init>", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/w0$c$a$a;", "Ly0/a$b;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
            /* renamed from: androidx.lifecycle.w0$c$a$a  reason: collision with other inner class name */
            private static final class C0105a implements a.b<String> {
                @NotNull

                /* renamed from: a  reason: collision with root package name */
                public static final C0105a f12067a = new C0105a();

                private C0105a() {
                }
            }

            private a() {
            }

            public /* synthetic */ a(u uVar) {
                this();
            }

            @JvmStatic
            public static /* synthetic */ void b() {
            }

            @NotNull
            @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
            public final c a() {
                if (c.f12065c == null) {
                    c.f12065c = new c();
                }
                c d10 = c.f12065c;
                f0.m(d10);
                return d10;
            }
        }

        @NotNull
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static final c f() {
            return f12064b.a();
        }

        @NotNull
        public <T extends u0> T a(@NotNull Class<T> cls) {
            f0.p(cls, "modelClass");
            try {
                T newInstance = cls.newInstance();
                f0.o(newInstance, "{\n                modelC…wInstance()\n            }");
                return (u0) newInstance;
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Landroidx/lifecycle/w0$d;", "", "Landroidx/lifecycle/u0;", "viewModel", "Lkotlin/d1;", "d", "<init>", "()V", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 6, 0})
    public static class d {
        public void d(@NotNull u0 u0Var) {
            f0.p(u0Var, "viewModel");
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public w0(@org.jetbrains.annotations.NotNull androidx.lifecycle.a1 r3) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.f0.p(r3, r0)
            androidx.lifecycle.z0 r0 = r3.getViewModelStore()
            java.lang.String r1 = "owner.viewModelStore"
            kotlin.jvm.internal.f0.o(r0, r1)
            androidx.lifecycle.w0$a$a r1 = androidx.lifecycle.w0.a.f12056f
            androidx.lifecycle.w0$b r1 = r1.a(r3)
            y0.a r3 = androidx.lifecycle.x0.a(r3)
            r2.<init>(r0, r1, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.w0.<init>(androidx.lifecycle.a1):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public w0(@org.jetbrains.annotations.NotNull androidx.lifecycle.a1 r3, @org.jetbrains.annotations.NotNull androidx.lifecycle.w0.b r4) {
        /*
            r2 = this;
            java.lang.String r0 = "owner"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "factory"
            kotlin.jvm.internal.f0.p(r4, r0)
            androidx.lifecycle.z0 r0 = r3.getViewModelStore()
            java.lang.String r1 = "owner.viewModelStore"
            kotlin.jvm.internal.f0.o(r0, r1)
            y0.a r3 = androidx.lifecycle.x0.a(r3)
            r2.<init>(r0, r4, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.w0.<init>(androidx.lifecycle.a1, androidx.lifecycle.w0$b):void");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public w0(@NotNull z0 z0Var, @NotNull b bVar) {
        this(z0Var, bVar, (y0.a) null, 4, (u) null);
        f0.p(z0Var, "store");
        f0.p(bVar, "factory");
    }

    @JvmOverloads
    public w0(@NotNull z0 z0Var, @NotNull b bVar, @NotNull y0.a aVar) {
        f0.p(z0Var, "store");
        f0.p(bVar, "factory");
        f0.p(aVar, "defaultCreationExtras");
        this.f12053a = z0Var;
        this.f12054b = bVar;
        this.f12055c = aVar;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w0(z0 z0Var, b bVar, y0.a aVar, int i10, u uVar) {
        this(z0Var, bVar, (i10 & 4) != 0 ? a.C0189a.f16456b : aVar);
    }

    @NotNull
    @MainThread
    public <T extends u0> T a(@NotNull Class<T> cls) {
        f0.p(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NotNull
    @MainThread
    public <T extends u0> T b(@NotNull String str, @NotNull Class<T> cls) {
        T t10;
        f0.p(str, "key");
        f0.p(cls, "modelClass");
        T b10 = this.f12053a.b(str);
        if (cls.isInstance(b10)) {
            b bVar = this.f12054b;
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar != null) {
                f0.o(b10, "viewModel");
                dVar.d(b10);
            }
            if (b10 != null) {
                return b10;
            }
            throw new NullPointerException("null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
        }
        e eVar = new e(this.f12055c);
        eVar.c(c.f12066d, str);
        try {
            t10 = this.f12054b.b(cls, eVar);
        } catch (AbstractMethodError unused) {
            t10 = this.f12054b.a(cls);
        }
        this.f12053a.d(str, t10);
        return t10;
    }
}
