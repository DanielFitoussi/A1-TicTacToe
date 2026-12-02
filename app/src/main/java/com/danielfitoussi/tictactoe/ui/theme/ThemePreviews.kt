package com.danielfitoussi.tictactoe.ui.theme

import android.content.res.Configuration.UI_MODE_NIGHT_NO
import android.content.res.Configuration.UI_MODE_NIGHT_YES
import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

// One annotation that gives a composable seven previews.
@Preview(name = "Light", showBackground = true, uiMode = UI_MODE_NIGHT_NO)
@Preview(name = "Dark", showBackground = true, uiMode = UI_MODE_NIGHT_YES)
@Preview(name = "Hebrew", showBackground = true, locale = "he")
@Preview(name = "Font scale 200%", showBackground = true, fontScale = 2f)
@Preview(name = "Small phone 320dp", showBackground = true, widthDp = 320)
@Preview(name = "Landscape phone", showBackground = true, widthDp = 731, heightDp = 411)
@Preview(name = "Tablet", showBackground = true, device = Devices.TABLET)
annotation class ThemePreviews
