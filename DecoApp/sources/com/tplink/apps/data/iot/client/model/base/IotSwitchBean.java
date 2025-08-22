package com.tplink.apps.data.iot.client.model.base;

import com.google.gson.i;
import com.tplink.apps.data.iot.client.model.iotdetail.SwitchDetail;
import java.io.Serializable;

public class IotSwitchBean extends IotClientBean implements Serializable, Cloneable {
    private SwitchDetail switchDetail;

    public IotSwitchBean() {
    }

    public IotSwitchBean(i iVar) {
        if (iVar != null) {
            this.switchDetail = new SwitchDetail(iVar);
        }
    }

    public IotSwitchBean clone() {
        IotSwitchBean iotSwitchBean = (IotSwitchBean) super.clone();
        SwitchDetail switchDetail2 = this.switchDetail;
        if (switchDetail2 != null) {
            iotSwitchBean.setDetail(switchDetail2.clone());
        }
        return iotSwitchBean;
    }

    public Object getDetail() {
        return this.switchDetail;
    }

    public double getEnergy_usage_past30() {
        if (this.switchDetail.getEnergyUsageFunctionDetail() == null || this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_past30() == null) {
            return -1.0d;
        }
        return this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_past30().doubleValue();
    }

    public double getEnergy_usage_past7() {
        if (this.switchDetail.getEnergyUsageFunctionDetail() == null || this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_past7() == null) {
            return -1.0d;
        }
        return this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_past7().doubleValue();
    }

    public double getEnergy_usage_today() {
        if (this.switchDetail.getEnergyUsageFunctionDetail() == null || this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_today() == null) {
            return -1.0d;
        }
        return this.switchDetail.getEnergyUsageFunctionDetail().getEnergy_usage_today().doubleValue();
    }

    public int getPower_level() {
        if (this.switchDetail.getPowerLevelFunctionDetail() == null || this.switchDetail.getPowerLevelFunctionDetail().getPower_level() == null) {
            return -1;
        }
        return this.switchDetail.getPowerLevelFunctionDetail().getPower_level().intValue();
    }

    public SwitchDetail getSwitchDetail() {
        return this.switchDetail;
    }

    public double getTime_usage_past30() {
        if (this.switchDetail.getTimeUsageFunctionDetail() == null || this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_past30() == null) {
            return -1.0d;
        }
        return this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_past30().doubleValue();
    }

    public double getTime_usage_past7() {
        if (this.switchDetail.getTimeUsageFunctionDetail() == null || this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_past7() == null) {
            return -1.0d;
        }
        return this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_past7().doubleValue();
    }

    public double getTime_usage_today() {
        if (this.switchDetail.getTimeUsageFunctionDetail() == null || this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_today() == null) {
            return -1.0d;
        }
        return this.switchDetail.getTimeUsageFunctionDetail().getTime_usage_today().doubleValue();
    }

    public boolean isEnergyUsageSupport() {
        return (getSubcategory().intValue() & 16) > 0;
    }

    public boolean isIdentifySupport() {
        return (getSubcategory().intValue() & 32) > 0;
    }

    public boolean isLevelControlSupport() {
        return (getSubcategory().intValue() & 2) > 0;
    }

    public boolean isOnAndOffSupport() {
        return (getSubcategory().intValue() & 1) > 0;
    }

    public boolean isPlug() {
        return (getSubcategory().intValue() & 4) > 0;
    }

    public boolean isTimeUsageSupport() {
        return (getSubcategory().intValue() & 8) > 0;
    }

    public boolean is_on() {
        if (this.switchDetail.getOnOffFunctionDetail() == null || this.switchDetail.getOnOffFunctionDetail().is_on() == null) {
            return false;
        }
        return this.switchDetail.getOnOffFunctionDetail().is_on().booleanValue();
    }

    public void setDetail(Object obj) {
        this.switchDetail = (SwitchDetail) obj;
    }

    public void setIs_on(boolean z10) {
        if (!isOnAndOffSupport()) {
            throw new UnsupportedOperationException("This plug device is not support on/off operation!");
        } else if (this.switchDetail.getOnOffFunctionDetail() != null) {
            this.switchDetail.getOnOffFunctionDetail().setIs_on(Boolean.valueOf(z10));
        }
    }

    public void setPower_level(int i10) {
        if (!isLevelControlSupport()) {
            throw new UnsupportedOperationException("This plug device is not support power level control operation!");
        } else if (this.switchDetail.getPowerLevelFunctionDetail() != null) {
            this.switchDetail.getPowerLevelFunctionDetail().setPower_level(i10);
        }
    }

    public void setSwitchDetail(SwitchDetail switchDetail2) {
        this.switchDetail = switchDetail2;
    }
}
