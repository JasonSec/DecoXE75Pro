package chip.devicecontroller;

import chip.devicecontroller.ChipClusters;
import com.tplink.tpm5.component.network.client.repository.bo.FingClientType;

public final class ChipIdLookup {
    /* JADX WARNING: type inference failed for: r43v0, types: [long] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String attributeIdToName(long r41, long r43) {
        /*
            r0 = 3
            int r2 = (r41 > r0 ? 1 : (r41 == r0 ? 0 : -1))
            r3 = 1
            r5 = 0
            java.lang.String r7 = "AcceptedCommandList"
            java.lang.String r8 = "GeneratedCommandList"
            r9 = 65529(0xfff9, double:3.23756E-319)
            r11 = 65528(0xfff8, double:3.2375E-319)
            java.lang.String r13 = "AttributeList"
            r14 = 65531(0xfffb, double:3.23766E-319)
            java.lang.String r16 = "ClusterRevision"
            java.lang.String r17 = "FeatureMap"
            r18 = 65533(0xfffd, double:3.23776E-319)
            r20 = 65532(0xfffc, double:3.2377E-319)
            java.lang.String r22 = ""
            if (r2 != 0) goto L_0x004d
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x002c
            java.lang.String r0 = "IdentifyTime"
            return r0
        L_0x002c:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0033
            java.lang.String r0 = "IdentifyType"
            return r0
        L_0x0033:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0038
            return r8
        L_0x0038:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x003d
            return r7
        L_0x003d:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0042
            return r13
        L_0x0042:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0047
            return r17
        L_0x0047:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x004c
            return r16
        L_0x004c:
            return r22
        L_0x004d:
            r23 = 4
            int r2 = (r41 > r23 ? 1 : (r41 == r23 ? 0 : -1))
            if (r2 != 0) goto L_0x0074
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x005a
            java.lang.String r0 = "NameSupport"
            return r0
        L_0x005a:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x005f
            return r8
        L_0x005f:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0064
            return r7
        L_0x0064:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0069
            return r13
        L_0x0069:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x006e
            return r17
        L_0x006e:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0073
            return r16
        L_0x0073:
            return r22
        L_0x0074:
            r25 = 5
            int r2 = (r41 > r25 ? 1 : (r41 == r25 ? 0 : -1))
            r27 = 2
            if (r2 != 0) goto L_0x00b9
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0083
            java.lang.String r0 = "SceneCount"
            return r0
        L_0x0083:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x008a
            java.lang.String r0 = "CurrentScene"
            return r0
        L_0x008a:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0091
            java.lang.String r0 = "CurrentGroup"
            return r0
        L_0x0091:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0098
            java.lang.String r0 = "SceneValid"
            return r0
        L_0x0098:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x009f
            java.lang.String r0 = "NameSupport"
            return r0
        L_0x009f:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x00a4
            return r8
        L_0x00a4:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x00a9
            return r7
        L_0x00a9:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x00ae
            return r13
        L_0x00ae:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x00b3
            return r17
        L_0x00b3:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x00b8
            return r16
        L_0x00b8:
            return r22
        L_0x00b9:
            r29 = 6
            int r2 = (r41 > r29 ? 1 : (r41 == r29 ? 0 : -1))
            if (r2 != 0) goto L_0x0104
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x00c6
            java.lang.String r0 = "OnOff"
            return r0
        L_0x00c6:
            r0 = 16384(0x4000, double:8.0948E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x00cf
            java.lang.String r0 = "GlobalSceneControl"
            return r0
        L_0x00cf:
            r0 = 16385(0x4001, double:8.0953E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x00d8
            java.lang.String r0 = "OnTime"
            return r0
        L_0x00d8:
            r0 = 16386(0x4002, double:8.096E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x00e1
            java.lang.String r0 = "OffWaitTime"
            return r0
        L_0x00e1:
            r0 = 16387(0x4003, double:8.0963E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x00ea
            java.lang.String r0 = "StartUpOnOff"
            return r0
        L_0x00ea:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x00ef
            return r8
        L_0x00ef:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x00f4
            return r7
        L_0x00f4:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x00f9
            return r13
        L_0x00f9:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x00fe
            return r17
        L_0x00fe:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0103
            return r16
        L_0x0103:
            return r22
        L_0x0104:
            r31 = 7
            int r2 = (r41 > r31 ? 1 : (r41 == r31 ? 0 : -1))
            if (r2 != 0) goto L_0x0134
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0111
            java.lang.String r0 = "SwitchType"
            return r0
        L_0x0111:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x011a
            java.lang.String r0 = "SwitchActions"
            return r0
        L_0x011a:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x011f
            return r8
        L_0x011f:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0124
            return r7
        L_0x0124:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0129
            return r13
        L_0x0129:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x012e
            return r17
        L_0x012e:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0133
            return r16
        L_0x0133:
            return r22
        L_0x0134:
            r33 = 8
            int r2 = (r41 > r33 ? 1 : (r41 == r33 ? 0 : -1))
            r35 = 18
            r37 = 17
            if (r2 != 0) goto L_0x01c4
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0145
            java.lang.String r0 = "CurrentLevel"
            return r0
        L_0x0145:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x014c
            java.lang.String r0 = "RemainingTime"
            return r0
        L_0x014c:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0153
            java.lang.String r0 = "MinLevel"
            return r0
        L_0x0153:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x015a
            java.lang.String r0 = "MaxLevel"
            return r0
        L_0x015a:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0161
            java.lang.String r0 = "CurrentFrequency"
            return r0
        L_0x0161:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0168
            java.lang.String r0 = "MinFrequency"
            return r0
        L_0x0168:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x016f
            java.lang.String r0 = "MaxFrequency"
            return r0
        L_0x016f:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0178
            java.lang.String r0 = "Options"
            return r0
        L_0x0178:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0181
            java.lang.String r0 = "OnOffTransitionTime"
            return r0
        L_0x0181:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0188
            java.lang.String r0 = "OnLevel"
            return r0
        L_0x0188:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x018f
            java.lang.String r0 = "OnTransitionTime"
            return r0
        L_0x018f:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0198
            java.lang.String r0 = "OffTransitionTime"
            return r0
        L_0x0198:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x01a1
            java.lang.String r0 = "DefaultMoveRate"
            return r0
        L_0x01a1:
            r0 = 16384(0x4000, double:8.0948E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x01aa
            java.lang.String r0 = "StartUpCurrentLevel"
            return r0
        L_0x01aa:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x01af
            return r8
        L_0x01af:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x01b4
            return r7
        L_0x01b4:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x01b9
            return r13
        L_0x01b9:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x01be
            return r17
        L_0x01be:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x01c3
            return r16
        L_0x01c3:
            return r22
        L_0x01c4:
            r39 = 15
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x01ff
            r0 = 81
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x01d3
            java.lang.String r0 = "OutOfService"
            return r0
        L_0x01d3:
            r0 = 85
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x01dc
            java.lang.String r0 = "PresentValue"
            return r0
        L_0x01dc:
            r0 = 111(0x6f, double:5.5E-322)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x01e5
            java.lang.String r0 = "StatusFlags"
            return r0
        L_0x01e5:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x01ea
            return r8
        L_0x01ea:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x01ef
            return r7
        L_0x01ef:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x01f4
            return r13
        L_0x01f4:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x01f9
            return r17
        L_0x01f9:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x01fe
            return r16
        L_0x01fe:
            return r22
        L_0x01ff:
            r39 = 29
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x023b
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x020c
            java.lang.String r0 = "DeviceTypeList"
            return r0
        L_0x020c:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0213
            java.lang.String r0 = "ServerList"
            return r0
        L_0x0213:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x021a
            java.lang.String r0 = "ClientList"
            return r0
        L_0x021a:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0221
            java.lang.String r0 = "PartsList"
            return r0
        L_0x0221:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0226
            return r8
        L_0x0226:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x022b
            return r7
        L_0x022b:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0230
            return r13
        L_0x0230:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0235
            return r17
        L_0x0235:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x023a
            return r16
        L_0x023a:
            return r22
        L_0x023b:
            r39 = 30
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0262
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0248
            java.lang.String r0 = "Binding"
            return r0
        L_0x0248:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x024d
            return r8
        L_0x024d:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0252
            return r7
        L_0x0252:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0257
            return r13
        L_0x0257:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x025c
            return r17
        L_0x025c:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0261
            return r16
        L_0x0261:
            return r22
        L_0x0262:
            r39 = 31
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x02a5
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x026f
            java.lang.String r0 = "Acl"
            return r0
        L_0x026f:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0276
            java.lang.String r0 = "Extension"
            return r0
        L_0x0276:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x027d
            java.lang.String r0 = "SubjectsPerAccessControlEntry"
            return r0
        L_0x027d:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0284
            java.lang.String r0 = "TargetsPerAccessControlEntry"
            return r0
        L_0x0284:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x028b
            java.lang.String r0 = "AccessControlEntriesPerFabric"
            return r0
        L_0x028b:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0290
            return r8
        L_0x0290:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0295
            return r7
        L_0x0295:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x029a
            return r13
        L_0x029a:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x029f
            return r17
        L_0x029f:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x02a4
            return r16
        L_0x02a4:
            return r22
        L_0x02a5:
            r39 = 37
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x02da
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x02b2
            java.lang.String r0 = "ActionList"
            return r0
        L_0x02b2:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x02b9
            java.lang.String r0 = "EndpointLists"
            return r0
        L_0x02b9:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x02c0
            java.lang.String r0 = "SetupURL"
            return r0
        L_0x02c0:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x02c5
            return r8
        L_0x02c5:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x02ca
            return r7
        L_0x02ca:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x02cf
            return r13
        L_0x02cf:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x02d4
            return r17
        L_0x02d4:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x02d9
            return r16
        L_0x02d9:
            return r22
        L_0x02da:
            r39 = 40
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0398
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x02e7
            java.lang.String r0 = "DataModelRevision"
            return r0
        L_0x02e7:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x02ee
            java.lang.String r0 = "VendorName"
            return r0
        L_0x02ee:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x02f5
            java.lang.String r0 = "VendorID"
            return r0
        L_0x02f5:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x02fc
            java.lang.String r0 = "ProductName"
            return r0
        L_0x02fc:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0303
            java.lang.String r0 = "ProductID"
            return r0
        L_0x0303:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x030a
            java.lang.String r0 = "NodeLabel"
            return r0
        L_0x030a:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0311
            java.lang.String r0 = "Location"
            return r0
        L_0x0311:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x0318
            java.lang.String r0 = "HardwareVersion"
            return r0
        L_0x0318:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x031f
            java.lang.String r0 = "HardwareVersionString"
            return r0
        L_0x031f:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0328
            java.lang.String r0 = "SoftwareVersion"
            return r0
        L_0x0328:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0331
            java.lang.String r0 = "SoftwareVersionString"
            return r0
        L_0x0331:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x033a
            java.lang.String r0 = "ManufacturingDate"
            return r0
        L_0x033a:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0343
            java.lang.String r0 = "PartNumber"
            return r0
        L_0x0343:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x034c
            java.lang.String r0 = "ProductURL"
            return r0
        L_0x034c:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0355
            java.lang.String r0 = "ProductLabel"
            return r0
        L_0x0355:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x035e
            java.lang.String r0 = "SerialNumber"
            return r0
        L_0x035e:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0367
            java.lang.String r0 = "LocalConfigDisabled"
            return r0
        L_0x0367:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x036e
            java.lang.String r0 = "Reachable"
            return r0
        L_0x036e:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0375
            java.lang.String r0 = "UniqueID"
            return r0
        L_0x0375:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x037e
            java.lang.String r0 = "CapabilityMinima"
            return r0
        L_0x037e:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0383
            return r8
        L_0x0383:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0388
            return r7
        L_0x0388:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x038d
            return r13
        L_0x038d:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0392
            return r17
        L_0x0392:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0397
            return r16
        L_0x0397:
            return r22
        L_0x0398:
            r39 = 41
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x03ae
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x03a3
            return r13
        L_0x03a3:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x03a8
            return r17
        L_0x03a8:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x03ad
            return r16
        L_0x03ad:
            return r22
        L_0x03ae:
            r39 = 42
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x03e0
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x03bb
            java.lang.String r0 = "DefaultOtaProviders"
            return r0
        L_0x03bb:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x03c2
            java.lang.String r0 = "UpdatePossible"
            return r0
        L_0x03c2:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x03c9
            java.lang.String r0 = "UpdateState"
            return r0
        L_0x03c9:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x03d0
            java.lang.String r0 = "UpdateStateProgress"
            return r0
        L_0x03d0:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x03d5
            return r13
        L_0x03d5:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x03da
            return r17
        L_0x03da:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x03df
            return r16
        L_0x03df:
            return r22
        L_0x03e0:
            r39 = 43
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0409
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x03ed
            java.lang.String r0 = "ActiveLocale"
            return r0
        L_0x03ed:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x03f4
            java.lang.String r0 = "SupportedLocales"
            return r0
        L_0x03f4:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x03f9
            return r8
        L_0x03f9:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x03fe
            return r7
        L_0x03fe:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0403
            return r17
        L_0x0403:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0408
            return r16
        L_0x0408:
            return r22
        L_0x0409:
            r39 = 44
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0439
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0416
            java.lang.String r0 = "HourFormat"
            return r0
        L_0x0416:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x041d
            java.lang.String r0 = "ActiveCalendarType"
            return r0
        L_0x041d:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x0424
            java.lang.String r0 = "SupportedCalendarTypes"
            return r0
        L_0x0424:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0429
            return r8
        L_0x0429:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x042e
            return r7
        L_0x042e:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0433
            return r17
        L_0x0433:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0438
            return r16
        L_0x0438:
            return r22
        L_0x0439:
            r39 = 45
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0456
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0446
            java.lang.String r0 = "TemperatureUnit"
            return r0
        L_0x0446:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x044b
            return r13
        L_0x044b:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0450
            return r17
        L_0x0450:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0455
            return r16
        L_0x0455:
            return r22
        L_0x0456:
            r39 = 46
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x047d
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0463
            java.lang.String r0 = "Sources"
            return r0
        L_0x0463:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0468
            return r8
        L_0x0468:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x046d
            return r7
        L_0x046d:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0472
            return r13
        L_0x0472:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0477
            return r17
        L_0x0477:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x047c
            return r16
        L_0x047c:
            return r22
        L_0x047d:
            r39 = 47
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x059e
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x048a
            java.lang.String r0 = "Status"
            return r0
        L_0x048a:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0491
            java.lang.String r0 = "Order"
            return r0
        L_0x0491:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0498
            java.lang.String r0 = "Description"
            return r0
        L_0x0498:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x049f
            java.lang.String r0 = "WiredAssessedInputVoltage"
            return r0
        L_0x049f:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x04a6
            java.lang.String r0 = "WiredAssessedInputFrequency"
            return r0
        L_0x04a6:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x04ad
            java.lang.String r0 = "WiredCurrentType"
            return r0
        L_0x04ad:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x04b4
            java.lang.String r0 = "WiredAssessedCurrent"
            return r0
        L_0x04b4:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x04bb
            java.lang.String r0 = "WiredNominalVoltage"
            return r0
        L_0x04bb:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x04c2
            java.lang.String r0 = "WiredMaximumCurrent"
            return r0
        L_0x04c2:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04cb
            java.lang.String r0 = "WiredPresent"
            return r0
        L_0x04cb:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04d4
            java.lang.String r0 = "ActiveWiredFaults"
            return r0
        L_0x04d4:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04dd
            java.lang.String r0 = "BatVoltage"
            return r0
        L_0x04dd:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04e6
            java.lang.String r0 = "BatPercentRemaining"
            return r0
        L_0x04e6:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04ef
            java.lang.String r0 = "BatTimeRemaining"
            return r0
        L_0x04ef:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x04f8
            java.lang.String r0 = "BatChargeLevel"
            return r0
        L_0x04f8:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0501
            java.lang.String r0 = "BatReplacementNeeded"
            return r0
        L_0x0501:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x050a
            java.lang.String r0 = "BatReplaceability"
            return r0
        L_0x050a:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0511
            java.lang.String r0 = "BatPresent"
            return r0
        L_0x0511:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0518
            java.lang.String r0 = "ActiveBatFaults"
            return r0
        L_0x0518:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0521
            java.lang.String r0 = "BatReplacementDescription"
            return r0
        L_0x0521:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x052a
            java.lang.String r0 = "BatCommonDesignation"
            return r0
        L_0x052a:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0533
            java.lang.String r0 = "BatANSIDesignation"
            return r0
        L_0x0533:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x053c
            java.lang.String r0 = "BatIECDesignation"
            return r0
        L_0x053c:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0545
            java.lang.String r0 = "BatApprovedChemistry"
            return r0
        L_0x0545:
            r0 = 24
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x054e
            java.lang.String r0 = "BatCapacity"
            return r0
        L_0x054e:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0557
            java.lang.String r0 = "BatQuantity"
            return r0
        L_0x0557:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0560
            java.lang.String r0 = "BatChargeState"
            return r0
        L_0x0560:
            r0 = 27
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0569
            java.lang.String r0 = "BatTimeToFullCharge"
            return r0
        L_0x0569:
            r0 = 28
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0572
            java.lang.String r0 = "BatFunctionalWhileCharging"
            return r0
        L_0x0572:
            r0 = 29
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x057b
            java.lang.String r0 = "BatChargingCurrent"
            return r0
        L_0x057b:
            r0 = 30
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0584
            java.lang.String r0 = "ActiveBatChargeFaults"
            return r0
        L_0x0584:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0589
            return r8
        L_0x0589:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x058e
            return r7
        L_0x058e:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0593
            return r13
        L_0x0593:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0598
            return r17
        L_0x0598:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x059d
            return r16
        L_0x059d:
            return r22
        L_0x059e:
            r39 = 48
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x05e1
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x05ab
            java.lang.String r0 = "Breadcrumb"
            return r0
        L_0x05ab:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x05b2
            java.lang.String r0 = "BasicCommissioningInfo"
            return r0
        L_0x05b2:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x05b9
            java.lang.String r0 = "RegulatoryConfig"
            return r0
        L_0x05b9:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x05c0
            java.lang.String r0 = "LocationCapability"
            return r0
        L_0x05c0:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x05c7
            java.lang.String r0 = "SupportsConcurrentConnection"
            return r0
        L_0x05c7:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x05cc
            return r8
        L_0x05cc:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x05d1
            return r7
        L_0x05d1:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x05d6
            return r13
        L_0x05d6:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x05db
            return r17
        L_0x05db:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x05e0
            return r16
        L_0x05e0:
            return r22
        L_0x05e1:
            r39 = 49
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0634
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x05ee
            java.lang.String r0 = "MaxNetworks"
            return r0
        L_0x05ee:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x05f5
            java.lang.String r0 = "Networks"
            return r0
        L_0x05f5:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x05fc
            java.lang.String r0 = "ScanMaxTimeSeconds"
            return r0
        L_0x05fc:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0603
            java.lang.String r0 = "ConnectMaxTimeSeconds"
            return r0
        L_0x0603:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x060a
            java.lang.String r0 = "InterfaceEnabled"
            return r0
        L_0x060a:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0611
            java.lang.String r0 = "LastNetworkingStatus"
            return r0
        L_0x0611:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0618
            java.lang.String r0 = "LastNetworkID"
            return r0
        L_0x0618:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x061f
            java.lang.String r0 = "LastConnectErrorValue"
            return r0
        L_0x061f:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0624
            return r8
        L_0x0624:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0629
            return r7
        L_0x0629:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x062e
            return r17
        L_0x062e:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0633
            return r16
        L_0x0633:
            return r22
        L_0x0634:
            r39 = 50
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0654
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x063f
            return r8
        L_0x063f:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0644
            return r7
        L_0x0644:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0649
            return r13
        L_0x0649:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x064e
            return r17
        L_0x064e:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0653
            return r16
        L_0x0653:
            return r22
        L_0x0654:
            r39 = 51
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x06b3
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0661
            java.lang.String r0 = "NetworkInterfaces"
            return r0
        L_0x0661:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0668
            java.lang.String r0 = "RebootCount"
            return r0
        L_0x0668:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x066f
            java.lang.String r0 = "UpTime"
            return r0
        L_0x066f:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0676
            java.lang.String r0 = "TotalOperationalHours"
            return r0
        L_0x0676:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x067d
            java.lang.String r0 = "BootReasons"
            return r0
        L_0x067d:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0684
            java.lang.String r0 = "ActiveHardwareFaults"
            return r0
        L_0x0684:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x068b
            java.lang.String r0 = "ActiveRadioFaults"
            return r0
        L_0x068b:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x0692
            java.lang.String r0 = "ActiveNetworkFaults"
            return r0
        L_0x0692:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0699
            java.lang.String r0 = "TestEventTriggersEnabled"
            return r0
        L_0x0699:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x069e
            return r8
        L_0x069e:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x06a3
            return r7
        L_0x06a3:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x06a8
            return r13
        L_0x06a8:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x06ad
            return r17
        L_0x06ad:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x06b2
            return r16
        L_0x06b2:
            return r22
        L_0x06b3:
            r39 = 52
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x06ef
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x06c0
            java.lang.String r0 = "ThreadMetrics"
            return r0
        L_0x06c0:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x06c7
            java.lang.String r0 = "CurrentHeapFree"
            return r0
        L_0x06c7:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x06ce
            java.lang.String r0 = "CurrentHeapUsed"
            return r0
        L_0x06ce:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x06d5
            java.lang.String r0 = "CurrentHeapHighWatermark"
            return r0
        L_0x06d5:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x06da
            return r8
        L_0x06da:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x06df
            return r7
        L_0x06df:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x06e4
            return r13
        L_0x06e4:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x06e9
            return r17
        L_0x06e9:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x06ee
            return r16
        L_0x06ee:
            return r22
        L_0x06ef:
            r39 = 53
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0930
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x06fc
            java.lang.String r0 = "Channel"
            return r0
        L_0x06fc:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0703
            java.lang.String r0 = "RoutingRole"
            return r0
        L_0x0703:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x070a
            java.lang.String r0 = "NetworkName"
            return r0
        L_0x070a:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0711
            java.lang.String r0 = "PanId"
            return r0
        L_0x0711:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0718
            java.lang.String r0 = "ExtendedPanId"
            return r0
        L_0x0718:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x071f
            java.lang.String r0 = "MeshLocalPrefix"
            return r0
        L_0x071f:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0726
            java.lang.String r0 = "OverrunCount"
            return r0
        L_0x0726:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x072d
            java.lang.String r0 = "NeighborTableList"
            return r0
        L_0x072d:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0734
            java.lang.String r0 = "RouteTableList"
            return r0
        L_0x0734:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x073d
            java.lang.String r0 = "PartitionId"
            return r0
        L_0x073d:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0746
            java.lang.String r0 = "Weighting"
            return r0
        L_0x0746:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x074f
            java.lang.String r0 = "DataVersion"
            return r0
        L_0x074f:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0758
            java.lang.String r0 = "StableDataVersion"
            return r0
        L_0x0758:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0761
            java.lang.String r0 = "LeaderRouterId"
            return r0
        L_0x0761:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x076a
            java.lang.String r0 = "DetachedRoleCount"
            return r0
        L_0x076a:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0773
            java.lang.String r0 = "ChildRoleCount"
            return r0
        L_0x0773:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x077c
            java.lang.String r0 = "RouterRoleCount"
            return r0
        L_0x077c:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0783
            java.lang.String r0 = "LeaderRoleCount"
            return r0
        L_0x0783:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x078a
            java.lang.String r0 = "AttachAttemptCount"
            return r0
        L_0x078a:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0793
            java.lang.String r0 = "PartitionIdChangeCount"
            return r0
        L_0x0793:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x079c
            java.lang.String r0 = "BetterPartitionAttachAttemptCount"
            return r0
        L_0x079c:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07a5
            java.lang.String r0 = "ParentChangeCount"
            return r0
        L_0x07a5:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07ae
            java.lang.String r0 = "TxTotalCount"
            return r0
        L_0x07ae:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07b7
            java.lang.String r0 = "TxUnicastCount"
            return r0
        L_0x07b7:
            r0 = 24
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07c0
            java.lang.String r0 = "TxBroadcastCount"
            return r0
        L_0x07c0:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07c9
            java.lang.String r0 = "TxAckRequestedCount"
            return r0
        L_0x07c9:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07d2
            java.lang.String r0 = "TxAckedCount"
            return r0
        L_0x07d2:
            r0 = 27
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07db
            java.lang.String r0 = "TxNoAckRequestedCount"
            return r0
        L_0x07db:
            r0 = 28
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07e4
            java.lang.String r0 = "TxDataCount"
            return r0
        L_0x07e4:
            r0 = 29
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07ed
            java.lang.String r0 = "TxDataPollCount"
            return r0
        L_0x07ed:
            r0 = 30
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07f6
            java.lang.String r0 = "TxBeaconCount"
            return r0
        L_0x07f6:
            r0 = 31
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x07ff
            java.lang.String r0 = "TxBeaconRequestCount"
            return r0
        L_0x07ff:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0808
            java.lang.String r0 = "TxOtherCount"
            return r0
        L_0x0808:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0811
            java.lang.String r0 = "TxRetryCount"
            return r0
        L_0x0811:
            r0 = 34
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x081a
            java.lang.String r0 = "TxDirectMaxRetryExpiryCount"
            return r0
        L_0x081a:
            r0 = 35
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0823
            java.lang.String r0 = "TxIndirectMaxRetryExpiryCount"
            return r0
        L_0x0823:
            r0 = 36
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x082c
            java.lang.String r0 = "TxErrCcaCount"
            return r0
        L_0x082c:
            r0 = 37
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0835
            java.lang.String r0 = "TxErrAbortCount"
            return r0
        L_0x0835:
            r0 = 38
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x083e
            java.lang.String r0 = "TxErrBusyChannelCount"
            return r0
        L_0x083e:
            r0 = 39
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0847
            java.lang.String r0 = "RxTotalCount"
            return r0
        L_0x0847:
            r0 = 40
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0850
            java.lang.String r0 = "RxUnicastCount"
            return r0
        L_0x0850:
            r0 = 41
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0859
            java.lang.String r0 = "RxBroadcastCount"
            return r0
        L_0x0859:
            r0 = 42
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0862
            java.lang.String r0 = "RxDataCount"
            return r0
        L_0x0862:
            r0 = 43
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x086b
            java.lang.String r0 = "RxDataPollCount"
            return r0
        L_0x086b:
            r0 = 44
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0874
            java.lang.String r0 = "RxBeaconCount"
            return r0
        L_0x0874:
            r0 = 45
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x087d
            java.lang.String r0 = "RxBeaconRequestCount"
            return r0
        L_0x087d:
            r0 = 46
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0886
            java.lang.String r0 = "RxOtherCount"
            return r0
        L_0x0886:
            r0 = 47
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x088f
            java.lang.String r0 = "RxAddressFilteredCount"
            return r0
        L_0x088f:
            r0 = 48
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0898
            java.lang.String r0 = "RxDestAddrFilteredCount"
            return r0
        L_0x0898:
            r0 = 49
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08a1
            java.lang.String r0 = "RxDuplicatedCount"
            return r0
        L_0x08a1:
            r0 = 50
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08aa
            java.lang.String r0 = "RxErrNoFrameCount"
            return r0
        L_0x08aa:
            r0 = 51
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08b3
            java.lang.String r0 = "RxErrUnknownNeighborCount"
            return r0
        L_0x08b3:
            r0 = 52
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08bc
            java.lang.String r0 = "RxErrInvalidSrcAddrCount"
            return r0
        L_0x08bc:
            r0 = 53
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08c5
            java.lang.String r0 = "RxErrSecCount"
            return r0
        L_0x08c5:
            r0 = 54
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08ce
            java.lang.String r0 = "RxErrFcsCount"
            return r0
        L_0x08ce:
            r0 = 55
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08d7
            java.lang.String r0 = "RxErrOtherCount"
            return r0
        L_0x08d7:
            r0 = 56
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08e0
            java.lang.String r0 = "ActiveTimestamp"
            return r0
        L_0x08e0:
            r0 = 57
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08e9
            java.lang.String r0 = "PendingTimestamp"
            return r0
        L_0x08e9:
            r0 = 58
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08f2
            java.lang.String r0 = "Delay"
            return r0
        L_0x08f2:
            r0 = 59
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x08fb
            java.lang.String r0 = "SecurityPolicy"
            return r0
        L_0x08fb:
            r0 = 60
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0904
            java.lang.String r0 = "ChannelPage0Mask"
            return r0
        L_0x0904:
            r0 = 61
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x090d
            java.lang.String r0 = "OperationalDatasetComponents"
            return r0
        L_0x090d:
            r0 = 62
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0916
            java.lang.String r0 = "ActiveNetworkFaultsList"
            return r0
        L_0x0916:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x091b
            return r8
        L_0x091b:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0920
            return r7
        L_0x0920:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0925
            return r13
        L_0x0925:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x092a
            return r17
        L_0x092a:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x092f
            return r16
        L_0x092f:
            return r22
        L_0x0930:
            r39 = 54
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x09b3
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x093d
            java.lang.String r0 = "Bssid"
            return r0
        L_0x093d:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0944
            java.lang.String r0 = "SecurityType"
            return r0
        L_0x0944:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x094b
            java.lang.String r0 = "WiFiVersion"
            return r0
        L_0x094b:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0952
            java.lang.String r0 = "ChannelNumber"
            return r0
        L_0x0952:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0959
            java.lang.String r0 = "Rssi"
            return r0
        L_0x0959:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0960
            java.lang.String r0 = "BeaconLostCount"
            return r0
        L_0x0960:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0967
            java.lang.String r0 = "BeaconRxCount"
            return r0
        L_0x0967:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x096e
            java.lang.String r0 = "PacketMulticastRxCount"
            return r0
        L_0x096e:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0975
            java.lang.String r0 = "PacketMulticastTxCount"
            return r0
        L_0x0975:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x097e
            java.lang.String r0 = "PacketUnicastRxCount"
            return r0
        L_0x097e:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0987
            java.lang.String r0 = "PacketUnicastTxCount"
            return r0
        L_0x0987:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0990
            java.lang.String r0 = "CurrentMaxRate"
            return r0
        L_0x0990:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0999
            java.lang.String r0 = "OverrunCount"
            return r0
        L_0x0999:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x099e
            return r8
        L_0x099e:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x09a3
            return r7
        L_0x09a3:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x09a8
            return r13
        L_0x09a8:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x09ad
            return r17
        L_0x09ad:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x09b2
            return r16
        L_0x09b2:
            return r22
        L_0x09b3:
            r39 = 55
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0a12
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x09c0
            java.lang.String r0 = "PHYRate"
            return r0
        L_0x09c0:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x09c7
            java.lang.String r0 = "FullDuplex"
            return r0
        L_0x09c7:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x09ce
            java.lang.String r0 = "PacketRxCount"
            return r0
        L_0x09ce:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x09d5
            java.lang.String r0 = "PacketTxCount"
            return r0
        L_0x09d5:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x09dc
            java.lang.String r0 = "TxErrCount"
            return r0
        L_0x09dc:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x09e3
            java.lang.String r0 = "CollisionCount"
            return r0
        L_0x09e3:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x09ea
            java.lang.String r0 = "OverrunCount"
            return r0
        L_0x09ea:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x09f1
            java.lang.String r0 = "CarrierDetect"
            return r0
        L_0x09f1:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x09f8
            java.lang.String r0 = "TimeSinceReset"
            return r0
        L_0x09f8:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x09fd
            return r8
        L_0x09fd:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0a02
            return r7
        L_0x0a02:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0a07
            return r13
        L_0x0a07:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0a0c
            return r17
        L_0x0a0c:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0a11
            return r16
        L_0x0a11:
            return r22
        L_0x0a12:
            r39 = 57
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0aa9
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0a1f
            java.lang.String r0 = "VendorName"
            return r0
        L_0x0a1f:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0a26
            java.lang.String r0 = "VendorID"
            return r0
        L_0x0a26:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a2d
            java.lang.String r0 = "ProductName"
            return r0
        L_0x0a2d:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0a34
            java.lang.String r0 = "NodeLabel"
            return r0
        L_0x0a34:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x0a3b
            java.lang.String r0 = "HardwareVersion"
            return r0
        L_0x0a3b:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0a42
            java.lang.String r0 = "HardwareVersionString"
            return r0
        L_0x0a42:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a4b
            java.lang.String r0 = "SoftwareVersion"
            return r0
        L_0x0a4b:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a54
            java.lang.String r0 = "SoftwareVersionString"
            return r0
        L_0x0a54:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a5d
            java.lang.String r0 = "ManufacturingDate"
            return r0
        L_0x0a5d:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a66
            java.lang.String r0 = "PartNumber"
            return r0
        L_0x0a66:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a6f
            java.lang.String r0 = "ProductURL"
            return r0
        L_0x0a6f:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a78
            java.lang.String r0 = "ProductLabel"
            return r0
        L_0x0a78:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0a81
            java.lang.String r0 = "SerialNumber"
            return r0
        L_0x0a81:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0a88
            java.lang.String r0 = "Reachable"
            return r0
        L_0x0a88:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0a8f
            java.lang.String r0 = "UniqueID"
            return r0
        L_0x0a8f:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0a94
            return r8
        L_0x0a94:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0a99
            return r7
        L_0x0a99:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0a9e
            return r13
        L_0x0a9e:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0aa3
            return r17
        L_0x0aa3:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0aa8
            return r16
        L_0x0aa8:
            return r22
        L_0x0aa9:
            r39 = 59
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0ade
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0ab6
            java.lang.String r0 = "NumberOfPositions"
            return r0
        L_0x0ab6:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0abd
            java.lang.String r0 = "CurrentPosition"
            return r0
        L_0x0abd:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x0ac4
            java.lang.String r0 = "MultiPressMax"
            return r0
        L_0x0ac4:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0ac9
            return r8
        L_0x0ac9:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0ace
            return r7
        L_0x0ace:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0ad3
            return r13
        L_0x0ad3:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0ad8
            return r17
        L_0x0ad8:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0add
            return r16
        L_0x0add:
            return r22
        L_0x0ade:
            r39 = 60
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0b13
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0aeb
            java.lang.String r0 = "WindowStatus"
            return r0
        L_0x0aeb:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x0af2
            java.lang.String r0 = "AdminFabricIndex"
            return r0
        L_0x0af2:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x0af9
            java.lang.String r0 = "AdminVendorId"
            return r0
        L_0x0af9:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0afe
            return r8
        L_0x0afe:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0b03
            return r7
        L_0x0b03:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0b08
            return r13
        L_0x0b08:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0b0d
            return r17
        L_0x0b0d:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0b12
            return r16
        L_0x0b12:
            return r22
        L_0x0b13:
            r39 = 62
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0b5d
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0b20
            java.lang.String r0 = "NOCs"
            return r0
        L_0x0b20:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0b27
            java.lang.String r0 = "Fabrics"
            return r0
        L_0x0b27:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0b2e
            java.lang.String r0 = "SupportedFabrics"
            return r0
        L_0x0b2e:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0b35
            java.lang.String r0 = "CommissionedFabrics"
            return r0
        L_0x0b35:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0b3c
            java.lang.String r0 = "TrustedRootCertificates"
            return r0
        L_0x0b3c:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0b43
            java.lang.String r0 = "CurrentFabricIndex"
            return r0
        L_0x0b43:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0b48
            return r8
        L_0x0b48:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0b4d
            return r7
        L_0x0b4d:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0b52
            return r13
        L_0x0b52:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0b57
            return r17
        L_0x0b57:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0b5c
            return r16
        L_0x0b5c:
            return r22
        L_0x0b5d:
            r39 = 63
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0b99
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0b6a
            java.lang.String r0 = "GroupKeyMap"
            return r0
        L_0x0b6a:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0b71
            java.lang.String r0 = "GroupTable"
            return r0
        L_0x0b71:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0b78
            java.lang.String r0 = "MaxGroupsPerFabric"
            return r0
        L_0x0b78:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0b7f
            java.lang.String r0 = "MaxGroupKeysPerFabric"
            return r0
        L_0x0b7f:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0b84
            return r8
        L_0x0b84:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0b89
            return r7
        L_0x0b89:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0b8e
            return r13
        L_0x0b8e:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0b93
            return r17
        L_0x0b93:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0b98
            return r16
        L_0x0b98:
            return r22
        L_0x0b99:
            r39 = 64
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0bc0
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0ba6
            java.lang.String r0 = "LabelList"
            return r0
        L_0x0ba6:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0bab
            return r8
        L_0x0bab:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0bb0
            return r7
        L_0x0bb0:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0bb5
            return r13
        L_0x0bb5:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0bba
            return r17
        L_0x0bba:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0bbf
            return r16
        L_0x0bbf:
            return r22
        L_0x0bc0:
            r39 = 65
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0be2
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0bcd
            java.lang.String r0 = "LabelList"
            return r0
        L_0x0bcd:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0bd2
            return r8
        L_0x0bd2:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0bd7
            return r7
        L_0x0bd7:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0bdc
            return r17
        L_0x0bdc:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0be1
            return r16
        L_0x0be1:
            return r22
        L_0x0be2:
            r39 = 69
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0c09
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x0bef
            java.lang.String r0 = "StateValue"
            return r0
        L_0x0bef:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0bf4
            return r8
        L_0x0bf4:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0bf9
            return r7
        L_0x0bf9:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0bfe
            return r13
        L_0x0bfe:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0c03
            return r17
        L_0x0c03:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0c08
            return r16
        L_0x0c08:
            return r22
        L_0x0c09:
            r39 = 80
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0c53
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0c16
            java.lang.String r0 = "Description"
            return r0
        L_0x0c16:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0c1d
            java.lang.String r0 = "StandardNamespace"
            return r0
        L_0x0c1d:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0c24
            java.lang.String r0 = "SupportedModes"
            return r0
        L_0x0c24:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0c2b
            java.lang.String r0 = "CurrentMode"
            return r0
        L_0x0c2b:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0c32
            java.lang.String r0 = "StartUpMode"
            return r0
        L_0x0c32:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0c39
            java.lang.String r0 = "OnMode"
            return r0
        L_0x0c39:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0c3e
            return r8
        L_0x0c3e:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0c43
            return r7
        L_0x0c43:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0c48
            return r13
        L_0x0c48:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0c4d
            return r17
        L_0x0c4d:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0c52
            return r16
        L_0x0c52:
            return r22
        L_0x0c53:
            r39 = 257(0x101, double:1.27E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0d48
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0c60
            java.lang.String r0 = "LockState"
            return r0
        L_0x0c60:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0c67
            java.lang.String r0 = "LockType"
            return r0
        L_0x0c67:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0c6e
            java.lang.String r0 = "ActuatorEnabled"
            return r0
        L_0x0c6e:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0c75
            java.lang.String r0 = "DoorState"
            return r0
        L_0x0c75:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0c7c
            java.lang.String r0 = "NumberOfTotalUsersSupported"
            return r0
        L_0x0c7c:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0c83
            java.lang.String r0 = "NumberOfPINUsersSupported"
            return r0
        L_0x0c83:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0c8c
            java.lang.String r0 = "NumberOfRFIDUsersSupported"
            return r0
        L_0x0c8c:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0c95
            java.lang.String r0 = "NumberOfWeekDaySchedulesSupportedPerUser"
            return r0
        L_0x0c95:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0c9e
            java.lang.String r0 = "NumberOfYearDaySchedulesSupportedPerUser"
            return r0
        L_0x0c9e:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ca7
            java.lang.String r0 = "NumberOfHolidaySchedulesSupported"
            return r0
        L_0x0ca7:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cb0
            java.lang.String r0 = "MaxPINCodeLength"
            return r0
        L_0x0cb0:
            r0 = 24
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cb9
            java.lang.String r0 = "MinPINCodeLength"
            return r0
        L_0x0cb9:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cc2
            java.lang.String r0 = "MaxRFIDCodeLength"
            return r0
        L_0x0cc2:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ccb
            java.lang.String r0 = "MinRFIDCodeLength"
            return r0
        L_0x0ccb:
            r0 = 28
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cd4
            java.lang.String r0 = "NumberOfCredentialsSupportedPerUser"
            return r0
        L_0x0cd4:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cdd
            java.lang.String r0 = "Language"
            return r0
        L_0x0cdd:
            r0 = 35
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ce6
            java.lang.String r0 = "AutoRelockTime"
            return r0
        L_0x0ce6:
            r0 = 36
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cef
            java.lang.String r0 = "SoundVolume"
            return r0
        L_0x0cef:
            r0 = 37
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0cf8
            java.lang.String r0 = "OperatingMode"
            return r0
        L_0x0cf8:
            r0 = 38
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d01
            java.lang.String r0 = "SupportedOperatingModes"
            return r0
        L_0x0d01:
            r0 = 41
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d0a
            java.lang.String r0 = "EnableOneTouchLocking"
            return r0
        L_0x0d0a:
            r0 = 43
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d13
            java.lang.String r0 = "EnablePrivacyModeButton"
            return r0
        L_0x0d13:
            r0 = 48
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d1c
            java.lang.String r0 = "WrongCodeEntryLimit"
            return r0
        L_0x0d1c:
            r0 = 49
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d25
            java.lang.String r0 = "UserCodeTemporaryDisableTime"
            return r0
        L_0x0d25:
            r0 = 51
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d2e
            java.lang.String r0 = "RequirePINforRemoteOperation"
            return r0
        L_0x0d2e:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0d33
            return r8
        L_0x0d33:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0d38
            return r7
        L_0x0d38:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0d3d
            return r13
        L_0x0d3d:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0d42
            return r17
        L_0x0d42:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0d47
            return r16
        L_0x0d47:
            return r22
        L_0x0d48:
            r39 = 258(0x102, double:1.275E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0e18
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0d55
            java.lang.String r0 = "Type"
            return r0
        L_0x0d55:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0d5c
            java.lang.String r0 = "PhysicalClosedLimitLift"
            return r0
        L_0x0d5c:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0d63
            java.lang.String r0 = "PhysicalClosedLimitTilt"
            return r0
        L_0x0d63:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d6a
            java.lang.String r0 = "CurrentPositionLift"
            return r0
        L_0x0d6a:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0d71
            java.lang.String r0 = "CurrentPositionTilt"
            return r0
        L_0x0d71:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0d78
            java.lang.String r0 = "NumberOfActuationsLift"
            return r0
        L_0x0d78:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0d7f
            java.lang.String r0 = "NumberOfActuationsTilt"
            return r0
        L_0x0d7f:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x0d86
            java.lang.String r0 = "ConfigStatus"
            return r0
        L_0x0d86:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0d8d
            java.lang.String r0 = "CurrentPositionLiftPercentage"
            return r0
        L_0x0d8d:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d96
            java.lang.String r0 = "CurrentPositionTiltPercentage"
            return r0
        L_0x0d96:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0d9f
            java.lang.String r0 = "OperationalStatus"
            return r0
        L_0x0d9f:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0da8
            java.lang.String r0 = "TargetPositionLiftPercent100ths"
            return r0
        L_0x0da8:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0db1
            java.lang.String r0 = "TargetPositionTiltPercent100ths"
            return r0
        L_0x0db1:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dba
            java.lang.String r0 = "EndProductType"
            return r0
        L_0x0dba:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dc3
            java.lang.String r0 = "CurrentPositionLiftPercent100ths"
            return r0
        L_0x0dc3:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dcc
            java.lang.String r0 = "CurrentPositionTiltPercent100ths"
            return r0
        L_0x0dcc:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dd5
            java.lang.String r0 = "InstalledOpenLimitLift"
            return r0
        L_0x0dd5:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0ddc
            java.lang.String r0 = "InstalledClosedLimitLift"
            return r0
        L_0x0ddc:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0de3
            java.lang.String r0 = "InstalledOpenLimitTilt"
            return r0
        L_0x0de3:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dec
            java.lang.String r0 = "InstalledClosedLimitTilt"
            return r0
        L_0x0dec:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0df5
            java.lang.String r0 = "Mode"
            return r0
        L_0x0df5:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0dfe
            java.lang.String r0 = "SafetyStatus"
            return r0
        L_0x0dfe:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0e03
            return r8
        L_0x0e03:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0e08
            return r7
        L_0x0e08:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0e0d
            return r13
        L_0x0e0d:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0e12
            return r17
        L_0x0e12:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0e17
            return r16
        L_0x0e17:
            return r22
        L_0x0e18:
            r39 = 259(0x103, double:1.28E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0e56
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0e25
            java.lang.String r0 = "BarrierMovingState"
            return r0
        L_0x0e25:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0e2c
            java.lang.String r0 = "BarrierSafetyStatus"
            return r0
        L_0x0e2c:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0e33
            java.lang.String r0 = "BarrierCapabilities"
            return r0
        L_0x0e33:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0e3c
            java.lang.String r0 = "BarrierPosition"
            return r0
        L_0x0e3c:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0e41
            return r8
        L_0x0e41:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0e46
            return r7
        L_0x0e46:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0e4b
            return r13
        L_0x0e4b:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0e50
            return r17
        L_0x0e50:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0e55
            return r16
        L_0x0e55:
            return r22
        L_0x0e56:
            r39 = 512(0x200, double:2.53E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0f2f
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0e63
            java.lang.String r0 = "MaxPressure"
            return r0
        L_0x0e63:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0e6a
            java.lang.String r0 = "MaxSpeed"
            return r0
        L_0x0e6a:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0e71
            java.lang.String r0 = "MaxFlow"
            return r0
        L_0x0e71:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0e78
            java.lang.String r0 = "MinConstPressure"
            return r0
        L_0x0e78:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0e7f
            java.lang.String r0 = "MaxConstPressure"
            return r0
        L_0x0e7f:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0e86
            java.lang.String r0 = "MinCompPressure"
            return r0
        L_0x0e86:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0e8d
            java.lang.String r0 = "MaxCompPressure"
            return r0
        L_0x0e8d:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x0e94
            java.lang.String r0 = "MinConstSpeed"
            return r0
        L_0x0e94:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x0e9b
            java.lang.String r0 = "MaxConstSpeed"
            return r0
        L_0x0e9b:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ea4
            java.lang.String r0 = "MinConstFlow"
            return r0
        L_0x0ea4:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ead
            java.lang.String r0 = "MaxConstFlow"
            return r0
        L_0x0ead:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0eb6
            java.lang.String r0 = "MinConstTemp"
            return r0
        L_0x0eb6:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ebf
            java.lang.String r0 = "MaxConstTemp"
            return r0
        L_0x0ebf:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ec8
            java.lang.String r0 = "PumpStatus"
            return r0
        L_0x0ec8:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0ecf
            java.lang.String r0 = "EffectiveOperationMode"
            return r0
        L_0x0ecf:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0ed6
            java.lang.String r0 = "EffectiveControlMode"
            return r0
        L_0x0ed6:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0edf
            java.lang.String r0 = "Capacity"
            return r0
        L_0x0edf:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ee8
            java.lang.String r0 = "Speed"
            return r0
        L_0x0ee8:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ef1
            java.lang.String r0 = "LifetimeRunningHours"
            return r0
        L_0x0ef1:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0efa
            java.lang.String r0 = "Power"
            return r0
        L_0x0efa:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f03
            java.lang.String r0 = "LifetimeEnergyConsumed"
            return r0
        L_0x0f03:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f0c
            java.lang.String r0 = "OperationMode"
            return r0
        L_0x0f0c:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f15
            java.lang.String r0 = "ControlMode"
            return r0
        L_0x0f15:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0f1a
            return r8
        L_0x0f1a:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x0f1f
            return r7
        L_0x0f1f:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0f24
            return r13
        L_0x0f24:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0f29
            return r17
        L_0x0f29:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0f2e
            return r16
        L_0x0f2e:
            return r22
        L_0x0f2f:
            r39 = 513(0x201, double:2.535E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x0fd0
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0f3c
            java.lang.String r0 = "LocalTemperature"
            return r0
        L_0x0f3c:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f43
            java.lang.String r0 = "AbsMinHeatSetpointLimit"
            return r0
        L_0x0f43:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0f4a
            java.lang.String r0 = "AbsMaxHeatSetpointLimit"
            return r0
        L_0x0f4a:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x0f51
            java.lang.String r0 = "AbsMinCoolSetpointLimit"
            return r0
        L_0x0f51:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x0f58
            java.lang.String r0 = "AbsMaxCoolSetpointLimit"
            return r0
        L_0x0f58:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x0f5f
            java.lang.String r0 = "OccupiedCoolingSetpoint"
            return r0
        L_0x0f5f:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x0f66
            java.lang.String r0 = "OccupiedHeatingSetpoint"
            return r0
        L_0x0f66:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f6f
            java.lang.String r0 = "MinHeatSetpointLimit"
            return r0
        L_0x0f6f:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f78
            java.lang.String r0 = "MaxHeatSetpointLimit"
            return r0
        L_0x0f78:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f81
            java.lang.String r0 = "MinCoolSetpointLimit"
            return r0
        L_0x0f81:
            r0 = 24
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f8a
            java.lang.String r0 = "MaxCoolSetpointLimit"
            return r0
        L_0x0f8a:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f93
            java.lang.String r0 = "MinSetpointDeadBand"
            return r0
        L_0x0f93:
            r0 = 27
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0f9c
            java.lang.String r0 = "ControlSequenceOfOperation"
            return r0
        L_0x0f9c:
            r0 = 28
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0fa5
            java.lang.String r0 = "SystemMode"
            return r0
        L_0x0fa5:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0fae
            java.lang.String r0 = "StartOfWeek"
            return r0
        L_0x0fae:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0fb7
            java.lang.String r0 = "NumberOfWeeklyTransitions"
            return r0
        L_0x0fb7:
            r0 = 34
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0fc0
            java.lang.String r0 = "NumberOfDailyTransitions"
            return r0
        L_0x0fc0:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x0fc5
            return r13
        L_0x0fc5:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x0fca
            return r17
        L_0x0fca:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x0fcf
            return r16
        L_0x0fcf:
            return r22
        L_0x0fd0:
            r39 = 514(0x202, double:2.54E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1041
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x0fdd
            java.lang.String r0 = "FanMode"
            return r0
        L_0x0fdd:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x0fe4
            java.lang.String r0 = "FanModeSequence"
            return r0
        L_0x0fe4:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x0feb
            java.lang.String r0 = "PercentSetting"
            return r0
        L_0x0feb:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0ff2
            java.lang.String r0 = "PercentCurrent"
            return r0
        L_0x0ff2:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x0ff9
            java.lang.String r0 = "SpeedMax"
            return r0
        L_0x0ff9:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x1000
            java.lang.String r0 = "SpeedSetting"
            return r0
        L_0x1000:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x1007
            java.lang.String r0 = "SpeedCurrent"
            return r0
        L_0x1007:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x100e
            java.lang.String r0 = "RockSupport"
            return r0
        L_0x100e:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x1015
            java.lang.String r0 = "RockSetting"
            return r0
        L_0x1015:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x101e
            java.lang.String r0 = "WindSupport"
            return r0
        L_0x101e:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1027
            java.lang.String r0 = "WindSetting"
            return r0
        L_0x1027:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x102c
            return r8
        L_0x102c:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1031
            return r7
        L_0x1031:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1036
            return r13
        L_0x1036:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x103b
            return r17
        L_0x103b:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1040
            return r16
        L_0x1040:
            return r22
        L_0x1041:
            r39 = 516(0x204, double:2.55E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1076
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x104e
            java.lang.String r0 = "TemperatureDisplayMode"
            return r0
        L_0x104e:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x1055
            java.lang.String r0 = "KeypadLockout"
            return r0
        L_0x1055:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x105c
            java.lang.String r0 = "ScheduleProgrammingVisibility"
            return r0
        L_0x105c:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1061
            return r8
        L_0x1061:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1066
            return r7
        L_0x1066:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x106b
            return r13
        L_0x106b:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1070
            return r17
        L_0x1070:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1075
            return r16
        L_0x1075:
            return r22
        L_0x1076:
            r39 = 768(0x300, double:3.794E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1254
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x1083
            java.lang.String r0 = "CurrentHue"
            return r0
        L_0x1083:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x108a
            java.lang.String r0 = "CurrentSaturation"
            return r0
        L_0x108a:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1091
            java.lang.String r0 = "RemainingTime"
            return r0
        L_0x1091:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1098
            java.lang.String r0 = "CurrentX"
            return r0
        L_0x1098:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x109f
            java.lang.String r0 = "CurrentY"
            return r0
        L_0x109f:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x10a6
            java.lang.String r0 = "DriftCompensation"
            return r0
        L_0x10a6:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x10ad
            java.lang.String r0 = "CompensationText"
            return r0
        L_0x10ad:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x10b4
            java.lang.String r0 = "ColorTemperatureMireds"
            return r0
        L_0x10b4:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x10bb
            java.lang.String r0 = "ColorMode"
            return r0
        L_0x10bb:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10c4
            java.lang.String r0 = "Options"
            return r0
        L_0x10c4:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10cd
            java.lang.String r0 = "NumberOfPrimaries"
            return r0
        L_0x10cd:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x10d4
            java.lang.String r0 = "Primary1X"
            return r0
        L_0x10d4:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x10db
            java.lang.String r0 = "Primary1Y"
            return r0
        L_0x10db:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10e4
            java.lang.String r0 = "Primary1Intensity"
            return r0
        L_0x10e4:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10ed
            java.lang.String r0 = "Primary2X"
            return r0
        L_0x10ed:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10f6
            java.lang.String r0 = "Primary2Y"
            return r0
        L_0x10f6:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x10ff
            java.lang.String r0 = "Primary2Intensity"
            return r0
        L_0x10ff:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1108
            java.lang.String r0 = "Primary3X"
            return r0
        L_0x1108:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1111
            java.lang.String r0 = "Primary3Y"
            return r0
        L_0x1111:
            r0 = 27
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x111a
            java.lang.String r0 = "Primary3Intensity"
            return r0
        L_0x111a:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1123
            java.lang.String r0 = "Primary4X"
            return r0
        L_0x1123:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x112c
            java.lang.String r0 = "Primary4Y"
            return r0
        L_0x112c:
            r0 = 34
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1135
            java.lang.String r0 = "Primary4Intensity"
            return r0
        L_0x1135:
            r0 = 36
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x113e
            java.lang.String r0 = "Primary5X"
            return r0
        L_0x113e:
            r0 = 37
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1147
            java.lang.String r0 = "Primary5Y"
            return r0
        L_0x1147:
            r0 = 38
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1150
            java.lang.String r0 = "Primary5Intensity"
            return r0
        L_0x1150:
            r0 = 40
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1159
            java.lang.String r0 = "Primary6X"
            return r0
        L_0x1159:
            r0 = 41
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1162
            java.lang.String r0 = "Primary6Y"
            return r0
        L_0x1162:
            r0 = 42
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x116b
            java.lang.String r0 = "Primary6Intensity"
            return r0
        L_0x116b:
            r0 = 48
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1174
            java.lang.String r0 = "WhitePointX"
            return r0
        L_0x1174:
            r0 = 49
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x117d
            java.lang.String r0 = "WhitePointY"
            return r0
        L_0x117d:
            r0 = 50
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1186
            java.lang.String r0 = "ColorPointRX"
            return r0
        L_0x1186:
            r0 = 51
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x118f
            java.lang.String r0 = "ColorPointRY"
            return r0
        L_0x118f:
            r0 = 52
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1198
            java.lang.String r0 = "ColorPointRIntensity"
            return r0
        L_0x1198:
            r0 = 54
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11a1
            java.lang.String r0 = "ColorPointGX"
            return r0
        L_0x11a1:
            r0 = 55
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11aa
            java.lang.String r0 = "ColorPointGY"
            return r0
        L_0x11aa:
            r0 = 56
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11b3
            java.lang.String r0 = "ColorPointGIntensity"
            return r0
        L_0x11b3:
            r0 = 58
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11bc
            java.lang.String r0 = "ColorPointBX"
            return r0
        L_0x11bc:
            r0 = 59
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11c5
            java.lang.String r0 = "ColorPointBY"
            return r0
        L_0x11c5:
            r0 = 60
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11ce
            java.lang.String r0 = "ColorPointBIntensity"
            return r0
        L_0x11ce:
            r0 = 16384(0x4000, double:8.0948E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11d7
            java.lang.String r0 = "EnhancedCurrentHue"
            return r0
        L_0x11d7:
            r0 = 16385(0x4001, double:8.0953E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11e0
            java.lang.String r0 = "EnhancedColorMode"
            return r0
        L_0x11e0:
            r0 = 16386(0x4002, double:8.096E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11e9
            java.lang.String r0 = "ColorLoopActive"
            return r0
        L_0x11e9:
            r0 = 16387(0x4003, double:8.0963E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11f2
            java.lang.String r0 = "ColorLoopDirection"
            return r0
        L_0x11f2:
            r0 = 16388(0x4004, double:8.0967E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x11fb
            java.lang.String r0 = "ColorLoopTime"
            return r0
        L_0x11fb:
            r0 = 16389(0x4005, double:8.097E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1204
            java.lang.String r0 = "ColorLoopStartEnhancedHue"
            return r0
        L_0x1204:
            r0 = 16390(0x4006, double:8.0977E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x120d
            java.lang.String r0 = "ColorLoopStoredEnhancedHue"
            return r0
        L_0x120d:
            r0 = 16394(0x400a, double:8.0997E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1216
            java.lang.String r0 = "ColorCapabilities"
            return r0
        L_0x1216:
            r0 = 16395(0x400b, double:8.1E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x121f
            java.lang.String r0 = "ColorTempPhysicalMinMireds"
            return r0
        L_0x121f:
            r0 = 16396(0x400c, double:8.1007E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1228
            java.lang.String r0 = "ColorTempPhysicalMaxMireds"
            return r0
        L_0x1228:
            r0 = 16397(0x400d, double:8.101E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1231
            java.lang.String r0 = "CoupleColorTempToLevelMinMireds"
            return r0
        L_0x1231:
            r0 = 16400(0x4010, double:8.1027E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x123a
            java.lang.String r0 = "StartUpColorTemperatureMireds"
            return r0
        L_0x123a:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x123f
            return r8
        L_0x123f:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1244
            return r7
        L_0x1244:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1249
            return r13
        L_0x1249:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x124e
            return r17
        L_0x124e:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1253
            return r16
        L_0x1253:
            return r22
        L_0x1254:
            r39 = 769(0x301, double:3.8E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x12ea
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x1261
            java.lang.String r0 = "PhysicalMinLevel"
            return r0
        L_0x1261:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x1268
            java.lang.String r0 = "PhysicalMaxLevel"
            return r0
        L_0x1268:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x126f
            java.lang.String r0 = "BallastStatus"
            return r0
        L_0x126f:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1278
            java.lang.String r0 = "MinLevel"
            return r0
        L_0x1278:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x127f
            java.lang.String r0 = "MaxLevel"
            return r0
        L_0x127f:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1288
            java.lang.String r0 = "IntrinsicBalanceFactor"
            return r0
        L_0x1288:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1291
            java.lang.String r0 = "BallastFactorAdjustment"
            return r0
        L_0x1291:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x129a
            java.lang.String r0 = "LampQuantity"
            return r0
        L_0x129a:
            r0 = 48
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12a3
            java.lang.String r0 = "LampType"
            return r0
        L_0x12a3:
            r0 = 49
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12ac
            java.lang.String r0 = "LampManufacturer"
            return r0
        L_0x12ac:
            r0 = 50
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12b5
            java.lang.String r0 = "LampRatedHours"
            return r0
        L_0x12b5:
            r0 = 51
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12be
            java.lang.String r0 = "LampBurnHours"
            return r0
        L_0x12be:
            r0 = 52
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12c7
            java.lang.String r0 = "LampAlarmMode"
            return r0
        L_0x12c7:
            r0 = 53
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x12d0
            java.lang.String r0 = "LampBurnHoursTripPoint"
            return r0
        L_0x12d0:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x12d5
            return r8
        L_0x12d5:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x12da
            return r7
        L_0x12da:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x12df
            return r13
        L_0x12df:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x12e4
            return r17
        L_0x12e4:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x12e9
            return r16
        L_0x12e9:
            return r22
        L_0x12ea:
            r39 = 1024(0x400, double:5.06E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x132d
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x12f7
            java.lang.String r0 = "MeasuredValue"
            return r0
        L_0x12f7:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x12fe
            java.lang.String r0 = "MinMeasuredValue"
            return r0
        L_0x12fe:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1305
            java.lang.String r0 = "MaxMeasuredValue"
            return r0
        L_0x1305:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x130c
            java.lang.String r0 = "Tolerance"
            return r0
        L_0x130c:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x1313
            java.lang.String r0 = "LightSensorType"
            return r0
        L_0x1313:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1318
            return r8
        L_0x1318:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x131d
            return r7
        L_0x131d:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1322
            return r13
        L_0x1322:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1327
            return r17
        L_0x1327:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x132c
            return r16
        L_0x132c:
            return r22
        L_0x132d:
            r39 = 1026(0x402, double:5.07E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x135f
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x133a
            java.lang.String r0 = "MeasuredValue"
            return r0
        L_0x133a:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x1341
            java.lang.String r0 = "MinMeasuredValue"
            return r0
        L_0x1341:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1348
            java.lang.String r0 = "MaxMeasuredValue"
            return r0
        L_0x1348:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x134f
            java.lang.String r0 = "Tolerance"
            return r0
        L_0x134f:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1354
            return r13
        L_0x1354:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1359
            return r17
        L_0x1359:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x135e
            return r16
        L_0x135e:
            return r22
        L_0x135f:
            r39 = 1027(0x403, double:5.074E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x13ba
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x136c
            java.lang.String r0 = "MeasuredValue"
            return r0
        L_0x136c:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x1373
            java.lang.String r0 = "MinMeasuredValue"
            return r0
        L_0x1373:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x137a
            java.lang.String r0 = "MaxMeasuredValue"
            return r0
        L_0x137a:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1381
            java.lang.String r0 = "Tolerance"
            return r0
        L_0x1381:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x138a
            java.lang.String r0 = "ScaledValue"
            return r0
        L_0x138a:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x1391
            java.lang.String r0 = "MinScaledValue"
            return r0
        L_0x1391:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x1398
            java.lang.String r0 = "MaxScaledValue"
            return r0
        L_0x1398:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x13a1
            java.lang.String r0 = "ScaledTolerance"
            return r0
        L_0x13a1:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x13aa
            java.lang.String r0 = "Scale"
            return r0
        L_0x13aa:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x13af
            return r13
        L_0x13af:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x13b4
            return r17
        L_0x13b4:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x13b9
            return r16
        L_0x13b9:
            return r22
        L_0x13ba:
            r39 = 1028(0x404, double:5.08E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x13f6
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x13c7
            java.lang.String r0 = "MeasuredValue"
            return r0
        L_0x13c7:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x13ce
            java.lang.String r0 = "MinMeasuredValue"
            return r0
        L_0x13ce:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x13d5
            java.lang.String r0 = "MaxMeasuredValue"
            return r0
        L_0x13d5:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x13dc
            java.lang.String r0 = "Tolerance"
            return r0
        L_0x13dc:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x13e1
            return r8
        L_0x13e1:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x13e6
            return r7
        L_0x13e6:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x13eb
            return r13
        L_0x13eb:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x13f0
            return r17
        L_0x13f0:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x13f5
            return r16
        L_0x13f5:
            return r22
        L_0x13f6:
            r39 = 1029(0x405, double:5.084E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1432
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x1403
            java.lang.String r0 = "MeasuredValue"
            return r0
        L_0x1403:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x140a
            java.lang.String r0 = "MinMeasuredValue"
            return r0
        L_0x140a:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1411
            java.lang.String r0 = "MaxMeasuredValue"
            return r0
        L_0x1411:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1418
            java.lang.String r0 = "Tolerance"
            return r0
        L_0x1418:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x141d
            return r8
        L_0x141d:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1422
            return r7
        L_0x1422:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1427
            return r13
        L_0x1427:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x142c
            return r17
        L_0x142c:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1431
            return r16
        L_0x1431:
            return r22
        L_0x1432:
            r39 = 1030(0x406, double:5.09E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1467
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x143f
            java.lang.String r0 = "Occupancy"
            return r0
        L_0x143f:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x1446
            java.lang.String r0 = "OccupancySensorType"
            return r0
        L_0x1446:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x144d
            java.lang.String r0 = "OccupancySensorTypeBitmap"
            return r0
        L_0x144d:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1452
            return r8
        L_0x1452:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1457
            return r7
        L_0x1457:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x145c
            return r13
        L_0x145c:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1461
            return r17
        L_0x1461:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1466
            return r16
        L_0x1466:
            return r22
        L_0x1467:
            r39 = 1283(0x503, double:6.34E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x148e
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x1474
            java.lang.String r0 = "MACAddress"
            return r0
        L_0x1474:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1479
            return r8
        L_0x1479:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x147e
            return r7
        L_0x147e:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1483
            return r13
        L_0x1483:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1488
            return r17
        L_0x1488:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x148d
            return r16
        L_0x148d:
            return r22
        L_0x148e:
            r39 = 1284(0x504, double:6.344E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x14c3
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x149b
            java.lang.String r0 = "ChannelList"
            return r0
        L_0x149b:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x14a2
            java.lang.String r0 = "Lineup"
            return r0
        L_0x14a2:
            int r0 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r0 != 0) goto L_0x14a9
            java.lang.String r0 = "CurrentChannel"
            return r0
        L_0x14a9:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x14ae
            return r8
        L_0x14ae:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x14b3
            return r7
        L_0x14b3:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x14b8
            return r13
        L_0x14b8:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x14bd
            return r17
        L_0x14bd:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x14c2
            return r16
        L_0x14c2:
            return r22
        L_0x14c3:
            r39 = 1285(0x505, double:6.35E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x14f1
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x14d0
            java.lang.String r0 = "TargetList"
            return r0
        L_0x14d0:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x14d7
            java.lang.String r0 = "CurrentTarget"
            return r0
        L_0x14d7:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x14dc
            return r8
        L_0x14dc:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x14e1
            return r7
        L_0x14e1:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x14e6
            return r13
        L_0x14e6:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x14eb
            return r17
        L_0x14eb:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x14f0
            return r16
        L_0x14f0:
            return r22
        L_0x14f1:
            r39 = 1286(0x506, double:6.354E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1542
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x14fe
            java.lang.String r0 = "CurrentState"
            return r0
        L_0x14fe:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x1505
            java.lang.String r0 = "StartTime"
            return r0
        L_0x1505:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x150c
            java.lang.String r0 = "Duration"
            return r0
        L_0x150c:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1513
            java.lang.String r0 = "SampledPosition"
            return r0
        L_0x1513:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x151a
            java.lang.String r0 = "PlaybackSpeed"
            return r0
        L_0x151a:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x1521
            java.lang.String r0 = "SeekRangeEnd"
            return r0
        L_0x1521:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x1528
            java.lang.String r0 = "SeekRangeStart"
            return r0
        L_0x1528:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x152d
            return r8
        L_0x152d:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1532
            return r7
        L_0x1532:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1537
            return r13
        L_0x1537:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x153c
            return r17
        L_0x153c:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1541
            return r16
        L_0x1541:
            return r22
        L_0x1542:
            r39 = 1287(0x507, double:6.36E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1570
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x154f
            java.lang.String r0 = "InputList"
            return r0
        L_0x154f:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x1556
            java.lang.String r0 = "CurrentInput"
            return r0
        L_0x1556:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x155b
            return r8
        L_0x155b:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1560
            return r7
        L_0x1560:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1565
            return r13
        L_0x1565:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x156a
            return r17
        L_0x156a:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x156f
            return r16
        L_0x156f:
            return r22
        L_0x1570:
            r39 = 1288(0x508, double:6.364E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1590
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x157b
            return r8
        L_0x157b:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1580
            return r7
        L_0x1580:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1585
            return r13
        L_0x1585:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x158a
            return r17
        L_0x158a:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x158f
            return r16
        L_0x158f:
            return r22
        L_0x1590:
            r39 = 1289(0x509, double:6.37E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x15b0
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x159b
            return r8
        L_0x159b:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x15a0
            return r7
        L_0x15a0:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x15a5
            return r13
        L_0x15a5:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x15aa
            return r17
        L_0x15aa:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x15af
            return r16
        L_0x15af:
            return r22
        L_0x15b0:
            r39 = 1290(0x50a, double:6.373E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x15de
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x15bd
            java.lang.String r0 = "AcceptHeader"
            return r0
        L_0x15bd:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x15c4
            java.lang.String r0 = "SupportedStreamingProtocols"
            return r0
        L_0x15c4:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x15c9
            return r8
        L_0x15c9:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x15ce
            return r7
        L_0x15ce:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x15d3
            return r13
        L_0x15d3:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x15d8
            return r17
        L_0x15d8:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x15dd
            return r16
        L_0x15dd:
            return r22
        L_0x15de:
            r39 = 1291(0x50b, double:6.38E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x160c
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x15eb
            java.lang.String r0 = "OutputList"
            return r0
        L_0x15eb:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x15f2
            java.lang.String r0 = "CurrentOutput"
            return r0
        L_0x15f2:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x15f7
            return r8
        L_0x15f7:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x15fc
            return r7
        L_0x15fc:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1601
            return r13
        L_0x1601:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1606
            return r17
        L_0x1606:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x160b
            return r16
        L_0x160b:
            return r22
        L_0x160c:
            r39 = 1292(0x50c, double:6.383E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x163a
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x1619
            java.lang.String r0 = "CatalogList"
            return r0
        L_0x1619:
            int r0 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r0 != 0) goto L_0x1620
            java.lang.String r0 = "CurrentApp"
            return r0
        L_0x1620:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1625
            return r8
        L_0x1625:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x162a
            return r7
        L_0x162a:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x162f
            return r13
        L_0x162f:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1634
            return r17
        L_0x1634:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1639
            return r16
        L_0x1639:
            return r22
        L_0x163a:
            r39 = 1293(0x50d, double:6.39E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1692
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x1647
            java.lang.String r0 = "VendorName"
            return r0
        L_0x1647:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x164e
            java.lang.String r0 = "VendorID"
            return r0
        L_0x164e:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1655
            java.lang.String r0 = "ApplicationName"
            return r0
        L_0x1655:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x165c
            java.lang.String r0 = "ProductID"
            return r0
        L_0x165c:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x1663
            java.lang.String r0 = "Application"
            return r0
        L_0x1663:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x166a
            java.lang.String r0 = "Status"
            return r0
        L_0x166a:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x1671
            java.lang.String r0 = "ApplicationVersion"
            return r0
        L_0x1671:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x1678
            java.lang.String r0 = "AllowedVendorList"
            return r0
        L_0x1678:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x167d
            return r8
        L_0x167d:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1682
            return r7
        L_0x1682:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1687
            return r13
        L_0x1687:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x168c
            return r17
        L_0x168c:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1691
            return r16
        L_0x1691:
            return r22
        L_0x1692:
            r39 = 1294(0x50e, double:6.393E-321)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x16b2
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x169d
            return r8
        L_0x169d:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x16a2
            return r7
        L_0x16a2:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x16a7
            return r13
        L_0x16a7:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x16ac
            return r17
        L_0x16ac:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x16b1
            return r16
        L_0x16b1:
            return r22
        L_0x16b2:
            r39 = 2820(0xb04, double:1.3933E-320)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1733
            int r0 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r0 != 0) goto L_0x16bf
            java.lang.String r0 = "MeasurementType"
            return r0
        L_0x16bf:
            r0 = 772(0x304, double:3.814E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16c8
            java.lang.String r0 = "TotalActivePower"
            return r0
        L_0x16c8:
            r0 = 1285(0x505, double:6.35E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16d1
            java.lang.String r0 = "RmsVoltage"
            return r0
        L_0x16d1:
            r0 = 1286(0x506, double:6.354E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16da
            java.lang.String r0 = "RmsVoltageMin"
            return r0
        L_0x16da:
            r0 = 1287(0x507, double:6.36E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16e3
            java.lang.String r0 = "RmsVoltageMax"
            return r0
        L_0x16e3:
            r0 = 1288(0x508, double:6.364E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16ec
            java.lang.String r0 = "RmsCurrent"
            return r0
        L_0x16ec:
            r0 = 1289(0x509, double:6.37E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16f5
            java.lang.String r0 = "RmsCurrentMin"
            return r0
        L_0x16f5:
            r0 = 1290(0x50a, double:6.373E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x16fe
            java.lang.String r0 = "RmsCurrentMax"
            return r0
        L_0x16fe:
            r0 = 1291(0x50b, double:6.38E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1707
            java.lang.String r0 = "ActivePower"
            return r0
        L_0x1707:
            r0 = 1292(0x50c, double:6.383E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1710
            java.lang.String r0 = "ActivePowerMin"
            return r0
        L_0x1710:
            r0 = 1293(0x50d, double:6.39E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1719
            java.lang.String r0 = "ActivePowerMax"
            return r0
        L_0x1719:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x171e
            return r8
        L_0x171e:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1723
            return r7
        L_0x1723:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1728
            return r13
        L_0x1728:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x172d
            return r17
        L_0x172d:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1732
            return r16
        L_0x1732:
            return r22
        L_0x1733:
            r39 = 4294048773(0xfff1fc05, double:2.1215419803E-314)
            int r2 = (r41 > r39 ? 1 : (r41 == r39 ? 0 : -1))
            if (r2 != 0) goto L_0x1a18
            int r2 = (r43 > r5 ? 1 : (r43 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x1743
            java.lang.String r0 = "Boolean"
            return r0
        L_0x1743:
            int r2 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x174a
            java.lang.String r0 = "Bitmap8"
            return r0
        L_0x174a:
            int r2 = (r43 > r27 ? 1 : (r43 == r27 ? 0 : -1))
            if (r2 != 0) goto L_0x1751
            java.lang.String r0 = "Bitmap16"
            return r0
        L_0x1751:
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1758
            java.lang.String r0 = "Bitmap32"
            return r0
        L_0x1758:
            int r0 = (r43 > r23 ? 1 : (r43 == r23 ? 0 : -1))
            if (r0 != 0) goto L_0x175f
            java.lang.String r0 = "Bitmap64"
            return r0
        L_0x175f:
            int r0 = (r43 > r25 ? 1 : (r43 == r25 ? 0 : -1))
            if (r0 != 0) goto L_0x1766
            java.lang.String r0 = "Int8u"
            return r0
        L_0x1766:
            int r0 = (r43 > r29 ? 1 : (r43 == r29 ? 0 : -1))
            if (r0 != 0) goto L_0x176d
            java.lang.String r0 = "Int16u"
            return r0
        L_0x176d:
            int r0 = (r43 > r31 ? 1 : (r43 == r31 ? 0 : -1))
            if (r0 != 0) goto L_0x1774
            java.lang.String r0 = "Int24u"
            return r0
        L_0x1774:
            int r0 = (r43 > r33 ? 1 : (r43 == r33 ? 0 : -1))
            if (r0 != 0) goto L_0x177b
            java.lang.String r0 = "Int32u"
            return r0
        L_0x177b:
            r0 = 9
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1784
            java.lang.String r0 = "Int40u"
            return r0
        L_0x1784:
            r0 = 10
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x178d
            java.lang.String r0 = "Int48u"
            return r0
        L_0x178d:
            r0 = 11
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1796
            java.lang.String r0 = "Int56u"
            return r0
        L_0x1796:
            r0 = 12
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x179f
            java.lang.String r0 = "Int64u"
            return r0
        L_0x179f:
            r0 = 13
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17a8
            java.lang.String r0 = "Int8s"
            return r0
        L_0x17a8:
            r0 = 14
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17b1
            java.lang.String r0 = "Int16s"
            return r0
        L_0x17b1:
            r0 = 15
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17ba
            java.lang.String r0 = "Int24s"
            return r0
        L_0x17ba:
            r0 = 16
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17c3
            java.lang.String r0 = "Int32s"
            return r0
        L_0x17c3:
            int r0 = (r43 > r37 ? 1 : (r43 == r37 ? 0 : -1))
            if (r0 != 0) goto L_0x17ca
            java.lang.String r0 = "Int40s"
            return r0
        L_0x17ca:
            int r0 = (r43 > r35 ? 1 : (r43 == r35 ? 0 : -1))
            if (r0 != 0) goto L_0x17d1
            java.lang.String r0 = "Int48s"
            return r0
        L_0x17d1:
            r0 = 19
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17da
            java.lang.String r0 = "Int56s"
            return r0
        L_0x17da:
            r0 = 20
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17e3
            java.lang.String r0 = "Int64s"
            return r0
        L_0x17e3:
            r0 = 21
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17ec
            java.lang.String r0 = "Enum8"
            return r0
        L_0x17ec:
            r0 = 22
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17f5
            java.lang.String r0 = "Enum16"
            return r0
        L_0x17f5:
            r0 = 23
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x17fe
            java.lang.String r0 = "FloatSingle"
            return r0
        L_0x17fe:
            r0 = 24
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1807
            java.lang.String r0 = "FloatDouble"
            return r0
        L_0x1807:
            r0 = 25
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1810
            java.lang.String r0 = "OctetString"
            return r0
        L_0x1810:
            r0 = 26
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1819
            java.lang.String r0 = "ListInt8u"
            return r0
        L_0x1819:
            r0 = 27
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1822
            java.lang.String r0 = "ListOctetString"
            return r0
        L_0x1822:
            r0 = 28
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x182b
            java.lang.String r0 = "ListStructOctetString"
            return r0
        L_0x182b:
            r0 = 29
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1834
            java.lang.String r0 = "LongOctetString"
            return r0
        L_0x1834:
            r0 = 30
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x183d
            java.lang.String r0 = "CharString"
            return r0
        L_0x183d:
            r0 = 31
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1846
            java.lang.String r0 = "LongCharString"
            return r0
        L_0x1846:
            r0 = 32
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x184f
            java.lang.String r0 = "EpochUs"
            return r0
        L_0x184f:
            r0 = 33
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1858
            java.lang.String r0 = "EpochS"
            return r0
        L_0x1858:
            r0 = 34
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1861
            java.lang.String r0 = "VendorId"
            return r0
        L_0x1861:
            r0 = 35
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x186a
            java.lang.String r0 = "ListNullablesAndOptionalsStruct"
            return r0
        L_0x186a:
            r0 = 36
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1873
            java.lang.String r0 = "EnumAttr"
            return r0
        L_0x1873:
            r0 = 37
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x187c
            java.lang.String r0 = "StructAttr"
            return r0
        L_0x187c:
            r0 = 38
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1885
            java.lang.String r0 = "RangeRestrictedInt8u"
            return r0
        L_0x1885:
            r0 = 39
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x188e
            java.lang.String r0 = "RangeRestrictedInt8s"
            return r0
        L_0x188e:
            r0 = 40
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1897
            java.lang.String r0 = "RangeRestrictedInt16u"
            return r0
        L_0x1897:
            r0 = 41
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18a0
            java.lang.String r0 = "RangeRestrictedInt16s"
            return r0
        L_0x18a0:
            r0 = 42
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18a9
            java.lang.String r0 = "ListLongOctetString"
            return r0
        L_0x18a9:
            r0 = 43
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18b2
            java.lang.String r0 = "ListFabricScoped"
            return r0
        L_0x18b2:
            r0 = 48
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18bb
            java.lang.String r0 = "TimedWriteBoolean"
            return r0
        L_0x18bb:
            r0 = 49
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18c4
            java.lang.String r0 = "GeneralErrorBoolean"
            return r0
        L_0x18c4:
            r0 = 50
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18cd
            java.lang.String r0 = "ClusterErrorBoolean"
            return r0
        L_0x18cd:
            r0 = 255(0xff, double:1.26E-321)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18d6
            java.lang.String r0 = "Unsupported"
            return r0
        L_0x18d6:
            r0 = 16384(0x4000, double:8.0948E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18df
            java.lang.String r0 = "NullableBoolean"
            return r0
        L_0x18df:
            r0 = 16385(0x4001, double:8.0953E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18e8
            java.lang.String r0 = "NullableBitmap8"
            return r0
        L_0x18e8:
            r0 = 16386(0x4002, double:8.096E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18f1
            java.lang.String r0 = "NullableBitmap16"
            return r0
        L_0x18f1:
            r0 = 16387(0x4003, double:8.0963E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x18fa
            java.lang.String r0 = "NullableBitmap32"
            return r0
        L_0x18fa:
            r0 = 16388(0x4004, double:8.0967E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1903
            java.lang.String r0 = "NullableBitmap64"
            return r0
        L_0x1903:
            r0 = 16389(0x4005, double:8.097E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x190c
            java.lang.String r0 = "NullableInt8u"
            return r0
        L_0x190c:
            r0 = 16390(0x4006, double:8.0977E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1915
            java.lang.String r0 = "NullableInt16u"
            return r0
        L_0x1915:
            r0 = 16391(0x4007, double:8.098E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x191e
            java.lang.String r0 = "NullableInt24u"
            return r0
        L_0x191e:
            r0 = 16392(0x4008, double:8.0987E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1927
            java.lang.String r0 = "NullableInt32u"
            return r0
        L_0x1927:
            r0 = 16393(0x4009, double:8.099E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1930
            java.lang.String r0 = "NullableInt40u"
            return r0
        L_0x1930:
            r0 = 16394(0x400a, double:8.0997E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1939
            java.lang.String r0 = "NullableInt48u"
            return r0
        L_0x1939:
            r0 = 16395(0x400b, double:8.1E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1942
            java.lang.String r0 = "NullableInt56u"
            return r0
        L_0x1942:
            r0 = 16396(0x400c, double:8.1007E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x194b
            java.lang.String r0 = "NullableInt64u"
            return r0
        L_0x194b:
            r0 = 16397(0x400d, double:8.101E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1954
            java.lang.String r0 = "NullableInt8s"
            return r0
        L_0x1954:
            r0 = 16398(0x400e, double:8.1017E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x195d
            java.lang.String r0 = "NullableInt16s"
            return r0
        L_0x195d:
            r0 = 16399(0x400f, double:8.102E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1966
            java.lang.String r0 = "NullableInt24s"
            return r0
        L_0x1966:
            r0 = 16400(0x4010, double:8.1027E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x196f
            java.lang.String r0 = "NullableInt32s"
            return r0
        L_0x196f:
            r0 = 16401(0x4011, double:8.103E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1978
            java.lang.String r0 = "NullableInt40s"
            return r0
        L_0x1978:
            r0 = 16402(0x4012, double:8.1037E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1981
            java.lang.String r0 = "NullableInt48s"
            return r0
        L_0x1981:
            r0 = 16403(0x4013, double:8.104E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x198a
            java.lang.String r0 = "NullableInt56s"
            return r0
        L_0x198a:
            r0 = 16404(0x4014, double:8.1047E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x1993
            java.lang.String r0 = "NullableInt64s"
            return r0
        L_0x1993:
            r0 = 16405(0x4015, double:8.105E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x199c
            java.lang.String r0 = "NullableEnum8"
            return r0
        L_0x199c:
            r0 = 16406(0x4016, double:8.1056E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19a5
            java.lang.String r0 = "NullableEnum16"
            return r0
        L_0x19a5:
            r0 = 16407(0x4017, double:8.106E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19ae
            java.lang.String r0 = "NullableFloatSingle"
            return r0
        L_0x19ae:
            r0 = 16408(0x4018, double:8.1066E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19b7
            java.lang.String r0 = "NullableFloatDouble"
            return r0
        L_0x19b7:
            r0 = 16409(0x4019, double:8.107E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19c0
            java.lang.String r0 = "NullableOctetString"
            return r0
        L_0x19c0:
            r0 = 16414(0x401e, double:8.1096E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19c9
            java.lang.String r0 = "NullableCharString"
            return r0
        L_0x19c9:
            r0 = 16420(0x4024, double:8.1126E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19d2
            java.lang.String r0 = "NullableEnumAttr"
            return r0
        L_0x19d2:
            r0 = 16421(0x4025, double:8.113E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19db
            java.lang.String r0 = "NullableStruct"
            return r0
        L_0x19db:
            r0 = 16422(0x4026, double:8.1135E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19e4
            java.lang.String r0 = "NullableRangeRestrictedInt8u"
            return r0
        L_0x19e4:
            r0 = 16423(0x4027, double:8.114E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19ed
            java.lang.String r0 = "NullableRangeRestrictedInt8s"
            return r0
        L_0x19ed:
            r0 = 16424(0x4028, double:8.1145E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19f6
            java.lang.String r0 = "NullableRangeRestrictedInt16u"
            return r0
        L_0x19f6:
            r0 = 16425(0x4029, double:8.115E-320)
            int r0 = (r43 > r0 ? 1 : (r43 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x19ff
            java.lang.String r0 = "NullableRangeRestrictedInt16s"
            return r0
        L_0x19ff:
            int r0 = (r43 > r11 ? 1 : (r43 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x1a04
            return r8
        L_0x1a04:
            int r0 = (r43 > r9 ? 1 : (r43 == r9 ? 0 : -1))
            if (r0 != 0) goto L_0x1a09
            return r7
        L_0x1a09:
            int r0 = (r43 > r14 ? 1 : (r43 == r14 ? 0 : -1))
            if (r0 != 0) goto L_0x1a0e
            return r13
        L_0x1a0e:
            int r0 = (r43 > r20 ? 1 : (r43 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x1a13
            return r17
        L_0x1a13:
            int r0 = (r43 > r18 ? 1 : (r43 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x1a18
            return r16
        L_0x1a18:
            return r22
        */
        throw new UnsupportedOperationException("Method not decompiled: chip.devicecontroller.ChipIdLookup.attributeIdToName(long, long):java.lang.String");
    }

    public static String clusterIdToName(long j10) {
        return j10 == 3 ? "Identify" : j10 == 4 ? "Groups" : j10 == 5 ? "Scenes" : j10 == 6 ? "OnOff" : j10 == 7 ? "OnOffSwitchConfiguration" : j10 == 8 ? "LevelControl" : j10 == 15 ? "BinaryInputBasic" : j10 == 29 ? "Descriptor" : j10 == 30 ? "Binding" : j10 == 31 ? "AccessControl" : j10 == 37 ? "Actions" : j10 == 40 ? "BasicInformation" : j10 == 41 ? "OtaSoftwareUpdateProvider" : j10 == 42 ? "OtaSoftwareUpdateRequestor" : j10 == 43 ? "LocalizationConfiguration" : j10 == 44 ? "TimeFormatLocalization" : j10 == 45 ? "UnitLocalization" : j10 == 46 ? "PowerSourceConfiguration" : j10 == 47 ? "PowerSource" : j10 == 48 ? "GeneralCommissioning" : j10 == 49 ? "NetworkCommissioning" : j10 == 50 ? "DiagnosticLogs" : j10 == 51 ? "GeneralDiagnostics" : j10 == 52 ? "SoftwareDiagnostics" : j10 == 53 ? "ThreadNetworkDiagnostics" : j10 == 54 ? "WiFiNetworkDiagnostics" : j10 == 55 ? "EthernetNetworkDiagnostics" : j10 == 57 ? "BridgedDeviceBasic" : j10 == 59 ? FingClientType.FING_SWITCH : j10 == 60 ? "AdministratorCommissioning" : j10 == 62 ? "OperationalCredentials" : j10 == 63 ? "GroupKeyManagement" : j10 == 64 ? "FixedLabel" : j10 == 65 ? "UserLabel" : j10 == 69 ? "BooleanState" : j10 == 80 ? "ModeSelect" : j10 == 257 ? "DoorLock" : j10 == 258 ? "WindowCovering" : j10 == 259 ? "BarrierControl" : j10 == 512 ? "PumpConfigurationAndControl" : j10 == 513 ? "Thermostat" : j10 == 514 ? "FanControl" : j10 == 516 ? "ThermostatUserInterfaceConfiguration" : j10 == 768 ? "ColorControl" : j10 == 769 ? "BallastConfiguration" : j10 == 1024 ? "IlluminanceMeasurement" : j10 == ChipClusters.TemperatureMeasurementCluster.CLUSTER_ID ? "TemperatureMeasurement" : j10 == ChipClusters.PressureMeasurementCluster.CLUSTER_ID ? "PressureMeasurement" : j10 == ChipClusters.FlowMeasurementCluster.CLUSTER_ID ? "FlowMeasurement" : j10 == ChipClusters.RelativeHumidityMeasurementCluster.CLUSTER_ID ? "RelativeHumidityMeasurement" : j10 == ChipClusters.OccupancySensingCluster.CLUSTER_ID ? "OccupancySensing" : j10 == ChipClusters.WakeOnLanCluster.CLUSTER_ID ? "WakeOnLan" : j10 == ChipClusters.ChannelCluster.CLUSTER_ID ? "Channel" : j10 == ChipClusters.TargetNavigatorCluster.CLUSTER_ID ? "TargetNavigator" : j10 == ChipClusters.MediaPlaybackCluster.CLUSTER_ID ? "MediaPlayback" : j10 == ChipClusters.MediaInputCluster.CLUSTER_ID ? "MediaInput" : j10 == ChipClusters.LowPowerCluster.CLUSTER_ID ? "LowPower" : j10 == ChipClusters.KeypadInputCluster.CLUSTER_ID ? "KeypadInput" : j10 == ChipClusters.ContentLauncherCluster.CLUSTER_ID ? "ContentLauncher" : j10 == ChipClusters.AudioOutputCluster.CLUSTER_ID ? "AudioOutput" : j10 == ChipClusters.ApplicationLauncherCluster.CLUSTER_ID ? "ApplicationLauncher" : j10 == ChipClusters.ApplicationBasicCluster.CLUSTER_ID ? "ApplicationBasic" : j10 == ChipClusters.AccountLoginCluster.CLUSTER_ID ? "AccountLogin" : j10 == ChipClusters.ElectricalMeasurementCluster.CLUSTER_ID ? "ElectricalMeasurement" : j10 == ChipClusters.UnitTestingCluster.CLUSTER_ID ? "UnitTesting" : "";
    }

    public static String eventIdToName(long j10, long j11) {
        if (j10 == 3 || j10 == 4 || j10 == 5 || j10 == 6 || j10 == 7 || j10 == 8 || j10 == 15 || j10 == 29 || j10 == 30) {
            return "";
        }
        if (j10 == 31) {
            return j11 == 0 ? "AccessControlEntryChanged" : j11 == 1 ? "AccessControlExtensionChanged" : "";
        }
        if (j10 == 37) {
            return j11 == 0 ? "StateChanged" : j11 == 1 ? "ActionFailed" : "";
        }
        if (j10 == 40) {
            return j11 == 0 ? "StartUp" : j11 == 1 ? "ShutDown" : j11 == 2 ? "Leave" : j11 == 3 ? "ReachableChanged" : "";
        }
        if (j10 == 41) {
            return "";
        }
        if (j10 == 42) {
            return j11 == 0 ? "StateTransition" : j11 == 1 ? "VersionApplied" : j11 == 2 ? "DownloadError" : "";
        }
        if (j10 == 43 || j10 == 44 || j10 == 45 || j10 == 46 || j10 == 47 || j10 == 48 || j10 == 49 || j10 == 50) {
            return "";
        }
        if (j10 == 51) {
            return j11 == 0 ? "HardwareFaultChange" : j11 == 1 ? "RadioFaultChange" : j11 == 2 ? "NetworkFaultChange" : j11 == 3 ? "BootReason" : "";
        }
        if (j10 == 52) {
            return j11 == 0 ? "SoftwareFault" : "";
        }
        if (j10 == 53) {
            return j11 == 0 ? "ConnectionStatus" : j11 == 1 ? "NetworkFaultChange" : "";
        }
        if (j10 == 54) {
            return j11 == 0 ? "Disconnection" : j11 == 1 ? "AssociationFailure" : j11 == 2 ? "ConnectionStatus" : "";
        }
        if (j10 == 55) {
            return "";
        }
        if (j10 == 57) {
            return j11 == 0 ? "StartUp" : j11 == 1 ? "ShutDown" : j11 == 2 ? "Leave" : j11 == 3 ? "ReachableChanged" : "";
        }
        if (j10 == 59) {
            return j11 == 0 ? "SwitchLatched" : j11 == 1 ? "InitialPress" : j11 == 2 ? "LongPress" : j11 == 3 ? "ShortRelease" : j11 == 4 ? "LongRelease" : j11 == 5 ? "MultiPressOngoing" : j11 == 6 ? "MultiPressComplete" : "";
        }
        if (j10 == 60 || j10 == 62 || j10 == 63 || j10 == 64 || j10 == 65) {
            return "";
        }
        if (j10 == 69) {
            return j11 == 0 ? "StateChange" : "";
        }
        if (j10 == 80) {
            return "";
        }
        if (j10 == 257) {
            return j11 == 0 ? "DoorLockAlarm" : j11 == 1 ? "DoorStateChange" : j11 == 2 ? "LockOperation" : j11 == 3 ? "LockOperationError" : j11 == 4 ? "LockUserChange" : "";
        }
        if (j10 == 258 || j10 == 259) {
            return "";
        }
        if (j10 == 512) {
            return j11 == 0 ? "SupplyVoltageLow" : j11 == 1 ? "SupplyVoltageHigh" : j11 == 2 ? "PowerMissingPhase" : j11 == 3 ? "SystemPressureLow" : j11 == 4 ? "SystemPressureHigh" : j11 == 5 ? "DryRunning" : j11 == 6 ? "MotorTemperatureHigh" : j11 == 7 ? "PumpMotorFatalFailure" : j11 == 8 ? "ElectronicTemperatureHigh" : j11 == 9 ? "PumpBlocked" : j11 == 10 ? "SensorFailure" : j11 == 11 ? "ElectronicNonFatalFailure" : j11 == 12 ? "ElectronicFatalFailure" : j11 == 13 ? "GeneralFault" : j11 == 14 ? "Leakage" : j11 == 15 ? "AirDetection" : j11 == 16 ? "TurbineOperation" : "";
        }
        if (!(j10 == 513 || j10 == 514 || j10 == 516 || j10 == 768 || j10 == 769 || j10 == 1024 || j10 == ChipClusters.TemperatureMeasurementCluster.CLUSTER_ID || j10 == ChipClusters.PressureMeasurementCluster.CLUSTER_ID || j10 == ChipClusters.FlowMeasurementCluster.CLUSTER_ID || j10 == ChipClusters.RelativeHumidityMeasurementCluster.CLUSTER_ID || j10 == ChipClusters.OccupancySensingCluster.CLUSTER_ID || j10 == ChipClusters.WakeOnLanCluster.CLUSTER_ID || j10 == ChipClusters.ChannelCluster.CLUSTER_ID || j10 == ChipClusters.TargetNavigatorCluster.CLUSTER_ID || j10 == ChipClusters.MediaPlaybackCluster.CLUSTER_ID || j10 == ChipClusters.MediaInputCluster.CLUSTER_ID || j10 == ChipClusters.LowPowerCluster.CLUSTER_ID || j10 == ChipClusters.KeypadInputCluster.CLUSTER_ID || j10 == ChipClusters.ContentLauncherCluster.CLUSTER_ID || j10 == ChipClusters.AudioOutputCluster.CLUSTER_ID || j10 == ChipClusters.ApplicationLauncherCluster.CLUSTER_ID || j10 == ChipClusters.ApplicationBasicCluster.CLUSTER_ID || j10 == ChipClusters.AccountLoginCluster.CLUSTER_ID || j10 == ChipClusters.ElectricalMeasurementCluster.CLUSTER_ID || j10 != ChipClusters.UnitTestingCluster.CLUSTER_ID)) {
            if (j11 == 1) {
                return "TestEvent";
            }
            if (j11 == 2) {
                return "TestFabricScopedEvent";
            }
        }
        return "";
    }
}
