public class ArrayUtil {

	public static void main(String[] args) {

		// 1
		int[] a = {1, -5, 6, -4, 9, 0};
		printPositive(a);

		// 2
		short[] b = {2, 5, 7};
		reverseShort(b);

		// 3
		long[] c = {10, 25, 7, 45, 12};
		maxLong(c);

		// 4
		float[] d = {2.5f, 1.2f, 5.7f, 0.5f};
		minFloat(d);

		// 5
		int[] copy = new int[a.length];
		copyArray(a, copy);
		for (int i = 0; i < copy.length; i++) {
			System.out.println(copy[i]);
		}

		// 6
		int[] arr1 = {1, 5, 6, 4, 7};
		int[] arr2 = {7, 4, 2, 3, 5};
		int[] arr3 = sumArrays(arr1, arr2);
		for (int i = 0; i < arr3.length; i++) {
			System.out.println(arr3[i]);
		}

		// 7
		int[] cntArr = {1, 5, 6, 4, 5};
		System.out.println(countNumber(cntArr, 5));

		// 8
		int[] tripArr = {1, 5, 6, 4};
		printTriples(tripArr);

		// 9
		int[] descArr = {1, 5, 6, 4, 9, 7};
		sortDescending(descArr);
		for (int i = 0; i < descArr.length; i++) {
			System.out.println(descArr[i]);
		}

		// 10
		int[] evArr = {1, 5, 6, 4, 9, 7, 1};
		evenFirst(evArr);
		for (int i = 0; i < evArr.length; i++) {
			System.out.println(evArr[i]);
		}

		// 11
		double[] zArr = {1, 0, 6, 4, 9, 0, 0};
		double[] noZero = removeZeros(zArr);
		for (int i = 0; i < noZero.length; i++) {
			System.out.println(noZero[i]);
		}

		// 12
		int[] seq = {1, 5, 6, 4, 9, 0, 4, 7, 7, 9, 1};
		longestIncreasing(seq);

		// 13
		int[] bin = {1, 1, 0, 0, 1, 1};
		System.out.println(binaryToDecimal(bin));

		// 14
		int[][] mat = {
			{1, 2, 3},
			{4, 5, 6},
			{7, 8, 9}
		};
		printAboveDiagonal(mat);

		// 15
		transposeMatrix(mat);
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++) {
				System.out.println(mat[i][j]);
			}
		}

		// 16
		int[][] mat2 = {
			{1, -1, 0, 0},
			{2, -2, 1, -1},
			{9, 7, 1, -17}
		};
		checkRows(mat2);
	}

	/*
	  Գրել method, որը տպում է int[] n array-ի դրական տարրերը․
	 */
	public static void printPositive(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 0) {
				System.out.println(arr[i]);
			}
		}
	}

	/*
	 Գրել method, որը տպում է short[] s array-ի էլեմենտները հակառակ
	 հերթականությամբ
	 Օրինակ՝ ( 257 -> 752)․
	 */
	public static void reverseShort(short[] arr) {
		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.println(arr[i]);
		}
	}

	/*
	  Գրել method, որը գտնում և տպում է long[] l array-ի ամենամեծ տարրը․
	 */
	public static void maxLong(long[] arr) {
		long m = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] > m) {
				m = arr[i];
			}
		}
		System.out.println(m);
	}

	/*
	  Գրել method, որը գտնում և տպում է float[] f array-ի ամենափոքր տարրը․
	 */
	public static void minFloat(float[] arr) {
		float m = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < m) {
				m = arr[i];
			}
		}
		System.out.println(m);
	}

	/*
	  Գրել method, որը int[] n array-ի էլեմենտները և տեղափոխում int[] m array-ի մեջ։
	 */
	public static void copyArray(int[] src, int[] dst) {
		for (int i = 0; i < src.length; i++) {
			dst[i] = src[i];
		}
	}

	/*
	  Գրել method, որը ստեղծում է երկու նույն չափը ունեցող array-ներ գումարում է array
	  -ի համապատասխան էլեմենտները և գրում երրորդ array-ի մեջ։
	 */
	public static int[] sumArrays(int[] x, int[] y) {
		int[] z = new int[x.length];
		for (int i = 0; i < x.length; i++) {
			z[i] = x[i] + y[i];
		}
		return z;
	}

	/*
	 Գրել method, որը հաշվում է թե քանի անգամ է k թիվը հանդիպել array-ի
	 Էլեմենտների մեջ։
	 */
	public static int countNumber(int[] arr, int k) {
		int c = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == k) {
				c++;
			}
		}
		return c;
	}

	/*
	  Գրել method, որը տպում է բոլոր չկրկնվող եռյակները array -ի։ Եռյակներում թվերի
	  դասավորությունը էական չէ:
	 */
	public static void printTriples(int[] arr) {
		for (int i = 0; i < arr.length - 2; i++) {
			for (int j = i + 1; j < arr.length - 1; j++) {
				for (int k = j + 1; k < arr.length; k++) {
					System.out.println("{" + arr[i] + ", " + arr[j] + ", " + arr[k] + "}");
				}
			}
		}
	}

	/*
	  Դասավորել տրված թվերի հաջորդականության անդամները նվազման կարգով:
	 */
	public static void sortDescending(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] < arr[j]) {
					int t = arr[i];
					arr[i] = arr[j];
					arr[j] = t;
				}
			}
		}
	}

	/*
	  Դասավորել տրված ամբողջ թվերի հաջորդականության անդամներն անյպես, որ
	  վերջում լինեն կենտերը:
	 */
	public static void evenFirst(int[] arr) {
		int[] res = new int[arr.length];
		int pos = 0;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 == 0) {
				res[pos++] = arr[i];
			}
		}
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] % 2 != 0) {
				res[pos++] = arr[i];
			}
		}
		for (int i = 0; i < arr.length; i++) {
			arr[i] = res[i];
		}
	}

	/*
	  Տրված իրական թվերի հաջորդականությունից հեռացնել բոլոր զրոները։
	 */
	public static double[] removeZeros(double[] arr) {
		int n = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				n++;
			}
		}

		double[] res = new double[n];
		int idx = 0;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {
				res[idx++] = arr[i];
			}
		}
		return res;
	}

	/*
	 Տպել տրված թվերի հաջորդականության ամենաերկար աճող
	 ենթահաջորդականությունը:
	 */
	public static void longestIncreasing(int[] arr) {
		if (arr.length == 0) {
			return;
		}

		int bestLen = 1;
		int curLen = 1;
		int curStart = 0;
		int bestStart = 0;

		for (int i = 1; i < arr.length; i++) {
			if (arr[i] >= arr[i - 1]) {
				curLen++;
			} else {
				curLen = 1;
				curStart = i;
			}

			if (curLen > bestLen) {
				bestLen = curLen;
				bestStart = curStart;
			}
		}

		for (int i = bestStart; i < bestStart + bestLen; i++) {
			System.out.println(arr[i]);
		}
	}

	/*
	  Ներածել n բնական թիվը 2-ական տեսքով՝ ստանալով 0-ներից ու 1-երից կազմված
	  զանգված և արտածել n թվի 10-ական ներկայացումը:
	 */
	public static int binaryToDecimal(int[] arr) {
		int res = 0;
		for (int i = 0; i < arr.length; i++) {
			res = res * 2 + arr[i];
		}
		return res;
	}

	/*
	  Տպել տրված մատրիցի գլխավորա անկյունագծից վերև բոլոր տարերը:
	 */
	public static void printAboveDiagonal(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			for (int j = i + 1; j < m[i].length; j++) {
				System.out.println(m[i][j]);
			}
		}
	}

	/*
	 Շրջել տրված ամբողջ թվերի քառակուսային մատրիցը գլխավոր անկյունագծի
	 նկատմամբ:
	 */
	public static void transposeMatrix(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			for (int j = i + 1; j < m.length; j++) {
				int t = m[i][j];
				m[i][j] = m[j][i];
				m[j][i] = t;
			}
		}
	}

	/*
	  Տրված բնական թվերի քառակուսային մատրիցի համար արտածել YES, եթե նրա
	  բոլոր տողերի տարրերի գումարը զույգ է։ NO հակառակ դեպքում։
	 */
	public static void checkRows(int[][] m) {
		for (int i = 0; i < m.length; i++) {
			int s = 0;
			for (int j = 0; j < m[i].length; j++) {
				s += m[i][j];
			}
			if (s % 2 != 0) {
				System.out.println("NO");
				return;
			}
		}
		System.out.println("YES");
	}
}
