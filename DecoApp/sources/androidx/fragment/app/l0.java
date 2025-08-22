package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

final class l0 extends Writer {

    /* renamed from: a  reason: collision with root package name */
    private final String f11786a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f11787b = new StringBuilder(128);

    l0(String str) {
        this.f11786a = str;
    }

    private void a() {
        if (this.f11787b.length() > 0) {
            Log.d(this.f11786a, this.f11787b.toString());
            StringBuilder sb2 = this.f11787b;
            sb2.delete(0, sb2.length());
        }
    }

    public void close() {
        a();
    }

    public void flush() {
        a();
    }

    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == 10) {
                a();
            } else {
                this.f11787b.append(c10);
            }
        }
    }
}
