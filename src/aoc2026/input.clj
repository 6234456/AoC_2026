(ns aoc2026.input
  (:require [clojure.java.io :as io]))

(defn read-lines
  "Read a UTF-8 file into a vector of lines, preserving blank lines and spaces."
  [path]
  (with-open [reader (io/reader path :encoding "UTF-8")]
    (into [] (line-seq reader))))
