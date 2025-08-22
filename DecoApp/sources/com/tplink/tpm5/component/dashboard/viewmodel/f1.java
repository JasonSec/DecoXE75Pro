package com.tplink.tpm5.component.dashboard.viewmodel;

import com.tplink.apps.network.manager.model.GenericNetwork;
import java.util.Comparator;

public final /* synthetic */ class f1 implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((GenericNetwork) obj).L().compareToIgnoreCase(((GenericNetwork) obj2).L());
    }
}
