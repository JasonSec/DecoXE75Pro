package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import g8.x1;
import java.text.SimpleDateFormat;
import java.util.Date;
import uk.c;

public final /* synthetic */ class s2 implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleDateFormat f36915a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ x1 f36916b;

    public /* synthetic */ s2(SimpleDateFormat simpleDateFormat, x1 x1Var) {
        this.f36915a = simpleDateFormat;
        this.f36916b = x1Var;
    }

    public final void a(int i10, int i11, int i12, Date date) {
        this.f36916b.f47725c.setContentDescription(this.f36915a.format(date));
    }
}
