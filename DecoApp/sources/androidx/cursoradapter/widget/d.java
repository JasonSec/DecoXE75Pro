package androidx.cursoradapter.widget;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RestrictTo;

public class d extends c {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: o  reason: collision with root package name */
    protected int[] f10150o;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: p  reason: collision with root package name */
    protected int[] f10151p;

    /* renamed from: q  reason: collision with root package name */
    private int f10152q = -1;

    /* renamed from: r  reason: collision with root package name */
    private a f10153r;

    /* renamed from: s  reason: collision with root package name */
    private b f10154s;

    /* renamed from: t  reason: collision with root package name */
    String[] f10155t;

    public interface a {
        CharSequence a(Cursor cursor);
    }

    public interface b {
        boolean a(View view, Cursor cursor, int i10);
    }

    @Deprecated
    public d(Context context, int i10, Cursor cursor, String[] strArr, int[] iArr) {
        super(context, i10, cursor);
        this.f10151p = iArr;
        this.f10155t = strArr;
        q(cursor, strArr);
    }

    public d(Context context, int i10, Cursor cursor, String[] strArr, int[] iArr, int i11) {
        super(context, i10, cursor, i11);
        this.f10151p = iArr;
        this.f10155t = strArr;
        q(cursor, strArr);
    }

    private void q(Cursor cursor, String[] strArr) {
        if (cursor != null) {
            int length = strArr.length;
            int[] iArr = this.f10150o;
            if (iArr == null || iArr.length != length) {
                this.f10150o = new int[length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f10150o[i10] = cursor.getColumnIndexOrThrow(strArr[i10]);
            }
            return;
        }
        this.f10150o = null;
    }

    public CharSequence a(Cursor cursor) {
        a aVar = this.f10153r;
        if (aVar != null) {
            return aVar.a(cursor);
        }
        int i10 = this.f10152q;
        return i10 > -1 ? cursor.getString(i10) : super.a(cursor);
    }

    public void e(View view, Context context, Cursor cursor) {
        b bVar = this.f10154s;
        int[] iArr = this.f10151p;
        int length = iArr.length;
        int[] iArr2 = this.f10150o;
        for (int i10 = 0; i10 < length; i10++) {
            View findViewById = view.findViewById(iArr[i10]);
            if (findViewById != null) {
                if (bVar != null ? bVar.a(findViewById, cursor, iArr2[i10]) : false) {
                    continue;
                } else {
                    String string = cursor.getString(iArr2[i10]);
                    if (string == null) {
                        string = "";
                    }
                    if (findViewById instanceof TextView) {
                        z((TextView) findViewById, string);
                    } else if (findViewById instanceof ImageView) {
                        y((ImageView) findViewById, string);
                    } else {
                        throw new IllegalStateException(findViewById.getClass().getName() + " is not a " + " view that can be bounds by this SimpleCursorAdapter");
                    }
                }
            }
        }
    }

    public Cursor m(Cursor cursor) {
        q(cursor, this.f10155t);
        return super.m(cursor);
    }

    public void p(Cursor cursor, String[] strArr, int[] iArr) {
        this.f10155t = strArr;
        this.f10151p = iArr;
        q(cursor, strArr);
        super.b(cursor);
    }

    public a r() {
        return this.f10153r;
    }

    public int s() {
        return this.f10152q;
    }

    public b t() {
        return this.f10154s;
    }

    public void v(a aVar) {
        this.f10153r = aVar;
    }

    public void w(int i10) {
        this.f10152q = i10;
    }

    public void x(b bVar) {
        this.f10154s = bVar;
    }

    public void y(ImageView imageView, String str) {
        try {
            imageView.setImageResource(Integer.parseInt(str));
        } catch (NumberFormatException unused) {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    public void z(TextView textView, String str) {
        textView.setText(str);
    }
}
