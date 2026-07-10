import java.util.Scanner;

public class DeleteElement {
    public static void main(String[] args) {

        int[] array = {10, 4, 6, 7, 8, 6, 0, 0};

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập phần tử cần xóa: ");
        int x = sc.nextInt();

        int indexDel = -1;

        // Tìm vị trí phần tử cần xóa
        for (int i = 0; i < array.length; i++) {
            if (array[i] == x) {
                indexDel = i;
                break;
            }
        }

        // Nếu không tìm thấy
        if (indexDel == -1) {
            System.out.println("Không tìm thấy phần tử " + x);
        } else {

            // Dịch các phần tử sang trái
            for (int i = indexDel; i < array.length - 1; i++) {
                array[i] = array[i + 1];
            }

            // Gán phần tử cuối cùng bằng 0
            array[array.length - 1] = 0;

            System.out.println("Mảng sau khi xóa:");

            for (int i = 0; i < array.length; i++) {
                System.out.print(array[i] + " ");
            }
        }
    }
}