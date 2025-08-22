package androidx.activity.result;

import b.a;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a[\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\r\u001aS\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u00022\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0005\u001a\u00028\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"I", "O", "Landroidx/activity/result/b;", "Lb/a;", "contract", "input", "Landroidx/activity/result/ActivityResultRegistry;", "registry", "Lkotlin/Function1;", "Lkotlin/d1;", "callback", "Landroidx/activity/result/g;", "c", "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Landroidx/activity/result/ActivityResultRegistry;Lgm/l;)Landroidx/activity/result/g;", "d", "(Landroidx/activity/result/b;Lb/a;Ljava/lang/Object;Lgm/l;)Landroidx/activity/result/g;", "activity-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class e {
    @NotNull
    public static final <I, O> g<d1> c(@NotNull b bVar, @NotNull a<I, O> aVar, I i10, @NotNull ActivityResultRegistry activityResultRegistry, @NotNull l<? super O, d1> lVar) {
        f0.p(bVar, "<this>");
        f0.p(aVar, "contract");
        f0.p(activityResultRegistry, "registry");
        f0.p(lVar, "callback");
        g<I> registerForActivityResult = bVar.registerForActivityResult(aVar, activityResultRegistry, new d(lVar));
        f0.o(registerForActivityResult, "registerForActivityResul…egistry) { callback(it) }");
        return new ActivityResultCallerLauncher(registerForActivityResult, aVar, i10);
    }

    @NotNull
    public static final <I, O> g<d1> d(@NotNull b bVar, @NotNull a<I, O> aVar, I i10, @NotNull l<? super O, d1> lVar) {
        f0.p(bVar, "<this>");
        f0.p(aVar, "contract");
        f0.p(lVar, "callback");
        g<I> registerForActivityResult = bVar.registerForActivityResult(aVar, new c(lVar));
        f0.o(registerForActivityResult, "registerForActivityResul…ontract) { callback(it) }");
        return new ActivityResultCallerLauncher(registerForActivityResult, aVar, i10);
    }

    /* access modifiers changed from: private */
    public static final void e(l lVar, Object obj) {
        f0.p(lVar, "$callback");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void f(l lVar, Object obj) {
        f0.p(lVar, "$callback");
        lVar.invoke(obj);
    }
}
