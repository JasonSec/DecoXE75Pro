package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public abstract class b implements m {

    /* renamed from: a  reason: collision with root package name */
    protected Context f783a;

    /* renamed from: b  reason: collision with root package name */
    protected Context f784b;

    /* renamed from: c  reason: collision with root package name */
    protected f f785c;

    /* renamed from: d  reason: collision with root package name */
    protected LayoutInflater f786d;

    /* renamed from: e  reason: collision with root package name */
    protected LayoutInflater f787e;

    /* renamed from: f  reason: collision with root package name */
    private m.a f788f;

    /* renamed from: g  reason: collision with root package name */
    private int f789g;

    /* renamed from: h  reason: collision with root package name */
    private int f790h;

    /* renamed from: i  reason: collision with root package name */
    protected n f791i;

    /* renamed from: j  reason: collision with root package name */
    private int f792j;

    public b(Context context, int i10, int i11) {
        this.f783a = context;
        this.f786d = LayoutInflater.from(context);
        this.f789g = i10;
        this.f790h = i11;
    }

    public void b(f fVar, boolean z10) {
        m.a aVar = this.f788f;
        if (aVar != null) {
            aVar.b(fVar, z10);
        }
    }

    public boolean c(f fVar, i iVar) {
        return false;
    }

    public void d(m.a aVar) {
        this.f788f = aVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000e, code lost:
        return false;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f(androidx.appcompat.view.menu.r r2) {
        /*
            r1 = this;
            androidx.appcompat.view.menu.m$a r0 = r1.f788f
            if (r0 == 0) goto L_0x000e
            if (r2 == 0) goto L_0x0007
            goto L_0x0009
        L_0x0007:
            androidx.appcompat.view.menu.f r2 = r1.f785c
        L_0x0009:
            boolean r2 = r0.c(r2)
            return r2
        L_0x000e:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.b.f(androidx.appcompat.view.menu.r):boolean");
    }

    public n g(ViewGroup viewGroup) {
        if (this.f791i == null) {
            n nVar = (n) this.f786d.inflate(this.f789g, viewGroup, false);
            this.f791i = nVar;
            nVar.a(this.f785c);
            i(true);
        }
        return this.f791i;
    }

    public int getId() {
        return this.f792j;
    }

    public void i(boolean z10) {
        ViewGroup viewGroup = (ViewGroup) this.f791i;
        if (viewGroup != null) {
            f fVar = this.f785c;
            int i10 = 0;
            if (fVar != null) {
                fVar.u();
                ArrayList<i> H = this.f785c.H();
                int size = H.size();
                int i11 = 0;
                for (int i12 = 0; i12 < size; i12++) {
                    i iVar = H.get(i12);
                    if (t(i11, iVar)) {
                        View childAt = viewGroup.getChildAt(i11);
                        i itemData = childAt instanceof n.a ? ((n.a) childAt).getItemData() : null;
                        View r10 = r(iVar, childAt, viewGroup);
                        if (iVar != itemData) {
                            r10.setPressed(false);
                            r10.jumpDrawablesToCurrentState();
                        }
                        if (r10 != childAt) {
                            m(r10, i11);
                        }
                        i11++;
                    }
                }
                i10 = i11;
            }
            while (i10 < viewGroup.getChildCount()) {
                if (!p(viewGroup, i10)) {
                    i10++;
                }
            }
        }
    }

    public boolean j() {
        return false;
    }

    public boolean k(f fVar, i iVar) {
        return false;
    }

    public void l(Context context, f fVar) {
        this.f784b = context;
        this.f787e = LayoutInflater.from(context);
        this.f785c = fVar;
    }

    /* access modifiers changed from: protected */
    public void m(View view, int i10) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
        ((ViewGroup) this.f791i).addView(view, i10);
    }

    public abstract void n(i iVar, n.a aVar);

    public n.a o(ViewGroup viewGroup) {
        return (n.a) this.f786d.inflate(this.f790h, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public boolean p(ViewGroup viewGroup, int i10) {
        viewGroup.removeViewAt(i10);
        return true;
    }

    public m.a q() {
        return this.f788f;
    }

    public View r(i iVar, View view, ViewGroup viewGroup) {
        n.a o10 = view instanceof n.a ? (n.a) view : o(viewGroup);
        n(iVar, o10);
        return (View) o10;
    }

    public void s(int i10) {
        this.f792j = i10;
    }

    public boolean t(int i10, i iVar) {
        return true;
    }
}
