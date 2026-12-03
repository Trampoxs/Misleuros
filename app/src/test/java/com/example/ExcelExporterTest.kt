package com.example

import com.example.data.exporter.ExcelExporter
import com.example.data.model.CatalogCoin
import com.example.data.model.CoinDenomination
import com.example.data.model.CoinItemUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TemporaryFolder
import java.util.zip.ZipFile
import javax.xml.parsers.DocumentBuilderFactory

class ExcelExporterTest {

    @get:Rule val temporaryFolder = TemporaryFolder()

    @Test
    fun repeatedExportsKeepIndependentFilesAndValidXmlNotes() {
        val exportDir = temporaryFolder.root
        val coin = CatalogCoin("ES_TEST", "ES", "España", 2025, CoinDenomination.EURO_2, "Moneda")
        val item = CoinItemUiState(coin, notes = "A&B <2€>\u0001")
        val first = ExcelExporter.writeCollectionToXlsx(exportDir, listOf(item), null)
        val second = ExcelExporter.writeCollectionToXlsx(exportDir, emptyList(), null)
        assertNotEquals(first, second)

        ZipFile(first).use { zip ->
            val sheet = zip.getEntry("xl/worksheets/sheet1.xml")
            val document = zip.getInputStream(sheet).use { input ->
                DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(input)
            }
            val cells = document.getElementsByTagName("c")
            val notes = (0 until cells.length).map { cells.item(it) }
                .first { it.attributes.getNamedItem("r").nodeValue == "K2" }
            assertEquals("A&B <2€>", notes.textContent)
        }
    }
}
