package com.tplink.tpm5.component.more.smartantenna.repository;

import com.tplink.tpm5.component.more.smartantenna.repository.bo.CoverageTypeBean;
import ol.o;

public final /* synthetic */ class d implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshSmartAntennaRepository f64920a;

    public /* synthetic */ d(MeshSmartAntennaRepository meshSmartAntennaRepository) {
        this.f64920a = meshSmartAntennaRepository;
    }

    public final Object apply(Object obj) {
        return MeshSmartAntennaRepository.l(this.f64920a, (CoverageTypeBean) obj);
    }
}
