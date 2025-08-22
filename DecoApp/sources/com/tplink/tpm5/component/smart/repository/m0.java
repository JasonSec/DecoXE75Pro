package com.tplink.tpm5.component.smart.repository;

import com.tplink.apps.data.smartaction.model.automation.AutomationShortCutErrorBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutActionBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutHistoryListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutListBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSceneBean;
import com.tplink.apps.data.smartaction.model.shortcut.ShortcutSetBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickActionBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickHistoryBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickHistoryResult;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickListResult;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSetResultBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\f\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0003\u001a\f\u0010\u0006\u001a\u00020\u0003*\u0004\u0018\u00010\u0004\u001a\f\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0007\u001a\f\u0010\n\u001a\u00020\u0007*\u0004\u0018\u00010\b\u001a\n\u0010\u000b\u001a\u00020\u0000*\u00020\u0001\u001a\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\f*\b\u0012\u0004\u0012\u00020\u00010\f\u001a\n\u0010\u0010\u001a\u00020\u000f*\u00020\u000e\u001a\n\u0010\u0013\u001a\u00020\u0012*\u00020\u0011\u001a\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\f*\b\u0012\u0004\u0012\u00020\u00110\f\u001a\n\u0010\u0015\u001a\u00020\u0011*\u00020\u0012\u001a\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\f*\b\u0012\u0004\u0012\u00020\u00120\f\u001a\n\u0010\u0019\u001a\u00020\u0018*\u00020\u0017\u001a\n\u0010\u001c\u001a\u00020\u001b*\u00020\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSceneBean;", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickSceneBean;", "c", "Lcom/tplink/apps/data/smartaction/model/shortcut/EnumSceneType;", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/EnumSceneType;", "b", "g", "Lcom/tplink/apps/data/smartaction/model/shortcut/EnumSceneAvatar;", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/EnumSceneAvatar;", "a", "f", "i", "", "j", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickHistoryResult;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryListBean;", "h", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickHistoryBean;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutHistoryBean;", "k", "l", "d", "e", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickListResult;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutListBean;", "m", "Lcom/tplink/tpm5/component/smart/smartaction/shortcut/repository/bo/OneClickSetResultBean;", "Lcom/tplink/apps/data/smartaction/model/shortcut/ShortcutSetBean;", "n", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class m0 {

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f79271a;

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int[] f79272b;

        /* renamed from: c  reason: collision with root package name */
        public static final /* synthetic */ int[] f79273c;

        /* renamed from: d  reason: collision with root package name */
        public static final /* synthetic */ int[] f79274d;

        /* JADX WARNING: Can't wrap try/catch for region: R(130:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|(2:37|38)|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|(2:85|86)|87|(2:89|90)|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|(2:115|116)|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|(2:175|176)|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(132:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|(2:25|26)|27|(2:29|30)|31|(2:33|34)|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|(2:85|86)|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|(2:115|116)|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|(2:175|176)|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(134:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|(2:25|26)|27|(2:29|30)|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|(2:115|116)|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|(2:175|176)|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(135:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|(2:25|26)|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|(2:81|82)|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|(2:115|116)|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|(2:175|176)|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(136:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|(2:25|26)|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|(2:77|78)|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|(2:115|116)|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|(2:175|176)|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(140:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|(2:73|74)|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(141:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|(2:69|70)|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(142:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|(2:65|66)|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(143:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|(2:17|18)|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(144:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|(2:61|62)|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(145:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|(2:57|58)|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(146:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|(2:53|54)|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(147:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(148:0|(2:1|2)|3|(2:5|6)|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|(2:49|50)|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(150:0|(2:1|2)|3|5|6|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|(2:45|46)|47|49|50|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|(2:97|98)|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Can't wrap try/catch for region: R(153:0|1|2|3|5|6|7|9|10|11|13|14|15|16|17|18|19|21|22|23|24|25|26|27|29|30|31|33|34|35|37|38|39|(2:41|42)|43|45|46|47|49|50|51|53|54|55|57|58|59|61|62|63|65|66|67|69|70|71|73|74|75|77|78|79|81|82|83|85|86|87|89|90|91|(2:93|94)|95|97|98|99|101|102|103|104|105|106|107|108|109|110|111|112|113|114|115|116|117|119|120|121|122|123|124|125|126|127|128|129|130|131|132|133|134|135|136|137|138|139|140|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|162|163|164|165|166|167|168|169|170|171|172|173|174|175|176|177|179) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:103:0x011e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:105:0x0128 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:107:0x0132 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:109:0x013c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:111:0x0146 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:113:0x0150 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:115:0x015a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:121:0x0175 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:123:0x017d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:125:0x0185 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:127:0x018d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:129:0x0195 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:131:0x019d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:133:0x01a5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:135:0x01ad */
        /* JADX WARNING: Missing exception handler attribute for start block: B:137:0x01b5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:139:0x01bd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:141:0x01c5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:143:0x01cd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:145:0x01d5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:147:0x01dd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:149:0x01e5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:151:0x01ed */
        /* JADX WARNING: Missing exception handler attribute for start block: B:153:0x01f5 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:155:0x01fd */
        /* JADX WARNING: Missing exception handler attribute for start block: B:157:0x0205 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:159:0x020d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0033 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:161:0x0215 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:163:0x021d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:165:0x0227 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:167:0x0231 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:169:0x023b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:171:0x0245 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:173:0x024f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:175:0x0259 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x003b */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005c */
        static {
            /*
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType[] r0 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                r1 = 1
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType r2 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.NORMAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                r2 = 2
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType r3 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.ALEXA     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r0[r3] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                r3 = 3
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType r4 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.NULL     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                f79271a = r0
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType[] r0 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType r4 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType.NORMAL     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType r4 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType.ALEXA     // Catch:{ NoSuchFieldError -> 0x003b }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x003b }
                r0[r4] = r2     // Catch:{ NoSuchFieldError -> 0x003b }
            L_0x003b:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType r4 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneType.NULL     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                f79272b = r0
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar[] r0 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r4 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r0[r4] = r1     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r4 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.GAME     // Catch:{ NoSuchFieldError -> 0x005c }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x005c }
                r0[r4] = r2     // Catch:{ NoSuchFieldError -> 0x005c }
            L_0x005c:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r4 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MUSIC     // Catch:{ NoSuchFieldError -> 0x0064 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0064 }
                r0[r4] = r3     // Catch:{ NoSuchFieldError -> 0x0064 }
            L_0x0064:
                r4 = 4
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r5 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MOVIE     // Catch:{ NoSuchFieldError -> 0x006d }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r0[r5] = r4     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                r5 = 5
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r6 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DINNING     // Catch:{ NoSuchFieldError -> 0x0076 }
                int r6 = r6.ordinal()     // Catch:{ NoSuchFieldError -> 0x0076 }
                r0[r6] = r5     // Catch:{ NoSuchFieldError -> 0x0076 }
            L_0x0076:
                r6 = 6
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r7 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.READING     // Catch:{ NoSuchFieldError -> 0x007f }
                int r7 = r7.ordinal()     // Catch:{ NoSuchFieldError -> 0x007f }
                r0[r7] = r6     // Catch:{ NoSuchFieldError -> 0x007f }
            L_0x007f:
                r7 = 7
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r8 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.ARRIVE_HOME     // Catch:{ NoSuchFieldError -> 0x0088 }
                int r8 = r8.ordinal()     // Catch:{ NoSuchFieldError -> 0x0088 }
                r0[r8] = r7     // Catch:{ NoSuchFieldError -> 0x0088 }
            L_0x0088:
                r8 = 8
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r9 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LEAVE_HOME     // Catch:{ NoSuchFieldError -> 0x0092 }
                int r9 = r9.ordinal()     // Catch:{ NoSuchFieldError -> 0x0092 }
                r0[r9] = r8     // Catch:{ NoSuchFieldError -> 0x0092 }
            L_0x0092:
                r9 = 9
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r10 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DAY     // Catch:{ NoSuchFieldError -> 0x009c }
                int r10 = r10.ordinal()     // Catch:{ NoSuchFieldError -> 0x009c }
                r0[r10] = r9     // Catch:{ NoSuchFieldError -> 0x009c }
            L_0x009c:
                r10 = 10
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r11 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NIGHT     // Catch:{ NoSuchFieldError -> 0x00a6 }
                int r11 = r11.ordinal()     // Catch:{ NoSuchFieldError -> 0x00a6 }
                r0[r11] = r10     // Catch:{ NoSuchFieldError -> 0x00a6 }
            L_0x00a6:
                r11 = 11
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r12 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PARTY     // Catch:{ NoSuchFieldError -> 0x00b0 }
                int r12 = r12.ordinal()     // Catch:{ NoSuchFieldError -> 0x00b0 }
                r0[r12] = r11     // Catch:{ NoSuchFieldError -> 0x00b0 }
            L_0x00b0:
                r12 = 12
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r13 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SPORTS     // Catch:{ NoSuchFieldError -> 0x00ba }
                int r13 = r13.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ba }
                r0[r13] = r12     // Catch:{ NoSuchFieldError -> 0x00ba }
            L_0x00ba:
                r13 = 13
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r14 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SLEEP     // Catch:{ NoSuchFieldError -> 0x00c4 }
                int r14 = r14.ordinal()     // Catch:{ NoSuchFieldError -> 0x00c4 }
                r0[r14] = r13     // Catch:{ NoSuchFieldError -> 0x00c4 }
            L_0x00c4:
                r14 = 14
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r15 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_ON     // Catch:{ NoSuchFieldError -> 0x00ce }
                int r15 = r15.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ce }
                r0[r15] = r14     // Catch:{ NoSuchFieldError -> 0x00ce }
            L_0x00ce:
                r15 = 15
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r16 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_OFF     // Catch:{ NoSuchFieldError -> 0x00d8 }
                int r16 = r16.ordinal()     // Catch:{ NoSuchFieldError -> 0x00d8 }
                r0[r16] = r15     // Catch:{ NoSuchFieldError -> 0x00d8 }
            L_0x00d8:
                r16 = 16
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r17 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIGHT     // Catch:{ NoSuchFieldError -> 0x00e2 }
                int r17 = r17.ordinal()     // Catch:{ NoSuchFieldError -> 0x00e2 }
                r0[r17] = r16     // Catch:{ NoSuchFieldError -> 0x00e2 }
            L_0x00e2:
                r17 = 17
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r18 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOCK     // Catch:{ NoSuchFieldError -> 0x00ec }
                int r18 = r18.ordinal()     // Catch:{ NoSuchFieldError -> 0x00ec }
                r0[r18] = r17     // Catch:{ NoSuchFieldError -> 0x00ec }
            L_0x00ec:
                r18 = 18
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r19 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PLUG     // Catch:{ NoSuchFieldError -> 0x00f6 }
                int r19 = r19.ordinal()     // Catch:{ NoSuchFieldError -> 0x00f6 }
                r0[r19] = r18     // Catch:{ NoSuchFieldError -> 0x00f6 }
            L_0x00f6:
                r19 = 19
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r20 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SWITCH     // Catch:{ NoSuchFieldError -> 0x0100 }
                int r20 = r20.ordinal()     // Catch:{ NoSuchFieldError -> 0x0100 }
                r0[r20] = r19     // Catch:{ NoSuchFieldError -> 0x0100 }
            L_0x0100:
                r20 = 20
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r21 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.OUTLET     // Catch:{ NoSuchFieldError -> 0x010a }
                int r21 = r21.ordinal()     // Catch:{ NoSuchFieldError -> 0x010a }
                r0[r21] = r20     // Catch:{ NoSuchFieldError -> 0x010a }
            L_0x010a:
                r21 = 21
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r22 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0114 }
                int r22 = r22.ordinal()     // Catch:{ NoSuchFieldError -> 0x0114 }
                r0[r22] = r21     // Catch:{ NoSuchFieldError -> 0x0114 }
            L_0x0114:
                r22 = 22
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x011e }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x011e }
                r0[r23] = r22     // Catch:{ NoSuchFieldError -> 0x011e }
            L_0x011e:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COFFEE     // Catch:{ NoSuchFieldError -> 0x0128 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0128 }
                r24 = 23
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0128 }
            L_0x0128:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COOKING     // Catch:{ NoSuchFieldError -> 0x0132 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0132 }
                r24 = 24
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0132 }
            L_0x0132:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DRINK     // Catch:{ NoSuchFieldError -> 0x013c }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x013c }
                r24 = 25
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x013c }
            L_0x013c:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIKE     // Catch:{ NoSuchFieldError -> 0x0146 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0146 }
                r24 = 26
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0146 }
            L_0x0146:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIVING_ROOM     // Catch:{ NoSuchFieldError -> 0x0150 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0150 }
                r24 = 27
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0150 }
            L_0x0150:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.HIGH_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x015a }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x015a }
                r24 = 28
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x015a }
            L_0x015a:
                com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar r23 = com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOW_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0164 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0164 }
                r24 = 29
                r0[r23] = r24     // Catch:{ NoSuchFieldError -> 0x0164 }
            L_0x0164:
                f79273c = r0
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar[] r0 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r23 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.DEFAULT     // Catch:{ NoSuchFieldError -> 0x0175 }
                int r23 = r23.ordinal()     // Catch:{ NoSuchFieldError -> 0x0175 }
                r0[r23] = r1     // Catch:{ NoSuchFieldError -> 0x0175 }
            L_0x0175:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.GAME     // Catch:{ NoSuchFieldError -> 0x017d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x017d }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x017d }
            L_0x017d:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.MUSIC     // Catch:{ NoSuchFieldError -> 0x0185 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0185 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0185 }
            L_0x0185:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.MOVIE     // Catch:{ NoSuchFieldError -> 0x018d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x018d }
                r0[r1] = r4     // Catch:{ NoSuchFieldError -> 0x018d }
            L_0x018d:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.DINNING     // Catch:{ NoSuchFieldError -> 0x0195 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0195 }
                r0[r1] = r5     // Catch:{ NoSuchFieldError -> 0x0195 }
            L_0x0195:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.READING     // Catch:{ NoSuchFieldError -> 0x019d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x019d }
                r0[r1] = r6     // Catch:{ NoSuchFieldError -> 0x019d }
            L_0x019d:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.ARRIVE_HOME     // Catch:{ NoSuchFieldError -> 0x01a5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01a5 }
                r0[r1] = r7     // Catch:{ NoSuchFieldError -> 0x01a5 }
            L_0x01a5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LEAVE_HOME     // Catch:{ NoSuchFieldError -> 0x01ad }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ad }
                r0[r1] = r8     // Catch:{ NoSuchFieldError -> 0x01ad }
            L_0x01ad:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.DAY     // Catch:{ NoSuchFieldError -> 0x01b5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01b5 }
                r0[r1] = r9     // Catch:{ NoSuchFieldError -> 0x01b5 }
            L_0x01b5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.NIGHT     // Catch:{ NoSuchFieldError -> 0x01bd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01bd }
                r0[r1] = r10     // Catch:{ NoSuchFieldError -> 0x01bd }
            L_0x01bd:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.PARTY     // Catch:{ NoSuchFieldError -> 0x01c5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01c5 }
                r0[r1] = r11     // Catch:{ NoSuchFieldError -> 0x01c5 }
            L_0x01c5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.SPORTS     // Catch:{ NoSuchFieldError -> 0x01cd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01cd }
                r0[r1] = r12     // Catch:{ NoSuchFieldError -> 0x01cd }
            L_0x01cd:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.SLEEP     // Catch:{ NoSuchFieldError -> 0x01d5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01d5 }
                r0[r1] = r13     // Catch:{ NoSuchFieldError -> 0x01d5 }
            L_0x01d5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.TURN_ON     // Catch:{ NoSuchFieldError -> 0x01dd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01dd }
                r0[r1] = r14     // Catch:{ NoSuchFieldError -> 0x01dd }
            L_0x01dd:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.TURN_OFF     // Catch:{ NoSuchFieldError -> 0x01e5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01e5 }
                r0[r1] = r15     // Catch:{ NoSuchFieldError -> 0x01e5 }
            L_0x01e5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LIGHT     // Catch:{ NoSuchFieldError -> 0x01ed }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01ed }
                r0[r1] = r16     // Catch:{ NoSuchFieldError -> 0x01ed }
            L_0x01ed:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LOCK     // Catch:{ NoSuchFieldError -> 0x01f5 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01f5 }
                r0[r1] = r17     // Catch:{ NoSuchFieldError -> 0x01f5 }
            L_0x01f5:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.PLUG     // Catch:{ NoSuchFieldError -> 0x01fd }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x01fd }
                r0[r1] = r18     // Catch:{ NoSuchFieldError -> 0x01fd }
            L_0x01fd:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.SWITCH     // Catch:{ NoSuchFieldError -> 0x0205 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0205 }
                r0[r1] = r19     // Catch:{ NoSuchFieldError -> 0x0205 }
            L_0x0205:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.OUTLET     // Catch:{ NoSuchFieldError -> 0x020d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x020d }
                r0[r1] = r20     // Catch:{ NoSuchFieldError -> 0x020d }
            L_0x020d:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.THERMOSTAT     // Catch:{ NoSuchFieldError -> 0x0215 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0215 }
                r0[r1] = r21     // Catch:{ NoSuchFieldError -> 0x0215 }
            L_0x0215:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.NETWORK_DEVICE     // Catch:{ NoSuchFieldError -> 0x021d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x021d }
                r0[r1] = r22     // Catch:{ NoSuchFieldError -> 0x021d }
            L_0x021d:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.COFFEE     // Catch:{ NoSuchFieldError -> 0x0227 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0227 }
                r2 = 23
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0227 }
            L_0x0227:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.COOKING     // Catch:{ NoSuchFieldError -> 0x0231 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0231 }
                r2 = 24
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0231 }
            L_0x0231:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.DRINK     // Catch:{ NoSuchFieldError -> 0x023b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x023b }
                r2 = 25
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x023b }
            L_0x023b:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LIKE     // Catch:{ NoSuchFieldError -> 0x0245 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0245 }
                r2 = 26
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0245 }
            L_0x0245:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LIVING_ROOM     // Catch:{ NoSuchFieldError -> 0x024f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x024f }
                r2 = 27
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x024f }
            L_0x024f:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.HIGH_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0259 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0259 }
                r2 = 28
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0259 }
            L_0x0259:
                com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar r1 = com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.EnumSceneAvatar.LOW_TEMPERATURE     // Catch:{ NoSuchFieldError -> 0x0263 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0263 }
                r2 = 29
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0263 }
            L_0x0263:
                f79274d = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.repository.m0.a.<clinit>():void");
        }
    }

    @NotNull
    public static final EnumSceneAvatar a(@Nullable com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar enumSceneAvatar) {
        if (enumSceneAvatar == null) {
            return EnumSceneAvatar.DEFAULT;
        }
        switch (a.f79273c[enumSceneAvatar.ordinal()]) {
            case 1:
                return EnumSceneAvatar.DEFAULT;
            case 2:
                return EnumSceneAvatar.GAME;
            case 3:
                return EnumSceneAvatar.MUSIC;
            case 4:
                return EnumSceneAvatar.MOVIE;
            case 5:
                return EnumSceneAvatar.DINNING;
            case 6:
                return EnumSceneAvatar.READING;
            case 7:
                return EnumSceneAvatar.ARRIVE_HOME;
            case 8:
                return EnumSceneAvatar.LEAVE_HOME;
            case 9:
                return EnumSceneAvatar.DAY;
            case 10:
                return EnumSceneAvatar.NIGHT;
            case 11:
                return EnumSceneAvatar.PARTY;
            case 12:
                return EnumSceneAvatar.SPORTS;
            case 13:
                return EnumSceneAvatar.SLEEP;
            case 14:
                return EnumSceneAvatar.TURN_ON;
            case 15:
                return EnumSceneAvatar.TURN_OFF;
            case 16:
                return EnumSceneAvatar.LIGHT;
            case 17:
                return EnumSceneAvatar.LOCK;
            case 18:
                return EnumSceneAvatar.PLUG;
            case 19:
                return EnumSceneAvatar.SWITCH;
            case 20:
                return EnumSceneAvatar.OUTLET;
            case 21:
                return EnumSceneAvatar.THERMOSTAT;
            case 22:
                return EnumSceneAvatar.NETWORK_DEVICE;
            case 23:
                return EnumSceneAvatar.COFFEE;
            case 24:
                return EnumSceneAvatar.COOKING;
            case 25:
                return EnumSceneAvatar.DRINK;
            case 26:
                return EnumSceneAvatar.LIKE;
            case 27:
                return EnumSceneAvatar.LIVING_ROOM;
            case 28:
                return EnumSceneAvatar.HIGH_TEMPERATURE;
            case 29:
                return EnumSceneAvatar.LOW_TEMPERATURE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final EnumSceneType b(@Nullable com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType enumSceneType) {
        if (enumSceneType == null) {
            return EnumSceneType.NORMAL;
        }
        int i10 = a.f79271a[enumSceneType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return EnumSceneType.ALEXA;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return EnumSceneType.NORMAL;
    }

    @NotNull
    public static final OneClickSceneBean c(@NotNull ShortcutSceneBean shortcutSceneBean) {
        f0.p(shortcutSceneBean, "<this>");
        OneClickSceneBean oneClickSceneBean = new OneClickSceneBean();
        oneClickSceneBean.setScene_id(shortcutSceneBean.getScene_id());
        oneClickSceneBean.setAvatar(a(shortcutSceneBean.getAvatar()));
        oneClickSceneBean.setScene_name(shortcutSceneBean.getScene_name());
        oneClickSceneBean.setScene_type(b(shortcutSceneBean.getScene_type()));
        List<ShortcutActionBean> action_list = shortcutSceneBean.getAction_list();
        f0.o(action_list, "this.action_list");
        oneClickSceneBean.setAction_list(f.j(action_list));
        return oneClickSceneBean;
    }

    @NotNull
    public static final OneClickHistoryBean d(@NotNull ShortcutHistoryBean shortcutHistoryBean) {
        f0.p(shortcutHistoryBean, "<this>");
        OneClickHistoryBean oneClickHistoryBean = new OneClickHistoryBean();
        oneClickHistoryBean.setHistory_id(shortcutHistoryBean.getHistory_id());
        oneClickHistoryBean.setScene_id(shortcutHistoryBean.getScene_id());
        oneClickHistoryBean.setScene_type(b(shortcutHistoryBean.getScene_type()));
        oneClickHistoryBean.setScene_name(shortcutHistoryBean.getScene_name());
        oneClickHistoryBean.setScene_time(shortcutHistoryBean.getScene_time());
        oneClickHistoryBean.setIs_success(shortcutHistoryBean.is_success());
        List<AutomationShortCutErrorBean> error_list = shortcutHistoryBean.getError_list();
        f0.o(error_list, "this.error_list");
        oneClickHistoryBean.setError_list(f.d(error_list));
        oneClickHistoryBean.setHistory_id(shortcutHistoryBean.getHistory_id());
        return oneClickHistoryBean;
    }

    @NotNull
    public static final List<OneClickHistoryBean> e(@NotNull List<? extends ShortcutHistoryBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (ShortcutHistoryBean d10 : list) {
            arrayList.add(d(d10));
        }
        return arrayList;
    }

    @NotNull
    public static final com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar f(@Nullable EnumSceneAvatar enumSceneAvatar) {
        if (enumSceneAvatar == null) {
            return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DEFAULT;
        }
        switch (a.f79274d[enumSceneAvatar.ordinal()]) {
            case 1:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DEFAULT;
            case 2:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.GAME;
            case 3:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MUSIC;
            case 4:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.MOVIE;
            case 5:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DINNING;
            case 6:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.READING;
            case 7:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.ARRIVE_HOME;
            case 8:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LEAVE_HOME;
            case 9:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DAY;
            case 10:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NIGHT;
            case 11:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PARTY;
            case 12:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SPORTS;
            case 13:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SLEEP;
            case 14:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_ON;
            case 15:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.TURN_OFF;
            case 16:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIGHT;
            case 17:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOCK;
            case 18:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.PLUG;
            case 19:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.SWITCH;
            case 20:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.OUTLET;
            case 21:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.THERMOSTAT;
            case 22:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.NETWORK_DEVICE;
            case 23:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COFFEE;
            case 24:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.COOKING;
            case 25:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.DRINK;
            case 26:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIKE;
            case 27:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LIVING_ROOM;
            case 28:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.HIGH_TEMPERATURE;
            case 29:
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneAvatar.LOW_TEMPERATURE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public static final com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType g(@Nullable EnumSceneType enumSceneType) {
        if (enumSceneType == null) {
            return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.NORMAL;
        }
        int i10 = a.f79272b[enumSceneType.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.ALEXA;
            }
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return com.tplink.apps.data.smartaction.model.shortcut.EnumSceneType.NORMAL;
    }

    @NotNull
    public static final ShortcutHistoryListBean h(@NotNull OneClickHistoryResult oneClickHistoryResult) {
        f0.p(oneClickHistoryResult, "<this>");
        ShortcutHistoryListBean shortcutHistoryListBean = new ShortcutHistoryListBean();
        List<OneClickHistoryBean> history_list = oneClickHistoryResult.getHistory_list();
        f0.o(history_list, "this.history_list");
        shortcutHistoryListBean.setHistory_list(l(history_list));
        return shortcutHistoryListBean;
    }

    @NotNull
    public static final ShortcutSceneBean i(@NotNull OneClickSceneBean oneClickSceneBean) {
        f0.p(oneClickSceneBean, "<this>");
        ShortcutSceneBean shortcutSceneBean = new ShortcutSceneBean();
        shortcutSceneBean.setScene_id(oneClickSceneBean.getScene_id());
        shortcutSceneBean.setAvatar(f(oneClickSceneBean.getAvatar()));
        shortcutSceneBean.setScene_name(oneClickSceneBean.getScene_name());
        shortcutSceneBean.setScene_type(g(oneClickSceneBean.getScene_type()));
        List<OneClickActionBean> action_list = oneClickSceneBean.getAction_list();
        f0.o(action_list, "this.action_list");
        shortcutSceneBean.setAction_list(f.y(action_list));
        return shortcutSceneBean;
    }

    @NotNull
    public static final List<ShortcutSceneBean> j(@NotNull List<? extends OneClickSceneBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (OneClickSceneBean i10 : list) {
            arrayList.add(i(i10));
        }
        return arrayList;
    }

    @NotNull
    public static final ShortcutHistoryBean k(@NotNull OneClickHistoryBean oneClickHistoryBean) {
        f0.p(oneClickHistoryBean, "<this>");
        ShortcutHistoryBean shortcutHistoryBean = new ShortcutHistoryBean();
        shortcutHistoryBean.setHistory_id(oneClickHistoryBean.getHistory_id());
        shortcutHistoryBean.setScene_id(oneClickHistoryBean.getScene_id());
        shortcutHistoryBean.setScene_type(g(oneClickHistoryBean.getScene_type()));
        shortcutHistoryBean.setScene_name(oneClickHistoryBean.getScene_name());
        shortcutHistoryBean.setScene_time(oneClickHistoryBean.getScene_time());
        shortcutHistoryBean.setIs_success(oneClickHistoryBean.is_success());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean> error_list = oneClickHistoryBean.getError_list();
        f0.o(error_list, "this.error_list");
        shortcutHistoryBean.setError_list(f.s(error_list));
        shortcutHistoryBean.setHistory_id(oneClickHistoryBean.getHistory_id());
        return shortcutHistoryBean;
    }

    @NotNull
    public static final List<ShortcutHistoryBean> l(@NotNull List<? extends OneClickHistoryBean> list) {
        f0.p(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (OneClickHistoryBean k10 : list) {
            arrayList.add(k(k10));
        }
        return arrayList;
    }

    @NotNull
    public static final ShortcutListBean m(@NotNull OneClickListResult oneClickListResult) {
        f0.p(oneClickListResult, "<this>");
        int sceneCountMax = oneClickListResult.getSceneCountMax();
        int alexaSceneCountMax = oneClickListResult.getAlexaSceneCountMax();
        int actionCountMax = oneClickListResult.getActionCountMax();
        List<OneClickSceneBean> sceneList = oneClickListResult.getSceneList();
        f0.o(sceneList, "sceneList");
        return new ShortcutListBean(sceneCountMax, alexaSceneCountMax, actionCountMax, j(sceneList), false);
    }

    @NotNull
    public static final ShortcutSetBean n(@NotNull OneClickSetResultBean oneClickSetResultBean) {
        f0.p(oneClickSetResultBean, "<this>");
        ShortcutSetBean shortcutSetBean = new ShortcutSetBean();
        shortcutSetBean.setScene_id(oneClickSetResultBean.getScene_id());
        shortcutSetBean.setIs_success(oneClickSetResultBean.is_success());
        List<com.tplink.tpm5.component.smart.smartaction.automation.repository.bo.AutomationShortCutErrorBean> error_list = oneClickSetResultBean.getError_list();
        f0.o(error_list, "this.error_list");
        shortcutSetBean.setError_list(f.s(error_list));
        return shortcutSetBean;
    }
}
