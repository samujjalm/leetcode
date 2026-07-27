# GeneralJava — NeetCode 150 Progress

Plain IntelliJ project (JDK 26, no Maven/Gradle). Problems follow NeetCode 150's
official category order; day boundaries are batches of 15, not category-aligned.
Canonical order verified against NeetCode's own `neetcode-gh/leetcode` repo
(`.problemSiteData.json`) cross-checked with a community tracker.

Each problem has a Java solution + hand-rolled test in `src/dayN/`, and an
interactive HTML explainer in `docs/dayN/` built on the shared `docs/assets/shell.{css,js}`.

Status values: `todo`, `java-done`, `html-done`, `done`.

## Day 1 (src/day1/, docs/day1/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 1 | Contains Duplicate | `ContainsDuplicate.java` | `contains-duplicate.html` | done |
| 2 | Valid Anagram | `ValidAnagram.java` | `valid-anagram.html` | done |
| 3 | Two Sum | `TwoSum.java` (existing) | `two-sum.html` | done |
| 4 | Group Anagrams | `GroupAnagrams.java` (existing) | `group-anagrams.html` | done |
| 5 | Top K Frequent Elements | `TopKFrequent.java` (existing) | `top-k-frequent-elements.html` | done |
| 6 | Product of Array Except Self | `ProductOfArray.java` (existing) | `product-of-array-except-self.html` | done |
| 7 | Valid Sudoku | `ValidSudoku.java` | `valid-sudoku.html` | done |
| 8 | Encode and Decode Strings | `EncodeDecodeStrings.java` | `encode-and-decode-strings.html` | done |
| 9 | Longest Consecutive Sequence | `LongestConsecutiveSequence.java` | `longest-consecutive-sequence.html` | done |
| 10 | Valid Palindrome | `ValidPalindrome.java` | `valid-palindrome.html` | done |
| 11 | Two Sum II (Input Array Is Sorted) | `TwoSumII.java` | `two-sum-ii.html` | done |
| 12 | 3Sum | `ThreeSum.java` (existing) | `three-sum.html` | done |
| 13 | Container With Most Water | `MostWater.java` (existing) | `container-with-most-water.html` | done |
| 14 | Trapping Rain Water | `TrappingRainWater.java` | `trapping-rain-water.html` | done |
| 15 | Best Time to Buy and Sell Stock | `BestTimeToBuySellStock.java` | `best-time-to-buy-and-sell-stock.html` | done |

## Day 2 (src/day2/, docs/day2/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 16 | Longest Substring Without Repeating Characters | `LongestSubstringWithoutRepeating.java` | `longest-substring-without-repeating-characters.html` | done |
| 17 | Longest Repeating Character Replacement | `CharacterReplacement.java` (existing) | `longest-repeating-character-replacement.html` | done |
| 18 | Permutation in String | `PermutationInString.java` | `permutation-in-string.html` | done |
| 19 | Minimum Window Substring | `MinWindowSubstring.java` (existing) | `minimum-window-substring.html` | done |
| 20 | Sliding Window Maximum | `SlidingWindowMaximum.java` | `sliding-window-maximum.html` | done |
| 21 | Valid Parentheses | `ValidParentheses.java` | `valid-parentheses.html` | done |
| 22 | Min Stack | `MinStack.java` | `min-stack.html` | done |
| 23 | Evaluate Reverse Polish Notation | `EvaluateRPN.java` | `evaluate-reverse-polish-notation.html` | done |
| 24 | Generate Parentheses | `GenerateParentheses.java` | `generate-parentheses.html` | done |
| 25 | Daily Temperatures | `DailyTemperatures.java` | `daily-temperatures.html` | done |
| 26 | Car Fleet | `CarFleet.java` | `car-fleet.html` | done |
| 27 | Largest Rectangle in Histogram | `LargestRectangleInHistogram.java` | `largest-rectangle-in-histogram.html` | done |
| 28 | Binary Search | `BinarySearch.java` | `binary-search.html` | done |
| 29 | Search a 2D Matrix | `Search2DMatrix.java` | `search-a-2d-matrix.html` | done |
| 30 | Koko Eating Bananas | `KokoEatingBananas.java` | `koko-eating-bananas.html` | done |

## Day 3 (src/day3/, docs/day3/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 31 | Find Minimum in Rotated Sorted Array | `FindMinRotatedSortedArray.java` | `find-minimum-in-rotated-sorted-array.html` | done |
| 32 | Search in Rotated Sorted Array | `SearchRotatedSortedArray.java` | `search-in-rotated-sorted-array.html` | done |
| 33 | Time Based Key-Value Store | `TimeBasedKeyValueStore.java` | `time-based-key-value-store.html` | done |
| 34 | Median of Two Sorted Arrays | `MedianOfTwoSortedArrays.java` | `median-of-two-sorted-arrays.html` | done |
| 35 | Reverse Linked List | `ReverseLinkedList.java` | `reverse-linked-list.html` | done |
| 36 | Merge Two Sorted Lists | `MergeTwoSortedLists.java` | `merge-two-sorted-lists.html` | done |
| 37 | Reorder List | `ReorderList.java` | `reorder-list.html` | done |
| 38 | Remove Nth Node From End of List | `RemoveNthNodeFromEnd.java` | `remove-nth-node-from-end-of-list.html` | done |
| 39 | Copy List with Random Pointer | `CopyListWithRandomPointer.java` | `copy-list-with-random-pointer.html` | done |
| 40 | Add Two Numbers | `AddTwoNumbers.java` | `add-two-numbers.html` | done |
| 41 | Linked List Cycle | `LinkedListCycle.java` | `linked-list-cycle.html` | done |
| 42 | Find the Duplicate Number | `FindTheDuplicateNumber.java` | `find-the-duplicate-number.html` | done |
| 43 | LRU Cache | `LRUCache.java` | `lru-cache.html` | done |
| 44 | Merge K Sorted Lists | `MergeKSortedLists.java` | `merge-k-sorted-lists.html` | done |
| 45 | Reverse Nodes in K Group | `ReverseNodesInKGroup.java` | `reverse-nodes-in-k-group.html` | done |

## Day 4 (src/day4/, docs/day4/) — all of Trees

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 46 | Invert Binary Tree | `InvertBinaryTree.java` | `invert-binary-tree.html` | done |
| 47 | Maximum Depth of Binary Tree | `MaxDepthBinaryTree.java` | `maximum-depth-of-binary-tree.html` | done |
| 48 | Diameter of Binary Tree | `DiameterOfBinaryTree.java` | `diameter-of-binary-tree.html` | done |
| 49 | Balanced Binary Tree | `BalancedBinaryTree.java` | `balanced-binary-tree.html` | done |
| 50 | Same Tree | `SameTree.java` | `same-tree.html` | done |
| 51 | Subtree of Another Tree | `SubtreeOfAnotherTree.java` | `subtree-of-another-tree.html` | done |
| 52 | Lowest Common Ancestor of a BST | `LowestCommonAncestorBST.java` | `lowest-common-ancestor-of-a-bst.html` | done |
| 53 | Binary Tree Level Order Traversal | `BinaryTreeLevelOrder.java` | `binary-tree-level-order-traversal.html` | done |
| 54 | Binary Tree Right Side View | `BinaryTreeRightSideView.java` | `binary-tree-right-side-view.html` | done |
| 55 | Count Good Nodes in Binary Tree | `CountGoodNodes.java` | `count-good-nodes-in-binary-tree.html` | done |
| 56 | Validate Binary Search Tree | `ValidateBST.java` | `validate-binary-search-tree.html` | done |
| 57 | Kth Smallest Element in a BST | `KthSmallestInBST.java` | `kth-smallest-element-in-a-bst.html` | done |
| 58 | Construct Binary Tree from Preorder and Inorder Traversal | `ConstructBinaryTree.java` | `construct-binary-tree-from-preorder-and-inorder-traversal.html` | done |
| 59 | Binary Tree Maximum Path Sum | `BinaryTreeMaxPathSum.java` | `binary-tree-maximum-path-sum.html` | done |
| 60 | Serialize and Deserialize Binary Tree | `SerializeDeserializeBT.java` | `serialize-and-deserialize-binary-tree.html` | done |

## Day 5 (src/day5/, docs/day5/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 61 | Implement Trie (Prefix Tree) | `ImplementTrie.java` | `implement-trie-prefix-tree.html` | done |
| 62 | Design Add and Search Words Data Structure | `AddSearchWords.java` | `design-add-and-search-words-data-structure.html` | done |
| 63 | Word Search II | `WordSearchII.java` | `word-search-ii.html` | done |
| 64 | Kth Largest Element in a Stream | `KthLargestInStream.java` | `kth-largest-element-in-a-stream.html` | done |
| 65 | Last Stone Weight | `LastStoneWeight.java` | `last-stone-weight.html` | done |
| 66 | K Closest Points to Origin | `KClosestPoints.java` | `k-closest-points-to-origin.html` | done |
| 67 | Kth Largest Element in an Array | `KthLargestInArray.java` | `kth-largest-element-in-an-array.html` | done |
| 68 | Task Scheduler | `TaskScheduler.java` | `task-scheduler.html` | done |
| 69 | Design Twitter | `DesignTwitter.java` | `design-twitter.html` | done |
| 70 | Find Median from Data Stream | `FindMedianDataStream.java` | `find-median-from-data-stream.html` | done |
| 71 | Subsets | `Subsets.java` | `subsets.html` | done |
| 72 | Combination Sum | `CombinationSum.java` | `combination-sum.html` | done |
| 73 | Combination Sum II | `CombinationSumII.java` | `combination-sum-ii.html` | done |
| 74 | Permutations | `Permutations.java` | `permutations.html` | done |
| 75 | Subsets II | `SubsetsII.java` | `subsets-ii.html` | done |

## Day 6 (src/day6/, docs/day6/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 76 | Word Search | `WordSearch.java` | `word-search.html` | done |
| 77 | Palindrome Partitioning | `PalindromePartitioning.java` | `palindrome-partitioning.html` | done |
| 78 | Letter Combinations of a Phone Number | `LetterCombinations.java` | `letter-combinations-of-a-phone-number.html` | done |
| 79 | N-Queens | `NQueens.java` | `n-queens.html` | done |
| 80 | Number of Islands | `NumberOfIslands.java` | `number-of-islands.html` | done |
| 81 | Max Area of Island | `MaxAreaOfIsland.java` | `max-area-of-island.html` | done |
| 82 | Clone Graph | `CloneGraph.java` | `clone-graph.html` | done |
| 83 | Walls and Gates (Islands and Treasure) | `WallsAndGates.java` | `walls-and-gates.html` | done |
| 84 | Rotting Oranges | `RottingOranges.java` | `rotting-oranges.html` | done |
| 85 | Pacific Atlantic Water Flow | `PacificAtlanticWaterFlow.java` | `pacific-atlantic-water-flow.html` | done |
| 86 | Surrounded Regions | `SurroundedRegions.java` | `surrounded-regions.html` | done |
| 87 | Course Schedule | `CourseSchedule.java` | `course-schedule.html` | done |
| 88 | Course Schedule II | `CourseScheduleII.java` | `course-schedule-ii.html` | done |
| 89 | Graph Valid Tree | `GraphValidTree.java` | `graph-valid-tree.html` | done |
| 90 | Number of Connected Components in an Undirected Graph | `NumberOfConnectedComponents.java` | `number-of-connected-components-in-an-undirected-graph.html` | done |

## Day 7 (src/day7/, docs/day7/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 91 | Redundant Connection | `RedundantConnection.java` | `redundant-connection.html` | done |
| 92 | Word Ladder | `WordLadder.java` | `word-ladder.html` | done |
| 93 | Network Delay Time | `NetworkDelayTime.java` | `network-delay-time.html` | done |
| 94 | Reconstruct Itinerary | `ReconstructItinerary.java` | `reconstruct-itinerary.html` | done |
| 95 | Min Cost to Connect All Points | `MinCostConnectPoints.java` | `min-cost-to-connect-all-points.html` | done |
| 96 | Swim in Rising Water | `SwimInRisingWater.java` | `swim-in-rising-water.html` | done |
| 97 | Alien Dictionary | `AlienDictionary.java` | `alien-dictionary.html` | done |
| 98 | Cheapest Flights Within K Stops | `CheapestFlightsKStops.java` | `cheapest-flights-within-k-stops.html` | done |
| 99 | Climbing Stairs | `ClimbingStairs.java` | `climbing-stairs.html` | done |
| 100 | Min Cost Climbing Stairs | `MinCostClimbingStairs.java` | `min-cost-climbing-stairs.html` | done |
| 101 | House Robber | `HouseRobber.java` | `house-robber.html` | done |
| 102 | House Robber II | `HouseRobberII.java` | `house-robber-ii.html` | done |
| 103 | Longest Palindromic Substring | `LongestPalindromicSubstring.java` | `longest-palindromic-substring.html` | done |
| 104 | Palindromic Substrings | `PalindromicSubstrings.java` | `palindromic-substrings.html` | done |
| 105 | Decode Ways | `DecodeWays.java` | `decode-ways.html` | done |

## Day 8 (src/day8/, docs/day8/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 106 | Coin Change | `CoinChange.java` | `coin-change.html` | done |
| 107 | Maximum Product Subarray | `MaxProductSubarray.java` | `maximum-product-subarray.html` | done |
| 108 | Word Break | `WordBreak.java` | `word-break.html` | done |
| 109 | Longest Increasing Subsequence | `LongestIncreasingSubsequence.java` | `longest-increasing-subsequence.html` | done |
| 110 | Partition Equal Subset Sum | `PartitionEqualSubsetSum.java` | `partition-equal-subset-sum.html` | done |
| 111 | Unique Paths | `UniquePaths.java` | `unique-paths.html` | done |
| 112 | Longest Common Subsequence | `LongestCommonSubsequence.java` | `longest-common-subsequence.html` | done |
| 113 | Best Time to Buy and Sell Stock With Cooldown | `BestTimeBuySellCooldown.java` | `best-time-to-buy-and-sell-stock-with-cooldown.html` | done |
| 114 | Coin Change II | `CoinChangeII.java` | `coin-change-ii.html` | done |
| 115 | Target Sum | `TargetSum.java` | `target-sum.html` | done |
| 116 | Interleaving String | `InterleavingString.java` | `interleaving-string.html` | done |
| 117 | Longest Increasing Path in a Matrix | `LongestIncreasingPathMatrix.java` | `longest-increasing-path-in-a-matrix.html` | done |
| 118 | Distinct Subsequences | `DistinctSubsequences.java` | `distinct-subsequences.html` | done |
| 119 | Edit Distance | `EditDistance.java` | `edit-distance.html` | done |
| 120 | Burst Balloons | `BurstBalloons.java` | `burst-balloons.html` | done |

## Day 9 (src/day9/, docs/day9/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 121 | Regular Expression Matching | `RegularExpressionMatching.java` | `regular-expression-matching.html` | todo |
| 122 | Maximum Subarray | `MaximumSubarray.java` | `maximum-subarray.html` | todo |
| 123 | Jump Game | `JumpGame.java` | `jump-game.html` | todo |
| 124 | Jump Game II | `JumpGameII.java` | `jump-game-ii.html` | todo |
| 125 | Gas Station | `GasStation.java` | `gas-station.html` | todo |
| 126 | Hand of Straights | `HandOfStraights.java` | `hand-of-straights.html` | todo |
| 127 | Merge Triplets to Form Target Triplet | `MergeTriplets.java` | `merge-triplets-to-form-target-triplet.html` | todo |
| 128 | Partition Labels | `PartitionLabels.java` | `partition-labels.html` | todo |
| 129 | Valid Parenthesis String | `ValidParenthesisString.java` | `valid-parenthesis-string.html` | todo |
| 130 | Insert Interval | `InsertInterval.java` | `insert-interval.html` | todo |
| 131 | Merge Intervals | `MergeIntervals.java` | `merge-intervals.html` | todo |
| 132 | Non Overlapping Intervals | `NonOverlappingIntervals.java` | `non-overlapping-intervals.html` | todo |
| 133 | Meeting Rooms | `MeetingRooms.java` | `meeting-rooms.html` | todo |
| 134 | Meeting Rooms II | `MeetingRoomsII.java` | `meeting-rooms-ii.html` | todo |
| 135 | Minimum Interval to Include Each Query | `MinIntervalIncludeQuery.java` | `minimum-interval-to-include-each-query.html` | todo |

## Day 10 (src/day10/, docs/day10/)

| # | Problem | Java | HTML | Status |
|---|---|---|---|---|
| 136 | Rotate Image | `RotateImage.java` | `rotate-image.html` | todo |
| 137 | Spiral Matrix | `SpiralMatrix.java` | `spiral-matrix.html` | todo |
| 138 | Set Matrix Zeroes | `SetMatrixZeroes.java` | `set-matrix-zeroes.html` | todo |
| 139 | Happy Number | `HappyNumber.java` | `happy-number.html` | todo |
| 140 | Plus One | `PlusOne.java` | `plus-one.html` | todo |
| 141 | Pow(x, n) | `PowXN.java` | `pow-x-n.html` | todo |
| 142 | Multiply Strings | `MultiplyStrings.java` | `multiply-strings.html` | todo |
| 143 | Detect Squares | `DetectSquares.java` | `detect-squares.html` | todo |
| 144 | Single Number | `SingleNumber.java` | `single-number.html` | todo |
| 145 | Number of 1 Bits | `NumberOf1Bits.java` | `number-of-1-bits.html` | todo |
| 146 | Counting Bits | `CountingBits.java` | `counting-bits.html` | todo |
| 147 | Reverse Bits | `ReverseBits.java` | `reverse-bits.html` | todo |
| 148 | Missing Number | `MissingNumber.java` | `missing-number.html` | todo |
| 149 | Sum of Two Integers | `SumOfTwoIntegers.java` | `sum-of-two-integers.html` | todo |
| 150 | Reverse Integer | `ReverseInteger.java` | `reverse-integer.html` | todo |
