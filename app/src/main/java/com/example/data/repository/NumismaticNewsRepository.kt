package com.example.data.repository

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import com.example.data.model.NumismaticNewsItem
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class NumismaticNewsRepository {

    private val initialNewsList = mutableListOf(
        NumismaticNewsItem(
            id = "news_es_2026_poblet",
            title = "España 2026: 2€ Conmemorativa 'Monasterio de Poblet'",
            summary = "Emisión española de 2026 dedicada al Monasterio de Poblet, Patrimonio Mundial de la UNESCO.",
            fullContent = "El diseño muestra una vista del Monasterio de Poblet. El Banco Central Europeo indica un volumen de emisión de 1.500.000 monedas y fecha de emisión del primer trimestre de 2026.",
            countryCode = "ES",
            countryName = "España",
            year = 2026,
            releaseDate = "Primer trimestre de 2026",
            mintageVolume = "1.500.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/Spain_01_resize540p.jpg",
            hasConfirmedImage = true,
            isHighlighted = true
        ),
        NumismaticNewsItem(
            id = "news_es_2026_articulo49",
            title = "España 2026: 2€ Conmemorativa 'Artículo 49 de la Constitución Española'",
            summary = "Segunda moneda española de 2€ confirmada para 2026 dedicada a la inclusión social y los derechos de las personas con discapacidad.",
            fullContent = "El Ministerio de Economía, Comercio y Empresa de España ha aprobado la acuñación de una segunda moneda de 2 euros conmemorativa en 2026. Esta pieza histórica celebra la reforma del Artículo 49 de la Constitución Española, promoviendo los derechos, la dignidad y la inclusión plena de las personas con discapacidad.",
            countryCode = "ES",
            countryName = "España",
            year = 2026,
            releaseDate = "Primer trimestre de 2026",
            mintageVolume = "1.500.000 piezas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/Spain_02_resize540p.jpg",
            hasConfirmedImage = true,
            isHighlighted = true
        ),
        NumismaticNewsItem(
            id = "news_fr_2025_notredame",
            title = "Francia 2025: 2€ Conmemorativa 'Reapertura de Notre-Dame de París'",
            summary = "Moneda especial para conmemorar la histórica reconstrucción y reapertura de la catedral gótica parisina.",
            fullContent = "La Monnaie de Paris lanzará una emisión histórica de 2 euros dedicada a la restauración y reapertura de la Catedral de Notre-Dame de París tras el incendio de 2019.\n\nEn la cara nacional se aprecia la majestuosa fachada oeste de la catedral flanqueada por la célebre roseta gótica y el año de emisión 2025.",
            countryCode = "FR",
            countryName = "Francia",
            year = 2025,
            releaseDate = "Septiembre de 2025",
            mintageVolume = "20.000.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2025/France.jpg",
            hasConfirmedImage = true,
            isHighlighted = true
        ),
        NumismaticNewsItem(
            id = "news_de_2026_bremen",
            title = "Alemania 2026: Bundesländer II - Bremen",
            summary = "Cuarta entrega de la segunda serie de estados federados alemanes, dedicada a la ciudad libre hanseática de Bremen.",
            fullContent = "Alemania continúa su emblemática serie 'Bundesländer II' con la moneda dedicada a Bremen. El diseño ganador muestra el Klimahaus Bremerhaven, representado desde un ángulo bajo junto al puerto.\n\nComo es habitual, la moneda será acuñada por las cinco cecas alemanas (A, D, F, G, J).",
            countryCode = "DE",
            countryName = "Alemania",
            year = 2026,
            releaseDate = "Enero 2026",
            mintageVolume = "30.000.000 piezas",
            statusTag = "Emitida",
            category = "Serie Bundesländer II",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/Germany_01_resize540p.jpg",
            hasConfirmedImage = true
        ),
        NumismaticNewsItem(
            id = "news_es_2025_paisajeluz",
            title = "España 2025: Salamanca, Patrimonio Mundial de la UNESCO",
            summary = "Moneda dedicada al reconocimiento de Salamanca como Patrimonio Mundial.",
            fullContent = "La FNMT emitió en el primer trimestre de 2025 esta moneda dedicada al reconocimiento de Salamanca como Patrimonio Mundial de la UNESCO. El diseño muestra una vista del Convento de San Esteban. El BCE indica un volumen de emisión de 2.000.000 monedas.",
            countryCode = "ES",
            countryName = "España",
            year = 2025,
            releaseDate = "Primer trimestre 2025",
            mintageVolume = "2.000.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2025/IMG_0159_540x540.jpg",
            hasConfirmedImage = true
        ),
        NumismaticNewsItem(
            id = "news_it_2025_jubileo",
            title = "Italia 2025: Jubileo 2025 - Peregrinos de la Esperanza",
            summary = "Edición conmemorativa del Jubileo Santo 2025 emitida por el Instituto Poligráfico e Zecca dello Stato.",
            fullContent = "Italia dedicará una de sus monedas de 2 euros conmemorativas de 2025 al Jubileo Ordinario del año 2025 ('Peregrinos de la Esperanza'). El diseño representa la Puerta Santa de la Basílica de San Pedro junto con la paloma de la paz.",
            countryCode = "IT",
            countryName = "Italia",
            year = 2025,
            releaseDate = "Enero de 2025",
            mintageVolume = "3.000.000 piezas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2025/Italy.jpg",
            hasConfirmedImage = true
        ),
        NumismaticNewsItem(
            id = "news_pt_2025_sostenible",
            title = "Portugal 2025: Desarrollo sostenible",
            summary = "Moneda portuguesa dedicada a los objetivos de desarrollo sostenible de la Agenda 2030.",
            fullContent = "El diseño muestra el planeta Tierra rodeado por la leyenda 'Desenvolvimento Sustentável' y referencias a los 17 objetivos de desarrollo sostenible. Se emitió en el primer trimestre de 2025 con una tirada de 500.000 monedas.",
            countryCode = "PT",
            countryName = "Portugal",
            year = 2025,
            releaseDate = "Primer trimestre de 2025",
            mintageVolume = "500.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2025/Portugal.jpg",
            hasConfirmedImage = true
        ),
        NumismaticNewsItem(
            id = "news_pt_2026_rotary",
            title = "Portugal 2026: 100 años de Rotary en Portugal",
            summary = "La emisión portuguesa de 2026 conmemora el centenario de Rotary en el país.",
            fullContent = "El diseño muestra siete figuras humanas alrededor de una esfera que representa la Tierra, junto con símbolos de Rotary. El BCE indica una tirada de 500.000 monedas y fecha de emisión en marzo o abril de 2026.",
            countryCode = "PT",
            countryName = "Portugal",
            year = 2026,
            releaseDate = "Marzo-abril de 2026",
            mintageVolume = "500.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/Portugal_resize540p.jpg",
            hasConfirmedImage = true
        )
    )

    private val availableLateBreakingNews = listOf(
        NumismaticNewsItem(
            id = "news_fr_2026_petit_prince",
            title = "Francia 2026: 80º aniversario de El Principito",
            summary = "Emisión francesa de 2026 dedicada a la obra de Antoine de Saint-Exupéry.",
            fullContent = "El diseño de la moneda representa al Principito y el número 80. La emisión está prevista para enero de 2026.",
            countryCode = "FR",
            countryName = "Francia",
            year = 2026,
            releaseDate = "Enero de 2026",
            mintageVolume = "315.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/France_01_resize540p.jpg",
            hasConfirmedImage = true,
            isHighlighted = true
        ),
        NumismaticNewsItem(
            id = "news_it_2026_pinocchio",
            title = "Italia 2026: 200º aniversario del nacimiento de Carlo Collodi",
            summary = "La moneda italiana de 2026 celebra al creador de Pinocho.",
            fullContent = "El diseño representa a Pinocho y al grillo de la obra de Carlo Collodi. La emisión está prevista para enero de 2026.",
            countryCode = "IT",
            countryName = "Italia",
            year = 2026,
            releaseDate = "Enero de 2026",
            mintageVolume = "3.000.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/Italy_02_resize540p.jpg",
            hasConfirmedImage = true
        ),
        NumismaticNewsItem(
            id = "news_fr_2026_marine",
            title = "Francia 2026: 400 años de la Marina Nacional",
            summary = "Moneda conmemorativa por los cuatro siglos de historia de la Marina Nacional francesa.",
            fullContent = "La moneda muestra a un marinero frente al mar, acompañado de barcos, un submarino, el portaaviones Charles de Gaulle y aeronaves. El BCE indica una emisión de 20.000.000 monedas en junio de 2026.",
            countryCode = "FR",
            countryName = "Francia",
            year = 2026,
            releaseDate = "Junio de 2026",
            mintageVolume = "20.000.000 monedas",
            statusTag = "Emitida",
            category = "2€ Conmemorativa",
            imageUrl = "https://www.ecb.europa.eu/euro/coins/comm/html/comm_2026/France_02_resize540p.jpg",
            hasConfirmedImage = true
        )
    )

    private val dateFormat = SimpleDateFormat("dd 'de' MMMM 'de' yyyy", Locale("es", "ES"))
    private fun getTodayDateString(): String = "Hoy, ${dateFormat.format(Date())}"

    private val _newsFlow = MutableStateFlow<List<NumismaticNewsItem>>(initialNewsList)
    private val _lastSyncFlow = MutableStateFlow(getTodayDateString())
    private val _isRefreshingFlow = MutableStateFlow(false)

    fun getNews(): Flow<List<NumismaticNewsItem>> = _newsFlow.asStateFlow()
    fun getLastSyncDate(): Flow<String> = _lastSyncFlow.asStateFlow()
    fun getIsRefreshing(): Flow<Boolean> = _isRefreshingFlow.asStateFlow()

    private suspend fun isNetworkAvailable(context: Context): Boolean = withContext(Dispatchers.IO) {
        try {
            val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
            if (connectivityManager != null) {
                val activeNetwork = connectivityManager.activeNetwork ?: return@withContext false
                val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork) ?: return@withContext false
                if (!capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)) {
                    return@withContext false
                }
            }
            val url = java.net.URL("https://www.ecb.europa.eu")
            val conn = url.openConnection() as java.net.HttpURLConnection
            conn.connectTimeout = 3000
            conn.readTimeout = 3000
            val code = conn.responseCode
            conn.disconnect()
            code in 200..399
        } catch (e: Exception) {
            false
        }
    }

    suspend fun checkAndRefreshDailyNews(context: Context? = null): Int {
        if (!_isRefreshingFlow.compareAndSet(false, true)) return 0
        try {
            delay(800)

            if (context != null && !isNetworkAvailable(context)) {
                return -1
            }

            var newArticlesCount = 0
            val currentIds = _newsFlow.value.map { it.id }.toSet()

            for (item in availableLateBreakingNews) {
                if (!currentIds.contains(item.id)) {
                    initialNewsList.add(0, item)
                    newArticlesCount++
                }
            }

            _newsFlow.value = initialNewsList.toList()
            _lastSyncFlow.value = getTodayDateString()

            // Fetch / update Numista API obverse images for news coins
            val newsCoins = initialNewsList.map { news ->
                com.example.data.model.CatalogCoin(
                    id = news.id,
                    countryCode = news.countryCode,
                    countryName = news.countryName,
                    year = news.year,
                    denomination = com.example.data.model.CoinDenomination.EURO_2_COMMEMORATIVE,
                    title = news.title,
                    description = news.summary,
                    isCommemorative = true,
                    imageUrl = news.imageUrl
                )
            }
            NumistaRepository.preFetchImagesForCoins(newsCoins)


            return newArticlesCount
        } finally {
            _isRefreshingFlow.value = false
        }
    }
}

