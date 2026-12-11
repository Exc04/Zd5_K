package com.example.zd5_1.data

data class Specialty(
    val id: Int,
    val name: String,
    val code: String,
    val description: String,
    val duration: String,
    val qualification: String
)

/**
 * Статический репозиторий — единый источник данных для обоих экранов.
 */
object SpecialtyRepository {
    private val specialties = listOf(
        Specialty(
            id = 1,
            name = "Информационные системы и программирование",
            code = "09.02.07",
            description = "Разработка и сопровождение информационных систем, " +
                "работа с базами данных, backend- и frontend-разработка.",
            duration = "3 года 10 месяцев",
            qualification = "Программист"
        ),
        Specialty(
            id = 2,
            name = "Разработка веб и мультимедийных приложений",
            code = "09.02.08",
            description = "Создание сайтов, веб-сервисов и интерактивных интерфейсов.",
            duration = "3 года 10 месяцев",
            qualification = "Веб-разработчик"
        ),
        Specialty(
            id = 3,
            name = "Сетевое и системное администрирование",
            code = "09.02.06",
            description = "Настройка серверов, локальных сетей и инфраструктуры.",
            duration = "3 года 10 месяцев",
            qualification = "Системный администратор"
        ),
        Specialty(
            id = 4,
            name = "Информационная безопасность",
            code = "10.02.05",
            description = "Защита информации и аудит защищённости систем.",
            duration = "3 года 10 месяцев",
            qualification = "Специалист по информационной безопасности"
        )
    )

    fun getAll(): List<Specialty> = specialties

    fun getById(specialtyId: Int): Specialty? = specialties.firstOrNull { it.id == specialtyId }
}
