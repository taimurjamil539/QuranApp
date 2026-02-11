package com.pasvex.quranapp.domain.usecase

import com.pasvex.quranapp.domain.repo.QuranRepository
import javax.inject.Inject

class SearchAyahsUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    operator fun invoke(query: String) = repo.search(query)
}
