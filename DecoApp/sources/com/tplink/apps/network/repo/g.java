package com.tplink.apps.network.repo;

import com.tplink.apps.network.tmp.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00172\u00020\u0001:\u0003\t\r\u0017B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J@\u0010\t\u001a\u00028\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\u000e\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJH\u0010\r\u001a\u00028\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\u000e\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/network/repo/g;", "", "Lcom/tplink/apps/network/tmp/v;", "P", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "T", "context", "Ljava/lang/Class;", "repositoryClass", "a", "(Lcom/tplink/apps/network/tmp/v;Ljava/lang/Class;)Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "", "key", "b", "(Ljava/lang/String;Lcom/tplink/apps/network/tmp/v;Ljava/lang/Class;)Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "Lcom/tplink/apps/network/repo/g$b;", "Lcom/tplink/apps/network/repo/g$b;", "factory", "Lcom/tplink/apps/network/repo/i;", "Lcom/tplink/apps/network/repo/i;", "repositoryStore", "<init>", "(Lcom/tplink/apps/network/repo/g$b;Lcom/tplink/apps/network/repo/i;)V", "c", "tmp_release"}, k = 1, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static final a f44683c = new a((u) null);
    @NotNull
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    private static final String f44684d = (g.class.getSimpleName() + ".DefaultKey");
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final b f44685a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final i f44686b;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/network/repo/g$a;", "", "", "DEFAULT_KEY", "Ljava/lang/String;", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00028\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\u000e\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/repo/g$b;", "", "Lcom/tplink/apps/network/tmp/v;", "P", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "T", "networkContext", "Ljava/lang/Class;", "repositoryClass", "a", "(Lcom/tplink/apps/network/tmp/v;Ljava/lang/Class;)Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        @NotNull
        <P extends v, T extends TmpNetworkBaseRepository<P>> T a(@NotNull P p10, @NotNull Class<T> cls);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ?\u0010\t\u001a\u00028\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0002\"\u000e\b\u0001\u0010\u0005*\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/apps/network/repo/g$c;", "Lcom/tplink/apps/network/repo/g$b;", "Lcom/tplink/apps/network/tmp/v;", "P", "Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "T", "networkContext", "Ljava/lang/Class;", "repositoryClass", "a", "(Lcom/tplink/apps/network/tmp/v;Ljava/lang/Class;)Lcom/tplink/apps/network/repo/TmpNetworkBaseRepository;", "<init>", "()V", "tmp_release"}, k = 1, mv = {1, 7, 1})
    public static final class c implements b {
        @NotNull
        public <P extends v, T extends TmpNetworkBaseRepository<P>> T a(@NotNull P p10, @NotNull Class<T> cls) {
            f0.p(p10, "networkContext");
            f0.p(cls, "repositoryClass");
            try {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(new Class[]{p10.getClass()});
                declaredConstructor.setAccessible(true);
                T t10 = (TmpNetworkBaseRepository) declaredConstructor.newInstance(new Object[]{p10});
                t10.preloadCacheDataInternal$tmp_release();
                f0.o(t10, "{\n                val co…       repo\n            }");
                return t10;
            } catch (InstantiationException e10) {
                throw new RuntimeException("Cannot create an instance of " + cls, e10);
            } catch (IllegalAccessException e11) {
                throw new RuntimeException("Cannot create an instance of " + cls, e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Cannot create an instance of " + cls, e12);
            } catch (NoSuchMethodException e13) {
                throw new RuntimeException("Cannot create an instance of " + cls, e13);
            }
        }
    }

    public g(@NotNull b bVar, @NotNull i iVar) {
        f0.p(bVar, "factory");
        f0.p(iVar, "repositoryStore");
        this.f44685a = bVar;
        this.f44686b = iVar;
    }

    @NotNull
    public final <P extends v, T extends TmpNetworkBaseRepository<P>> T a(@NotNull P p10, @NotNull Class<T> cls) {
        f0.p(p10, "context");
        f0.p(cls, "repositoryClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(f44684d + ':' + canonicalName, p10, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @NotNull
    public final <P extends v, T extends TmpNetworkBaseRepository<P>> T b(@NotNull String str, @NotNull P p10, @NotNull Class<T> cls) {
        f0.p(str, "key");
        f0.p(p10, "context");
        f0.p(cls, "repositoryClass");
        T b10 = this.f44686b.b(str);
        if (cls.isInstance(b10)) {
            f0.n(b10, "null cannot be cast to non-null type T of com.tplink.apps.network.repo.TmpNetworkRepositoryProvider.get");
            return b10;
        }
        T a10 = this.f44685a.a(p10, cls);
        this.f44686b.c(str, a10);
        return a10;
    }
}
