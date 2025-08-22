package com.tplink.tpm5.component.smart.tss.bean;

import com.amazon.identity.auth.device.authorization.n;
import com.tplink.apps.network.kasa.base.common.DeviceRegistry;
import com.tplink.tmp.transport.ble.e;
import com.tplink.tpresourceupdate.b;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000!\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0003\b¯\u0003\b\u0001\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001bB!\b\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J,\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\u0006\u0010\b\u001a\u00020\u0002J,\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002J,\u0010\u000e\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002R\u001a\u0010\u000f\u001a\u00020\u00028\u0000X\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u00028\u0000X\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017j\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\bj\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b­\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001j\u0003\b¼\u0001j\u0003\b½\u0001j\u0003\b¾\u0001j\u0003\b¿\u0001j\u0003\bÀ\u0001j\u0003\bÁ\u0001j\u0003\bÂ\u0001j\u0003\bÃ\u0001j\u0003\bÄ\u0001j\u0003\bÅ\u0001j\u0003\bÆ\u0001j\u0003\bÇ\u0001j\u0003\bÈ\u0001j\u0003\bÉ\u0001j\u0003\bÊ\u0001j\u0003\bË\u0001j\u0003\bÌ\u0001j\u0003\bÍ\u0001j\u0003\bÎ\u0001j\u0003\bÏ\u0001j\u0003\bÐ\u0001j\u0003\bÑ\u0001j\u0003\bÒ\u0001j\u0003\bÓ\u0001j\u0003\bÔ\u0001j\u0003\bÕ\u0001j\u0003\bÖ\u0001j\u0003\b×\u0001j\u0003\bØ\u0001j\u0003\bÙ\u0001j\u0003\bÚ\u0001j\u0003\bÛ\u0001j\u0003\bÜ\u0001j\u0003\bÝ\u0001j\u0003\bÞ\u0001j\u0003\bß\u0001j\u0003\bà\u0001j\u0003\bá\u0001j\u0003\bâ\u0001j\u0003\bã\u0001j\u0003\bä\u0001j\u0003\bå\u0001j\u0003\bæ\u0001j\u0003\bç\u0001j\u0003\bè\u0001j\u0003\bé\u0001j\u0003\bê\u0001j\u0003\bë\u0001j\u0003\bì\u0001j\u0003\bí\u0001j\u0003\bî\u0001j\u0003\bï\u0001j\u0003\bð\u0001j\u0003\bñ\u0001j\u0003\bò\u0001j\u0003\bó\u0001j\u0003\bô\u0001j\u0003\bõ\u0001j\u0003\bö\u0001j\u0003\b÷\u0001j\u0003\bø\u0001j\u0003\bù\u0001j\u0003\bú\u0001j\u0003\bû\u0001j\u0003\bü\u0001j\u0003\bý\u0001j\u0003\bþ\u0001j\u0003\bÿ\u0001j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b\u0002j\u0003\b \u0002j\u0003\b¡\u0002j\u0003\b¢\u0002j\u0003\b£\u0002j\u0003\b¤\u0002j\u0003\b¥\u0002j\u0003\b¦\u0002j\u0003\b§\u0002j\u0003\b¨\u0002j\u0003\b©\u0002j\u0003\bª\u0002j\u0003\b«\u0002j\u0003\b¬\u0002j\u0003\b­\u0002j\u0003\b®\u0002j\u0003\b¯\u0002j\u0003\b°\u0002j\u0003\b±\u0002j\u0003\b²\u0002j\u0003\b³\u0002j\u0003\b´\u0002j\u0003\bµ\u0002j\u0003\b¶\u0002j\u0003\b·\u0002j\u0003\b¸\u0002j\u0003\b¹\u0002j\u0003\bº\u0002j\u0003\b»\u0002j\u0003\b¼\u0002j\u0003\b½\u0002j\u0003\b¾\u0002j\u0003\b¿\u0002j\u0003\bÀ\u0002j\u0003\bÁ\u0002j\u0003\bÂ\u0002j\u0003\bÃ\u0002j\u0003\bÄ\u0002j\u0003\bÅ\u0002j\u0003\bÆ\u0002j\u0003\bÇ\u0002j\u0003\bÈ\u0002j\u0003\bÉ\u0002j\u0003\bÊ\u0002j\u0003\bË\u0002j\u0003\bÌ\u0002j\u0003\bÍ\u0002j\u0003\bÎ\u0002j\u0003\bÏ\u0002j\u0003\bÐ\u0002j\u0003\bÑ\u0002j\u0003\bÒ\u0002j\u0003\bÓ\u0002j\u0003\bÔ\u0002j\u0003\bÕ\u0002j\u0003\bÖ\u0002j\u0003\b×\u0002j\u0003\bØ\u0002j\u0003\bÙ\u0002j\u0003\bÚ\u0002j\u0003\bÛ\u0002j\u0003\bÜ\u0002j\u0003\bÝ\u0002j\u0003\bÞ\u0002j\u0003\bß\u0002j\u0003\bà\u0002j\u0003\bá\u0002j\u0003\bâ\u0002j\u0003\bã\u0002j\u0003\bä\u0002j\u0003\bå\u0002j\u0003\bæ\u0002j\u0003\bç\u0002j\u0003\bè\u0002j\u0003\bé\u0002j\u0003\bê\u0002j\u0003\bë\u0002j\u0003\bì\u0002j\u0003\bí\u0002j\u0003\bî\u0002j\u0003\bï\u0002j\u0003\bð\u0002j\u0003\bñ\u0002j\u0003\bò\u0002j\u0003\bó\u0002j\u0003\bô\u0002j\u0003\bõ\u0002j\u0003\bö\u0002j\u0003\b÷\u0002j\u0003\bø\u0002j\u0003\bù\u0002j\u0003\bú\u0002j\u0003\bû\u0002j\u0003\bü\u0002j\u0003\bý\u0002j\u0003\bþ\u0002j\u0003\bÿ\u0002j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b\u0003j\u0003\b \u0003j\u0003\b¡\u0003j\u0003\b¢\u0003j\u0003\b£\u0003j\u0003\b¤\u0003j\u0003\b¥\u0003j\u0003\b¦\u0003j\u0003\b§\u0003j\u0003\b¨\u0003j\u0003\b©\u0003j\u0003\bª\u0003j\u0003\b«\u0003j\u0003\b¬\u0003j\u0003\b­\u0003j\u0003\b®\u0003j\u0003\b¯\u0003j\u0003\b°\u0003j\u0003\b±\u0003j\u0003\b²\u0003j\u0003\b³\u0003j\u0003\b´\u0003j\u0003\bµ\u0003j\u0003\b¶\u0003j\u0003\b·\u0003j\u0003\b¸\u0003j\u0003\b¹\u0003j\u0003\bº\u0003j\u0003\b»\u0003j\u0003\b¼\u0003j\u0003\b½\u0003j\u0003\b¾\u0003j\u0003\b¿\u0003j\u0003\bÀ\u0003j\u0003\bÁ\u0003j\u0003\bÂ\u0003j\u0003\bÃ\u0003¨\u0006Ä\u0003"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "", "", "region", "hardwareVersion", "color", "getAssetName", "getAssetPackName", "getSvgName", "", "regionList", "defaultImage", "getAssetNameWithRegion", "hardwareVersionList", "getAssetNameWithHardwareVersion", "brand", "Ljava/lang/String;", "getBrand$deco_3_9_98_20250714064516_distRelease", "()Ljava/lang/String;", "model", "getModel$deco_3_9_98_20250714064516_distRelease", "", "delegate", "Ljava/lang/Object;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "Companion", "a", "ARCHER_A9", "ARCHER_A64", "ARCHER_A54", "ARCHER_A5", "ARCHER_C50", "ARCHER_AC1200", "ARCHER_AIRR5", "ARCHER_AIRE5", "ARCHER_AIR_E5", "ARCHER_AX4200", "ARCHER_AX3200", "ARCHER_AX3000PRO", "ARCHER_AX21", "ARCHER_AX55", "ARCHER_AX12", "ARCHER_AX17", "ARCHER_AX18", "ARCHER_AX10", "ARCHER_AX1450", "ARCHER_AX15", "ARCHER_AX1500", "ARCHER_AX1800", "ARCHER_AX20", "ARCHER_AX23", "ARCHER_AX23V", "ARCHER_AX55PRO", "ARCHER_AX5400PRO", "ARCHER_AX5400", "ARCHER_AX73V", "ARCHER_AX53", "ARCHER_AX58", "ARCHER_AX50", "ARCHER_AX3000", "ARCHER_AX95", "ARCHER_AX90", "ARCHER_AX80", "ARCHER_AX73", "ARCHER_AX72", "ARCHER_AX72PRO", "ARCHER_AX75", "ARCHER_AX65", "ARCHER_AX6000", "ARCHER_AXE95", "ARCHER_AXE75", "ARCHER_AXE300", "ARCHER_AXE200OMNI", "ARCHER_AX4400", "ARCHER_AXE5400", "ARCHER_AX4800", "ARCHER_BE900", "ARCHER_BE805", "ARCHER_BE800", "ARCHER_BE550", "ARCHER_BE9300", "ARCHER_BE11000PRO", "ARCHER_BE700", "ARCHER_BE700PRO", "ARCHER_BE400", "ARCHER_BE230", "ARCHER_BE3600", "ARCHER_BE220", "ARCHER_C88", "ARCHER_C86", "ARCHER_C80", "ARCHER_AC1900", "ARCHER_C8", "ARCHER_C9", "ARCHER_D9", "ARCHER_C64", "ARCHER_C60", "ARCHER_C6", "ARCHER_A6", "ARCHER_C5400X", "ARCHER_AX10000", "ARCHER_AX11000", "ARCHER_C5400", "ARCHER_AD7200", "ARCHER_C54", "ARCHER_C3200", "ARCHER_A20", "ARCHER_C4000", "ARCHER_C2600", "ARCHER_C2700", "ARCHER_C3150", "ARCHER_VR2600", "ARCHER_VR2600V", "ARCHER_VR2800", "ARCHER_VR2800V", "ARCHER_C2300", "ARCHER_A10", "ARCHER_A2300", "ARCHER_A2600", "ARCHER_VR2100", "ARCHER_VR600", "ARCHER_VR600V", "ARCHER_VR900", "ARCHER_VR900V", "ARCHER_C21", "ARCHER_C24", "ARCHER_C20", "ARCHER_A2", "ARCHER_C1900", "ARCHER_C1200", "ARCHER_A7", "ARCHER_A8", "ARCHER_C59", "ARCHER_C7", "ARCHER_C90", "ARCHER_GX90", "ARCHER_GE800", "ARCHER_GE650", "ARCHER_GE550", "ARCHER_GXE75", "ARCHER_MR600", "ARCHER_MR515", "ARCHER_MR505", "ARCHER_MR500", "ARCHER_MR200", "ARCHER_MR400", "ARCHER_NX200", "ARCHER_NX600", "ARCHER_VX1800V", "ARCHER_VR2100V", "ARCHER_RE900XD", "ARCHER_RE815XE", "ARCHER_RE815X", "ARCHER_RE800BE", "ARCHER_RE715X", "ARCHER_RE615X", "ARCHER_RE705X", "ARCHER_RE700X", "ARCHER_RE3000X", "ARCHER_RE780X", "ARCHER_RE655BE", "ARCHER_RE655", "ARCHER_RE650", "ARCHER_RE603X", "ARCHER_RE6000XD", "ARCHER_RE590T", "ARCHER_P5", "ARCHER_RE580D", "ARCHER_RE505X", "ARCHER_RE605X", "ARCHER_RE500X", "ARCHER_RE1500X", "ARCHER_RE580X", "ARCHER_RE600X", "ARCHER_RE500", "ARCHER_RE450", "ARCHER_RE455", "ARCHER_RE550", "ARCHER_RE360", "ARCHER_RE365", "ARCHER_RE355", "ARCHER_RE350", "ARCHER_RE330", "ARCHER_RE315", "ARCHER_RE300", "ARCHER_RE230", "ARCHER_RE235BE", "ARCHER_RE215", "ARCHER_RE200", "ARCHER_RE220", "ARCHER_RE190", "ARCHER_RE105", "ARCHER_RE205", "ARCHER_RE305", "ARCHER_TL_WA855RE", "ARCHER_TL_WR940N", "ARCHER_TL_WR940NPLUS", "ARCHER_TL_WR845N", "ARCHER_TL_WR844N", "ARCHER_TL_WR820N", "ARCHER_TL_WR829N", "ARCHER_TL_WR841N", "ARCHER_TL_WR840N", "ARCHER_TL_WR1502X", "ARCHER_TL_WA860RE", "ARCHER_TL_WA865RE", "ARCHER_TL_WA850RE", "ARCHER_TL_WA854RE", "ARCHER_TL_WA3001", "ARCHER_TL_WA1201", "ARCHER_TL_WA1801", "ARCHER_TL_MR6500V", "ARCHER_TL_MR105", "ARCHER_TL_MR100", "ARCHER_TL_MR130", "KASA_LB230", "KASA_LB200", "KASA_LB130", "KASA_LB120", "KASA_LB110", "KASA_LB100", "KASA_KL110", "KASA_KL110B", "KASA_KL120", "KASA_KL60", "KASA_KL60B", "KASA_KL50", "KASA_KL50B", "KASA_KL130", "KASA_KL130B", "KASA_KL135", "KASA_KL125", "KASA_KD110", "KASA_KC420WS", "KASA_KC310", "KASA_KC300", "KASA_KC200", "KASA_KC120", "KASA_KC110", "KASA_EC70", "KASA_KC115", "KASA_KC410S", "KASA_KC411S", "KASA_KC100", "KASA_EC60", "KASA_KC105", "KASA_KC400", "KASA_KC401", "KASA_EC71", "KASA_KP401", "KASA_KP405", "KASA_KP400", "KASA_EP40", "KASA_KP200", "KASA_HS300", "KASA_KP303", "KASA_HS110", "KASA_HS107", "KASA_HS103", "KASA_EP25", "KASA_HS105", "KASA_KP100", "KASA_KP105", "KASA_KP115", "KASA_KP125", "KASA_KP125M", "KASA_HS100", "KASA_EP40M", "KASA_EP40A", "KASA_EP10", "TAPO_S500D", "KASA_KS220", "KASA_KS225", "TAPO_S505D", "TAPO_TS25", "TAPO_S500", "KASA_KS205", "TAPO_S505", "TAPO_S515", "TAPO_SW15", "TAPO_TS15", "TAPO_S220", "TAPO_S210", "TAPO_S200D", "TAPO_S200B", "KASA_KS240", "KASA_KS220M", "KASA_ES20M", "KASA_KS200M", "KASA_HS220", "KASA_HS210", "KASA_HS200", "KASA_KS200", "KASA_KS230", "TAPO_S515D", "TAPO_L630", "TAPO_TL33", "TAPO_L610", "TAPO_TL31", "TAPO_L535", "TAPO_L535E", "TAPO_L536", "TAPO_TL135", "TAPO_TL135E", "TAPO_L530", "TAPO_L530E", "TAPO_L531", "TAPO_TL13E", "TAPO_L520", "TAPO_L510", "TAPO_L510E", "TAPO_L430P", "TAPO_L430C", "TAPO_TCB72", "TAPO_TC74", "TAPO_TC73", "TAPO_TC72", "TAPO_C720", "TAPO_TC53", "TAPO_TC55", "TAPO_C501", "TAPO_C520WS", "TAPO_C501GW", "TAPO_C52A", "TAPO_C530WS", "TAPO_TC40GW", "TAPO_TC42", "TAPO_C510", "TAPO_C510W", "TAPO_C51A", "TAPO_TC41", "TAPO_C500", "TAPO_TC40", "TAPO_C460", "TAPO_TCB88", "TAPO_C425", "TAPO_TC85", "TAPO_C420", "TAPO_C410", "TAPO_C402", "TAPO_TC82", "TAPO_TCB82", "TAPO_C403", "TAPO_C400", "TAPO_C325", "TAPO_C325WB", "TAPO_TC68", "TAPO_C310", "TAPO_C320WS", "TAPO_TC65", "TAPO_C230", "TAPO_C225", "TAPO_C220", "TAPO_C212", "TAPO_C202", "TAPO_C222", "TAPO_C211", "TAPO_C201", "TAPO_C200", "TAPO_C200C", "TAPO_C210", "TAPO_C21A", "TAPO_TC70", "TAPO_TC71", "TAPO_C125", "TAPO_C121", "TAPO_C120", "TAPO_C111", "TAPO_C101", "TAPO_C100", "TAPO_C110", "TAPO_TC60", "TAPO_D235", "TAPO_D225", "TAPO_TD25", "TAPO_D230", "TAPO_D100", "TAPO_D200", "TAPO_D210", "TAPO_TD21", "TAPO_TDB21", "TAPO_D130", "TAPO_D100C", "TAPO_DL110", "TAPO_H500", "TAPO_H200", "TAPO_H110", "TAPO_TH11", "TAPO_H100", "KASA_KH100", "KASA_KE100", "TAPO_L920", "TAPO_L930", "TAPO_TL62", "TAPO_TL63", "TAPO_L900", "TAPO_TL61", "KASA_KL430", "KASA_KL430E", "KASA_KL420", "KASA_KL420L5", "KASA_KL400", "TAPO_P400M", "TAPO_PW25", "TAPO_TP25", "TAPO_P306", "TAPO_P304M", "TAPO_P300M", "TAPO_P300", "TAPO_P210M", "TAPO_P135", "TAPO_P125", "TAPO_P125M", "TAPO_PW15", "TAPO_TP15", "TAPO_P115M", "TAPO_P115", "TAPO_P105", "TAPO_TP10", "TAPO_P105A", "TAPO_P100", "TAPO_P100MA", "TAPO_P110MA", "TAPO_P100M", "TAPO_P110", "TAPO_P110M", "TAPO_RV30", "TAPO_RV30MAX", "TAPO_RV30PLUS", "TAPO_RV30MAXPLUS", "TAPO_RV20", "TAPO_RV20SLIM", "TAPO_RV20SLIMLITE", "TAPO_RV20PLUS", "TAPO_RV20SLIMPLUS", "TAPO_RV20SLIMLITEPLUS", "TAPO_RV20MAXPLUS", "TAPO_RV20MAX", "TAPO_RV30CEPLUS", "TAPO_RV30CPLUS", "TAPO_RV30C", "TAPO_RV30CE", "TAPO_RV10PLUS", "TAPO_RV10", "TAPO_RV10LITE", "TAPO_T315", "TAPO_T310", "TAPO_T300", "TAPO_T110", "TAPO_T100", "TAPO_E100", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
public enum TssAssetDeviceModel {
    ARCHER_A9("Archer", "A9", r13),
    ARCHER_A64("Archer", "A64", r12),
    ARCHER_A54("Archer", "A54", r12),
    ARCHER_A5("Archer", "A5", r12),
    ARCHER_C50("Archer", "C50", r7),
    ARCHER_AC1200("Archer", "AC1200", r12),
    ARCHER_AIRE5("Archer", "AIRE5", r12),
    ARCHER_AIR_E5("Archer", "AIR_E5", r7),
    ARCHER_AX4200("Archer", "AX4200", r7),
    ARCHER_AX3200("Archer", "AX3200", r6),
    ARCHER_AX3000PRO("Archer", "AX3000PRO", r6),
    ARCHER_AX21("Archer", "AX21", r6),
    ARCHER_AX55("Archer", "AX55", r1),
    ARCHER_AX12("Archer", "AX12", r6),
    ARCHER_AX17("Archer", "AX17", r6),
    ARCHER_AX18("Archer", "AX18", r6),
    ARCHER_AX10("Archer", "AX10", r7),
    ARCHER_AX1450("Archer", "AX1450", r14),
    ARCHER_AX15("Archer", "AX15", r14),
    ARCHER_AX20("Archer", "AX20", r14),
    ARCHER_AX23("Archer", "AX23", r14),
    ARCHER_AX55PRO("Archer", "AX55PRO", r1),
    ARCHER_AX5400PRO("Archer", "AX5400PRO", r13),
    ARCHER_AX73V("Archer", "AX73V", r7),
    ARCHER_AX53("Archer", "AX53", r13),
    ARCHER_AX58("Archer", "AX53", r8),
    ARCHER_AX50("Archer", "AX50", r1),
    ARCHER_AX95("Archer", "AX95", r1),
    ARCHER_AX90("Archer", "AX90", r13),
    ARCHER_AX73("Archer", "AX73", r13),
    ARCHER_AX72("Archer", "AX72", r9),
    ARCHER_AX72PRO("Archer", "AX72PRO", r9),
    ARCHER_AX75("Archer", "AX75", r9),
    ARCHER_AX65("Archer", "AX65", r13),
    ARCHER_AX6000("Archer", "AX6000", r13),
    ARCHER_AXE95("Archer", "AXE95", r1),
    ARCHER_AXE75("Archer", "AXE75", r12),
    ARCHER_AXE300("Archer", "AXE300", r12),
    ARCHER_AXE200OMNI("Archer", "AXE200OMNI", r12),
    ARCHER_AX4400("Archer", "AX4400", r12),
    ARCHER_AX4800("Archer", "AX4800", r7),
    ARCHER_BE900("Archer", "BE900", r13),
    ARCHER_BE805("Archer", "BE805", r6),
    ARCHER_BE800("Archer", "BE800", r6),
    ARCHER_BE11000PRO("Archer", "BE11000PRO", r11),
    ARCHER_BE700("Archer", "BE700", r11),
    ARCHER_BE700PRO("Archer", "BE700PRO", r11),
    ARCHER_BE400("Archer", "BE400", r6),
    ARCHER_BE230("Archer", "BE230", r6),
    ARCHER_C88("Archer", "C88", r1),
    ARCHER_C86("Archer", "C86", r13),
    ARCHER_C80("Archer", "C80", r13),
    ARCHER_C8("Archer", "C8", r13),
    ARCHER_C9("Archer", "C9", r9),
    ARCHER_D9("Archer", "D9", r9),
    ARCHER_C64("Archer", "C64", r13),
    ARCHER_C60("Archer", "C60", r13),
    ARCHER_C6("Archer", "C6", r13),
    ARCHER_A6("Archer", "A6", r8),
    ARCHER_C5400X("Archer", "C5400X", r13),
    ARCHER_AX10000("Archer", "AX10000", r13),
    ARCHER_AX11000("Archer", "AX11000", r13),
    ARCHER_C5400("Archer", "C5400", r13),
    ARCHER_AD7200("Archer", "AD7200", r8),
    ARCHER_C54("Archer", "C54", r13),
    ARCHER_C3200("Archer", "C3200", r13),
    ARCHER_A20("Archer", "A20", r7),
    ARCHER_C4000("Archer", "C4000", r7),
    ARCHER_C2600("Archer", "C2600", r13),
    ARCHER_C2700("Archer", "C2700", r14),
    ARCHER_C3150("Archer", "C3150", r14),
    ARCHER_VR2600("Archer", "VR2600", r14),
    ARCHER_VR2600V("Archer", "VR2600V", r14),
    ARCHER_VR2800("Archer", "VR2800", r14),
    ARCHER_VR2800V("Archer", "VR2800V", r14),
    ARCHER_C2300("Archer", "C2300", r13),
    ARCHER_A10("Archer", "A10", r8),
    ARCHER_A2300("Archer", "A2300", r8),
    ARCHER_A2600("Archer", "A2600", r8),
    ARCHER_VR2100("Archer", "VR2100", r8),
    ARCHER_VR600("Archer", "VR600", r8),
    ARCHER_VR600V("Archer", "VR600V", r8),
    ARCHER_VR900("Archer", "VR900", r8),
    ARCHER_VR900V("Archer", "VR900V", r8),
    ARCHER_C21("Archer", "C21", r13),
    ARCHER_C24("Archer", "C24", r8),
    ARCHER_C20("Archer", "C20", r13),
    ARCHER_A2("Archer", "A2", r8),
    ARCHER_C1900("Archer", "C1900", r13),
    ARCHER_C1200("Archer", "C1200", r13),
    ARCHER_A7("Archer", "A7", r7),
    ARCHER_A8("Archer", "A8", r7),
    ARCHER_C59("Archer", "C59", r7),
    ARCHER_C7("Archer", "C7", r7),
    ARCHER_C90("Archer", "C90", r7),
    ARCHER_GX90("Archer", "GX90", r13),
    ARCHER_GE800("Archer", "GE800", r6),
    ARCHER_GE650("Archer", "GE650", r6),
    ARCHER_GE550("Archer", "GE550", r11),
    ARCHER_GXE75("Archer", "GXE75", r11),
    ARCHER_MR600("Archer", "MR600", r7),
    ARCHER_MR515("Archer", "MR515", r6),
    ARCHER_MR505("Archer", "MR505", r6),
    ARCHER_MR500("Archer", "MR500", r6),
    ARCHER_MR200("Archer", "MR200", r6),
    ARCHER_MR400("Archer", "MR400", r1),
    ARCHER_NX200("Archer", "NX200", r6),
    ARCHER_NX600("Archer", "NX600", r1),
    ARCHER_VX1800V("Archer", "VX1800V", r6),
    ARCHER_VR2100V("Archer", "VR2100V", r6),
    ARCHER_RE900XD("Archer", "RE900XD", r7),
    ARCHER_RE815XE("Archer", "RE815XE", r6),
    ARCHER_RE815X("Archer", "RE815X", r6),
    ARCHER_RE800BE("Archer", "RE800BE", r6),
    ARCHER_RE715X("Archer", "RE715X", r6),
    ARCHER_RE615X("Archer", "RE615X", r1),
    ARCHER_RE705X("Archer", "RE705X", r6),
    ARCHER_RE700X("Archer", "RE700X", r6),
    ARCHER_RE3000X("Archer", "RE3000X", r13),
    ARCHER_RE780X("Archer", "RE780X", r13),
    ARCHER_RE655BE("Archer", "RE655BE", r6),
    ARCHER_RE655("Archer", "RE655", r6),
    ARCHER_RE650("Archer", "RE650", r6),
    ARCHER_RE603X("Archer", "RE603X", r6),
    ARCHER_RE6000XD("Archer", "RE6000XD", r6),
    ARCHER_RE590T("Archer", "RE590T", r6),
    ARCHER_P5("Archer", "P5", r1),
    ARCHER_RE580D("Archer", "RE580D", r6),
    ARCHER_RE505X("Archer", "RE505X", r6),
    ARCHER_RE605X("Archer", "RE605X", r1),
    ARCHER_RE500X("Archer", "RE500X", r6),
    ARCHER_RE1500X("Archer", "RE1500X", r6),
    ARCHER_RE580X("Archer", "RE580X", r6),
    ARCHER_RE600X("Archer", "RE600X", r6),
    ARCHER_RE500("Archer", "RE500", r6),
    ARCHER_RE450("Archer", "RE450", r6),
    ARCHER_RE455("Archer", "RE455", r13),
    ARCHER_RE550("Archer", "RE550", r13),
    ARCHER_RE360("Archer", "RE360", r6),
    ARCHER_RE355("Archer", "RE355", r6),
    ARCHER_RE350("Archer", "RE350", r6),
    ARCHER_RE330("Archer", "RE330", r6),
    ARCHER_RE315("Archer", "RE315", r6),
    ARCHER_RE300("Archer", "RE300", r6),
    ARCHER_RE230("Archer", "RE230", r1),
    ARCHER_RE235BE("Archer", "RE235BE", r6),
    ARCHER_RE215("Archer", "RE215", r6),
    ARCHER_RE200("Archer", "RE200", r6),
    ARCHER_RE220("Archer", "RE220", r1),
    ARCHER_RE190("Archer", "RE190", r6),
    ARCHER_RE105("Archer", "RE105", r6),
    ARCHER_RE205("Archer", "RE205", r13),
    ARCHER_RE305("Archer", "RE305", r13),
    ARCHER_TL_WA855RE("Archer", "TL-WA855RE", r13),
    ARCHER_TL_WR940N("Archer", "TL-WR940N", r1),
    ARCHER_TL_WR940NPLUS("Archer", "TL-WR940NPLUS", r2),
    ARCHER_TL_WR845N("Archer", "TL-WR845N", r12),
    ARCHER_TL_WR844N("Archer", "TL-WR844N", r12),
    ARCHER_TL_WR820N("Archer", "TL-WR820N", r7),
    ARCHER_TL_WR829N("Archer", "TL-WR829N", r7),
    ARCHER_TL_WR841N("Archer", "TL-WR841N", r12),
    ARCHER_TL_WR840N("Archer", "TL-WR840N", r12),
    ARCHER_TL_WR1502X("Archer", "TL-WR1502X", r12),
    ARCHER_TL_WA860RE("Archer", "TL-WA860RE", r12),
    ARCHER_TL_WA865RE("Archer", "TL-WA865RE", r7),
    ARCHER_TL_WA850RE("Archer", "TL-WA850RE", r12),
    ARCHER_TL_WA854RE("Archer", "TL-WA854RE", r7),
    ARCHER_TL_WA3001("Archer", "TL-WA3001", r12),
    ARCHER_TL_WA1201("Archer", "TL-WA1201", r12),
    ARCHER_TL_WA1801("Archer", "TL-WA1801", r7),
    ARCHER_TL_MR6500V("Archer", "TL-MR6500V", r12),
    ARCHER_TL_MR105("Archer", "TL-MR105", r12),
    ARCHER_TL_MR100("Archer", "TL-MR100", r12),
    ARCHER_TL_MR130("Archer", "TL-MR130", r7),
    KASA_LB230("Tapo", DeviceRegistry.Light.LB230, r13),
    KASA_LB200("Tapo", DeviceRegistry.Light.LB200, r6),
    KASA_LB130("Tapo", DeviceRegistry.Light.LB130, r6),
    KASA_LB120("Tapo", DeviceRegistry.Light.LB120, r6),
    KASA_LB110("Tapo", DeviceRegistry.Light.LB110, r6),
    KASA_LB100("Tapo", DeviceRegistry.Light.LB100, r6),
    KASA_KL110("Tapo", DeviceRegistry.Light.KL110, r11),
    KASA_KL110B("Tapo", DeviceRegistry.Light.KL110B, r11),
    KASA_KL120("Tapo", DeviceRegistry.Light.KL120, r11),
    KASA_KL60("Tapo", DeviceRegistry.Light.KL60, r6),
    KASA_KL60B("Tapo", DeviceRegistry.Light.KL60B, r1),
    KASA_KL50("Tapo", DeviceRegistry.Light.KL50, r6),
    KASA_KL50B("Tapo", DeviceRegistry.Light.KL50B, r1),
    KASA_KL130("Tapo", DeviceRegistry.Light.KL130, r6),
    KASA_KL130B("Tapo", DeviceRegistry.Light.KL130B, r19),
    KASA_KL135("Tapo", DeviceRegistry.Light.KL135, r19),
    KASA_KL125("Tapo", DeviceRegistry.Light.KL125, r6),
    KASA_KD110("Tapo", DeviceRegistry.IPCamera.KD110, r12),
    KASA_KC420WS("Tapo", DeviceRegistry.IPCamera.KC420WS, r6),
    KASA_KC310("Tapo", DeviceRegistry.IPCamera.KC310, r6),
    KASA_KC300("Tapo", "KC300", r6),
    KASA_KC200("Tapo", DeviceRegistry.IPCamera.KC200, r6),
    KASA_KC120("Tapo", DeviceRegistry.IPCamera.KC120, r6),
    KASA_KC110("Tapo", DeviceRegistry.IPCamera.KC110, r6),
    KASA_EC70("Tapo", DeviceRegistry.IPCamera.EC70, r11),
    KASA_KC115("Tapo", DeviceRegistry.IPCamera.KC115, r11),
    KASA_KC410S("Tapo", DeviceRegistry.IPCamera.KC410S, r11),
    KASA_KC411S("Tapo", DeviceRegistry.IPCamera.KC411S, r11),
    KASA_KC100("Tapo", DeviceRegistry.IPCamera.KC100, r6),
    KASA_EC60("Tapo", DeviceRegistry.IPCamera.EC60, r18),
    KASA_KC105("Tapo", DeviceRegistry.IPCamera.KC105, r18),
    KASA_KC400("Tapo", DeviceRegistry.IPCamera.KC400, r18),
    KASA_KC401("Tapo", DeviceRegistry.IPCamera.KC401, r18),
    KASA_EC71("Tapo", "EC71", r6),
    KASA_KP401("Tapo", DeviceRegistry.SmartPlug.KP401, r12),
    KASA_KP405("Tapo", DeviceRegistry.SmartPlug.KP405, r6),
    KASA_KP400("Tapo", DeviceRegistry.SmartPlug.KP400, r6),
    KASA_EP40("Tapo", DeviceRegistry.SmartPlug.EP40, r1),
    KASA_KP200("Tapo", DeviceRegistry.SmartPlug.KP200, r6),
    KASA_HS300("Tapo", DeviceRegistry.SmartPlug.HS300, r6),
    KASA_HS107("Tapo", DeviceRegistry.SmartPlug.HS107, r6),
    KASA_HS103("Tapo", DeviceRegistry.SmartPlug.HS103, r12),
    KASA_EP25("Tapo", DeviceRegistry.SmartPlug.EP25, r11),
    KASA_KP100("Tapo", DeviceRegistry.SmartPlug.KP100, r11),
    KASA_KP125("Tapo", DeviceRegistry.SmartPlug.KP125, r11),
    KASA_KP125M("Tapo", "KP125M", r11),
    KASA_EP40M("Tapo", "EP40M", r12),
    KASA_EP40A("Tapo", "EP40A", r1),
    KASA_EP10("Tapo", DeviceRegistry.SmartPlug.EP10, r12),
    TAPO_S500D("Tapo", "S500D", r12),
    KASA_KS220("Tapo", DeviceRegistry.SmartPlug.KS220, r11),
    KASA_KS225("Tapo", "KS225", r11),
    TAPO_S505D("Tapo", "S505D", r11),
    TAPO_TS25("Tapo", "TS25", r11),
    TAPO_S500("Tapo", "S500", r6),
    KASA_KS205("Tapo", "KS205", r18),
    TAPO_S505("Tapo", "S505", r18),
    TAPO_S515("Tapo", "S515", r18),
    TAPO_SW15("Tapo", "SW15", r18),
    TAPO_TS15("Tapo", "TS15", r18),
    TAPO_S220("Tapo", "S220", r6),
    TAPO_S210("Tapo", "S210", r6),
    TAPO_S200B("Tapo", "S200B", r6),
    KASA_KS240("Tapo", "KS240", r6),
    KASA_KS220M("Tapo", DeviceRegistry.SmartPlug.KS220M, r6),
    KASA_ES20M("Tapo", DeviceRegistry.SmartPlug.ES20M, r1),
    KASA_KS200M("Tapo", DeviceRegistry.SmartPlug.KS200M, r6),
    KASA_HS220("Tapo", DeviceRegistry.SmartPlug.HS220, r6),
    KASA_HS210("Tapo", DeviceRegistry.SmartPlug.HS210, r6),
    KASA_HS200("Tapo", DeviceRegistry.SmartPlug.HS200, r6),
    KASA_KS200("Tapo", DeviceRegistry.SmartPlug.KS200, r1),
    KASA_KS230("Tapo", DeviceRegistry.SmartPlug.KS230, r6),
    TAPO_S515D("Tapo", "S515D", r6),
    TAPO_L630("Tapo", "L630", r12),
    TAPO_TL33("Tapo", "TL33", r6),
    TAPO_L610("Tapo", "L610", r6),
    TAPO_TL31("Tapo", "TL31", r1),
    TAPO_L535("Tapo", "L535", r6),
    TAPO_L535E("Tapo", "L535E", r6),
    TAPO_L536("Tapo", "L536", r6),
    TAPO_TL135("Tapo", "TL135", r6),
    TAPO_TL135E("Tapo", "TL135E", r6),
    TAPO_L530("Tapo", "L530", r6),
    TAPO_L530E("Tapo", "L530E", r18),
    TAPO_L531("Tapo", "L531", r18),
    TAPO_TL13E("Tapo", "TL13E", r18),
    TAPO_L520("Tapo", "L520", r6),
    TAPO_L510("Tapo", "L510", r6),
    TAPO_L510E("Tapo", "L510E", r1),
    TAPO_TC74("Tapo", "TC74", r1),
    TAPO_TC73("Tapo", "TC73", r13),
    TAPO_C720("Tapo", "C720", r13),
    TAPO_TC53("Tapo", "TC53", r9),
    TAPO_TC55("Tapo", "TC55", r9),
    TAPO_C501("Tapo", "C501", r13),
    TAPO_C520WS("Tapo", "C520WS", r13),
    TAPO_C501GW("Tapo", "C501GW", r7),
    TAPO_C52A("Tapo", "C52A", r7),
    TAPO_C530WS("Tapo", "C530WS", r7),
    TAPO_TC40GW("Tapo", "TC40GW", r7),
    TAPO_TC42("Tapo", "TC42", r7),
    TAPO_C510("Tapo", "C510", r13),
    TAPO_C510W("Tapo", "C510W", r14),
    TAPO_C51A("Tapo", "C51A", r14),
    TAPO_TC41("Tapo", "TC41", r14),
    TAPO_TC40("Tapo", "TC40", r8),
    TAPO_C460("Tapo", "C460", r1),
    TAPO_TCB88("Tapo", "TCB88", r8),
    TAPO_C425("Tapo", "C425", r13),
    TAPO_TC85("Tapo", "TC85", r8),
    TAPO_C420("Tapo", "C420", r13),
    TAPO_C410("Tapo", "C410", r13),
    TAPO_C402("Tapo", "C402", r7),
    TAPO_TC82("Tapo", "TC82", r7),
    TAPO_TCB82("Tapo", "TCB82", r7),
    TAPO_C403("Tapo", "C403", r13),
    TAPO_C400("Tapo", "C400", r13),
    TAPO_C325("Tapo", "C325", r13),
    TAPO_C325WB("Tapo", "C325WB", r7),
    TAPO_TC68("Tapo", "TC68", r7),
    TAPO_C310("Tapo", "C310", r13),
    TAPO_C320WS("Tapo", "C320WS", r14),
    TAPO_TC65("Tapo", "TC65", r14),
    TAPO_C230("Tapo", "C230", r13),
    TAPO_C220("Tapo", "C220", r13),
    TAPO_C212("Tapo", "C212", r13),
    TAPO_C202("Tapo", "C202", r7),
    TAPO_C222("Tapo", "C222", r7),
    TAPO_C211("Tapo", "C211", r13),
    TAPO_C201("Tapo", "C201", r8),
    TAPO_C200("Tapo", "C200", r13),
    TAPO_C200C("Tapo", "C200C", r7),
    TAPO_C210("Tapo", "C210", r7),
    TAPO_C21A("Tapo", "C21A", r7),
    TAPO_TC70("Tapo", "TC70", r7),
    TAPO_TC71("Tapo", "TC71", r7),
    TAPO_C125("Tapo", "C125", r13),
    TAPO_C111("Tapo", "C111", r13),
    TAPO_C101("Tapo", "C101", r8),
    TAPO_C100("Tapo", "C100", r13),
    TAPO_C110("Tapo", "C110", r14),
    TAPO_TC60("Tapo", "TC60", r14),
    TAPO_D235("Tapo", "D235", r1),
    TAPO_D225("Tapo", "D225", r7),
    TAPO_TD25("Tapo", "TD25", r7),
    TAPO_D230("Tapo", "D230", r1),
    TAPO_D100("Tapo", "D100", r14),
    TAPO_D200("Tapo", "D200", r14),
    TAPO_D210("Tapo", "D210", r12),
    TAPO_TD21("Tapo", "TD21", r8),
    TAPO_TDB21("Tapo", "TDB21", r8),
    TAPO_D130("Tapo", "D130", r12),
    TAPO_D100C("Tapo", "D100C", r12),
    TAPO_H500("Tapo", "H500", r1),
    TAPO_H200("Tapo", "H200", r13),
    TAPO_H110("Tapo", "H110", r13),
    TAPO_TH11("Tapo", "TH11", r8),
    TAPO_H100("Tapo", "H100", r13),
    KASA_KH100("Tapo", "KH100", r13),
    KASA_KE100("Tapo", "KE100", r13),
    TAPO_L920("Tapo", "L920", r1),
    TAPO_L930("Tapo", "L930", r7),
    TAPO_TL62("Tapo", "TL62", r7),
    TAPO_TL63("Tapo", "TL63", r7),
    TAPO_L900("Tapo", "L900", r1),
    TAPO_TL61("Tapo", "TL61", r7),
    KASA_KL430("Tapo", DeviceRegistry.Light.KL430, r12),
    KASA_KL430E("Tapo", "KL430E", r7),
    KASA_KL420("Tapo", "KL420", r12),
    KASA_KL420L5("Tapo", DeviceRegistry.Light.KL420L5, r7),
    KASA_KL400("Tapo", "KL400", r1),
    TAPO_P400M("Tapo", "P400M", r1),
    TAPO_PW25("Tapo", "PW25", r7),
    TAPO_TP25("Tapo", "TP25", r7),
    TAPO_P306("Tapo", "P306", r12),
    TAPO_P304M("Tapo", "P304M", r12),
    TAPO_P300M("Tapo", "P300M", r12),
    TAPO_P210M("Tapo", "P210M", r12),
    TAPO_P135("Tapo", "P135", r12),
    TAPO_P125("Tapo", "P125", r12),
    TAPO_PW15("Tapo", "PW15", r7),
    TAPO_P115M("Tapo", "P115M", r12),
    TAPO_P100M("Tapo", "P100M", r8),
    TAPO_RV30("Tapo", "RV30", r1),
    TAPO_RV30MAX("Tapo", "RV30MAX", r13),
    TAPO_RV30PLUS("Tapo", "RV30PLUS", r13),
    TAPO_RV30MAXPLUS("Tapo", "RV30MAXPLUS", r13),
    TAPO_RV20("Tapo", "RV20", r13),
    TAPO_RV20SLIM("Tapo", "RV20SLIM", r18),
    TAPO_RV20SLIMLITE("Tapo", "RV20SLIMLITE", r18),
    TAPO_RV20PLUS("Tapo", "RV20PLUS", r18),
    TAPO_RV20SLIMPLUS("Tapo", "RV20SLIMPLUS", r18),
    TAPO_RV20SLIMLITEPLUS("Tapo", "RV20SLIMLITEPLUS", r18),
    TAPO_RV20MAXPLUS("Tapo", "RV20MAXPLUS", r13),
    TAPO_RV20MAX("Tapo", "RV20MAX", r13),
    TAPO_RV30CEPLUS("Tapo", "RV30CEPLUS", r8),
    TAPO_RV30CPLUS("Tapo", "RV30CPLUS", r8),
    TAPO_RV30C("Tapo", "RV30C", r8),
    TAPO_RV30CE("Tapo", "RV30CE", r8),
    TAPO_RV10PLUS("Tapo", "RV10PLUS", r13),
    TAPO_RV10("Tapo", "RV10", r13),
    TAPO_RV10LITE("Tapo", "RV10LITE", r8),
    TAPO_T315("Tapo", "T315", r7),
    TAPO_T310("Tapo", "T310", r6),
    TAPO_T300("Tapo", "T300", r6),
    TAPO_T110("Tapo", "T110", r6),
    TAPO_T100("Tapo", "T100", r6),
    TAPO_E100("Tapo", "E100", r6);
    
    @NotNull
    public static final a Companion = null;
    @NotNull
    private final String brand;
    @NotNull
    private final Object delegate;
    @NotNull
    private final String model;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AC1900;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AC1900 extends TssAssetDeviceModel {
        ARCHER_AC1900(String str, int i10) {
            super(str, i10, "Archer", "AC1900", TssAssetDeviceModel.ARCHER_C80, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, u.l("JP"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AIRR5;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AIRR5 extends TssAssetDeviceModel {
        ARCHER_AIRR5(String str, int i10) {
            super(str, i10, "Archer", "AIRR5", TssAssetPackage.ARCHER_A, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, u.l("US"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX1500;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX1500 extends TssAssetDeviceModel {
        ARCHER_AX1500(String str, int i10) {
            super(str, i10, "Archer", "AX1500", TssAssetDeviceModel.ARCHER_AX10, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, u.l("JP"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX1800;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX1800 extends TssAssetDeviceModel {
        ARCHER_AX1800(String str, int i10) {
            super(str, i10, "Archer", "AX1800", TssAssetDeviceModel.ARCHER_AX10, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, u.l("JP"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX23V;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX23V extends TssAssetDeviceModel {
        ARCHER_AX23V(String str, int i10) {
            super(str, i10, "Archer", "AX23V", TssAssetPackage.ARCHER_AX_1, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (str == null || !u.K1("KR", str, true)) {
                return "ic_archer_ax1800_jp.webp";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String name = name();
            Locale locale = Locale.ROOT;
            String lowerCase = name.toLowerCase(locale);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append('_');
            String lowerCase2 = str.toLowerCase(locale);
            f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase2);
            sb2.append(".webp");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX3000;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX3000 extends TssAssetDeviceModel {
        ARCHER_AX3000(String str, int i10) {
            super(str, i10, "Archer", "AX3000", TssAssetDeviceModel.ARCHER_AX50, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, CollectionsKt__CollectionsKt.M("JP", "RU"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX5400;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX5400 extends TssAssetDeviceModel {
        ARCHER_AX5400(String str, int i10) {
            super(str, i10, "Archer", "AX5400", TssAssetPackage.ARCHER_AX_2, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, u.l("RU"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AX80;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AX80 extends TssAssetDeviceModel {
        ARCHER_AX80(String str, int i10) {
            super(str, i10, "Archer", "AX80", TssAssetPackage.ARCHER_AX_3, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            StringBuilder sb2;
            String str4;
            if (str == null || (!u.K1("JP", str, true) && !u.K1(n.f17575c, str, true))) {
                sb2 = new StringBuilder();
                sb2.append("ic_");
                String lowerCase = name().toLowerCase(Locale.ROOT);
                f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                sb2.append(lowerCase);
                str4 = ".webp";
            } else {
                sb2 = new StringBuilder();
                sb2.append("ic_");
                String lowerCase2 = name().toLowerCase(Locale.ROOT);
                f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                sb2.append(lowerCase2);
                str4 = "_jp.webp";
            }
            sb2.append(str4);
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_AXE5400;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_AXE5400 extends TssAssetDeviceModel {
        ARCHER_AXE5400(String str, int i10) {
            super(str, i10, "Archer", "AXE5400", TssAssetDeviceModel.ARCHER_AX4400, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (str != null && u.K1("US", str, true)) {
                return TssAssetDeviceModel.super.getAssetName(str, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String lowerCase = name().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append(".webp");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_BE220;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_BE220 extends TssAssetDeviceModel {
        ARCHER_BE220(String str, int i10) {
            super(str, i10, "Archer", "BE220", TssAssetPackage.ARCHER_BE, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (str != null && u.K1("JP", str, true)) {
                return "ic_archer_be3600_jp.webp";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String lowerCase = name().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append(".webp");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_BE3600;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_BE3600 extends TssAssetDeviceModel {
        ARCHER_BE3600(String str, int i10) {
            super(str, i10, "Archer", "BE3600", TssAssetDeviceModel.ARCHER_BE230, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, u.l("JP"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_BE550;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_BE550 extends TssAssetDeviceModel {
        ARCHER_BE550(String str, int i10) {
            super(str, i10, "Archer", "BE550", TssAssetPackage.ARCHER_BE, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, u.l("US"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_BE9300;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_BE9300 extends TssAssetDeviceModel {
        ARCHER_BE9300(String str, int i10) {
            super(str, i10, "Archer", "BE9300", TssAssetDeviceModel.ARCHER_BE550, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.super.getAssetName("US", str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$ARCHER_RE365;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class ARCHER_RE365 extends TssAssetDeviceModel {
        ARCHER_RE365(String str, int i10) {
            super(str, i10, "Archer", "RE365", TssAssetDeviceModel.ARCHER_RE360, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithHardwareVersion(str2, u.l("3.0"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_HS100;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_HS100 extends TssAssetDeviceModel {
        KASA_HS100(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.HS100, TssAssetPackage.KASA_PLUG_1, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, CollectionsKt__CollectionsKt.M("AU", n.f17575c, "FR", "UK"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_HS105;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_HS105 extends TssAssetDeviceModel {
        KASA_HS105(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.HS105, TssAssetDeviceModel.KASA_HS103, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, u.l("JP"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_HS110;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_HS110 extends TssAssetDeviceModel {
        KASA_HS110(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.HS110, TssAssetPackage.KASA_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, CollectionsKt__CollectionsKt.M("AU", n.f17575c, "FR", "UK"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_KP105;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_KP105 extends TssAssetDeviceModel {
        KASA_KP105(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.KP105, TssAssetDeviceModel.KASA_HS103, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, CollectionsKt__CollectionsKt.M("AU", n.f17575c, "FR", "UK"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_KP115;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_KP115 extends TssAssetDeviceModel {
        KASA_KP115(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.KP115, TssAssetDeviceModel.KASA_HS103, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, CollectionsKt__CollectionsKt.M("AU", n.f17575c, "FR", "UK"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$KASA_KP303;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class KASA_KP303 extends TssAssetDeviceModel {
        KASA_KP303(String str, int i10) {
            super(str, i10, "Tapo", DeviceRegistry.SmartPlug.KP303, TssAssetDeviceModel.KASA_HS300, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getAssetNameWithRegion(str, CollectionsKt__CollectionsKt.M("AU", "UK"), TssAssetDeviceModel.super.getAssetName(str, str2, str3));
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_C120;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_C120 extends TssAssetDeviceModel {
        TAPO_C120(String str, int i10) {
            super(str, i10, "Tapo", "C120", TssAssetPackage.TAPO_CAMERA, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_C121;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_C121 extends TssAssetDeviceModel {
        TAPO_C121(String str, int i10) {
            super(str, i10, "Tapo", "C121", TssAssetPackage.TAPO_CAMERA, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_C225;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_C225 extends TssAssetDeviceModel {
        TAPO_C225(String str, int i10) {
            super(str, i10, "Tapo", "C225", TssAssetDeviceModel.TAPO_TC73, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (str2 != null && u.K1("V2", str2, true)) {
                return TssAssetDeviceModel.super.getAssetName(str, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String lowerCase = name().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append(".webp");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_C500;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_C500 extends TssAssetDeviceModel {
        TAPO_C500(String str, int i10) {
            super(str, i10, "Tapo", "C500", TssAssetPackage.TAPO_CAMERA, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithHardwareVersion$default(this, str2, u.l("V2"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_DL110;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_DL110 extends TssAssetDeviceModel {
        TAPO_DL110(String str, int i10) {
            super(str, i10, "Tapo", "DL110", TssAssetPackage.TAPO_DOORBELL, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_L430C;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_L430C extends TssAssetDeviceModel {
        TAPO_L430C(String str, int i10) {
            super(str, i10, "Tapo", "L430C", TssAssetPackage.TAPO_BULB, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_L430P;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_L430P extends TssAssetDeviceModel {
        TAPO_L430P(String str, int i10) {
            super(str, i10, "Tapo", "L430P", TssAssetPackage.TAPO_BULB, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P100;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P100 extends TssAssetDeviceModel {
        TAPO_P100(String str, int i10) {
            super(str, i10, "Tapo", "P100", TssAssetPackage.TAPO_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, CollectionsKt__CollectionsKt.M("AU", "US", "FR", "UK", "JP"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P100MA;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P100MA extends TssAssetDeviceModel {
        TAPO_P100MA(String str, int i10) {
            super(str, i10, "Tapo", "P100MA", TssAssetDeviceModel.TAPO_P100, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.super.getAssetName(n.f17575c, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P105;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P105 extends TssAssetDeviceModel {
        TAPO_P105(String str, int i10) {
            super(str, i10, "Tapo", "P105", TssAssetPackage.TAPO_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, CollectionsKt__CollectionsKt.M("IT", "JP", "UK"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P105A;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P105A extends TssAssetDeviceModel {
        TAPO_P105A(String str, int i10) {
            super(str, i10, "Tapo", "P105A", TssAssetDeviceModel.TAPO_P105, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.super.getAssetName("IT", str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P110;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P110 extends TssAssetDeviceModel {
        TAPO_P110(String str, int i10) {
            super(str, i10, "Tapo", "P110", TssAssetDeviceModel.TAPO_P100, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return (str2 == null || !u.K1(e.f58000n, str2, true)) ? (str == null || !u.K1("JP", str, true)) ? getAssetNameWithRegion(str, u.l("US"), TssAssetDeviceModel.super.getAssetName(str, str2, str3)) : TssAssetDeviceModel.super.getAssetName(n.f17575c, str2, str3) : getAssetNameWithRegion(str, CollectionsKt__CollectionsKt.M("BR", "IN", "US"), "ic_tapo_p110_in.webp");
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P110M;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P110M extends TssAssetDeviceModel {
        TAPO_P110M(String str, int i10) {
            super(str, i10, "Tapo", "P110M", TssAssetDeviceModel.TAPO_P100, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return u.K1("JP", str, true) ? "ic_tapo_p110m_jp.webp" : u.K1("UK", str, true) ? "ic_tapo_p110_us.webp" : TssAssetDeviceModel.super.getAssetName(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P110MA;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P110MA extends TssAssetDeviceModel {
        TAPO_P110MA(String str, int i10) {
            super(str, i10, "Tapo", "P110MA", TssAssetDeviceModel.TAPO_P100, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (u.K1("UK", str, true)) {
                TssAssetDeviceModel.super.getAssetName("UK", str2, str3);
            }
            return TssAssetDeviceModel.super.getAssetName("FR", str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P115;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P115 extends TssAssetDeviceModel {
        TAPO_P115(String str, int i10) {
            super(str, i10, "Tapo", "P115", TssAssetPackage.TAPO_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            if (u.K1(e.f58000n, str2, true) || u.K1("US", str, true)) {
                return "ic_tapo_p110_us.webp";
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String lowerCase = name().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append(".webp");
            return sb2.toString();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P125M;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P125M extends TssAssetDeviceModel {
        TAPO_P125M(String str, int i10) {
            super(str, i10, "Tapo", "P125M", TssAssetDeviceModel.TAPO_P125, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return u.K1("IT", str, true) ? "ic_tapo_p105_it.webp" : TssAssetDeviceModel.super.getAssetName(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_P300;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_P300 extends TssAssetDeviceModel {
        TAPO_P300(String str, int i10) {
            super(str, i10, "Tapo", "P300", TssAssetPackage.TAPO_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, CollectionsKt__CollectionsKt.M("AU", "JP"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_S200D;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_S200D extends TssAssetDeviceModel {
        TAPO_S200D(String str, int i10) {
            super(str, i10, "Tapo", "S200D", TssAssetPackage.TAPO_SWITCH, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.getAssetNameWithRegion$default(this, str, u.l("US"), (String) null, 4, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_TC72;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_TC72 extends TssAssetDeviceModel {
        TAPO_TC72(String str, int i10) {
            super(str, i10, "Tapo", "TC72", TssAssetPackage.TAPO_CAMERA, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_TCB72;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_TCB72 extends TssAssetDeviceModel {
        TAPO_TCB72(String str, int i10) {
            super(str, i10, "Tapo", "TCB72", TssAssetPackage.TAPO_CAMERA, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return getSvgName();
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_TP10;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_TP10 extends TssAssetDeviceModel {
        TAPO_TP10(String str, int i10) {
            super(str, i10, "Tapo", "TP10", TssAssetPackage.TAPO_PLUG, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return TssAssetDeviceModel.super.getAssetName("IT", str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0001\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0007"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$TAPO_TP15;", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "getAssetName", "", "region", "hardwareVersion", "color", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    static final class TAPO_TP15 extends TssAssetDeviceModel {
        TAPO_TP15(String str, int i10) {
            super(str, i10, "Tapo", "TP15", TssAssetDeviceModel.TAPO_P125, (u) null);
        }

        @NotNull
        public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            return u.K1("IT", str, true) ? "ic_tapo_p105_it.webp" : TssAssetDeviceModel.super.getAssetName(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel$a;", "", "", "brand", "model", "Lcom/tplink/tpm5/component/smart/tss/bean/TssAssetDeviceModel;", "a", "<init>", "()V", "deco_3.9.98_20250714064516_distRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        public static /* synthetic */ TssAssetDeviceModel b(a aVar, String str, String str2, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = "";
            }
            if ((i10 & 2) != 0) {
                str2 = "";
            }
            return aVar.a(str, str2);
        }

        @JvmStatic
        @Nullable
        public final TssAssetDeviceModel a(@Nullable String str, @Nullable String str2) {
            for (TssAssetDeviceModel tssAssetDeviceModel : TssAssetDeviceModel.values()) {
                if (u.K1(tssAssetDeviceModel.getBrand$deco_3_9_98_20250714064516_distRelease(), str, true) && u.K1(tssAssetDeviceModel.getModel$deco_3_9_98_20250714064516_distRelease(), str2, true)) {
                    return tssAssetDeviceModel;
                }
            }
            return null;
        }
    }

    static {
        Companion = new a((u) null);
    }

    private TssAssetDeviceModel(String str, String str2, Object obj) {
        this.brand = str;
        this.model = str2;
        this.delegate = obj;
    }

    @JvmStatic
    @Nullable
    public static final TssAssetDeviceModel find(@Nullable String str, @Nullable String str2) {
        return Companion.a(str, str2);
    }

    @NotNull
    public String getAssetName(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        Object obj = this.delegate;
        if (!(obj instanceof TssAssetPackage)) {
            return obj instanceof TssAssetDeviceModel ? ((TssAssetDeviceModel) obj).getAssetName(str, str2, str3) : "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ic_");
        String lowerCase = name().toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb2.append(lowerCase);
        sb2.append(".webp");
        return sb2.toString();
    }

    @NotNull
    public final String getAssetNameWithHardwareVersion(@Nullable String str, @NotNull List<String> list, @Nullable String str2) {
        f0.p(list, "hardwareVersionList");
        if (str == null || !list.contains(str)) {
            if (!(str2 == null || str2.length() == 0)) {
                return str2;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ic_");
            String lowerCase = name().toLowerCase(Locale.ROOT);
            f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            sb2.append(lowerCase);
            sb2.append(".webp");
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("ic_");
        String name = name();
        Locale locale = Locale.ROOT;
        String lowerCase2 = name.toLowerCase(locale);
        f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb3.append(lowerCase2);
        sb3.append('_');
        String lowerCase3 = str.toLowerCase(locale);
        f0.o(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb3.append(lowerCase3);
        sb3.append(".webp");
        return sb3.toString();
    }

    @NotNull
    public final String getAssetNameWithRegion(@Nullable String str, @NotNull List<String> list, @Nullable String str2) {
        f0.p(list, "regionList");
        if (str != null) {
            Locale locale = Locale.ROOT;
            String upperCase = str.toUpperCase(locale);
            f0.o(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
            if (list.contains(upperCase)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ic_");
                String lowerCase = name().toLowerCase(locale);
                f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                sb2.append(lowerCase);
                sb2.append('_');
                String lowerCase2 = str.toLowerCase(locale);
                f0.o(lowerCase2, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                sb2.append(lowerCase2);
                sb2.append(".webp");
                return sb2.toString();
            }
        }
        if (!(str2 == null || str2.length() == 0)) {
            return str2;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("ic_");
        String lowerCase3 = name().toLowerCase(Locale.ROOT);
        f0.o(lowerCase3, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb3.append(lowerCase3);
        sb3.append(".webp");
        return sb3.toString();
    }

    @NotNull
    public String getAssetPackName() {
        Object obj = this.delegate;
        if (!(obj instanceof TssAssetPackage)) {
            return obj instanceof TssAssetDeviceModel ? ((TssAssetDeviceModel) obj).getAssetPackName() : "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("tss_");
        String lowerCase = ((TssAssetPackage) this.delegate).name().toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb2.append(lowerCase);
        return sb2.toString();
    }

    @NotNull
    public final String getBrand$deco_3_9_98_20250714064516_distRelease() {
        return this.brand;
    }

    @NotNull
    public final String getModel$deco_3_9_98_20250714064516_distRelease() {
        return this.model;
    }

    @NotNull
    public final String getSvgName() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ic_");
        String lowerCase = name().toLowerCase(Locale.ROOT);
        f0.o(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        sb2.append(lowerCase);
        sb2.append(b.f79981r);
        return sb2.toString();
    }
}
