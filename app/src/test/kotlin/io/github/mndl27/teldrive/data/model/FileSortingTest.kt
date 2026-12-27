package io.github.mndl27.teldrive.data.model

import org.junit.Assert.assertEquals
import org.junit.Test

class FileSortingTest {

    @Test
    fun nameSortIsCaseInsensitiveNaturalWithFoldersPinnedFirst() {
        val entries =
            listOf(
                DriveEntry(id = "f-medal", name = "Medal", kind = DriveEntryKind.Folder),
                DriveEntry(id = "file-10", name = "file10.txt", kind = DriveEntryKind.File),
                DriveEntry(
                    id = "f-agent",
                    name = "agent-brain-backup",
                    kind = DriveEntryKind.Folder,
                ),
                DriveEntry(id = "f-games", name = "Games", kind = DriveEntryKind.Folder),
                DriveEntry(id = "file-2", name = "file2.txt", kind = DriveEntryKind.File),
                DriveEntry(id = "f-anime", name = "anime", kind = DriveEntryKind.Folder),
                DriveEntry(id = "file-a01", name = "Alpha01.png", kind = DriveEntryKind.File),
                DriveEntry(id = "file-a1", name = "alpha1.png", kind = DriveEntryKind.File),
            )

        assertEquals(
            listOf(
                "agent-brain-backup",
                "anime",
                "Games",
                "Medal",
                "alpha1.png",
                "Alpha01.png",
                "file2.txt",
                "file10.txt",
            ),
            sortDriveEntries(entries, SortField.Name, ascending = true).map(DriveEntry::name),
        )

        assertEquals(
            listOf(
                "Medal",
                "Games",
                "anime",
                "agent-brain-backup",
                "file10.txt",
                "file2.txt",
                "Alpha01.png",
                "alpha1.png",
            ),
            sortDriveEntries(entries, SortField.Name, ascending = false).map(DriveEntry::name),
        )
    }

    @Test
    fun sizeAndDateSortPinFoldersFirstAndKeepNullsLast() {
        val entries =
            listOf(
                DriveEntry(
                    id = "file-unknown",
                    name = "unknown.bin",
                    kind = DriveEntryKind.File,
                    sizeBytes = null,
                    modifiedAtEpochMs = null,
                ),
                DriveEntry(
                    id = "file-big",
                    name = "big.bin",
                    kind = DriveEntryKind.File,
                    sizeBytes = 500L,
                    modifiedAtEpochMs = 3_000L,
                ),
                DriveEntry(
                    id = "folder-z",
                    name = "Zeta",
                    kind = DriveEntryKind.Folder,
                    sizeBytes = null,
                    modifiedAtEpochMs = 1_000L,
                ),
                DriveEntry(
                    id = "folder-a",
                    name = "alpha",
                    kind = DriveEntryKind.Folder,
                    sizeBytes = null,
                    modifiedAtEpochMs = 2_000L,
                ),
                DriveEntry(
                    id = "file-small",
                    name = "small.bin",
                    kind = DriveEntryKind.File,
                    sizeBytes = 10L,
                    modifiedAtEpochMs = 1_500L,
                ),
            )

        assertEquals(
            listOf("alpha", "Zeta", "small.bin", "big.bin", "unknown.bin"),
            sortDriveEntries(entries, SortField.Size, ascending = true).map(DriveEntry::name),
        )
        assertEquals(
            listOf("alpha", "Zeta", "big.bin", "small.bin", "unknown.bin"),
            sortDriveEntries(entries, SortField.Size, ascending = false).map(DriveEntry::name),
        )
        assertEquals(
            listOf("Zeta", "alpha", "small.bin", "big.bin", "unknown.bin"),
            sortDriveEntries(entries, SortField.UpdatedAt, ascending = true).map(DriveEntry::name),
        )
        assertEquals(
            listOf("alpha", "Zeta", "big.bin", "small.bin", "unknown.bin"),
            sortDriveEntries(entries, SortField.UpdatedAt, ascending = false).map(DriveEntry::name),
        )
    }

    @Test
    fun hugeDigitRunsCompareWithoutOverflow() {
        val entries =
            listOf(
                DriveEntry(
                    id = "1",
                    name = "item99999999999999999999999999.txt",
                    kind = DriveEntryKind.File,
                ),
                DriveEntry(
                    id = "2",
                    name = "item100000000000000000000000000.txt",
                    kind = DriveEntryKind.File,
                ),
                DriveEntry(
                    id = "3",
                    name = "item99999999999999999999999998.txt",
                    kind = DriveEntryKind.File,
                ),
            )

        assertEquals(
            listOf("3", "1", "2"),
            sortDriveEntries(entries, SortField.Name, ascending = true).map(DriveEntry::id),
        )
    }
}
