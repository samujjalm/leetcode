package day2;

import testutil.Assert;

public class MinStackTest {
    public static void main(String[] args) {
        basicSequence();
        System.out.println("MinStackTest: all assertions passed");
    }

    static void basicSequence() {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        Assert.equals(-3, minStack.getMin(), "min after pushing -2,0,-3");
        minStack.pop();
        Assert.equals(0, minStack.top(), "top after popping -3");
        Assert.equals(-2, minStack.getMin(), "min restored after pop");
    }
}
