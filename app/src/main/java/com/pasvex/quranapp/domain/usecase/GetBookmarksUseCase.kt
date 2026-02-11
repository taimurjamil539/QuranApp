package com.pasvex.quranapp.domain.usecase

import com.pasvex.quranapp.domain.repo.QuranRepository
import javax.inject.Inject

class GetBookmarksUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    operator fun invoke() = repo.getBookmarks()
}
