# PR #1-ийн AI review

[PR #1](https://github.com/Hirito572/lab15-sqat/pull/1)-ийн `b1a2665..c1e5623` өөрчлөлтийг [зургаан чиглэлээр](review-checklist.md) шалгав. Анхны код болон [засварын хувилбарыг](https://github.com/Hirito572/lab15-sqat/commit/6a75daf) JDK 17 дээр ижил оролтоор ажиллуулж харьцуулав.

## Дахин гаргаж шалгасан хоёр тохиолдол

| Мөр ба оролт | Анхны үр дүн | Эрсдэл ба санал | Шийдвэр |
| --- | --- | --- | --- |
| [Calculator.java, 23](https://github.com/Hirito572/lab15-sqat/blob/c1e5623/src/main/java/mn/edu/must/sqat/Calculator.java#L23) · `multiply(Integer.MAX_VALUE, 2)` | `-2` | Зөв үржвэр 4 294 967 294 тул `int`-д багтахгүй. `Math.multiplyExact` ашиглаж, алдааны төрлийг тестээр шалгах. | [Зөвшөөрсөн](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4988741913). Засварын дараа `ArithmeticException` гарсан. Үүнийг `multiplyOverflowThrows` шалгана. |
| [Calculator.java, 31](https://github.com/Hirito572/lab15-sqat/blob/c1e5623/src/main/java/mn/edu/must/sqat/Calculator.java#L31) · `divide(Integer.MIN_VALUE, -1)` | `-2147483648` | Зөв хариу 2 147 483 648 нь `int`-ийн дээд хязгаараас нэгээр их. Тэгээр хуваах шалгалт энэ хос утгыг илрүүлэхгүй. Хуваахаас өмнө тусад нь шалгах. | [Зөвшөөрсөн](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4988742806). Засварын дараа `ArithmeticException` гарсан. Үүнийг `divideOverflowThrows` шалгана. |

## Бусад шалгалт

- **Зөв байдал.** Хоёр хувилбарт хоёуланд нь `divide(-7, 2)` нь `-3` буцааж, `divide(10, 0)` нь `IllegalArgumentException` үүсгэв.
- **Тест.** Эхний зургаан шинэ тест ердийн оролт, тэг, сөрөг утга, үлдэгдэл болон тэгээр хуваах алдааг шалгасан. Дээрх хоёр тохиолдлыг нэмэхэд [10 тест](results/mvn-verify-pr1.txt) [12 болсон](results/mvn-verify-pr1-review-fix.txt).
- **Уншигдах байдал.** `divideTruncatesTowardZero` нэрээс бүхэл хуваалтын хүлээгдэж буй үр дүн ойлгогдоно.
- **Аюулгүй байдал.** Өөрчлөлт зөвхөн бүхэл тоон оролттой. Шинээр нууц түлхүүр, файл эсвэл сүлжээний хамаарал нэмээгүй.
- **Дизайн.** Тооцоолол `Calculator`-т, шалгалт `CalculatorTest`-д байна. Тусдаа төлөв хадгалах шаардлагагүй.
- **Процесс.** PR #1-ийн `build` амжилттай дууссан. Хоёр хэлэлцүүлэгт автор хариулсан. PR #1 нэгтгэгдсэний дараа хоёр засварыг `feature/percent` салбарын `6a75daf` commit-д оруулсан.
