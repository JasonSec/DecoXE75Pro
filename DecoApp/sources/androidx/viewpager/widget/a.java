package androidx.viewpager.widget;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public abstract class a {

    /* renamed from: c  reason: collision with root package name */
    public static final int f15098c = -1;

    /* renamed from: d  reason: collision with root package name */
    public static final int f15099d = -2;

    /* renamed from: a  reason: collision with root package name */
    private final DataSetObservable f15100a = new DataSetObservable();

    /* renamed from: b  reason: collision with root package name */
    private DataSetObserver f15101b;

    @Deprecated
    public void a(@NonNull View view, int i10, @NonNull Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void b(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        a(viewGroup, i10, obj);
    }

    @Deprecated
    public void c(@NonNull View view) {
    }

    public void d(@NonNull ViewGroup viewGroup) {
        c(viewGroup);
    }

    public abstract int e();

    public int f(@NonNull Object obj) {
        return -1;
    }

    @Nullable
    public CharSequence g(int i10) {
        return null;
    }

    public float h(int i10) {
        return 1.0f;
    }

    @NonNull
    @Deprecated
    public Object i(@NonNull View view, int i10) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @NonNull
    public Object j(@NonNull ViewGroup viewGroup, int i10) {
        return i(viewGroup, i10);
    }

    public abstract boolean k(@NonNull View view, @NonNull Object obj);

    public void l() {
        synchronized (this) {
            DataSetObserver dataSetObserver = this.f15101b;
            if (dataSetObserver != null) {
                dataSetObserver.onChanged();
            }
        }
        this.f15100a.notifyChanged();
    }

    public void m(@NonNull DataSetObserver dataSetObserver) {
        this.f15100a.registerObserver(dataSetObserver);
    }

    public void n(@Nullable Parcelable parcelable, @Nullable ClassLoader classLoader) {
    }

    @Nullable
    public Parcelable o() {
        return null;
    }

    @Deprecated
    public void p(@NonNull View view, int i10, @NonNull Object obj) {
    }

    public void q(@NonNull ViewGroup viewGroup, int i10, @NonNull Object obj) {
        p(viewGroup, i10, obj);
    }

    /* access modifiers changed from: package-private */
    public void r(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.f15101b = dataSetObserver;
        }
    }

    @Deprecated
    public void s(@NonNull View view) {
    }

    public void t(@NonNull ViewGroup viewGroup) {
        s(viewGroup);
    }

    public void u(@NonNull DataSetObserver dataSetObserver) {
        this.f15100a.unregisterObserver(dataSetObserver);
    }
}
