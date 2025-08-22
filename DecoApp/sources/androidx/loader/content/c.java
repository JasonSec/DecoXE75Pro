package androidx.loader.content;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.f;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class c<D> {

    /* renamed from: a  reason: collision with root package name */
    int f12137a;

    /* renamed from: b  reason: collision with root package name */
    C0109c<D> f12138b;

    /* renamed from: c  reason: collision with root package name */
    b<D> f12139c;

    /* renamed from: d  reason: collision with root package name */
    Context f12140d;

    /* renamed from: e  reason: collision with root package name */
    boolean f12141e = false;

    /* renamed from: f  reason: collision with root package name */
    boolean f12142f = false;

    /* renamed from: g  reason: collision with root package name */
    boolean f12143g = true;

    /* renamed from: h  reason: collision with root package name */
    boolean f12144h = false;

    /* renamed from: i  reason: collision with root package name */
    boolean f12145i = false;

    public final class a extends ContentObserver {
        public a() {
            super(new Handler());
        }

        public boolean deliverSelfNotifications() {
            return true;
        }

        public void onChange(boolean z10) {
            c.this.p();
        }
    }

    public interface b<D> {
        void a(@NonNull c<D> cVar);
    }

    /* renamed from: androidx.loader.content.c$c  reason: collision with other inner class name */
    public interface C0109c<D> {
        void a(@NonNull c<D> cVar, @Nullable D d10);
    }

    public c(@NonNull Context context) {
        this.f12140d = context.getApplicationContext();
    }

    public boolean A() {
        boolean z10 = this.f12144h;
        this.f12144h = false;
        this.f12145i |= z10;
        return z10;
    }

    @MainThread
    public void B(@NonNull C0109c<D> cVar) {
        C0109c<D> cVar2 = this.f12138b;
        if (cVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (cVar2 == cVar) {
            this.f12138b = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    public void C(@NonNull b<D> bVar) {
        b<D> bVar2 = this.f12139c;
        if (bVar2 == null) {
            throw new IllegalStateException("No listener register");
        } else if (bVar2 == bVar) {
            this.f12139c = null;
        } else {
            throw new IllegalArgumentException("Attempting to unregister the wrong listener");
        }
    }

    @MainThread
    public void a() {
        this.f12142f = true;
        n();
    }

    @MainThread
    public boolean b() {
        return o();
    }

    public void c() {
        this.f12145i = false;
    }

    @NonNull
    public String d(@Nullable D d10) {
        StringBuilder sb2 = new StringBuilder(64);
        f.a(d10, sb2);
        sb2.append("}");
        return sb2.toString();
    }

    @MainThread
    public void e() {
        b<D> bVar = this.f12139c;
        if (bVar != null) {
            bVar.a(this);
        }
    }

    @MainThread
    public void f(@Nullable D d10) {
        C0109c<D> cVar = this.f12138b;
        if (cVar != null) {
            cVar.a(this, d10);
        }
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mId=");
        printWriter.print(this.f12137a);
        printWriter.print(" mListener=");
        printWriter.println(this.f12138b);
        if (this.f12141e || this.f12144h || this.f12145i) {
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.print(this.f12141e);
            printWriter.print(" mContentChanged=");
            printWriter.print(this.f12144h);
            printWriter.print(" mProcessingChange=");
            printWriter.println(this.f12145i);
        }
        if (this.f12142f || this.f12143g) {
            printWriter.print(str);
            printWriter.print("mAbandoned=");
            printWriter.print(this.f12142f);
            printWriter.print(" mReset=");
            printWriter.println(this.f12143g);
        }
    }

    @MainThread
    public void h() {
        q();
    }

    @NonNull
    public Context i() {
        return this.f12140d;
    }

    public int j() {
        return this.f12137a;
    }

    public boolean k() {
        return this.f12142f;
    }

    public boolean l() {
        return this.f12143g;
    }

    public boolean m() {
        return this.f12141e;
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void n() {
    }

    /* access modifiers changed from: protected */
    @MainThread
    public boolean o() {
        return false;
    }

    @MainThread
    public void p() {
        if (this.f12141e) {
            h();
        } else {
            this.f12144h = true;
        }
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void q() {
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void r() {
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void s() {
    }

    /* access modifiers changed from: protected */
    @MainThread
    public void t() {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        f.a(this, sb2);
        sb2.append(" id=");
        sb2.append(this.f12137a);
        sb2.append("}");
        return sb2.toString();
    }

    @MainThread
    public void u(int i10, @NonNull C0109c<D> cVar) {
        if (this.f12138b == null) {
            this.f12138b = cVar;
            this.f12137a = i10;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void v(@NonNull b<D> bVar) {
        if (this.f12139c == null) {
            this.f12139c = bVar;
            return;
        }
        throw new IllegalStateException("There is already a listener registered");
    }

    @MainThread
    public void w() {
        r();
        this.f12143g = true;
        this.f12141e = false;
        this.f12142f = false;
        this.f12144h = false;
        this.f12145i = false;
    }

    public void x() {
        if (this.f12145i) {
            p();
        }
    }

    @MainThread
    public final void y() {
        this.f12141e = true;
        this.f12143g = false;
        this.f12142f = false;
        s();
    }

    @MainThread
    public void z() {
        this.f12141e = false;
        t();
    }
}
