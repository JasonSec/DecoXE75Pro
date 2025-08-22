package com.github.mikephil.charting.utils;

import com.github.mikephil.charting.data.Entry;
import java.util.Comparator;

public class b implements Comparator<Entry> {
    /* renamed from: a */
    public int compare(Entry entry, Entry entry2) {
        int i10 = ((entry.o() - entry2.o()) > 0.0f ? 1 : ((entry.o() - entry2.o()) == 0.0f ? 0 : -1));
        if (i10 == 0) {
            return 0;
        }
        return i10 > 0 ? 1 : -1;
    }
}
