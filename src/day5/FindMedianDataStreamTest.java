package day5;

import testutil.Assert;

public class FindMedianDataStreamTest {
    public static void main(String[] args) {
        basicSequence();
        descendingInput();
        System.out.println("FindMedianDataStreamTest: all assertions passed");
    }

    static void basicSequence() {
        FindMedianDataStream stream = new FindMedianDataStream();
        stream.addNum(1);
        Assert.equals(1.0, stream.findMedian(), "single value is its own median");
        stream.addNum(2);
        Assert.equals(1.5, stream.findMedian(), "even count averages the two middle values");
        stream.addNum(3);
        Assert.equals(2.0, stream.findMedian(), "odd count takes the middle value");
    }

    static void descendingInput() {
        // Values arriving in reverse order still land in the correct heaps,
        // because every insert is routed through `small` first.
        FindMedianDataStream stream = new FindMedianDataStream();
        stream.addNum(5);
        stream.addNum(4);
        stream.addNum(3);
        stream.addNum(2);
        stream.addNum(1);
        Assert.equals(3.0, stream.findMedian(), "median of 1..5 regardless of arrival order");
    }
}
