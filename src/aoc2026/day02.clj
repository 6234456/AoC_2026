(ns aoc2026.day02
  (:require [aoc2026.input :as input]))

(def route (->> "roygbv"
                (map-indexed #(vector %2 %1))
                (into {})
              )
  )

(def len (count "roygbv"))

(defn move-to-next [tar  cur ]
  (let [t (get route tar)
        c  (get route cur)
        diff (- t c)
        ]
   (cond
     (zero? diff) len
     :else (if (neg? diff) (+ len diff) diff)
     )
    )
  )

(defn part1 [line]
  (->> (map vector (str "r" line) line)
    (reduce (fn [acc [c t]]  (+ acc  (move-to-next t c) ) ) 0)
    )
  )

;; 每个字符最远的字符是固定的 可以减少遍历次数
(defn part2-batched [program]
    (let [counts (frequencies program)]
    (first
     (reduce (fn [[distance current] target]
               (if-let [n (get counts target)]
                 [(+ distance
                     (move-to-next target current)
                     (* len (dec n)))
                  target]
                 [distance current]))
             [0 \r]
             "rvbgyo"))))

(defn part2 [line]
( loop [
        col (frequencies line)
        ans 0
        cur \r
        ]
(if (every? (fn [[k v]] (zero? v)) col) ans
(let [ tar  (first (apply max-key  (fn [[k v]]  (if (zero? v) 0  (move-to-next k cur)) ) col))
      ]
 (recur (update col tar dec) (+ ans (move-to-next tar cur)) tar)
  )
  )
  ))

(defn -main [& [path]]
  (let [path (or path "inputs/day02/real.txt")
        lines (input/read-text path)]
    (when (empty? lines)
      (throw (ex-info (str "Input file is empty: " path) {:path path})))
    (println "Part 1:" (or (some-> (part1 lines) str) "待实现"))
    (println "Part 2:" (or (some-> (part2 lines) str) "待实现"))))
