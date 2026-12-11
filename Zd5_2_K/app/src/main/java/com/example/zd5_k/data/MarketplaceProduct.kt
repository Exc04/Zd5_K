package com.example.zd5_k.data

data class MarketplaceProduct(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val seller: String,
    val inStock: Boolean
)

/**
 * Статический репозиторий — единый источник данных для каталога и карточки.
 */
object MarketplaceRepository {
    private val products = listOf(
        MarketplaceProduct(
            id = 1,
            name = "Смартфон Nebula X9",
            description = "Экран AMOLED 6,7″, камера 108 Мп, аккумулятор 5000 мА·ч.",
            price = 54990,
            seller = "TechnoStore",
            inStock = true
        ),
        MarketplaceProduct(
            id = 2,
            name = "Наушники AirBeat Pro",
            description = "Полноразмерные наушники с активным шумоподавлением.",
            price = 8490,
            seller = "SoundLab",
            inStock = true
        ),
        MarketplaceProduct(
            id = 3,
            name = "Умные часы Pulse S2",
            description = "AMOLED-дисплей, GPS, измерение пульса, защита 5 ATM.",
            price = 15990,
            seller = "TechnoStore",
            inStock = true
        ),
        MarketplaceProduct(
            id = 4,
            name = "Кофемашина BaristaOne",
            description = "Автоматическая кофемашина с капучинатором и кофемолкой.",
            price = 32900,
            seller = "HomeTech",
            inStock = false
        )
    )

    fun getAll(): List<MarketplaceProduct> = products

    fun getById(productId: Int): MarketplaceProduct? = products.firstOrNull { it.id == productId }
}
