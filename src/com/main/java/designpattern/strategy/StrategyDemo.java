package com.main.java.designpattern.strategy;

interface SortStrategy {
	void sort(int[] a);
}

class QuickSort implements SortStrategy {
	public void sort(int[] a) {
		System.out.println("QuickSort");
	}
}

class MergeSort implements SortStrategy {
	public void sort(int[] a) {
		System.out.println("MergeSort");
	}
}

class Sorter {
	private SortStrategy strategy;

	public Sorter(SortStrategy s) {
		this.strategy = s;
	}

	public void setStrategy(SortStrategy s) {
		this.strategy = s;
	}

	public void doSort(int[] a) {
		strategy.sort(a);
	}
}

public class StrategyDemo {
	public static void main(String[] args) {
		Sorter s = new Sorter(new QuickSort());
		s.doSort(new int[] { 3, 1, 2 });
		s.setStrategy(new MergeSort());
		s.doSort(new int[] { 3, 1, 2 });
	}
}
