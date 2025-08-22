package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.widget.AbsListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.target.o;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.request.transition.f;
import com.bumptech.glide.util.n;
import java.util.List;
import java.util.Queue;

public class g<T> implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    private final int f18490a;

    /* renamed from: b  reason: collision with root package name */
    private final d f18491b;

    /* renamed from: c  reason: collision with root package name */
    private final l f18492c;

    /* renamed from: d  reason: collision with root package name */
    private final a<T> f18493d;

    /* renamed from: e  reason: collision with root package name */
    private final b<T> f18494e;

    /* renamed from: f  reason: collision with root package name */
    private int f18495f;

    /* renamed from: g  reason: collision with root package name */
    private int f18496g;

    /* renamed from: h  reason: collision with root package name */
    private int f18497h = -1;

    /* renamed from: i  reason: collision with root package name */
    private int f18498i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f18499j = true;

    public interface a<U> {
        @NonNull
        List<U> a(int i10);

        @Nullable
        k<?> b(@NonNull U u10);
    }

    public interface b<T> {
        @Nullable
        int[] a(@NonNull T t10, int i10, int i11);
    }

    private static final class c implements p<Object> {

        /* renamed from: a  reason: collision with root package name */
        int f18500a;

        /* renamed from: b  reason: collision with root package name */
        int f18501b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private e f18502c;

        c() {
        }

        public void a(@NonNull o oVar) {
        }

        public void h(@Nullable Drawable drawable) {
        }

        @Nullable
        public e i() {
            return this.f18502c;
        }

        public void j(@Nullable Drawable drawable) {
        }

        public void k(@NonNull Object obj, @Nullable f<? super Object> fVar) {
        }

        public void m(@Nullable e eVar) {
            this.f18502c = eVar;
        }

        public void n(@Nullable Drawable drawable) {
        }

        public void onDestroy() {
        }

        public void onStart() {
        }

        public void onStop() {
        }

        public void q(@NonNull o oVar) {
            oVar.e(this.f18501b, this.f18500a);
        }
    }

    private static final class d {

        /* renamed from: a  reason: collision with root package name */
        final Queue<c> f18503a;

        d(int i10) {
            this.f18503a = n.f(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                this.f18503a.offer(new c());
            }
        }

        public c a(int i10, int i11) {
            c poll = this.f18503a.poll();
            this.f18503a.offer(poll);
            poll.f18501b = i10;
            poll.f18500a = i11;
            return poll;
        }
    }

    public g(@NonNull l lVar, @NonNull a<T> aVar, @NonNull b<T> bVar, int i10) {
        this.f18492c = lVar;
        this.f18493d = aVar;
        this.f18494e = bVar;
        this.f18490a = i10;
        this.f18491b = new d(i10 + 1);
    }

    private void a() {
        for (int i10 = 0; i10 < this.f18491b.f18503a.size(); i10++) {
            this.f18492c.z(this.f18491b.a(0, 0));
        }
    }

    private void b(int i10, int i11) {
        int i12;
        int i13;
        if (i10 < i11) {
            i12 = Math.max(this.f18495f, i10);
            i13 = i11;
        } else {
            i13 = Math.min(this.f18496g, i10);
            i12 = i11;
        }
        int min = Math.min(this.f18498i, i13);
        int min2 = Math.min(this.f18498i, Math.max(0, i12));
        if (i10 < i11) {
            for (int i14 = min2; i14 < min; i14++) {
                d(this.f18493d.a(i14), i14, true);
            }
        } else {
            for (int i15 = min - 1; i15 >= min2; i15--) {
                d(this.f18493d.a(i15), i15, false);
            }
        }
        this.f18496g = min2;
        this.f18495f = min;
    }

    private void c(int i10, boolean z10) {
        if (this.f18499j != z10) {
            this.f18499j = z10;
            a();
        }
        b(i10, (z10 ? this.f18490a : -this.f18490a) + i10);
    }

    private void d(List<T> list, int i10, boolean z10) {
        int size = list.size();
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e(list.get(i11), i10, i11);
            }
            return;
        }
        for (int i12 = size - 1; i12 >= 0; i12--) {
            e(list.get(i12), i10, i12);
        }
    }

    private void e(@Nullable T t10, int i10, int i11) {
        int[] a10;
        k<?> b10;
        if (t10 != null && (a10 = this.f18494e.a(t10, i10, i11)) != null && (b10 = this.f18493d.b(t10)) != null) {
            b10.r1(this.f18491b.a(a10[0], a10[1]));
        }
    }

    public void onScroll(AbsListView absListView, int i10, int i11, int i12) {
        if (this.f18498i != 0 || i12 != 0) {
            this.f18498i = i12;
            int i13 = this.f18497h;
            if (i10 > i13) {
                c(i11 + i10, true);
            } else if (i10 < i13) {
                c(i10, false);
            }
            this.f18497h = i10;
        }
    }

    public void onScrollStateChanged(AbsListView absListView, int i10) {
    }
}
