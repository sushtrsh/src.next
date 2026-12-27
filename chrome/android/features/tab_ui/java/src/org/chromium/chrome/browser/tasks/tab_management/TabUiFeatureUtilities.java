// Copyright 2020 The Chromium Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package org.chromium.chrome.browser.tasks.tab_management;

import android.os.Build;

import org.chromium.base.ContextUtils;
import org.chromium.build.annotations.NullMarked;
import org.chromium.chrome.browser.flags.ChromeFeatureList;
import org.chromium.ui.base.DeviceFormFactor;

import java.util.Locale;
import java.util.Set;

/** A class to handle the state of flags for tab_management. */
@NullMarked
public class TabUiFeatureUtilities {
    private static final Set<String> TAB_TEARING_OEM_ALLOWLIST = Set.of("samsung");

    /** Returns whether device OEM is allow-listed for tab tearing */
    public static boolean doesOemSupportDragToCreateInstance() {
        return TAB_TEARING_OEM_ALLOWLIST.contains(Build.MANUFACTURER.toLowerCase(Locale.US));
    }

    /** Returns whether the Android Tab UI refactor is enabled. */
    public static boolean isAndroidTabUiRefactorEnabled() {
        return ChromeFeatureList.sAndroidTabUiRefactor.isEnabled();
    }

    /**
     * Returns whether the Grid Tab Switcher is enabled.
     *
     * @param context The activity context.
     */
    public static boolean isGridTabSwitcherEnabled(android.content.Context context) {
        String activeTabSwitcher =
                ContextUtils.getAppSharedPreferences().getString("active_tabswitcher", "default");
        if (activeTabSwitcher.equals("default")
                || activeTabSwitcher.equals("original")
                || activeTabSwitcher.equals("list")
                || activeTabSwitcher.equals("horizontal")) {
            return false;
        }
        return !DeviceFormFactor.isNonMultiDisplayContextOnTablet(context);
    }

    /**
     * Returns whether tab groups are enabled for Android.
     *
     * @param context The activity context.
     */
    public static boolean isTabGroupsAndroidEnabled(android.content.Context context) {
        String activeTabSwitcher =
                ContextUtils.getAppSharedPreferences().getString("active_tabswitcher", "default");
        if (activeTabSwitcher.equals("default")
                || activeTabSwitcher.equals("original")
                || activeTabSwitcher.equals("horizontal")) {
            return false;
        }
        return true;
    }
}
