package chip.devicecontroller;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.core.app.NotificationCompat;
import chip.clusterinfo.ClusterCommandCallback;
import chip.clusterinfo.ClusterInfo;
import chip.clusterinfo.CommandParameterInfo;
import chip.clusterinfo.CommandResponseInfo;
import chip.clusterinfo.DelegatedClusterCallback;
import chip.clusterinfo.InteractionInfo;
import chip.devicecontroller.ChipClusters;
import chip.devicecontroller.ChipStructs;
import chip.platform.ConfigurationManager;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.network.kasa.base.devices.light.SmartBulb;
import com.tplink.lib.networktoolsbox.common.utils.h;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;
import ob.a;

public class ClusterInfoMapping {

    public static class DelegatedAccessControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.AccessControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccessControlClusterAclAttributeCallback implements ChipClusters.AccessControlCluster.AclAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.AccessControlClusterAccessControlEntry> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.AccessControlClusterAccessControlEntry>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccessControlClusterAttributeListAttributeCallback implements ChipClusters.AccessControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccessControlClusterExtensionAttributeCallback implements ChipClusters.AccessControlCluster.ExtensionAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.AccessControlClusterExtensionEntry> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.AccessControlClusterExtensionEntry>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccessControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.AccessControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccountLoginClusterAcceptedCommandListAttributeCallback implements ChipClusters.AccountLoginCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccountLoginClusterAttributeListAttributeCallback implements ChipClusters.AccountLoginCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAccountLoginClusterGeneratedCommandListAttributeCallback implements ChipClusters.AccountLoginCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedActionsClusterAcceptedCommandListAttributeCallback implements ChipClusters.ActionsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedActionsClusterActionListAttributeCallback implements ChipClusters.ActionsCluster.ActionListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ActionsClusterActionStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ActionsClusterActionStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedActionsClusterAttributeListAttributeCallback implements ChipClusters.ActionsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedActionsClusterEndpointListsAttributeCallback implements ChipClusters.ActionsCluster.EndpointListsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ActionsClusterEndpointListStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ActionsClusterEndpointListStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedActionsClusterGeneratedCommandListAttributeCallback implements ChipClusters.ActionsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAddGroupResponseCallback implements ChipClusters.GroupsCluster.AddGroupResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("groupId", "Integer"), num2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAddSceneResponseCallback implements ChipClusters.ScenesCluster.AddSceneResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("SceneId", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAdministratorCommissioningClusterAcceptedCommandListAttributeCallback implements ChipClusters.AdministratorCommissioningCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAdministratorCommissioningClusterAttributeListAttributeCallback implements ChipClusters.AdministratorCommissioningCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAdministratorCommissioningClusterGeneratedCommandListAttributeCallback implements ChipClusters.AdministratorCommissioningCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationBasicClusterAcceptedCommandListAttributeCallback implements ChipClusters.ApplicationBasicCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationBasicClusterAllowedVendorListAttributeCallback implements ChipClusters.ApplicationBasicCluster.AllowedVendorListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationBasicClusterAttributeListAttributeCallback implements ChipClusters.ApplicationBasicCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationBasicClusterGeneratedCommandListAttributeCallback implements ChipClusters.ApplicationBasicCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationLauncherClusterAcceptedCommandListAttributeCallback implements ChipClusters.ApplicationLauncherCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationLauncherClusterAttributeListAttributeCallback implements ChipClusters.ApplicationLauncherCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationLauncherClusterCatalogListAttributeCallback implements ChipClusters.ApplicationLauncherCluster.CatalogListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplicationLauncherClusterGeneratedCommandListAttributeCallback implements ChipClusters.ApplicationLauncherCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedApplyUpdateResponseCallback implements ChipClusters.OtaSoftwareUpdateProviderCluster.ApplyUpdateResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Long l10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(h.f54092e, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("delayedActionTime", "Long"), l10);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedArmFailSafeResponseCallback implements ChipClusters.GeneralCommissioningCluster.ArmFailSafeResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("errorCode", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("debugText", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAttestationResponseCallback implements ChipClusters.OperationalCredentialsCluster.AttestationResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(byte[] bArr, byte[] bArr2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("AttestationElements", "byte[]"), bArr);
            linkedHashMap.put(new CommandResponseInfo("Signature", "byte[]"), bArr2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAudioOutputClusterAcceptedCommandListAttributeCallback implements ChipClusters.AudioOutputCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAudioOutputClusterAttributeListAttributeCallback implements ChipClusters.AudioOutputCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAudioOutputClusterGeneratedCommandListAttributeCallback implements ChipClusters.AudioOutputCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedAudioOutputClusterOutputListAttributeCallback implements ChipClusters.AudioOutputCluster.OutputListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.AudioOutputClusterOutputInfo> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.AudioOutputClusterOutputInfo>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBallastConfigurationClusterAcceptedCommandListAttributeCallback implements ChipClusters.BallastConfigurationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBallastConfigurationClusterAttributeListAttributeCallback implements ChipClusters.BallastConfigurationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBallastConfigurationClusterGeneratedCommandListAttributeCallback implements ChipClusters.BallastConfigurationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBarrierControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.BarrierControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBarrierControlClusterAttributeListAttributeCallback implements ChipClusters.BarrierControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBarrierControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.BarrierControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBasicInformationClusterAcceptedCommandListAttributeCallback implements ChipClusters.BasicInformationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBasicInformationClusterAttributeListAttributeCallback implements ChipClusters.BasicInformationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBasicInformationClusterGeneratedCommandListAttributeCallback implements ChipClusters.BasicInformationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBinaryInputBasicClusterAcceptedCommandListAttributeCallback implements ChipClusters.BinaryInputBasicCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBinaryInputBasicClusterAttributeListAttributeCallback implements ChipClusters.BinaryInputBasicCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBinaryInputBasicClusterGeneratedCommandListAttributeCallback implements ChipClusters.BinaryInputBasicCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBindingClusterAcceptedCommandListAttributeCallback implements ChipClusters.BindingCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBindingClusterAttributeListAttributeCallback implements ChipClusters.BindingCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBindingClusterBindingAttributeCallback implements ChipClusters.BindingCluster.BindingAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.BindingClusterTargetStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.BindingClusterTargetStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBindingClusterGeneratedCommandListAttributeCallback implements ChipClusters.BindingCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBooleanAttributeCallback implements ChipClusters.BooleanAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(boolean z10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", v.b.f6154f), Boolean.valueOf(z10));
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBooleanResponseCallback implements ChipClusters.UnitTestingCluster.BooleanResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Boolean bool) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "Boolean"), bool);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBooleanStateClusterAcceptedCommandListAttributeCallback implements ChipClusters.BooleanStateCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBooleanStateClusterAttributeListAttributeCallback implements ChipClusters.BooleanStateCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBooleanStateClusterGeneratedCommandListAttributeCallback implements ChipClusters.BooleanStateCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBridgedDeviceBasicClusterAcceptedCommandListAttributeCallback implements ChipClusters.BridgedDeviceBasicCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBridgedDeviceBasicClusterAttributeListAttributeCallback implements ChipClusters.BridgedDeviceBasicCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedBridgedDeviceBasicClusterGeneratedCommandListAttributeCallback implements ChipClusters.BridgedDeviceBasicCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedCSRResponseCallback implements ChipClusters.OperationalCredentialsCluster.CSRResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(byte[] bArr, byte[] bArr2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("NOCSRElements", "byte[]"), bArr);
            linkedHashMap.put(new CommandResponseInfo("AttestationSignature", "byte[]"), bArr2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedCertificateChainResponseCallback implements ChipClusters.OperationalCredentialsCluster.CertificateChainResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(byte[] bArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Certificate", "byte[]"), bArr);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedChangeChannelResponseCallback implements ChipClusters.ChannelCluster.ChangeChannelResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("data", "Optional<String>"), optional);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedChannelClusterAcceptedCommandListAttributeCallback implements ChipClusters.ChannelCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedChannelClusterAttributeListAttributeCallback implements ChipClusters.ChannelCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedChannelClusterChannelListAttributeCallback implements ChipClusters.ChannelCluster.ChannelListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ChannelClusterChannelInfo> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ChannelClusterChannelInfo>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedChannelClusterGeneratedCommandListAttributeCallback implements ChipClusters.ChannelCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedCharStringAttributeCallback implements ChipClusters.CharStringAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedColorControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.ColorControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedColorControlClusterAttributeListAttributeCallback implements ChipClusters.ColorControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedColorControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.ColorControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedCommissioningCompleteResponseCallback implements ChipClusters.GeneralCommissioningCluster.CommissioningCompleteResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("errorCode", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("debugText", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedConnectNetworkResponseCallback implements ChipClusters.NetworkCommissioningCluster.ConnectNetworkResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional, @Nullable Long l10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("NetworkingStatus", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("DebugText", "Optional<String>"), optional);
            linkedHashMap.put(new CommandResponseInfo("ErrorValue", "Long"), l10);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedContentLauncherClusterAcceptHeaderAttributeCallback implements ChipClusters.ContentLauncherCluster.AcceptHeaderAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<String> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<String>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedContentLauncherClusterAcceptedCommandListAttributeCallback implements ChipClusters.ContentLauncherCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedContentLauncherClusterAttributeListAttributeCallback implements ChipClusters.ContentLauncherCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedContentLauncherClusterGeneratedCommandListAttributeCallback implements ChipClusters.ContentLauncherCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDefaultClusterCallback implements ChipClusters.DefaultClusterCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess() {
            this.callback.onSuccess(new LinkedHashMap());
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterAcceptedCommandListAttributeCallback implements ChipClusters.DescriptorCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterAttributeListAttributeCallback implements ChipClusters.DescriptorCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterClientListAttributeCallback implements ChipClusters.DescriptorCluster.ClientListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterDeviceTypeListAttributeCallback implements ChipClusters.DescriptorCluster.DeviceTypeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.DescriptorClusterDeviceTypeStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.DescriptorClusterDeviceTypeStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterGeneratedCommandListAttributeCallback implements ChipClusters.DescriptorCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterPartsListAttributeCallback implements ChipClusters.DescriptorCluster.PartsListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDescriptorClusterServerListAttributeCallback implements ChipClusters.DescriptorCluster.ServerListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDiagnosticLogsClusterAcceptedCommandListAttributeCallback implements ChipClusters.DiagnosticLogsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDiagnosticLogsClusterAttributeListAttributeCallback implements ChipClusters.DiagnosticLogsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDiagnosticLogsClusterGeneratedCommandListAttributeCallback implements ChipClusters.DiagnosticLogsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDoorLockClusterAcceptedCommandListAttributeCallback implements ChipClusters.DoorLockCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDoorLockClusterAttributeListAttributeCallback implements ChipClusters.DoorLockCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDoorLockClusterGeneratedCommandListAttributeCallback implements ChipClusters.DoorLockCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedDoubleAttributeCallback implements ChipClusters.DoubleAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(double d10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "double"), Double.valueOf(d10));
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedElectricalMeasurementClusterAcceptedCommandListAttributeCallback implements ChipClusters.ElectricalMeasurementCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedElectricalMeasurementClusterAttributeListAttributeCallback implements ChipClusters.ElectricalMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedElectricalMeasurementClusterGeneratedCommandListAttributeCallback implements ChipClusters.ElectricalMeasurementCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedEthernetNetworkDiagnosticsClusterAcceptedCommandListAttributeCallback implements ChipClusters.EthernetNetworkDiagnosticsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedEthernetNetworkDiagnosticsClusterAttributeListAttributeCallback implements ChipClusters.EthernetNetworkDiagnosticsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedEthernetNetworkDiagnosticsClusterGeneratedCommandListAttributeCallback implements ChipClusters.EthernetNetworkDiagnosticsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFanControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.FanControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFanControlClusterAttributeListAttributeCallback implements ChipClusters.FanControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFanControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.FanControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFixedLabelClusterAcceptedCommandListAttributeCallback implements ChipClusters.FixedLabelCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFixedLabelClusterAttributeListAttributeCallback implements ChipClusters.FixedLabelCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFixedLabelClusterGeneratedCommandListAttributeCallback implements ChipClusters.FixedLabelCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFixedLabelClusterLabelListAttributeCallback implements ChipClusters.FixedLabelCluster.LabelListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.FixedLabelClusterLabelStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.FixedLabelClusterLabelStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFloatAttributeCallback implements ChipClusters.FloatAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(float f10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", v.b.f6151c), Float.valueOf(f10));
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFlowMeasurementClusterAcceptedCommandListAttributeCallback implements ChipClusters.FlowMeasurementCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFlowMeasurementClusterAttributeListAttributeCallback implements ChipClusters.FlowMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedFlowMeasurementClusterGeneratedCommandListAttributeCallback implements ChipClusters.FlowMeasurementCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralCommissioningClusterAcceptedCommandListAttributeCallback implements ChipClusters.GeneralCommissioningCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralCommissioningClusterAttributeListAttributeCallback implements ChipClusters.GeneralCommissioningCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralCommissioningClusterGeneratedCommandListAttributeCallback implements ChipClusters.GeneralCommissioningCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterAcceptedCommandListAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterActiveHardwareFaultsAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.ActiveHardwareFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterActiveNetworkFaultsAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.ActiveNetworkFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterActiveRadioFaultsAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.ActiveRadioFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterAttributeListAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterGeneratedCommandListAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGeneralDiagnosticsClusterNetworkInterfacesAttributeCallback implements ChipClusters.GeneralDiagnosticsCluster.NetworkInterfacesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.GeneralDiagnosticsClusterNetworkInterfaceType> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.GeneralDiagnosticsClusterNetworkInterfaceType>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetCredentialStatusResponseCallback implements ChipClusters.DoorLockCluster.GetCredentialStatusResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("credentialExists", "Boolean"), bool);
            linkedHashMap.put(new CommandResponseInfo("userIndex", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("creatorFabricIndex", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("lastModifiedFabricIndex", "Integer"), num3);
            linkedHashMap.put(new CommandResponseInfo("nextCredentialIndex", "Integer"), num4);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetGroupMembershipResponseCallback implements ChipClusters.GroupsCluster.GetGroupMembershipResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(@Nullable Integer num, ArrayList<Integer> arrayList) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("capacity", "Integer"), num);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetHolidayScheduleResponseCallback implements ChipClusters.DoorLockCluster.GetHolidayScheduleResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Optional<Long> optional, Optional<Long> optional2, Optional<Integer> optional3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("holidayIndex", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("localStartTime", "Optional<Long>"), optional);
            linkedHashMap.put(new CommandResponseInfo("localEndTime", "Optional<Long>"), optional2);
            linkedHashMap.put(new CommandResponseInfo("operatingMode", "Optional<Integer>"), optional3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetSceneMembershipResponseCallback implements ChipClusters.ScenesCluster.GetSceneMembershipResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, @Nullable Integer num2, Integer num3, Optional<ArrayList<Integer>> optional) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("Capacity", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetSetupPINResponseCallback implements ChipClusters.AccountLoginCluster.GetSetupPINResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("setupPIN", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetUserResponseCallback implements ChipClusters.DoorLockCluster.GetUserResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, @Nullable String str, @Nullable Long l10, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable ArrayList<ChipStructs.DoorLockClusterDlCredential> arrayList, @Nullable Integer num5, @Nullable Integer num6, @Nullable Integer num7) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("userIndex", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("userName", "String"), str);
            linkedHashMap.put(new CommandResponseInfo("userUniqueId", "Long"), l10);
            linkedHashMap.put(new CommandResponseInfo("userStatus", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("userType", "Integer"), num3);
            linkedHashMap.put(new CommandResponseInfo("credentialRule", "Integer"), num4);
            linkedHashMap.put(new CommandResponseInfo("creatorFabricIndex", "Integer"), num5);
            linkedHashMap.put(new CommandResponseInfo("lastModifiedFabricIndex", "Integer"), num6);
            linkedHashMap.put(new CommandResponseInfo("nextUserIndex", "Integer"), num7);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetWeekDayScheduleResponseCallback implements ChipClusters.DoorLockCluster.GetWeekDayScheduleResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3, Optional<Integer> optional, Optional<Integer> optional2, Optional<Integer> optional3, Optional<Integer> optional4, Optional<Integer> optional5) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("weekDayIndex", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("userIndex", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num3);
            linkedHashMap.put(new CommandResponseInfo("daysMask", "Optional<Integer>"), optional);
            linkedHashMap.put(new CommandResponseInfo("startHour", "Optional<Integer>"), optional2);
            linkedHashMap.put(new CommandResponseInfo("startMinute", "Optional<Integer>"), optional3);
            linkedHashMap.put(new CommandResponseInfo("endHour", "Optional<Integer>"), optional4);
            linkedHashMap.put(new CommandResponseInfo("endMinute", "Optional<Integer>"), optional5);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetWeeklyScheduleResponseCallback implements ChipClusters.ThermostatCluster.GetWeeklyScheduleResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3, ArrayList<ChipStructs.ThermostatClusterThermostatScheduleTransition> arrayList) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("NumberOfTransitionsForSequence", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("DayOfWeekForSequence", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("ModeForSequence", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGetYearDayScheduleResponseCallback implements ChipClusters.DoorLockCluster.GetYearDayScheduleResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3, Optional<Long> optional, Optional<Long> optional2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("yearDayIndex", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("userIndex", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num3);
            linkedHashMap.put(new CommandResponseInfo("localStartTime", "Optional<Long>"), optional);
            linkedHashMap.put(new CommandResponseInfo("localEndTime", "Optional<Long>"), optional2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupKeyManagementClusterAcceptedCommandListAttributeCallback implements ChipClusters.GroupKeyManagementCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupKeyManagementClusterAttributeListAttributeCallback implements ChipClusters.GroupKeyManagementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupKeyManagementClusterGeneratedCommandListAttributeCallback implements ChipClusters.GroupKeyManagementCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupKeyManagementClusterGroupKeyMapAttributeCallback implements ChipClusters.GroupKeyManagementCluster.GroupKeyMapAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.GroupKeyManagementClusterGroupKeyMapStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.GroupKeyManagementClusterGroupKeyMapStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupKeyManagementClusterGroupTableAttributeCallback implements ChipClusters.GroupKeyManagementCluster.GroupTableAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.GroupKeyManagementClusterGroupInfoMapStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.GroupKeyManagementClusterGroupInfoMapStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupsClusterAcceptedCommandListAttributeCallback implements ChipClusters.GroupsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupsClusterAttributeListAttributeCallback implements ChipClusters.GroupsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedGroupsClusterGeneratedCommandListAttributeCallback implements ChipClusters.GroupsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIdentifyClusterAcceptedCommandListAttributeCallback implements ChipClusters.IdentifyCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIdentifyClusterAttributeListAttributeCallback implements ChipClusters.IdentifyCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIdentifyClusterGeneratedCommandListAttributeCallback implements ChipClusters.IdentifyCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIlluminanceMeasurementClusterAcceptedCommandListAttributeCallback implements ChipClusters.IlluminanceMeasurementCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIlluminanceMeasurementClusterAttributeListAttributeCallback implements ChipClusters.IlluminanceMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIlluminanceMeasurementClusterGeneratedCommandListAttributeCallback implements ChipClusters.IlluminanceMeasurementCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedIntegerAttributeCallback implements ChipClusters.IntegerAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(int i10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "int"), Integer.valueOf(i10));
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedKeySetReadAllIndicesResponseCallback implements ChipClusters.GroupKeyManagementCluster.KeySetReadAllIndicesResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(ArrayList<Integer> arrayList) {
            this.callback.onSuccess(new LinkedHashMap());
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedKeySetReadResponseCallback implements ChipClusters.GroupKeyManagementCluster.KeySetReadResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(ChipStructs.GroupKeyManagementClusterGroupKeySetStruct groupKeyManagementClusterGroupKeySetStruct) {
            this.callback.onSuccess(new LinkedHashMap());
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedKeypadInputClusterAcceptedCommandListAttributeCallback implements ChipClusters.KeypadInputCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedKeypadInputClusterAttributeListAttributeCallback implements ChipClusters.KeypadInputCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedKeypadInputClusterGeneratedCommandListAttributeCallback implements ChipClusters.KeypadInputCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLaunchResponseCallback implements ChipClusters.ContentLauncherCluster.LaunchResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("data", "Optional<String>"), optional);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLauncherResponseCallback implements ChipClusters.ApplicationLauncherCluster.LauncherResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, byte[] bArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("data", "byte[]"), bArr);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLevelControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.LevelControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLevelControlClusterAttributeListAttributeCallback implements ChipClusters.LevelControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLevelControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.LevelControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLocalizationConfigurationClusterAcceptedCommandListAttributeCallback implements ChipClusters.LocalizationConfigurationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLocalizationConfigurationClusterGeneratedCommandListAttributeCallback implements ChipClusters.LocalizationConfigurationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLocalizationConfigurationClusterSupportedLocalesAttributeCallback implements ChipClusters.LocalizationConfigurationCluster.SupportedLocalesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<String> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<String>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLongAttributeCallback implements ChipClusters.LongAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(long j10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "long"), Long.valueOf(j10));
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLowPowerClusterAcceptedCommandListAttributeCallback implements ChipClusters.LowPowerCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLowPowerClusterAttributeListAttributeCallback implements ChipClusters.LowPowerCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedLowPowerClusterGeneratedCommandListAttributeCallback implements ChipClusters.LowPowerCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaInputClusterAcceptedCommandListAttributeCallback implements ChipClusters.MediaInputCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaInputClusterAttributeListAttributeCallback implements ChipClusters.MediaInputCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaInputClusterGeneratedCommandListAttributeCallback implements ChipClusters.MediaInputCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaInputClusterInputListAttributeCallback implements ChipClusters.MediaInputCluster.InputListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.MediaInputClusterInputInfo> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.MediaInputClusterInputInfo>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaPlaybackClusterAcceptedCommandListAttributeCallback implements ChipClusters.MediaPlaybackCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaPlaybackClusterAttributeListAttributeCallback implements ChipClusters.MediaPlaybackCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedMediaPlaybackClusterGeneratedCommandListAttributeCallback implements ChipClusters.MediaPlaybackCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedModeSelectClusterAcceptedCommandListAttributeCallback implements ChipClusters.ModeSelectCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedModeSelectClusterAttributeListAttributeCallback implements ChipClusters.ModeSelectCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedModeSelectClusterGeneratedCommandListAttributeCallback implements ChipClusters.ModeSelectCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedModeSelectClusterSupportedModesAttributeCallback implements ChipClusters.ModeSelectCluster.SupportedModesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ModeSelectClusterModeOptionStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ModeSelectClusterModeOptionStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNOCResponseCallback implements ChipClusters.OperationalCredentialsCluster.NOCResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<Integer> optional, Optional<String> optional2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("StatusCode", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("FabricIndex", "Optional<Integer>"), optional);
            linkedHashMap.put(new CommandResponseInfo("DebugText", "Optional<String>"), optional2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNavigateTargetResponseCallback implements ChipClusters.TargetNavigatorCluster.NavigateTargetResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("data", "Optional<String>"), optional);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNetworkCommissioningClusterAcceptedCommandListAttributeCallback implements ChipClusters.NetworkCommissioningCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNetworkCommissioningClusterGeneratedCommandListAttributeCallback implements ChipClusters.NetworkCommissioningCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNetworkCommissioningClusterNetworksAttributeCallback implements ChipClusters.NetworkCommissioningCluster.NetworksAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.NetworkCommissioningClusterNetworkInfo> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.NetworkCommissioningClusterNetworkInfo>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedNetworkConfigResponseCallback implements ChipClusters.NetworkCommissioningCluster.NetworkConfigResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional, Optional<Integer> optional2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("NetworkingStatus", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("DebugText", "Optional<String>"), optional);
            linkedHashMap.put(new CommandResponseInfo("NetworkIndex", "Optional<Integer>"), optional2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOccupancySensingClusterAcceptedCommandListAttributeCallback implements ChipClusters.OccupancySensingCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOccupancySensingClusterAttributeListAttributeCallback implements ChipClusters.OccupancySensingCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOccupancySensingClusterGeneratedCommandListAttributeCallback implements ChipClusters.OccupancySensingCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOctetStringAttributeCallback implements ChipClusters.OctetStringAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(byte[] bArr) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "byte[]"), bArr);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffClusterAcceptedCommandListAttributeCallback implements ChipClusters.OnOffCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffClusterAttributeListAttributeCallback implements ChipClusters.OnOffCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffClusterGeneratedCommandListAttributeCallback implements ChipClusters.OnOffCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffSwitchConfigurationClusterAcceptedCommandListAttributeCallback implements ChipClusters.OnOffSwitchConfigurationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffSwitchConfigurationClusterAttributeListAttributeCallback implements ChipClusters.OnOffSwitchConfigurationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOnOffSwitchConfigurationClusterGeneratedCommandListAttributeCallback implements ChipClusters.OnOffSwitchConfigurationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterAcceptedCommandListAttributeCallback implements ChipClusters.OperationalCredentialsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterAttributeListAttributeCallback implements ChipClusters.OperationalCredentialsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterFabricsAttributeCallback implements ChipClusters.OperationalCredentialsCluster.FabricsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.OperationalCredentialsClusterFabricDescriptor> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.OperationalCredentialsClusterFabricDescriptor>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterGeneratedCommandListAttributeCallback implements ChipClusters.OperationalCredentialsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterNOCsAttributeCallback implements ChipClusters.OperationalCredentialsCluster.NOCsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.OperationalCredentialsClusterNOCStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.OperationalCredentialsClusterNOCStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOperationalCredentialsClusterTrustedRootCertificatesAttributeCallback implements ChipClusters.OperationalCredentialsCluster.TrustedRootCertificatesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<byte[]> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<byte[]>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOtaSoftwareUpdateProviderClusterAttributeListAttributeCallback implements ChipClusters.OtaSoftwareUpdateProviderCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOtaSoftwareUpdateRequestorClusterAttributeListAttributeCallback implements ChipClusters.OtaSoftwareUpdateRequestorCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedOtaSoftwareUpdateRequestorClusterDefaultOtaProvidersAttributeCallback implements ChipClusters.OtaSoftwareUpdateRequestorCluster.DefaultOtaProvidersAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.OtaSoftwareUpdateRequestorClusterProviderLocation> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.OtaSoftwareUpdateRequestorClusterProviderLocation>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPlaybackResponseCallback implements ChipClusters.MediaPlaybackCluster.PlaybackResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("data", "Optional<String>"), optional);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterAcceptedCommandListAttributeCallback implements ChipClusters.PowerSourceCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterActiveBatChargeFaultsAttributeCallback implements ChipClusters.PowerSourceCluster.ActiveBatChargeFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterActiveBatFaultsAttributeCallback implements ChipClusters.PowerSourceCluster.ActiveBatFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterActiveWiredFaultsAttributeCallback implements ChipClusters.PowerSourceCluster.ActiveWiredFaultsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterAttributeListAttributeCallback implements ChipClusters.PowerSourceCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceClusterGeneratedCommandListAttributeCallback implements ChipClusters.PowerSourceCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceConfigurationClusterAcceptedCommandListAttributeCallback implements ChipClusters.PowerSourceConfigurationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceConfigurationClusterAttributeListAttributeCallback implements ChipClusters.PowerSourceConfigurationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceConfigurationClusterGeneratedCommandListAttributeCallback implements ChipClusters.PowerSourceConfigurationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPowerSourceConfigurationClusterSourcesAttributeCallback implements ChipClusters.PowerSourceConfigurationCluster.SourcesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPressureMeasurementClusterAttributeListAttributeCallback implements ChipClusters.PressureMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPumpConfigurationAndControlClusterAcceptedCommandListAttributeCallback implements ChipClusters.PumpConfigurationAndControlCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPumpConfigurationAndControlClusterAttributeListAttributeCallback implements ChipClusters.PumpConfigurationAndControlCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedPumpConfigurationAndControlClusterGeneratedCommandListAttributeCallback implements ChipClusters.PumpConfigurationAndControlCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedQueryImageResponseCallback implements ChipClusters.OtaSoftwareUpdateProviderCluster.QueryImageResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<Long> optional, Optional<String> optional2, Optional<Long> optional3, Optional<String> optional4, Optional<byte[]> optional5, Optional<Boolean> optional6, Optional<byte[]> optional7) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("delayedActionTime", "Optional<Long>"), optional);
            linkedHashMap.put(new CommandResponseInfo("imageURI", "Optional<String>"), optional2);
            linkedHashMap.put(new CommandResponseInfo("softwareVersion", "Optional<Long>"), optional3);
            linkedHashMap.put(new CommandResponseInfo("softwareVersionString", "Optional<String>"), optional4);
            linkedHashMap.put(new CommandResponseInfo("updateToken", "Optional<byte[]>"), optional5);
            linkedHashMap.put(new CommandResponseInfo("userConsentNeeded", "Optional<Boolean>"), optional6);
            linkedHashMap.put(new CommandResponseInfo("metadataForRequestor", "Optional<byte[]>"), optional7);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRelativeHumidityMeasurementClusterAcceptedCommandListAttributeCallback implements ChipClusters.RelativeHumidityMeasurementCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRelativeHumidityMeasurementClusterAttributeListAttributeCallback implements ChipClusters.RelativeHumidityMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRelativeHumidityMeasurementClusterGeneratedCommandListAttributeCallback implements ChipClusters.RelativeHumidityMeasurementCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRemoveAllScenesResponseCallback implements ChipClusters.ScenesCluster.RemoveAllScenesResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRemoveGroupResponseCallback implements ChipClusters.GroupsCluster.RemoveGroupResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("groupId", "Integer"), num2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRemoveSceneResponseCallback implements ChipClusters.ScenesCluster.RemoveSceneResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("SceneId", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedRetrieveLogsResponseCallback implements ChipClusters.DiagnosticLogsCluster.RetrieveLogsResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, byte[] bArr, Long l10, Long l11) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("content", "byte[]"), bArr);
            linkedHashMap.put(new CommandResponseInfo("timeStamp", "Long"), l10);
            linkedHashMap.put(new CommandResponseInfo("timeSinceBoot", "Long"), l11);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedScanNetworksResponseCallback implements ChipClusters.NetworkCommissioningCluster.ScanNetworksResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Optional<String> optional, Optional<ArrayList<ChipStructs.NetworkCommissioningClusterWiFiInterfaceScanResult>> optional2, Optional<ArrayList<ChipStructs.NetworkCommissioningClusterThreadInterfaceScanResult>> optional3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("NetworkingStatus", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("DebugText", "Optional<String>"), optional);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedScenesClusterAcceptedCommandListAttributeCallback implements ChipClusters.ScenesCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedScenesClusterAttributeListAttributeCallback implements ChipClusters.ScenesCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedScenesClusterGeneratedCommandListAttributeCallback implements ChipClusters.ScenesCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSendKeyResponseCallback implements ChipClusters.KeypadInputCluster.SendKeyResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSetCredentialResponseCallback implements ChipClusters.DoorLockCluster.SetCredentialResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, @Nullable Integer num2, @Nullable Integer num3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("userIndex", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("nextCredentialIndex", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSetRegulatoryConfigResponseCallback implements ChipClusters.GeneralCommissioningCluster.SetRegulatoryConfigResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("errorCode", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("debugText", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSimpleStructResponseCallback implements ChipClusters.UnitTestingCluster.SimpleStructResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(ChipStructs.UnitTestingClusterSimpleStruct unitTestingClusterSimpleStruct) {
            this.callback.onSuccess(new LinkedHashMap());
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSoftwareDiagnosticsClusterAcceptedCommandListAttributeCallback implements ChipClusters.SoftwareDiagnosticsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSoftwareDiagnosticsClusterAttributeListAttributeCallback implements ChipClusters.SoftwareDiagnosticsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSoftwareDiagnosticsClusterGeneratedCommandListAttributeCallback implements ChipClusters.SoftwareDiagnosticsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSoftwareDiagnosticsClusterThreadMetricsAttributeCallback implements ChipClusters.SoftwareDiagnosticsCluster.ThreadMetricsAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.SoftwareDiagnosticsClusterThreadMetrics> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.SoftwareDiagnosticsClusterThreadMetrics>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedStoreSceneResponseCallback implements ChipClusters.ScenesCluster.StoreSceneResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("SceneId", "Integer"), num3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSwitchClusterAcceptedCommandListAttributeCallback implements ChipClusters.SwitchCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSwitchClusterAttributeListAttributeCallback implements ChipClusters.SwitchCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedSwitchClusterGeneratedCommandListAttributeCallback implements ChipClusters.SwitchCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTargetNavigatorClusterAcceptedCommandListAttributeCallback implements ChipClusters.TargetNavigatorCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTargetNavigatorClusterAttributeListAttributeCallback implements ChipClusters.TargetNavigatorCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTargetNavigatorClusterGeneratedCommandListAttributeCallback implements ChipClusters.TargetNavigatorCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTargetNavigatorClusterTargetListAttributeCallback implements ChipClusters.TargetNavigatorCluster.TargetListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.TargetNavigatorClusterTargetInfo> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.TargetNavigatorClusterTargetInfo>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTemperatureMeasurementClusterAttributeListAttributeCallback implements ChipClusters.TemperatureMeasurementCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestAddArgumentsResponseCallback implements ChipClusters.UnitTestingCluster.TestAddArgumentsResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("returnValue", "Integer"), num);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestEmitTestEventResponseCallback implements ChipClusters.UnitTestingCluster.TestEmitTestEventResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Long l10) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("value", "Long"), l10);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestEnumsResponseCallback implements ChipClusters.UnitTestingCluster.TestEnumsResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("arg1", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("arg2", "Integer"), num2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestListInt8UReverseResponseCallback implements ChipClusters.UnitTestingCluster.TestListInt8UReverseResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(ArrayList<Integer> arrayList) {
            this.callback.onSuccess(new LinkedHashMap());
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestNullableOptionalResponseCallback implements ChipClusters.UnitTestingCluster.TestNullableOptionalResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Boolean bool, Optional<Boolean> optional, Optional<Integer> optional2, @Nullable Optional<Integer> optional3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("wasPresent", "Boolean"), bool);
            linkedHashMap.put(new CommandResponseInfo("wasNull", "Optional<Boolean>"), optional);
            linkedHashMap.put(new CommandResponseInfo("value", "Optional<Integer>"), optional2);
            linkedHashMap.put(new CommandResponseInfo("originalValue", "Optional<Integer>"), optional3);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTestSpecificResponseCallback implements ChipClusters.UnitTestingCluster.TestSpecificResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("returnValue", "Integer"), num);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThermostatClusterAttributeListAttributeCallback implements ChipClusters.ThermostatCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThermostatUserInterfaceConfigurationClusterAcceptedCommandListAttributeCallback implements ChipClusters.ThermostatUserInterfaceConfigurationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThermostatUserInterfaceConfigurationClusterAttributeListAttributeCallback implements ChipClusters.ThermostatUserInterfaceConfigurationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThermostatUserInterfaceConfigurationClusterGeneratedCommandListAttributeCallback implements ChipClusters.ThermostatUserInterfaceConfigurationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterAcceptedCommandListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterActiveNetworkFaultsListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.ActiveNetworkFaultsListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterAttributeListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterGeneratedCommandListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterNeighborTableListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.NeighborTableListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ThreadNetworkDiagnosticsClusterNeighborTable> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ThreadNetworkDiagnosticsClusterNeighborTable>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedThreadNetworkDiagnosticsClusterRouteTableListAttributeCallback implements ChipClusters.ThreadNetworkDiagnosticsCluster.RouteTableListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.ThreadNetworkDiagnosticsClusterRouteTable> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.ThreadNetworkDiagnosticsClusterRouteTable>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTimeFormatLocalizationClusterAcceptedCommandListAttributeCallback implements ChipClusters.TimeFormatLocalizationCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTimeFormatLocalizationClusterGeneratedCommandListAttributeCallback implements ChipClusters.TimeFormatLocalizationCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedTimeFormatLocalizationClusterSupportedCalendarTypesAttributeCallback implements ChipClusters.TimeFormatLocalizationCluster.SupportedCalendarTypesAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitLocalizationClusterAttributeListAttributeCallback implements ChipClusters.UnitLocalizationCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterAcceptedCommandListAttributeCallback implements ChipClusters.UnitTestingCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterAttributeListAttributeCallback implements ChipClusters.UnitTestingCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterGeneratedCommandListAttributeCallback implements ChipClusters.UnitTestingCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListFabricScopedAttributeCallback implements ChipClusters.UnitTestingCluster.ListFabricScopedAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.UnitTestingClusterTestFabricScoped> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.UnitTestingClusterTestFabricScoped>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListInt8uAttributeCallback implements ChipClusters.UnitTestingCluster.ListInt8uAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Integer> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Integer>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListLongOctetStringAttributeCallback implements ChipClusters.UnitTestingCluster.ListLongOctetStringAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<byte[]> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<byte[]>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListNullablesAndOptionalsStructAttributeCallback implements ChipClusters.UnitTestingCluster.ListNullablesAndOptionalsStructAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.UnitTestingClusterNullablesAndOptionalsStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.UnitTestingClusterNullablesAndOptionalsStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListOctetStringAttributeCallback implements ChipClusters.UnitTestingCluster.ListOctetStringAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<byte[]> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<byte[]>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUnitTestingClusterListStructOctetStringAttributeCallback implements ChipClusters.UnitTestingCluster.ListStructOctetStringAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.UnitTestingClusterTestListStructOctet> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.UnitTestingClusterTestListStructOctet>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUserLabelClusterAcceptedCommandListAttributeCallback implements ChipClusters.UserLabelCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUserLabelClusterGeneratedCommandListAttributeCallback implements ChipClusters.UserLabelCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedUserLabelClusterLabelListAttributeCallback implements ChipClusters.UserLabelCluster.LabelListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<ChipStructs.UserLabelClusterLabelStruct> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<ChipStructs.UserLabelClusterLabelStruct>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedViewGroupResponseCallback implements ChipClusters.GroupsCluster.ViewGroupResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, String str) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo(NotificationCompat.F0, "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("groupId", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("groupName", "String"), str);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedViewSceneResponseCallback implements ChipClusters.ScenesCluster.ViewSceneResponseCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(Integer num, Integer num2, Integer num3, Optional<Integer> optional, Optional<String> optional2, Optional<ArrayList<ChipStructs.ScenesClusterExtensionFieldSet>> optional3) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("Status", "Integer"), num);
            linkedHashMap.put(new CommandResponseInfo("GroupId", "Integer"), num2);
            linkedHashMap.put(new CommandResponseInfo("SceneId", "Integer"), num3);
            linkedHashMap.put(new CommandResponseInfo("TransitionTime", "Optional<Integer>"), optional);
            linkedHashMap.put(new CommandResponseInfo("SceneName", "Optional<String>"), optional2);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWakeOnLanClusterAcceptedCommandListAttributeCallback implements ChipClusters.WakeOnLanCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWakeOnLanClusterAttributeListAttributeCallback implements ChipClusters.WakeOnLanCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWakeOnLanClusterGeneratedCommandListAttributeCallback implements ChipClusters.WakeOnLanCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWiFiNetworkDiagnosticsClusterAcceptedCommandListAttributeCallback implements ChipClusters.WiFiNetworkDiagnosticsCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWiFiNetworkDiagnosticsClusterAttributeListAttributeCallback implements ChipClusters.WiFiNetworkDiagnosticsCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWiFiNetworkDiagnosticsClusterGeneratedCommandListAttributeCallback implements ChipClusters.WiFiNetworkDiagnosticsCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWindowCoveringClusterAcceptedCommandListAttributeCallback implements ChipClusters.WindowCoveringCluster.AcceptedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWindowCoveringClusterAttributeListAttributeCallback implements ChipClusters.WindowCoveringCluster.AttributeListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    public static class DelegatedWindowCoveringClusterGeneratedCommandListAttributeCallback implements ChipClusters.WindowCoveringCluster.GeneratedCommandListAttributeCallback, DelegatedClusterCallback {
        private ClusterCommandCallback callback;

        public void onError(Exception exc) {
            this.callback.onFailure(exc);
        }

        public void onSuccess(List<Long> list) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(new CommandResponseInfo("valueList", "List<Long>"), list);
            this.callback.onSuccess(linkedHashMap);
        }

        public void setCallbackDelegate(ClusterCommandCallback clusterCommandCallback) {
            this.callback = clusterCommandCallback;
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$148() {
        return new DelegatedQueryImageResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$150() {
        return new DelegatedApplyUpdateResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$156() {
        return new DelegatedArmFailSafeResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$158() {
        return new DelegatedSetRegulatoryConfigResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$160() {
        return new DelegatedCommissioningCompleteResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$162() {
        return new DelegatedScanNetworksResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$164() {
        return new DelegatedNetworkConfigResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$170() {
        return new DelegatedConnectNetworkResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$174() {
        return new DelegatedRetrieveLogsResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$192() {
        return new DelegatedAttestationResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$194() {
        return new DelegatedCertificateChainResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$196() {
        return new DelegatedCSRResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$198() {
        return new DelegatedNOCResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$210() {
        return new DelegatedKeySetReadResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$214() {
        return new DelegatedKeySetReadAllIndicesResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$226() {
        return new DelegatedGetWeekDayScheduleResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$232() {
        return new DelegatedGetYearDayScheduleResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$238() {
        return new DelegatedGetHolidayScheduleResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$244() {
        return new DelegatedGetUserResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$248() {
        return new DelegatedSetCredentialResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$250() {
        return new DelegatedGetCredentialStatusResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$276() {
        return new DelegatedGetWeeklyScheduleResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$318() {
        return new DelegatedChangeChannelResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$324() {
        return new DelegatedNavigateTargetResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$326() {
        return new DelegatedPlaybackResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$358() {
        return new DelegatedSendKeyResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$360() {
        return new DelegatedLaunchResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$368() {
        return new DelegatedLauncherResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$374() {
        return new DelegatedGetSetupPINResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$384() {
        return new DelegatedTestSpecificResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$388() {
        return new DelegatedTestAddArgumentsResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$390() {
        return new DelegatedBooleanResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$402() {
        return new DelegatedTestListInt8UReverseResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$404() {
        return new DelegatedTestEnumsResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$406() {
        return new DelegatedTestNullableOptionalResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$408() {
        return new DelegatedSimpleStructResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$414() {
        return new DelegatedTestEmitTestEventResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$66() {
        return new DelegatedDefaultClusterCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$70() {
        return new DelegatedAddGroupResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$72() {
        return new DelegatedViewGroupResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$74() {
        return new DelegatedGetGroupMembershipResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$76() {
        return new DelegatedRemoveGroupResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$82() {
        return new DelegatedAddSceneResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$84() {
        return new DelegatedViewSceneResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$86() {
        return new DelegatedRemoveSceneResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$88() {
        return new DelegatedRemoveAllScenesResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$90() {
        return new DelegatedStoreSceneResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ DelegatedClusterCallback lambda$getCommandMap$94() {
        return new DelegatedGetSceneMembershipResponseCallback();
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$0(Long l10, int i10) {
        return new ChipClusters.IdentifyCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$1(Long l10, int i10) {
        return new ChipClusters.GroupsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$10(Long l10, int i10) {
        return new ChipClusters.ActionsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$11(Long l10, int i10) {
        return new ChipClusters.BasicInformationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$12(Long l10, int i10) {
        return new ChipClusters.OtaSoftwareUpdateProviderCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$13(Long l10, int i10) {
        return new ChipClusters.OtaSoftwareUpdateRequestorCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$14(Long l10, int i10) {
        return new ChipClusters.LocalizationConfigurationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$15(Long l10, int i10) {
        return new ChipClusters.TimeFormatLocalizationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$16(Long l10, int i10) {
        return new ChipClusters.UnitLocalizationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$17(Long l10, int i10) {
        return new ChipClusters.PowerSourceConfigurationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$18(Long l10, int i10) {
        return new ChipClusters.PowerSourceCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$19(Long l10, int i10) {
        return new ChipClusters.GeneralCommissioningCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$2(Long l10, int i10) {
        return new ChipClusters.ScenesCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$20(Long l10, int i10) {
        return new ChipClusters.NetworkCommissioningCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$21(Long l10, int i10) {
        return new ChipClusters.DiagnosticLogsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$22(Long l10, int i10) {
        return new ChipClusters.GeneralDiagnosticsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$23(Long l10, int i10) {
        return new ChipClusters.SoftwareDiagnosticsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$24(Long l10, int i10) {
        return new ChipClusters.ThreadNetworkDiagnosticsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$25(Long l10, int i10) {
        return new ChipClusters.WiFiNetworkDiagnosticsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$26(Long l10, int i10) {
        return new ChipClusters.EthernetNetworkDiagnosticsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$27(Long l10, int i10) {
        return new ChipClusters.BridgedDeviceBasicCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$28(Long l10, int i10) {
        return new ChipClusters.SwitchCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$29(Long l10, int i10) {
        return new ChipClusters.AdministratorCommissioningCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$3(Long l10, int i10) {
        return new ChipClusters.OnOffCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$30(Long l10, int i10) {
        return new ChipClusters.OperationalCredentialsCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$31(Long l10, int i10) {
        return new ChipClusters.GroupKeyManagementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$32(Long l10, int i10) {
        return new ChipClusters.FixedLabelCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$33(Long l10, int i10) {
        return new ChipClusters.UserLabelCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$34(Long l10, int i10) {
        return new ChipClusters.BooleanStateCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$35(Long l10, int i10) {
        return new ChipClusters.ModeSelectCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$36(Long l10, int i10) {
        return new ChipClusters.DoorLockCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$37(Long l10, int i10) {
        return new ChipClusters.WindowCoveringCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$38(Long l10, int i10) {
        return new ChipClusters.BarrierControlCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$39(Long l10, int i10) {
        return new ChipClusters.PumpConfigurationAndControlCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$4(Long l10, int i10) {
        return new ChipClusters.OnOffSwitchConfigurationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$40(Long l10, int i10) {
        return new ChipClusters.ThermostatCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$41(Long l10, int i10) {
        return new ChipClusters.FanControlCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$42(Long l10, int i10) {
        return new ChipClusters.ThermostatUserInterfaceConfigurationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$43(Long l10, int i10) {
        return new ChipClusters.ColorControlCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$44(Long l10, int i10) {
        return new ChipClusters.BallastConfigurationCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$45(Long l10, int i10) {
        return new ChipClusters.IlluminanceMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$46(Long l10, int i10) {
        return new ChipClusters.TemperatureMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$47(Long l10, int i10) {
        return new ChipClusters.PressureMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$48(Long l10, int i10) {
        return new ChipClusters.FlowMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$49(Long l10, int i10) {
        return new ChipClusters.RelativeHumidityMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$5(Long l10, int i10) {
        return new ChipClusters.LevelControlCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$50(Long l10, int i10) {
        return new ChipClusters.OccupancySensingCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$51(Long l10, int i10) {
        return new ChipClusters.WakeOnLanCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$52(Long l10, int i10) {
        return new ChipClusters.ChannelCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$53(Long l10, int i10) {
        return new ChipClusters.TargetNavigatorCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$54(Long l10, int i10) {
        return new ChipClusters.MediaPlaybackCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$55(Long l10, int i10) {
        return new ChipClusters.MediaInputCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$56(Long l10, int i10) {
        return new ChipClusters.LowPowerCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$57(Long l10, int i10) {
        return new ChipClusters.KeypadInputCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$58(Long l10, int i10) {
        return new ChipClusters.ContentLauncherCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$59(Long l10, int i10) {
        return new ChipClusters.AudioOutputCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$6(Long l10, int i10) {
        return new ChipClusters.BinaryInputBasicCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$60(Long l10, int i10) {
        return new ChipClusters.ApplicationLauncherCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$61(Long l10, int i10) {
        return new ChipClusters.ApplicationBasicCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$62(Long l10, int i10) {
        return new ChipClusters.AccountLoginCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$63(Long l10, int i10) {
        return new ChipClusters.ElectricalMeasurementCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$64(Long l10, int i10) {
        return new ChipClusters.UnitTestingCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$7(Long l10, int i10) {
        return new ChipClusters.DescriptorCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$8(Long l10, int i10) {
        return new ChipClusters.BindingCluster(l10.longValue(), i10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ ChipClusters.BaseChipCluster lambda$initializeClusterMap$9(Long l10, int i10) {
        return new ChipClusters.AccessControlCluster(l10.longValue(), i10);
    }

    public void combineCommand(Map<String, ClusterInfo> map, Map<String, Map<String, InteractionInfo>> map2) {
        map.get("identify").combineCommands(map2.get("identify"));
        map.get("groups").combineCommands(map2.get("groups"));
        map.get("scenes").combineCommands(map2.get("scenes"));
        map.get("onOff").combineCommands(map2.get("onOff"));
        map.get("onOffSwitchConfiguration").combineCommands(map2.get("onOffSwitchConfiguration"));
        map.get("levelControl").combineCommands(map2.get("levelControl"));
        map.get("binaryInputBasic").combineCommands(map2.get("binaryInputBasic"));
        map.get("descriptor").combineCommands(map2.get("descriptor"));
        map.get("binding").combineCommands(map2.get("binding"));
        map.get("accessControl").combineCommands(map2.get("accessControl"));
        map.get("actions").combineCommands(map2.get("actions"));
        map.get("basicInformation").combineCommands(map2.get("basicInformation"));
        map.get("otaSoftwareUpdateProvider").combineCommands(map2.get("otaSoftwareUpdateProvider"));
        map.get("otaSoftwareUpdateRequestor").combineCommands(map2.get("otaSoftwareUpdateRequestor"));
        map.get("localizationConfiguration").combineCommands(map2.get("localizationConfiguration"));
        map.get("timeFormatLocalization").combineCommands(map2.get("timeFormatLocalization"));
        map.get("unitLocalization").combineCommands(map2.get("unitLocalization"));
        map.get("powerSourceConfiguration").combineCommands(map2.get("powerSourceConfiguration"));
        map.get("powerSource").combineCommands(map2.get("powerSource"));
        map.get("generalCommissioning").combineCommands(map2.get("generalCommissioning"));
        map.get("networkCommissioning").combineCommands(map2.get("networkCommissioning"));
        map.get("diagnosticLogs").combineCommands(map2.get("diagnosticLogs"));
        map.get("generalDiagnostics").combineCommands(map2.get("generalDiagnostics"));
        map.get("softwareDiagnostics").combineCommands(map2.get("softwareDiagnostics"));
        map.get("threadNetworkDiagnostics").combineCommands(map2.get("threadNetworkDiagnostics"));
        map.get("wiFiNetworkDiagnostics").combineCommands(map2.get("wiFiNetworkDiagnostics"));
        map.get("ethernetNetworkDiagnostics").combineCommands(map2.get("ethernetNetworkDiagnostics"));
        map.get("bridgedDeviceBasic").combineCommands(map2.get("bridgedDeviceBasic"));
        map.get(IoTOnboardingDeviceModel.IotCategory.SWITCH).combineCommands(map2.get(IoTOnboardingDeviceModel.IotCategory.SWITCH));
        map.get("administratorCommissioning").combineCommands(map2.get("administratorCommissioning"));
        map.get("operationalCredentials").combineCommands(map2.get("operationalCredentials"));
        map.get("groupKeyManagement").combineCommands(map2.get("groupKeyManagement"));
        map.get("fixedLabel").combineCommands(map2.get("fixedLabel"));
        map.get("userLabel").combineCommands(map2.get("userLabel"));
        map.get("booleanState").combineCommands(map2.get("booleanState"));
        map.get("modeSelect").combineCommands(map2.get("modeSelect"));
        map.get("doorLock").combineCommands(map2.get("doorLock"));
        map.get("windowCovering").combineCommands(map2.get("windowCovering"));
        map.get("barrierControl").combineCommands(map2.get("barrierControl"));
        map.get("pumpConfigurationAndControl").combineCommands(map2.get("pumpConfigurationAndControl"));
        map.get("thermostat").combineCommands(map2.get("thermostat"));
        map.get("fanControl").combineCommands(map2.get("fanControl"));
        map.get("thermostatUserInterfaceConfiguration").combineCommands(map2.get("thermostatUserInterfaceConfiguration"));
        map.get("colorControl").combineCommands(map2.get("colorControl"));
        map.get("ballastConfiguration").combineCommands(map2.get("ballastConfiguration"));
        map.get("illuminanceMeasurement").combineCommands(map2.get("illuminanceMeasurement"));
        map.get("temperatureMeasurement").combineCommands(map2.get("temperatureMeasurement"));
        map.get("pressureMeasurement").combineCommands(map2.get("pressureMeasurement"));
        map.get("flowMeasurement").combineCommands(map2.get("flowMeasurement"));
        map.get("relativeHumidityMeasurement").combineCommands(map2.get("relativeHumidityMeasurement"));
        map.get("occupancySensing").combineCommands(map2.get("occupancySensing"));
        map.get("wakeOnLan").combineCommands(map2.get("wakeOnLan"));
        map.get("channel").combineCommands(map2.get("channel"));
        map.get("targetNavigator").combineCommands(map2.get("targetNavigator"));
        map.get("mediaPlayback").combineCommands(map2.get("mediaPlayback"));
        map.get("mediaInput").combineCommands(map2.get("mediaInput"));
        map.get("lowPower").combineCommands(map2.get("lowPower"));
        map.get("keypadInput").combineCommands(map2.get("keypadInput"));
        map.get("contentLauncher").combineCommands(map2.get("contentLauncher"));
        map.get("audioOutput").combineCommands(map2.get("audioOutput"));
        map.get("applicationLauncher").combineCommands(map2.get("applicationLauncher"));
        map.get("applicationBasic").combineCommands(map2.get("applicationBasic"));
        map.get("accountLogin").combineCommands(map2.get("accountLogin"));
        map.get("electricalMeasurement").combineCommands(map2.get("electricalMeasurement"));
        map.get("unitTesting").combineCommands(map2.get("unitTesting"));
    }

    public Map<String, ClusterInfo> getClusterMap() {
        Map<String, ClusterInfo> initializeClusterMap = initializeClusterMap();
        combineCommand(initializeClusterMap, getCommandMap());
        combineCommand(initializeClusterMap, new ClusterReadMapping().getReadAttributeMap());
        combineCommand(initializeClusterMap, new ClusterWriteMapping().getWriteAttributeMap());
        return initializeClusterMap;
    }

    public Map<String, Map<String, InteractionInfo>> getCommandMap() {
        HashMap hashMap = new HashMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Class<Integer> cls = Integer.class;
        linkedHashMap2.put("identifyTime", new CommandParameterInfo("identifyTime", cls, cls));
        linkedHashMap.put("identify", new InteractionInfo(new p8(), new b9(), linkedHashMap2));
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("effectIdentifier", new CommandParameterInfo("effectIdentifier", cls, cls));
        linkedHashMap3.put("effectVariant", new CommandParameterInfo("effectVariant", cls, cls));
        linkedHashMap.put("triggerEffect", new InteractionInfo(new n3(), new b9(), linkedHashMap3));
        hashMap.put("identify", linkedHashMap);
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        Class<String> cls2 = String.class;
        linkedHashMap5.put("groupName", new CommandParameterInfo("groupName", cls2, cls2));
        linkedHashMap4.put("addGroup", new InteractionInfo(new m5(), new s5(), linkedHashMap5));
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap4.put("viewGroup", new InteractionInfo(new z5(), new f6(), linkedHashMap6));
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("groupList", new CommandParameterInfo("groupList", ArrayList.class, Object.class));
        linkedHashMap4.put("getGroupMembership", new InteractionInfo(new o6(), new z6(), linkedHashMap7));
        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
        linkedHashMap8.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap4.put("removeGroup", new InteractionInfo(new z8(), new h9(), linkedHashMap8));
        linkedHashMap4.put("removeAllGroups", new InteractionInfo(new p9(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap9 = new LinkedHashMap();
        linkedHashMap9.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap9.put("groupName", new CommandParameterInfo("groupName", cls2, cls2));
        linkedHashMap4.put("addGroupIfIdentifying", new InteractionInfo(new f(), new b9(), linkedHashMap9));
        hashMap.put("groups", linkedHashMap4);
        LinkedHashMap linkedHashMap10 = new LinkedHashMap();
        LinkedHashMap linkedHashMap11 = new LinkedHashMap();
        linkedHashMap11.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap11.put("sceneId", new CommandParameterInfo("sceneId", cls, cls));
        linkedHashMap11.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap11.put("sceneName", new CommandParameterInfo("sceneName", cls2, cls2));
        linkedHashMap10.put("addScene", new InteractionInfo(new t(), new c0(), linkedHashMap11));
        LinkedHashMap linkedHashMap12 = new LinkedHashMap();
        linkedHashMap12.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap12.put("sceneId", new CommandParameterInfo("sceneId", cls, cls));
        linkedHashMap10.put("viewScene", new InteractionInfo(new l0(), new r0(), linkedHashMap12));
        LinkedHashMap linkedHashMap13 = new LinkedHashMap();
        linkedHashMap13.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap13.put("sceneId", new CommandParameterInfo("sceneId", cls, cls));
        linkedHashMap10.put("removeScene", new InteractionInfo(new y0(), new g1(), linkedHashMap13));
        LinkedHashMap linkedHashMap14 = new LinkedHashMap();
        linkedHashMap14.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap10.put("removeAllScenes", new InteractionInfo(new m1(), new t1(), linkedHashMap14));
        LinkedHashMap linkedHashMap15 = new LinkedHashMap();
        linkedHashMap15.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap15.put("sceneId", new CommandParameterInfo("sceneId", cls, cls));
        linkedHashMap10.put("storeScene", new InteractionInfo(new a2(), new i2(), linkedHashMap15));
        LinkedHashMap linkedHashMap16 = new LinkedHashMap();
        linkedHashMap16.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap16.put("sceneId", new CommandParameterInfo("sceneId", cls, cls));
        Class<Optional> cls3 = Optional.class;
        linkedHashMap16.put("transitionTime", new CommandParameterInfo("transitionTime", cls3, cls));
        linkedHashMap10.put("recallScene", new InteractionInfo(new q2(), new b9(), linkedHashMap16));
        LinkedHashMap linkedHashMap17 = new LinkedHashMap();
        linkedHashMap17.put("groupId", new CommandParameterInfo("groupId", cls, cls));
        linkedHashMap10.put("getSceneMembership", new InteractionInfo(new c3(), new m3(), linkedHashMap17));
        hashMap.put("scenes", linkedHashMap10);
        LinkedHashMap linkedHashMap18 = new LinkedHashMap();
        linkedHashMap18.put("off", new InteractionInfo(new w3(), new b9(), new LinkedHashMap()));
        linkedHashMap18.put("on", new InteractionInfo(new l4(), new b9(), new LinkedHashMap()));
        linkedHashMap18.put("toggle", new InteractionInfo(new d5(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap19 = new LinkedHashMap();
        linkedHashMap19.put("effectId", new CommandParameterInfo("effectId", cls, cls));
        linkedHashMap19.put("effectVariant", new CommandParameterInfo("effectVariant", cls, cls));
        linkedHashMap18.put("offWithEffect", new InteractionInfo(new e5(), new b9(), linkedHashMap19));
        linkedHashMap18.put("onWithRecallGlobalScene", new InteractionInfo(new f5(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap20 = new LinkedHashMap();
        linkedHashMap20.put("onOffControl", new CommandParameterInfo("onOffControl", cls, cls));
        linkedHashMap20.put("onTime", new CommandParameterInfo("onTime", cls, cls));
        linkedHashMap20.put("offWaitTime", new CommandParameterInfo("offWaitTime", cls, cls));
        linkedHashMap18.put("onWithTimedOff", new InteractionInfo(new g5(), new b9(), linkedHashMap20));
        hashMap.put("onOff", linkedHashMap18);
        hashMap.put("onOffSwitchConfiguration", new LinkedHashMap());
        LinkedHashMap linkedHashMap21 = new LinkedHashMap();
        LinkedHashMap linkedHashMap22 = new LinkedHashMap();
        linkedHashMap22.put("level", new CommandParameterInfo("level", cls, cls));
        linkedHashMap22.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap22.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap22.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("moveToLevel", new InteractionInfo(new h5(), new b9(), linkedHashMap22));
        LinkedHashMap linkedHashMap23 = new LinkedHashMap();
        linkedHashMap23.put("moveMode", new CommandParameterInfo("moveMode", cls, cls));
        linkedHashMap23.put("rate", new CommandParameterInfo("rate", cls, cls));
        linkedHashMap23.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap23.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("move", new InteractionInfo(new i5(), new b9(), linkedHashMap23));
        LinkedHashMap linkedHashMap24 = new LinkedHashMap();
        linkedHashMap24.put("stepMode", new CommandParameterInfo("stepMode", cls, cls));
        linkedHashMap24.put("stepSize", new CommandParameterInfo("stepSize", cls, cls));
        linkedHashMap24.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap24.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap24.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("step", new InteractionInfo(new j5(), new b9(), linkedHashMap24));
        LinkedHashMap linkedHashMap25 = new LinkedHashMap();
        linkedHashMap25.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap25.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("stop", new InteractionInfo(new l5(), new b9(), linkedHashMap25));
        LinkedHashMap linkedHashMap26 = new LinkedHashMap();
        linkedHashMap26.put("level", new CommandParameterInfo("level", cls, cls));
        linkedHashMap26.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap26.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap26.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("moveToLevelWithOnOff", new InteractionInfo(new n5(), new b9(), linkedHashMap26));
        LinkedHashMap linkedHashMap27 = new LinkedHashMap();
        linkedHashMap27.put("moveMode", new CommandParameterInfo("moveMode", cls, cls));
        linkedHashMap27.put("rate", new CommandParameterInfo("rate", cls, cls));
        linkedHashMap27.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap27.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("moveWithOnOff", new InteractionInfo(new o5(), new b9(), linkedHashMap27));
        LinkedHashMap linkedHashMap28 = new LinkedHashMap();
        linkedHashMap28.put("stepMode", new CommandParameterInfo("stepMode", cls, cls));
        linkedHashMap28.put("stepSize", new CommandParameterInfo("stepSize", cls, cls));
        linkedHashMap28.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap28.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap28.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("stepWithOnOff", new InteractionInfo(new p5(), new b9(), linkedHashMap28));
        LinkedHashMap linkedHashMap29 = new LinkedHashMap();
        linkedHashMap29.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap29.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap21.put("stopWithOnOff", new InteractionInfo(new q5(), new b9(), linkedHashMap29));
        hashMap.put("levelControl", linkedHashMap21);
        hashMap.put("binaryInputBasic", new LinkedHashMap());
        hashMap.put("descriptor", new LinkedHashMap());
        hashMap.put("binding", new LinkedHashMap());
        hashMap.put("accessControl", new LinkedHashMap());
        LinkedHashMap linkedHashMap30 = new LinkedHashMap();
        LinkedHashMap linkedHashMap31 = new LinkedHashMap();
        linkedHashMap31.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        Class<Long> cls4 = Long.class;
        linkedHashMap31.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("instantAction", new InteractionInfo(new r5(), new b9(), linkedHashMap31));
        LinkedHashMap linkedHashMap32 = new LinkedHashMap();
        linkedHashMap32.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap32.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap32.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap30.put("instantActionWithTransition", new InteractionInfo(new t5(), new b9(), linkedHashMap32));
        LinkedHashMap linkedHashMap33 = new LinkedHashMap();
        linkedHashMap33.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap33.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("startAction", new InteractionInfo(new u5(), new b9(), linkedHashMap33));
        LinkedHashMap linkedHashMap34 = new LinkedHashMap();
        linkedHashMap34.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap34.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap34.put(v.h.f6266b, new CommandParameterInfo(v.h.f6266b, cls4, cls4));
        linkedHashMap30.put("startActionWithDuration", new InteractionInfo(new w5(), new b9(), linkedHashMap34));
        LinkedHashMap linkedHashMap35 = new LinkedHashMap();
        linkedHashMap35.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap35.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("stopAction", new InteractionInfo(new x5(), new b9(), linkedHashMap35));
        LinkedHashMap linkedHashMap36 = new LinkedHashMap();
        linkedHashMap36.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap36.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("pauseAction", new InteractionInfo(new y5(), new b9(), linkedHashMap36));
        LinkedHashMap linkedHashMap37 = new LinkedHashMap();
        linkedHashMap37.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap37.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap37.put(v.h.f6266b, new CommandParameterInfo(v.h.f6266b, cls4, cls4));
        linkedHashMap30.put("pauseActionWithDuration", new InteractionInfo(new a6(), new b9(), linkedHashMap37));
        LinkedHashMap linkedHashMap38 = new LinkedHashMap();
        linkedHashMap38.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap38.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("resumeAction", new InteractionInfo(new b6(), new b9(), linkedHashMap38));
        LinkedHashMap linkedHashMap39 = new LinkedHashMap();
        linkedHashMap39.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap39.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("enableAction", new InteractionInfo(new c6(), new b9(), linkedHashMap39));
        LinkedHashMap linkedHashMap40 = new LinkedHashMap();
        linkedHashMap40.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap40.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap40.put(v.h.f6266b, new CommandParameterInfo(v.h.f6266b, cls4, cls4));
        linkedHashMap30.put("enableActionWithDuration", new InteractionInfo(new d6(), new b9(), linkedHashMap40));
        LinkedHashMap linkedHashMap41 = new LinkedHashMap();
        linkedHashMap41.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap41.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap30.put("disableAction", new InteractionInfo(new e6(), new b9(), linkedHashMap41));
        LinkedHashMap linkedHashMap42 = new LinkedHashMap();
        linkedHashMap42.put("actionID", new CommandParameterInfo("actionID", cls, cls));
        linkedHashMap42.put("invokeID", new CommandParameterInfo("invokeID", cls3, cls4));
        linkedHashMap42.put(v.h.f6266b, new CommandParameterInfo(v.h.f6266b, cls4, cls4));
        linkedHashMap30.put("disableActionWithDuration", new InteractionInfo(new h6(), new b9(), linkedHashMap42));
        hashMap.put("actions", linkedHashMap30);
        hashMap.put("basicInformation", new LinkedHashMap());
        LinkedHashMap linkedHashMap43 = new LinkedHashMap();
        LinkedHashMap linkedHashMap44 = new LinkedHashMap();
        linkedHashMap44.put("vendorId", new CommandParameterInfo("vendorId", cls, cls));
        linkedHashMap44.put("productId", new CommandParameterInfo("productId", cls, cls));
        linkedHashMap44.put("softwareVersion", new CommandParameterInfo("softwareVersion", cls4, cls4));
        linkedHashMap44.put("protocolsSupported", new CommandParameterInfo("protocolsSupported", ArrayList.class, Object.class));
        linkedHashMap44.put("hardwareVersion", new CommandParameterInfo("hardwareVersion", cls3, cls));
        linkedHashMap44.put("location", new CommandParameterInfo("location", cls3, cls2));
        Class<Boolean> cls5 = Boolean.class;
        linkedHashMap44.put("requestorCanConsent", new CommandParameterInfo("requestorCanConsent", cls3, cls5));
        Class<byte[]> cls6 = byte[].class;
        linkedHashMap44.put("metadataForProvider", new CommandParameterInfo("metadataForProvider", cls3, cls6));
        linkedHashMap43.put("queryImage", new InteractionInfo(new i6(), new j6(), linkedHashMap44));
        LinkedHashMap linkedHashMap45 = new LinkedHashMap();
        linkedHashMap45.put("updateToken", new CommandParameterInfo("updateToken", cls6, cls6));
        linkedHashMap45.put("newVersion", new CommandParameterInfo("newVersion", cls4, cls4));
        linkedHashMap43.put("applyUpdateRequest", new InteractionInfo(new k6(), new l6(), linkedHashMap45));
        LinkedHashMap linkedHashMap46 = new LinkedHashMap();
        linkedHashMap46.put("updateToken", new CommandParameterInfo("updateToken", cls6, cls6));
        linkedHashMap46.put("softwareVersion", new CommandParameterInfo("softwareVersion", cls4, cls4));
        linkedHashMap43.put("notifyUpdateApplied", new InteractionInfo(new m6(), new b9(), linkedHashMap46));
        hashMap.put("otaSoftwareUpdateProvider", linkedHashMap43);
        LinkedHashMap linkedHashMap47 = new LinkedHashMap();
        LinkedHashMap linkedHashMap48 = new LinkedHashMap();
        linkedHashMap48.put("providerNodeId", new CommandParameterInfo("providerNodeId", cls4, cls4));
        linkedHashMap48.put("vendorId", new CommandParameterInfo("vendorId", cls, cls));
        linkedHashMap48.put("announcementReason", new CommandParameterInfo("announcementReason", cls, cls));
        linkedHashMap48.put("metadataForNode", new CommandParameterInfo("metadataForNode", cls3, cls6));
        linkedHashMap48.put("endpoint", new CommandParameterInfo("endpoint", cls, cls));
        linkedHashMap47.put("announceOtaProvider", new InteractionInfo(new n6(), new b9(), linkedHashMap48));
        hashMap.put("otaSoftwareUpdateRequestor", linkedHashMap47);
        hashMap.put("localizationConfiguration", new LinkedHashMap());
        hashMap.put("timeFormatLocalization", new LinkedHashMap());
        hashMap.put("unitLocalization", new LinkedHashMap());
        hashMap.put("powerSourceConfiguration", new LinkedHashMap());
        hashMap.put("powerSource", new LinkedHashMap());
        LinkedHashMap linkedHashMap49 = new LinkedHashMap();
        LinkedHashMap linkedHashMap50 = new LinkedHashMap();
        linkedHashMap50.put("expiryLengthSeconds", new CommandParameterInfo("expiryLengthSeconds", cls, cls));
        linkedHashMap50.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls4, cls4));
        linkedHashMap49.put("armFailSafe", new InteractionInfo(new p6(), new q6(), linkedHashMap50));
        LinkedHashMap linkedHashMap51 = new LinkedHashMap();
        linkedHashMap51.put("newRegulatoryConfig", new CommandParameterInfo("newRegulatoryConfig", cls, cls));
        linkedHashMap51.put("countryCode", new CommandParameterInfo("countryCode", cls2, cls2));
        linkedHashMap51.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls4, cls4));
        linkedHashMap49.put("setRegulatoryConfig", new InteractionInfo(new s6(), new t6(), linkedHashMap51));
        linkedHashMap49.put("commissioningComplete", new InteractionInfo(new u6(), new v6(), new LinkedHashMap()));
        hashMap.put("generalCommissioning", linkedHashMap49);
        LinkedHashMap linkedHashMap52 = new LinkedHashMap();
        LinkedHashMap linkedHashMap53 = new LinkedHashMap();
        linkedHashMap53.put(SmartBulb.KEY_SSID, new CommandParameterInfo(SmartBulb.KEY_SSID, cls3, cls6));
        linkedHashMap53.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("scanNetworks", new InteractionInfo(new w6(), new x6(), linkedHashMap53));
        LinkedHashMap linkedHashMap54 = new LinkedHashMap();
        linkedHashMap54.put(SmartBulb.KEY_SSID, new CommandParameterInfo(SmartBulb.KEY_SSID, cls6, cls6));
        linkedHashMap54.put("credentials", new CommandParameterInfo("credentials", cls6, cls6));
        linkedHashMap54.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("addOrUpdateWiFiNetwork", new InteractionInfo(new y6(), new r8(), linkedHashMap54));
        LinkedHashMap linkedHashMap55 = new LinkedHashMap();
        linkedHashMap55.put("operationalDataset", new CommandParameterInfo("operationalDataset", cls6, cls6));
        linkedHashMap55.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("addOrUpdateThreadNetwork", new InteractionInfo(new q8(), new r8(), linkedHashMap55));
        LinkedHashMap linkedHashMap56 = new LinkedHashMap();
        linkedHashMap56.put("networkID", new CommandParameterInfo("networkID", cls6, cls6));
        linkedHashMap56.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("removeNetwork", new InteractionInfo(new s8(), new r8(), linkedHashMap56));
        LinkedHashMap linkedHashMap57 = new LinkedHashMap();
        linkedHashMap57.put("networkID", new CommandParameterInfo("networkID", cls6, cls6));
        linkedHashMap57.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("connectNetwork", new InteractionInfo(new t8(), new v8(), linkedHashMap57));
        LinkedHashMap linkedHashMap58 = new LinkedHashMap();
        linkedHashMap58.put("networkID", new CommandParameterInfo("networkID", cls6, cls6));
        linkedHashMap58.put("networkIndex", new CommandParameterInfo("networkIndex", cls, cls));
        linkedHashMap58.put("breadcrumb", new CommandParameterInfo("breadcrumb", cls3, cls4));
        linkedHashMap52.put("reorderNetwork", new InteractionInfo(new w8(), new r8(), linkedHashMap58));
        hashMap.put("networkCommissioning", linkedHashMap52);
        LinkedHashMap linkedHashMap59 = new LinkedHashMap();
        LinkedHashMap linkedHashMap60 = new LinkedHashMap();
        linkedHashMap60.put("intent", new CommandParameterInfo("intent", cls, cls));
        linkedHashMap60.put("requestedProtocol", new CommandParameterInfo("requestedProtocol", cls, cls));
        linkedHashMap60.put("transferFileDesignator", new CommandParameterInfo("transferFileDesignator", cls6, cls6));
        linkedHashMap59.put("retrieveLogsRequest", new InteractionInfo(new x8(), new y8(), linkedHashMap60));
        hashMap.put("diagnosticLogs", linkedHashMap59);
        LinkedHashMap linkedHashMap61 = new LinkedHashMap();
        LinkedHashMap linkedHashMap62 = new LinkedHashMap();
        linkedHashMap62.put("enableKey", new CommandParameterInfo("enableKey", cls6, cls6));
        linkedHashMap62.put("eventTrigger", new CommandParameterInfo("eventTrigger", cls4, cls4));
        linkedHashMap61.put("testEventTrigger", new InteractionInfo(new a9(), new b9(), linkedHashMap62));
        hashMap.put("generalDiagnostics", linkedHashMap61);
        LinkedHashMap linkedHashMap63 = new LinkedHashMap();
        linkedHashMap63.put("resetWatermarks", new InteractionInfo(new c9(), new b9(), new LinkedHashMap()));
        hashMap.put("softwareDiagnostics", linkedHashMap63);
        LinkedHashMap linkedHashMap64 = new LinkedHashMap();
        linkedHashMap64.put("resetCounts", new InteractionInfo(new d9(), new b9(), new LinkedHashMap()));
        hashMap.put("threadNetworkDiagnostics", linkedHashMap64);
        LinkedHashMap linkedHashMap65 = new LinkedHashMap();
        linkedHashMap65.put("resetCounts", new InteractionInfo(new e9(), new b9(), new LinkedHashMap()));
        hashMap.put("wiFiNetworkDiagnostics", linkedHashMap65);
        LinkedHashMap linkedHashMap66 = new LinkedHashMap();
        linkedHashMap66.put("resetCounts", new InteractionInfo(new g9(), new b9(), new LinkedHashMap()));
        hashMap.put("ethernetNetworkDiagnostics", linkedHashMap66);
        hashMap.put("bridgedDeviceBasic", new LinkedHashMap());
        hashMap.put(IoTOnboardingDeviceModel.IotCategory.SWITCH, new LinkedHashMap());
        LinkedHashMap linkedHashMap67 = new LinkedHashMap();
        LinkedHashMap linkedHashMap68 = new LinkedHashMap();
        linkedHashMap68.put("commissioningTimeout", new CommandParameterInfo("commissioningTimeout", cls, cls));
        linkedHashMap68.put("PAKEVerifier", new CommandParameterInfo("PAKEVerifier", cls6, cls6));
        linkedHashMap68.put(ConfigurationManager.kConfigKey_SetupDiscriminator, new CommandParameterInfo(ConfigurationManager.kConfigKey_SetupDiscriminator, cls, cls));
        linkedHashMap68.put("iterations", new CommandParameterInfo("iterations", cls4, cls4));
        linkedHashMap68.put(ConfigurationManager.kConfigKey_Spake2pSalt, new CommandParameterInfo(ConfigurationManager.kConfigKey_Spake2pSalt, cls6, cls6));
        linkedHashMap67.put("openCommissioningWindow", new InteractionInfo(new i9(), new b9(), linkedHashMap68));
        LinkedHashMap linkedHashMap69 = new LinkedHashMap();
        linkedHashMap69.put("commissioningTimeout", new CommandParameterInfo("commissioningTimeout", cls, cls));
        linkedHashMap67.put("openBasicCommissioningWindow", new InteractionInfo(new j9(), new b9(), linkedHashMap69));
        linkedHashMap67.put("revokeCommissioning", new InteractionInfo(new k9(), new b9(), new LinkedHashMap()));
        hashMap.put("administratorCommissioning", linkedHashMap67);
        LinkedHashMap linkedHashMap70 = new LinkedHashMap();
        LinkedHashMap linkedHashMap71 = new LinkedHashMap();
        linkedHashMap71.put("attestationNonce", new CommandParameterInfo("attestationNonce", cls6, cls6));
        linkedHashMap70.put("attestationRequest", new InteractionInfo(new l9(), new m9(), linkedHashMap71));
        LinkedHashMap linkedHashMap72 = new LinkedHashMap();
        linkedHashMap72.put("certificateType", new CommandParameterInfo("certificateType", cls, cls));
        linkedHashMap70.put("certificateChainRequest", new InteractionInfo(new n9(), new o9(), linkedHashMap72));
        LinkedHashMap linkedHashMap73 = new LinkedHashMap();
        linkedHashMap73.put("CSRNonce", new CommandParameterInfo("CSRNonce", cls6, cls6));
        linkedHashMap73.put("isForUpdateNOC", new CommandParameterInfo("isForUpdateNOC", cls3, cls5));
        linkedHashMap70.put("CSRRequest", new InteractionInfo(new r9(), new s9(), linkedHashMap73));
        LinkedHashMap linkedHashMap74 = new LinkedHashMap();
        linkedHashMap74.put("NOCValue", new CommandParameterInfo("NOCValue", cls6, cls6));
        linkedHashMap74.put("ICACValue", new CommandParameterInfo("ICACValue", cls3, cls6));
        linkedHashMap74.put("IPKValue", new CommandParameterInfo("IPKValue", cls6, cls6));
        linkedHashMap74.put("caseAdminSubject", new CommandParameterInfo("caseAdminSubject", cls4, cls4));
        linkedHashMap74.put("adminVendorId", new CommandParameterInfo("adminVendorId", cls, cls));
        linkedHashMap70.put("addNOC", new InteractionInfo(new t9(), new u9(), linkedHashMap74));
        LinkedHashMap linkedHashMap75 = new LinkedHashMap();
        linkedHashMap75.put("NOCValue", new CommandParameterInfo("NOCValue", cls6, cls6));
        linkedHashMap75.put("ICACValue", new CommandParameterInfo("ICACValue", cls3, cls6));
        linkedHashMap70.put("updateNOC", new InteractionInfo(new v9(), new u9(), linkedHashMap75));
        LinkedHashMap linkedHashMap76 = new LinkedHashMap();
        linkedHashMap76.put("label", new CommandParameterInfo("label", cls2, cls2));
        linkedHashMap70.put("updateFabricLabel", new InteractionInfo(new w9(), new u9(), linkedHashMap76));
        LinkedHashMap linkedHashMap77 = new LinkedHashMap();
        linkedHashMap77.put("fabricIndex", new CommandParameterInfo("fabricIndex", cls, cls));
        linkedHashMap70.put("removeFabric", new InteractionInfo(new x9(), new u9(), linkedHashMap77));
        LinkedHashMap linkedHashMap78 = new LinkedHashMap();
        linkedHashMap78.put("rootCertificate", new CommandParameterInfo("rootCertificate", cls6, cls6));
        linkedHashMap70.put("addTrustedRootCertificate", new InteractionInfo(new y9(), new b9(), linkedHashMap78));
        hashMap.put("operationalCredentials", linkedHashMap70);
        LinkedHashMap linkedHashMap79 = new LinkedHashMap();
        linkedHashMap79.put("keySetWrite", new InteractionInfo(new z9(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap80 = new LinkedHashMap();
        linkedHashMap80.put("groupKeySetID", new CommandParameterInfo("groupKeySetID", cls, cls));
        linkedHashMap79.put("keySetRead", new InteractionInfo(new aa(), new b(), linkedHashMap80));
        LinkedHashMap linkedHashMap81 = new LinkedHashMap();
        linkedHashMap81.put("groupKeySetID", new CommandParameterInfo("groupKeySetID", cls, cls));
        linkedHashMap79.put("keySetRemove", new InteractionInfo(new c(), new b9(), linkedHashMap81));
        LinkedHashMap linkedHashMap82 = new LinkedHashMap();
        linkedHashMap82.put("groupKeySetIDs", new CommandParameterInfo("groupKeySetIDs", ArrayList.class, Object.class));
        linkedHashMap79.put("keySetReadAllIndices", new InteractionInfo(new d(), new e(), linkedHashMap82));
        hashMap.put("groupKeyManagement", linkedHashMap79);
        hashMap.put("fixedLabel", new LinkedHashMap());
        hashMap.put("userLabel", new LinkedHashMap());
        hashMap.put("booleanState", new LinkedHashMap());
        LinkedHashMap linkedHashMap83 = new LinkedHashMap();
        LinkedHashMap linkedHashMap84 = new LinkedHashMap();
        linkedHashMap84.put("newMode", new CommandParameterInfo("newMode", cls, cls));
        linkedHashMap83.put("changeToMode", new InteractionInfo(new g(), new b9(), linkedHashMap84));
        hashMap.put("modeSelect", linkedHashMap83);
        LinkedHashMap linkedHashMap85 = new LinkedHashMap();
        LinkedHashMap linkedHashMap86 = new LinkedHashMap();
        linkedHashMap86.put("pinCode", new CommandParameterInfo("pinCode", cls3, cls6));
        linkedHashMap85.put("lockDoor", new InteractionInfo(new h(), new b9(), linkedHashMap86));
        LinkedHashMap linkedHashMap87 = new LinkedHashMap();
        linkedHashMap87.put("pinCode", new CommandParameterInfo("pinCode", cls3, cls6));
        linkedHashMap85.put("unlockDoor", new InteractionInfo(new i(), new b9(), linkedHashMap87));
        LinkedHashMap linkedHashMap88 = new LinkedHashMap();
        linkedHashMap88.put(RtspHeaders.Values.TIMEOUT, new CommandParameterInfo(RtspHeaders.Values.TIMEOUT, cls, cls));
        linkedHashMap88.put("pinCode", new CommandParameterInfo("pinCode", cls3, cls6));
        linkedHashMap85.put("unlockWithTimeout", new InteractionInfo(new j(), new b9(), linkedHashMap88));
        LinkedHashMap linkedHashMap89 = new LinkedHashMap();
        linkedHashMap89.put("weekDayIndex", new CommandParameterInfo("weekDayIndex", cls, cls));
        linkedHashMap89.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap89.put("daysMask", new CommandParameterInfo("daysMask", cls, cls));
        linkedHashMap89.put("startHour", new CommandParameterInfo("startHour", cls, cls));
        linkedHashMap89.put("startMinute", new CommandParameterInfo("startMinute", cls, cls));
        linkedHashMap89.put("endHour", new CommandParameterInfo("endHour", cls, cls));
        linkedHashMap89.put("endMinute", new CommandParameterInfo("endMinute", cls, cls));
        linkedHashMap85.put("setWeekDaySchedule", new InteractionInfo(new k(), new b9(), linkedHashMap89));
        LinkedHashMap linkedHashMap90 = new LinkedHashMap();
        linkedHashMap90.put("weekDayIndex", new CommandParameterInfo("weekDayIndex", cls, cls));
        linkedHashMap90.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("getWeekDaySchedule", new InteractionInfo(new m(), new n(), linkedHashMap90));
        LinkedHashMap linkedHashMap91 = new LinkedHashMap();
        linkedHashMap91.put("weekDayIndex", new CommandParameterInfo("weekDayIndex", cls, cls));
        linkedHashMap91.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("clearWeekDaySchedule", new InteractionInfo(new o(), new b9(), linkedHashMap91));
        LinkedHashMap linkedHashMap92 = new LinkedHashMap();
        linkedHashMap92.put("yearDayIndex", new CommandParameterInfo("yearDayIndex", cls, cls));
        linkedHashMap92.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap92.put("localStartTime", new CommandParameterInfo("localStartTime", cls4, cls4));
        linkedHashMap92.put("localEndTime", new CommandParameterInfo("localEndTime", cls4, cls4));
        linkedHashMap85.put("setYearDaySchedule", new InteractionInfo(new p(), new b9(), linkedHashMap92));
        LinkedHashMap linkedHashMap93 = new LinkedHashMap();
        linkedHashMap93.put("yearDayIndex", new CommandParameterInfo("yearDayIndex", cls, cls));
        linkedHashMap93.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("getYearDaySchedule", new InteractionInfo(new q(), new r(), linkedHashMap93));
        LinkedHashMap linkedHashMap94 = new LinkedHashMap();
        linkedHashMap94.put("yearDayIndex", new CommandParameterInfo("yearDayIndex", cls, cls));
        linkedHashMap94.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("clearYearDaySchedule", new InteractionInfo(new s(), new b9(), linkedHashMap94));
        LinkedHashMap linkedHashMap95 = new LinkedHashMap();
        linkedHashMap95.put("holidayIndex", new CommandParameterInfo("holidayIndex", cls, cls));
        linkedHashMap95.put("localStartTime", new CommandParameterInfo("localStartTime", cls4, cls4));
        linkedHashMap95.put("localEndTime", new CommandParameterInfo("localEndTime", cls4, cls4));
        linkedHashMap95.put("operatingMode", new CommandParameterInfo("operatingMode", cls, cls));
        linkedHashMap85.put("setHolidaySchedule", new InteractionInfo(new u(), new b9(), linkedHashMap95));
        LinkedHashMap linkedHashMap96 = new LinkedHashMap();
        linkedHashMap96.put("holidayIndex", new CommandParameterInfo("holidayIndex", cls, cls));
        linkedHashMap85.put("getHolidaySchedule", new InteractionInfo(new v(), new x(), linkedHashMap96));
        LinkedHashMap linkedHashMap97 = new LinkedHashMap();
        linkedHashMap97.put("holidayIndex", new CommandParameterInfo("holidayIndex", cls, cls));
        linkedHashMap85.put("clearHolidaySchedule", new InteractionInfo(new y(), new b9(), linkedHashMap97));
        LinkedHashMap linkedHashMap98 = new LinkedHashMap();
        linkedHashMap98.put("operationType", new CommandParameterInfo("operationType", cls, cls));
        linkedHashMap98.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap98.put("userName", new CommandParameterInfo("userName", cls2, cls2));
        linkedHashMap98.put("userUniqueId", new CommandParameterInfo("userUniqueId", cls4, cls4));
        linkedHashMap98.put("userStatus", new CommandParameterInfo("userStatus", cls, cls));
        linkedHashMap98.put("userType", new CommandParameterInfo("userType", cls, cls));
        linkedHashMap98.put("credentialRule", new CommandParameterInfo("credentialRule", cls, cls));
        linkedHashMap85.put("setUser", new InteractionInfo(new z(), new b9(), linkedHashMap98));
        LinkedHashMap linkedHashMap99 = new LinkedHashMap();
        linkedHashMap99.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("getUser", new InteractionInfo(new a0(), new b0(), linkedHashMap99));
        LinkedHashMap linkedHashMap100 = new LinkedHashMap();
        linkedHashMap100.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap85.put("clearUser", new InteractionInfo(new d0(), new b9(), linkedHashMap100));
        LinkedHashMap linkedHashMap101 = new LinkedHashMap();
        linkedHashMap101.put("operationType", new CommandParameterInfo("operationType", cls, cls));
        linkedHashMap101.put("credentialData", new CommandParameterInfo("credentialData", cls6, cls6));
        linkedHashMap101.put("userIndex", new CommandParameterInfo("userIndex", cls, cls));
        linkedHashMap101.put("userStatus", new CommandParameterInfo("userStatus", cls, cls));
        linkedHashMap101.put("userType", new CommandParameterInfo("userType", cls, cls));
        linkedHashMap85.put("setCredential", new InteractionInfo(new e0(), new f0(), linkedHashMap101));
        linkedHashMap85.put("getCredentialStatus", new InteractionInfo(new g0(), new i0(), new LinkedHashMap()));
        linkedHashMap85.put("clearCredential", new InteractionInfo(new j0(), new b9(), new LinkedHashMap()));
        hashMap.put("doorLock", linkedHashMap85);
        LinkedHashMap linkedHashMap102 = new LinkedHashMap();
        linkedHashMap102.put("upOrOpen", new InteractionInfo(new k0(), new b9(), new LinkedHashMap()));
        linkedHashMap102.put("downOrClose", new InteractionInfo(new m0(), new b9(), new LinkedHashMap()));
        linkedHashMap102.put("stopMotion", new InteractionInfo(new n0(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap103 = new LinkedHashMap();
        linkedHashMap103.put("liftValue", new CommandParameterInfo("liftValue", cls, cls));
        linkedHashMap102.put("goToLiftValue", new InteractionInfo(new o0(), new b9(), linkedHashMap103));
        LinkedHashMap linkedHashMap104 = new LinkedHashMap();
        linkedHashMap104.put("liftPercent100thsValue", new CommandParameterInfo("liftPercent100thsValue", cls, cls));
        linkedHashMap102.put("goToLiftPercentage", new InteractionInfo(new p0(), new b9(), linkedHashMap104));
        LinkedHashMap linkedHashMap105 = new LinkedHashMap();
        linkedHashMap105.put("tiltValue", new CommandParameterInfo("tiltValue", cls, cls));
        linkedHashMap102.put("goToTiltValue", new InteractionInfo(new q0(), new b9(), linkedHashMap105));
        LinkedHashMap linkedHashMap106 = new LinkedHashMap();
        linkedHashMap106.put("tiltPercent100thsValue", new CommandParameterInfo("tiltPercent100thsValue", cls, cls));
        linkedHashMap102.put("goToTiltPercentage", new InteractionInfo(new t0(), new b9(), linkedHashMap106));
        hashMap.put("windowCovering", linkedHashMap102);
        LinkedHashMap linkedHashMap107 = new LinkedHashMap();
        LinkedHashMap linkedHashMap108 = new LinkedHashMap();
        linkedHashMap108.put("percentOpen", new CommandParameterInfo("percentOpen", cls, cls));
        linkedHashMap107.put("barrierControlGoToPercent", new InteractionInfo(new u0(), new b9(), linkedHashMap108));
        linkedHashMap107.put("barrierControlStop", new InteractionInfo(new v0(), new b9(), new LinkedHashMap()));
        hashMap.put("barrierControl", linkedHashMap107);
        hashMap.put("pumpConfigurationAndControl", new LinkedHashMap());
        LinkedHashMap linkedHashMap109 = new LinkedHashMap();
        LinkedHashMap linkedHashMap110 = new LinkedHashMap();
        linkedHashMap110.put("mode", new CommandParameterInfo("mode", cls, cls));
        linkedHashMap110.put("amount", new CommandParameterInfo("amount", cls, cls));
        linkedHashMap109.put("setpointRaiseLower", new InteractionInfo(new w0(), new b9(), linkedHashMap110));
        LinkedHashMap linkedHashMap111 = new LinkedHashMap();
        linkedHashMap111.put("numberOfTransitionsForSequence", new CommandParameterInfo("numberOfTransitionsForSequence", cls, cls));
        linkedHashMap111.put("dayOfWeekForSequence", new CommandParameterInfo("dayOfWeekForSequence", cls, cls));
        linkedHashMap111.put("modeForSequence", new CommandParameterInfo("modeForSequence", cls, cls));
        linkedHashMap109.put("setWeeklySchedule", new InteractionInfo(new x0(), new b9(), linkedHashMap111));
        LinkedHashMap linkedHashMap112 = new LinkedHashMap();
        linkedHashMap112.put("daysToReturn", new CommandParameterInfo("daysToReturn", cls, cls));
        linkedHashMap112.put("modeToReturn", new CommandParameterInfo("modeToReturn", cls, cls));
        linkedHashMap109.put("getWeeklySchedule", new InteractionInfo(new z0(), new a1(), linkedHashMap112));
        linkedHashMap109.put("clearWeeklySchedule", new InteractionInfo(new b1(), new b9(), new LinkedHashMap()));
        hashMap.put("thermostat", linkedHashMap109);
        hashMap.put("fanControl", new LinkedHashMap());
        hashMap.put("thermostatUserInterfaceConfiguration", new LinkedHashMap());
        LinkedHashMap linkedHashMap113 = new LinkedHashMap();
        LinkedHashMap linkedHashMap114 = new LinkedHashMap();
        linkedHashMap114.put("hue", new CommandParameterInfo("hue", cls, cls));
        linkedHashMap114.put("direction", new CommandParameterInfo("direction", cls, cls));
        linkedHashMap114.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap114.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap114.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveToHue", new InteractionInfo(new c1(), new b9(), linkedHashMap114));
        LinkedHashMap linkedHashMap115 = new LinkedHashMap();
        String str = "moveMode";
        linkedHashMap115.put(str, new CommandParameterInfo(str, cls, cls));
        String str2 = "rate";
        linkedHashMap115.put(str2, new CommandParameterInfo(str2, cls, cls));
        linkedHashMap115.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap115.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        Class<byte[]> cls7 = cls6;
        linkedHashMap113.put("moveHue", new InteractionInfo(new e1(), new b9(), linkedHashMap115));
        LinkedHashMap linkedHashMap116 = new LinkedHashMap();
        String str3 = "stepMode";
        linkedHashMap116.put(str3, new CommandParameterInfo(str3, cls, cls));
        String str4 = "stepSize";
        linkedHashMap116.put(str4, new CommandParameterInfo(str4, cls, cls));
        linkedHashMap116.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap116.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap116.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("stepHue", new InteractionInfo(new f1(), new b9(), linkedHashMap116));
        LinkedHashMap linkedHashMap117 = new LinkedHashMap();
        linkedHashMap117.put("saturation", new CommandParameterInfo("saturation", cls, cls));
        linkedHashMap117.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap117.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap117.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveToSaturation", new InteractionInfo(new h1(), new b9(), linkedHashMap117));
        LinkedHashMap linkedHashMap118 = new LinkedHashMap();
        linkedHashMap118.put(str, new CommandParameterInfo(str, cls, cls));
        linkedHashMap118.put(str2, new CommandParameterInfo(str2, cls, cls));
        linkedHashMap118.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap118.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveSaturation", new InteractionInfo(new i1(), new b9(), linkedHashMap118));
        LinkedHashMap linkedHashMap119 = new LinkedHashMap();
        linkedHashMap119.put(str3, new CommandParameterInfo(str3, cls, cls));
        linkedHashMap119.put(str4, new CommandParameterInfo(str4, cls, cls));
        linkedHashMap119.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap119.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap119.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("stepSaturation", new InteractionInfo(new j1(), new b9(), linkedHashMap119));
        LinkedHashMap linkedHashMap120 = new LinkedHashMap();
        linkedHashMap120.put("hue", new CommandParameterInfo("hue", cls, cls));
        linkedHashMap120.put("saturation", new CommandParameterInfo("saturation", cls, cls));
        linkedHashMap120.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap120.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap120.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveToHueAndSaturation", new InteractionInfo(new k1(), new b9(), linkedHashMap120));
        LinkedHashMap linkedHashMap121 = new LinkedHashMap();
        linkedHashMap121.put("colorX", new CommandParameterInfo("colorX", cls, cls));
        linkedHashMap121.put("colorY", new CommandParameterInfo("colorY", cls, cls));
        linkedHashMap121.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap121.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap121.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveToColor", new InteractionInfo(new l1(), new b9(), linkedHashMap121));
        LinkedHashMap linkedHashMap122 = new LinkedHashMap();
        linkedHashMap122.put("rateX", new CommandParameterInfo("rateX", cls, cls));
        linkedHashMap122.put("rateY", new CommandParameterInfo("rateY", cls, cls));
        linkedHashMap122.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap122.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveColor", new InteractionInfo(new n1(), new b9(), linkedHashMap122));
        LinkedHashMap linkedHashMap123 = new LinkedHashMap();
        linkedHashMap123.put("stepX", new CommandParameterInfo("stepX", cls, cls));
        linkedHashMap123.put("stepY", new CommandParameterInfo("stepY", cls, cls));
        linkedHashMap123.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap123.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap123.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("stepColor", new InteractionInfo(new p1(), new b9(), linkedHashMap123));
        LinkedHashMap linkedHashMap124 = new LinkedHashMap();
        linkedHashMap124.put("colorTemperature", new CommandParameterInfo("colorTemperature", cls, cls));
        linkedHashMap124.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap124.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap124.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveToColorTemperature", new InteractionInfo(new q1(), new b9(), linkedHashMap124));
        LinkedHashMap linkedHashMap125 = new LinkedHashMap();
        linkedHashMap125.put("enhancedHue", new CommandParameterInfo("enhancedHue", cls, cls));
        linkedHashMap125.put("direction", new CommandParameterInfo("direction", cls, cls));
        linkedHashMap125.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap125.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap125.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("enhancedMoveToHue", new InteractionInfo(new r1(), new b9(), linkedHashMap125));
        LinkedHashMap linkedHashMap126 = new LinkedHashMap();
        linkedHashMap126.put(str, new CommandParameterInfo(str, cls, cls));
        linkedHashMap126.put(str2, new CommandParameterInfo(str2, cls, cls));
        linkedHashMap126.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap126.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("enhancedMoveHue", new InteractionInfo(new s1(), new b9(), linkedHashMap126));
        LinkedHashMap linkedHashMap127 = new LinkedHashMap();
        linkedHashMap127.put(str3, new CommandParameterInfo(str3, cls, cls));
        linkedHashMap127.put(str4, new CommandParameterInfo(str4, cls, cls));
        linkedHashMap127.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap127.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap127.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("enhancedStepHue", new InteractionInfo(new u1(), new b9(), linkedHashMap127));
        LinkedHashMap linkedHashMap128 = new LinkedHashMap();
        linkedHashMap128.put("enhancedHue", new CommandParameterInfo("enhancedHue", cls, cls));
        linkedHashMap128.put("saturation", new CommandParameterInfo("saturation", cls, cls));
        linkedHashMap128.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap128.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap128.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("enhancedMoveToHueAndSaturation", new InteractionInfo(new v1(), new b9(), linkedHashMap128));
        LinkedHashMap linkedHashMap129 = new LinkedHashMap();
        linkedHashMap129.put("updateFlags", new CommandParameterInfo("updateFlags", cls, cls));
        linkedHashMap129.put(h.f54092e, new CommandParameterInfo(h.f54092e, cls, cls));
        linkedHashMap129.put("direction", new CommandParameterInfo("direction", cls, cls));
        linkedHashMap129.put("time", new CommandParameterInfo("time", cls, cls));
        linkedHashMap129.put("startHue", new CommandParameterInfo("startHue", cls, cls));
        linkedHashMap129.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap129.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("colorLoopSet", new InteractionInfo(new w1(), new b9(), linkedHashMap129));
        LinkedHashMap linkedHashMap130 = new LinkedHashMap();
        linkedHashMap130.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap130.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("stopMoveStep", new InteractionInfo(new x1(), new b9(), linkedHashMap130));
        LinkedHashMap linkedHashMap131 = new LinkedHashMap();
        linkedHashMap131.put(str, new CommandParameterInfo(str, cls, cls));
        linkedHashMap131.put(str2, new CommandParameterInfo(str2, cls, cls));
        linkedHashMap131.put("colorTemperatureMinimumMireds", new CommandParameterInfo("colorTemperatureMinimumMireds", cls, cls));
        linkedHashMap131.put("colorTemperatureMaximumMireds", new CommandParameterInfo("colorTemperatureMaximumMireds", cls, cls));
        linkedHashMap131.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap131.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("moveColorTemperature", new InteractionInfo(new y1(), new b9(), linkedHashMap131));
        LinkedHashMap linkedHashMap132 = new LinkedHashMap();
        linkedHashMap132.put(str3, new CommandParameterInfo(str3, cls, cls));
        linkedHashMap132.put(str4, new CommandParameterInfo(str4, cls, cls));
        linkedHashMap132.put("transitionTime", new CommandParameterInfo("transitionTime", cls, cls));
        linkedHashMap132.put("colorTemperatureMinimumMireds", new CommandParameterInfo("colorTemperatureMinimumMireds", cls, cls));
        linkedHashMap132.put("colorTemperatureMaximumMireds", new CommandParameterInfo("colorTemperatureMaximumMireds", cls, cls));
        linkedHashMap132.put("optionsMask", new CommandParameterInfo("optionsMask", cls, cls));
        linkedHashMap132.put("optionsOverride", new CommandParameterInfo("optionsOverride", cls, cls));
        linkedHashMap113.put("stepColorTemperature", new InteractionInfo(new b2(), new b9(), linkedHashMap132));
        hashMap.put("colorControl", linkedHashMap113);
        hashMap.put("ballastConfiguration", new LinkedHashMap());
        hashMap.put("illuminanceMeasurement", new LinkedHashMap());
        hashMap.put("temperatureMeasurement", new LinkedHashMap());
        hashMap.put("pressureMeasurement", new LinkedHashMap());
        hashMap.put("flowMeasurement", new LinkedHashMap());
        hashMap.put("relativeHumidityMeasurement", new LinkedHashMap());
        hashMap.put("occupancySensing", new LinkedHashMap());
        hashMap.put("wakeOnLan", new LinkedHashMap());
        LinkedHashMap linkedHashMap133 = new LinkedHashMap();
        LinkedHashMap linkedHashMap134 = new LinkedHashMap();
        linkedHashMap134.put("match", new CommandParameterInfo("match", cls2, cls2));
        linkedHashMap133.put("changeChannel", new InteractionInfo(new c2(), new d2(), linkedHashMap134));
        LinkedHashMap linkedHashMap135 = new LinkedHashMap();
        linkedHashMap135.put("majorNumber", new CommandParameterInfo("majorNumber", cls, cls));
        linkedHashMap135.put("minorNumber", new CommandParameterInfo("minorNumber", cls, cls));
        linkedHashMap133.put("changeChannelByNumber", new InteractionInfo(new e2(), new b9(), linkedHashMap135));
        LinkedHashMap linkedHashMap136 = new LinkedHashMap();
        linkedHashMap136.put("count", new CommandParameterInfo("count", cls, cls));
        linkedHashMap133.put("skipChannel", new InteractionInfo(new f2(), new b9(), linkedHashMap136));
        hashMap.put("channel", linkedHashMap133);
        LinkedHashMap linkedHashMap137 = new LinkedHashMap();
        LinkedHashMap linkedHashMap138 = new LinkedHashMap();
        linkedHashMap138.put(v.a.M, new CommandParameterInfo(v.a.M, cls, cls));
        linkedHashMap138.put("data", new CommandParameterInfo("data", cls3, cls2));
        linkedHashMap137.put("navigateTarget", new InteractionInfo(new g2(), new h2(), linkedHashMap138));
        hashMap.put("targetNavigator", linkedHashMap137);
        LinkedHashMap linkedHashMap139 = new LinkedHashMap();
        linkedHashMap139.put("play", new InteractionInfo(new j2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("pause", new InteractionInfo(new m2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("stopPlayback", new InteractionInfo(new n2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("startOver", new InteractionInfo(new o2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("previous", new InteractionInfo(new p2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("next", new InteractionInfo(new r2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("rewind", new InteractionInfo(new s2(), new l2(), new LinkedHashMap()));
        linkedHashMap139.put("fastForward", new InteractionInfo(new t2(), new l2(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap140 = new LinkedHashMap();
        Class<Long> cls8 = cls4;
        linkedHashMap140.put("deltaPositionMilliseconds", new CommandParameterInfo("deltaPositionMilliseconds", cls8, cls8));
        linkedHashMap139.put("skipForward", new InteractionInfo(new u2(), new l2(), linkedHashMap140));
        LinkedHashMap linkedHashMap141 = new LinkedHashMap();
        linkedHashMap141.put("deltaPositionMilliseconds", new CommandParameterInfo("deltaPositionMilliseconds", cls8, cls8));
        linkedHashMap139.put("skipBackward", new InteractionInfo(new w2(), new l2(), linkedHashMap141));
        LinkedHashMap linkedHashMap142 = new LinkedHashMap();
        linkedHashMap142.put("position", new CommandParameterInfo("position", cls8, cls8));
        linkedHashMap139.put("seek", new InteractionInfo(new x2(), new l2(), linkedHashMap142));
        hashMap.put("mediaPlayback", linkedHashMap139);
        LinkedHashMap linkedHashMap143 = new LinkedHashMap();
        LinkedHashMap linkedHashMap144 = new LinkedHashMap();
        linkedHashMap144.put("index", new CommandParameterInfo("index", cls, cls));
        linkedHashMap143.put("selectInput", new InteractionInfo(new y2(), new b9(), linkedHashMap144));
        linkedHashMap143.put("showInputStatus", new InteractionInfo(new z2(), new b9(), new LinkedHashMap()));
        linkedHashMap143.put("hideInputStatus", new InteractionInfo(new a3(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap145 = new LinkedHashMap();
        linkedHashMap145.put("index", new CommandParameterInfo("index", cls, cls));
        linkedHashMap145.put("name", new CommandParameterInfo("name", cls2, cls2));
        linkedHashMap143.put("renameInput", new InteractionInfo(new b3(), new b9(), linkedHashMap145));
        hashMap.put("mediaInput", linkedHashMap143);
        LinkedHashMap linkedHashMap146 = new LinkedHashMap();
        linkedHashMap146.put("sleep", new InteractionInfo(new d3(), new b9(), new LinkedHashMap()));
        hashMap.put("lowPower", linkedHashMap146);
        LinkedHashMap linkedHashMap147 = new LinkedHashMap();
        LinkedHashMap linkedHashMap148 = new LinkedHashMap();
        linkedHashMap148.put("keyCode", new CommandParameterInfo("keyCode", cls, cls));
        linkedHashMap147.put("sendKey", new InteractionInfo(new e3(), new f3(), linkedHashMap148));
        hashMap.put("keypadInput", linkedHashMap147);
        LinkedHashMap linkedHashMap149 = new LinkedHashMap();
        LinkedHashMap linkedHashMap150 = new LinkedHashMap();
        Class<Boolean> cls9 = cls5;
        linkedHashMap150.put("autoPlay", new CommandParameterInfo("autoPlay", cls9, cls9));
        linkedHashMap150.put("data", new CommandParameterInfo("data", cls3, cls2));
        linkedHashMap149.put("launchContent", new InteractionInfo(new i3(), new j3(), linkedHashMap150));
        LinkedHashMap linkedHashMap151 = new LinkedHashMap();
        linkedHashMap151.put("contentURL", new CommandParameterInfo("contentURL", cls2, cls2));
        linkedHashMap151.put("displayString", new CommandParameterInfo("displayString", cls3, cls2));
        linkedHashMap149.put("launchURL", new InteractionInfo(new k3(), new j3(), linkedHashMap151));
        hashMap.put("contentLauncher", linkedHashMap149);
        LinkedHashMap linkedHashMap152 = new LinkedHashMap();
        LinkedHashMap linkedHashMap153 = new LinkedHashMap();
        linkedHashMap153.put("index", new CommandParameterInfo("index", cls, cls));
        linkedHashMap152.put("selectOutput", new InteractionInfo(new l3(), new b9(), linkedHashMap153));
        LinkedHashMap linkedHashMap154 = new LinkedHashMap();
        linkedHashMap154.put("index", new CommandParameterInfo("index", cls, cls));
        linkedHashMap154.put("name", new CommandParameterInfo("name", cls2, cls2));
        linkedHashMap152.put("renameOutput", new InteractionInfo(new o3(), new b9(), linkedHashMap154));
        hashMap.put("audioOutput", linkedHashMap152);
        LinkedHashMap linkedHashMap155 = new LinkedHashMap();
        LinkedHashMap linkedHashMap156 = new LinkedHashMap();
        linkedHashMap156.put("data", new CommandParameterInfo("data", cls3, cls7));
        linkedHashMap155.put("launchApp", new InteractionInfo(new p3(), new q3(), linkedHashMap156));
        linkedHashMap155.put("stopApp", new InteractionInfo(new r3(), new q3(), new LinkedHashMap()));
        linkedHashMap155.put("hideApp", new InteractionInfo(new t3(), new q3(), new LinkedHashMap()));
        hashMap.put("applicationLauncher", linkedHashMap155);
        hashMap.put("applicationBasic", new LinkedHashMap());
        LinkedHashMap linkedHashMap157 = new LinkedHashMap();
        LinkedHashMap linkedHashMap158 = new LinkedHashMap();
        linkedHashMap158.put("tempAccountIdentifier", new CommandParameterInfo("tempAccountIdentifier", cls2, cls2));
        linkedHashMap157.put("getSetupPIN", new InteractionInfo(new u3(), new v3(), linkedHashMap158));
        LinkedHashMap linkedHashMap159 = new LinkedHashMap();
        linkedHashMap159.put("tempAccountIdentifier", new CommandParameterInfo("tempAccountIdentifier", cls2, cls2));
        linkedHashMap159.put("setupPIN", new CommandParameterInfo("setupPIN", cls2, cls2));
        linkedHashMap157.put("login", new InteractionInfo(new x3(), new b9(), linkedHashMap159));
        linkedHashMap157.put(a.d.f49599f, new InteractionInfo(new y3(), new b9(), new LinkedHashMap()));
        hashMap.put("accountLogin", linkedHashMap157);
        hashMap.put("electricalMeasurement", new LinkedHashMap());
        LinkedHashMap linkedHashMap160 = new LinkedHashMap();
        linkedHashMap160.put("test", new InteractionInfo(new z3(), new b9(), new LinkedHashMap()));
        linkedHashMap160.put("testNotHandled", new InteractionInfo(new a4(), new b9(), new LinkedHashMap()));
        linkedHashMap160.put("testSpecific", new InteractionInfo(new b4(), new c4(), new LinkedHashMap()));
        linkedHashMap160.put("testUnknownCommand", new InteractionInfo(new e4(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap161 = new LinkedHashMap();
        linkedHashMap161.put("arg1", new CommandParameterInfo("arg1", cls, cls));
        linkedHashMap161.put("arg2", new CommandParameterInfo("arg2", cls, cls));
        linkedHashMap160.put("testAddArguments", new InteractionInfo(new f4(), new g4(), linkedHashMap161));
        linkedHashMap160.put("testStructArgumentRequest", new InteractionInfo(new h4(), new i4(), new LinkedHashMap()));
        linkedHashMap160.put("testNestedStructArgumentRequest", new InteractionInfo(new j4(), new i4(), new LinkedHashMap()));
        linkedHashMap160.put("testListStructArgumentRequest", new InteractionInfo(new k4(), new i4(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap162 = new LinkedHashMap();
        linkedHashMap162.put("arg1", new CommandParameterInfo("arg1", ArrayList.class, Object.class));
        linkedHashMap160.put("testListInt8UArgumentRequest", new InteractionInfo(new m4(), new i4(), linkedHashMap162));
        linkedHashMap160.put("testNestedStructListArgumentRequest", new InteractionInfo(new n4(), new i4(), new LinkedHashMap()));
        linkedHashMap160.put("testListNestedStructListArgumentRequest", new InteractionInfo(new p4(), new i4(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap163 = new LinkedHashMap();
        linkedHashMap163.put("arg1", new CommandParameterInfo("arg1", ArrayList.class, Object.class));
        linkedHashMap160.put("testListInt8UReverseRequest", new InteractionInfo(new q4(), new r4(), linkedHashMap163));
        LinkedHashMap linkedHashMap164 = new LinkedHashMap();
        linkedHashMap164.put("arg1", new CommandParameterInfo("arg1", cls, cls));
        linkedHashMap164.put("arg2", new CommandParameterInfo("arg2", cls, cls));
        linkedHashMap160.put("testEnumsRequest", new InteractionInfo(new s4(), new t4(), linkedHashMap164));
        LinkedHashMap linkedHashMap165 = new LinkedHashMap();
        linkedHashMap165.put("arg1", new CommandParameterInfo("arg1", cls3, cls));
        linkedHashMap160.put("testNullableOptionalRequest", new InteractionInfo(new u4(), new v4(), linkedHashMap165));
        linkedHashMap160.put("simpleStructEchoRequest", new InteractionInfo(new w4(), new x4(), new LinkedHashMap()));
        linkedHashMap160.put("timedInvokeRequest", new InteractionInfo(new y4(), new b9(), new LinkedHashMap()));
        LinkedHashMap linkedHashMap166 = new LinkedHashMap();
        linkedHashMap166.put("arg1", new CommandParameterInfo("arg1", cls3, cls9));
        linkedHashMap160.put("testSimpleOptionalArgumentRequest", new InteractionInfo(new a5(), new b9(), linkedHashMap166));
        LinkedHashMap linkedHashMap167 = new LinkedHashMap();
        linkedHashMap167.put("arg1", new CommandParameterInfo("arg1", cls, cls));
        linkedHashMap167.put("arg2", new CommandParameterInfo("arg2", cls, cls));
        linkedHashMap167.put("arg3", new CommandParameterInfo("arg3", cls9, cls9));
        linkedHashMap160.put("testEmitTestEventRequest", new InteractionInfo(new b5(), new c5(), linkedHashMap167));
        hashMap.put("unitTesting", linkedHashMap160);
        return hashMap;
    }

    public Map<String, ClusterInfo> initializeClusterMap() {
        HashMap hashMap = new HashMap();
        hashMap.put("identify", new ClusterInfo(new a(), new HashMap()));
        hashMap.put("groups", new ClusterInfo(new w(), new HashMap()));
        hashMap.put("scenes", new ClusterInfo(new o4(), new HashMap()));
        hashMap.put("onOff", new ClusterInfo(new g7(), new HashMap()));
        hashMap.put("onOffSwitchConfiguration", new ClusterInfo(new s7(), new HashMap()));
        hashMap.put("levelControl", new ClusterInfo(new e8(), new HashMap()));
        hashMap.put("binaryInputBasic", new ClusterInfo(new l8(), new HashMap()));
        hashMap.put("descriptor", new ClusterInfo(new m8(), new HashMap()));
        hashMap.put("binding", new ClusterInfo(new n8(), new HashMap()));
        hashMap.put("accessControl", new ClusterInfo(new o8(), new HashMap()));
        hashMap.put("actions", new ClusterInfo(new h3(), new HashMap()));
        hashMap.put("basicInformation", new ClusterInfo(new c7(), new HashMap()));
        hashMap.put("otaSoftwareUpdateProvider", new ClusterInfo(new n7(), new HashMap()));
        hashMap.put("otaSoftwareUpdateRequestor", new ClusterInfo(new y7(), new HashMap()));
        hashMap.put("localizationConfiguration", new ClusterInfo(new j8(), new HashMap()));
        hashMap.put("timeFormatLocalization", new ClusterInfo(new u8(), new HashMap()));
        hashMap.put("unitLocalization", new ClusterInfo(new f9(), new HashMap()));
        hashMap.put("powerSourceConfiguration", new ClusterInfo(new q9(), new HashMap()));
        hashMap.put("powerSource", new ClusterInfo(new ba(), new HashMap()));
        hashMap.put("generalCommissioning", new ClusterInfo(new l(), new HashMap()));
        hashMap.put("networkCommissioning", new ClusterInfo(new h0(), new HashMap()));
        hashMap.put("diagnosticLogs", new ClusterInfo(new s0(), new HashMap()));
        hashMap.put("generalDiagnostics", new ClusterInfo(new d1(), new HashMap()));
        hashMap.put("softwareDiagnostics", new ClusterInfo(new o1(), new HashMap()));
        hashMap.put("threadNetworkDiagnostics", new ClusterInfo(new z1(), new HashMap()));
        hashMap.put("wiFiNetworkDiagnostics", new ClusterInfo(new k2(), new HashMap()));
        hashMap.put("ethernetNetworkDiagnostics", new ClusterInfo(new v2(), new HashMap()));
        hashMap.put("bridgedDeviceBasic", new ClusterInfo(new g3(), new HashMap()));
        hashMap.put(IoTOnboardingDeviceModel.IotCategory.SWITCH, new ClusterInfo(new s3(), new HashMap()));
        hashMap.put("administratorCommissioning", new ClusterInfo(new d4(), new HashMap()));
        hashMap.put("operationalCredentials", new ClusterInfo(new z4(), new HashMap()));
        hashMap.put("groupKeyManagement", new ClusterInfo(new k5(), new HashMap()));
        hashMap.put("fixedLabel", new ClusterInfo(new v5(), new HashMap()));
        hashMap.put("userLabel", new ClusterInfo(new g6(), new HashMap()));
        hashMap.put("booleanState", new ClusterInfo(new r6(), new HashMap()));
        hashMap.put("modeSelect", new ClusterInfo(new a7(), new HashMap()));
        hashMap.put("doorLock", new ClusterInfo(new b7(), new HashMap()));
        hashMap.put("windowCovering", new ClusterInfo(new d7(), new HashMap()));
        hashMap.put("barrierControl", new ClusterInfo(new e7(), new HashMap()));
        hashMap.put("pumpConfigurationAndControl", new ClusterInfo(new f7(), new HashMap()));
        hashMap.put("thermostat", new ClusterInfo(new h7(), new HashMap()));
        hashMap.put("fanControl", new ClusterInfo(new i7(), new HashMap()));
        hashMap.put("thermostatUserInterfaceConfiguration", new ClusterInfo(new j7(), new HashMap()));
        hashMap.put("colorControl", new ClusterInfo(new k7(), new HashMap()));
        hashMap.put("ballastConfiguration", new ClusterInfo(new l7(), new HashMap()));
        hashMap.put("illuminanceMeasurement", new ClusterInfo(new m7(), new HashMap()));
        hashMap.put("temperatureMeasurement", new ClusterInfo(new o7(), new HashMap()));
        hashMap.put("pressureMeasurement", new ClusterInfo(new p7(), new HashMap()));
        hashMap.put("flowMeasurement", new ClusterInfo(new q7(), new HashMap()));
        hashMap.put("relativeHumidityMeasurement", new ClusterInfo(new r7(), new HashMap()));
        hashMap.put("occupancySensing", new ClusterInfo(new t7(), new HashMap()));
        hashMap.put("wakeOnLan", new ClusterInfo(new u7(), new HashMap()));
        hashMap.put("channel", new ClusterInfo(new v7(), new HashMap()));
        hashMap.put("targetNavigator", new ClusterInfo(new w7(), new HashMap()));
        hashMap.put("mediaPlayback", new ClusterInfo(new x7(), new HashMap()));
        hashMap.put("mediaInput", new ClusterInfo(new z7(), new HashMap()));
        hashMap.put("lowPower", new ClusterInfo(new a8(), new HashMap()));
        hashMap.put("keypadInput", new ClusterInfo(new b8(), new HashMap()));
        hashMap.put("contentLauncher", new ClusterInfo(new c8(), new HashMap()));
        hashMap.put("audioOutput", new ClusterInfo(new d8(), new HashMap()));
        hashMap.put("applicationLauncher", new ClusterInfo(new f8(), new HashMap()));
        hashMap.put("applicationBasic", new ClusterInfo(new g8(), new HashMap()));
        hashMap.put("accountLogin", new ClusterInfo(new h8(), new HashMap()));
        hashMap.put("electricalMeasurement", new ClusterInfo(new i8(), new HashMap()));
        hashMap.put("unitTesting", new ClusterInfo(new k8(), new HashMap()));
        return hashMap;
    }
}
