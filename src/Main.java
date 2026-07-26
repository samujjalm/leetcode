import day1.GroupAnagrams;
import day1.TwoSum;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

//    Arrays.stream(Objects.requireNonNull(TwoSum.twoSum(new int[]{2, 7, 11, 15}, 9))).forEach(System.out::println);
    GroupAnagrams.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}).forEach(System.out::println);
}
