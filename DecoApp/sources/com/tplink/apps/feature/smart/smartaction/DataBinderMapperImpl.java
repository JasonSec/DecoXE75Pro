package com.tplink.apps.feature.smart.smartaction;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.e;
import androidx.databinding.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DataBinderMapperImpl extends e {

    /* renamed from: a  reason: collision with root package name */
    private static final SparseIntArray f42231a = new SparseIntArray(0);

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final SparseArray<String> f42232a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f42232a = sparseArray;
            sparseArray.put(0, "_all");
        }

        private a() {
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final HashMap<String, Integer> f42233a = new HashMap<>(0);

        private b() {
        }
    }

    public List<e> a() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.architecture.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.design.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.smart.iot.client.DataBinderMapperImpl());
        return arrayList;
    }

    public String b(int i10) {
        return a.f42232a.get(i10);
    }

    public ViewDataBinding c(f fVar, View view, int i10) {
        if (f42231a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public ViewDataBinding d(f fVar, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f42231a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public int e(String str) {
        Integer num;
        if (str == null || (num = b.f42233a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
