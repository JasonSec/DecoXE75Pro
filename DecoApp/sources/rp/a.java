package rp;

import gm.l;
import gm.p;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.koin.core.KoinApplication;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.error.InstanceCreationException;
import org.koin.core.logger.Level;
import org.koin.core.scope.Scope;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u0005*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\fB\u0015\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\r¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0005\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H&J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\nH&R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\r8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lrp/a;", "T", "", "Lrp/c;", "context", "c", "(Lrp/c;)Ljava/lang/Object;", "b", "", "e", "Lkotlin/d1;", "f", "a", "Lorg/koin/core/definition/BeanDefinition;", "Lorg/koin/core/definition/BeanDefinition;", "d", "()Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public abstract class a<T> {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f103891b = "\n\t";

    /* renamed from: c  reason: collision with root package name */
    public static final C0741a f103892c = new C0741a((u) null);
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final BeanDefinition<T> f103893a;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lrp/a$a;", "", "", "ERROR_SEPARATOR", "Ljava/lang/String;", "<init>", "()V", "koin-core"}, k = 1, mv = {1, 4, 0})
    /* renamed from: rp.a$a  reason: collision with other inner class name */
    public static final class C0741a {
        private C0741a() {
        }

        public /* synthetic */ C0741a(u uVar) {
            this();
        }
    }

    public a(@NotNull BeanDefinition<T> beanDefinition) {
        f0.q(beanDefinition, "beanDefinition");
        this.f103893a = beanDefinition;
    }

    public abstract void a();

    public <T> T b(@NotNull c cVar) {
        f0.q(cVar, "context");
        KoinApplication.a aVar = KoinApplication.f103498c;
        if (aVar.b().e(Level.DEBUG)) {
            aVar.b().a("| create instance for " + this.f103893a);
        }
        try {
            tp.a b10 = cVar.b();
            p<Scope, tp.a, T> c10 = this.f103893a.c();
            Scope c11 = cVar.c();
            if (c11 != null) {
                return c10.invoke(c11, b10);
            }
            throw new IllegalStateException("Can't execute definition instance while this context is not registered against any Koin instance".toString());
        } catch (Exception e10) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(e10.toString());
            sb2.append(f103891b);
            StackTraceElement[] stackTrace = e10.getStackTrace();
            f0.h(stackTrace, "e.stackTrace");
            ArrayList arrayList = new ArrayList();
            for (StackTraceElement stackTraceElement : stackTrace) {
                f0.h(stackTraceElement, "it");
                String className = stackTraceElement.getClassName();
                f0.h(className, "it.className");
                if (!(!StringsKt__StringsKt.V2(className, "sun.reflect", false, 2, (Object) null))) {
                    break;
                }
                arrayList.add(stackTraceElement);
            }
            sb2.append(CollectionsKt___CollectionsKt.h3(arrayList, f103891b, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (l) null, 62, (Object) null));
            KoinApplication.f103498c.b().b("Instance creation error : could not create instance for " + this.f103893a + kl.a.f87086c + sb2.toString());
            throw new InstanceCreationException("Could not create instance for " + this.f103893a, e10);
        }
    }

    public abstract <T> T c(@NotNull c cVar);

    @NotNull
    public final BeanDefinition<T> d() {
        return this.f103893a;
    }

    public abstract boolean e(@NotNull c cVar);

    public abstract void f(@NotNull c cVar);
}
