package com.tplink.apps.feature.qos.dpi.view;

import gm.p;
import java.util.Comparator;

public final /* synthetic */ class f1 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f38604a;

    public /* synthetic */ f1(p pVar) {
        this.f38604a = pVar;
    }

    public final int compare(Object obj, Object obj2) {
        return DpiQosOverviewFragment.u2(this.f38604a, obj, obj2);
    }
}
