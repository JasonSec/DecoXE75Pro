package ik;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.tpm5.skin.widget.SkinCirqueTimePickerClockView;
import com.tplink.tpm5.skin.widget.SkinDeviceDetailTopologyView;
import com.tplink.tpm5.skin.widget.SkinDeviceTopologyView;
import com.tplink.tpm5.skin.widget.SkinImmersiveCoordinatorLayout;
import com.tplink.tpm5.skin.widget.SkinLottieAnimationView;
import com.tplink.tpm5.skin.widget.SkinSlideTimePickerView;
import com.tplink.tpm5.skin.widget.SkinSpeedTestView;
import com.tplink.tpm5.skin.widget.SkinTPCircleCountDownView;
import com.tplink.tpm5.skin.widget.SkinTPDropDownView;
import skin.support.app.d;

public class a implements d {
    public View a(@NonNull Context context, String str, @NonNull AttributeSet attributeSet) {
        View skinDeviceTopologyView;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1610106613:
                if (str.equals("com.tplink.tpm5.component.network.device.view.DeviceTopologyView")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1083968385:
                if (str.equals("com.tplink.tpm5.widget.TPCircleCountDownView")) {
                    c10 = 1;
                    break;
                }
                break;
            case -129039085:
                if (str.equals("com.tplink.tpm5.component.more.speedtest.view.SpeedTestView")) {
                    c10 = 2;
                    break;
                }
                break;
            case 347112516:
                if (str.equals("com.tplink.tpm5.widget.dropdown.TPDropDownView")) {
                    c10 = 3;
                    break;
                }
                break;
            case 642885659:
                if (str.equals("com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView")) {
                    c10 = 4;
                    break;
                }
                break;
            case 834943818:
                if (str.equals("com.tplink.tpm5.widget.ImmersiveCoordinatorLayout")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1600104841:
                if (str.equals("com.tplink.apps.feature.parentalcontrols.athome.widget.SlideTimePickerView")) {
                    c10 = 6;
                    break;
                }
                break;
            case 1834948284:
                if (str.equals("com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView")) {
                    c10 = 7;
                    break;
                }
                break;
            case 2041703408:
                if (str.equals("com.airbnb.lottie.LottieAnimationView")) {
                    c10 = 8;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                skinDeviceTopologyView = new SkinDeviceTopologyView(context, attributeSet);
                break;
            case 1:
                skinDeviceTopologyView = new SkinTPCircleCountDownView(context, attributeSet);
                break;
            case 2:
                skinDeviceTopologyView = new SkinSpeedTestView(context, attributeSet);
                break;
            case 3:
                skinDeviceTopologyView = new SkinTPDropDownView(context, attributeSet);
                break;
            case 4:
                skinDeviceTopologyView = new SkinCirqueTimePickerClockView(context, attributeSet);
                break;
            case 5:
                skinDeviceTopologyView = new SkinImmersiveCoordinatorLayout(context, attributeSet);
                break;
            case 6:
                skinDeviceTopologyView = new SkinSlideTimePickerView(context, attributeSet);
                break;
            case 7:
                skinDeviceTopologyView = new SkinDeviceDetailTopologyView(context, attributeSet);
                break;
            case 8:
                skinDeviceTopologyView = new SkinLottieAnimationView(context, attributeSet);
                break;
            default:
                return null;
        }
        return skinDeviceTopologyView;
    }
}
