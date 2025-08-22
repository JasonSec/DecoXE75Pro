package com.tplink.design.bottomsheet.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.view.menu.f;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b1\u00102J6\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0002J\u0018\u0010\u0013\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0002J\u000e\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0002J<\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0007JJ\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007R\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R\u0016\u0010&\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010%R\u0016\u0010'\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\n\u0010(R\u0016\u0010,\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020\t0-8F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/design/bottomsheet/adapter/b;", "", "", "dividerBackground", "titleTextColor", "itemTextColor", "itemBackground", "tintColor", "", "Lcom/tplink/design/bottomsheet/adapter/e;", "e", "Landroid/view/Menu;", "menu", "Lkotlin/d1;", "i", "mode", "j", "", "title", "d", "b", "id", "Landroid/graphics/drawable/Drawable;", "icon", "c", "backgroundDrawable", "backgroundColor", "Lcom/tplink/design/bottomsheet/adapter/g;", "itemClickListener", "Landroid/view/View;", "f", "Landroid/content/Context;", "a", "Landroid/content/Context;", "mContext", "Ljava/util/List;", "mItems", "I", "mTitles", "mMode", "Landroid/view/Menu;", "mMenu", "", "Z", "mFromMenu", "", "h", "()Ljava/util/List;", "items", "<init>", "(Landroid/content/Context;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class b {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Context f46049a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private List<e> f46050b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private int f46051c;

    /* renamed from: d  reason: collision with root package name */
    private int f46052d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Menu f46053e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f46054f;

    public b(@NotNull Context context) {
        f0.p(context, "mContext");
        this.f46049a = context;
    }

    private final List<e> e(int i10, int i11, int i12, int i13, int i14) {
        int i15 = i12;
        int i16 = i13;
        int i17 = i14;
        ArrayList arrayList = new ArrayList();
        int i18 = 0;
        this.f46051c = 0;
        Menu menu = this.f46053e;
        f0.m(menu);
        int size = menu.size();
        int i19 = 0;
        boolean z10 = false;
        while (i19 < size) {
            Menu menu2 = this.f46053e;
            f0.m(menu2);
            MenuItem item = menu2.getItem(i19);
            if (!item.isVisible()) {
                int i20 = i10;
                int i21 = i11;
            } else if (item.hasSubMenu()) {
                SubMenu subMenu = item.getSubMenu();
                if (i19 == 0 || !z10) {
                    int i22 = i10;
                } else {
                    if ((this.f46052d != 1 ? 1 : i18) != 0) {
                        arrayList.add(new c(i10));
                    } else {
                        throw new IllegalArgumentException("MODE_GRID can't have submenus. Use MODE_LIST instead".toString());
                    }
                }
                CharSequence title = item.getTitle();
                if (title == null || f0.g(title, "")) {
                    int i23 = i11;
                } else {
                    arrayList.add(new d(title.toString(), i11));
                    this.f46051c++;
                }
                if (subMenu != null) {
                    int size2 = subMenu.size();
                    for (int i24 = i18; i24 < size2; i24++) {
                        MenuItem item2 = subMenu.getItem(i24);
                        if (item2.isVisible()) {
                            f0.o(item2, "subItem");
                            arrayList.add(new h(item2, i15, i16, i17));
                            z10 = true;
                        }
                    }
                }
            } else {
                int i25 = i10;
                int i26 = i11;
                f0.o(item, "item");
                arrayList.add(new h(item, i15, i16, i17));
            }
            i19++;
            i18 = 0;
        }
        return arrayList;
    }

    /* access modifiers changed from: private */
    public static final void g(b bVar, f fVar, RecyclerView recyclerView, int i10) {
        f0.p(bVar, "this$0");
        f0.p(fVar, "$adapter");
        f0.p(recyclerView, "$recyclerView");
        fVar.i((int) ((((float) recyclerView.getWidth()) - (((float) 2) * ((float) bVar.f46049a.getResources().getDimensionPixelSize(b.f.tpds_bottomsheet_grid_horizontal_margin)))) / ((float) i10)));
        recyclerView.setAdapter(fVar);
    }

    public final void b(int i10) {
        this.f46050b.add(new c(i10));
    }

    @SuppressLint({"RestrictedApi"})
    public final void c(int i10, @Nullable String str, @Nullable Drawable drawable, int i11, int i12, int i13) {
        if (this.f46053e == null) {
            this.f46053e = new f(this.f46049a);
        }
        Menu menu = this.f46053e;
        f0.m(menu);
        MenuItem add = menu.add(0, i10, 0, str);
        add.setIcon(drawable);
        List<e> list = this.f46050b;
        f0.o(add, "item");
        list.add(new h(add, i11, i12, i13));
    }

    public final void d(@Nullable String str, int i10) {
        List<e> list = this.f46050b;
        f0.m(str);
        list.add(new d(str, i10));
    }

    @NotNull
    @SuppressLint({"InflateParams"})
    public final View f(int i10, int i11, int i12, int i13, int i14, int i15, int i16, @Nullable g gVar) {
        if (this.f46054f) {
            this.f46050b = e(i13, i10, i14, i15, i16);
        }
        View inflate = LayoutInflater.from(this.f46049a).inflate(this.f46052d == 1 ? b.k.tpds_bottomsheetbuilder_sheet_grid : b.k.tpds_bottomsheetbuilder_sheet_list, (ViewGroup) null);
        View findViewById = inflate.findViewById(b.h.recyclerView);
        f0.n(findViewById, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        recyclerView.setHasFixedSize(true);
        if (i11 != 0) {
            inflate.setBackgroundResource(i11);
        } else if (i12 != 0) {
            inflate.setBackgroundColor(i12);
        }
        if (this.f46051c == 1 && this.f46052d == 0) {
            e eVar = this.f46050b.get(0);
            View findViewById2 = inflate.findViewById(b.h.textView);
            f0.n(findViewById2, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) findViewById2;
            if (eVar instanceof d) {
                textView.setVisibility(0);
                textView.setText(eVar.getTitle());
                if (i10 != 0) {
                    textView.setTextColor(i10);
                }
                this.f46050b.remove(0);
            }
        }
        f fVar = new f(this.f46050b, this.f46052d, gVar);
        if (this.f46052d == 0) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.f46049a));
            recyclerView.setAdapter(fVar);
        } else {
            int integer = this.f46049a.getResources().getInteger(b.i.tpds_bottomsheet_grid_columns);
            recyclerView.setLayoutManager(new GridLayoutManager(this.f46049a, integer));
            recyclerView.post(new a(this, fVar, recyclerView, integer));
        }
        f0.o(inflate, "sheet");
        return inflate;
    }

    @NotNull
    public final List<e> h() {
        return this.f46050b;
    }

    public final void i(@Nullable Menu menu) {
        this.f46053e = menu;
        this.f46054f = true;
    }

    public final void j(int i10) {
        this.f46052d = i10;
    }
}
