(ns aoc2026.day01-test
  (:require [aoc2026.day01 :as day01]
            [aoc2026.input :as input]
            [clojure.test :refer [deftest is run-tests testing]])
  (:import [java.io File]))

(def sample-cases
  [{:path "inputs/day01/sample.txt"
    :part1 186276;; update
    :part2 193050 ;; update
    }])

(deftest read-lines-test
  (let [file (File/createTempFile "aoc2026-input-" ".txt")]
    (try
      (spit file "前缀  \r\n\r\n  end\r\n" :encoding "UTF-8")
      (is (= ["前缀  " "" "  end"] (input/read-lines file)))
      (finally
        (.delete file)))))

(deftest sample-test
  (doseq [{:keys [path part1 part2]} sample-cases
          [part solve expected] [["Part 1" day01/part1 part1]
                                 ["Part 2" day01/part2 part2]]]
    (testing (str path " / " part)
      (if (nil? expected)
        (println "SKIP" path part "（待填写预期答案）")
        (is (= expected (solve (input/read-lines path))))))))

(defn -main [& _]
  (let [{:keys [fail error]} (run-tests 'aoc2026.day01-test)]
    (when (pos? (+ fail error))
      (System/exit 1))))
