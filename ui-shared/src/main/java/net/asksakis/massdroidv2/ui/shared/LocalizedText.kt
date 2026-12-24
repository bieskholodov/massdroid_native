package net.asksakis.massdroidv2.ui.shared

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

/**
 * Lightweight UI translation for hard-coded Compose labels while the app migrates to resources.
 * English remains unchanged; Russian is selected from the Android system locale.
 */
@Composable
fun localizedText(source: String): String {
    if (LocalConfiguration.current.locales[0]?.language != "ru") return source
    return russian[source] ?: source
}

private val russian = mapOf(
    "Not connected to Music Assistant" to "Нет подключения к Music Assistant",
    "Creating Smart Mix" to "Создание умного микса",
    "Search" to "Поиск",
    "Delete Playlist" to "Удалить плейлист",
    "Delete" to "Удалить",
    "Cancel" to "Отмена",
    "New Playlist" to "Новый плейлист",
    "Playlist name" to "Название плейлиста",
    "Create" to "Создать",
    "Library options" to "Настройки медиатеки",
    "Sort" to "Сортировка",
    "Descending" to "По убыванию",
    "Display" to "Отображение",
    "List" to "Список",
    "Grid" to "Сетка",
    "Favorites only" to "Только избранное",
    "Album artists only" to "Только исполнители альбомов",
    "Playlist type" to "Тип плейлиста",
    "Smart playlists are rebuilt by the server each time they play." to "Смарт-плейлисты пересоздаются сервером при каждом воспроизведении.",
    "Album types" to "Типы альбомов",
    "With none chosen, every album shows." to "Если ничего не выбрано, отображаются все альбомы.",
    "Providers" to "Источники",
    "Show all" to "Показать все",
    "All" to "Все",
    "Library" to "Медиатека",
    "Search everywhere" to "Искать везде",
    "Recent searches" to "Недавние запросы",
    "Clear all" to "Очистить всё",
    "Connect to your Music Assistant server first to enable Phone as speaker." to "Сначала подключитесь к серверу Music Assistant, чтобы включить воспроизведение через телефон.",
    "Buy me a coffee" to "Угостить разработчика кофе",
    "No paired Bluetooth audio devices found." to "Сопряжённые Bluetooth-аудиоустройства не найдены.",
    "Group sync" to "Синхронизация группы",
    "No speaker matched the stream." to "Не найден динамик, соответствующий потоку.",
    "Close" to "Закрыть",
    "Update available" to "Доступно обновление",
    "Install" to "Установить",
    "Your music, in every room" to "Ваша музыка — в каждой комнате",
    "Get started" to "Начать",
    "MassDroid works with your own Music Assistant server." to "MassDroid работает с вашим сервером Music Assistant.",
    "What's Music Assistant?" to "Что такое Music Assistant?",
    "Loading recommendations…" to "Загрузка рекомендаций…",
    "Loading recommendations\\u2026" to "Загрузка рекомендаций…",
    "Done" to "Готово",
    "Loading lyrics…" to "Загрузка текста песни…",
    "Loading lyrics\\u2026" to "Загрузка текста песни…",
    "No lyrics available" to "Текст песни недоступен",
    "Couldn't load the lyrics" to "Не удалось загрузить текст песни",
    "Undo" to "Отменить",
    "Choose your server" to "Выберите сервер",
    "Looking for Music Assistant on this network" to "Поиск Music Assistant в этой сети",
    "No server found on this network" to "В этой сети сервер не найден",
    "Servers are found only on the same network as Music Assistant. " to "Серверы обнаруживаются только в одной сети с Music Assistant. ",
    "Search again" to "Искать снова",
    "Other server" to "Другой сервер",
    "Change server" to "Сменить сервер",
    "Try again" to "Повторить попытку",
    "Or sign in with another account:" to "Или войдите с другой учётной записью:",
    "or with your Music Assistant account" to "или с учётной записью Music Assistant",
    "Retry" to "Повторить",
    "Connection" to "Подключение",
    "Music Assistant itself uses 8095" to "Сам Music Assistant использует порт 8095",
    "Use this server" to "Использовать этот сервер",
    "Back" to "Назад",
    "Connect to Music Assistant" to "Подключиться к Music Assistant",
    "Choose your Music Assistant server, then sign in." to "Выберите сервер Music Assistant, затем войдите в систему.",
    "Settings" to "Настройки",
    "Audio quality" to "Качество звука",
    "Smart uses lossless FLAC on Wi-Fi / Ethernet. Force FLAC or PCM for lossless, Opus to save bandwidth." to "В режиме «Авто» используется FLAC без потерь через Wi-Fi или Ethernet. Выберите FLAC или PCM для качества без потерь, Opus — для экономии трафика.",
    "Learning" to "Обучение",
    "Smart Listening" to "Умное обучение",
    "Player name" to "Имя плеера",
    "The name of this TV in Music Assistant and in the apps that control it." to "Имя этого телевизора в Music Assistant и приложениях управления.",
    "Server" to "Сервер"
)
