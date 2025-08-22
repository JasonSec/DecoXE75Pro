package com.tplink.apps.data.parentalcontrols.athome.repository;

import androidx.lifecycle.LiveData;
import com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H&J\u0014\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0006H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0006H&J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\bH&J\b\u0010\u000e\u001a\u00020\rH&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/repository/a;", "", "Landroidx/lifecycle/LiveData;", "", "Lcom/tplink/apps/data/parentalcontrols/athome/model/a;", "k", "Lio/reactivex/z;", "f", "Lcom/tplink/apps/data/parentalcontrols/athome/model/FamilyTime;", "l", "familyTime", "Lio/reactivex/a;", "n", "", "m", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    z<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> f();

    @NotNull
    LiveData<List<com.tplink.apps.data.parentalcontrols.athome.model.a>> k();

    @NotNull
    z<FamilyTime> l();

    boolean m();

    @NotNull
    io.reactivex.a n(@NotNull FamilyTime familyTime);
}
