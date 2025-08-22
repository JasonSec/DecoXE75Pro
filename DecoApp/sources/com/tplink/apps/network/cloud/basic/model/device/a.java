package com.tplink.apps.network.cloud.basic.model.device;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0016J\u0016\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016J\u0016\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/model/device/a;", "", "", "isFeatureInfoEmpty", "isGatewaySupport", "", "getVersion", "", "getGroupId", "getGroupName", "getGroupKey", "getDeviceNickname", "getMasterDeviceId", "isMasterDevice", "", "Lcom/tplink/apps/network/cloud/basic/model/device/TCGenericDevice;", "getSlaveDeviceList", "", "Lcom/tplink/apps/network/cloud/basic/model/device/NegotiationComponent;", "getOwnerComponents", "getUserComponents", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface a {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.tplink.apps.network.cloud.basic.model.device.a$a  reason: collision with other inner class name */
    public static final class C0370a {
        @Nullable
        @Deprecated
        public static String a(@NotNull a aVar) {
            return a.super.getDeviceNickname();
        }

        @Nullable
        @Deprecated
        public static String b(@NotNull a aVar) {
            return a.super.getGroupId();
        }

        @Nullable
        @Deprecated
        public static String c(@NotNull a aVar) {
            return a.super.getGroupKey();
        }

        @Nullable
        @Deprecated
        public static String d(@NotNull a aVar) {
            return a.super.getGroupName();
        }

        @Nullable
        @Deprecated
        public static String e(@NotNull a aVar) {
            return a.super.getMasterDeviceId();
        }

        @Nullable
        @Deprecated
        public static Map<String, NegotiationComponent> f(@NotNull a aVar) {
            return a.super.getOwnerComponents();
        }

        @Nullable
        @Deprecated
        public static List<TCGenericDevice> g(@NotNull a aVar) {
            return a.super.getSlaveDeviceList();
        }

        @Nullable
        @Deprecated
        public static Map<String, NegotiationComponent> h(@NotNull a aVar) {
            return a.super.getUserComponents();
        }

        @Deprecated
        public static int i(@NotNull a aVar) {
            return a.super.getVersion();
        }

        @Deprecated
        public static boolean j(@NotNull a aVar) {
            return a.super.isFeatureInfoEmpty();
        }

        @Deprecated
        public static boolean k(@NotNull a aVar) {
            return a.super.isGatewaySupport();
        }

        @Deprecated
        public static boolean l(@NotNull a aVar) {
            return a.super.isMasterDevice();
        }
    }

    @Nullable
    String getDeviceNickname() {
        return null;
    }

    @Nullable
    String getGroupId() {
        return null;
    }

    @Nullable
    String getGroupKey() {
        return null;
    }

    @Nullable
    String getGroupName() {
        return null;
    }

    @Nullable
    String getMasterDeviceId() {
        return null;
    }

    @Nullable
    Map<String, NegotiationComponent> getOwnerComponents() {
        return null;
    }

    @Nullable
    List<TCGenericDevice> getSlaveDeviceList() {
        return null;
    }

    @Nullable
    Map<String, NegotiationComponent> getUserComponents() {
        return null;
    }

    int getVersion() {
        return 0;
    }

    boolean isFeatureInfoEmpty() {
        return true;
    }

    boolean isGatewaySupport() {
        return true;
    }

    boolean isMasterDevice() {
        return true;
    }
}
