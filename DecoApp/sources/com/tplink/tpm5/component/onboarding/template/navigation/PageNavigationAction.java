package com.tplink.tpm5.component.onboarding.template.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.tplink.tpm5.component.onboarding.template.navigation.action.PageAction;
import com.tplink.tpm5.component.onboarding.template.navigation.data.DataWrapper;
import java.io.Serializable;

public class PageNavigationAction implements Parcelable, Serializable {
    public static final Parcelable.Creator<PageNavigationAction> CREATOR = new a();
    private final PageAction action;
    @Nullable
    private final DataWrapper dataWrapper;

    class a implements Parcelable.Creator<PageNavigationAction> {
        a() {
        }

        /* renamed from: a */
        public PageNavigationAction createFromParcel(Parcel parcel) {
            return new PageNavigationAction(parcel);
        }

        /* renamed from: b */
        public PageNavigationAction[] newArray(int i10) {
            return new PageNavigationAction[i10];
        }
    }

    protected PageNavigationAction(Parcel parcel) {
        this.action = PageAction.valueOf(parcel.readString());
        this.dataWrapper = (DataWrapper) parcel.readParcelable(getClass().getClassLoader());
    }

    public PageNavigationAction(PageAction pageAction) {
        this.action = pageAction;
        this.dataWrapper = null;
    }

    public PageNavigationAction(PageAction pageAction, Object obj) {
        this.action = pageAction;
        this.dataWrapper = DataWrapper.wrap(obj);
    }

    public int describeContents() {
        return 0;
    }

    public PageAction getAction() {
        return this.action;
    }

    @Nullable
    public Object getData() {
        return DataWrapper.R(this.dataWrapper);
    }

    @Nullable
    public DataWrapper getDataWrapper() {
        return this.dataWrapper;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.action.name());
        parcel.writeParcelable(this.dataWrapper, i10);
    }
}
