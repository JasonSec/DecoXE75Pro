package com.tplink.lib.networktoolsbox.ui.guiding.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import cb.e;
import com.google.gson.Gson;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.repository.GuidingRepository;
import com.tplink.lib.networktoolsbox.common.repository.StorageRepository;
import com.tplink.lib.networktoolsbox.common.utils.b;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAPermissionList;
import com.tplink.lib.networktoolsbox.ui.guiding.model.GuideListItem;
import com.tplink.lib.networktoolsbox.ui.guiding.model.PrivacyItem;
import ec.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.n0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import up.a;
import yb.g;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010C\u001a\u00020\u000f\u0012\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0006\u0010\u0005\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0002J\u0014\u0010\n\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\u000b\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0014\u0010\f\u001a\u00020\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007J\u0006\u0010\r\u001a\u00020\u0002J\u0006\u0010\u000e\u001a\u00020\u0002R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0019R%\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\u0019R%\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00150\u00150\u00148\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\u0019R\u001d\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\u0019R\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010+\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010/\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b/\u0010.R\u0014\u00101\u001a\u0002008\u0002X\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0004¢\u0006\u0006\n\u0004\b4\u00105R'\u00108\u001a\u0012\u0012\u0004\u0012\u00020\b06j\b\u0012\u0004\u0012\u00020\b`78\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R'\u0010<\u001a\u0012\u0012\u0004\u0012\u00020\b06j\b\u0012\u0004\u0012\u00020\b`78\u0006¢\u0006\f\n\u0004\b<\u00109\u001a\u0004\b=\u0010;R'\u0010?\u001a\u0012\u0012\u0004\u0012\u00020>06j\b\u0012\u0004\u0012\u00020>`78\u0006¢\u0006\f\n\u0004\b?\u00109\u001a\u0004\b@\u0010;R'\u0010A\u001a\u0012\u0012\u0004\u0012\u00020\b06j\b\u0012\u0004\u0012\u00020\b`78\u0006¢\u0006\f\n\u0004\bA\u00109\u001a\u0004\bB\u0010;¨\u0006H"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/guiding/viewModel/GuideViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "initPermissionItemList", "initGuidePrivacyItemList", "initPlacesItemList", "initConcernsItemList", "", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/GuideListItem;", "list", "updateConcernsItemList", "updatePlacesItemList", "updatePermissionItemList", "saveUserConfig", "setPPDialogShowed", "Landroid/app/Application;", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "Landroidx/lifecycle/f0;", "", "lottieAnimReady", "Landroidx/lifecycle/f0;", "getLottieAnimReady", "()Landroidx/lifecycle/f0;", "kotlin.jvm.PlatformType", "placesChecked", "getPlacesChecked", "concernsChecked", "getConcernsChecked", "permissionChecked", "getPermissionChecked", "agreeAndContinueBtnEnable", "getAgreeAndContinueBtnEnable", "", "", "placesList", "[Ljava/lang/String;", "getPlacesList", "()[Ljava/lang/String;", "concernList", "getConcernList", "independent", "Z", "getIndependent", "()Z", "isHighContrastAvailable", "Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "guidingRepository", "Lcom/tplink/lib/networktoolsbox/common/repository/GuidingRepository;", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "storageRepo", "Lcom/tplink/lib/networktoolsbox/common/repository/StorageRepository;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "placesItemList", "Ljava/util/ArrayList;", "getPlacesItemList", "()Ljava/util/ArrayList;", "concernsItemList", "getConcernsItemList", "Lcom/tplink/lib/networktoolsbox/ui/guiding/model/PrivacyItem;", "privacyItemList", "getPrivacyItemList", "permissionItemList", "getPermissionItemList", "application", "Landroidx/lifecycle/m0;", "stateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class GuideViewModel extends BaseViewModel {
    @NotNull
    private final f0<Boolean> agreeAndContinueBtnEnable;
    @NotNull
    private final String[] concernList;
    @NotNull
    private final f0<Boolean> concernsChecked;
    @NotNull
    private final ArrayList<GuideListItem> concernsItemList;
    @NotNull
    private final Application context;
    /* access modifiers changed from: private */
    @NotNull
    public final GuidingRepository guidingRepository;
    private final boolean independent;
    private final boolean isHighContrastAvailable;
    @NotNull
    private final f0<Boolean> lottieAnimReady = new f0<>();
    @NotNull
    private final f0<Boolean> permissionChecked;
    @NotNull
    private final ArrayList<GuideListItem> permissionItemList;
    @NotNull
    private final f0<Boolean> placesChecked;
    @NotNull
    private final ArrayList<GuideListItem> placesItemList;
    @NotNull
    private final String[] placesList;
    @NotNull
    private final ArrayList<PrivacyItem> privacyItemList;
    @NotNull
    private final StorageRepository storageRepo;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public GuideViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "stateHandle");
        this.context = application;
        Boolean bool = Boolean.FALSE;
        this.placesChecked = new f0<>(bool);
        this.concernsChecked = new f0<>(bool);
        this.permissionChecked = new f0<>(Boolean.TRUE);
        this.agreeAndContinueBtnEnable = new f0<>();
        this.placesList = getStringArray(c.C0432c.tools_guide_places_array);
        this.concernList = getStringArray(c.C0432c.tools_guide_concern_array);
        this.independent = NetworkToolsBox.Companion.a();
        this.isHighContrastAvailable = g.f53357a.f();
        this.guidingRepository = (GuidingRepository) getKoin().y().t(n0.d(GuidingRepository.class), (a) null, (gm.a<tp.a>) null);
        this.storageRepo = (StorageRepository) getKoin().y().t(n0.d(StorageRepository.class), (a) null, (gm.a<tp.a>) null);
        this.placesItemList = new ArrayList<>();
        this.concernsItemList = new ArrayList<>();
        this.privacyItemList = new ArrayList<>();
        this.permissionItemList = new ArrayList<>();
        initPlacesItemList();
        initConcernsItemList();
        initGuidePrivacyItemList();
        initPermissionItemList();
    }

    private final void initGuidePrivacyItemList() {
        this.privacyItemList.clear();
        boolean unused = z.q0(this.privacyItemList, new PrivacyItem[]{new PrivacyItem(false, getString(c.r.tools_accept_privacy))});
    }

    private final void initPermissionItemList() {
        this.permissionItemList.clear();
        ArrayList<GuideListItem> arrayList = this.permissionItemList;
        int i10 = c.r.tools_guide_enable_location;
        int i11 = c.h.tools_icon_guide_location;
        int i12 = c.h.tools_guide_location_bg;
        int i13 = c.f.tools_color_card_background;
        boolean unused = z.q0(arrayList, new GuideListItem[]{new GuideListItem(i10, i11, true, i12, i13, 0), new GuideListItem(c.r.tools_guide_continue_without_any_permission, c.h.tools_icon_guide_whithout_permission, false, c.h.tools_guide_without_permission_bg, i13, 0)});
        this.permissionChecked.q(Boolean.TRUE);
    }

    @NotNull
    public final f0<Boolean> getAgreeAndContinueBtnEnable() {
        return this.agreeAndContinueBtnEnable;
    }

    @NotNull
    public final String[] getConcernList() {
        return this.concernList;
    }

    @NotNull
    public final f0<Boolean> getConcernsChecked() {
        return this.concernsChecked;
    }

    @NotNull
    public final ArrayList<GuideListItem> getConcernsItemList() {
        return this.concernsItemList;
    }

    @NotNull
    public final Application getContext() {
        return this.context;
    }

    public final boolean getIndependent() {
        return this.independent;
    }

    @NotNull
    public final f0<Boolean> getLottieAnimReady() {
        return this.lottieAnimReady;
    }

    @NotNull
    public final f0<Boolean> getPermissionChecked() {
        return this.permissionChecked;
    }

    @NotNull
    public final ArrayList<GuideListItem> getPermissionItemList() {
        return this.permissionItemList;
    }

    @NotNull
    public final f0<Boolean> getPlacesChecked() {
        return this.placesChecked;
    }

    @NotNull
    public final ArrayList<GuideListItem> getPlacesItemList() {
        return this.placesItemList;
    }

    @NotNull
    public final String[] getPlacesList() {
        return this.placesList;
    }

    @NotNull
    public final ArrayList<PrivacyItem> getPrivacyItemList() {
        return this.privacyItemList;
    }

    public final void initConcernsItemList() {
        this.concernsItemList.clear();
        ArrayList<GuideListItem> arrayList = this.concernsItemList;
        GuideListItem[] guideListItemArr = new GuideListItem[5];
        int i10 = c.r.tools_guide_concern_1;
        int i11 = c.h.tools_guide_1_1;
        int i12 = this.isHighContrastAvailable ? c.h.tools_svg_guide_4_list_0 : c.h.tools_guide_4_list_0;
        int i13 = c.f.tools_color_card_background;
        guideListItemArr[0] = new GuideListItem(i10, i11, false, i12, i13, 0);
        guideListItemArr[1] = new GuideListItem(c.r.tools_guide_concern_2, c.h.tools_guide_1_2, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_4_list_1 : c.h.tools_guide_4_list_1, i13, 1);
        guideListItemArr[2] = new GuideListItem(c.r.tools_guide_concern_3, c.h.tools_guide_1_3, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_4_list_2 : c.h.tools_guide_4_list_2, i13, 2);
        guideListItemArr[3] = new GuideListItem(c.r.tools_guide_concern_4, c.h.tools_guide_1_4, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_4_list_3 : c.h.tools_guide_4_list_3, i13, 3);
        guideListItemArr[4] = new GuideListItem(c.r.tools_guide_concern_5, c.h.tools_guide_1_5, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_never_use : c.h.tools_guide_3_list_never_use, i13, 4);
        arrayList.addAll(CollectionsKt__CollectionsKt.s(guideListItemArr));
        this.concernsChecked.q(Boolean.FALSE);
    }

    public final void initPlacesItemList() {
        this.placesItemList.clear();
        ArrayList<GuideListItem> arrayList = this.placesItemList;
        GuideListItem[] guideListItemArr = new GuideListItem[6];
        int i10 = c.r.tools_guide_places_shop;
        int i11 = c.h.tools_guide_2_1;
        int i12 = this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_mall : c.h.tools_guide_3_list_mall;
        int i13 = c.f.tools_color_card_background;
        guideListItemArr[0] = new GuideListItem(i10, i11, false, i12, i13, 0);
        guideListItemArr[1] = new GuideListItem(c.r.tools_guide_places_hotel, c.h.tools_guide_2_2, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_hotel : c.h.tools_guide_3_list_hotel, i13, 1);
        guideListItemArr[2] = new GuideListItem(c.r.tools_guide_places_res, c.h.tools_guide_2_3, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_cafe : c.h.tools_guide_3_list_cafe, i13, 2);
        guideListItemArr[3] = new GuideListItem(c.r.tools_guide_places_airport, c.h.tools_guide_2_4, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_airport : c.h.tools_guide_3_list_airport, i13, 3);
        guideListItemArr[4] = new GuideListItem(c.r.tools_guide_places_public, c.h.tools_guide_2_5, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_railway : c.h.tools_guide_3_list_railway, i13, 4);
        guideListItemArr[5] = new GuideListItem(c.r.tools_guide_places_never, c.h.tools_guide_1_5, false, this.isHighContrastAvailable ? c.h.tools_svg_guide_3_list_never_use : c.h.tools_guide_3_list_never_use, i13, 5);
        arrayList.addAll(CollectionsKt__CollectionsKt.s(guideListItemArr));
        this.placesChecked.q(Boolean.FALSE);
    }

    public final boolean isHighContrastAvailable() {
        return this.isHighContrastAvailable;
    }

    public final void saveUserConfig() {
        this.guidingRepository.setPlaces(this.placesItemList);
        this.guidingRepository.setConcerns(this.concernsItemList);
        Job unused = BuildersKt__Builders_commonKt.launch$default(v0.a(this), (CoroutineContext) null, (CoroutineStart) null, new GuideViewModel$saveUserConfig$1(this, (kotlin.coroutines.c<? super GuideViewModel$saveUserConfig$1>) null), 3, (Object) null);
        if (NetworkToolsBox.Companion.d()) {
            b.f54049a.b(this.context, true);
            sk.c.k().v(a.b.f65998d, a.C0487a.f65979r, new Gson().z(new GAPermissionList(this.permissionItemList.get(0).getChecked())));
        }
    }

    public final void setPPDialogShowed() {
        this.storageRepo.setSPBoolean(e.f35645k, true);
    }

    public final void updateConcernsItemList(@NotNull List<GuideListItem> list) {
        kotlin.jvm.internal.f0.p(list, "list");
        this.concernsItemList.clear();
        this.concernsItemList.addAll(list);
        f0<Boolean> f0Var = this.concernsChecked;
        ArrayList<GuideListItem> arrayList = this.concernsItemList;
        boolean z10 = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((GuideListItem) it2.next()).getChecked()) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        f0Var.n(Boolean.valueOf(z10));
    }

    public final void updatePermissionItemList(@NotNull List<GuideListItem> list) {
        kotlin.jvm.internal.f0.p(list, "list");
        this.permissionItemList.clear();
        this.permissionItemList.addAll(list);
        f0<Boolean> f0Var = this.permissionChecked;
        ArrayList<GuideListItem> arrayList = this.permissionItemList;
        boolean z10 = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((GuideListItem) it2.next()).getChecked()) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        f0Var.n(Boolean.valueOf(z10));
    }

    public final void updatePlacesItemList(@NotNull List<GuideListItem> list) {
        kotlin.jvm.internal.f0.p(list, "list");
        this.placesItemList.clear();
        this.placesItemList.addAll(list);
        f0<Boolean> f0Var = this.placesChecked;
        ArrayList<GuideListItem> arrayList = this.placesItemList;
        boolean z10 = false;
        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
            Iterator<T> it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (((GuideListItem) it2.next()).getChecked()) {
                        z10 = true;
                        break;
                    }
                } else {
                    break;
                }
            }
        }
        f0Var.n(Boolean.valueOf(z10));
    }
}
