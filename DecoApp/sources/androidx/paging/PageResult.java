package androidx.paging;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

class PageResult<T> {

    /* renamed from: e  reason: collision with root package name */
    private static final PageResult f12821e = new PageResult(Collections.emptyList(), 0);

    /* renamed from: f  reason: collision with root package name */
    private static final PageResult f12822f = new PageResult(Collections.emptyList(), 0);

    /* renamed from: g  reason: collision with root package name */
    static final int f12823g = 0;

    /* renamed from: h  reason: collision with root package name */
    static final int f12824h = 1;

    /* renamed from: i  reason: collision with root package name */
    static final int f12825i = 2;

    /* renamed from: j  reason: collision with root package name */
    static final int f12826j = 3;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final List<T> f12827a;

    /* renamed from: b  reason: collision with root package name */
    public final int f12828b;

    /* renamed from: c  reason: collision with root package name */
    public final int f12829c;

    /* renamed from: d  reason: collision with root package name */
    public final int f12830d;

    @Retention(RetentionPolicy.SOURCE)
    @interface ResultType {
    }

    static abstract class a<T> {
        a() {
        }

        @MainThread
        public abstract void a(int i10, @NonNull PageResult<T> pageResult);
    }

    PageResult(@NonNull List<T> list, int i10) {
        this.f12827a = list;
        this.f12828b = 0;
        this.f12829c = 0;
        this.f12830d = i10;
    }

    PageResult(@NonNull List<T> list, int i10, int i11, int i12) {
        this.f12827a = list;
        this.f12828b = i10;
        this.f12829c = i11;
        this.f12830d = i12;
    }

    static <T> PageResult<T> a() {
        return f12821e;
    }

    static <T> PageResult<T> b() {
        return f12822f;
    }

    public boolean c() {
        return this == f12822f;
    }

    public String toString() {
        return "Result " + this.f12828b + ", " + this.f12827a + ", " + this.f12829c + ", offset " + this.f12830d;
    }
}
