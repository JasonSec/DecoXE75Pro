package androidx.browser.trusted;

import androidx.annotation.NonNull;
import androidx.concurrent.futures.b;
import e3.a;

class c {
    private c() {
    }

    @NonNull
    static <T> a<T> a(@NonNull Throwable th2) {
        b a10 = b.a();
        a10.setException(th2);
        return a10;
    }
}
