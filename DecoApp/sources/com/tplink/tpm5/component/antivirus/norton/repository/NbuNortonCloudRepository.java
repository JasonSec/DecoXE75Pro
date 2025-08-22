package com.tplink.tpm5.component.antivirus.norton.repository;

import com.tplink.libtpnetwork.cloud.basic.repository.AbstractStoreCloudRepository;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0003\u001a\u00020\u0002J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u000b"}, d2 = {"Lcom/tplink/tpm5/component/antivirus/norton/repository/NbuNortonCloudRepository;", "Lcom/tplink/libtpnetwork/cloud/basic/repository/AbstractStoreCloudRepository;", "Lkotlin/d1;", "t2", "Lio/reactivex/z;", "", "s2", "Lmb/d;", "accountContext", "<init>", "(Lmb/d;)V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public final class NbuNortonCloudRepository extends AbstractStoreCloudRepository {
    public NbuNortonCloudRepository(@Nullable d dVar) {
        super(dVar);
    }

    @NotNull
    public final z<Boolean> s2() {
        z<Boolean> w10 = this.f55999a.w();
        f0.o(w10, "mAppDataStoreDAO.firstAccessNorton360");
        return w10;
    }

    public final void t2() {
        this.f55999a.j1();
    }
}
