package com.pasvex.quranapp.domain.usecase

import com.pasvex.quranapp.domain.repo.QuranRepository
import javax.inject.Inject

class BookmarkAyahUseCase @Inject constructor(
    private val repo: QuranRepository
) {
    suspend operator fun invoke(surah: Int, ayah: Int, bookmarked: Boolean) {
        repo.setBookmark(surah, ayah, bookmarked)
    }
}
