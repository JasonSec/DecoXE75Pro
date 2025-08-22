package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.FilterQueryProvider;
import android.widget.Filterable;
import androidx.annotation.RestrictTo;
import androidx.cursoradapter.widget.b;

public abstract class a extends BaseAdapter implements Filterable, b.a {
    @Deprecated

    /* renamed from: j  reason: collision with root package name */
    public static final int f10133j = 1;

    /* renamed from: k  reason: collision with root package name */
    public static final int f10134k = 2;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: a  reason: collision with root package name */
    protected boolean f10135a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: b  reason: collision with root package name */
    protected boolean f10136b;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: c  reason: collision with root package name */
    protected Cursor f10137c;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: d  reason: collision with root package name */
    protected Context f10138d;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: e  reason: collision with root package name */
    protected int f10139e;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: f  reason: collision with root package name */
    protected C0082a f10140f;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: g  reason: collision with root package name */
    protected DataSetObserver f10141g;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: h  reason: collision with root package name */
    protected b f10142h;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: i  reason: collision with root package name */
    protected FilterQueryProvider f10143i;

    /* renamed from: androidx.cursoradapter.widget.a$a  reason: collision with other inner class name */
    private class C0082a extends ContentObserver {
        C0082a() {
            super(new Handler());
        }

        public boolean deliverSelfNotifications() {
            return true;
        }

        public void onChange(boolean z10) {
            a.this.k();
        }
    }

    private class b extends DataSetObserver {
        b() {
        }

        public void onChanged() {
            a aVar = a.this;
            aVar.f10135a = true;
            aVar.notifyDataSetChanged();
        }

        public void onInvalidated() {
            a aVar = a.this;
            aVar.f10135a = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    @Deprecated
    public a(Context context, Cursor cursor) {
        g(context, cursor, 1);
    }

    public a(Context context, Cursor cursor, int i10) {
        g(context, cursor, i10);
    }

    public a(Context context, Cursor cursor, boolean z10) {
        g(context, cursor, z10 ? 1 : 2);
    }

    public CharSequence a(Cursor cursor) {
        return cursor == null ? "" : cursor.toString();
    }

    public void b(Cursor cursor) {
        Cursor m10 = m(cursor);
        if (m10 != null) {
            m10.close();
        }
    }

    public Cursor c(CharSequence charSequence) {
        FilterQueryProvider filterQueryProvider = this.f10143i;
        return filterQueryProvider != null ? filterQueryProvider.runQuery(charSequence) : this.f10137c;
    }

    public Cursor d() {
        return this.f10137c;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    public FilterQueryProvider f() {
        return this.f10143i;
    }

    /* access modifiers changed from: package-private */
    public void g(Context context, Cursor cursor, int i10) {
        b bVar;
        boolean z10 = false;
        if ((i10 & 1) == 1) {
            i10 |= 2;
            this.f10136b = true;
        } else {
            this.f10136b = false;
        }
        if (cursor != null) {
            z10 = true;
        }
        this.f10137c = cursor;
        this.f10135a = z10;
        this.f10138d = context;
        this.f10139e = z10 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i10 & 2) == 2) {
            this.f10140f = new C0082a();
            bVar = new b();
        } else {
            bVar = null;
            this.f10140f = null;
        }
        this.f10141g = bVar;
        if (z10) {
            C0082a aVar = this.f10140f;
            if (aVar != null) {
                cursor.registerContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f10141g;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public int getCount() {
        Cursor cursor;
        if (!this.f10135a || (cursor = this.f10137c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f10135a) {
            return null;
        }
        this.f10137c.moveToPosition(i10);
        if (view == null) {
            view = i(this.f10138d, this.f10137c, viewGroup);
        }
        e(view, this.f10138d, this.f10137c);
        return view;
    }

    public Filter getFilter() {
        if (this.f10142h == null) {
            this.f10142h = new b(this);
        }
        return this.f10142h;
    }

    public Object getItem(int i10) {
        Cursor cursor;
        if (!this.f10135a || (cursor = this.f10137c) == null) {
            return null;
        }
        cursor.moveToPosition(i10);
        return this.f10137c;
    }

    public long getItemId(int i10) {
        Cursor cursor;
        if (!this.f10135a || (cursor = this.f10137c) == null || !cursor.moveToPosition(i10)) {
            return 0;
        }
        return this.f10137c.getLong(this.f10139e);
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        if (!this.f10135a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        } else if (this.f10137c.moveToPosition(i10)) {
            if (view == null) {
                view = j(this.f10138d, this.f10137c, viewGroup);
            }
            e(view, this.f10138d, this.f10137c);
            return view;
        } else {
            throw new IllegalStateException("couldn't move cursor to position " + i10);
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public void h(Context context, Cursor cursor, boolean z10) {
        g(context, cursor, z10 ? 1 : 2);
    }

    public boolean hasStableIds() {
        return true;
    }

    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return j(context, cursor, viewGroup);
    }

    public abstract View j(Context context, Cursor cursor, ViewGroup viewGroup);

    /* access modifiers changed from: protected */
    public void k() {
        Cursor cursor;
        if (this.f10136b && (cursor = this.f10137c) != null && !cursor.isClosed()) {
            this.f10135a = this.f10137c.requery();
        }
    }

    public void l(FilterQueryProvider filterQueryProvider) {
        this.f10143i = filterQueryProvider;
    }

    public Cursor m(Cursor cursor) {
        Cursor cursor2 = this.f10137c;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0082a aVar = this.f10140f;
            if (aVar != null) {
                cursor2.unregisterContentObserver(aVar);
            }
            DataSetObserver dataSetObserver = this.f10141g;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f10137c = cursor;
        if (cursor != null) {
            C0082a aVar2 = this.f10140f;
            if (aVar2 != null) {
                cursor.registerContentObserver(aVar2);
            }
            DataSetObserver dataSetObserver2 = this.f10141g;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f10139e = cursor.getColumnIndexOrThrow("_id");
            this.f10135a = true;
            notifyDataSetChanged();
        } else {
            this.f10139e = -1;
            this.f10135a = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
