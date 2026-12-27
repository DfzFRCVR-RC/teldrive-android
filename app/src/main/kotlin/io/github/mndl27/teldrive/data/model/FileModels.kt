package io.github.mndl27.teldrive.data.model

/** Whether a drive entry is a folder that can be opened or a file that can be downloaded. */
enum class DriveEntryKind {
    File,
    Folder,
}

/** Sort key applied to a folder listing. */
enum class SortField {
    Name,
    UpdatedAt,
    Size,
}

/**
 * Whether a search or category filter covers direct children of the open folder or the whole drive.
 */
enum class SearchScope {
    ThisFolder,
    WholeDrive,
}

/**
 * Category filter for a folder listing.
 *
 * [wire] is the server-side token and the only representation allowed to cross the wire
 * (`ARCH-03`).
 */
enum class DriveCategory(val wire: String) {
    Archive("archive"),
    Audio("audio"),
    Document("document"),
    Image("image"),
    Video("video"),
    Other("other"),
}

/**
 * Immutable domain model for one file or folder on the user's drive.
 *
 * Mapped from generated DTOs (Modern) or manual DTOs (Legacy) inside `data/repository/` only; this
 * type must never reference `data.remote.generated` (`ARCH-03`).
 */
data class DriveEntry(
    val id: String,
    val name: String,
    val kind: DriveEntryKind,
    val sizeBytes: Long? = null,
    val mimeType: String? = null,
    val modifiedAtEpochMs: Long? = null,
    val parentId: String? = null,
    val encrypted: Boolean = false,
)

/**
 * One page of a folder listing.
 *
 * [nextPageToken] is opaque to callers: a Modern cursor string or a Legacy page number in string
 * form. `null` means the folder is exhausted.
 */
data class FilePage(
    val entries: List<DriveEntry>,
    val nextPageToken: String? = null,
)

/**
 * Search, sort and filter state for one folder listing.
 *
 * Immutable and free of generated references (`ARCH-03`); every repository translates it into its
 * own family's wire params. [isDefault] marks the plain browse request, whose wire shape must stay
 * identical to the pre-search request (`D-04`).
 */
data class FolderQuery(
    val search: String = "",
    val sortField: SortField = SortField.Name,
    val ascending: Boolean = true,
    val categories: Set<DriveCategory> = emptySet(),
    /**
     * Applies when [search] is non-blank or [categories] is non-empty; sort-only keeps the folder.
     */
    val scope: SearchScope = SearchScope.WholeDrive,
) {
    /** True when this query requests the plain, unmodified folder listing. */
    val isDefault: Boolean
        get() = search.isBlank() && categories.isEmpty() && sortField == SortField.Name && ascending
}

/**
 * Sorts drive entries with folders pinned ahead of files.
 *
 * Name sorting uses a case-insensitive natural comparator so `agent-brain-backup` and `anime` sort
 * before `Games` and `Medal`, and numeric runs compare by value (`file2` before `file10`). Date and
 * size sorting keep missing values last in both directions and break ties naturally by name.
 */
fun sortDriveEntries(
    entries: List<DriveEntry>,
    sortField: SortField,
    ascending: Boolean,
): List<DriveEntry> {
    val primary =
        when (sortField) {
            SortField.Name ->
                Comparator<DriveEntry> { a, b ->
                    val cmp = naturalNameCompare(a.name, b.name)
                    if (ascending) cmp else -cmp
                }
            SortField.UpdatedAt -> nullableLongComparator(ascending) { it.modifiedAtEpochMs }
            SortField.Size -> nullableLongComparator(ascending) { it.sizeBytes }
        }
    return entries.sortedWith(
        compareByDescending<DriveEntry> { it.kind == DriveEntryKind.Folder }
            .then(primary)
            .thenComparator { a, b -> naturalNameCompare(a.name, b.name) }
            .thenBy { it.id },
    )
}

private fun nullableLongComparator(
    ascending: Boolean,
    selector: (DriveEntry) -> Long?,
): Comparator<DriveEntry> = Comparator { a, b ->
    val av = selector(a)
    val bv = selector(b)
    when {
        av == null && bv == null -> 0
        av == null -> 1
        bv == null -> -1
        ascending -> av.compareTo(bv)
        else -> bv.compareTo(av)
    }
}

internal fun naturalNameCompare(a: String, b: String): Int {
    var i = 0
    var j = 0
    while (i < a.length && j < b.length) {
        val ca = a[i]
        val cb = b[j]
        if (ca.isAsciiDigit() && cb.isAsciiDigit()) {
            val endA = skipAsciiDigits(a, i)
            val endB = skipAsciiDigits(b, j)
            val cmp = compareDigitRuns(a, i, endA, b, j, endB)
            if (cmp != 0) return cmp
            i = endA
            j = endB
        } else {
            val cmp = ca.lowercaseChar().compareTo(cb.lowercaseChar())
            if (cmp != 0) return cmp
            i++
            j++
        }
    }
    val lengthCmp = a.length.compareTo(b.length)
    if (lengthCmp != 0) return lengthCmp
    return a.compareTo(b)
}

private fun Char.isAsciiDigit(): Boolean = this in '0'..'9'

private fun skipAsciiDigits(value: String, start: Int): Int {
    var index = start
    while (index < value.length && value[index].isAsciiDigit()) index++
    return index
}

private fun compareDigitRuns(
    a: String,
    startA: Int,
    endA: Int,
    b: String,
    startB: Int,
    endB: Int,
): Int {
    var nzA = startA
    while (nzA < endA && a[nzA] == '0') nzA++
    var nzB = startB
    while (nzB < endB && b[nzB] == '0') nzB++
    val lenA = endA - nzA
    val lenB = endB - nzB
    if (lenA != lenB) return lenA.compareTo(lenB)
    for (offset in 0 until lenA) {
        val cmp = a[nzA + offset].compareTo(b[nzB + offset])
        if (cmp != 0) return cmp
    }
    // Same numeric value: prefer shorter raw run (`1` before `01`) for deterministic ordering.
    return (endA - startA).compareTo(endB - startB)
}
