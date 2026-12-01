(ns aoc2026.day02-test
  (:require [aoc2026.day02 :as day02]
            [aoc2026.input :as input]
            [clojure.test :refer [deftest is run-tests testing]]))

(def sample-cases
  [{:path "inputs/day02/sample.txt"
    :part1 nil
    :part2 nil}])

(deftest sample-test
  (doseq [{:keys [path part1 part2]} sample-cases
          [part solve expected] [["Part 1" day02/part1 part1]
                                 ["Part 2" day02/part2 part2]]]
    (testing (str path " / " part)
      (if (nil? expected)
        (println "SKIP" path part "（待填写预期答案）")
        (is (= expected (solve (input/read-lines path))))))))

(defn -main [& _]
  (let [{:keys [fail error]} (run-tests 'aoc2026.day02-test)]
    (when (pos? (+ fail error))
      (System/exit 1))))
