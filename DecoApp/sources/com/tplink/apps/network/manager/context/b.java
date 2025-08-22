package com.tplink.apps.network.manager.context;

import com.tplink.cloud.context.TCAccountBean;
import kotlin.Metadata;
import mb.c;
import mb.d;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¨\u0006\u000e"}, d2 = {"Lcom/tplink/apps/network/manager/context/b;", "Lmb/d;", "", "s", "r", "o", "p", "q", "Lcom/tplink/cloud/context/TCAccountBean;", "account", "Lmb/c;", "cloudEnvironment", "<init>", "(Lcom/tplink/cloud/context/TCAccountBean;Lmb/c;)V", "manager_release"}, k = 1, mv = {1, 7, 1})
public final class b extends d {
    public b(@Nullable TCAccountBean tCAccountBean, @Nullable c cVar) {
        super(tCAccountBean, cVar);
    }

    @Nullable
    public final String o() {
        if (!(d() instanceof TLAccountBean)) {
            return null;
        }
        TCAccountBean d10 = d();
        TLAccountBean tLAccountBean = d10 instanceof TLAccountBean ? (TLAccountBean) d10 : null;
        if (tLAccountBean != null) {
            return tLAccountBean.getDeviceId();
        }
        return null;
    }

    @Nullable
    public final String p() {
        if (!(d() instanceof TLAccountBean)) {
            return null;
        }
        TCAccountBean d10 = d();
        TLAccountBean tLAccountBean = d10 instanceof TLAccountBean ? (TLAccountBean) d10 : null;
        if (tLAccountBean != null) {
            return tLAccountBean.getDeviceMac();
        }
        return null;
    }

    @Nullable
    public final String q() {
        if (!(d() instanceof TLAccountBean)) {
            return null;
        }
        TCAccountBean d10 = d();
        TLAccountBean tLAccountBean = d10 instanceof TLAccountBean ? (TLAccountBean) d10 : null;
        if (tLAccountBean != null) {
            return tLAccountBean.getDeviceModel();
        }
        return null;
    }

    @Nullable
    public final String r() {
        if (!(d() instanceof TLAccountBean)) {
            return null;
        }
        TCAccountBean d10 = d();
        TLAccountBean tLAccountBean = d10 instanceof TLAccountBean ? (TLAccountBean) d10 : null;
        if (tLAccountBean != null) {
            return tLAccountBean.getLocalAccountPassword();
        }
        return null;
    }

    @Nullable
    public final String s() {
        if (!(d() instanceof TLAccountBean)) {
            return null;
        }
        TCAccountBean d10 = d();
        TLAccountBean tLAccountBean = d10 instanceof TLAccountBean ? (TLAccountBean) d10 : null;
        if (tLAccountBean != null) {
            return tLAccountBean.getLocalAccountUserName();
        }
        return null;
    }
}
