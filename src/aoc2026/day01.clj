(ns aoc2026.day01
  (:require [aoc2026.input :as input]))

(defn part1 [lines]
 ;; 标准解法 注意 val key  以及  sort-by 也可以 加 comparator
 ;; (->> lines (map Integer/parseInt) frequencies (sort-by val >) (map key) (take 3) (reduce *') )
 (->> lines (map Integer/parseInt) frequencies (into []) (sort #(compare (second %2) (second %1))) (map first) (take 3) (reduce *') )

  )

(defn part2 [lines]
 (->> lines (map Integer/parseInt) frequencies (into []) (sort #(compare (second %1) (second %2))) (map first) (take 3) (reduce *') )
  )

(defn -main [& [path]]
  (let [path (or path "inputs/day01/real.txt")
        lines (input/read-lines path)]
    (when (empty? lines)
      (throw (ex-info (str "Input file is empty: " path) {:path path})))
    (println "Part 1:" (or (some-> (part1 lines) str) "待实现"))
    (println "Part 2:" (or (some-> (part2 lines) str) "待实现"))))
