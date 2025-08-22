package androidx.camera.core.impl.utils;

import androidx.annotation.RequiresApi;

@RequiresApi(21)
class p {

    /* renamed from: a  reason: collision with root package name */
    public final int f4528a;

    /* renamed from: b  reason: collision with root package name */
    public final String f4529b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4530c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4531d;

    p(String str, int i10, int i11) {
        this.f4529b = str;
        this.f4528a = i10;
        this.f4530c = i11;
        this.f4531d = -1;
    }

    p(String str, int i10, int i11, int i12) {
        this.f4529b = str;
        this.f4528a = i10;
        this.f4530c = i11;
        this.f4531d = i12;
    }

    /* access modifiers changed from: package-private */
    public boolean a(int i10) {
        int i11;
        int i12 = this.f4530c;
        if (i12 == 7 || i10 == 7 || i12 == i10 || (i11 = this.f4531d) == i10) {
            return true;
        }
        if ((i12 == 4 || i11 == 4) && i10 == 3) {
            return true;
        }
        if ((i12 == 9 || i11 == 9) && i10 == 8) {
            return true;
        }
        return (i12 == 12 || i11 == 12) && i10 == 11;
    }
}
