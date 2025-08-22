package androidx.cursoradapter.widget;

import android.database.Cursor;
import android.widget.Filter;

class b extends Filter {

    /* renamed from: a  reason: collision with root package name */
    a f10146a;

    interface a {
        CharSequence a(Cursor cursor);

        void b(Cursor cursor);

        Cursor c(CharSequence charSequence);

        Cursor d();
    }

    b(a aVar) {
        this.f10146a = aVar;
    }

    public CharSequence convertResultToString(Object obj) {
        return this.f10146a.a((Cursor) obj);
    }

    /* access modifiers changed from: protected */
    public Filter.FilterResults performFiltering(CharSequence charSequence) {
        Cursor c10 = this.f10146a.c(charSequence);
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (c10 != null) {
            filterResults.count = c10.getCount();
        } else {
            filterResults.count = 0;
            c10 = null;
        }
        filterResults.values = c10;
        return filterResults;
    }

    /* access modifiers changed from: protected */
    public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        Cursor d10 = this.f10146a.d();
        Object obj = filterResults.values;
        if (obj != null && obj != d10) {
            this.f10146a.b((Cursor) obj);
        }
    }
}
