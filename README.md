# Advent of Code 2026 · Clojure

## Day 1

1. 把题目样例贴到 `inputs/day01/sample.txt`，个人正式输入贴到 `inputs/day01/real.txt`。正式输入已加入 `.gitignore`。
2. 在 `test/aoc2026/day01_test.clj` 的 `sample-cases` 里填样例的预期答案。`nil` 表示跳过该部分。两部分使用不同样例或有更多样例时，可以增加文件和新条目。
3. 在 `src/aoc2026/day01.clj` 实现 `part1` 和 `part2`。两个函数都接收同一份逐行读取的字符串向量。

在项目目录运行：

```sh
clojure -M:test                              # 跑读取测试和已配置的样例断言
clojure -M:day01                             # 运行正式输入
clojure -M:day01 inputs/day01/sample.txt      # 用同一个入口运行样例
```

## Day 2

把题目样例贴到 `inputs/day02/sample.txt`，个人正式输入贴到 `inputs/day02/real.txt`。在 `test/aoc2026/day02_test.clj` 的 `sample-cases` 里填预期答案，`nil` 表示跳过对应部分。在 `src/aoc2026/day02.clj` 实现 `part1` 和 `part2`。

```sh
clojure -M:test-day02                        # 跑 Day 2 的样例断言
clojure -M:day02                             # 运行正式输入
clojure -M:day02 inputs/day02/sample.txt      # 用同一个入口运行样例
```

## 逐行读取

`read-lines` 按 UTF-8 读取文件，保留空行和每行的首尾空格。启动 `clojure` 进入 REPL，就可以单独试读或调用解题函数。

```clojure
(require '[aoc2026.input :refer [read-lines]]
         '[aoc2026.day01 :as day01])

(def lines (read-lines "inputs/day01/sample.txt"))
(first lines)        ; 第一行
(doseq [line lines]  ; 逐行处理
  (println line))
(day01/part1 lines)
```
