package teksturepako.pakku.cli.cmd

import com.github.ajalt.clikt.testing.test
import kotlinx.coroutines.test.runTest
import teksturepako.pakku.PakkuTest
import teksturepako.pakku.api.data.LockFile
import teksturepako.pakku.api.projects.Project
import teksturepako.pakku.api.projects.ProjectFile
import teksturepako.pakku.api.projects.ProjectType
import teksturepako.pakku.io.writeToFile
import kotlin.io.path.readLines
import kotlin.test.Test

class DiffTest : PakkuTest()
{
    @Test
    fun `a renamed mod with a new file appears only as updated`() = runTest {
        val old = testPath("old.json")
        val current = testPath("current.json")
        val report = testPath("diff.md")
        val before = LockFile(projects = mutableListOf(mod("shared", "Example", "abc"), mod("removed", "Removed")))
        val after = LockFile(projects = mutableListOf(mod("shared", "Renamed", "def"), mod("added", "Added")))
        writeToFile(before, old.toString(), overrideText = true)
        writeToFile(after, current.toString(), overrideText = true)

        val result = Diff().test(listOf(old.toString(), current.toString(), "--markdown-diff", report.toString()))

        assert(result.statusCode == 0)
        assert(report.readLines() == listOf("```diff", "+ Added", "- Removed", "! Renamed", "```"))
    }

    private fun mod(id: String, name: String, hash: String = id) = Project(
        type = ProjectType.MOD,
        id = mutableMapOf("modrinth" to id),
        name = mutableMapOf("modrinth" to name),
        slug = mutableMapOf("modrinth" to id),
        files = mutableSetOf(ProjectFile(type = "modrinth", hashes = mutableMapOf("sha1" to hash))),
    )
}
