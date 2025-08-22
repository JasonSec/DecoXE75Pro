package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.os.OperationCanceledException;
import androidx.core.os.d;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;

public class b extends a<Cursor> {

    /* renamed from: r  reason: collision with root package name */
    final c<Cursor>.a f12129r = new c.a();

    /* renamed from: s  reason: collision with root package name */
    Uri f12130s;

    /* renamed from: t  reason: collision with root package name */
    String[] f12131t;

    /* renamed from: u  reason: collision with root package name */
    String f12132u;

    /* renamed from: v  reason: collision with root package name */
    String[] f12133v;

    /* renamed from: w  reason: collision with root package name */
    String f12134w;

    /* renamed from: x  reason: collision with root package name */
    Cursor f12135x;

    /* renamed from: y  reason: collision with root package name */
    d f12136y;

    public b(@NonNull Context context) {
        super(context);
    }

    public b(@NonNull Context context, @NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        super(context);
        this.f12130s = uri;
        this.f12131t = strArr;
        this.f12132u = str;
        this.f12133v = strArr2;
        this.f12134w = str2;
    }

    public void D() {
        super.D();
        synchronized (this) {
            d dVar = this.f12136y;
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    /* renamed from: N */
    public void f(Cursor cursor) {
        if (!l()) {
            Cursor cursor2 = this.f12135x;
            this.f12135x = cursor;
            if (m()) {
                super.f(cursor);
            }
            if (cursor2 != null && cursor2 != cursor && !cursor2.isClosed()) {
                cursor2.close();
            }
        } else if (cursor != null) {
            cursor.close();
        }
    }

    @Nullable
    public String[] O() {
        return this.f12131t;
    }

    @Nullable
    public String P() {
        return this.f12132u;
    }

    @Nullable
    public String[] Q() {
        return this.f12133v;
    }

    @Nullable
    public String R() {
        return this.f12134w;
    }

    @NonNull
    public Uri S() {
        return this.f12130s;
    }

    /* renamed from: T */
    public Cursor I() {
        Cursor a10;
        synchronized (this) {
            if (!H()) {
                this.f12136y = new d();
            } else {
                throw new OperationCanceledException();
            }
        }
        try {
            a10 = androidx.core.content.b.a(i().getContentResolver(), this.f12130s, this.f12131t, this.f12132u, this.f12133v, this.f12134w, this.f12136y);
            if (a10 != null) {
                a10.getCount();
                a10.registerContentObserver(this.f12129r);
            }
            synchronized (this) {
                this.f12136y = null;
            }
            return a10;
        } catch (RuntimeException e10) {
            a10.close();
            throw e10;
        } catch (Throwable th2) {
            synchronized (this) {
                this.f12136y = null;
                throw th2;
            }
        }
    }

    /* renamed from: U */
    public void J(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }

    public void V(@Nullable String[] strArr) {
        this.f12131t = strArr;
    }

    public void W(@Nullable String str) {
        this.f12132u = str;
    }

    public void X(@Nullable String[] strArr) {
        this.f12133v = strArr;
    }

    public void Y(@Nullable String str) {
        this.f12134w = str;
    }

    public void Z(@NonNull Uri uri) {
        this.f12130s = uri;
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f12130s);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f12131t));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f12132u);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f12133v));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f12134w);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f12135x);
        printWriter.print(str);
        printWriter.print("mContentChanged=");
        printWriter.println(this.f12144h);
    }

    /* access modifiers changed from: protected */
    public void r() {
        super.r();
        t();
        Cursor cursor = this.f12135x;
        if (cursor != null && !cursor.isClosed()) {
            this.f12135x.close();
        }
        this.f12135x = null;
    }

    /* access modifiers changed from: protected */
    public void s() {
        Cursor cursor = this.f12135x;
        if (cursor != null) {
            f(cursor);
        }
        if (A() || this.f12135x == null) {
            h();
        }
    }

    /* access modifiers changed from: protected */
    public void t() {
        b();
    }
}
