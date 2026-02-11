package com.pasvex.quranapp.domain.usecase

import com.pasvex.quranapp.domain.repo.QuranRepository
import javax.inject.Inject

class ImportIfNeededUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    suspend operator fun invoke() = repo.importIfNeeded()
}
