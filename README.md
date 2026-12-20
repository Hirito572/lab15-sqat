# Лаборатори 15 · Git workflow, PR review ба CI

**Э. Мөнх-Очир · B232270022**

F.CSA313 · Программ хангамжийн чанарын баталгаа ба туршилт · Ганцаарчилсан хувилбар · [Hirito572](https://github.com/Hirito572)

[Java болон Maven-ийн хувилбар](results/versions.txt)

```text
openjdk version "17.0.21.1" 2026-11-17
OpenJDK Runtime Environment Temurin-17.0.21.1+2 (build 17.0.21.1+2)
OpenJDK 64-Bit Server VM Temurin-17.0.21.1+2 (build 17.0.21.1+2, mixed mode, sharing)
Apache Maven 3.9.12 (848fbb4bf2d427b72bdb2471c22fced7ebd9a7a1)
Maven home: /opt/homebrew/Cellar/maven/3.9.12/libexec
Java version: 17.0.21.1, vendor: Eclipse Adoptium, runtime: /Library/Java/JavaVirtualMachines/temurin-17.jdk/Contents/Home
Default locale: en_US, platform encoding: UTF-8
OS name: "mac os x", version: "27.2.1", arch: "aarch64", family: "mac"
```

## 1. Үндсэн салбарын хамгаалалт

Эхлэлийн төсөл дээр `mvn -B verify` ажиллуулахад [4 тест](results/mvn-verify-start.txt) тэнцсэн. Дараа нь `main` салбарт [protect-main](https://github.com/Hirito572/lab15-sqat/rules/29974788) дүрмийг идэвхжүүлсэн.

- Өөрчлөлтийг pull request-аар оруулна. Ганцаарчилсан хувилбарт заавал авах зөвшөөрлийн тоо 0.
- GitHub Actions-ийн `build` шалгалт тэнцсэн байх ёстой. Нэгтгэхийн өмнө салбар `main`-ийн сүүлийн өөрчлөлтийг авсан байна.
- Хүчээр push хийх, хамгаалсан салбарыг устгахыг хязгаарласан.

`main` руу шууд push хийхэд GitHub дараах шалтгаанаар [татгалзсан](results/direct-push-rejected.txt).

```text
remote: error: GH013: Repository rule violations found for refs/heads/main.
remote: - Changes must be made through a pull request.
remote: - Required status check "build" is expected.
```

## 2. Үржих, хуваах үйлдэл

[PR #1](https://github.com/Hirito572/lab15-sqat/pull/1)-ээр үржих, хуваах үйлдэл болон зургаан тест нэмсэн. Эерэг, сөрөг, тэг утгын үржвэрийг шалгав. Бүхэл хуваалтаар `divide(-7, 2)` нь `-3` болохыг, тэгээр хуваахад `IllegalArgumentException` гарахыг `assertThrows` ашиглан шалгасан. [Нийт 10 тест](results/mvn-verify-pr1.txt) тэнцэж, GitHub дээр `build` амжилттай дууссан.

## 3. Кодын хяналт

| Олдвор | Шалгах чиглэл | Авторын хариу, засвар |
| --- | --- | --- |
| [23-р мөр](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4987194461) · `Integer.MAX_VALUE * 2` нь `-2` болно. | Зөв байдал, хязгаарын тест | [Зөвшөөрсөн](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4988741913). Хариу `int`-д багтахгүй тул `Math.multiplyExact` ашиглаж, `multiplyOverflowThrows` тест нэмсэн. |
| [31-р мөр](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4987195488) · `Integer.MIN_VALUE / -1` сөрөг утга буцаана. | Зөв байдал, алдааны зам | [Зөвшөөрсөн](https://github.com/Hirito572/lab15-sqat/pull/1#discussion_r4988742806). Зөв хариу 2 147 483 648 учраас энэ хос утгад `ArithmeticException` үүсгэж, `divideOverflowThrows` тест нэмсэн. |

Хоёр хэлэлцүүлэгт хариулсны дараа PR #1 нэгтгэгдсэн. Засвар нь дараагийн салбарын [6a75daf](https://github.com/Hirito572/lab15-sqat/commit/6a75daf) commit-д орж, [12 тест](results/mvn-verify-pr1-review-fix.txt) тэнцсэн.

### AI болон өөрийн review-ийн харьцуулалт

| Шалгасан нөхцөл | Өөрийн review | [AI review](review-ai.md) |
| --- | --- | --- |
| Үржвэрийн хязгаар | Хэтрэлтийг хэрхэн зохицуулахыг асуусан. | Хамгийн их утгыг 2-оор үржүүлж алдааг давтан гаргасан. |
| Хуваалтын хязгаар | `MIN_VALUE / -1` тохиолдлын тест дутууг тэмдэглэсэн. | Анхны болон зассан хувилбарт нэг оролтоор шалгасан. |

Хоёр шалгалтаар ижил эрсдэл илэрсэн. AI-ийн хоёр олдворыг туршилтаар давтан гаргасан тул худал дохио 0/2 буюу 0% байв. Энэ нь лекцэд дурдсан 25%-аас бага ч хоёрхон жишээгээр нийтлэг дүгнэлт хийх боломжгүй. Анхны кодын үр дүнг зассан хувилбартай харьцуулах нь санал бүрийг шалгахад тустай байлаа.

## 4. Хувийн тооцоолол ба CI

[PR #2](https://github.com/Hirito572/lab15-sqat/pull/2) · [Өөрчлөлтийн түүх](https://github.com/Hirito572/lab15-sqat/pull/2/commits) · [Эцсийн шалгалт](https://github.com/Hirito572/lab15-sqat/pull/2#pullrequestreview-6428250735)

| Commit, GitHub Actions | Өөрчлөлт | Checkstyle | JUnit | JaCoCo | Локал лог |
| --- | --- | --- | --- | --- | --- |
| [3ddbd23](https://github.com/Hirito572/lab15-sqat/actions/runs/50579318238/job/156068708471) | Зориуд алдаатай `Percent_Of` | 6 зөрчил | Эхлээгүй | Эхлээгүй | [Унасан](results/pr2-1-checkstyle.txt) |
| [9f6898f](https://github.com/Hirito572/lab15-sqat/actions/runs/50579630980/job/156069670170) | Нэр, хаалт, зайг зассан | 0 зөрчил | 12 тэнцсэн | 9/12 мөр, 75% | [Унасан](results/pr2-2-coverage.txt) |
| [217d56b](https://github.com/Hirito572/lab15-sqat/actions/runs/50579815153/job/156070236957) | Дөрвөн тест нэмсэн | 0 зөрчил | 16 тэнцсэн | 12/12 мөр, 100% | [Тэнцсэн](results/pr2-3-green.txt) |

**Эхний шалгалт.** 37-р мөрөнд методын нэр буруу, 38-р мөрөнд хаалт дутуу байв. 39-р мөрөнд үржих болон хуваах тэмдгийн хоёр талд нийт дөрвөн зай дутсан.

```text
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[37,23] (naming) MethodName: Name 'Percent_Of' must match pattern '^[a-z][a-zA-Z0-9]*$'.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[38,9] (blocks) NeedBraces: 'if' construct must use '{}'s.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[39,17] (whitespace) WhitespaceAround: '*' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[39,17] (whitespace) WhitespaceAround: '*' is not preceded with whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[39,23] (whitespace) WhitespaceAround: '/' is not followed by whitespace.
[ERROR] src/main/java/mn/edu/must/sqat/Calculator.java:[39,23] (whitespace) WhitespaceAround: '/' is not preceded with whitespace.
```

[Төслийн тохиргоонд](pom.xml) Checkstyle нь Maven-ийн `validate` шатанд ажилладаг. Энэ шатанд алдаа гармагц Maven зогссон тул JaCoCo-ийн `prepare-agent`, Surefire-ийн `test` болон JaCoCo-ийн `verify` шатны шалгалтууд ажиллаагүй. Иймээс эхний логт JaCoCo-ийн мөр байхгүй. GitHub мөн нэгтгэх товчийг идэвхгүй болгосон.

**Хоёр дахь шалгалт.** Өмнөх 12 тест бүгд тэнцсэн ч шинэ функцийн гурван мөрийг нэг ч тест ажиллуулаагүй. Хэтрэлтийн засвар орсон энэ хувилбарт нийт 12 мөр хэмжигдсэн тул хамралт 9/12 байв.

```text
[WARNING] Rule violated for bundle lab15-review-ci: lines covered ratio is 0.75, but expected minimum is 0.80
```

**Гурав дахь шалгалт.** `25/200` нь 12.5%, `5/0` нь зааврын дагуу 0, `-1/3` нь ойролцоогоор −33.333333333% болохыг шалгасан. Мөн хамгийн их `int` утгыг өөртэй нь харьцуулахад 100% гарсан. Хамралтын босгыг 80% хэвээр үлдээсэн.

```text
[INFO] You have 0 Checkstyle violations.
[INFO] Tests run: 16, Failures: 0, Errors: 0, Skipped: 0
[INFO] All coverage checks have been met.
[INFO] BUILD SUCCESS
```

## Дүгнэлт

Эхний арван тест бүгд тэнцэхэд бүхэл тооны хязгаар хэтрэх хоёр тохиолдол шалгагдаагүй үлдсэн байв. Кодыг мөрөөр нь уншихдаа хариу нь `int` төрөлд багтах эсэхийг шалгах хэрэгтэйг олж харсан. Энэ хоёр тохиолдлыг тест болгосноор дараагийн өөрчлөлт бүрд автоматаар шалгадаг болсон. Checkstyle нэг мөрөнд орхигдсон дөрвөн зайг тус бүрээр нь олсон бол JaCoCo шинэ функцийн гурван мөр огт ажиллаагүйг харуулсан. Хэв маягийн засвар, тест хоёрыг тусад нь оруулахад аль өөрчлөлтөөр ямар шалгалт давсныг шууд харж болсон. Иймээс жижиг өөрчлөлт оруулж, хариуг нь тухай бүрд нь шалгах нь алдааны шалтгааныг хурдан олоход тустай байлаа. Цаашид курсын төсөлдөө үндсэн салбараа хамгаалж, review-ээр илэрсэн хязгаарын тохиолдол бүрийг тест болгон үлдээнэ.
