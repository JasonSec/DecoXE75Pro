package com.tplink.tpm5.component.core.lifecycle;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import gm.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/d1;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AppFailMsgDefaultUiTool$showErrorSnackBarGoToActivity$1$1 extends Lambda implements a<d1> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ Activity $currentActivity;
    final /* synthetic */ Intent $intent;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AppFailMsgDefaultUiTool$showErrorSnackBarGoToActivity$1$1(Intent intent, Bundle bundle, Activity activity) {
        super(0);
        this.$intent = intent;
        this.$bundle = bundle;
        this.$currentActivity = activity;
    }

    public final void invoke() {
        this.$intent.putExtras(this.$bundle);
        this.$currentActivity.startActivity(this.$intent);
    }
}
