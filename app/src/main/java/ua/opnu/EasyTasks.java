package ua.opnu;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EasyTasks {

    public static void main(String[] args) {
        EasyTasks tasks = new EasyTasks();

        System.out.println("1) doubling: " + tasks.doubling(List.of(6, 8, 6, 8, -1)));
        System.out.println("2) square: " + tasks.square(List.of(6, 8, -6, -8, 1)));
        System.out.println("3) moreY: " + tasks.moreY(List.of("hello", "there")));
        System.out.println("4) noNeg: " + tasks.noNeg(List.of(-3, -3, 3, 3)));
        System.out.println("5) no9: " + tasks.no9(List.of(9, 19, 29, 3)));
        System.out.println("6) noZ: " + tasks.noZ(List.of("hello", "howz", "are", "youz")));
        System.out.println("7) refinedStrings: " + tasks.refinedStrings(List.of("aa", "c", "aa", "bbb")));
        System.out.println("8) flatten: " + tasks.flatten(List.of("John Wick", "John Snow", "AlexMurphy")));
    }

    public List<Integer> doubling(List<Integer> nums) {
        return nums.stream()
                .map(n -> n * 2)
                .toList();
    }

    public List<Integer> square(List<Integer> nums) {
        return nums.stream()
                .map(n -> n * n)
                .toList();
    }

    public List<String> moreY(List<String> strings) {
        return strings.stream()
                .map(s -> "y" + s + "y")
                .toList();
    }

    public List<Integer> noNeg(List<Integer> nums) {
        return nums.stream()
                .filter(n -> n >= 0)
                .toList();
    }

    public List<Integer> no9(List<Integer> nums) {
        // остача від ділення на 10 дає останню цифру числа
        return nums.stream()
                .filter(n -> Math.abs(n % 10) != 9)
                .toList();
    }

    public List<String> noZ(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.contains("z"))
                .toList();
    }

    public List<String> refinedStrings(List<String> strings) {
        return strings.stream()
                .distinct()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .toList();
    }

    public List<String> flatten(List<String> strings) {
        return strings.stream()
                .flatMap(s -> Arrays.stream(s.split(" ")))
                .toList();
    }

}
