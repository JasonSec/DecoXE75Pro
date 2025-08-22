package nl;

import dagger.hilt.processor.internal.aggregateddeps.AggregatedDeps;

@AggregatedDeps(components = {"dagger.hilt.android.components.ViewModelComponent"}, modules = {"com.tplink.apps.feature.smart.management.client.viewmodel.SmartClientViewModel_HiltModules.BindsModule"})
public class ad {
}
