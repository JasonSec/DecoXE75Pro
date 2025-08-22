package ak;

import androidx.annotation.NonNull;
import bk.b;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.c;
import com.tplink.tpm5.component.quicksetup.bean.MeshOnboardingAttachmentBean;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template.MeshGuidePageViewModel;

public class a {
    private a() {
    }

    @NonNull
    public static c<DefaultPagerPageViewModel<MeshGuidePageViewModel>, MeshGuidePageViewModel> a(OnboardingDeviceModel onboardingDeviceModel, @NonNull MeshOnboardingAttachmentBean meshOnboardingAttachmentBean) {
        return meshOnboardingAttachmentBean.isAutoMeshGuide() ? new bk.a(onboardingDeviceModel) : new b(onboardingDeviceModel, meshOnboardingAttachmentBean);
    }
}
