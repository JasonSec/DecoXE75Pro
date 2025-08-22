package com.tplink.apps.design.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tplink.apps.design.c;
import com.tplink.design.util.accessibility.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import pb.b;

public class c extends BaseAdapter implements Filterable {

    /* renamed from: a  reason: collision with root package name */
    private b f29708a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<String> f29709b;

    /* renamed from: c  reason: collision with root package name */
    private final LayoutInflater f29710c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<String> f29711d;

    private class b extends Filter {
        private b() {
        }

        /* access modifiers changed from: protected */
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (c.this.f29711d == null) {
                ArrayList unused = c.this.f29711d = new ArrayList(c.this.f29709b);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList c10 = c.this.f29711d;
                filterResults.values = c10;
                filterResults.count = c10.size();
                return filterResults;
            }
            String charSequence2 = charSequence.toString();
            ArrayList c11 = c.this.f29711d;
            int size = c11.size();
            ArrayList arrayList = new ArrayList(size);
            int indexOf = charSequence2.indexOf(64);
            if (indexOf <= 0) {
                filterResults.values = arrayList;
                filterResults.count = 0;
                return filterResults;
            }
            for (int i10 = 0; i10 < size; i10++) {
                String str = (String) c11.get(i10);
                if (str != null) {
                    String substring = charSequence2.substring(0, indexOf);
                    String substring2 = charSequence2.substring(indexOf);
                    if (!str.equals(substring2) && str.startsWith(substring2)) {
                        arrayList.add(substring + str);
                    }
                }
            }
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            return filterResults;
        }

        /* access modifiers changed from: protected */
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            List unused = c.this.f29709b = (List) filterResults.values;
            if (filterResults.count > 0) {
                c.this.notifyDataSetChanged();
            } else {
                c.this.notifyDataSetInvalidated();
            }
        }
    }

    public c(Context context) {
        this.f29710c = LayoutInflater.from(context);
        this.f29709b = Arrays.asList(context.getResources().getStringArray(c.b.mp_email));
    }

    private View g(LayoutInflater layoutInflater, int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = layoutInflater.inflate(b.k.tpds_popup_dropdown_item, viewGroup, false);
        }
        try {
            TextView textView = (TextView) view;
            Object item = getItem(i10);
            textView.setText(item instanceof CharSequence ? (CharSequence) item : item.toString());
            g.g(view).r(new a(textView)).f(new b());
            return view;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("ArrayAdapter requires the resource ID to be a TextView", e10);
        }
    }

    public int getCount() {
        List<String> list = this.f29709b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Filter getFilter() {
        if (this.f29708a == null) {
            this.f29708a = new b();
        }
        return this.f29708a;
    }

    public Object getItem(int i10) {
        return this.f29709b.get(i10);
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        return g(this.f29710c, i10, view, viewGroup);
    }
}
