package k;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final StringBuilder f16212a = new StringBuilder();

    /* renamed from: b  reason: collision with root package name */
    private boolean f16213b = false;

    /* renamed from: c  reason: collision with root package name */
    private int f16214c = 0;

    private void c() {
        for (int i10 = 0; i10 < this.f16214c; i10++) {
            this.f16212a.append("  ");
        }
    }

    private void d(@NonNull String str) {
        int i10;
        int indexOf = str.indexOf("\n");
        if (indexOf == 0) {
            this.f16212a.append("\n");
            this.f16213b = true;
            if (str.length() > 1) {
                i10 = indexOf + 1;
            } else {
                return;
            }
        } else if (indexOf >= 1) {
            d(str.substring(0, indexOf));
            this.f16212a.append("\n");
            this.f16213b = true;
            i10 = indexOf + 1;
            if (str.length() <= i10) {
                return;
            }
        } else {
            if (this.f16213b) {
                c();
                this.f16213b = false;
            }
            this.f16212a.append(str);
            return;
        }
        d(str.substring(i10));
    }

    @NonNull
    public b a(@NonNull Object obj) {
        d(obj.toString());
        return this;
    }

    @NonNull
    public b b(@NonNull String str) {
        d(str);
        return this;
    }

    @NonNull
    public b e() throws IllegalStateException {
        int i10 = this.f16214c;
        if (i10 != 0) {
            this.f16214c = i10 - 1;
            return this;
        }
        throw new IllegalStateException("Cannot set indent level below 0.");
    }

    @NonNull
    public b f() {
        this.f16214c++;
        return this;
    }

    @NonNull
    public String toString() {
        return this.f16212a.toString();
    }
}
