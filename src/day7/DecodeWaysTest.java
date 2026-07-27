package day7;

import testutil.Assert;

public class DecodeWaysTest {
    public static void main(String[] args) {
        basicCases();
        leadingZero();
        unpairableZero();
        zeroThatMustPair();
        System.out.println("DecodeWaysTest: all assertions passed");
    }

    static void basicCases() {
        Assert.equals(2, DecodeWays.numDecodings("12"), "\"AB\" or \"L\"");
        Assert.equals(3, DecodeWays.numDecodings("226"), "\"BZ\", \"VF\", \"BBF\"");
    }

    static void leadingZero() {
        Assert.equals(0, DecodeWays.numDecodings("06"), "no letter maps to a leading 0");
    }

    static void unpairableZero() {
        // "30" is undecodable: 0 can't stand alone and 30 exceeds 26.
        Assert.equals(0, DecodeWays.numDecodings("30"), "0 cannot stand alone and 30 > 26");
    }

    static void zeroThatMustPair() {
        Assert.equals(1, DecodeWays.numDecodings("10"), "only \"J\" (10) works — 1 then 0 is invalid");
    }
}
