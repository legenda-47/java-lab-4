# Савчук Вениамин БАС-1-22 Лабораторная работа №4

## Структура проекта

- `ru.savchuk.geometry` - `Point2D`, `Point3D` (из лаб. №3);
- `ru.savchuk.generics` - `Box<T>`, `Storage<T>`;
- `ru.savchuk.operations` - функциональные интерфейсы и обобщенные методы;
- `ru.savchuk.main` - `Main` с меню.

## Задание 1. Обобщенные типы

### 1.1 Обобщенная коробка
Создан класс `Box<T>` с полями `item` и `occupied`.
- `put(T)` кладёт объект, при заполненной коробке бросает `IllegalStateException`.
- `get()` извлекает объект и обнуляет ссылку.
- `isEmpty()` проверяет заполненность.

### 1.2 Без null
Создан неизменяемый класс `Storage<T>`.
- Конструктор принимает `item` и `defaultValue`.
- Метод `get()` возвращает `item`, если он не `null`, иначе `defaultValue`.

## Задание 2. Маски типов
Метод `BoxPointHelper.putPoint3D(Box<? super Point3D> box, Point3D point)` принимает коробки с `Point3D`, `Point2D` и `Object`. Используется маска `? super`.

## Задание 3. Обобщенные методы

- **3.1 `map`** - преобразует список `T` в список `P` через `Applier<T, P>`.
- **3.2 `filter`** - отбирает элементы по `Tester<T>`.
- **3.3 `reduce`** - сворачивает список в одно значение через `Reducer<T>` с нейтральным элементом `identity` (безопасно для пустого списка).
- **3.4 `collect`** - собирает коллекцию `P` через `Supplier<P>` и `BiConsumer<P, T>`.