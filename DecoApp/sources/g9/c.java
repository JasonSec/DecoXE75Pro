package g9;

import android.content.Context;
import com.tplink.apps.design.c;
import com.tplink.apps.design.view.flow.pager.DefaultPagerPageViewModel;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.navigation.action.PageAction;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageTipViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.IoTPageViewModel;
import com.tplink.apps.feature.smart.onboarding.view.template.navigate.a;
import com.tplink.apps.feature.smart.onboarding.view.template.pager.a;
import java.util.ArrayList;
import java.util.List;

public class c extends a {

    /* renamed from: f  reason: collision with root package name */
    private List<DefaultPagerPageViewModel<IoTPageViewModel>> f47769f;

    /* renamed from: g  reason: collision with root package name */
    private IoTOnboardingDeviceModel f47770g;

    public c(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        this.f47770g = ioTOnboardingDeviceModel;
    }

    private List<DefaultPagerPageViewModel<IoTPageViewModel>> g(Context context) {
        ArrayList arrayList = new ArrayList();
        DefaultPagerPageViewModel.b bVar = new DefaultPagerPageViewModel.b();
        int i10 = c.f.mp_iot_fragment_iot_onboarding_svg_template;
        arrayList.add(bVar.g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47770g.getCheckStatusTitleTextRes()).T(this.f47770g.getCheckStatusTipsTextRes()).l0(this.f47770g.getCheckStatusSecondTipsTextRes()).L(this.f47770g.getCheckStatusTapoBackgroundImageRes()).Q(this.f47770g.getCheckStatusDotTapoBackgroundImageRes()).R(this.f47770g.getCheckStatusDotTapoForegroundImageRes()).f0(this.f47770g.getCheckStatusPrimaryButtonTextRes()).V(this.f47770g.getCheckStatusLinkTextRes()).I()).i(new a.b().g(new PageNavigationAction(PageAction.EXIT)).h(new PageNavigationAction(PageAction.NAVIGATE_FORWARD)).f().c()).e());
        arrayList.add(new DefaultPagerPageViewModel.b().g(Integer.valueOf(i10)).j(new IoTPageViewModel.b().q0(this.f47770g.getResetTitleTextRes()).n0(this.f47770g.getResetTipContentViewId()).o0(j(context, this.f47770g)).L(this.f47770g.getResetTapoBackgroundImageRes()).Q(this.f47770g.getRestDotTapoBackgroundImageRes()).R(this.f47770g.getResetDotTapoForegroundImageRes()).I()).i(new a.b().f().c()).e());
        return arrayList;
    }

    private int h(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return IoTOnboardingDeviceModel.P115.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p115_reset_first_tip : (IoTOnboardingDeviceModel.P125.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.TP15.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125M.equals(ioTOnboardingDeviceModel)) ? c.i.mp_iot_tapo_plug_p125_reset_first_tip : IoTOnboardingDeviceModel.P300.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p300_reset_first_tip : c.i.mp_iot_tapo_plug_reset_first_tip;
    }

    private int i(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return (IoTOnboardingDeviceModel.P115.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.TP15.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125M.equals(ioTOnboardingDeviceModel)) ? c.i.mp_iot_tapo_plug_p115_reset_first_tip_title : IoTOnboardingDeviceModel.P300.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p300_reset_first_tip_title : c.i.mp_iot_tapo_plug_reset_first_tip_title;
    }

    private IoTPageTipViewModel j(Context context, IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        IoTPageTipViewModel.b m10;
        int i10;
        IoTPageTipViewModel.b bVar = new IoTPageTipViewModel.b();
        if (IoTOnboardingDeviceModel.EP25_BLE.equals(ioTOnboardingDeviceModel)) {
            i10 = c.i.mp_iot_tapo_plug_p125_reset_second_tip;
        } else if (IoTOnboardingDeviceModel.P400M.equals(ioTOnboardingDeviceModel)) {
            i10 = c.i.mp_iot_tapo_plug_p400_reset_tip;
        } else {
            com.tplink.apps.extensions.spannable.a H = com.tplink.apps.extensions.spannable.a.H();
            String string = context.getString(i(ioTOnboardingDeviceModel));
            int i11 = c.f.mp_shape_circle_color_text_primary_dp_6;
            m10 = bVar.k(H.G(context, string, i11, true)).j(h(ioTOnboardingDeviceModel)).n(com.tplink.apps.extensions.spannable.a.H().G(context, context.getString(l(ioTOnboardingDeviceModel)), i11, true)).m(k(ioTOnboardingDeviceModel));
            return m10.h();
        }
        m10 = bVar.j(i10);
        return m10.h();
    }

    private int k(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return IoTOnboardingDeviceModel.P115.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p115_reset_second_tip : (IoTOnboardingDeviceModel.P125.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.TP15.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125M.equals(ioTOnboardingDeviceModel)) ? c.i.mp_iot_tapo_plug_p125_reset_second_tip : IoTOnboardingDeviceModel.P300.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p300_reset_second_tip : c.i.mp_iot_tapo_plug_reset_second_tip;
    }

    private int l(IoTOnboardingDeviceModel ioTOnboardingDeviceModel) {
        return (IoTOnboardingDeviceModel.P115.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.TP15.equals(ioTOnboardingDeviceModel) || IoTOnboardingDeviceModel.P125M.equals(ioTOnboardingDeviceModel)) ? c.i.mp_iot_tapo_plug_p115_reset_second_tip_title : IoTOnboardingDeviceModel.P300.equals(ioTOnboardingDeviceModel) ? c.i.mp_iot_tapo_plug_p300_reset_second_tip_title : c.i.mp_iot_tapo_plug_reset_second_tip_title;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> a(Context context) {
        List<DefaultPagerPageViewModel<IoTPageViewModel>> g10 = g(context);
        this.f47769f = g10;
        return g10;
    }

    public List<DefaultPagerPageViewModel<IoTPageViewModel>> b() {
        return this.f47769f;
    }
}
