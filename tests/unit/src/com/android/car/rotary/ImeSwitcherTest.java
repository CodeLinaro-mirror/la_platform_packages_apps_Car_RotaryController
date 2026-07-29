/*
 * Copyright (C) 2026 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.car.rotary;

import static com.google.common.truth.Truth.assertThat;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import android.content.ComponentName;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.view.inputmethod.InputMethodSubtype;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Collections;

@RunWith(MockitoJUnitRunner.class)
public final class ImeSwitcherTest {

    @Mock
    private InputMethodManager mMockedInputMethodManager;

    @Test
    public void testGetRotaryInputMethod_noSystemIme_returnsNull() {
        InputMethodInfo methodInfo = mock(InputMethodInfo.class);
        when(methodInfo.isSystem()).thenReturn(false);
        when(methodInfo.getComponent()).thenReturn(
                ComponentName.unflattenFromString("com.attacker/.EvilIme"));

        InputMethodSubtype subtype = mock(InputMethodSubtype.class);
        when(subtype.getMode()).thenReturn("rotary");

        when(mMockedInputMethodManager.getInputMethodList()).thenReturn(
                Collections.singletonList(methodInfo));
        when(mMockedInputMethodManager.getEnabledInputMethodSubtypeList(eq(methodInfo), eq(true)))
                .thenReturn(Collections.singletonList(subtype));

        assertThat(ImeSwitcher.getRotaryInputMethod(mMockedInputMethodManager)).isNull();
    }

    @Test
    public void testGetRotaryInputMethod_systemIme_returnsIme() {
        InputMethodInfo methodInfo = mock(InputMethodInfo.class);
        when(methodInfo.isSystem()).thenReturn(true);
        when(methodInfo.getComponent()).thenReturn(
                ComponentName.unflattenFromString("com.android.car.rotaryime/.RotaryIme"));

        InputMethodSubtype subtype = mock(InputMethodSubtype.class);
        when(subtype.getMode()).thenReturn("rotary");

        when(mMockedInputMethodManager.getInputMethodList()).thenReturn(
                Collections.singletonList(methodInfo));
        when(mMockedInputMethodManager.getEnabledInputMethodSubtypeList(eq(methodInfo), eq(true)))
                .thenReturn(Collections.singletonList(subtype));

        assertThat(ImeSwitcher.getRotaryInputMethod(mMockedInputMethodManager))
                .isEqualTo("com.android.car.rotaryime/.RotaryIme");
    }
}
