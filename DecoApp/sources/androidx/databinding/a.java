package androidx.databinding;

import androidx.annotation.NonNull;
import androidx.databinding.k;

public class a implements k {
    private transient q mCallbacks;

    public void addOnPropertyChangedCallback(@NonNull k.a aVar) {
        synchronized (this) {
            if (this.mCallbacks == null) {
                this.mCallbacks = new q();
            }
        }
        this.mCallbacks.a(aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            q qVar = this.mCallbacks;
            if (qVar != null) {
                qVar.i(this, 0, null);
            }
        }
    }

    public void notifyPropertyChanged(int i10) {
        synchronized (this) {
            q qVar = this.mCallbacks;
            if (qVar != null) {
                qVar.i(this, i10, null);
            }
        }
    }

    public void removeOnPropertyChangedCallback(@NonNull k.a aVar) {
        synchronized (this) {
            q qVar = this.mCallbacks;
            if (qVar != null) {
                qVar.o(aVar);
            }
        }
    }
}
