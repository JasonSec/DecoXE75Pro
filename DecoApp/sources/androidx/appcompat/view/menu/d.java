package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import d.a;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class d implements m, AdapterView.OnItemClickListener {

    /* renamed from: k  reason: collision with root package name */
    private static final String f796k = "ListMenuPresenter";

    /* renamed from: l  reason: collision with root package name */
    public static final String f797l = "android:menu:list";

    /* renamed from: a  reason: collision with root package name */
    Context f798a;

    /* renamed from: b  reason: collision with root package name */
    LayoutInflater f799b;

    /* renamed from: c  reason: collision with root package name */
    f f800c;

    /* renamed from: d  reason: collision with root package name */
    ExpandedMenuView f801d;

    /* renamed from: e  reason: collision with root package name */
    int f802e;

    /* renamed from: f  reason: collision with root package name */
    int f803f;

    /* renamed from: g  reason: collision with root package name */
    int f804g;

    /* renamed from: h  reason: collision with root package name */
    private m.a f805h;

    /* renamed from: i  reason: collision with root package name */
    a f806i;

    /* renamed from: j  reason: collision with root package name */
    private int f807j;

    private class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        private int f808a = -1;

        public a() {
            a();
        }

        /* access modifiers changed from: package-private */
        public void a() {
            i y10 = d.this.f800c.y();
            if (y10 != null) {
                ArrayList<i> C = d.this.f800c.C();
                int size = C.size();
                for (int i10 = 0; i10 < size; i10++) {
                    if (C.get(i10) == y10) {
                        this.f808a = i10;
                        return;
                    }
                }
            }
            this.f808a = -1;
        }

        /* renamed from: b */
        public i getItem(int i10) {
            ArrayList<i> C = d.this.f800c.C();
            int i11 = i10 + d.this.f802e;
            int i12 = this.f808a;
            if (i12 >= 0 && i11 >= i12) {
                i11++;
            }
            return C.get(i11);
        }

        public int getCount() {
            int size = d.this.f800c.C().size() - d.this.f802e;
            return this.f808a < 0 ? size : size - 1;
        }

        public long getItemId(int i10) {
            return (long) i10;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                d dVar = d.this;
                view = dVar.f799b.inflate(dVar.f804g, viewGroup, false);
            }
            ((n.a) view).d(getItem(i10), 0);
            return view;
        }

        public void notifyDataSetChanged() {
            a();
            super.notifyDataSetChanged();
        }
    }

    public d(int i10, int i11) {
        this.f804g = i10;
        this.f803f = i11;
    }

    public d(Context context, int i10) {
        this(i10, 0);
        this.f798a = context;
        this.f799b = LayoutInflater.from(context);
    }

    public ListAdapter a() {
        if (this.f806i == null) {
            this.f806i = new a();
        }
        return this.f806i;
    }

    public void b(f fVar, boolean z10) {
        m.a aVar = this.f805h;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    public boolean c(f fVar, i iVar) {
        return false;
    }

    public void d(m.a aVar) {
        this.f805h = aVar;
    }

    public void e(Parcelable parcelable) {
        n((Bundle) parcelable);
    }

    public boolean f(r rVar) {
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        new g(rVar).e((IBinder) null);
        m.a aVar = this.f805h;
        if (aVar == null) {
            return true;
        }
        aVar.c(rVar);
        return true;
    }

    public n g(ViewGroup viewGroup) {
        if (this.f801d == null) {
            this.f801d = (ExpandedMenuView) this.f799b.inflate(a.j.abc_expanded_menu_layout, viewGroup, false);
            if (this.f806i == null) {
                this.f806i = new a();
            }
            this.f801d.setAdapter(this.f806i);
            this.f801d.setOnItemClickListener(this);
        }
        return this.f801d;
    }

    public int getId() {
        return this.f807j;
    }

    public Parcelable h() {
        if (this.f801d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        o(bundle);
        return bundle;
    }

    public void i(boolean z10) {
        a aVar = this.f806i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    public boolean j() {
        return false;
    }

    public boolean k(f fVar, i iVar) {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARNING: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l(android.content.Context r3, androidx.appcompat.view.menu.f r4) {
        /*
            r2 = this;
            int r0 = r2.f803f
            if (r0 == 0) goto L_0x0014
            android.view.ContextThemeWrapper r0 = new android.view.ContextThemeWrapper
            int r1 = r2.f803f
            r0.<init>(r3, r1)
            r2.f798a = r0
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r0)
        L_0x0011:
            r2.f799b = r3
            goto L_0x0023
        L_0x0014:
            android.content.Context r0 = r2.f798a
            if (r0 == 0) goto L_0x0023
            r2.f798a = r3
            android.view.LayoutInflater r0 = r2.f799b
            if (r0 != 0) goto L_0x0023
            android.view.LayoutInflater r3 = android.view.LayoutInflater.from(r3)
            goto L_0x0011
        L_0x0023:
            r2.f800c = r4
            androidx.appcompat.view.menu.d$a r3 = r2.f806i
            if (r3 == 0) goto L_0x002c
            r3.notifyDataSetChanged()
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.d.l(android.content.Context, androidx.appcompat.view.menu.f):void");
    }

    /* access modifiers changed from: package-private */
    public int m() {
        return this.f802e;
    }

    public void n(Bundle bundle) {
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(f797l);
        if (sparseParcelableArray != null) {
            this.f801d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public void o(Bundle bundle) {
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.f801d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray(f797l, sparseArray);
    }

    public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
        this.f800c.P(this.f806i.getItem(i10), this, 0);
    }

    public void p(int i10) {
        this.f807j = i10;
    }

    public void q(int i10) {
        this.f802e = i10;
        if (this.f801d != null) {
            i(false);
        }
    }
}
