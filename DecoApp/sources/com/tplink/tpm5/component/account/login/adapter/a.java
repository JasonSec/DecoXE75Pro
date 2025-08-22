package com.tplink.tpm5.component.account.login.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tplink.tpm5.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class a extends BaseAdapter implements Filterable {

    /* renamed from: a  reason: collision with root package name */
    private b f58524a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public List<String> f58525b;

    /* renamed from: c  reason: collision with root package name */
    private final LayoutInflater f58526c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<String> f58527d;

    private class b extends Filter {
        private b() {
        }

        /* access modifiers changed from: protected */
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (a.this.f58527d == null) {
                ArrayList unused = a.this.f58527d = new ArrayList(a.this.f58525b);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList a10 = a.this.f58527d;
                filterResults.values = a10;
                filterResults.count = a10.size();
                return filterResults;
            }
            String charSequence2 = charSequence.toString();
            ArrayList a11 = a.this.f58527d;
            int size = a11.size();
            ArrayList arrayList = new ArrayList(size);
            int indexOf = charSequence2.indexOf(64);
            if (indexOf <= 0) {
                filterResults.values = arrayList;
                filterResults.count = 0;
                return filterResults;
            }
            for (int i10 = 0; i10 < size; i10++) {
                String str = (String) a11.get(i10);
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
            List unused = a.this.f58525b = (List) filterResults.values;
            if (filterResults.count > 0) {
                a.this.notifyDataSetChanged();
            } else {
                a.this.notifyDataSetInvalidated();
            }
        }
    }

    public a(Context context) {
        this.f58526c = LayoutInflater.from(context);
        this.f58525b = Arrays.asList(context.getResources().getStringArray(R.array.email));
    }

    private View e(LayoutInflater layoutInflater, int i10, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = layoutInflater.inflate(R.layout.tpds_popup_dropdown_item, viewGroup, false);
        }
        try {
            TextView textView = (TextView) view;
            Object item = getItem(i10);
            textView.setText(item instanceof CharSequence ? (CharSequence) item : item.toString());
            return view;
        } catch (ClassCastException e10) {
            throw new IllegalStateException("ArrayAdapter requires the resource ID to be a TextView", e10);
        }
    }

    public int getCount() {
        List<String> list = this.f58525b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public Filter getFilter() {
        if (this.f58524a == null) {
            this.f58524a = new b();
        }
        return this.f58524a;
    }

    public Object getItem(int i10) {
        return this.f58525b.get(i10);
    }

    public long getItemId(int i10) {
        return (long) i10;
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        return e(this.f58526c, i10, view, viewGroup);
    }
}
