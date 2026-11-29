package com.example.littlelearners

import com.example.littlelearners.data.Class1CurriculumData
import com.example.littlelearners.data.Class2CurriculumData
import com.example.littlelearners.data.Class3CurriculumData
import com.example.littlelearners.data.ClassProgressState
import com.example.littlelearners.data.CurriculumAndRewardsData
import com.example.littlelearners.data.PrimaryProceduralGenerators
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PrimaryCurriculumVerificationTest {

    @Test
    fun defaultChildrenEmptyAndAllSixClassLevelsConfigured() {
        assertTrue("defaultChildren must be empty on fresh install", CurriculumAndRewardsData.defaultChildren.isEmpty())
        val expected = listOf("Nursery", "LKG", "UKG", "Class 1", "Class 2", "Class 3")
        assertEquals(expected, CurriculumAndRewardsData.kindergartenLevels)
        expected.forEach { lvl ->
            assertTrue("Curriculum list missing for $lvl", !CurriculumAndRewardsData.curriculumByLevel[lvl].isNullOrEmpty())
        }
    }

    @Test
    fun classesOneTwoThreeHaveFiveDistinctSubjectsAndZeroQuestionOverlap() {
        val expectedSubjects = setOf("english", "hindi", "marathi", "math", "evs")
        assertEquals(expectedSubjects, Class1CurriculumData.subjects.map { it.id }.toSet())
        assertEquals(expectedSubjects, Class2CurriculumData.subjects.map { it.id }.toSet())
        assertEquals(expectedSubjects, Class3CurriculumData.subjects.map { it.id }.toSet())

        val c1Ids = Class1CurriculumData.subjects.flatMap { it.chapters }.flatMap { it.questions }.map { it.id }.toSet()
        val c2Ids = Class2CurriculumData.subjects.flatMap { it.chapters }.flatMap { it.questions }.map { it.id }.toSet()
        val c3Ids = Class3CurriculumData.subjects.flatMap { it.chapters }.flatMap { it.questions }.map { it.id }.toSet()

        assertTrue(c1Ids.isNotEmpty() && c2Ids.isNotEmpty() && c3Ids.isNotEmpty())
        assertTrue((c1Ids intersect c2Ids).isEmpty())
        assertTrue((c2Ids intersect c3Ids).isEmpty())
        assertTrue((c1Ids intersect c3Ids).isEmpty())

        listOf(Class1CurriculumData.subjects, Class2CurriculumData.subjects, Class3CurriculumData.subjects).flatten()
            .flatMap { it.chapters }
            .flatMap { it.questions }
            .forEach { q ->
                assertTrue("Invalid option index in ${q.id}", q.correctIndex in q.options.indices)
                assertTrue("Question ${q.id} must include hint and explanation", q.hint.isNotBlank() && q.explanation.isNotBlank())
            }
    }

    @Test
    fun hindiAndMarathiSubjectsHaveMatchingLanguageCodesAndNoBoardCertificationClaim() {
        listOf(Class1CurriculumData.subjects, Class2CurriculumData.subjects, Class3CurriculumData.subjects).forEach { subjects ->
            val hindi = subjects.first { it.id == "hindi" }
            val marathi = subjects.first { it.id == "marathi" }
            hindi.chapters.flatMap { it.questions }.forEach { assertEquals("hi", it.langCode) }
            marathi.chapters.flatMap { it.questions }.forEach { assertEquals("mr", it.langCode) }

            subjects.flatMap { it.chapters }.forEach { ch ->
                assertTrue(!ch.buddyIntro.contains("CBSE certified", ignoreCase = true))
                assertTrue(!ch.buddyIntro.contains("NCERT certified", ignoreCase = true))
            }
        }
    }

    @Test
    fun levelOneUnlockedByDefaultAndMasteryCalculationIsExact() {
        val defaultC1 = ClassProgressState(classLevel = 1)
        val defaultC2 = ClassProgressState(classLevel = 2)
        val defaultC3 = ClassProgressState(classLevel = 3)
        assertEquals(1, defaultC1.unlockedLevel)
        assertEquals(1, defaultC2.unlockedLevel)
        assertEquals(1, defaultC3.unlockedLevel)
        assertEquals(0, defaultC1.overallMastery())

        val partial = defaultC2.copy(
            subjectProgress = mapOf("english" to 80, "hindi" to 60, "marathi" to 40, "math" to 100, "evs" to 20)
        )
        assertEquals(60, partial.overallMastery())
    }

    @Test
    fun proceduralMathAndWordGeneratorsProduceValidAnswersAcrossClassesAndDifficulties() {
        val mathIds = listOf("add_sub", "tables", "division", "fraction", "money", "geometry", "olympiad")
        for (cls in 1..3) {
            assertTrue(PrimaryProceduralGenerators.gamesForClass(cls).size >= 8)
            for (diff in 1..3) {
                mathIds.forEach { id ->
                    val ch = PrimaryProceduralGenerators.generateMathChallenge(id, cls, diff, seed = 42 + cls * diff)
                    assertEquals(4, ch.options.size)
                    assertTrue(ch.correctIndex in 0..3)
                    assertNotNull(ch.explanation)
                }
            }
            val wb = PrimaryProceduralGenerators.generateWordBuilder(cls, 0)
            assertEquals(wb.targetWord.length, wb.letterTiles.size)
        }
    }

    @Test
    fun expandedAchievementBadgesCatalogIsUniqueAndComplete() {
        val badges = CurriculumAndRewardsData.badges
        assertTrue("Expected at least 18 badges", badges.size >= 18)
        assertEquals(badges.size, badges.map { it.id }.toSet().size)
        val ids = badges.map { it.id }.toSet()
        assertTrue(
            listOf(
                "first_star", "abc_explorer", "number_wizard",
                "hindi_barakhadi_star", "marathi_barakhadi_star",
                "class1_scholar", "class2_scholar", "class3_scholar",
                "quiz_whiz", "art_creator", "voice_champion", "galaxy_legend"
            ).all { it in ids }
        )
        badges.forEach { b ->
            assertTrue(b.title.isNotBlank() && b.description.isNotBlank() && b.routeKey.isNotBlank())
        }
    }
}
