package com.tplink.tpm5.component.more.firmware.repository;

import com.tplink.tpm5.component.more.firmware.repository.bo.LatestFirmwareV3Result;
import io.reactivex.z;
import ol.o;

public final /* synthetic */ class b implements o {
    public final Object apply(Object obj) {
        return z.just(((LatestFirmwareV3Result) obj).getFwList());
    }
}
