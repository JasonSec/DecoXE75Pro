package com.tplink.apps.feature.trafficusage.view;

import android.net.Uri;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.jetbrains.annotations.Nullable;

@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class TrafficUsageClientInfoFragment$doSubscribeViewModel$3 extends FunctionReferenceImpl implements l<Uri, d1> {
    TrafficUsageClientInfoFragment$doSubscribeViewModel$3(Object obj) {
        super(1, obj, TrafficUsageClientInfoFragment.class, "showShareDialog", "showShareDialog(Landroid/net/Uri;)V", 0);
    }

    public final void i(@Nullable Uri uri) {
        ((TrafficUsageClientInfoFragment) this.receiver).G3(uri);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Uri) obj);
        return d1.f92397a;
    }
}
