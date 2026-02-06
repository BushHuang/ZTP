package androidx.navigation;

import android.os.Bundle;
import androidx.navigation.Navigator;

@Navigator.Name("NoOp")
public class NoOpNavigator extends Navigator<NavDestination> {
    @Override
    public NavDestination createDestination() {
        return new NavDestination(this);
    }

    @Override
    public NavDestination navigate(NavDestination navDestination, Bundle bundle, NavOptions navOptions, Navigator.Extras extras) {
        return navDestination;
    }

    @Override
    public boolean popBackStack() {
        return true;
    }
}
