package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashSet;

abstract class l<S> extends Fragment {
    protected final LinkedHashSet<k<S>> onSelectionChangedListeners = new LinkedHashSet<>();

    l() {
    }

    /* access modifiers changed from: package-private */
    public boolean addOnSelectionChangedListener(k<S> kVar) {
        return this.onSelectionChangedListeners.add(kVar);
    }

    /* access modifiers changed from: package-private */
    public void clearOnSelectionChangedListeners() {
        this.onSelectionChangedListeners.clear();
    }

    /* access modifiers changed from: package-private */
    public abstract DateSelector<S> getDateSelector();

    /* access modifiers changed from: package-private */
    public boolean removeOnSelectionChangedListener(k<S> kVar) {
        return this.onSelectionChangedListeners.remove(kVar);
    }
}
