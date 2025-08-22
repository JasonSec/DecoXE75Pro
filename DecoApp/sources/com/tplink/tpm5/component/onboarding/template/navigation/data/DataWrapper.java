package com.tplink.tpm5.component.onboarding.template.navigation.data;

import android.os.Parcelable;
import androidx.annotation.Nullable;

public interface DataWrapper extends Parcelable {
    @Nullable
    static <T> T R(DataWrapper dataWrapper) {
        if (dataWrapper == null) {
            return null;
        }
        return dataWrapper.getClass().equals(PageStringData.class) ? ((PageStringData) dataWrapper).b() : dataWrapper;
    }

    @Nullable
    static <T> DataWrapper wrap(T t10) {
        if (t10.getClass().equals(String.class)) {
            return new PageStringData((String) t10);
        }
        if (t10 instanceof DataWrapper) {
            return (DataWrapper) t10;
        }
        return null;
    }
}
