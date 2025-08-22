package com.tplink.apps.feature.qos.dpi.view;

import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import com.tplink.apps.feature.qos.dpi.c;
import com.tplink.design.util.accessibility.g;
import gm.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosOverviewFragment$initOverviewInfo$1 extends Lambda implements a<String> {
    final /* synthetic */ int $appCount;
    final /* synthetic */ List<SceneAppMetadata> $appList;
    final /* synthetic */ DpiQosOverviewFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosOverviewFragment$initOverviewInfo$1(DpiQosOverviewFragment dpiQosOverviewFragment, int i10, List<SceneAppMetadata> list) {
        super(0);
        this.this$0 = dpiQosOverviewFragment;
        this.$appCount = i10;
        this.$appList = list;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        String[] strArr = new String[2];
        String string = this.this$0.getString(c.g.mp_qos_dpi_accelerating_app, Integer.valueOf(this.$appCount));
        f0.o(string, "getString(R.string.mp_qo…celerating_app, appCount)");
        strArr[0] = string;
        String appName = this.$appList.get(0).getAppName();
        if (appName == null) {
            appName = "";
        }
        strArr[1] = appName;
        return g.u(strArr, (Boolean) null, 2, (Object) null);
    }
}
