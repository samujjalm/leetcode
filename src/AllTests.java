import day1.BestTimeToBuySellStockTest;
import day1.CharacterReplacementTest;
import day1.ContainsDuplicateTest;
import day1.EncodeDecodeStringsTest;
import day1.GroupAnagramsTest;
import day1.LongestConsecutiveSequenceTest;
import day1.MinWindowSubstringTest;
import day1.MostWaterTest;
import day1.ProductOfArrayTest;
import day1.ThreeSumTest;
import day1.TopKFrequentTest;
import day1.TrappingRainWaterTest;
import day1.TwoSumIITest;
import day1.TwoSumTest;
import day1.ValidAnagramTest;
import day1.ValidPalindromeTest;
import day1.ValidSudokuTest;
import day2.BinarySearchTest;
import day2.CarFleetTest;
import day2.DailyTemperaturesTest;
import day2.EvaluateRPNTest;
import day2.GenerateParenthesesTest;
import day2.KokoEatingBananasTest;
import day2.LargestRectangleInHistogramTest;
import day2.LongestSubstringWithoutRepeatingTest;
import day2.MinStackTest;
import day2.PermutationInStringTest;
import day2.Search2DMatrixTest;
import day2.SlidingWindowMaximumTest;
import day2.ValidParenthesesTest;
import day3.AddTwoNumbersTest;
import day3.CopyListWithRandomPointerTest;
import day3.FindMinRotatedSortedArrayTest;
import day3.FindTheDuplicateNumberTest;
import day3.LRUCacheTest;
import day3.LinkedListCycleTest;
import day3.MedianOfTwoSortedArraysTest;
import day3.MergeKSortedListsTest;
import day3.MergeTwoSortedListsTest;
import day3.RemoveNthNodeFromEndTest;
import day3.ReorderListTest;
import day3.ReverseLinkedListTest;
import day3.ReverseNodesInKGroupTest;
import day3.SearchRotatedSortedArrayTest;
import day3.TimeBasedKeyValueStoreTest;
import day4.BalancedBinaryTreeTest;
import day4.BinaryTreeLevelOrderTest;
import day4.BinaryTreeMaxPathSumTest;
import day4.BinaryTreeRightSideViewTest;
import day4.ConstructBinaryTreeTest;
import day4.CountGoodNodesTest;
import day4.DiameterOfBinaryTreeTest;
import day4.InvertBinaryTreeTest;
import day4.KthSmallestInBSTTest;
import day4.LowestCommonAncestorBSTTest;
import day4.MaxDepthBinaryTreeTest;
import day4.SameTreeTest;
import day4.SerializeDeserializeBTTest;
import day4.SubtreeOfAnotherTreeTest;
import day4.ValidateBSTTest;
import day5.AddSearchWordsTest;
import day5.CombinationSumIITest;
import day5.CombinationSumTest;
import day5.DesignTwitterTest;
import day5.FindMedianDataStreamTest;
import day5.ImplementTrieTest;
import day5.KClosestPointsTest;
import day5.KthLargestInArrayTest;
import day5.KthLargestInStreamTest;
import day5.LastStoneWeightTest;
import day5.PermutationsTest;
import day5.SubsetsIITest;
import day5.SubsetsTest;
import day5.TaskSchedulerTest;
import day5.WordSearchIITest;
import day6.CloneGraphTest;
import day6.CourseScheduleIITest;
import day6.CourseScheduleTest;
import day6.GraphValidTreeTest;
import day6.LetterCombinationsTest;
import day6.MaxAreaOfIslandTest;
import day6.NQueensTest;
import day6.NumberOfConnectedComponentsTest;
import day6.NumberOfIslandsTest;
import day6.PacificAtlanticWaterFlowTest;
import day6.PalindromePartitioningTest;
import day6.RottingOrangesTest;
import day6.SurroundedRegionsTest;
import day6.WallsAndGatesTest;
import day6.WordSearchTest;

import day7.AlienDictionaryTest;
import day7.CheapestFlightsKStopsTest;
import day7.ClimbingStairsTest;
import day7.DecodeWaysTest;
import day7.HouseRobberIITest;
import day7.HouseRobberTest;
import day7.LongestPalindromicSubstringTest;
import day7.MinCostClimbingStairsTest;
import day7.MinCostConnectPointsTest;
import day7.NetworkDelayTimeTest;
import day7.PalindromicSubstringsTest;
import day7.ReconstructItineraryTest;
import day7.RedundantConnectionTest;
import day7.SwimInRisingWaterTest;
import day7.WordLadderTest;

import day8.BestTimeBuySellCooldownTest;
import day8.BurstBalloonsTest;
import day8.CoinChangeIITest;
import day8.CoinChangeTest;
import day8.DistinctSubsequencesTest;
import day8.EditDistanceTest;
import day8.InterleavingStringTest;
import day8.LongestCommonSubsequenceTest;
import day8.LongestIncreasingPathMatrixTest;
import day8.LongestIncreasingSubsequenceTest;
import day8.MaxProductSubarrayTest;
import day8.PartitionEqualSubsetSumTest;
import day8.TargetSumTest;
import day8.UniquePathsTest;
import day8.WordBreakTest;

import day9.GasStationTest;
import day9.HandOfStraightsTest;
import day9.InsertIntervalTest;
import day9.JumpGameIITest;
import day9.JumpGameTest;
import day9.MaximumSubarrayTest;
import day9.MeetingRoomsIITest;
import day9.MeetingRoomsTest;
import day9.MergeIntervalsTest;
import day9.MergeTripletsTest;
import day9.MinIntervalIncludeQueryTest;
import day9.NonOverlappingIntervalsTest;
import day9.PartitionLabelsTest;
import day9.RegularExpressionMatchingTest;
import day9.ValidParenthesisStringTest;

import day10.CountingBitsTest;
import day10.DetectSquaresTest;
import day10.HappyNumberTest;
import day10.MissingNumberTest;
import day10.MultiplyStringsTest;
import day10.NumberOf1BitsTest;
import day10.PlusOneTest;
import day10.PowXNTest;
import day10.ReverseBitsTest;
import day10.ReverseIntegerTest;
import day10.RotateImageTest;
import day10.SetMatrixZeroesTest;
import day10.SingleNumberTest;
import day10.SpiralMatrixTest;
import day10.SumOfTwoIntegersTest;

public class AllTests {
    private static int failed = 0;

    public static void main(String[] args) {
        // Day 1
        run("ContainsDuplicateTest", ContainsDuplicateTest::main);
        run("ValidAnagramTest", ValidAnagramTest::main);
        run("TwoSumTest", TwoSumTest::main);
        run("GroupAnagramsTest", GroupAnagramsTest::main);
        run("TopKFrequentTest", TopKFrequentTest::main);
        run("ProductOfArrayTest", ProductOfArrayTest::main);
        run("ValidSudokuTest", ValidSudokuTest::main);
        run("EncodeDecodeStringsTest", EncodeDecodeStringsTest::main);
        run("LongestConsecutiveSequenceTest", LongestConsecutiveSequenceTest::main);
        run("ValidPalindromeTest", ValidPalindromeTest::main);
        run("TwoSumIITest", TwoSumIITest::main);
        run("ThreeSumTest", ThreeSumTest::main);
        run("MostWaterTest", MostWaterTest::main);
        run("TrappingRainWaterTest", TrappingRainWaterTest::main);
        run("BestTimeToBuySellStockTest", BestTimeToBuySellStockTest::main);

        // Day 2
        run("LongestSubstringWithoutRepeatingTest", LongestSubstringWithoutRepeatingTest::main);
        run("CharacterReplacementTest", CharacterReplacementTest::main);
        run("PermutationInStringTest", PermutationInStringTest::main);
        run("MinWindowSubstringTest", MinWindowSubstringTest::main);
        run("SlidingWindowMaximumTest", SlidingWindowMaximumTest::main);
        run("ValidParenthesesTest", ValidParenthesesTest::main);
        run("MinStackTest", MinStackTest::main);
        run("EvaluateRPNTest", EvaluateRPNTest::main);
        run("GenerateParenthesesTest", GenerateParenthesesTest::main);
        run("DailyTemperaturesTest", DailyTemperaturesTest::main);
        run("CarFleetTest", CarFleetTest::main);
        run("LargestRectangleInHistogramTest", LargestRectangleInHistogramTest::main);
        run("BinarySearchTest", BinarySearchTest::main);
        run("Search2DMatrixTest", Search2DMatrixTest::main);
        run("KokoEatingBananasTest", KokoEatingBananasTest::main);

        // Day 3
        run("FindMinRotatedSortedArrayTest", FindMinRotatedSortedArrayTest::main);
        run("SearchRotatedSortedArrayTest", SearchRotatedSortedArrayTest::main);
        run("TimeBasedKeyValueStoreTest", TimeBasedKeyValueStoreTest::main);
        run("MedianOfTwoSortedArraysTest", MedianOfTwoSortedArraysTest::main);
        run("ReverseLinkedListTest", ReverseLinkedListTest::main);
        run("MergeTwoSortedListsTest", MergeTwoSortedListsTest::main);
        run("ReorderListTest", ReorderListTest::main);
        run("RemoveNthNodeFromEndTest", RemoveNthNodeFromEndTest::main);
        run("CopyListWithRandomPointerTest", CopyListWithRandomPointerTest::main);
        run("AddTwoNumbersTest", AddTwoNumbersTest::main);
        run("LinkedListCycleTest", LinkedListCycleTest::main);
        run("FindTheDuplicateNumberTest", FindTheDuplicateNumberTest::main);
        run("LRUCacheTest", LRUCacheTest::main);
        run("MergeKSortedListsTest", MergeKSortedListsTest::main);
        run("ReverseNodesInKGroupTest", ReverseNodesInKGroupTest::main);

        // Day 4
        run("InvertBinaryTreeTest", InvertBinaryTreeTest::main);
        run("MaxDepthBinaryTreeTest", MaxDepthBinaryTreeTest::main);
        run("DiameterOfBinaryTreeTest", DiameterOfBinaryTreeTest::main);
        run("BalancedBinaryTreeTest", BalancedBinaryTreeTest::main);
        run("SameTreeTest", SameTreeTest::main);
        run("SubtreeOfAnotherTreeTest", SubtreeOfAnotherTreeTest::main);
        run("LowestCommonAncestorBSTTest", LowestCommonAncestorBSTTest::main);
        run("BinaryTreeLevelOrderTest", BinaryTreeLevelOrderTest::main);
        run("BinaryTreeRightSideViewTest", BinaryTreeRightSideViewTest::main);
        run("CountGoodNodesTest", CountGoodNodesTest::main);
        run("ValidateBSTTest", ValidateBSTTest::main);
        run("KthSmallestInBSTTest", KthSmallestInBSTTest::main);
        run("ConstructBinaryTreeTest", ConstructBinaryTreeTest::main);
        run("BinaryTreeMaxPathSumTest", BinaryTreeMaxPathSumTest::main);
        run("SerializeDeserializeBTTest", SerializeDeserializeBTTest::main);

        // Day 5
        run("ImplementTrieTest", ImplementTrieTest::main);
        run("AddSearchWordsTest", AddSearchWordsTest::main);
        run("WordSearchIITest", WordSearchIITest::main);
        run("KthLargestInStreamTest", KthLargestInStreamTest::main);
        run("LastStoneWeightTest", LastStoneWeightTest::main);
        run("KClosestPointsTest", KClosestPointsTest::main);
        run("KthLargestInArrayTest", KthLargestInArrayTest::main);
        run("TaskSchedulerTest", TaskSchedulerTest::main);
        run("DesignTwitterTest", DesignTwitterTest::main);
        run("FindMedianDataStreamTest", FindMedianDataStreamTest::main);
        run("SubsetsTest", SubsetsTest::main);
        run("CombinationSumTest", CombinationSumTest::main);
        run("CombinationSumIITest", CombinationSumIITest::main);
        run("PermutationsTest", PermutationsTest::main);
        run("SubsetsIITest", SubsetsIITest::main);

        // Day 6
        run("WordSearchTest", WordSearchTest::main);
        run("PalindromePartitioningTest", PalindromePartitioningTest::main);
        run("LetterCombinationsTest", LetterCombinationsTest::main);
        run("NQueensTest", NQueensTest::main);
        run("NumberOfIslandsTest", NumberOfIslandsTest::main);
        run("MaxAreaOfIslandTest", MaxAreaOfIslandTest::main);
        run("CloneGraphTest", CloneGraphTest::main);
        run("WallsAndGatesTest", WallsAndGatesTest::main);
        run("RottingOrangesTest", RottingOrangesTest::main);
        run("PacificAtlanticWaterFlowTest", PacificAtlanticWaterFlowTest::main);
        run("SurroundedRegionsTest", SurroundedRegionsTest::main);
        run("CourseScheduleTest", CourseScheduleTest::main);
        run("CourseScheduleIITest", CourseScheduleIITest::main);
        run("GraphValidTreeTest", GraphValidTreeTest::main);
        run("NumberOfConnectedComponentsTest", NumberOfConnectedComponentsTest::main);

        // Day 7
        run("RedundantConnectionTest", RedundantConnectionTest::main);
        run("WordLadderTest", WordLadderTest::main);
        run("NetworkDelayTimeTest", NetworkDelayTimeTest::main);
        run("ReconstructItineraryTest", ReconstructItineraryTest::main);
        run("MinCostConnectPointsTest", MinCostConnectPointsTest::main);
        run("SwimInRisingWaterTest", SwimInRisingWaterTest::main);
        run("AlienDictionaryTest", AlienDictionaryTest::main);
        run("CheapestFlightsKStopsTest", CheapestFlightsKStopsTest::main);
        run("ClimbingStairsTest", ClimbingStairsTest::main);
        run("MinCostClimbingStairsTest", MinCostClimbingStairsTest::main);
        run("HouseRobberTest", HouseRobberTest::main);
        run("HouseRobberIITest", HouseRobberIITest::main);
        run("LongestPalindromicSubstringTest", LongestPalindromicSubstringTest::main);
        run("PalindromicSubstringsTest", PalindromicSubstringsTest::main);
        run("DecodeWaysTest", DecodeWaysTest::main);

        // Day 8
        run("CoinChangeTest", CoinChangeTest::main);
        run("MaxProductSubarrayTest", MaxProductSubarrayTest::main);
        run("WordBreakTest", WordBreakTest::main);
        run("LongestIncreasingSubsequenceTest", LongestIncreasingSubsequenceTest::main);
        run("PartitionEqualSubsetSumTest", PartitionEqualSubsetSumTest::main);
        run("UniquePathsTest", UniquePathsTest::main);
        run("LongestCommonSubsequenceTest", LongestCommonSubsequenceTest::main);
        run("BestTimeBuySellCooldownTest", BestTimeBuySellCooldownTest::main);
        run("CoinChangeIITest", CoinChangeIITest::main);
        run("TargetSumTest", TargetSumTest::main);
        run("InterleavingStringTest", InterleavingStringTest::main);
        run("LongestIncreasingPathMatrixTest", LongestIncreasingPathMatrixTest::main);
        run("DistinctSubsequencesTest", DistinctSubsequencesTest::main);
        run("EditDistanceTest", EditDistanceTest::main);
        run("BurstBalloonsTest", BurstBalloonsTest::main);

        // Day 9
        run("RegularExpressionMatchingTest", RegularExpressionMatchingTest::main);
        run("MaximumSubarrayTest", MaximumSubarrayTest::main);
        run("JumpGameTest", JumpGameTest::main);
        run("JumpGameIITest", JumpGameIITest::main);
        run("GasStationTest", GasStationTest::main);
        run("HandOfStraightsTest", HandOfStraightsTest::main);
        run("MergeTripletsTest", MergeTripletsTest::main);
        run("PartitionLabelsTest", PartitionLabelsTest::main);
        run("ValidParenthesisStringTest", ValidParenthesisStringTest::main);
        run("InsertIntervalTest", InsertIntervalTest::main);
        run("MergeIntervalsTest", MergeIntervalsTest::main);
        run("NonOverlappingIntervalsTest", NonOverlappingIntervalsTest::main);
        run("MeetingRoomsTest", MeetingRoomsTest::main);
        run("MeetingRoomsIITest", MeetingRoomsIITest::main);
        run("MinIntervalIncludeQueryTest", MinIntervalIncludeQueryTest::main);

        // Day 10
        run("RotateImageTest", RotateImageTest::main);
        run("SpiralMatrixTest", SpiralMatrixTest::main);
        run("SetMatrixZeroesTest", SetMatrixZeroesTest::main);
        run("HappyNumberTest", HappyNumberTest::main);
        run("PlusOneTest", PlusOneTest::main);
        run("PowXNTest", PowXNTest::main);
        run("MultiplyStringsTest", MultiplyStringsTest::main);
        run("DetectSquaresTest", DetectSquaresTest::main);
        run("SingleNumberTest", SingleNumberTest::main);
        run("NumberOf1BitsTest", NumberOf1BitsTest::main);
        run("CountingBitsTest", CountingBitsTest::main);
        run("ReverseBitsTest", ReverseBitsTest::main);
        run("MissingNumberTest", MissingNumberTest::main);
        run("SumOfTwoIntegersTest", SumOfTwoIntegersTest::main);
        run("ReverseIntegerTest", ReverseIntegerTest::main);

        System.out.println(failed == 0 ? "ALL TESTS PASSED" : failed + " TEST(S) FAILED");
    }

    private interface TestMain {
        void run(String[] args);
    }

    private static void run(String name, TestMain t) {
        try {
            t.run(new String[0]);
        } catch (Throwable e) {
            failed++;
            System.out.println(name + " FAILED: " + e.getMessage());
        }
    }
}
