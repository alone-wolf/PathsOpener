package top.writerpass.ospaths.opener.framework

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import top.writerpass.cmpframework.page.IMainPages
import top.writerpass.cmpframework.page.MainPage
import top.writerpass.cmplibrary.compose.FullSizeRow
import top.writerpass.cmplibrary.compose.FullSizeVerticalScrollColumn
import top.writerpass.cmplibrary.compose.FullWidthRow
import top.writerpass.cmplibrary.compose.Text
import top.writerpass.cmplibrary.compose.TextButton
import top.writerpass.kmplibrary.file.PathOpener
import top.writerpass.ospaths.new1.OSPaths

@Stable
@Composable
fun PathItem(path: String) {
    Card {
        FullWidthRow(
            modifier = Modifier.padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            path.Text()
            Spacer(modifier = Modifier.weight(1f))
            "Open".TextButton {
                PathOpener.open(path)
            }
        }
    }
}

object MainPages : IMainPages {
    val homePage = MainPage(
        route = "home",
        label = "Home",
        icon = Icons.Outlined.Home,
        selectedIcon = Icons.Filled.Home,
        content = {
            FullSizeVerticalScrollColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                OSPaths.userDirs.also { it ->
                    listOf(
                        it.homeDir,
                        it.desktopDir,
                        it.documentDir,
                        it.downloadDir,
                        it.musicDir,
                        it.pictureDir,
                        it.videoDir,
                    ).forEach { PathItem(it) }
                }
            }
        }
    )
    val settingsPage = MainPage(
        route = "settings",
        label = "Settings",
        icon = Icons.Outlined.Settings,
        selectedIcon = Icons.Filled.Settings,
        content = { FullSizeRow { "Settings".Text() } }
    )
    override val pages: List<MainPage> = listOf(homePage)
}