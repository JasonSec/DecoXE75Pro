package nl;

import dagger.hilt.processor.internal.aggregateddeps.AggregatedDeps;

@AggregatedDeps(components = {"dagger.hilt.android.components.ActivityRetainedComponent"}, modules = {"com.tplink.apps.feature.trafficusage.viewmodel.TrafficUsageDetailViewModel_HiltModules.KeyModule"})
public class ui {
}
