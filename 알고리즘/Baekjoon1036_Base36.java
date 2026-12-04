import java.io.*;
import java.math.BigInteger;
import java.util.*;

public class Baekjoon1036_Base36 {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(br.readLine());
		String[] strs = new String[n];
		for (int i = 0; i < n; i++) {
			strs[i] = br.readLine();
		}
		BigInteger[] plus = new BigInteger[36];
		Arrays.fill(plus, BigInteger.ZERO);
		int k = Integer.parseInt(br.readLine());
		BigInteger sum = BigInteger.ZERO;
		for (String str : strs) {
			BigInteger mul = BigInteger.ONE;
			for (int i = str.length() - 1; i >= 0; i--) {
				char c = str.charAt(i);
				int tmp = ('0' <= c && c <= '9') ? (c - '0') : (c - 'A' + 10);
				plus[tmp] = plus[tmp].add(BigInteger.valueOf(35 - tmp).multiply(mul));
				sum = sum.add(BigInteger.valueOf(tmp).multiply(mul));
				mul = mul.multiply(BigInteger.valueOf(36));
			}
		}
		Arrays.sort(plus);
		for (int i = 0; i < k; i++) {
			sum = sum.add(plus[35 - i]);
		}
		System.out.println(sum.toString(36).toUpperCase());
	}
}
