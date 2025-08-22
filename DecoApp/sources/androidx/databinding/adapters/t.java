package androidx.databinding.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.RestrictTo;
import androidx.databinding.m;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY})
class t<T> extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    private List<T> f10297a;

    /* renamed from: b  reason: collision with root package name */
    private m.a f10298b;

    /* renamed from: c  reason: collision with root package name */
    private final Context f10299c;

    /* renamed from: d  reason: collision with root package name */
    private final int f10300d;

    /* renamed from: e  reason: collision with root package name */
    private final int f10301e;

    /* renamed from: f  reason: collision with root package name */
    private final int f10302f;

    /* renamed from: g  reason: collision with root package name */
    private final LayoutInflater f10303g;

    class a extends m.a {
        a() {
        }

        public void a(m mVar) {
            t.this.notifyDataSetChanged();
        }

        public void f(m mVar, int i10, int i11) {
            t.this.notifyDataSetChanged();
        }

        public void g(m mVar, int i10, int i11) {
            t.this.notifyDataSetChanged();
        }

        public void h(m mVar, int i10, int i11, int i12) {
            t.this.notifyDataSetChanged();
        }

        public void i(m mVar, int i10, int i11) {
            t.this.notifyDataSetChanged();
        }
    }

    public t(Context context, List<T> list, int i10, int i11, int i12) {
        this.f10299c = context;
        this.f10301e = i10;
        this.f10300d = i11;
        this.f10302f = i12;
        this.f10303g = i10 == 0 ? null : (LayoutInflater) context.getSystemService("layout_inflater");
        b(list);
    }

    public View a(int i10, int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = i10 == 0 ? new TextView(this.f10299c) : this.f10303g.inflate(i10, viewGroup, false);
        }
        int i12 = this.f10302f;
        TextView textView = (TextView) (i12 == 0 ? view : view.findViewById(i12));
        T t10 = this.f10297a.get(i11);
        textView.setText(t10 instanceof CharSequence ? (CharSequence) t10 : String.valueOf(t10));
        return view;
    }

    public void b(List<T> list) {
        List<T> list2 = this.f10297a;
        if (list2 != list) {
            if (list2 instanceof m) {
                ((m) list2).removeOnListChangedCallback(this.f10298b);
            }
            this.f10297a = list;
            if (list instanceof m) {
                if (this.f10298b == null) {
                    this.f10298b = new a();
                }
                ((m) this.f10297a).addOnListChangedCallback(this.f10298b);
            }
            notifyDataSetChanged();
        }
    }

    public int getCount() {
        return this.f10297a.size();
    }

    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        return a(this.f10300d, i10, view, viewGroup);
    }

    public Object getItem(int i10) {
        return this.f10297a.get(i10);
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        return a(this.f10301e, i10, view, viewGroup);
    }
}
