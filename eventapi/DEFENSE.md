# Ответы на вопросы для защиты

**Что такое entity? В какую таблицу отображается Event?**
Entity — Java-класс с @Entity, объекты которого JPA сохраняет как строки таблицы. Event отображается в таблицу `events` (@Table(name = "events")); поля id, title, location — столбцы.

**Роль @Id и @GeneratedValue?**
@Id помечает первичный ключ. @GeneratedValue(strategy = IDENTITY) говорит, что значение генерирует БД (автоинкремент/identity-столбец PostgreSQL), поэтому клиент не задаёт ID.

**Как EventService использует JpaRepository?**
EventRepository внедряется в EventService через конструктор. Сервис вызывает findAll, findById, save, existsById, deleteById и findByTitleContainingIgnoreCase; реализацию интерфейса создаёт Spring Data во время запуска.

**Что меняется при замене ArrayList на PostgreSQL?**
Данные живут вне процесса и переживают перезапуск; ID выдаёт БД, а не ручной счётчик; операции превращаются в SQL (INSERT/SELECT/UPDATE/DELETE); появляется конфигурация подключения и секреты, которые нельзя коммитить.

**Как доказать, что данные сохраняются после перезапуска?**
POST → записать ID → SELECT в pgAdmin/psql → остановить и снова запустить приложение → GET по тому же ID возвращает событие, а строка видна в таблице.
