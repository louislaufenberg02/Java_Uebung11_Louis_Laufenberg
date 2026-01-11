package h3;
//import java.util.Arrays;

public class H3_main {
	public static void main(String[] args) {
//		int[] a = {2, 5, 3, 7, 8, 1, 3};
//		System.out.println(Arrays.toString(mergeSort(a)));
	}
	
	public static int[] mergeSort(int[] a) {
		//Auschlussbedingung
		if(a.length <= 1) return a;
		//Array aufteilen(rechte Seite wird größer)
		int mid = a.length / 2;
		int[] links = new int[mid];
		int[] rechts = new int[a.length - mid];
		//Werte von a an links und rechts zuteilen
		for(int i = 0; i < links.length; i++) {
			links[i] = a[i];
		}	
		for(int i = 0; i < rechts.length; i++) {
			rechts[i] = a[i + mid];
		}
		//Rekursion
		links = mergeSort(links);
		rechts = mergeSort(rechts);
		return merge(links,rechts);
	}
	
	public static int[] merge(int[] links, int[] rechts) {
		int[] merged = new int[links.length + rechts.length];
		//Hilfsvariablen
		int i = 0, j = 0, k = 0;
		//Mergesort mit Abschluss bei links oder rechts komplett einsortiert
		while(i < links.length && j < rechts.length) {
			if(links[i] <= rechts[j]) {
				merged[k] = links[i];
				i++;
				k++;
			}
			else {
				merged[k] = rechts[j];
				j++;
				k++;
			}
		}
		//Die andere Seite noch aufteilen
		while(i < links.length) { 
			merged[k] = links[i];
			i++;
			k++;
		}
		while(j < rechts.length) { 
			merged[k] = rechts[j];
			j++;
			k++;
		}
		return merged;
	}
}

