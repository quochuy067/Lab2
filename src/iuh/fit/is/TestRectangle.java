/**
 * @description: This class represents a Rectangle with length and width.
 * @author: Pham Nguyen Quoc Huy
 * @version: 1.0
 * @created: 4-Sep-2025 10:00:00 PM 
 */
package iuh.fit.is;
/**
 * 
 */

import java.util.Scanner;

public class TestRectangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        double length = scanner.nextDouble();
        System.out.print("Nhập chiều rộng: ");
        double width = scanner.nextDouble();
        Rectangle rect = new Rectangle(length, width);
        System.out.println("Thông tin: " + rect.toString());
        System.out.println("Chu vi = " + rect.getPerimeter());
        System.out.println("Diện tích = " + rect.getArea());
        scanner.close();
    }
}

