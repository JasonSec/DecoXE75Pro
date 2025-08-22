package com.tplink.apps.network.cloud.nbu.repo.matter;

import com.tplink.nbu.bean.matter.MatterICACResult;
import com.tplink.nbu.bean.matter.MatterNodeIdResult;
import com.tplink.nbu.bean.matter.MatterResult;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&J\u001c\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/matter/a;", "", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/matter/MatterResult;", "Lcom/tplink/nbu/bean/matter/MatterNodeIdResult;", "k", "", "publicKey", "Lcom/tplink/nbu/bean/matter/MatterICACResult;", "E", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    z<MatterResult<MatterICACResult>> E(@NotNull String str);

    @NotNull
    z<MatterResult<MatterNodeIdResult>> k();
}
