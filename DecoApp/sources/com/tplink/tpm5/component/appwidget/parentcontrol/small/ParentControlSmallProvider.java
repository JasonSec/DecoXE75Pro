package com.tplink.tpm5.component.appwidget.parentcontrol.small;

import android.content.Context;
import com.tplink.tpm5.component.appwidget.g;
import com.tplink.tpm5.component.appwidget.parentcontrol.normal.ParentControlProvider;

public class ParentControlSmallProvider extends ParentControlProvider {
    /* access modifiers changed from: protected */
    public void a(Context context, boolean z10) {
        g.b().e(context, (Integer) null, Boolean.valueOf(z10), 4);
    }

    /* access modifiers changed from: protected */
    public int b() {
        return 1004;
    }

    /* access modifiers changed from: protected */
    public Class<?> c() {
        return ParentControlSmallProvider.class;
    }
}
