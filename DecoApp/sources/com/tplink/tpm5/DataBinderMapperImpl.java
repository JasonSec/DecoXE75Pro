package com.tplink.tpm5;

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
    private static final SparseIntArray f21586a = new SparseIntArray(0);

    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static final SparseArray<String> f21587a;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(1);
            f21587a = sparseArray;
            sparseArray.put(0, "_all");
        }

        private a() {
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        static final HashMap<String, Integer> f21588a = new HashMap<>(0);

        private b() {
        }
    }

    public List<e> a() {
        ArrayList arrayList = new ArrayList(26);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.architecture.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.design.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.account.accessibility.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.advanced.ecomode.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.advanced.more.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.internet.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.ip.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.iptv.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.nat.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.parentalcontrols.athome.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.parentalcontrols.onthego.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.parentalcontrols.scaffold.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.qos.dpi.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.report.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.security.homeshield.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.security.norton.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.smart.management.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.smart.onboarding.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.smart.smartaction.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.subscription.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.telephony.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.trafficusage.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.tss.DataBinderMapperImpl());
        arrayList.add(new com.tplink.apps.feature.voip.DataBinderMapperImpl());
        arrayList.add(new com.tplink.lib.networktoolsbox.DataBinderMapperImpl());
        return arrayList;
    }

    public String b(int i10) {
        return a.f21587a.get(i10);
    }

    public ViewDataBinding c(f fVar, View view, int i10) {
        if (f21586a.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public ViewDataBinding d(f fVar, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || f21586a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    public int e(String str) {
        Integer num;
        if (str == null || (num = b.f21588a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
