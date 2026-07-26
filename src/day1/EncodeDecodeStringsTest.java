package day1;

import java.util.Arrays;
import java.util.List;

import testutil.Assert;

public class EncodeDecodeStringsTest {
    public static void main(String[] args) {
        roundTrip();
        roundTripWithDelimiterInsideString();
        System.out.println("EncodeDecodeStringsTest: all assertions passed");
    }

    static void roundTrip() {
        EncodeDecodeStrings codec = new EncodeDecodeStrings();
        List<String> original = Arrays.asList("neet", "code", "love", "you");
        String encoded = codec.encode(original);
        Assert.equals(original, codec.decode(encoded), "decode(encode(x)) should equal x");
    }

    static void roundTripWithDelimiterInsideString() {
        EncodeDecodeStrings codec = new EncodeDecodeStrings();
        List<String> original = Arrays.asList("a#b", "c", "");
        String encoded = codec.encode(original);
        Assert.equals(original, codec.decode(encoded), "'#' inside a string must not break decoding");
    }
}
