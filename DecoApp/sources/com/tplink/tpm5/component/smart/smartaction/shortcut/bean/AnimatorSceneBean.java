package com.tplink.tpm5.component.smart.smartaction.shortcut.bean;

import com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean;
import java.io.Serializable;

public class AnimatorSceneBean implements Serializable, Comparable<AnimatorSceneBean> {
    public static final int ANIMATOR_FAIL = 6;
    public static final int ANIMATOR_FAIL_ING = 7;
    public static final int ANIMATOR_LOADING = 3;
    public static final int ANIMATOR_NONE = 1;
    public static final int ANIMATOR_START = 2;
    public static final int ANIMATOR_SUCCESS = 4;
    public static final int ANIMATOR_SUCCESS_ING = 5;
    private int index;
    private OneClickSceneBean sceneBean;
    private int state = 1;

    public AnimatorSceneBean() {
    }

    public AnimatorSceneBean(OneClickSceneBean oneClickSceneBean) {
        this.sceneBean = oneClickSceneBean;
    }

    public AnimatorSceneBean clone() {
        AnimatorSceneBean animatorSceneBean;
        CloneNotSupportedException e10;
        try {
            animatorSceneBean = (AnimatorSceneBean) super.clone();
            try {
                OneClickSceneBean oneClickSceneBean = this.sceneBean;
                if (oneClickSceneBean != null) {
                    animatorSceneBean.setSceneBean(oneClickSceneBean.clone());
                }
            } catch (CloneNotSupportedException e11) {
                e10 = e11;
                e10.printStackTrace();
                return animatorSceneBean;
            }
        } catch (CloneNotSupportedException e12) {
            CloneNotSupportedException cloneNotSupportedException = e12;
            animatorSceneBean = null;
            e10 = cloneNotSupportedException;
            e10.printStackTrace();
            return animatorSceneBean;
        }
        return animatorSceneBean;
    }

    public int compareTo(AnimatorSceneBean animatorSceneBean) {
        return this.index - animatorSceneBean.index;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.sceneBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean equals(java.lang.Object r2) {
        /*
            r1 = this;
            boolean r0 = r2 instanceof com.tplink.tpm5.component.smart.smartaction.shortcut.bean.AnimatorSceneBean
            if (r0 == 0) goto L_0x0023
            com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean r0 = r1.sceneBean
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = r0.getScene_id()
            if (r0 == 0) goto L_0x0023
            com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean r0 = r1.sceneBean
            java.lang.String r0 = r0.getScene_id()
            com.tplink.tpm5.component.smart.smartaction.shortcut.bean.AnimatorSceneBean r2 = (com.tplink.tpm5.component.smart.smartaction.shortcut.bean.AnimatorSceneBean) r2
            com.tplink.tpm5.component.smart.smartaction.shortcut.repository.bo.OneClickSceneBean r2 = r2.getSceneBean()
            java.lang.String r2 = r2.getScene_id()
            boolean r2 = r0.equals(r2)
            return r2
        L_0x0023:
            boolean r2 = super.equals(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.smart.smartaction.shortcut.bean.AnimatorSceneBean.equals(java.lang.Object):boolean");
    }

    public int getIndex() {
        return this.index;
    }

    public OneClickSceneBean getSceneBean() {
        return this.sceneBean;
    }

    public int getState() {
        return this.state;
    }

    public void setIndex(int i10) {
        this.index = i10;
    }

    public void setSceneBean(OneClickSceneBean oneClickSceneBean) {
        this.sceneBean = oneClickSceneBean;
    }

    public void setState(int i10) {
        this.state = i10;
    }
}
