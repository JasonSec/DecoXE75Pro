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
final class DpiQosSceneInfoFragment$subscribeViewModel$2 extends Lambda implements a<String> {
    final /* synthetic */ DpiQosSceneInfoFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneInfoFragment$subscribeViewModel$2(DpiQosSceneInfoFragment dpiQosSceneInfoFragment) {
        super(0);
        this.this$0 = dpiQosSceneInfoFragment;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        List<SceneAppMetadata> S = this.this$0.H1().S();
        StringBuilder sb2 = new StringBuilder();
        int size = S.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(S.get(i10).getAppName());
            if (i10 < S.size() - 1) {
                sb2.append(", ");
            }
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "stringBuilder.toString()");
        String string = this.this$0.getString(c.g.mp_qos_dpi_image);
        f0.o(string, "getString(R.string.mp_qos_dpi_image)");
        return g.u(new String[]{sb3, string}, (Boolean) null, 2, (Object) null);
    }
}
