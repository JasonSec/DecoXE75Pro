package androidx.core.view;

import android.view.Menu;
import android.view.MenuItem;
import com.tplink.lib.networktoolsbox.common.utils.h;
import gm.l;
import gm.p;
import hm.d;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.sequences.m;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n\u001a\u0015\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\u0002\u001a\u0015\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\n\u001a\r\u0010\n\u001a\u00020\u0006*\u00020\u0000H\b\u001a\r\u0010\u000b\u001a\u00020\u0006*\u00020\u0000H\b\u001a3\u0010\u0010\u001a\u00020\b*\u00020\u00002!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\b0\fH\bø\u0001\u0000\u001aH\u0010\u0012\u001a\u00020\b*\u00020\u000026\u0010\u000f\u001a2\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\b0\u0011H\bø\u0001\u0000\u001a\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u0013*\u00020\u0000H\u0002\u001a\u0015\u0010\u0015\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\b\"\u0016\u0010\u0018\u001a\u00020\u0001*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017\"\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\u0002\u0007\n\u0005\b20\u0001¨\u0006\u001d"}, d2 = {"Landroid/view/Menu;", "", "index", "Landroid/view/MenuItem;", "d", "item", "", "a", "Lkotlin/d1;", "j", "g", "h", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "action", "b", "Lkotlin/Function2;", "c", "", "i", "k", "f", "(Landroid/view/Menu;)I", "size", "Lkotlin/sequences/m;", "e", "(Landroid/view/Menu;)Lkotlin/sequences/m;", "children", "core-ktx_release"}, k = 2, mv = {1, 7, 1})
public final class d1 {

    @Metadata(d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0002¨\u0006\u0005"}, d2 = {"androidx/core/view/d1$a", "Lkotlin/sequences/m;", "Landroid/view/MenuItem;", "", "iterator", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements m<MenuItem> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Menu f9817a;

        a(Menu menu) {
            this.f9817a = menu;
        }

        @NotNull
        public Iterator<MenuItem> iterator() {
            return d1.i(this.f9817a);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\u0004\u001a\u00020\u0003H\u0002J\t\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016R\u0016\u0010\n\u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\t¨\u0006\u000b"}, d2 = {"androidx/core/view/d1$b", "", "Landroid/view/MenuItem;", "", "hasNext", "a", "Lkotlin/d1;", "remove", "", "I", "index", "core-ktx_release"}, k = 1, mv = {1, 7, 1})
    public static final class b implements Iterator<MenuItem>, d {

        /* renamed from: a  reason: collision with root package name */
        private int f9818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Menu f9819b;

        b(Menu menu) {
            this.f9819b = menu;
        }

        @NotNull
        /* renamed from: a */
        public MenuItem next() {
            Menu menu = this.f9819b;
            int i10 = this.f9818a;
            this.f9818a = i10 + 1;
            MenuItem item = menu.getItem(i10);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }

        public boolean hasNext() {
            return this.f9818a < this.f9819b.size();
        }

        public void remove() {
            kotlin.d1 d1Var;
            Menu menu = this.f9819b;
            int i10 = this.f9818a - 1;
            this.f9818a = i10;
            MenuItem item = menu.getItem(i10);
            if (item != null) {
                f0.o(item, "getItem(index)");
                menu.removeItem(item.getItemId());
                d1Var = kotlin.d1.f92397a;
            } else {
                d1Var = null;
            }
            if (d1Var == null) {
                throw new IndexOutOfBoundsException();
            }
        }
    }

    public static final boolean a(@NotNull Menu menu, @NotNull MenuItem menuItem) {
        f0.p(menu, "<this>");
        f0.p(menuItem, "item");
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (f0.g(menu.getItem(i10), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void b(@NotNull Menu menu, @NotNull l<? super MenuItem, kotlin.d1> lVar) {
        f0.p(menu, "<this>");
        f0.p(lVar, h.f54092e);
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = menu.getItem(i10);
            f0.o(item, "getItem(index)");
            lVar.invoke(item);
        }
    }

    public static final void c(@NotNull Menu menu, @NotNull p<? super Integer, ? super MenuItem, kotlin.d1> pVar) {
        f0.p(menu, "<this>");
        f0.p(pVar, h.f54092e);
        int size = menu.size();
        for (int i10 = 0; i10 < size; i10++) {
            Integer valueOf = Integer.valueOf(i10);
            MenuItem item = menu.getItem(i10);
            f0.o(item, "getItem(index)");
            pVar.invoke(valueOf, item);
        }
    }

    @NotNull
    public static final MenuItem d(@NotNull Menu menu, int i10) {
        f0.p(menu, "<this>");
        MenuItem item = menu.getItem(i10);
        f0.o(item, "getItem(index)");
        return item;
    }

    @NotNull
    public static final m<MenuItem> e(@NotNull Menu menu) {
        f0.p(menu, "<this>");
        return new a(menu);
    }

    public static final int f(@NotNull Menu menu) {
        f0.p(menu, "<this>");
        return menu.size();
    }

    public static final boolean g(@NotNull Menu menu) {
        f0.p(menu, "<this>");
        return menu.size() == 0;
    }

    public static final boolean h(@NotNull Menu menu) {
        f0.p(menu, "<this>");
        return menu.size() != 0;
    }

    @NotNull
    public static final Iterator<MenuItem> i(@NotNull Menu menu) {
        f0.p(menu, "<this>");
        return new b(menu);
    }

    public static final void j(@NotNull Menu menu, @NotNull MenuItem menuItem) {
        f0.p(menu, "<this>");
        f0.p(menuItem, "item");
        menu.removeItem(menuItem.getItemId());
    }

    public static final void k(@NotNull Menu menu, int i10) {
        kotlin.d1 d1Var;
        f0.p(menu, "<this>");
        MenuItem item = menu.getItem(i10);
        if (item != null) {
            menu.removeItem(item.getItemId());
            d1Var = kotlin.d1.f92397a;
        } else {
            d1Var = null;
        }
        if (d1Var == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
