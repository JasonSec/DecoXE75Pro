package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.p;
import androidx.appcompat.view.menu.r;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.view.b;
import androidx.core.view.d0;
import d.a;
import java.util.ArrayList;

class ActionMenuPresenter extends androidx.appcompat.view.menu.b implements b.a {
    private static final String E = "ActionMenuPresenter";
    c A;
    private b B;
    final f C = new f();
    int D;

    /* renamed from: k  reason: collision with root package name */
    d f957k;

    /* renamed from: l  reason: collision with root package name */
    private Drawable f958l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f959m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f960n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f961o;

    /* renamed from: p  reason: collision with root package name */
    private int f962p;

    /* renamed from: q  reason: collision with root package name */
    private int f963q;

    /* renamed from: r  reason: collision with root package name */
    private int f964r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f965s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f966t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f967u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f968v;

    /* renamed from: w  reason: collision with root package name */
    private int f969w;

    /* renamed from: x  reason: collision with root package name */
    private final SparseBooleanArray f970x = new SparseBooleanArray();

    /* renamed from: y  reason: collision with root package name */
    e f971y;

    /* renamed from: z  reason: collision with root package name */
    a f972z;

    @SuppressLint({"BanParcelableUsage"})
    private static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        public int f973a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState() {
        }

        SavedState(Parcel parcel) {
            this.f973a = parcel.readInt();
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f973a);
        }
    }

    private class a extends l {
        public a(Context context, r rVar, View view) {
            super(context, rVar, view, false, a.b.actionOverflowMenuStyle);
            if (!((i) rVar.getItem()).o()) {
                View view2 = ActionMenuPresenter.this.f957k;
                h(view2 == null ? (View) ActionMenuPresenter.this.f791i : view2);
            }
            a(ActionMenuPresenter.this.C);
        }

        /* access modifiers changed from: protected */
        public void g() {
            ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
            actionMenuPresenter.f972z = null;
            actionMenuPresenter.D = 0;
            super.g();
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        public p a() {
            a aVar = ActionMenuPresenter.this.f972z;
            if (aVar != null) {
                return aVar.e();
            }
            return null;
        }
    }

    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private e f976a;

        public c(e eVar) {
            this.f976a = eVar;
        }

        public void run() {
            if (ActionMenuPresenter.this.f785c != null) {
                ActionMenuPresenter.this.f785c.d();
            }
            View view = (View) ActionMenuPresenter.this.f791i;
            if (!(view == null || view.getWindowToken() == null || !this.f976a.o())) {
                ActionMenuPresenter.this.f971y = this.f976a;
            }
            ActionMenuPresenter.this.A = null;
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {

        class a extends l0 {

            /* renamed from: j  reason: collision with root package name */
            final /* synthetic */ ActionMenuPresenter f979j;

            /* JADX INFO: super call moved to the top of the method (can break code semantics) */
            a(View view, ActionMenuPresenter actionMenuPresenter) {
                super(view);
                this.f979j = actionMenuPresenter;
            }

            public p b() {
                e eVar = ActionMenuPresenter.this.f971y;
                if (eVar == null) {
                    return null;
                }
                return eVar.e();
            }

            public boolean c() {
                ActionMenuPresenter.this.Q();
                return true;
            }

            public boolean d() {
                ActionMenuPresenter actionMenuPresenter = ActionMenuPresenter.this;
                if (actionMenuPresenter.A != null) {
                    return false;
                }
                actionMenuPresenter.E();
                return true;
            }
        }

        public d(Context context) {
            super(context, (AttributeSet) null, a.b.actionOverflowButtonStyle);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            j1.a(this, getContentDescription());
            setOnTouchListener(new a(this, ActionMenuPresenter.this));
        }

        public boolean a() {
            return false;
        }

        public boolean c() {
            return false;
        }

        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            ActionMenuPresenter.this.Q();
            return true;
        }

        /* access modifiers changed from: protected */
        public boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (!(drawable == null || background == null)) {
                int width = getWidth();
                int height = getHeight();
                int max = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.d.l(background, paddingLeft - max, paddingTop - max, paddingLeft + max, paddingTop + max);
            }
            return frame;
        }
    }

    private class e extends l {
        public e(Context context, androidx.appcompat.view.menu.f fVar, View view, boolean z10) {
            super(context, fVar, view, z10, a.b.actionOverflowMenuStyle);
            j(d0.f9815c);
            a(ActionMenuPresenter.this.C);
        }

        /* access modifiers changed from: protected */
        public void g() {
            if (ActionMenuPresenter.this.f785c != null) {
                ActionMenuPresenter.this.f785c.close();
            }
            ActionMenuPresenter.this.f971y = null;
            super.g();
        }
    }

    private class f implements m.a {
        f() {
        }

        public void b(@NonNull androidx.appcompat.view.menu.f fVar, boolean z10) {
            if (fVar instanceof r) {
                fVar.G().f(false);
            }
            m.a q10 = ActionMenuPresenter.this.q();
            if (q10 != null) {
                q10.b(fVar, z10);
            }
        }

        public boolean c(@NonNull androidx.appcompat.view.menu.f fVar) {
            if (fVar == ActionMenuPresenter.this.f785c) {
                return false;
            }
            ActionMenuPresenter.this.D = ((r) fVar).getItem().getItemId();
            m.a q10 = ActionMenuPresenter.this.q();
            if (q10 != null) {
                return q10.c(fVar);
            }
            return false;
        }
    }

    public ActionMenuPresenter(Context context) {
        super(context, a.j.abc_action_menu_layout, a.j.abc_action_menu_item_layout);
    }

    private View C(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f791i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean B() {
        return E() | F();
    }

    public Drawable D() {
        d dVar = this.f957k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f959m) {
            return this.f958l;
        }
        return null;
    }

    public boolean E() {
        n nVar;
        c cVar = this.A;
        if (cVar == null || (nVar = this.f791i) == null) {
            e eVar = this.f971y;
            if (eVar == null) {
                return false;
            }
            eVar.dismiss();
            return true;
        }
        ((View) nVar).removeCallbacks(cVar);
        this.A = null;
        return true;
    }

    public boolean F() {
        a aVar = this.f972z;
        if (aVar == null) {
            return false;
        }
        aVar.dismiss();
        return true;
    }

    public boolean G() {
        return this.A != null || H();
    }

    public boolean H() {
        e eVar = this.f971y;
        return eVar != null && eVar.f();
    }

    public boolean I() {
        return this.f960n;
    }

    public void J(Configuration configuration) {
        if (!this.f965s) {
            this.f964r = androidx.appcompat.view.a.b(this.f784b).d();
        }
        androidx.appcompat.view.menu.f fVar = this.f785c;
        if (fVar != null) {
            fVar.N(true);
        }
    }

    public void K(boolean z10) {
        this.f968v = z10;
    }

    public void L(int i10) {
        this.f964r = i10;
        this.f965s = true;
    }

    public void M(ActionMenuView actionMenuView) {
        this.f791i = actionMenuView;
        actionMenuView.a(this.f785c);
    }

    public void N(Drawable drawable) {
        d dVar = this.f957k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
            return;
        }
        this.f959m = true;
        this.f958l = drawable;
    }

    public void O(boolean z10) {
        this.f960n = z10;
        this.f961o = true;
    }

    public void P(int i10, boolean z10) {
        this.f962p = i10;
        this.f966t = z10;
        this.f967u = true;
    }

    public boolean Q() {
        androidx.appcompat.view.menu.f fVar;
        if (!this.f960n || H() || (fVar = this.f785c) == null || this.f791i == null || this.A != null || fVar.C().isEmpty()) {
            return false;
        }
        c cVar = new c(new e(this.f784b, this.f785c, this.f957k, true));
        this.A = cVar;
        ((View) this.f791i).post(cVar);
        return true;
    }

    public void a(boolean z10) {
        if (z10) {
            super.f((r) null);
            return;
        }
        androidx.appcompat.view.menu.f fVar = this.f785c;
        if (fVar != null) {
            fVar.f(false);
        }
    }

    public void b(androidx.appcompat.view.menu.f fVar, boolean z10) {
        B();
        super.b(fVar, z10);
    }

    public void e(Parcelable parcelable) {
        int i10;
        MenuItem findItem;
        if ((parcelable instanceof SavedState) && (i10 = ((SavedState) parcelable).f973a) > 0 && (findItem = this.f785c.findItem(i10)) != null) {
            f((r) findItem.getSubMenu());
        }
    }

    public boolean f(r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        r rVar2 = rVar;
        while (rVar2.n0() != this.f785c) {
            rVar2 = (r) rVar2.n0();
        }
        View C2 = C(rVar2.getItem());
        if (C2 == null) {
            return false;
        }
        this.D = rVar.getItem().getItemId();
        int size = rVar.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
            i10++;
        }
        a aVar = new a(this.f784b, rVar, C2);
        this.f972z = aVar;
        aVar.i(z10);
        this.f972z.l();
        super.f(rVar);
        return true;
    }

    public n g(ViewGroup viewGroup) {
        n nVar = this.f791i;
        n g10 = super.g(viewGroup);
        if (nVar != g10) {
            ((ActionMenuView) g10).setPresenter(this);
        }
        return g10;
    }

    public Parcelable h() {
        SavedState savedState = new SavedState();
        savedState.f973a = this.D;
        return savedState;
    }

    public void i(boolean z10) {
        n nVar;
        super.i(z10);
        ((View) this.f791i).requestLayout();
        androidx.appcompat.view.menu.f fVar = this.f785c;
        boolean z11 = false;
        if (fVar != null) {
            ArrayList<i> v10 = fVar.v();
            int size = v10.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.core.view.b a10 = v10.get(i10).a();
                if (a10 != null) {
                    a10.k(this);
                }
            }
        }
        androidx.appcompat.view.menu.f fVar2 = this.f785c;
        ArrayList<i> C2 = fVar2 != null ? fVar2.C() : null;
        if (this.f960n && C2 != null) {
            int size2 = C2.size();
            if (size2 == 1) {
                z11 = !C2.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        d dVar = this.f957k;
        if (z11) {
            if (dVar == null) {
                this.f957k = new d(this.f783a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f957k.getParent();
            if (viewGroup != this.f791i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f957k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f791i;
                actionMenuView.addView(this.f957k, actionMenuView.I());
            }
        } else if (dVar != null && dVar.getParent() == (nVar = this.f791i)) {
            ((ViewGroup) nVar).removeView(this.f957k);
        }
        ((ActionMenuView) this.f791i).setOverflowReserved(this.f960n);
    }

    public boolean j() {
        int i10;
        ArrayList<i> arrayList;
        int i11;
        int i12;
        int i13;
        boolean z10;
        ActionMenuPresenter actionMenuPresenter = this;
        androidx.appcompat.view.menu.f fVar = actionMenuPresenter.f785c;
        View view = null;
        boolean z11 = false;
        if (fVar != null) {
            arrayList = fVar.H();
            i10 = arrayList.size();
        } else {
            arrayList = null;
            i10 = 0;
        }
        int i14 = actionMenuPresenter.f964r;
        int i15 = actionMenuPresenter.f963q;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) actionMenuPresenter.f791i;
        boolean z12 = false;
        int i16 = 0;
        int i17 = 0;
        for (int i18 = 0; i18 < i10; i18++) {
            i iVar = arrayList.get(i18);
            if (iVar.b()) {
                i16++;
            } else if (iVar.q()) {
                i17++;
            } else {
                z12 = true;
            }
            if (actionMenuPresenter.f968v && iVar.isActionViewExpanded()) {
                i14 = 0;
            }
        }
        if (actionMenuPresenter.f960n && (z12 || i17 + i16 > i14)) {
            i14--;
        }
        int i19 = i14 - i16;
        SparseBooleanArray sparseBooleanArray = actionMenuPresenter.f970x;
        sparseBooleanArray.clear();
        if (actionMenuPresenter.f966t) {
            int i20 = actionMenuPresenter.f969w;
            i11 = i15 / i20;
            i12 = i20 + ((i15 % i20) / i11);
        } else {
            i12 = 0;
            i11 = 0;
        }
        int i21 = 0;
        int i22 = 0;
        while (i21 < i10) {
            i iVar2 = arrayList.get(i21);
            if (iVar2.b()) {
                View r10 = actionMenuPresenter.r(iVar2, view, viewGroup);
                if (actionMenuPresenter.f966t) {
                    i11 -= ActionMenuView.O(r10, i12, i11, makeMeasureSpec, z11 ? 1 : 0);
                } else {
                    r10.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = r10.getMeasuredWidth();
                i15 -= measuredWidth;
                if (i22 == 0) {
                    i22 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.x(true);
                z10 = z11;
                i13 = i10;
            } else if (iVar2.q()) {
                int groupId2 = iVar2.getGroupId();
                boolean z13 = sparseBooleanArray.get(groupId2);
                boolean z14 = (i19 > 0 || z13) && i15 > 0 && (!actionMenuPresenter.f966t || i11 > 0);
                boolean z15 = z14;
                i13 = i10;
                if (z14) {
                    View r11 = actionMenuPresenter.r(iVar2, (View) null, viewGroup);
                    if (actionMenuPresenter.f966t) {
                        int O = ActionMenuView.O(r11, i12, i11, makeMeasureSpec, 0);
                        i11 -= O;
                        if (O == 0) {
                            z15 = false;
                        }
                    } else {
                        r11.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z16 = z15;
                    int measuredWidth2 = r11.getMeasuredWidth();
                    i15 -= measuredWidth2;
                    if (i22 == 0) {
                        i22 = measuredWidth2;
                    }
                    z14 = z16 & (!actionMenuPresenter.f966t ? i15 + i22 > 0 : i15 >= 0);
                }
                if (z14 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z13) {
                    sparseBooleanArray.put(groupId2, false);
                    int i23 = 0;
                    while (i23 < i21) {
                        i iVar3 = arrayList.get(i23);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.o()) {
                                i19++;
                            }
                            iVar3.x(false);
                        }
                        i23++;
                    }
                }
                if (z14) {
                    i19--;
                }
                iVar2.x(z14);
                z10 = false;
            } else {
                z10 = z11;
                i13 = i10;
                iVar2.x(z10);
            }
            i21++;
            z11 = z10;
            i10 = i13;
            view = null;
            actionMenuPresenter = this;
        }
        return true;
    }

    public void l(@NonNull Context context, @Nullable androidx.appcompat.view.menu.f fVar) {
        super.l(context, fVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a b10 = androidx.appcompat.view.a.b(context);
        if (!this.f961o) {
            this.f960n = b10.h();
        }
        if (!this.f967u) {
            this.f962p = b10.c();
        }
        if (!this.f965s) {
            this.f964r = b10.d();
        }
        int i10 = this.f962p;
        if (this.f960n) {
            if (this.f957k == null) {
                d dVar = new d(this.f783a);
                this.f957k = dVar;
                if (this.f959m) {
                    dVar.setImageDrawable(this.f958l);
                    this.f958l = null;
                    this.f959m = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f957k.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i10 -= this.f957k.getMeasuredWidth();
        } else {
            this.f957k = null;
        }
        this.f963q = i10;
        this.f969w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public void n(i iVar, n.a aVar) {
        aVar.d(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f791i);
        if (this.B == null) {
            this.B = new b();
        }
        actionMenuItemView.setPopupCallback(this.B);
    }

    public boolean p(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f957k) {
            return false;
        }
        return super.p(viewGroup, i10);
    }

    public View r(i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.m()) {
            actionView = super.r(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.p(layoutParams));
        }
        return actionView;
    }

    public boolean t(int i10, i iVar) {
        return iVar.o();
    }
}
