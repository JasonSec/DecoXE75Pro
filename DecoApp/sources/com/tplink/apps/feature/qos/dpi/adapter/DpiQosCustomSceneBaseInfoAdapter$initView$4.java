package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import k8.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosCustomSceneBaseInfoAdapter$initView$4 extends Lambda implements a<String> {
    final /* synthetic */ z $viewBinding;
    final /* synthetic */ DpiQosCustomSceneBaseInfoAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosCustomSceneBaseInfoAdapter$initView$4(z zVar, DpiQosCustomSceneBaseInfoAdapter dpiQosCustomSceneBaseInfoAdapter) {
        super(0);
        this.$viewBinding = zVar;
        this.this$0 = dpiQosCustomSceneBaseInfoAdapter;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.$viewBinding.f48622b.getContext().getString(c.g.qos_scene_icon);
        f0.o(string, "viewBinding.itemSceneIco…(R.string.qos_scene_icon)");
        return g.u(new String[]{string, this.this$0.f38295d}, (Boolean) null, 2, (Object) null);
    }
}
