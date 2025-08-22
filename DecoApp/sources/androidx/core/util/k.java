package androidx.core.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import java.io.Writer;

@Deprecated
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class k extends Writer {

    /* renamed from: a  reason: collision with root package name */
    private final String f9446a;

    /* renamed from: b  reason: collision with root package name */
    private StringBuilder f9447b = new StringBuilder(128);

    public k(String str) {
        this.f9446a = str;
    }

    private void a() {
        if (this.f9447b.length() > 0) {
            Log.d(this.f9446a, this.f9447b.toString());
            StringBuilder sb2 = this.f9447b;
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
                this.f9447b.append(c10);
            }
        }
    }
}
