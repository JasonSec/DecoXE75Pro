package rp;

import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.koin.core.definition.BeanDefinition;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\u001d\u0010\n\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lrp/e;", "T", "Lrp/a;", "Lrp/c;", "context", "", "e", "Lkotlin/d1;", "f", "a", "c", "(Lrp/c;)Ljava/lang/Object;", "d", "Ljava/lang/Object;", "value", "Lorg/koin/core/definition/BeanDefinition;", "beanDefinition", "<init>", "(Lorg/koin/core/definition/BeanDefinition;)V", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class e<T> extends a<T> {

    /* renamed from: d  reason: collision with root package name */
    private T f103899d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(@NotNull BeanDefinition<T> beanDefinition) {
        super(beanDefinition);
        f0.q(beanDefinition, "beanDefinition");
    }

    public void a() {
        l f10 = d().f();
        if (f10 != null) {
            d1 d1Var = (d1) f10.invoke(this.f103899d);
        }
        this.f103899d = null;
    }

    public <T> T c(@NotNull c cVar) {
        f0.q(cVar, "context");
        if (this.f103899d == null) {
            this.f103899d = b(cVar);
        }
        T t10 = this.f103899d;
        if (!(t10 instanceof Object)) {
            t10 = null;
        }
        if (t10 != null) {
            return t10;
        }
        throw new IllegalStateException("Single instance created couldn't return value".toString());
    }

    public boolean e(@NotNull c cVar) {
        f0.q(cVar, "context");
        return this.f103899d != null;
    }

    public void f(@NotNull c cVar) {
        f0.q(cVar, "context");
    }
}
