import java.util.HashSet;
import java.util.Scanner;
public class miniPrj {
    // Nhom 1
    public static void twoSum(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] + arr[j] == target) {
                    System.out.printf("Cap so %d va %d co tong bang %d\n", arr[i], arr[j], target);
                }
            }
        }
    }

    public static int[] moveZero(int[] arr) {
        for (int i = 0; i < arr.length; i ++) {
            for (int j = 0; j < arr.length - 1 - i; j ++) {
                if (arr[j] == 0) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        return arr;
    }

    public static void printArr(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

// nhom 2
    public static boolean isPalin(String s) {
        boolean isPalin = true;

        String temp = s.replaceAll("[^a-zA-Z]", "").toLowerCase();
        int pivot = temp.length()/2;
        int lenI = temp.length()-1;

        for (int i = 0; i < pivot; i++) {
            if (temp.charAt(i) != temp.charAt(lenI)){
                return isPalin = false;
            }
            lenI--;
        }
        return isPalin;
    }

    public static String reverseWords(String s) {
        s = s.trim();

        String[] words = s.split("\\s+");

        StringBuilder sb = new StringBuilder();

        for(int i = words.length -1; i >= 0; i--) {
            sb.append(words[i]);
            if (i != 0) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
//    nhom 3
    public static boolean isHappy(int n) {

        HashSet<Integer> seen = new HashSet<>();

        while (n != 1) {

            if (seen.contains(n)) {
                return false;
            }

            seen.add(n);
            n = sumOfSquares(n);
        }
        return true;
    }

    public static int sumOfSquares(int n) {
        int sum = 0;

        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n /= 10;
        }

        return sum;
    }

    public static void displayMmenu() {
        System.out.println("----User Interface----");
        System.out.println("1.Tìm cặp số có tổng bằng K");
        System.out.println("2.Dồn số 0 về cuối ");
        System.out.println("3.Kiểm tra chuỗi đối xứng  ");
        System.out.println("4. Đảo ngược từ trong câu  ");
        System.out.println("5.  Số hạnh phúc   ");
    }

    public static void main(String[] args) {
        int arr[] = {0,1,0,2,0,9,5,4,3,0,0,6,0};

        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            displayMmenu();
            System.out.print("Nhap lua chon (0-5) voi 0 de thoat truong trinh: ");

            try {
                choice = sc.nextInt();
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Vui long nhap so hop le!");
                sc.nextLine();
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhap 1 so: ");
                    int target = sc.nextInt();
                    sc.nextLine();
                    twoSum(arr,target);
                    break;
                case 2:
                    moveZero(arr);
                    printArr(arr);
                    break;
                case 3:
                    System.out.print("Nhap mot cau: ");
                    String s1 = sc.nextLine();
                    if (isPalin(s1)) {
                        System.out.println("Chuoi doi xung");
                    } else {
                        System.out.println("Chuoi khong doi xung");
                    }
                    break;
                case 4:
                    System.out.print("Nhap mot cau: ");
                    String s2 = sc.nextLine();
                    System.out.println(reverseWords(s2));
                    break;
                case 5:
                    System.out.print("Nhap mot so: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if (isHappy(n)) {
                        System.out.println(n + "la so hanh phuc");
                    } else {
                        System.out.println(n + "khong la so hanh phuc");
                    }
                    break;
                case 0:
                    System.out.println("Thoat truong chinh tahnh cong!");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 0);
    }
}
