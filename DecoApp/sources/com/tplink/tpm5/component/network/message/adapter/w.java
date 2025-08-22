package com.tplink.tpm5.component.network.message.adapter;

import com.tplink.tpm5.component.network.message.bean.MessageListItem;
import java.util.ArrayList;
import java.util.Comparator;

public final /* synthetic */ class w implements Comparator {
    public final int compare(Object obj, Object obj2) {
        return ((MessageListItem) ((ArrayList) obj).get(0)).compareTo((MessageListItem) ((ArrayList) obj2).get(0));
    }
}
