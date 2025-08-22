package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.RestrictTo;
import androidx.core.view.p3;
import androidx.core.view.q3;
import androidx.core.view.r3;
import java.util.ArrayList;
import java.util.Iterator;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class i {

    /* renamed from: a  reason: collision with root package name */
    final ArrayList<p3> f687a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private long f688b = -1;

    /* renamed from: c  reason: collision with root package name */
    private Interpolator f689c;

    /* renamed from: d  reason: collision with root package name */
    q3 f690d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f691e;

    /* renamed from: f  reason: collision with root package name */
    private final r3 f692f = new a();

    class a extends r3 {

        /* renamed from: a  reason: collision with root package name */
        private boolean f693a = false;

        /* renamed from: b  reason: collision with root package name */
        private int f694b = 0;

        a() {
        }

        public void b(View view) {
            int i10 = this.f694b + 1;
            this.f694b = i10;
            if (i10 == i.this.f687a.size()) {
                q3 q3Var = i.this.f690d;
                if (q3Var != null) {
                    q3Var.b((View) null);
                }
                d();
            }
        }

        public void c(View view) {
            if (!this.f693a) {
                this.f693a = true;
                q3 q3Var = i.this.f690d;
                if (q3Var != null) {
                    q3Var.c((View) null);
                }
            }
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f694b = 0;
            this.f693a = false;
            i.this.b();
        }
    }

    public void a() {
        if (this.f691e) {
            Iterator<p3> it2 = this.f687a.iterator();
            while (it2.hasNext()) {
                it2.next().d();
            }
            this.f691e = false;
        }
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f691e = false;
    }

    public i c(p3 p3Var) {
        if (!this.f691e) {
            this.f687a.add(p3Var);
        }
        return this;
    }

    public i d(p3 p3Var, p3 p3Var2) {
        this.f687a.add(p3Var);
        p3Var2.w(p3Var.e());
        this.f687a.add(p3Var2);
        return this;
    }

    public i e(long j10) {
        if (!this.f691e) {
            this.f688b = j10;
        }
        return this;
    }

    public i f(Interpolator interpolator) {
        if (!this.f691e) {
            this.f689c = interpolator;
        }
        return this;
    }

    public i g(q3 q3Var) {
        if (!this.f691e) {
            this.f690d = q3Var;
        }
        return this;
    }

    public void h() {
        if (!this.f691e) {
            Iterator<p3> it2 = this.f687a.iterator();
            while (it2.hasNext()) {
                p3 next = it2.next();
                long j10 = this.f688b;
                if (j10 >= 0) {
                    next.s(j10);
                }
                Interpolator interpolator = this.f689c;
                if (interpolator != null) {
                    next.t(interpolator);
                }
                if (this.f690d != null) {
                    next.u(this.f692f);
                }
                next.y();
            }
            this.f691e = true;
        }
    }
}
