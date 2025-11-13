package com.chon.parcial.data

import android.content.Context
import com.chon.parcial.repo.Repo
import com.chon.parcial.repo.RepoImpl

object ServiceLocator {

    @Volatile
    private var repoInstance: Repo? = null

    fun provideRepo(context: Context): Repo {
        return repoInstance ?: synchronized(this) {
            repoInstance ?: buildRepo(context).also { repoInstance = it }
        }
    }

    private fun buildRepo(context: Context): Repo {
        val remote = CoinCapRemoteDataSource()
        val local = CriptoDataStore(context)
        return RepoImpl(remote, local)
    }
}
