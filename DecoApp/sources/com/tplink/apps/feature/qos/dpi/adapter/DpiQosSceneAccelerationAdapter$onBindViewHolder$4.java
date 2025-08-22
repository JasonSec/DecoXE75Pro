package com.tplink.apps.feature.qos.dpi.adapter;

import com.tplink.apps.feature.qos.dpi.adapter.DpiQosSceneAccelerationAdapter;
import com.tplink.apps.feature.qos.dpi.bean.SceneModeAdapterInfo;
import com.tplink.design.util.accessibility.g;
import gm.a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "a", "()Ljava/lang/String;"}, k = 3, mv = {1, 7, 1})
final class DpiQosSceneAccelerationAdapter$onBindViewHolder$4 extends Lambda implements a<String> {
    final /* synthetic */ SceneModeAdapterInfo $scene;
    final /* synthetic */ DpiQosSceneAccelerationAdapter.b $sceneHolder;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DpiQosSceneAccelerationAdapter$onBindViewHolder$4(SceneModeAdapterInfo sceneModeAdapterInfo, DpiQosSceneAccelerationAdapter.b bVar) {
        super(0);
        this.$scene = sceneModeAdapterInfo;
        this.$sceneHolder = bVar;
    }

    @Nullable
    /* renamed from: a */
    public final String invoke() {
        return g.u(new String[]{this.$scene.getSceneName(), this.$sceneHolder.S().f48460f.getText().toString()}, (Boolean) null, 2, (Object) null);
    }
}
