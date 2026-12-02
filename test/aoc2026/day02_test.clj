(ns aoc2026.day02-test
  (:require [aoc2026.day02 :as day02]
            [aoc2026.input :as input]
            [clojure.string :as str]
            [clojure.test :refer [deftest is run-tests testing]]))

(def sample-cases
  [{:path "inputs/day02/sample.txt"
    :part1 nil ; Part 1 uses a different sample.
    :part2 103}])

(deftest sample-test
  (doseq [{:keys [path part1 part2]} sample-cases
          [part solve expected] [["Part 1" day02/part1 part1]
                                 ["Part 2" day02/part2 part2]]]
    (testing (str path " / " part)
      (if (nil? expected)
        (println "SKIP" path part "（此样例未配置该部分的预期答案）")
        (is (= expected (solve (str/trim-newline (input/read-text path)))))))))

(defn -main [& _]
  (let [{:keys [fail error]} (run-tests 'aoc2026.day02-test)]
    (when (pos? (+ fail error))
      (System/exit 1))))
