(ns aoc2026.day02
  (:require [aoc2026.input :as input]))

(defn part1 [lines]
  nil)

(defn part2 [lines]
  nil)

(defn -main [& [path]]
  (let [path (or path "inputs/day02/real.txt")
        lines (input/read-lines path)]
    (when (empty? lines)
      (throw (ex-info (str "Input file is empty: " path) {:path path})))
    (println "Part 1:" (or (some-> (part1 lines) str) "待实现"))
    (println "Part 2:" (or (some-> (part2 lines) str) "待实现"))))
