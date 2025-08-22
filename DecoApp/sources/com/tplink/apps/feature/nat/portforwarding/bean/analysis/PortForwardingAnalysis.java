package com.tplink.apps.feature.nat.portforwarding.bean.analysis;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/bean/analysis/PortForwardingAnalysis;", "", "()V", "CATEGORY_VIRTUAL_SERVER", "", "Action", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PortForwardingAnalysis {
    @NotNull
    public static final String CATEGORY_VIRTUAL_SERVER = "VirtualServer";
    @NotNull
    public static final PortForwardingAnalysis INSTANCE = new PortForwardingAnalysis();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/feature/nat/portforwarding/bean/analysis/PortForwardingAnalysis$Action;", "", "()V", "ACTION_ADD_VIRTUAL_SERVER", "", "ACTION_DELETE_VIRTUAL_SERVER", "ACTION_MODIFY_VIRTUAL_SERVER", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Action {
        @NotNull
        public static final String ACTION_ADD_VIRTUAL_SERVER = "AddVirtualServer";
        @NotNull
        public static final String ACTION_DELETE_VIRTUAL_SERVER = "DeleteVirtualServer";
        @NotNull
        public static final String ACTION_MODIFY_VIRTUAL_SERVER = "ModifyVirtualServer";
        @NotNull
        public static final Action INSTANCE = new Action();

        private Action() {
        }
    }

    private PortForwardingAnalysis() {
    }
}
