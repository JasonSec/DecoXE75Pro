package androidx.biometric;

import androidx.annotation.Nullable;
import java.util.Arrays;

class e {

    /* renamed from: a  reason: collision with root package name */
    private final int f2432a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f2433b;

    e(int i10, @Nullable CharSequence charSequence) {
        this.f2432a = i10;
        this.f2433b = charSequence;
    }

    @Nullable
    private static String a(@Nullable CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    private boolean d(@Nullable CharSequence charSequence) {
        String a10 = a(this.f2433b);
        String a11 = a(charSequence);
        return (a10 == null && a11 == null) || (a10 != null && a10.equals(a11));
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f2432a;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence c() {
        return this.f2433b;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f2432a == eVar.f2432a && d(eVar.f2433b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2432a), a(this.f2433b)});
    }
}
