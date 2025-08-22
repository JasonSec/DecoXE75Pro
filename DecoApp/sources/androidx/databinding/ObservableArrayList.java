package androidx.databinding;

import androidx.databinding.m;
import java.util.ArrayList;
import java.util.Collection;

public class ObservableArrayList<T> extends ArrayList<T> implements m<T> {
    private transient i mListeners = new i();

    private void notifyAdd(int i10, int i11) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.v(this, i10, i11);
        }
    }

    private void notifyRemove(int i10, int i11) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.x(this, i10, i11);
        }
    }

    public void add(int i10, T t10) {
        super.add(i10, t10);
        notifyAdd(i10, 1);
    }

    public boolean add(T t10) {
        super.add(t10);
        notifyAdd(size() - 1, 1);
        return true;
    }

    public boolean addAll(int i10, Collection<? extends T> collection) {
        boolean addAll = super.addAll(i10, collection);
        if (addAll) {
            notifyAdd(i10, collection.size());
        }
        return addAll;
    }

    public boolean addAll(Collection<? extends T> collection) {
        int size = size();
        boolean addAll = super.addAll(collection);
        if (addAll) {
            notifyAdd(size, size() - size);
        }
        return addAll;
    }

    public void addOnListChangedCallback(m.a aVar) {
        if (this.mListeners == null) {
            this.mListeners = new i();
        }
        this.mListeners.a(aVar);
    }

    public void clear() {
        int size = size();
        super.clear();
        if (size != 0) {
            notifyRemove(0, size);
        }
    }

    public T remove(int i10) {
        T remove = super.remove(i10);
        notifyRemove(i10, 1);
        return remove;
    }

    public boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        remove(indexOf);
        return true;
    }

    public void removeOnListChangedCallback(m.a aVar) {
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.o(aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void removeRange(int i10, int i11) {
        super.removeRange(i10, i11);
        notifyRemove(i10, i11 - i10);
    }

    public T set(int i10, T t10) {
        T t11 = super.set(i10, t10);
        i iVar = this.mListeners;
        if (iVar != null) {
            iVar.u(this, i10, 1);
        }
        return t11;
    }
}
