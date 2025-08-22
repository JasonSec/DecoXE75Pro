package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

public abstract class c extends a {

    /* renamed from: l  reason: collision with root package name */
    private int f10147l;

    /* renamed from: m  reason: collision with root package name */
    private int f10148m;

    /* renamed from: n  reason: collision with root package name */
    private LayoutInflater f10149n;

    @Deprecated
    public c(Context context, int i10, Cursor cursor) {
        super(context, cursor);
        this.f10148m = i10;
        this.f10147l = i10;
        this.f10149n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public c(Context context, int i10, Cursor cursor, int i11) {
        super(context, cursor, i11);
        this.f10148m = i10;
        this.f10147l = i10;
        this.f10149n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Deprecated
    public c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f10148m = i10;
        this.f10147l = i10;
        this.f10149n = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    public View i(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10149n.inflate(this.f10148m, viewGroup, false);
    }

    public View j(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f10149n.inflate(this.f10147l, viewGroup, false);
    }

    public void n(int i10) {
        this.f10148m = i10;
    }

    public void o(int i10) {
        this.f10147l = i10;
    }
}
