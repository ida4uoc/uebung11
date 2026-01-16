package h3;

public class H3_Main {
    public static void main(String[] args) {
        int[] x = {9,1,7,5,88};
        int[] y = mergeSort(x);
        int i = 0;
        while(i<y.length){
            System.out.print(y[i]);
            i = i + 1;
        }
    }
    public static int[] mergeSort(int[] a){
        if(a.length <= 1){
            return a;
        } else{
            int mid = a.length/2;
            int[] links = new int[mid];
            int[] rechts = new int[a.length - mid];

            for(int i =0; i<mid;i++){
                links[i] = a[i];
            }
            for(int i =0; i<a.length-mid;i++){
                rechts[i] = a[mid + i];
            }
            links = mergeSort(links);
            rechts = mergeSort(rechts);

            return merge(a,links,rechts);
        }
    }

    public static int[] merge(int[] a,int[] l,int[] r){
        int k = 0;
        int i = 0;
        int j = 0;

        while(i<l.length && j<r.length){
            if(l[i] < r[j]){
                a[k] = l[i];
                i ++;
                k++;

            } else{
                a[k] = r[j];
                j ++;
                k++;

            }
        }
        while(i<l.length){
            a[k] = l[i];
            i ++;
            k++;
        }
        while(j<r.length){
            a[k] = r[j];
            j ++;
            k++;
        }
        return a;

    }
}