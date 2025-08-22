package com.tplink.tpm5.component.smart.repository;

import androidx.lifecycle.LiveData;
import c5.e;
import com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType;
import com.tplink.apps.data.iot.client.model.EnumIotBindStatus;
import com.tplink.apps.data.iot.client.model.EnumIotInetStatus;
import com.tplink.apps.data.iot.client.model.EnumIotNestAccountStatus;
import com.tplink.apps.data.iot.client.model.EnumIotScanStatus;
import com.tplink.apps.data.iot.client.model.IoTClientGroupBean;
import com.tplink.apps.data.iot.client.model.devicescan.IotClientExtraBean;
import com.tplink.apps.data.iot.client.model.network.SimpleClientSignalLevelBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkPriorityBean;
import com.tplink.apps.data.iot.client.model.network.SimpleLinkedDeviceBean;
import com.tplink.apps.data.iot.client.model.network.SimpleSpeedLimitBean;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.apps.network.manager.model.GenericNetwork;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType;
import com.tplink.tpm5.component.network.client.repository.bo.ClientSignalLevelBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkPriorityBean;
import com.tplink.tpm5.component.network.client.repository.bo.LinkedDeviceBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitBean;
import com.tplink.tpm5.component.network.client.repository.bo.SpeedLimitInfoBean;
import com.tplink.tpm5.component.smart.client.repository.bo.BaseIotDeviceBean;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType;
import com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType;
import com.tplink.tpm5.component.smart.client.repository.bo.IoTDeviceGroupBean;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceExtraParams;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceInheritParams;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceScanParams;
import com.tplink.tpm5.component.smart.client.repository.bo.devicescan.IotDeviceStatus;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.IotProductProfileBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.CategoryBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.DetailBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.HueBridgeInfoBean;
import com.tplink.tpm5.component.smart.client.repository.bo.iotprofile.module.ModuleBean;
import com.tplink.tpm5.component.smart.client.repository.bo.params.ScanIotDeviceParams;
import com.tplink.tpm5.component.smart.client.repository.bo.result.IotClientListResult;
import g5.b;
import g5.d;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0000*\u00020\u0001\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0004\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0005\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\b0\u000b\u001a\u000e\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r\u001a\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b*\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\u000b\u001a\f\u0010\u0015\u001a\u00020\u0014*\u0004\u0018\u00010\u0013\u001a\u000e\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0004\u0018\u00010\u0016\u001a\u000e\u0010\u0019\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\u000e\u001a\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r\u001a\f\u0010\u001d\u001a\u00020\u001c*\u0004\u0018\u00010\u001b\u001a\f\u0010\u001e\u001a\u00020\u001b*\u0004\u0018\u00010\u001c\u001a\f\u0010!\u001a\u00020 *\u0004\u0018\u00010\u001f\u001a\f\u0010\"\u001a\u00020\u001f*\u0004\u0018\u00010 \u001a\u000e\u0010%\u001a\u0004\u0018\u00010$*\u0004\u0018\u00010#\u001a\u000e\u0010&\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010$\u001a\u000e\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010'\u001a\u000e\u0010*\u001a\u0004\u0018\u00010'*\u0004\u0018\u00010(\u001a\u000e\u0010-\u001a\u0004\u0018\u00010,*\u0004\u0018\u00010+\u001a\u000e\u0010.\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010,\u001a\u000e\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010/\u001a\u000e\u00101\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010/\u001a\f\u00104\u001a\u000203*\u0004\u0018\u000102\u001a\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002060\u000b*\f\u0012\u0006\u0012\u0004\u0018\u000105\u0018\u00010\u000b\u001a\u001a\u00108\u001a\b\u0012\u0004\u0012\u0002050\u000b*\f\u0012\u0006\u0012\u0004\u0018\u000106\u0018\u00010\u000b\u001a\u0012\u0010:\u001a\u000209*\n\u0012\u0006\u0012\u0004\u0018\u0001060\u000b\u001a\n\u0010=\u001a\u00020<*\u00020;\u001a\u0016\u0010@\u001a\b\u0012\u0004\u0012\u00020?0\u000b*\b\u0012\u0004\u0012\u00020>0\u000b\u001a\n\u0010A\u001a\u00020?*\u00020>\u001a\n\u0010D\u001a\u00020C*\u00020B\u001a\n\u0010G\u001a\u00020F*\u00020E\u001a\n\u0010J\u001a\u00020I*\u00020H\u001a\u0016\u0010M\u001a\b\u0012\u0004\u0012\u00020L0\u000b*\b\u0012\u0004\u0012\u00020K0\u000b\u001a\n\u0010N\u001a\u00020L*\u00020K\u001a\n\u0010Q\u001a\u00020P*\u00020O\u001a\n\u0010T\u001a\u00020S*\u00020R\u001a\n\u0010W\u001a\u00020V*\u00020U\u001a\n\u0010X\u001a\u00020U*\u00020V¨\u0006Y"}, d2 = {"Lcom/tplink/apps/data/iot/client/model/EnumIotModuleType;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotModuleType;", "h", "w", "Lcom/tplink/apps/data/iot/client/model/EnumIotCategoryType;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotCategoryType;", "g", "v", "Lcom/tplink/tpm5/component/smart/client/repository/bo/BaseIotDeviceBean;", "Lcom/tplink/apps/data/iot/client/model/a;", "p", "", "q", "Lcom/tplink/tpm5/component/smart/client/repository/bo/IoTDeviceGroupBean;", "Lcom/tplink/apps/data/iot/client/model/IoTClientGroupBean;", "a", "Lc5/c;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceScanParams;", "e", "Lc5/e;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/params/ScanIotDeviceParams;", "k", "Lcom/tplink/tpm5/component/smart/client/repository/bo/result/IotClientListResult;", "Lc5/b;", "L", "i", "y", "Lcom/tplink/apps/data/iot/client/model/EnumIotInetStatus;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotInetStatus;", "m", "C", "Lcom/tplink/apps/data/iot/client/model/EnumIotBindStatus;", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotBindStatus;", "l", "B", "Lcom/tplink/apps/data/iot/client/model/network/SimpleLinkedDeviceBean;", "Lcom/tplink/tpm5/component/network/client/repository/bo/LinkedDeviceBean;", "n", "F", "Lcom/tplink/apps/data/iot/client/model/network/SimpleLinkPriorityBean;", "Lcom/tplink/tpm5/component/network/client/repository/bo/LinkPriorityBean;", "j", "A", "Lcom/tplink/apps/data/iot/client/model/network/SimpleSpeedLimitBean;", "Lcom/tplink/tpm5/component/network/client/repository/bo/SpeedLimitInfoBean;", "o", "M", "", "c", "z", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotScanStatus;", "Lcom/tplink/apps/data/iot/client/model/EnumIotScanStatus;", "E", "Lcom/tplink/apps/data/iot/client/model/EnumIoTClientConnectionType;", "Lcom/tplink/libtpnetwork/mesh/repository/bo/EnumConnectionType;", "f", "u", "", "N", "Lcom/tplink/tpm5/component/smart/client/repository/bo/iotprofile/IotProductProfileBean;", "Le5/a;", "D", "Lcom/tplink/tpm5/component/smart/client/repository/bo/iotprofile/module/ModuleBean;", "Lg5/d;", "I", "H", "Lcom/tplink/tpm5/component/smart/client/repository/bo/iotprofile/module/DetailBean;", "Lg5/b;", "J", "Lcom/tplink/tpm5/component/smart/client/repository/bo/EnumIotNestAccountStatus;", "Lcom/tplink/apps/data/iot/client/model/EnumIotNestAccountStatus;", "K", "Lcom/tplink/tpm5/component/smart/client/repository/bo/iotprofile/module/HueBridgeInfoBean;", "Lg5/c;", "x", "Lcom/tplink/tpm5/component/smart/client/repository/bo/iotprofile/module/CategoryBean;", "Lg5/a;", "s", "r", "Lck/a;", "Lh5/a;", "G", "Lcom/tplink/tpm5/component/smart/client/repository/bo/devicescan/IotDeviceStatus;", "Lc5/d;", "b", "Lcom/tplink/tpm5/component/network/client/repository/bo/ClientSignalLevelBean;", "Lcom/tplink/apps/data/iot/client/model/network/SimpleClientSignalLevelBean;", "t", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class x {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f79293a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f79294b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f79295c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f79296d;

        /* renamed from: e  reason: collision with root package name */
        public static final /* synthetic */ int[] f79297e;

        /* renamed from: f  reason: collision with root package name */
        public static final /* synthetic */ int[] f79298f;

        /* renamed from: g  reason: collision with root package name */
        public static final /* synthetic */ int[] f79299g;

        /* renamed from: h  reason: collision with root package name */
        public static final /* synthetic */ int[] f79300h;

        /* renamed from: i  reason: collision with root package name */
        public static final /* synthetic */ int[] f79301i;

        /* renamed from: j  reason: collision with root package name */
        public static final /* synthetic */ int[] f79302j;

        /* renamed from: k  reason: collision with root package name */
        public static final /* synthetic */ int[] f79303k;

        /* JADX WARNING: Can't wrap try/catch for region: R(160:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|(2:77|78)|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|(2:105|106)|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|(2:141|142)|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|(2:165|166)|167|169|170|(2:171|172)|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|(2:201|202)|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(161:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|(2:45|46)|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|(2:77|78)|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|(2:105|106)|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|(2:141|142)|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|(2:165|166)|167|169|170|(2:171|172)|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|(2:201|202)|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(166:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|(2:105|106)|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|(2:165|166)|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|(2:201|202)|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(167:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|(2:105|106)|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|(2:165|166)|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(169:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|(2:133|134)|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|(2:165|166)|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(172:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|(2:195|196)|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(173:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(174:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|(2:25|26)|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(175:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|(2:21|22)|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(176:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|(2:157|158)|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(177:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|(2:17|18)|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(178:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(179:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(180:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|(2:149|150)|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(182:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|149|150|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Can't wrap try/catch for region: R(183:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|21|22|23|25|26|27|29|30|31|33|34|35|37|38|39|41|42|43|45|46|47|49|50|51|53|54|55|56|57|58|59|60|61|62|63|64|65|66|67|68|69|70|71|72|73|74|75|76|77|78|79|81|82|83|84|85|86|87|88|89|90|91|92|93|94|95|96|97|98|99|100|101|102|103|104|105|106|107|109|110|111|112|113|114|115|116|117|118|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|137|138|139|140|141|142|143|145|146|147|148|149|150|151|153|154|155|156|157|158|159|161|162|163|164|165|166|167|169|170|171|172|173|175|176|177|178|179|180|181|182|183|184|185|186|187|188|189|190|191|192|193|194|195|196|197|199|200|201|202|203|205) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:101:0x014c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:103:0x0154 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:105:0x015c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:111:0x0175 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:113:0x017d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:115:0x0185 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:117:0x018d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:119:0x0195 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:121:0x019d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x01a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:125:0x01ad */
        /* JADX WARNING: Missing exception handler attribute for start block: B:127:0x01b5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x01bd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x01c5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x01cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:139:0x01e6 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:141:0x01ee */
        /* JADX WARNING: Missing exception handler attribute for start block: B:147:0x0207 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x020f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x0228 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x0230 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:163:0x0249 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:165:0x0251 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x026a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:177:0x0283 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:179:0x028b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:181:0x0293 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:183:0x029b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:185:0x02a3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:187:0x02ab */
        /* JADX WARNING: Missing exception handler attribute for start block: B:189:0x02b3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:191:0x02bb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:193:0x02c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:195:0x02cb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:201:0x02e4 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:55:0x0093 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:57:0x009b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:59:0x00a3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:61:0x00ab */
        /* JADX WARNING: Missing exception handler attribute for start block: B:63:0x00b3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:65:0x00bb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:67:0x00c3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:69:0x00cb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:71:0x00d3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x00db */
        /* JADX WARNING: Missing exception handler attribute for start block: B:75:0x00e3 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:77:0x00eb */
        /* JADX WARNING: Missing exception handler attribute for start block: B:83:0x0104 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:85:0x010c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:87:0x0114 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:89:0x011c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:91:0x0124 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:93:0x012c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:95:0x0134 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:97:0x013c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:99:0x0144 */
        static {
            /*
                com.tplink.apps.data.iot.client.model.EnumIotModuleType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r2 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r3 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.OTHER     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r4 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.ZIGBEE     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                r4 = 4
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r5 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x002b }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                r5 = 5
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r6 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.BLE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                r6 = 6
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r7 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NEST     // Catch:{ NoSuchFieldError -> 0x003d }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                r7 = 7
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r8 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.HUE     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                r8 = 8
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r9 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.CLOUD     // Catch:{ NoSuchFieldError -> 0x0050 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0050 }
                r0[r9] = r8     // Catch:{ NoSuchFieldError -> 0x0050 }
            L_0x0050:
                r9 = 9
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r10 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NETWORK     // Catch:{ NoSuchFieldError -> 0x005a }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x005a }
                r0[r10] = r9     // Catch:{ NoSuchFieldError -> 0x005a }
            L_0x005a:
                r10 = 10
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r11 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r0[r11] = r10     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                r11 = 11
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r12 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x006e }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x006e }
                r0[r12] = r11     // Catch:{ NoSuchFieldError -> 0x006e }
            L_0x006e:
                r12 = 12
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r13 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r0[r13] = r12     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                r13 = 13
                com.tplink.apps.data.iot.client.model.EnumIotModuleType r14 = com.tplink.apps.data.iot.client.model.EnumIotModuleType.MATTER     // Catch:{ NoSuchFieldError -> 0x0082 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0082 }
                r0[r14] = r13     // Catch:{ NoSuchFieldError -> 0x0082 }
            L_0x0082:
                f79293a = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.UNKNOWN     // Catch:{ NoSuchFieldError -> 0x0093 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0093 }
                r0[r14] = r1     // Catch:{ NoSuchFieldError -> 0x0093 }
            L_0x0093:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.OTHER     // Catch:{ NoSuchFieldError -> 0x009b }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x009b }
                r0[r14] = r2     // Catch:{ NoSuchFieldError -> 0x009b }
            L_0x009b:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.ZIGBEE     // Catch:{ NoSuchFieldError -> 0x00a3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a3 }
                r0[r14] = r3     // Catch:{ NoSuchFieldError -> 0x00a3 }
            L_0x00a3:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.TPRA     // Catch:{ NoSuchFieldError -> 0x00ab }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ab }
                r0[r14] = r4     // Catch:{ NoSuchFieldError -> 0x00ab }
            L_0x00ab:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.BLE     // Catch:{ NoSuchFieldError -> 0x00b3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b3 }
                r0[r14] = r5     // Catch:{ NoSuchFieldError -> 0x00b3 }
            L_0x00b3:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.NEST     // Catch:{ NoSuchFieldError -> 0x00bb }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00bb }
                r0[r14] = r6     // Catch:{ NoSuchFieldError -> 0x00bb }
            L_0x00bb:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.HUE     // Catch:{ NoSuchFieldError -> 0x00c3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c3 }
                r0[r14] = r7     // Catch:{ NoSuchFieldError -> 0x00c3 }
            L_0x00c3:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.CLOUD     // Catch:{ NoSuchFieldError -> 0x00cb }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00cb }
                r0[r14] = r8     // Catch:{ NoSuchFieldError -> 0x00cb }
            L_0x00cb:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.NETWORK     // Catch:{ NoSuchFieldError -> 0x00d3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d3 }
                r0[r14] = r9     // Catch:{ NoSuchFieldError -> 0x00d3 }
            L_0x00d3:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x00db }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00db }
                r0[r14] = r10     // Catch:{ NoSuchFieldError -> 0x00db }
            L_0x00db:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x00e3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e3 }
                r0[r14] = r11     // Catch:{ NoSuchFieldError -> 0x00e3 }
            L_0x00e3:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.TAPO     // Catch:{ NoSuchFieldError -> 0x00eb }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00eb }
                r0[r14] = r12     // Catch:{ NoSuchFieldError -> 0x00eb }
            L_0x00eb:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotModuleType.MATTER     // Catch:{ NoSuchFieldError -> 0x00f3 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f3 }
                r0[r14] = r13     // Catch:{ NoSuchFieldError -> 0x00f3 }
            L_0x00f3:
                f79294b = r0
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType[] r0 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0104 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0104 }
                r0[r14] = r1     // Catch:{ NoSuchFieldError -> 0x0104 }
            L_0x0104:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x010c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x010c }
                r0[r14] = r2     // Catch:{ NoSuchFieldError -> 0x010c }
            L_0x010c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r0[r14] = r3     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x011c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x011c }
                r0[r14] = r4     // Catch:{ NoSuchFieldError -> 0x011c }
            L_0x011c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0124 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0124 }
                r0[r14] = r5     // Catch:{ NoSuchFieldError -> 0x0124 }
            L_0x0124:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x012c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x012c }
                r0[r14] = r6     // Catch:{ NoSuchFieldError -> 0x012c }
            L_0x012c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x0134 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0134 }
                r0[r14] = r7     // Catch:{ NoSuchFieldError -> 0x0134 }
            L_0x0134:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x013c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x013c }
                r0[r14] = r8     // Catch:{ NoSuchFieldError -> 0x013c }
            L_0x013c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x0144 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0144 }
                r0[r14] = r9     // Catch:{ NoSuchFieldError -> 0x0144 }
            L_0x0144:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.HUEBRIDGE     // Catch:{ NoSuchFieldError -> 0x014c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x014c }
                r0[r14] = r10     // Catch:{ NoSuchFieldError -> 0x014c }
            L_0x014c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.TIME     // Catch:{ NoSuchFieldError -> 0x0154 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0154 }
                r0[r14] = r11     // Catch:{ NoSuchFieldError -> 0x0154 }
            L_0x0154:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.ALL     // Catch:{ NoSuchFieldError -> 0x015c }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x015c }
                r0[r14] = r12     // Catch:{ NoSuchFieldError -> 0x015c }
            L_0x015c:
                com.tplink.apps.data.iot.client.model.EnumIotCategoryType r14 = com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x0164 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0164 }
                r0[r14] = r13     // Catch:{ NoSuchFieldError -> 0x0164 }
            L_0x0164:
                f79295c = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT     // Catch:{ NoSuchFieldError -> 0x0175 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0175 }
                r0[r14] = r1     // Catch:{ NoSuchFieldError -> 0x0175 }
            L_0x0175:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SWITCH     // Catch:{ NoSuchFieldError -> 0x017d }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x017d }
                r0[r14] = r2     // Catch:{ NoSuchFieldError -> 0x017d }
            L_0x017d:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LOCK     // Catch:{ NoSuchFieldError -> 0x0185 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0185 }
                r0[r14] = r3     // Catch:{ NoSuchFieldError -> 0x0185 }
            L_0x0185:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x018d }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x018d }
                r0[r14] = r4     // Catch:{ NoSuchFieldError -> 0x018d }
            L_0x018d:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.OCCUPANCY_TAG     // Catch:{ NoSuchFieldError -> 0x0195 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x0195 }
                r0[r14] = r5     // Catch:{ NoSuchFieldError -> 0x0195 }
            L_0x0195:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SENSOR     // Catch:{ NoSuchFieldError -> 0x019d }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x019d }
                r0[r14] = r6     // Catch:{ NoSuchFieldError -> 0x019d }
            L_0x019d:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x01a5 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a5 }
                r0[r14] = r7     // Catch:{ NoSuchFieldError -> 0x01a5 }
            L_0x01a5:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.NOTIFICATION     // Catch:{ NoSuchFieldError -> 0x01ad }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ad }
                r0[r14] = r8     // Catch:{ NoSuchFieldError -> 0x01ad }
            L_0x01ad:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.SECURITY     // Catch:{ NoSuchFieldError -> 0x01b5 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b5 }
                r0[r14] = r9     // Catch:{ NoSuchFieldError -> 0x01b5 }
            L_0x01b5:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.HUEBRIDGE     // Catch:{ NoSuchFieldError -> 0x01bd }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bd }
                r0[r14] = r10     // Catch:{ NoSuchFieldError -> 0x01bd }
            L_0x01bd:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.TIME     // Catch:{ NoSuchFieldError -> 0x01c5 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c5 }
                r0[r14] = r11     // Catch:{ NoSuchFieldError -> 0x01c5 }
            L_0x01c5:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r14 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.ALL     // Catch:{ NoSuchFieldError -> 0x01cd }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x01cd }
                r0[r14] = r12     // Catch:{ NoSuchFieldError -> 0x01cd }
            L_0x01cd:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotCategoryType.LIGHT_STRIP     // Catch:{ NoSuchFieldError -> 0x01d5 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d5 }
                r0[r12] = r13     // Catch:{ NoSuchFieldError -> 0x01d5 }
            L_0x01d5:
                f79296d = r0
                com.tplink.apps.data.iot.client.model.EnumIotInetStatus[] r0 = com.tplink.apps.data.iot.client.model.EnumIotInetStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.iot.client.model.EnumIotInetStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotInetStatus.ONLINE     // Catch:{ NoSuchFieldError -> 0x01e6 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e6 }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x01e6 }
            L_0x01e6:
                com.tplink.apps.data.iot.client.model.EnumIotInetStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotInetStatus.OFFLINE     // Catch:{ NoSuchFieldError -> 0x01ee }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ee }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x01ee }
            L_0x01ee:
                com.tplink.apps.data.iot.client.model.EnumIotInetStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotInetStatus.RESET     // Catch:{ NoSuchFieldError -> 0x01f6 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f6 }
                r0[r12] = r3     // Catch:{ NoSuchFieldError -> 0x01f6 }
            L_0x01f6:
                f79297e = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.ONLINE     // Catch:{ NoSuchFieldError -> 0x0207 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0207 }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x0207 }
            L_0x0207:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.OFFLINE     // Catch:{ NoSuchFieldError -> 0x020f }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x020f }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x020f }
            L_0x020f:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.RESET     // Catch:{ NoSuchFieldError -> 0x0217 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0217 }
                r0[r12] = r3     // Catch:{ NoSuchFieldError -> 0x0217 }
            L_0x0217:
                f79298f = r0
                com.tplink.apps.data.iot.client.model.EnumIotBindStatus[] r0 = com.tplink.apps.data.iot.client.model.EnumIotBindStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.iot.client.model.EnumIotBindStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotBindStatus.NEW     // Catch:{ NoSuchFieldError -> 0x0228 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0228 }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x0228 }
            L_0x0228:
                com.tplink.apps.data.iot.client.model.EnumIotBindStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotBindStatus.SKIPPED     // Catch:{ NoSuchFieldError -> 0x0230 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0230 }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x0230 }
            L_0x0230:
                com.tplink.apps.data.iot.client.model.EnumIotBindStatus r12 = com.tplink.apps.data.iot.client.model.EnumIotBindStatus.BINDED     // Catch:{ NoSuchFieldError -> 0x0238 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0238 }
                r0[r12] = r3     // Catch:{ NoSuchFieldError -> 0x0238 }
            L_0x0238:
                f79299g = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.NEW     // Catch:{ NoSuchFieldError -> 0x0249 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0249 }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x0249 }
            L_0x0249:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.SKIPPED     // Catch:{ NoSuchFieldError -> 0x0251 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0251 }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x0251 }
            L_0x0251:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.BINDED     // Catch:{ NoSuchFieldError -> 0x0259 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0259 }
                r0[r12] = r3     // Catch:{ NoSuchFieldError -> 0x0259 }
            L_0x0259:
                f79300h = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus.SCANNING     // Catch:{ NoSuchFieldError -> 0x026a }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x026a }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x026a }
            L_0x026a:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus r12 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus.IDLE     // Catch:{ NoSuchFieldError -> 0x0272 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0272 }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x0272 }
            L_0x0272:
                f79301i = r0
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType[] r0 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r12 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_4     // Catch:{ NoSuchFieldError -> 0x0283 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0283 }
                r0[r12] = r1     // Catch:{ NoSuchFieldError -> 0x0283 }
            L_0x0283:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r12 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5     // Catch:{ NoSuchFieldError -> 0x028b }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x028b }
                r0[r12] = r2     // Catch:{ NoSuchFieldError -> 0x028b }
            L_0x028b:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r12 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_1     // Catch:{ NoSuchFieldError -> 0x0293 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x0293 }
                r0[r12] = r3     // Catch:{ NoSuchFieldError -> 0x0293 }
            L_0x0293:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_2     // Catch:{ NoSuchFieldError -> 0x029b }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x029b }
                r0[r3] = r4     // Catch:{ NoSuchFieldError -> 0x029b }
            L_0x029b:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND6     // Catch:{ NoSuchFieldError -> 0x02a3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02a3 }
                r0[r3] = r5     // Catch:{ NoSuchFieldError -> 0x02a3 }
            L_0x02a3:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.WIRED     // Catch:{ NoSuchFieldError -> 0x02ab }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02ab }
                r0[r3] = r6     // Catch:{ NoSuchFieldError -> 0x02ab }
            L_0x02ab:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND6_2     // Catch:{ NoSuchFieldError -> 0x02b3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02b3 }
                r0[r3] = r7     // Catch:{ NoSuchFieldError -> 0x02b3 }
            L_0x02b3:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND5     // Catch:{ NoSuchFieldError -> 0x02bb }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02bb }
                r0[r3] = r8     // Catch:{ NoSuchFieldError -> 0x02bb }
            L_0x02bb:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND5_BAND6     // Catch:{ NoSuchFieldError -> 0x02c3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02c3 }
                r0[r3] = r9     // Catch:{ NoSuchFieldError -> 0x02c3 }
            L_0x02c3:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND6     // Catch:{ NoSuchFieldError -> 0x02cb }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02cb }
                r0[r3] = r10     // Catch:{ NoSuchFieldError -> 0x02cb }
            L_0x02cb:
                com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r3 = com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType.BAND2_BAND5_BAND6     // Catch:{ NoSuchFieldError -> 0x02d3 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02d3 }
                r0[r3] = r11     // Catch:{ NoSuchFieldError -> 0x02d3 }
            L_0x02d3:
                f79302j = r0
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus[] r0 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus r3 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus.LINKED     // Catch:{ NoSuchFieldError -> 0x02e4 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x02e4 }
                r0[r3] = r1     // Catch:{ NoSuchFieldError -> 0x02e4 }
            L_0x02e4:
                com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus r1 = com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus.UNLINKED     // Catch:{ NoSuchFieldError -> 0x02ec }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x02ec }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x02ec }
            L_0x02ec:
                f79303k = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.x.a.<clinit>():void");
        }
    }

    @Nullable
    public static final SimpleLinkPriorityBean A(@Nullable LinkPriorityBean linkPriorityBean) {
        if (linkPriorityBean == null) {
            return null;
        }
        SimpleLinkPriorityBean simpleLinkPriorityBean = new SimpleLinkPriorityBean();
        simpleLinkPriorityBean.setBandAuto(linkPriorityBean.isBandAuto());
        simpleLinkPriorityBean.setBand(u(linkPriorityBean.getBand()));
        simpleLinkPriorityBean.setDeviceAuto(linkPriorityBean.isDeviceAuto());
        String deviceId = linkPriorityBean.getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        simpleLinkPriorityBean.setDeviceId(deviceId);
        return simpleLinkPriorityBean;
    }

    @NotNull
    public static final EnumIotBindStatus B(@Nullable com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus enumIotBindStatus) {
        int i10 = enumIotBindStatus == null ? -1 : a.f79300h[enumIotBindStatus.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return EnumIotBindStatus.SKIPPED;
            }
            if (i10 == 3) {
                return EnumIotBindStatus.BINDED;
            }
        }
        return EnumIotBindStatus.NEW;
    }

    @NotNull
    public static final EnumIotInetStatus C(@Nullable com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus enumIotInetStatus) {
        int i10 = enumIotInetStatus == null ? -1 : a.f79298f[enumIotInetStatus.ordinal()];
        return i10 != 1 ? (i10 == 2 || i10 != 3) ? EnumIotInetStatus.OFFLINE : EnumIotInetStatus.RESET : EnumIotInetStatus.ONLINE;
    }

    @NotNull
    public static final e5.a D(@NotNull IotProductProfileBean iotProductProfileBean) {
        f0.p(iotProductProfileBean, "<this>");
        e5.a aVar = new e5.a();
        List<ModuleBean> module_list = iotProductProfileBean.getModule_list();
        f0.o(module_list, "this.module_list");
        aVar.f(I(module_list));
        List<CategoryBean> category_list = iotProductProfileBean.getCategory_list();
        f0.o(category_list, "this.category_list");
        aVar.e(s(category_list));
        return aVar;
    }

    @NotNull
    public static final EnumIotScanStatus E(@Nullable com.tplink.tpm5.component.smart.client.repository.bo.EnumIotScanStatus enumIotScanStatus) {
        return (enumIotScanStatus == null ? -1 : a.f79301i[enumIotScanStatus.ordinal()]) != 1 ? EnumIotScanStatus.IDLE : EnumIotScanStatus.SCANNING;
    }

    @Nullable
    public static final SimpleLinkedDeviceBean F(@Nullable LinkedDeviceBean linkedDeviceBean) {
        LiveData<GenericNetwork> w10;
        GenericNetwork f10;
        List<GenericDevice> F;
        if (linkedDeviceBean == null) {
            return null;
        }
        SimpleLinkedDeviceBean simpleLinkedDeviceBean = new SimpleLinkedDeviceBean();
        simpleLinkedDeviceBean.setDeviceId(linkedDeviceBean.getDeviceId());
        simpleLinkedDeviceBean.setConnectionType(u(linkedDeviceBean.getConnectionType()));
        simpleLinkedDeviceBean.setWiredConnected(linkedDeviceBean.isWiredConnected());
        ClientSignalLevelBean signalLevel = linkedDeviceBean.getSignalLevel();
        f0.o(signalLevel, "linkedDeviceBean.signalLevel");
        simpleLinkedDeviceBean.setSignalLevel(t(signalLevel));
        simpleLinkedDeviceBean.setPrioritySignal(linkedDeviceBean.getPrioritySignal());
        simpleLinkedDeviceBean.setDeviceNameResId(-1);
        int wifiMIMO = linkedDeviceBean.getWifiMIMO();
        if (wifiMIMO == null) {
            wifiMIMO = 0;
        }
        simpleLinkedDeviceBean.setWifiMIMO(wifiMIMO);
        String wirelessVer = linkedDeviceBean.getWirelessVer();
        String str = "";
        if (wirelessVer == null) {
            wirelessVer = str;
        }
        simpleLinkedDeviceBean.setWirelessVer(wirelessVer);
        String wifiBandwidth = linkedDeviceBean.getWifiBandwidth();
        if (wifiBandwidth == null) {
            wifiBandwidth = str;
        }
        simpleLinkedDeviceBean.setWifiBandwidth(wifiBandwidth);
        String wifiEncryption = linkedDeviceBean.getWifiEncryption();
        if (wifiEncryption != null) {
            str = wifiEncryption;
        }
        simpleLinkedDeviceBean.setWifiEncryption(str);
        c c10 = com.tplink.tpm5.component.core.di.a.f60578a.c();
        if (!(c10 == null || (w10 = c10.w()) == null || (f10 = w10.f()) == null || (F = f10.F()) == null)) {
            for (GenericDevice next : F) {
                if (f0.g(next.getDeviceId(), linkedDeviceBean.getDeviceId())) {
                    simpleLinkedDeviceBean.setDeviceName(next.getDeviceNickname());
                }
            }
        }
        return simpleLinkedDeviceBean;
    }

    @NotNull
    public static final h5.a G(@NotNull ck.a aVar) {
        f0.p(aVar, "<this>");
        return new h5.a(aVar.a(), aVar.b(), aVar.c(), aVar.d(), aVar.e());
    }

    @NotNull
    public static final d H(@NotNull ModuleBean moduleBean) {
        f0.p(moduleBean, "<this>");
        d dVar = new d();
        EnumIotModuleType module = moduleBean.getModule();
        f0.o(module, "this.module");
        dVar.h(w(module));
        DetailBean detail = moduleBean.getDetail();
        f0.o(detail, "this.detail");
        dVar.g(J(detail));
        dVar.e(moduleBean.getAvatar());
        dVar.f(moduleBean.getBadge_number());
        return dVar;
    }

    @NotNull
    public static final List<d> I(@NotNull List<? extends ModuleBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ModuleBean H : list) {
            arrayList.add(H(H));
        }
        return arrayList;
    }

    @NotNull
    public static final b J(@NotNull DetailBean detailBean) {
        f0.p(detailBean, "<this>");
        b bVar = new b();
        List<CategoryBean> category_list = detailBean.getCategory_list();
        EnumIotNestAccountStatus enumIotNestAccountStatus = null;
        bVar.g(category_list != null ? s(category_list) : null);
        HueBridgeInfoBean bridge_info = detailBean.getBridge_info();
        bVar.f(bridge_info != null ? x(bridge_info) : null);
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus nest_account_state = detailBean.getNest_account_state();
        if (nest_account_state != null) {
            enumIotNestAccountStatus = K(nest_account_state);
        }
        bVar.h(enumIotNestAccountStatus);
        bVar.i(detailBean.getStructure_badge_number());
        bVar.j(detailBean.isSupportUnEncryptPwdProtocol());
        return bVar;
    }

    @NotNull
    public static final EnumIotNestAccountStatus K(@NotNull com.tplink.tpm5.component.smart.client.repository.bo.EnumIotNestAccountStatus enumIotNestAccountStatus) {
        f0.p(enumIotNestAccountStatus, "<this>");
        int i10 = a.f79303k[enumIotNestAccountStatus.ordinal()];
        if (i10 == 1) {
            return EnumIotNestAccountStatus.LINKED;
        }
        if (i10 == 2) {
            return EnumIotNestAccountStatus.UNLINKED;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public static final c5.b L(@Nullable IotClientListResult iotClientListResult) {
        if (iotClientListResult == null) {
            return null;
        }
        c5.b bVar = new c5.b();
        bVar.g(E(iotClientListResult.getStatus()));
        bVar.h(iotClientListResult.getWaitTime());
        bVar.f(iotClientListResult.getMaxIotPerCategory());
        List<BaseIotDeviceBean> baseIotDeviceBeanList = iotClientListResult.getBaseIotDeviceBeanList();
        f0.o(baseIotDeviceBeanList, "this.baseIotDeviceBeanList");
        bVar.e(q(baseIotDeviceBeanList));
        return bVar;
    }

    @Nullable
    public static final SimpleSpeedLimitBean M(@Nullable SpeedLimitInfoBean speedLimitInfoBean) {
        if (speedLimitInfoBean == null) {
            return null;
        }
        SimpleSpeedLimitBean simpleSpeedLimitBean = new SimpleSpeedLimitBean();
        simpleSpeedLimitBean.setEnable(speedLimitInfoBean.isEnable());
        SpeedLimitBean upload = speedLimitInfoBean.getUpload();
        if (upload != null) {
            simpleSpeedLimitBean.setUpSpeed(upload.getSpeed());
        }
        SpeedLimitBean download = speedLimitInfoBean.getDownload();
        if (download != null) {
            simpleSpeedLimitBean.setDownSpeed(download.getSpeed());
        }
        return simpleSpeedLimitBean;
    }

    public static final boolean N(@NotNull List<? extends EnumConnectionType> list) {
        f0.p(list, "<this>");
        return list.contains(EnumConnectionType.BAND5_2) | list.contains(EnumConnectionType.BAND5) | list.contains(EnumConnectionType.BAND5_1);
    }

    @Nullable
    public static final IoTClientGroupBean a(@Nullable IoTDeviceGroupBean ioTDeviceGroupBean) {
        if (ioTDeviceGroupBean == null) {
            return null;
        }
        IoTClientGroupBean ioTClientGroupBean = new IoTClientGroupBean();
        ioTClientGroupBean.setId(ioTDeviceGroupBean.getId());
        ioTClientGroupBean.setIndex(ioTDeviceGroupBean.getIndex());
        return ioTClientGroupBean;
    }

    @NotNull
    public static final c5.d b(@NotNull IotDeviceStatus iotDeviceStatus) {
        f0.p(iotDeviceStatus, "<this>");
        c5.d dVar = new c5.d();
        dVar.e(E(iotDeviceStatus.getStatus()));
        dVar.f(iotDeviceStatus.getWaitTime());
        dVar.d(iotDeviceStatus.getMaxIotPerCategory());
        return dVar;
    }

    @Nullable
    public static final String c(@Nullable String str) {
        if (f0.g(str, "need_pwd_to_control")) {
            return "need_pwd_to_control";
        }
        if (f0.g(str, "need_update_iot_firmware")) {
            return "need_update_iot_firmware";
        }
        return null;
    }

    @NotNull
    public static final ClientSignalLevelBean d(@NotNull SimpleClientSignalLevelBean simpleClientSignalLevelBean) {
        f0.p(simpleClientSignalLevelBean, "<this>");
        ClientSignalLevelBean clientSignalLevelBean = new ClientSignalLevelBean();
        clientSignalLevelBean.setBand5G(simpleClientSignalLevelBean.getBand5G());
        clientSignalLevelBean.setBand6G(simpleClientSignalLevelBean.getBand6G());
        clientSignalLevelBean.setBand25G(simpleClientSignalLevelBean.getBand25G());
        clientSignalLevelBean.setBand26G(simpleClientSignalLevelBean.getBand26G());
        clientSignalLevelBean.setBand2G4(simpleClientSignalLevelBean.getBand2G4());
        clientSignalLevelBean.setBand256G(simpleClientSignalLevelBean.getBand256G());
        clientSignalLevelBean.setBand56G(simpleClientSignalLevelBean.getBand56G());
        clientSignalLevelBean.setBand5G1(simpleClientSignalLevelBean.getBand5G1());
        clientSignalLevelBean.setBand5G2(simpleClientSignalLevelBean.getBand5G2());
        clientSignalLevelBean.setBand6G2(simpleClientSignalLevelBean.getBand6G2());
        return clientSignalLevelBean;
    }

    @NotNull
    public static final List<IotDeviceScanParams> e(@Nullable List<? extends c5.c> list) {
        EnumIotCategoryType enumIotCategoryType;
        EnumIotModuleType enumIotModuleType;
        IotClientExtraBean b10;
        com.tplink.apps.data.iot.client.model.EnumIotModuleType c10;
        com.tplink.apps.data.iot.client.model.EnumIotCategoryType a10;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (c5.c cVar : list) {
                IotDeviceScanParams iotDeviceScanParams = new IotDeviceScanParams();
                Integer num = null;
                if (cVar == null || (a10 = cVar.a()) == null) {
                    enumIotCategoryType = null;
                } else {
                    f0.o(a10, "category");
                    enumIotCategoryType = g(a10);
                }
                iotDeviceScanParams.setCategory(enumIotCategoryType);
                if (cVar == null || (c10 = cVar.c()) == null) {
                    enumIotModuleType = null;
                } else {
                    f0.o(c10, "module");
                    enumIotModuleType = h(c10);
                }
                iotDeviceScanParams.setModule(enumIotModuleType);
                if (cVar != null) {
                    num = cVar.d();
                }
                iotDeviceScanParams.setSubcategory(num);
                if (!(cVar == null || (b10 = cVar.b()) == null)) {
                    f0.o(b10, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
                    IotDeviceExtraParams iotDeviceExtraParams = new IotDeviceExtraParams();
                    iotDeviceExtraParams.setExpire_time(b10.getExpire_time());
                    iotDeviceExtraParams.setHue_bridge_id(b10.getHue_bridge_id());
                    iotDeviceExtraParams.setToken(b10.getToken());
                    IotDeviceInheritParams iotDeviceInheritParams = new IotDeviceInheritParams();
                    c5.a quick_setup = b10.getQuick_setup();
                    iotDeviceInheritParams.setInheritStatus(quick_setup != null ? quick_setup.a() : false);
                    iotDeviceExtraParams.setQuick_setup(iotDeviceInheritParams);
                    iotDeviceScanParams.setDetail(iotDeviceExtraParams);
                }
                arrayList.add(iotDeviceScanParams);
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0032, code lost:
        r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0034, code lost:
        r0.add(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004a, code lost:
        r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        r0.add(r1);
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.util.List<com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType> f(@org.jetbrains.annotations.Nullable java.util.List<? extends com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType> r3) {
        /*
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            if (r3 == 0) goto L_0x0053
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r3 = r3.iterator()
        L_0x000d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L_0x0053
            java.lang.Object r1 = r3.next()
            com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType r1 = (com.tplink.apps.data.iot.client.model.EnumIoTClientConnectionType) r1
            if (r1 != 0) goto L_0x001d
            r1 = -1
            goto L_0x0025
        L_0x001d:
            int[] r2 = com.tplink.tpm5.component.smart.repository.x.a.f79302j
            int r1 = r1.ordinal()
            r1 = r2[r1]
        L_0x0025:
            switch(r1) {
                case 1: goto L_0x004d;
                case 2: goto L_0x004a;
                case 3: goto L_0x0047;
                case 4: goto L_0x0044;
                case 5: goto L_0x0041;
                case 6: goto L_0x003e;
                case 7: goto L_0x0041;
                case 8: goto L_0x0038;
                case 9: goto L_0x0032;
                case 10: goto L_0x002f;
                case 11: goto L_0x0029;
                default: goto L_0x0028;
            }
        L_0x0028:
            goto L_0x000d
        L_0x0029:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
            r0.add(r1)
            goto L_0x0032
        L_0x002f:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
            goto L_0x0034
        L_0x0032:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5
        L_0x0034:
            r0.add(r1)
            goto L_0x0041
        L_0x0038:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
            r0.add(r1)
            goto L_0x004a
        L_0x003e:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.WIRED
            goto L_0x004f
        L_0x0041:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND6
            goto L_0x004f
        L_0x0044:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_2
            goto L_0x004f
        L_0x0047:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5_1
            goto L_0x004f
        L_0x004a:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND5
            goto L_0x004f
        L_0x004d:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType r1 = com.tplink.libtpnetwork.mesh.repository.bo.EnumConnectionType.BAND2_4
        L_0x004f:
            r0.add(r1)
            goto L_0x000d
        L_0x0053:
            java.util.List r3 = kotlin.collections.CollectionsKt___CollectionsKt.Q5(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.x.f(java.util.List):java.util.List");
    }

    @NotNull
    public static final EnumIotCategoryType g(@NotNull com.tplink.apps.data.iot.client.model.EnumIotCategoryType enumIotCategoryType) {
        f0.p(enumIotCategoryType, "<this>");
        switch (a.f79295c[enumIotCategoryType.ordinal()]) {
            case 1:
                return EnumIotCategoryType.LIGHT;
            case 2:
                return EnumIotCategoryType.SWITCH;
            case 3:
                return EnumIotCategoryType.LOCK;
            case 4:
                return EnumIotCategoryType.THERMOSTAT;
            case 5:
                return EnumIotCategoryType.OCCUPANCY_TAG;
            case 6:
                return EnumIotCategoryType.SENSOR;
            case 7:
                return EnumIotCategoryType.NETWORK_DEVICE;
            case 8:
                return EnumIotCategoryType.NOTIFICATION;
            case 9:
                return EnumIotCategoryType.SECURITY;
            case 10:
                return EnumIotCategoryType.HUEBRIDGE;
            case 11:
                return EnumIotCategoryType.TIME;
            case 12:
                return EnumIotCategoryType.ALL;
            case 13:
                return EnumIotCategoryType.LIGHT_STRIP;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final EnumIotModuleType h(@NotNull com.tplink.apps.data.iot.client.model.EnumIotModuleType enumIotModuleType) {
        f0.p(enumIotModuleType, "<this>");
        switch (a.f79293a[enumIotModuleType.ordinal()]) {
            case 1:
                return EnumIotModuleType.UNKNOWN;
            case 2:
                return EnumIotModuleType.OTHER;
            case 3:
                return EnumIotModuleType.ZIGBEE;
            case 4:
                return EnumIotModuleType.TPRA;
            case 5:
                return EnumIotModuleType.BLE;
            case 6:
                return EnumIotModuleType.NEST;
            case 7:
                return EnumIotModuleType.HUE;
            case 8:
                return EnumIotModuleType.CLOUD;
            case 9:
                return EnumIotModuleType.NETWORK;
            case 10:
                return EnumIotModuleType.NETWORK_DEVICE;
            case 11:
                return EnumIotModuleType.NOTIFICATION;
            case 12:
                return EnumIotModuleType.TAPO;
            case 13:
                return EnumIotModuleType.MATTER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Nullable
    public static final IoTDeviceGroupBean i(@Nullable IoTClientGroupBean ioTClientGroupBean) {
        if (ioTClientGroupBean == null) {
            return null;
        }
        IoTDeviceGroupBean ioTDeviceGroupBean = new IoTDeviceGroupBean();
        ioTDeviceGroupBean.setId(ioTClientGroupBean.getId());
        ioTDeviceGroupBean.setIndex(ioTClientGroupBean.getIndex());
        return ioTDeviceGroupBean;
    }

    @Nullable
    public static final LinkPriorityBean j(@Nullable SimpleLinkPriorityBean simpleLinkPriorityBean) {
        if (simpleLinkPriorityBean == null) {
            return null;
        }
        LinkPriorityBean linkPriorityBean = new LinkPriorityBean();
        linkPriorityBean.setBandAuto(simpleLinkPriorityBean.isBandAuto());
        linkPriorityBean.setBand(f(simpleLinkPriorityBean.getBand()));
        linkPriorityBean.setDeviceAuto(simpleLinkPriorityBean.isDeviceAuto());
        String deviceId = simpleLinkPriorityBean.getDeviceId();
        if (deviceId == null) {
            deviceId = "";
        }
        linkPriorityBean.setDeviceId(deviceId);
        return linkPriorityBean;
    }

    @NotNull
    public static final ScanIotDeviceParams k(@Nullable e eVar) {
        ScanIotDeviceParams scanIotDeviceParams = new ScanIotDeviceParams();
        scanIotDeviceParams.setScan_list(e(eVar != null ? eVar.a() : null));
        return scanIotDeviceParams;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus l(@Nullable EnumIotBindStatus enumIotBindStatus) {
        int i10 = enumIotBindStatus == null ? -1 : a.f79299g[enumIotBindStatus.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.SKIPPED;
            }
            if (i10 == 3) {
                return com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.BINDED;
            }
        }
        return com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus.NEW;
    }

    @NotNull
    public static final com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus m(@Nullable EnumIotInetStatus enumIotInetStatus) {
        int i10 = enumIotInetStatus == null ? -1 : a.f79297e[enumIotInetStatus.ordinal()];
        return i10 != 1 ? (i10 == 2 || i10 != 3) ? com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.OFFLINE : com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.RESET : com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus.ONLINE;
    }

    @Nullable
    public static final LinkedDeviceBean n(@Nullable SimpleLinkedDeviceBean simpleLinkedDeviceBean) {
        if (simpleLinkedDeviceBean == null) {
            return null;
        }
        LinkedDeviceBean linkedDeviceBean = new LinkedDeviceBean();
        linkedDeviceBean.setDeviceId(simpleLinkedDeviceBean.getDeviceId());
        linkedDeviceBean.setConnectionType(f(simpleLinkedDeviceBean.getConnectionType()));
        SimpleClientSignalLevelBean signalLevel = simpleLinkedDeviceBean.getSignalLevel();
        f0.o(signalLevel, "simpleLinkBean.signalLevel");
        linkedDeviceBean.setSignalLevel(d(signalLevel));
        String wirelessVer = simpleLinkedDeviceBean.getWirelessVer();
        String str = "";
        if (wirelessVer == null) {
            wirelessVer = str;
        }
        linkedDeviceBean.setWirelessVer(wirelessVer);
        Integer wifiMIMO = simpleLinkedDeviceBean.getWifiMIMO();
        if (wifiMIMO == null) {
            wifiMIMO = 0;
        }
        f0.o(wifiMIMO, "simpleLinkBean.wifiMIMO ?: 0");
        linkedDeviceBean.setWifiMIMO(wifiMIMO.intValue());
        String wifiBandwidth = simpleLinkedDeviceBean.getWifiBandwidth();
        if (wifiBandwidth == null) {
            wifiBandwidth = str;
        }
        linkedDeviceBean.setWifiBandwidth(wifiBandwidth);
        String wifiEncryption = simpleLinkedDeviceBean.getWifiEncryption();
        if (wifiEncryption != null) {
            str = wifiEncryption;
        }
        linkedDeviceBean.setWifiEncryption(str);
        return linkedDeviceBean;
    }

    @Nullable
    public static final SpeedLimitInfoBean o(@Nullable SimpleSpeedLimitBean simpleSpeedLimitBean) {
        if (simpleSpeedLimitBean == null) {
            return null;
        }
        SpeedLimitInfoBean speedLimitInfoBean = new SpeedLimitInfoBean();
        SpeedLimitBean speedLimitBean = new SpeedLimitBean();
        speedLimitBean.setSpeed(simpleSpeedLimitBean.getUpSpeed());
        speedLimitInfoBean.setUpload(speedLimitBean);
        SpeedLimitBean speedLimitBean2 = new SpeedLimitBean();
        speedLimitBean2.setSpeed(simpleSpeedLimitBean.getDownSpeed());
        speedLimitInfoBean.setDownload(speedLimitBean2);
        speedLimitInfoBean.setEnable(simpleSpeedLimitBean.isEnable());
        return speedLimitInfoBean;
    }

    @NotNull
    public static final com.tplink.apps.data.iot.client.model.a p(@NotNull BaseIotDeviceBean baseIotDeviceBean) {
        f0.p(baseIotDeviceBean, "<this>");
        com.tplink.apps.data.iot.client.model.a aVar = new com.tplink.apps.data.iot.client.model.a();
        aVar.R(baseIotDeviceBean.getIot_client_id());
        EnumIotModuleType module = baseIotDeviceBean.getModule();
        f0.o(module, "this.module");
        aVar.W(w(module));
        aVar.e0(baseIotDeviceBean.getType_name());
        aVar.X(baseIotDeviceBean.getName());
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotInetStatus inet_status = baseIotDeviceBean.getInet_status();
        SimpleSpeedLimitBean simpleSpeedLimitBean = null;
        aVar.O(inet_status != null ? C(inet_status) : null);
        com.tplink.tpm5.component.smart.client.repository.bo.EnumIotBindStatus bind_status = baseIotDeviceBean.getBind_status();
        aVar.F(bind_status != null ? B(bind_status) : null);
        aVar.H(baseIotDeviceBean.getBrief_state());
        EnumIotCategoryType category = baseIotDeviceBean.getCategory();
        f0.o(category, "this.category");
        aVar.I(v(category));
        aVar.b0(baseIotDeviceBean.getSubcategory());
        aVar.d0(baseIotDeviceBean.getTrigger_type());
        aVar.E(baseIotDeviceBean.getAvatar());
        LinkedDeviceBean linked_device_info = baseIotDeviceBean.getLinked_device_info();
        aVar.U(linked_device_info != null ? F(linked_device_info) : null);
        String innerStatus = baseIotDeviceBean.getInnerStatus();
        aVar.P(innerStatus != null ? z(innerStatus) : null);
        LinkPriorityBean linkPriorityBean = baseIotDeviceBean.getLinkPriorityBean();
        aVar.T(linkPriorityBean != null ? A(linkPriorityBean) : null);
        aVar.J(baseIotDeviceBean.getClient_mesh());
        aVar.L(baseIotDeviceBean.getEnableIsolation());
        IoTDeviceGroupBean group = baseIotDeviceBean.getGroup();
        aVar.N(group != null ? a(group) : null);
        aVar.K(baseIotDeviceBean.getDetail());
        aVar.Q(baseIotDeviceBean.getInterfaceType());
        SpeedLimitInfoBean speedLimit = baseIotDeviceBean.getSpeedLimit();
        if (speedLimit != null) {
            simpleSpeedLimitBean = M(speedLimit);
        }
        aVar.a0(simpleSpeedLimitBean);
        aVar.D(baseIotDeviceBean.getAccessTime());
        aVar.Z(baseIotDeviceBean.getSpace_id());
        Boolean isFirstConnected = baseIotDeviceBean.isFirstConnected();
        if (isFirstConnected == null) {
            isFirstConnected = Boolean.FALSE;
        }
        aVar.M(isFirstConnected);
        String brand = baseIotDeviceBean.getBrand();
        String str = "";
        if (brand == null) {
            brand = str;
        }
        aVar.G(brand);
        int onlineTime = baseIotDeviceBean.getOnlineTime();
        if (onlineTime == null) {
            onlineTime = 0;
        }
        aVar.Y(onlineTime);
        int lastOnlineTime = baseIotDeviceBean.getLastOnlineTime();
        if (lastOnlineTime == null) {
            lastOnlineTime = 0;
        }
        aVar.S(lastOnlineTime);
        String model = baseIotDeviceBean.getModel();
        if (model == null) {
            model = str;
        }
        aVar.V(model);
        String systemVersion = baseIotDeviceBean.getSystemVersion();
        if (systemVersion != null) {
            str = systemVersion;
        }
        aVar.c0(str);
        return aVar;
    }

    @NotNull
    public static final List<com.tplink.apps.data.iot.client.model.a> q(@NotNull List<? extends BaseIotDeviceBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (BaseIotDeviceBean p10 : list) {
            arrayList.add(p(p10));
        }
        return arrayList;
    }

    @NotNull
    public static final g5.a r(@NotNull CategoryBean categoryBean) {
        f0.p(categoryBean, "<this>");
        g5.a aVar = new g5.a();
        EnumIotCategoryType category = categoryBean.getCategory();
        f0.o(category, "this.category");
        aVar.e(v(category));
        aVar.d(categoryBean.getBadge_number());
        aVar.f(categoryBean.getSubcategory());
        return aVar;
    }

    @NotNull
    public static final List<g5.a> s(@NotNull List<? extends CategoryBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (CategoryBean r10 : list) {
            arrayList.add(r(r10));
        }
        return arrayList;
    }

    @NotNull
    public static final SimpleClientSignalLevelBean t(@NotNull ClientSignalLevelBean clientSignalLevelBean) {
        f0.p(clientSignalLevelBean, "<this>");
        SimpleClientSignalLevelBean simpleClientSignalLevelBean = new SimpleClientSignalLevelBean();
        simpleClientSignalLevelBean.setBand5G(clientSignalLevelBean.getBand5G());
        simpleClientSignalLevelBean.setBand6G(clientSignalLevelBean.getBand6G());
        simpleClientSignalLevelBean.setBand25G(clientSignalLevelBean.getBand25G());
        simpleClientSignalLevelBean.setBand26G(clientSignalLevelBean.getBand26G());
        simpleClientSignalLevelBean.setBand2G4(clientSignalLevelBean.getBand2G4());
        simpleClientSignalLevelBean.setBand256G(clientSignalLevelBean.getBand256G());
        simpleClientSignalLevelBean.setBand56G(clientSignalLevelBean.getBand56G());
        simpleClientSignalLevelBean.setBand5G1(clientSignalLevelBean.getBand5G1());
        simpleClientSignalLevelBean.setBand5G2(clientSignalLevelBean.getBand5G2());
        simpleClientSignalLevelBean.setBand6G2(clientSignalLevelBean.getBand6G2());
        return simpleClientSignalLevelBean;
    }

    @NotNull
    public static final List<EnumIoTClientConnectionType> u(@Nullable List<? extends EnumConnectionType> list) {
        EnumIoTClientConnectionType enumIoTClientConnectionType;
        HashSet hashSet = new HashSet();
        if (list != null) {
            EnumConnectionType enumConnectionType = EnumConnectionType.BAND2_4;
            boolean contains = list.contains(enumConnectionType) & N(list);
            EnumConnectionType enumConnectionType2 = EnumConnectionType.BAND6;
            if (contains && list.contains(enumConnectionType2)) {
                enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND2_BAND5_BAND6;
            } else if (list.contains(enumConnectionType) && N(list)) {
                enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND2_BAND5;
            } else if (list.contains(enumConnectionType) && list.contains(enumConnectionType2)) {
                enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND2_BAND6;
            } else {
                EnumConnectionType enumConnectionType3 = EnumConnectionType.BAND5;
                if (list.contains(enumConnectionType3) && list.contains(enumConnectionType2)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND5_BAND6;
                } else if (list.contains(EnumConnectionType.WIRED)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.WIRED;
                } else if (list.contains(enumConnectionType)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND2_4;
                } else if (list.contains(enumConnectionType3)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND5;
                } else if (list.contains(EnumConnectionType.BAND5_1)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND5_1;
                } else if (list.contains(EnumConnectionType.BAND5_2)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND5_2;
                } else if (list.contains(enumConnectionType2)) {
                    enumIoTClientConnectionType = EnumIoTClientConnectionType.BAND6;
                }
            }
            hashSet.add(enumIoTClientConnectionType);
        }
        return CollectionsKt___CollectionsKt.Q5(hashSet);
    }

    @NotNull
    public static final com.tplink.apps.data.iot.client.model.EnumIotCategoryType v(@NotNull EnumIotCategoryType enumIotCategoryType) {
        f0.p(enumIotCategoryType, "<this>");
        switch (a.f79296d[enumIotCategoryType.ordinal()]) {
            case 1:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT;
            case 2:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SWITCH;
            case 3:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LOCK;
            case 4:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.THERMOSTAT;
            case 5:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.OCCUPANCY_TAG;
            case 6:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SENSOR;
            case 7:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NETWORK_DEVICE;
            case 8:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.NOTIFICATION;
            case 9:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.SECURITY;
            case 10:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.HUEBRIDGE;
            case 11:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.TIME;
            case 12:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.ALL;
            case 13:
                return com.tplink.apps.data.iot.client.model.EnumIotCategoryType.LIGHT_STRIP;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final com.tplink.apps.data.iot.client.model.EnumIotModuleType w(@NotNull EnumIotModuleType enumIotModuleType) {
        f0.p(enumIotModuleType, "<this>");
        switch (a.f79294b[enumIotModuleType.ordinal()]) {
            case 1:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.UNKNOWN;
            case 2:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.OTHER;
            case 3:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.ZIGBEE;
            case 4:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.TPRA;
            case 5:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.BLE;
            case 6:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.NEST;
            case 7:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.HUE;
            case 8:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.CLOUD;
            case 9:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.NETWORK;
            case 10:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.NETWORK_DEVICE;
            case 11:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.NOTIFICATION;
            case 12:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.TAPO;
            case 13:
                return com.tplink.apps.data.iot.client.model.EnumIotModuleType.MATTER;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final g5.c x(@NotNull HueBridgeInfoBean hueBridgeInfoBean) {
        f0.p(hueBridgeInfoBean, "<this>");
        g5.c cVar = new g5.c();
        cVar.f(hueBridgeInfoBean.getIotHueBridge());
        List<BaseIotDeviceBean> baseBridgeList = hueBridgeInfoBean.getBaseBridgeList();
        f0.o(baseBridgeList, "this.baseBridgeList");
        cVar.d(q(baseBridgeList));
        cVar.e(hueBridgeInfoBean.getBridge_count_max());
        return cVar;
    }

    @Nullable
    public static final IoTClientGroupBean y(@Nullable IoTDeviceGroupBean ioTDeviceGroupBean) {
        if (ioTDeviceGroupBean == null) {
            return null;
        }
        IoTClientGroupBean ioTClientGroupBean = new IoTClientGroupBean();
        ioTClientGroupBean.setId(ioTDeviceGroupBean.getId());
        ioTClientGroupBean.setIndex(ioTDeviceGroupBean.getIndex());
        return ioTClientGroupBean;
    }

    @Nullable
    public static final String z(@Nullable String str) {
        if (f0.g(str, "need_pwd_to_control")) {
            return "need_pwd_to_control";
        }
        if (f0.g(str, "need_update_iot_firmware")) {
            return "need_update_iot_firmware";
        }
        return null;
    }
}
