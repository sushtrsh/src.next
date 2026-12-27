// Copyright 2021 The Chromium Authors
// Use of this source code is governed by a BSD-style license that can be
// found in the LICENSE file.

package org.chromium.chrome.browser.toolbar.top;

import android.content.Context;
import android.util.AttributeSet;

import androidx.appcompat.widget.AppCompatImageButton;

import org.chromium.build.annotations.NullMarked;
import org.chromium.build.annotations.Nullable;

/** Toolbar button that triggers Kiwi's pull-down (overscroll) gesture. */
@NullMarked
public class HandButton extends AppCompatImageButton {
    public HandButton(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }
}
