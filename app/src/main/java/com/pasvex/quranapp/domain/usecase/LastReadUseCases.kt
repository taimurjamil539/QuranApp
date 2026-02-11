package com.pasvex.quranapp.domain.usecase

import com.pasvex.quranapp.domain.repo.QuranRepository
import javax.inject.Inject

class SetLastReadUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    suspend operator fun invoke(surah: Int, ayah: Int) = repo.setLastRead(surah, ayah)
}

class GetLastReadUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    operator fun invoke() = repo.getLastRead()
}
