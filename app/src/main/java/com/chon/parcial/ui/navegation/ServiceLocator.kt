package com.chon.parcial.ui.navegation

import android.content.Context
import com.chon.parcial.data.CoinCapRemoteDataSource
import com.chon.parcial.data.CriptoDataStore
import com.chon.parcial.repo.Repo
import com.chon.parcial.repo.RepoImpl

object ServiceLocator {

    fun provideRepo(context: Context): Repo {
        return RepoImpl(
            remote = CoinCapRemoteDataSource(),
            local = CriptoDataStore(context)
        )
    }
}
