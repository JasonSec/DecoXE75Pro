package com.tplink.lib.networktoolsbox.ui.monitor.viewModel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/viewModel/NavigationHeaderViewModel;", "", "accountName", "Landroidx/databinding/ObservableField;", "", "getAccountName", "()Landroidx/databinding/ObservableField;", "isShowAccountName", "Landroidx/databinding/ObservableBoolean;", "()Landroidx/databinding/ObservableBoolean;", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface NavigationHeaderViewModel {
    @NotNull
    ObservableField<String> getAccountName();

    @NotNull
    ObservableBoolean isShowAccountName();
}
