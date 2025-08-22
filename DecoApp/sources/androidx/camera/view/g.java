package androidx.camera.view;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.d0;

@RequiresApi(21)
final class g<T> extends d0<T> {

    /* renamed from: n  reason: collision with root package name */
    private LiveData<T> f5257n;

    g() {
    }

    public T f() {
        LiveData<T> liveData = this.f5257n;
        if (liveData == null) {
            return null;
        }
        return liveData.f();
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull LiveData<T> liveData) {
        LiveData<T> liveData2 = this.f5257n;
        if (liveData2 != null) {
            super.s(liveData2);
        }
        this.f5257n = liveData;
        super.r(liveData, new f(this));
    }
}
