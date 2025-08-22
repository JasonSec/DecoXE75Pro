package androidx.appcompat.view.menu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class f implements v.a {
    private static final String L = "MenuBuilder";
    private static final String M = "android:menu:presenters";
    private static final String N = "android:menu:actionviewstates";
    private static final String O = "android:menu:expandedactionview";
    private static final int[] P = {1, 4, 5, 3, 2, 0};
    View A;
    private boolean B = false;
    private boolean C = false;
    private boolean D = false;
    private boolean E = false;
    private boolean F = false;
    private ArrayList<i> G = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<m>> H = new CopyOnWriteArrayList<>();
    private i I;
    private boolean J = false;
    private boolean K;

    /* renamed from: l  reason: collision with root package name */
    private final Context f816l;

    /* renamed from: m  reason: collision with root package name */
    private final Resources f817m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f818n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f819o;

    /* renamed from: p  reason: collision with root package name */
    private a f820p;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<i> f821q;

    /* renamed from: r  reason: collision with root package name */
    private ArrayList<i> f822r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f823s;

    /* renamed from: t  reason: collision with root package name */
    private ArrayList<i> f824t;

    /* renamed from: u  reason: collision with root package name */
    private ArrayList<i> f825u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f826v;

    /* renamed from: w  reason: collision with root package name */
    private int f827w = 0;

    /* renamed from: x  reason: collision with root package name */
    private ContextMenu.ContextMenuInfo f828x;

    /* renamed from: y  reason: collision with root package name */
    CharSequence f829y;

    /* renamed from: z  reason: collision with root package name */
    Drawable f830z;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface a {
        boolean a(@NonNull f fVar, @NonNull MenuItem menuItem);

        void b(@NonNull f fVar);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public interface b {
        boolean c(i iVar);
    }

    public f(Context context) {
        this.f816l = context;
        this.f817m = context.getResources();
        this.f821q = new ArrayList<>();
        this.f822r = new ArrayList<>();
        this.f823s = true;
        this.f824t = new ArrayList<>();
        this.f825u = new ArrayList<>();
        this.f826v = true;
        k0(true);
    }

    private static int E(int i10) {
        int i11 = (-65536 & i10) >> 16;
        if (i11 >= 0) {
            int[] iArr = P;
            if (i11 < iArr.length) {
                return (i10 & 65535) | (iArr[i11] << 16);
            }
        }
        throw new IllegalArgumentException("order does not contain a valid category.");
    }

    private void R(int i10, boolean z10) {
        if (i10 >= 0 && i10 < this.f821q.size()) {
            this.f821q.remove(i10);
            if (z10) {
                N(true);
            }
        }
    }

    private void d0(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources F2 = F();
        if (view != null) {
            this.A = view;
            this.f829y = null;
            this.f830z = null;
        } else {
            if (i10 > 0) {
                this.f829y = F2.getText(i10);
            } else if (charSequence != null) {
                this.f829y = charSequence;
            }
            if (i11 > 0) {
                this.f830z = ContextCompat.getDrawable(x(), i11);
            } else if (drawable != null) {
                this.f830z = drawable;
            }
            this.A = null;
        }
        N(false);
    }

    private i h(int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        return new i(this, i10, i11, i12, i13, charSequence, i14);
    }

    private void j(boolean z10) {
        if (!this.H.isEmpty()) {
            m0();
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    mVar.i(z10);
                }
            }
            l0();
        }
    }

    private void k(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(M);
        if (sparseParcelableArray != null && !this.H.isEmpty()) {
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    int id2 = mVar.getId();
                    if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                        mVar.e(parcelable);
                    }
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0019, code lost:
        if (androidx.core.view.i3.g(android.view.ViewConfiguration.get(r2.f816l), r2.f816l) != false) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void k0(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x001c
            android.content.res.Resources r3 = r2.f817m
            android.content.res.Configuration r3 = r3.getConfiguration()
            int r3 = r3.keyboard
            r0 = 1
            if (r3 == r0) goto L_0x001c
            android.content.Context r3 = r2.f816l
            android.view.ViewConfiguration r3 = android.view.ViewConfiguration.get(r3)
            android.content.Context r1 = r2.f816l
            boolean r3 = androidx.core.view.i3.g(r3, r1)
            if (r3 == 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            r2.f819o = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.f.k0(boolean):void");
    }

    private void l(Bundle bundle) {
        Parcelable h10;
        if (!this.H.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    int id2 = mVar.getId();
                    if (id2 > 0 && (h10 = mVar.h()) != null) {
                        sparseArray.put(id2, h10);
                    }
                }
            }
            bundle.putSparseParcelableArray(M, sparseArray);
        }
    }

    private boolean m(r rVar, m mVar) {
        boolean z10 = false;
        if (this.H.isEmpty()) {
            return false;
        }
        if (mVar != null) {
            z10 = mVar.f(rVar);
        }
        Iterator<WeakReference<m>> it2 = this.H.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            m mVar2 = (m) next.get();
            if (mVar2 == null) {
                this.H.remove(next);
            } else if (!z10) {
                z10 = mVar2.f(rVar);
            }
        }
        return z10;
    }

    private static int q(ArrayList<i> arrayList, int i10) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size).i() <= i10) {
                return size + 1;
            }
        }
        return 0;
    }

    public CharSequence A() {
        return this.f829y;
    }

    public View B() {
        return this.A;
    }

    public ArrayList<i> C() {
        u();
        return this.f825u;
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        return this.E;
    }

    /* access modifiers changed from: package-private */
    public Resources F() {
        return this.f817m;
    }

    public f G() {
        return this;
    }

    @NonNull
    public ArrayList<i> H() {
        if (!this.f823s) {
            return this.f822r;
        }
        this.f822r.clear();
        int size = this.f821q.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f821q.get(i10);
            if (iVar.isVisible()) {
                this.f822r.add(iVar);
            }
        }
        this.f823s = false;
        this.f826v = true;
        return this.f822r;
    }

    public boolean I() {
        return this.J;
    }

    /* access modifiers changed from: package-private */
    public boolean J() {
        return this.f818n;
    }

    public boolean K() {
        return this.f819o;
    }

    /* access modifiers changed from: package-private */
    public void L(i iVar) {
        this.f826v = true;
        N(true);
    }

    /* access modifiers changed from: package-private */
    public void M(i iVar) {
        this.f823s = true;
        N(true);
    }

    public void N(boolean z10) {
        if (!this.B) {
            if (z10) {
                this.f823s = true;
                this.f826v = true;
            }
            j(z10);
            return;
        }
        this.C = true;
        if (z10) {
            this.D = true;
        }
    }

    public boolean O(MenuItem menuItem, int i10) {
        return P(menuItem, (m) null, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (r1 != false) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003c, code lost:
        if ((r9 & 1) == 0) goto L_0x002d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0068, code lost:
        if (r1 == false) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean P(android.view.MenuItem r7, androidx.appcompat.view.menu.m r8, int r9) {
        /*
            r6 = this;
            androidx.appcompat.view.menu.i r7 = (androidx.appcompat.view.menu.i) r7
            r0 = 0
            if (r7 == 0) goto L_0x006c
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto L_0x000c
            goto L_0x006c
        L_0x000c:
            boolean r1 = r7.n()
            androidx.core.view.b r2 = r7.a()
            r3 = 1
            if (r2 == 0) goto L_0x001f
            boolean r4 = r2.b()
            if (r4 == 0) goto L_0x001f
            r4 = r3
            goto L_0x0020
        L_0x001f:
            r4 = r0
        L_0x0020:
            boolean r5 = r7.m()
            if (r5 == 0) goto L_0x0031
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto L_0x006b
        L_0x002d:
            r6.f(r3)
            goto L_0x006b
        L_0x0031:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L_0x003f
            if (r4 == 0) goto L_0x003a
            goto L_0x003f
        L_0x003a:
            r7 = r9 & 1
            if (r7 != 0) goto L_0x006b
            goto L_0x002d
        L_0x003f:
            r9 = r9 & 4
            if (r9 != 0) goto L_0x0046
            r6.f(r0)
        L_0x0046:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L_0x0058
            androidx.appcompat.view.menu.r r9 = new androidx.appcompat.view.menu.r
            android.content.Context r0 = r6.x()
            r9.<init>(r0, r6, r7)
            r7.A(r9)
        L_0x0058:
            android.view.SubMenu r7 = r7.getSubMenu()
            androidx.appcompat.view.menu.r r7 = (androidx.appcompat.view.menu.r) r7
            if (r4 == 0) goto L_0x0063
            r2.g(r7)
        L_0x0063:
            boolean r7 = r6.m(r7, r8)
            r1 = r1 | r7
            if (r1 != 0) goto L_0x006b
            goto L_0x002d
        L_0x006b:
            return r1
        L_0x006c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.f.P(android.view.MenuItem, androidx.appcompat.view.menu.m, int):boolean");
    }

    public void Q(int i10) {
        R(i10, true);
    }

    public void S(m mVar) {
        Iterator<WeakReference<m>> it2 = this.H.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            m mVar2 = (m) next.get();
            if (mVar2 == null || mVar2 == mVar) {
                this.H.remove(next);
            }
        }
    }

    public void T(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(w());
            int size = size();
            for (int i10 = 0; i10 < size; i10++) {
                MenuItem item = getItem(i10);
                View actionView = item.getActionView();
                if (!(actionView == null || actionView.getId() == -1)) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((r) item.getSubMenu()).T(bundle);
                }
            }
            int i11 = bundle.getInt(O);
            if (i11 > 0 && (findItem = findItem(i11)) != null) {
                findItem.expandActionView();
            }
        }
    }

    public void U(Bundle bundle) {
        k(bundle);
    }

    public void V(Bundle bundle) {
        int size = size();
        SparseArray sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (!(actionView == null || actionView.getId() == -1)) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(O, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).V(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(w(), sparseArray);
        }
    }

    public void W(Bundle bundle) {
        l(bundle);
    }

    public void X(a aVar) {
        this.f820p = aVar;
    }

    public void Y(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.f828x = contextMenuInfo;
    }

    public f Z(int i10) {
        this.f827w = i10;
        return this;
    }

    /* access modifiers changed from: protected */
    public MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int E2 = E(i12);
        i h10 = h(i10, i11, i12, E2, charSequence, this.f827w);
        ContextMenu.ContextMenuInfo contextMenuInfo = this.f828x;
        if (contextMenuInfo != null) {
            h10.y(contextMenuInfo);
        }
        ArrayList<i> arrayList = this.f821q;
        arrayList.add(q(arrayList, E2), h10);
        N(true);
        return h10;
    }

    /* access modifiers changed from: package-private */
    public void a0(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.f821q.size();
        m0();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = this.f821q.get(i10);
            if (iVar.getGroupId() == groupId && iVar.p() && iVar.isCheckable()) {
                iVar.v(iVar == menuItem);
            }
        }
        l0();
    }

    public MenuItem add(int i10) {
        return a(0, 0, 0, this.f817m.getString(i10));
    }

    public MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f817m.getString(i13));
    }

    public MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    public MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    public int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f816l.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i10, i11, i12, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = intent3;
            }
        }
        return size;
    }

    public SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, (CharSequence) this.f817m.getString(i10));
    }

    public SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, (CharSequence) this.f817m.getString(i13));
    }

    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVar = (i) a(i10, i11, i12, charSequence);
        r rVar = new r(this.f816l, this, iVar);
        iVar.A(rVar);
        return rVar;
    }

    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void b(m mVar) {
        c(mVar, this.f816l);
    }

    /* access modifiers changed from: protected */
    public f b0(int i10) {
        d0(0, (CharSequence) null, i10, (Drawable) null, (View) null);
        return this;
    }

    public void c(m mVar, Context context) {
        this.H.add(new WeakReference(mVar));
        mVar.l(context, this);
        this.f826v = true;
    }

    /* access modifiers changed from: protected */
    public f c0(Drawable drawable) {
        d0(0, (CharSequence) null, 0, drawable, (View) null);
        return this;
    }

    public void clear() {
        i iVar = this.I;
        if (iVar != null) {
            g(iVar);
        }
        this.f821q.clear();
        N(true);
    }

    public void clearHeader() {
        this.f830z = null;
        this.f829y = null;
        this.A = null;
        N(false);
    }

    public void close() {
        f(true);
    }

    public void d() {
        a aVar = this.f820p;
        if (aVar != null) {
            aVar.b(this);
        }
    }

    public void e() {
        this.B = true;
        clear();
        clearHeader();
        this.H.clear();
        this.B = false;
        this.C = false;
        this.D = false;
        N(true);
    }

    /* access modifiers changed from: protected */
    public f e0(int i10) {
        d0(i10, (CharSequence) null, 0, (Drawable) null, (View) null);
        return this;
    }

    public final void f(boolean z10) {
        if (!this.F) {
            this.F = true;
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    mVar.b(this, z10);
                }
            }
            this.F = false;
        }
    }

    /* access modifiers changed from: protected */
    public f f0(CharSequence charSequence) {
        d0(0, charSequence, 0, (Drawable) null, (View) null);
        return this;
    }

    public MenuItem findItem(int i10) {
        MenuItem findItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f821q.get(i11);
            if (iVar.getItemId() == i10) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (findItem = iVar.getSubMenu().findItem(i10)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public boolean g(i iVar) {
        boolean z10 = false;
        if (!this.H.isEmpty() && this.I == iVar) {
            m0();
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    z10 = mVar.k(this, iVar);
                    if (z10) {
                        break;
                    }
                }
            }
            l0();
            if (z10) {
                this.I = null;
            }
        }
        return z10;
    }

    /* access modifiers changed from: protected */
    public f g0(View view) {
        d0(0, (CharSequence) null, 0, (Drawable) null, view);
        return this;
    }

    public MenuItem getItem(int i10) {
        return this.f821q.get(i10);
    }

    public void h0(boolean z10) {
        this.E = z10;
    }

    public boolean hasVisibleItems() {
        if (this.K) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f821q.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean i(@NonNull f fVar, @NonNull MenuItem menuItem) {
        a aVar = this.f820p;
        return aVar != null && aVar.a(fVar, menuItem);
    }

    public void i0(boolean z10) {
        this.K = z10;
    }

    public boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return s(i10, keyEvent) != null;
    }

    public void j0(boolean z10) {
        if (this.f819o != z10) {
            k0(z10);
            N(false);
        }
    }

    public void l0() {
        this.B = false;
        if (this.C) {
            this.C = false;
            N(this.D);
        }
    }

    public void m0() {
        if (!this.B) {
            this.B = true;
            this.C = false;
            this.D = false;
        }
    }

    public boolean n(i iVar) {
        boolean z10 = false;
        if (this.H.isEmpty()) {
            return false;
        }
        m0();
        Iterator<WeakReference<m>> it2 = this.H.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            m mVar = (m) next.get();
            if (mVar == null) {
                this.H.remove(next);
            } else {
                z10 = mVar.c(this, iVar);
                if (z10) {
                    break;
                }
            }
        }
        l0();
        if (z10) {
            this.I = iVar;
        }
        return z10;
    }

    public int o(int i10) {
        return p(i10, 0);
    }

    public int p(int i10, int i11) {
        int size = size();
        if (i11 < 0) {
            i11 = 0;
        }
        while (i11 < size) {
            if (this.f821q.get(i11).getGroupId() == i10) {
                return i11;
            }
            i11++;
        }
        return -1;
    }

    public boolean performIdentifierAction(int i10, int i11) {
        return O(findItem(i10), i11);
    }

    public boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        i s10 = s(i10, keyEvent);
        boolean O2 = s10 != null ? O(s10, i11) : false;
        if ((i11 & 2) != 0) {
            f(true);
        }
        return O2;
    }

    public int r(int i10) {
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            if (this.f821q.get(i11).getItemId() == i10) {
                return i11;
            }
        }
        return -1;
    }

    public void removeGroup(int i10) {
        int o10 = o(i10);
        if (o10 >= 0) {
            int size = this.f821q.size() - o10;
            int i11 = 0;
            while (true) {
                int i12 = i11 + 1;
                if (i11 >= size || this.f821q.get(o10).getGroupId() != i10) {
                    N(true);
                } else {
                    R(o10, false);
                    i11 = i12;
                }
            }
            N(true);
        }
    }

    public void removeItem(int i10) {
        R(r(i10), true);
    }

    /* access modifiers changed from: package-private */
    public i s(int i10, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.G;
        arrayList.clear();
        t(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean J2 = J();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            char alphabeticShortcut = J2 ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
            char[] cArr = keyData.meta;
            if ((alphabeticShortcut == cArr[0] && (metaState & 2) == 0) || ((alphabeticShortcut == cArr[2] && (metaState & 2) != 0) || (J2 && alphabeticShortcut == 8 && i10 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    public void setGroupCheckable(int i10, boolean z10, boolean z11) {
        int size = this.f821q.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f821q.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.w(z11);
                iVar.setCheckable(z10);
            }
        }
    }

    public void setGroupDividerEnabled(boolean z10) {
        this.J = z10;
    }

    public void setGroupEnabled(int i10, boolean z10) {
        int size = this.f821q.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f821q.get(i11);
            if (iVar.getGroupId() == i10) {
                iVar.setEnabled(z10);
            }
        }
    }

    public void setGroupVisible(int i10, boolean z10) {
        int size = this.f821q.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f821q.get(i11);
            if (iVar.getGroupId() == i10 && iVar.B(z10)) {
                z11 = true;
            }
        }
        if (z11) {
            N(true);
        }
    }

    public void setQwertyMode(boolean z10) {
        this.f818n = z10;
        N(false);
    }

    public int size() {
        return this.f821q.size();
    }

    /* access modifiers changed from: package-private */
    public void t(List<i> list, int i10, KeyEvent keyEvent) {
        boolean J2 = J();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            int size = this.f821q.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar = this.f821q.get(i11);
                if (iVar.hasSubMenu()) {
                    ((f) iVar.getSubMenu()).t(list, i10, keyEvent);
                }
                char alphabeticShortcut = J2 ? iVar.getAlphabeticShortcut() : iVar.getNumericShortcut();
                if (((modifiers & v.a.f16448e) == ((J2 ? iVar.getAlphabeticModifiers() : iVar.getNumericModifiers()) & v.a.f16448e)) && alphabeticShortcut != 0) {
                    char[] cArr = keyData.meta;
                    if ((alphabeticShortcut == cArr[0] || alphabeticShortcut == cArr[2] || (J2 && alphabeticShortcut == 8 && i10 == 67)) && iVar.isEnabled()) {
                        list.add(iVar);
                    }
                }
            }
        }
    }

    public void u() {
        ArrayList<i> H2 = H();
        if (this.f826v) {
            Iterator<WeakReference<m>> it2 = this.H.iterator();
            boolean z10 = false;
            while (it2.hasNext()) {
                WeakReference next = it2.next();
                m mVar = (m) next.get();
                if (mVar == null) {
                    this.H.remove(next);
                } else {
                    z10 |= mVar.j();
                }
            }
            if (z10) {
                this.f824t.clear();
                this.f825u.clear();
                int size = H2.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i iVar = H2.get(i10);
                    (iVar.o() ? this.f824t : this.f825u).add(iVar);
                }
            } else {
                this.f824t.clear();
                this.f825u.clear();
                this.f825u.addAll(H());
            }
            this.f826v = false;
        }
    }

    public ArrayList<i> v() {
        u();
        return this.f824t;
    }

    /* access modifiers changed from: protected */
    public String w() {
        return N;
    }

    public Context x() {
        return this.f816l;
    }

    public i y() {
        return this.I;
    }

    public Drawable z() {
        return this.f830z;
    }
}
