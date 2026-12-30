# Word-frequency task: notes

The rule for a word (use it in both versions so they agree): a word is a run of letters A-Z or a-z; everything
else (spaces, digits, punctuation, hyphens, apostrophes) separates words; compare in lower case.
So "Well-known" counts as "well" and "known", and "RIVER," counts as "river". In Java:
`text.toLowerCase().split("[^a-z]+")` (skip the empty string that appears when the text starts with a separator).

sample_texts/ has three small files made for testing, and expected_counts.csv has the exact counts for all three
together under that rule. Your JUnit test can load them and compare: if one count differs, your splitting rule
differs from the one above.

Books from Project Gutenberg
- On a book's page choose "Plain Text UTF-8". Download 5 books (public domain in the USA; check your own country's rules
  before you redistribute them, and do not commit the books to your repository: commit a script or the list of links).
- Each file has a licence header and footer. Count only the text between the line that starts with
  "*** START OF THE PROJECT GUTENBERG EBOOK" and the line that starts with "*** END OF THE PROJECT GUTENBERG EBOOK".
- Read files as UTF-8: Files.readString(path, StandardCharsets.UTF_8).

Timing
- Time each version with System.nanoTime() around the counting only (not the printing), run each 3 times, and report
  all 3 times and the average. The first run is often slower (the JVM warms up).
- With 5 files and one task per file, the speed-up is at most about 5x and usually less: say why in your write-up.

Results CSV: word,count, sorted by count (highest first), then by word for equal counts.
