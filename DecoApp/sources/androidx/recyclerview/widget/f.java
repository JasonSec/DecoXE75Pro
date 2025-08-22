package androidx.recyclerview.widget;

import androidx.annotation.NonNull;

public class f implements u {

    /* renamed from: f  reason: collision with root package name */
    private static final int f13417f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final int f13418g = 1;

    /* renamed from: h  reason: collision with root package name */
    private static final int f13419h = 2;

    /* renamed from: i  reason: collision with root package name */
    private static final int f13420i = 3;

    /* renamed from: a  reason: collision with root package name */
    final u f13421a;

    /* renamed from: b  reason: collision with root package name */
    int f13422b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f13423c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f13424d = -1;

    /* renamed from: e  reason: collision with root package name */
    Object f13425e = null;

    public f(@NonNull u uVar) {
        this.f13421a = uVar;
    }

    public void a(int i10, int i11) {
        int i12;
        if (this.f13422b == 1 && i10 >= (i12 = this.f13423c)) {
            int i13 = this.f13424d;
            if (i10 <= i12 + i13) {
                this.f13424d = i13 + i11;
                this.f13423c = Math.min(i10, i12);
                return;
            }
        }
        e();
        this.f13423c = i10;
        this.f13424d = i11;
        this.f13422b = 1;
    }

    public void b(int i10, int i11) {
        int i12;
        if (this.f13422b != 2 || (i12 = this.f13423c) < i10 || i12 > i10 + i11) {
            e();
            this.f13423c = i10;
            this.f13424d = i11;
            this.f13422b = 2;
            return;
        }
        this.f13424d += i11;
        this.f13423c = i10;
    }

    public void c(int i10, int i11, Object obj) {
        int i12;
        if (this.f13422b == 3) {
            int i13 = this.f13423c;
            int i14 = this.f13424d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f13425e == obj) {
                this.f13423c = Math.min(i10, i13);
                this.f13424d = Math.max(i14 + i13, i12) - this.f13423c;
                return;
            }
        }
        e();
        this.f13423c = i10;
        this.f13424d = i11;
        this.f13425e = obj;
        this.f13422b = 3;
    }

    public void d(int i10, int i11) {
        e();
        this.f13421a.d(i10, i11);
    }

    public void e() {
        int i10 = this.f13422b;
        if (i10 != 0) {
            if (i10 == 1) {
                this.f13421a.a(this.f13423c, this.f13424d);
            } else if (i10 == 2) {
                this.f13421a.b(this.f13423c, this.f13424d);
            } else if (i10 == 3) {
                this.f13421a.c(this.f13423c, this.f13424d, this.f13425e);
            }
            this.f13425e = null;
            this.f13422b = 0;
        }
    }
}
