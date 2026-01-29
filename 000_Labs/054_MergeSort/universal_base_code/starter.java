/*
 * Author:
 * Date:
 */

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		Random random = new Random();

		System.out.println("How many values would you like?");
		int num = sc.nextInt();

		int[] left = new int[num];
		int[] right = new int[num];

		for (int i = 0; i < num; i++) {
			left[i] = random.nextInt(1, 101);
			right[i] = random.nextInt(1, 101);
		}

		Arrays.sort(left);
		Arrays.sort(right);

		System.out.println("LEFT ARRAY:");
		printArray(left);

		System.out.println("RIGHT ARRAY:");
		printArray(right);

		int[] merged = merge(left, right);

		System.out.println("MERGED ARRAY:");
		printArray(merged);

		sc.close();
	}

	public static int[] merge(int[] left, int[] right) {
		int[] result = new int[left.length + right.length];

		int le = 0;
		int ri = 0;
		int res = 0;

		while (le < left.length && ri < right.length) {
			if (left[le] <= right[ri]) {
				result[res++] = left[le++];
			} else {
				result[res++] = right[ri++];
			}
		}

		while (le < left.length) {
			result[res++] = left[le++];
		}

		while (ri < right.length) {
			result[res++] = right[ri++];
		}

		return result;
	}

	public static void printArray(int[] arr) {
		for (int val : arr) {
			System.out.print(val + " ");
		}
		System.out.println();
	}
}