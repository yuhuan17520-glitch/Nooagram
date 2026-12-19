package org.telegram.ui.Components;

import static org.junit.Assert.assertEquals;

import android.app.Application;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.telegram.messenger.DialogObject;

import java.util.Arrays;
import java.util.Collections;

@RunWith(RobolectricTestRunner.class)
@Config(application = Application.class)
public class FolderMembershipTest {
    @Test
    public void samePeerIsCountedOnceInEitherOrder() {
        long secret = DialogObject.makeEncryptedDialogId(7);
        for (var selection : Arrays.asList(Arrays.asList(secret, 42L, -9L), Arrays.asList(42L, secret, -9L))) {
            assertEquals(Arrays.asList(42L, -9L),
                    FiltersListBottomSheet.collectDialogIds(selection, null, false, id -> id == 7 ? 42L : 0L));
        }
    }

    @Test
    public void countCheckSkipsUnknownAndExistingPeersAndStopsAtFirstChange() {
        assertEquals(Collections.singletonList(-10L), FiltersListBottomSheet.collectDialogIds(
                Arrays.asList(DialogObject.makeEncryptedDialogId(9), 42L, -10L, -11L),
                Collections.singletonList(42L), true, id -> 0L));
    }
}
