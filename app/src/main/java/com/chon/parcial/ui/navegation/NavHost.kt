package com.chon.parcial.ui.navegation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.chon.parcial.repo.Repo
import com.chon.parcial.ui.screen.AssetListScreen
import com.chon.parcial.ui.screen.AssetDetailScreen
import com.chon.parcial.ui.vm.AssetListvm
import com.chon.parcial.ui.vm.AssetDetailvm

@Composable
fun AppNavHost(repo: Repo) {

    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = "list") {

        composable("list") {

            val vm: AssetListvm = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return AssetListvm(repo) as T
                    }
                }
            )

            AssetListScreen(
                state = vm.state,
                onRetry = { vm.load() },
                onSave = { vm.save() },
                onClick = { id ->
                    nav.navigate("detail/$id")
                }
            )
        }

        composable("detail/{id}") { backstack ->
            val id = backstack.arguments?.getString("id") ?: return@composable

            val vm: AssetDetailvm = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return AssetDetailvm(repo, id) as T
                    }
                }
            )

            AssetDetailScreen(
                state = vm.state,
                onBack = { nav.popBackStack() }
            )
        }
    }
}
