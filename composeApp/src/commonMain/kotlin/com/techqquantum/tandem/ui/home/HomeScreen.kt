package com.techqquantum.tandem.ui.home

import androidx.compose.foundation.background
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Sync
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.techqquantum.tandem.ui.CuratorBase
import com.techqquantum.tandem.ui.CuratorOnSurface
import com.techqquantum.tandem.ui.CuratorPrimary
import com.techqquantum.tandem.ui.CuratorSurfaceContainerLow
import com.techqquantum.tandem.ui.CuratorSurfaceContainerLowest
import com.techqquantum.tandem.ui.sync.SyncScreen
import com.techqquantum.tandem.ui.sync.SyncViewModel
import com.techqquantum.tandem.ui.task.navigation.TaskNavGraph
import com.techqquantum.tandem.calendar.CalendarScreen
import com.techqquantum.tandem.calendar.CalendarViewModel
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel

enum class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector? = null
) {
    TASKS("home_tasks", "TASKS"),
    CALENDAR("home_calendar", "CALENDAR", Icons.Default.CalendarToday),

    SYNC("home_sync", "SYNC", Icons.Default.Sync)
}

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    val homeNavController = rememberNavController()

    Scaffold(
        modifier = modifier.background(CuratorBase),
        containerColor = CuratorBase,
        bottomBar = {
            BottomNavigationBar(
                navController = homeNavController
            )
        }
    ) { innerPadding ->
        NavHost(
            navController = homeNavController,
            startDestination = BottomNavItem.TASKS.route,
            modifier = Modifier
                .background(CuratorBase)
                .padding(innerPadding)
        ) {
            composable(BottomNavItem.TASKS.route) {
                TaskNavGraph()
            }

            composable(BottomNavItem.CALENDAR.route) {
                val viewModel: CalendarViewModel = koinViewModel()
                val uiState by viewModel.state.collectAsStateWithLifecycle()

                CalendarScreen(
                    state = uiState,
                    onEvent = viewModel::onEvent
                )
            }

            composable(BottomNavItem.SYNC.route) {
                val viewModel: SyncViewModel = koinViewModel()
                val state by viewModel.uiState.collectAsStateWithLifecycle()

                SyncScreen(
                    state = state,
                    onEvent = viewModel::onEvent
                )
            }
        }
    }
}

@Composable
private fun BottomNavigationBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val navBackStackEntry = navController.currentBackStackEntryAsState().value
    val currentRoute = navBackStackEntry?.destination?.route

    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp)),
            containerColor = CuratorSurfaceContainerLowest.copy(alpha = 0.88f),
            contentColor = CuratorOnSurface,
            tonalElevation = 0.dp
        ) {

            BottomNavItem.entries.forEach { item ->
                NavigationBarItem(
                    icon = {
                        Icon(
                            imageVector = item.icon ?: Icons.Default.Checklist,
                            contentDescription = item.label
                        )
                    },
                    label = { Text(item.label) },
                    selected = currentRoute == item.route,
                    onClick = {
                        if (currentRoute != item.route) {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = CuratorPrimary,
                        selectedTextColor = CuratorPrimary,
                        unselectedIconColor = CuratorOnSurface.copy(alpha = 0.45f),
                        unselectedTextColor = CuratorOnSurface.copy(alpha = 0.45f),
                        indicatorColor = CuratorSurfaceContainerLow
                    )
                )
            }
        }
    }
}

