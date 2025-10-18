package com.ESAN.camila.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// Scaffold sencillo que envuelve el contenido. Si más adelante se desea un Drawer real,
// aquí se puede extender con ModalNavigationDrawer o NavigationRail, etc.
@Composable
fun DrawerScaffold(content: @Composable () -> Unit) {
    Scaffold { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            content()
        }
    }
}
