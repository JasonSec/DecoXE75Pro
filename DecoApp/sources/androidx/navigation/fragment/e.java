package androidx.navigation.fragment;

import androidx.annotation.IdRes;
import androidx.fragment.app.DialogFragment;
import androidx.navigation.z;
import gm.l;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.n0;
import kotlin.reflect.d;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0003H\b\u001a?\u0010\u000b\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00032\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH\bø\u0001\u0000\u001a!\u0010\u000e\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\b\u001a=\u0010\u000f\u001a\u00020\u0005\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0017\u0010\n\u001a\u0013\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0002\b\tH\bø\u0001\u0000\u0002\u0007\n\u0005\b20\u0001¨\u0006\u0010"}, d2 = {"Landroidx/fragment/app/DialogFragment;", "F", "Landroidx/navigation/z;", "", "id", "Lkotlin/d1;", "a", "Lkotlin/Function1;", "Landroidx/navigation/fragment/d;", "Lkotlin/ExtensionFunctionType;", "builder", "b", "", "route", "c", "d", "navigation-fragment_release"}, k = 2, mv = {1, 6, 0})
public final class e {
    @Deprecated(message = "Use routes to create your DialogFragmentDestination instead", replaceWith = @ReplaceWith(expression = "dialog<F>(route = id.toString())", imports = {}))
    public static final /* synthetic */ <F extends DialogFragment> void a(z zVar, @IdRes int i10) {
        f0.p(zVar, "<this>");
        f0.y(4, "F");
        zVar.m(new d((c) zVar.n().e(c.class), i10, (d<? extends DialogFragment>) n0.d(DialogFragment.class)));
    }

    @Deprecated(message = "Use routes to create your DialogFragmentDestination instead", replaceWith = @ReplaceWith(expression = "dialog<F>(route = id.toString()) { builder.invoke() }", imports = {}))
    public static final /* synthetic */ <F extends DialogFragment> void b(z zVar, @IdRes int i10, l<? super d, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(lVar, "builder");
        f0.y(4, "F");
        d dVar = new d((c) zVar.n().e(c.class), i10, (d<? extends DialogFragment>) n0.d(DialogFragment.class));
        lVar.invoke(dVar);
        zVar.m(dVar);
    }

    public static final /* synthetic */ <F extends DialogFragment> void c(z zVar, String str) {
        f0.p(zVar, "<this>");
        f0.p(str, "route");
        f0.y(4, "F");
        zVar.m(new d((c) zVar.n().e(c.class), str, (d<? extends DialogFragment>) n0.d(DialogFragment.class)));
    }

    public static final /* synthetic */ <F extends DialogFragment> void d(z zVar, String str, l<? super d, d1> lVar) {
        f0.p(zVar, "<this>");
        f0.p(str, "route");
        f0.p(lVar, "builder");
        f0.y(4, "F");
        d dVar = new d((c) zVar.n().e(c.class), str, (d<? extends DialogFragment>) n0.d(DialogFragment.class));
        lVar.invoke(dVar);
        zVar.m(dVar);
    }
}
