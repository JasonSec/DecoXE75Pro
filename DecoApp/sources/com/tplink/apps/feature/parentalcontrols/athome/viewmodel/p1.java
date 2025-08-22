package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightDpiUsedAppCategory;
import java.util.Comparator;

public final /* synthetic */ class p1 implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileInsightsViewModel f37407a;

    public /* synthetic */ p1(AtHomeProfileInsightsViewModel atHomeProfileInsightsViewModel) {
        this.f37407a = atHomeProfileInsightsViewModel;
    }

    public final int compare(Object obj, Object obj2) {
        return this.f37407a.i5((ProfileInsightDpiUsedAppCategory) obj, (ProfileInsightDpiUsedAppCategory) obj2);
    }
}
