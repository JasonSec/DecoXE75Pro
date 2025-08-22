package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Dimension;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.r;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.f0;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.a0;
import java.util.ArrayList;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class s implements m {
    public static final int D = 0;
    private static final String E = "android:menu:list";
    private static final String F = "android:menu:adapter";
    private static final String G = "android:menu:header";
    int A;
    private int B = -1;
    final View.OnClickListener C = new a();

    /* renamed from: a  reason: collision with root package name */
    private NavigationMenuView f24135a;

    /* renamed from: b  reason: collision with root package name */
    LinearLayout f24136b;

    /* renamed from: c  reason: collision with root package name */
    private m.a f24137c;

    /* renamed from: d  reason: collision with root package name */
    androidx.appcompat.view.menu.f f24138d;

    /* renamed from: e  reason: collision with root package name */
    private int f24139e;

    /* renamed from: f  reason: collision with root package name */
    c f24140f;

    /* renamed from: g  reason: collision with root package name */
    LayoutInflater f24141g;

    /* renamed from: h  reason: collision with root package name */
    int f24142h = 0;
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    ColorStateList f24143i;

    /* renamed from: j  reason: collision with root package name */
    int f24144j = 0;

    /* renamed from: k  reason: collision with root package name */
    ColorStateList f24145k;

    /* renamed from: l  reason: collision with root package name */
    ColorStateList f24146l;

    /* renamed from: m  reason: collision with root package name */
    Drawable f24147m;

    /* renamed from: n  reason: collision with root package name */
    RippleDrawable f24148n;

    /* renamed from: o  reason: collision with root package name */
    int f24149o;
    @Px

    /* renamed from: p  reason: collision with root package name */
    int f24150p;

    /* renamed from: q  reason: collision with root package name */
    int f24151q;

    /* renamed from: r  reason: collision with root package name */
    int f24152r;
    @Px

    /* renamed from: s  reason: collision with root package name */
    int f24153s;
    @Px

    /* renamed from: t  reason: collision with root package name */
    int f24154t;
    @Px

    /* renamed from: u  reason: collision with root package name */
    int f24155u;
    @Px

    /* renamed from: v  reason: collision with root package name */
    int f24156v;

    /* renamed from: w  reason: collision with root package name */
    boolean f24157w;

    /* renamed from: x  reason: collision with root package name */
    boolean f24158x = true;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public int f24159y;

    /* renamed from: z  reason: collision with root package name */
    private int f24160z;

    class a implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        private sb.c f24162b;

        a() {
        }

        public void onClick(View view) {
            if (this.f24162b == null) {
                this.f24162b = new sb.c();
            }
            boolean z10 = true;
            if (!this.f24162b.b(sb.d.b("com/google/android/material/internal/NavigationMenuPresenter$1", "onClick", new Object[]{view}))) {
                s.this.Z(true);
                androidx.appcompat.view.menu.i itemData = ((NavigationMenuItemView) view).getItemData();
                s sVar = s.this;
                boolean P = sVar.f24138d.P(itemData, sVar, 0);
                if (itemData == null || !itemData.isCheckable() || !P) {
                    z10 = false;
                } else {
                    s.this.f24140f.q(itemData);
                }
                s.this.Z(false);
                if (z10) {
                    s.this.i(false);
                }
            }
        }
    }

    private static class b extends l {
        public b(View view) {
            super(view);
        }
    }

    private class c extends RecyclerView.Adapter<l> {

        /* renamed from: e  reason: collision with root package name */
        private static final String f24163e = "android:menu:checked";

        /* renamed from: f  reason: collision with root package name */
        private static final String f24164f = "android:menu:action_views";

        /* renamed from: g  reason: collision with root package name */
        private static final int f24165g = 0;

        /* renamed from: h  reason: collision with root package name */
        private static final int f24166h = 1;

        /* renamed from: i  reason: collision with root package name */
        private static final int f24167i = 2;

        /* renamed from: j  reason: collision with root package name */
        private static final int f24168j = 3;

        /* renamed from: a  reason: collision with root package name */
        private final ArrayList<e> f24169a = new ArrayList<>();

        /* renamed from: b  reason: collision with root package name */
        private androidx.appcompat.view.menu.i f24170b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f24171c;

        class a extends androidx.core.view.a {

            /* renamed from: d  reason: collision with root package name */
            final /* synthetic */ int f24173d;

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ boolean f24174e;

            a(int i10, boolean z10) {
                this.f24173d = i10;
                this.f24174e = z10;
            }

            public void C(@NonNull View view, @NonNull f0 f0Var) {
                super.C(view, f0Var);
                f0Var.c1(f0.d.h(c.this.f(this.f24173d), 1, 1, 1, this.f24174e, view.isSelected()));
            }
        }

        c() {
            n();
        }

        /* access modifiers changed from: private */
        public int f(int i10) {
            int i11 = i10;
            for (int i12 = 0; i12 < i10; i12++) {
                if (s.this.f24140f.getItemViewType(i12) == 2) {
                    i11--;
                }
            }
            return s.this.f24136b.getChildCount() == 0 ? i11 - 1 : i11;
        }

        private void g(int i10, int i11) {
            while (i10 < i11) {
                ((g) this.f24169a.get(i10)).f24179b = true;
                i10++;
            }
        }

        private void n() {
            if (!this.f24171c) {
                boolean z10 = true;
                this.f24171c = true;
                this.f24169a.clear();
                this.f24169a.add(new d());
                int size = s.this.f24138d.H().size();
                int i10 = -1;
                int i11 = 0;
                boolean z11 = false;
                int i12 = 0;
                while (i11 < size) {
                    androidx.appcompat.view.menu.i iVar = s.this.f24138d.H().get(i11);
                    if (iVar.isChecked()) {
                        q(iVar);
                    }
                    if (iVar.isCheckable()) {
                        iVar.w(false);
                    }
                    if (iVar.hasSubMenu()) {
                        SubMenu subMenu = iVar.getSubMenu();
                        if (subMenu.hasVisibleItems()) {
                            if (i11 != 0) {
                                this.f24169a.add(new f(s.this.A, 0));
                            }
                            this.f24169a.add(new g(iVar));
                            int size2 = this.f24169a.size();
                            int size3 = subMenu.size();
                            int i13 = 0;
                            boolean z12 = false;
                            while (i13 < size3) {
                                androidx.appcompat.view.menu.i iVar2 = (androidx.appcompat.view.menu.i) subMenu.getItem(i13);
                                if (iVar2.isVisible()) {
                                    if (!z12 && iVar2.getIcon() != null) {
                                        z12 = z10;
                                    }
                                    if (iVar2.isCheckable()) {
                                        iVar2.w(false);
                                    }
                                    if (iVar.isChecked()) {
                                        q(iVar);
                                    }
                                    this.f24169a.add(new g(iVar2));
                                }
                                i13++;
                                z10 = true;
                            }
                            if (z12) {
                                g(size2, this.f24169a.size());
                            }
                        }
                    } else {
                        int groupId = iVar.getGroupId();
                        if (groupId != i10) {
                            i12 = this.f24169a.size();
                            z11 = iVar.getIcon() != null;
                            if (i11 != 0) {
                                i12++;
                                ArrayList<e> arrayList = this.f24169a;
                                int i14 = s.this.A;
                                arrayList.add(new f(i14, i14));
                            }
                        } else if (!z11 && iVar.getIcon() != null) {
                            g(i12, this.f24169a.size());
                            z11 = true;
                        }
                        g gVar = new g(iVar);
                        gVar.f24179b = z11;
                        this.f24169a.add(gVar);
                        i10 = groupId;
                    }
                    i11++;
                    z10 = true;
                }
                this.f24171c = false;
            }
        }

        private void p(View view, int i10, boolean z10) {
            ViewCompat.B1(view, new a(i10, z10));
        }

        public int getItemCount() {
            return this.f24169a.size();
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public int getItemViewType(int i10) {
            e eVar = this.f24169a.get(i10);
            if (eVar instanceof f) {
                return 2;
            }
            if (eVar instanceof d) {
                return 3;
            }
            if (eVar instanceof g) {
                return ((g) eVar).a().hasSubMenu() ? 1 : 0;
            }
            throw new RuntimeException("Unknown item type.");
        }

        @NonNull
        public Bundle h() {
            Bundle bundle = new Bundle();
            androidx.appcompat.view.menu.i iVar = this.f24170b;
            if (iVar != null) {
                bundle.putInt(f24163e, iVar.getItemId());
            }
            SparseArray sparseArray = new SparseArray();
            int size = this.f24169a.size();
            for (int i10 = 0; i10 < size; i10++) {
                e eVar = this.f24169a.get(i10);
                if (eVar instanceof g) {
                    androidx.appcompat.view.menu.i a10 = ((g) eVar).a();
                    View actionView = a10 != null ? a10.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray.put(a10.getItemId(), parcelableSparseArray);
                    }
                }
            }
            bundle.putSparseParcelableArray(f24164f, sparseArray);
            return bundle;
        }

        public androidx.appcompat.view.menu.i i() {
            return this.f24170b;
        }

        /* access modifiers changed from: package-private */
        public int j() {
            int i10 = s.this.f24136b.getChildCount() == 0 ? 0 : 1;
            for (int i11 = 0; i11 < s.this.f24140f.getItemCount(); i11++) {
                int itemViewType = s.this.f24140f.getItemViewType(i11);
                if (itemViewType == 0 || itemViewType == 1) {
                    i10++;
                }
            }
            return i10;
        }

        /* renamed from: k */
        public void onBindViewHolder(@NonNull l lVar, int i10) {
            boolean z10;
            View view;
            int itemViewType = getItemViewType(i10);
            if (itemViewType != 0) {
                z10 = true;
                if (itemViewType == 1) {
                    TextView textView = (TextView) lVar.f13134a;
                    textView.setText(((g) this.f24169a.get(i10)).a().getTitle());
                    int i11 = s.this.f24142h;
                    if (i11 != 0) {
                        TextViewCompat.E(textView, i11);
                    }
                    textView.setPadding(s.this.f24155u, textView.getPaddingTop(), s.this.f24156v, textView.getPaddingBottom());
                    ColorStateList colorStateList = s.this.f24143i;
                    view = textView;
                    if (colorStateList != null) {
                        textView.setTextColor(colorStateList);
                        view = textView;
                    }
                } else if (itemViewType == 2) {
                    f fVar = (f) this.f24169a.get(i10);
                    lVar.f13134a.setPadding(s.this.f24153s, fVar.b(), s.this.f24154t, fVar.a());
                    return;
                } else if (itemViewType == 3) {
                    view = lVar.f13134a;
                } else {
                    return;
                }
            } else {
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) lVar.f13134a;
                navigationMenuItemView.setIconTintList(s.this.f24146l);
                int i12 = s.this.f24144j;
                if (i12 != 0) {
                    navigationMenuItemView.setTextAppearance(i12);
                }
                ColorStateList colorStateList2 = s.this.f24145k;
                if (colorStateList2 != null) {
                    navigationMenuItemView.setTextColor(colorStateList2);
                }
                Drawable drawable = s.this.f24147m;
                ViewCompat.I1(navigationMenuItemView, drawable != null ? drawable.getConstantState().newDrawable() : null);
                RippleDrawable rippleDrawable = s.this.f24148n;
                if (rippleDrawable != null) {
                    navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
                }
                g gVar = (g) this.f24169a.get(i10);
                navigationMenuItemView.setNeedsEmptyIcon(gVar.f24179b);
                s sVar = s.this;
                int i13 = sVar.f24149o;
                int i14 = sVar.f24150p;
                navigationMenuItemView.setPadding(i13, i14, i13, i14);
                navigationMenuItemView.setIconPadding(s.this.f24151q);
                s sVar2 = s.this;
                if (sVar2.f24157w) {
                    navigationMenuItemView.setIconSize(sVar2.f24152r);
                }
                navigationMenuItemView.setMaxLines(s.this.f24159y);
                z10 = false;
                navigationMenuItemView.d(gVar.a(), 0);
                view = navigationMenuItemView;
            }
            p(view, i10, z10);
        }

        @Nullable
        /* renamed from: l */
        public l onCreateViewHolder(ViewGroup viewGroup, int i10) {
            if (i10 == 0) {
                s sVar = s.this;
                return new i(sVar.f24141g, viewGroup, sVar.C);
            } else if (i10 == 1) {
                return new k(s.this.f24141g, viewGroup);
            } else {
                if (i10 == 2) {
                    return new j(s.this.f24141g, viewGroup);
                }
                if (i10 != 3) {
                    return null;
                }
                return new b(s.this.f24136b);
            }
        }

        /* renamed from: m */
        public void onViewRecycled(l lVar) {
            if (lVar instanceof i) {
                ((NavigationMenuItemView) lVar.f13134a).G();
            }
        }

        public void o(@NonNull Bundle bundle) {
            androidx.appcompat.view.menu.i a10;
            View actionView;
            ParcelableSparseArray parcelableSparseArray;
            androidx.appcompat.view.menu.i a11;
            int i10 = bundle.getInt(f24163e, 0);
            if (i10 != 0) {
                this.f24171c = true;
                int size = this.f24169a.size();
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        break;
                    }
                    e eVar = this.f24169a.get(i11);
                    if ((eVar instanceof g) && (a11 = ((g) eVar).a()) != null && a11.getItemId() == i10) {
                        q(a11);
                        break;
                    }
                    i11++;
                }
                this.f24171c = false;
                n();
            }
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f24164f);
            if (sparseParcelableArray != null) {
                int size2 = this.f24169a.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    e eVar2 = this.f24169a.get(i12);
                    if (!(!(eVar2 instanceof g) || (a10 = ((g) eVar2).a()) == null || (actionView = a10.getActionView()) == null || (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray.get(a10.getItemId())) == null)) {
                        actionView.restoreHierarchyState(parcelableSparseArray);
                    }
                }
            }
        }

        public void q(@NonNull androidx.appcompat.view.menu.i iVar) {
            if (this.f24170b != iVar && iVar.isCheckable()) {
                androidx.appcompat.view.menu.i iVar2 = this.f24170b;
                if (iVar2 != null) {
                    iVar2.setChecked(false);
                }
                this.f24170b = iVar;
                iVar.setChecked(true);
            }
        }

        public void r(boolean z10) {
            this.f24171c = z10;
        }

        public void s() {
            n();
            notifyDataSetChanged();
        }
    }

    private static class d implements e {
        d() {
        }
    }

    private interface e {
    }

    private static class f implements e {

        /* renamed from: a  reason: collision with root package name */
        private final int f24176a;

        /* renamed from: b  reason: collision with root package name */
        private final int f24177b;

        public f(int i10, int i11) {
            this.f24176a = i10;
            this.f24177b = i11;
        }

        public int a() {
            return this.f24177b;
        }

        public int b() {
            return this.f24176a;
        }
    }

    private static class g implements e {

        /* renamed from: a  reason: collision with root package name */
        private final androidx.appcompat.view.menu.i f24178a;

        /* renamed from: b  reason: collision with root package name */
        boolean f24179b;

        g(androidx.appcompat.view.menu.i iVar) {
            this.f24178a = iVar;
        }

        public androidx.appcompat.view.menu.i a() {
            return this.f24178a;
        }
    }

    private class h extends a0 {
        h(@NonNull RecyclerView recyclerView) {
            super(recyclerView);
        }

        public void C(View view, @NonNull f0 f0Var) {
            super.C(view, f0Var);
            f0Var.b1(f0.c.e(s.this.f24140f.j(), 1, false));
        }
    }

    private static class i extends l {
        public i(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            super(layoutInflater.inflate(a.k.design_navigation_item, viewGroup, false));
            this.f13134a.setOnClickListener(onClickListener);
        }
    }

    private static class j extends l {
        public j(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(a.k.design_navigation_item_separator, viewGroup, false));
        }
    }

    private static class k extends l {
        public k(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup) {
            super(layoutInflater.inflate(a.k.design_navigation_item_subheader, viewGroup, false));
        }
    }

    private static abstract class l extends RecyclerView.a0 {
        public l(View view) {
            super(view);
        }
    }

    private void a0() {
        int i10 = (this.f24136b.getChildCount() != 0 || !this.f24158x) ? 0 : this.f24160z;
        NavigationMenuView navigationMenuView = this.f24135a;
        navigationMenuView.setPadding(0, i10, 0, navigationMenuView.getPaddingBottom());
    }

    @Px
    public int A() {
        return this.f24156v;
    }

    @Px
    public int B() {
        return this.f24155u;
    }

    public View C(@LayoutRes int i10) {
        View inflate = this.f24141g.inflate(i10, this.f24136b, false);
        m(inflate);
        return inflate;
    }

    public boolean D() {
        return this.f24158x;
    }

    public void E(@NonNull View view) {
        this.f24136b.removeView(view);
        if (this.f24136b.getChildCount() == 0) {
            NavigationMenuView navigationMenuView = this.f24135a;
            navigationMenuView.setPadding(0, this.f24160z, 0, navigationMenuView.getPaddingBottom());
        }
    }

    public void F(boolean z10) {
        if (this.f24158x != z10) {
            this.f24158x = z10;
            a0();
        }
    }

    public void G(@NonNull androidx.appcompat.view.menu.i iVar) {
        this.f24140f.q(iVar);
    }

    public void H(@Px int i10) {
        this.f24154t = i10;
        i(false);
    }

    public void I(@Px int i10) {
        this.f24153s = i10;
        i(false);
    }

    public void J(int i10) {
        this.f24139e = i10;
    }

    public void K(@Nullable Drawable drawable) {
        this.f24147m = drawable;
        i(false);
    }

    public void L(@Nullable RippleDrawable rippleDrawable) {
        this.f24148n = rippleDrawable;
        i(false);
    }

    public void M(int i10) {
        this.f24149o = i10;
        i(false);
    }

    public void N(int i10) {
        this.f24151q = i10;
        i(false);
    }

    public void O(@Dimension int i10) {
        if (this.f24152r != i10) {
            this.f24152r = i10;
            this.f24157w = true;
            i(false);
        }
    }

    public void P(@Nullable ColorStateList colorStateList) {
        this.f24146l = colorStateList;
        i(false);
    }

    public void Q(int i10) {
        this.f24159y = i10;
        i(false);
    }

    public void R(@StyleRes int i10) {
        this.f24144j = i10;
        i(false);
    }

    public void S(@Nullable ColorStateList colorStateList) {
        this.f24145k = colorStateList;
        i(false);
    }

    public void T(@Px int i10) {
        this.f24150p = i10;
        i(false);
    }

    public void U(int i10) {
        this.B = i10;
        NavigationMenuView navigationMenuView = this.f24135a;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i10);
        }
    }

    public void V(@Nullable ColorStateList colorStateList) {
        this.f24143i = colorStateList;
        i(false);
    }

    public void W(@Px int i10) {
        this.f24156v = i10;
        i(false);
    }

    public void X(@Px int i10) {
        this.f24155u = i10;
        i(false);
    }

    public void Y(@StyleRes int i10) {
        this.f24142h = i10;
        i(false);
    }

    public void Z(boolean z10) {
        c cVar = this.f24140f;
        if (cVar != null) {
            cVar.r(z10);
        }
    }

    public void b(androidx.appcompat.view.menu.f fVar, boolean z10) {
        m.a aVar = this.f24137c;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    public boolean c(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.i iVar) {
        return false;
    }

    public void d(m.a aVar) {
        this.f24137c = aVar;
    }

    public void e(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f24135a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(F);
            if (bundle2 != null) {
                this.f24140f.o(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(G);
            if (sparseParcelableArray2 != null) {
                this.f24136b.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public boolean f(r rVar) {
        return false;
    }

    public n g(ViewGroup viewGroup) {
        if (this.f24135a == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.f24141g.inflate(a.k.design_navigation_menu, viewGroup, false);
            this.f24135a = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new h(this.f24135a));
            if (this.f24140f == null) {
                this.f24140f = new c();
            }
            int i10 = this.B;
            if (i10 != -1) {
                this.f24135a.setOverScrollMode(i10);
            }
            this.f24136b = (LinearLayout) this.f24141g.inflate(a.k.design_navigation_item_header, this.f24135a, false);
            this.f24135a.setAdapter(this.f24140f);
        }
        return this.f24135a;
    }

    public int getId() {
        return this.f24139e;
    }

    @NonNull
    public Parcelable h() {
        Bundle bundle = new Bundle();
        if (this.f24135a != null) {
            SparseArray sparseArray = new SparseArray();
            this.f24135a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        c cVar = this.f24140f;
        if (cVar != null) {
            bundle.putBundle(F, cVar.h());
        }
        if (this.f24136b != null) {
            SparseArray sparseArray2 = new SparseArray();
            this.f24136b.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(G, sparseArray2);
        }
        return bundle;
    }

    public void i(boolean z10) {
        c cVar = this.f24140f;
        if (cVar != null) {
            cVar.s();
        }
    }

    public boolean j() {
        return false;
    }

    public boolean k(androidx.appcompat.view.menu.f fVar, androidx.appcompat.view.menu.i iVar) {
        return false;
    }

    public void l(@NonNull Context context, @NonNull androidx.appcompat.view.menu.f fVar) {
        this.f24141g = LayoutInflater.from(context);
        this.f24138d = fVar;
        this.A = context.getResources().getDimensionPixelOffset(a.f.design_navigation_separator_vertical_padding);
    }

    public void m(@NonNull View view) {
        this.f24136b.addView(view);
        NavigationMenuView navigationMenuView = this.f24135a;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
    }

    public void n(@NonNull WindowInsetsCompat windowInsetsCompat) {
        int r10 = windowInsetsCompat.r();
        if (this.f24160z != r10) {
            this.f24160z = r10;
            a0();
        }
        NavigationMenuView navigationMenuView = this.f24135a;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, windowInsetsCompat.o());
        ViewCompat.p(this.f24136b, windowInsetsCompat);
    }

    @Nullable
    public androidx.appcompat.view.menu.i o() {
        return this.f24140f.i();
    }

    @Px
    public int p() {
        return this.f24154t;
    }

    @Px
    public int q() {
        return this.f24153s;
    }

    public int r() {
        return this.f24136b.getChildCount();
    }

    public View s(int i10) {
        return this.f24136b.getChildAt(i10);
    }

    @Nullable
    public Drawable t() {
        return this.f24147m;
    }

    public int u() {
        return this.f24149o;
    }

    public int v() {
        return this.f24151q;
    }

    public int w() {
        return this.f24159y;
    }

    @Nullable
    public ColorStateList x() {
        return this.f24145k;
    }

    @Nullable
    public ColorStateList y() {
        return this.f24146l;
    }

    @Px
    public int z() {
        return this.f24150p;
    }
}
