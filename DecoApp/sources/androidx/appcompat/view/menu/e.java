package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.n;
import java.util.ArrayList;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class e extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    f f810a;

    /* renamed from: b  reason: collision with root package name */
    private int f811b = -1;

    /* renamed from: c  reason: collision with root package name */
    private boolean f812c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f813d;

    /* renamed from: e  reason: collision with root package name */
    private final LayoutInflater f814e;

    /* renamed from: f  reason: collision with root package name */
    private final int f815f;

    public e(f fVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.f813d = z10;
        this.f814e = layoutInflater;
        this.f810a = fVar;
        this.f815f = i10;
        a();
    }

    /* access modifiers changed from: package-private */
    public void a() {
        i y10 = this.f810a.y();
        if (y10 != null) {
            ArrayList<i> C = this.f810a.C();
            int size = C.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (C.get(i10) == y10) {
                    this.f811b = i10;
                    return;
                }
            }
        }
        this.f811b = -1;
    }

    public f b() {
        return this.f810a;
    }

    public boolean c() {
        return this.f812c;
    }

    /* renamed from: d */
    public i getItem(int i10) {
        ArrayList<i> C = this.f813d ? this.f810a.C() : this.f810a.H();
        int i11 = this.f811b;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return C.get(i10);
    }

    public void e(boolean z10) {
        this.f812c = z10;
    }

    public int getCount() {
        ArrayList<i> C = this.f813d ? this.f810a.C() : this.f810a.H();
        int i10 = this.f811b;
        int size = C.size();
        return i10 < 0 ? size : size - 1;
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f814e.inflate(this.f815f, viewGroup, false);
        }
        int groupId = getItem(i10).getGroupId();
        int i11 = i10 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f810a.I() && groupId != (i11 >= 0 ? getItem(i11).getGroupId() : groupId));
        n.a aVar = (n.a) view;
        if (this.f812c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i10), 0);
        return view;
    }

    public void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
