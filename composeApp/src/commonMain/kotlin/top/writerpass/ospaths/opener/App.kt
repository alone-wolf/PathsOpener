package top.writerpass.ospaths.opener

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import org.jetbrains.compose.ui.tooling.preview.Preview
import top.writerpass.cmpframework.Framework
import top.writerpass.cmpframework.LocalNavControllerWrapper
import top.writerpass.cmpframework.navigation.wrapper
import top.writerpass.ospaths.opener.framework.MainPages
import top.writerpass.ospaths.opener.framework.Pages
import top.writerpass.ospaths.opener.theme.AppTheme

@Preview
@Composable
internal fun App() = AppTheme {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val navController = rememberNavController()
            val navControllerWrapper = remember { navController.wrapper }

            CompositionLocalProvider(
                LocalNavControllerWrapper provides navControllerWrapper
            ) {
                Framework(
                    appName = "Paths Opener",
                    startPage = MainPages.homePage,
                    pages = Pages,
                    mainPages = MainPages
                )
            }
        }
    }
}
