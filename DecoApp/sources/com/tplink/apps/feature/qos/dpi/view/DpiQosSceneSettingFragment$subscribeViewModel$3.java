package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneSettingFragment$subscribeViewModel$3 extends Lambda implements a<String> {
    final /* synthetic */ DpiQosSceneSettingFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneSettingFragment$subscribeViewModel$3(DpiQosSceneSettingFragment dpiQosSceneSettingFragment) {
        super(0);
        this.this$0 = dpiQosSceneSettingFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String string = this.this$0.getString(c.g.qos_scene_create);
        f0.o(string, "getString(R.string.qos_scene_create)");
        String string2 = this.this$0.getString(c.g.qos_scene_create_content);
        f0.o(string2, "getString(R.string.qos_scene_create_content)");
        return g.u(new String[]{string, string2}, (Boolean) null, 2, (Object) null);
    }
}
