public class Recursion {

    public static void printDec(int n){
        if(n == 1){
            System.out.println(1);
            return;
        }
        System.out.print(n + " ");
        printDec(n-1);
    }

    public static void printInc(int n){
        if(n==1){
            System.out.print(1 + " ");
            return ;
        }
        printInc(n-1);
        System.out.print(n + " ");
    }

    public static int fact(int n){
        if(n == 0){
            return 1;
        }
        int fNm1 = fact(n-1);
        int fn = n * fNm1; 
        return fn;
    }

    public static int sumOfN(int n){
        if(n == 1){
            return 1;
        }
        int sumnM1 = sumOfN(n-1);
        int sum = n + sumnM1 ;
        return sum; 
    }

    public static int fib(int n){
        if(n == 0 || n == 1){
            return n;
        }
        int fibNm1 = fib(n-1);
        int fibNm2 = fib(n-2);
        int fibN = fibNm1 + fibNm2;
        return fibN;
    }

    public static boolean isSorted(int arr[] , int i){
        if(i == arr.length-1){
            return true;
        }
        if(arr[i] > arr[i+1]){
            return false;
        }
        return isSorted(arr, i+1);
    }

    public static int firstOccurence(int arr[] , int key , int i){
        if(i == arr.length){
            return -1;
        }
        if(arr[i] == key){
            return i;
        }
        return firstOccurence(arr, key, i+1);
    }

    public static int pow(int x , int n){ // O(n)
        if(n == 0){
            return 1;
        }
        int powNm1 = pow(x, n-1);
        int pow = x*powNm1;
        return pow;
    }

    public static int optimizedPower(int x , int n){
        if(n == 0){
            return 1;
        }
        int halfPower = optimizedPower(x, n/2);
        int halfPowersquare = halfPower * halfPower;

        //n is odd
        if(n % 2 != 0){
            halfPowersquare = halfPowersquare*x;
        }
        return halfPowersquare;
    }

    public static int TilingProblem(int n){
        if(n==0 || n==1){
            return 1;
        }
        return  TilingProblem(n-1) + TilingProblem(n-2);

    }

    public static void RemoveDuplicate(String str , StringBuilder NewString , int index , boolean map[]){
        if(index == str.length()-1){
            System.out.println(NewString);
            return;
        }
        char curr = str.charAt(index);
        if(map[curr - 'a'] == true){
            RemoveDuplicate(str, NewString, index+1, map);
        }
        else{
            map[curr - 'a'] = true;
            RemoveDuplicate(str, NewString.append(curr), index+1, map);
        }
    }

    public static int PairingFriends(int n){
        if(n == 1 || n == 2){
            return n;
        }
        int fNm1 = PairingFriends(n-1); // for single
        int fNm2 = (n-1)*PairingFriends(n-2); // for pair
        int fN = fNm1 + fNm2;
        return fN;
    }

    public static void BinaryPrint(int n , int LastPlace , String str){
        if(n == 0){
            System.out.println(str);
            return;
        }

        BinaryPrint(n-1,  0, str+"0");
        if(LastPlace == 0){
            BinaryPrint(n-1 , 1, str+"1");
        }
    }
    public static void main(String arg[]){
        // int arr[] = {4 , 8 , 3 , 6 , 1};
        System.out.println(TilingProblem(6));
    }
}
