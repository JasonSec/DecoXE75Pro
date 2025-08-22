package com.tplink.tpm5.component.more.vpn.repository;

import com.tplink.tpm5.component.more.vpn.repository.bo.VPNServerBean;
import java.util.Comparator;

public final /* synthetic */ class n implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return MeshVPNServerRepository.z((VPNServerBean) obj, (VPNServerBean) obj2);
    }
}
