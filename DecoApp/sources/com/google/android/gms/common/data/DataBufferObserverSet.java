package com.google.android.gms.common.data;

import androidx.annotation.NonNull;
import com.google.android.gms.common.data.DataBufferObserver;
import java.util.HashSet;
import java.util.Iterator;

public final class DataBufferObserverSet implements DataBufferObserver, DataBufferObserver.Observable {
    private HashSet zaa = new HashSet();

    public void addObserver(@NonNull DataBufferObserver dataBufferObserver) {
        this.zaa.add(dataBufferObserver);
    }

    public void clear() {
        this.zaa.clear();
    }

    public boolean hasObservers() {
        return !this.zaa.isEmpty();
    }

    public void onDataChanged() {
        Iterator it2 = this.zaa.iterator();
        while (it2.hasNext()) {
            ((DataBufferObserver) it2.next()).onDataChanged();
        }
    }

    public void onDataRangeChanged(int i10, int i11) {
        Iterator it2 = this.zaa.iterator();
        while (it2.hasNext()) {
            ((DataBufferObserver) it2.next()).onDataRangeChanged(i10, i11);
        }
    }

    public void onDataRangeInserted(int i10, int i11) {
        Iterator it2 = this.zaa.iterator();
        while (it2.hasNext()) {
            ((DataBufferObserver) it2.next()).onDataRangeInserted(i10, i11);
        }
    }

    public void onDataRangeMoved(int i10, int i11, int i12) {
        Iterator it2 = this.zaa.iterator();
        while (it2.hasNext()) {
            ((DataBufferObserver) it2.next()).onDataRangeMoved(i10, i11, i12);
        }
    }

    public void onDataRangeRemoved(int i10, int i11) {
        Iterator it2 = this.zaa.iterator();
        while (it2.hasNext()) {
            ((DataBufferObserver) it2.next()).onDataRangeRemoved(i10, i11);
        }
    }

    public void removeObserver(@NonNull DataBufferObserver dataBufferObserver) {
        this.zaa.remove(dataBufferObserver);
    }
}
