/**
 * @description: TODO
 * @author: phibu
 * @version: 1.0
 * @created: Dec 26, 2025 10:09:47 AM
 */

package com.osahaneat.main;

import com.osahaneat.model.Category;
import com.osahaneat.controller.Management;
import com.osahaneat.model.*;

public class Main {
	public static void main(String[] args) {
		System.out.printf("\n----- Osahaneat Console -----\n");
		//test category
		Category cat = new Category("C001", CategoryName.MAI);
		Category cat1 = new Category("C001", CategoryName.DRI);
		Category cat2 = new Category("C001", CategoryName.APP);
//		System.out.printf("\nDanh Mục: \n");
//		System.out.println("-".repeat(90));
//		System.out.println(String.format("%-10s | %-25s", "MÃ", "TÊN DANH MỤC"));
//		System.out.println("-".repeat(90));
//		System.out.println(cat);
//		//test food
//		Food f = new Food("F001", "Gà rán KFC", 45000.0, "Giòn cay", cat);
//		System.out.printf("\nMón Ăn: \n");
//		System.out.println("-".repeat(90));
//		System.out.println(String.format("%-5s | %-20s | %12s | %-20s | %-5s", "MÃ", "TÊN MÓN", "GIÁ", "MÔ TẢ", "DANH MỤC"));
//		System.out.println("-".repeat(90));
//		System.out.println(f);
//		//test user
//		User user = new User("U001", "phibu", "password123", "Thanh Phi", UserRole.ADMIN, "bu@gmail.com", "0909123456");
//        System.out.println("\nNgười Dùng: ");
//        System.out.println("-".repeat(90));
//		System.out.println(String.format("%-5s | %-12s | %-10s | %-18s | %-10s | %-20s", "MÃ", "TÊN USER", "MẬT KHẨU", "HỌ TÊN", "VAI TRÒ", "EMAIL", "SĐT"));
//		System.out.println("-".repeat(90));
//        System.out.println(user);
		
        Management qlf = new Management();
        Food f1 = new Food("F001", "Gà rán KFC", 45000.0, "Giòn cay", cat);
        Food f2 = new Food("F002", "Pepsi", 15000.0, "Có đường", cat1);
        Food f3 = new Food("F003", "Gỏi tôm thịt", 99000.0, "Không", cat2);
        Food f4 = new Food("F004", "Pizza", 139000.0, "Hải sản", cat);
        Food f5 = new Food("F005", "Lẩu gà lá é", 250000.0, "Không cay", cat);
        qlf.addFood(f1);
        qlf.addFood(f2);
        qlf.addFood(f3);
        qlf.addFood(f4);
        qlf.addFood(f5);
        System.out.printf("\nCurrent food list: \n");
		System.out.println("-".repeat(90));
		System.out.println(String.format("%-5s | %-20s | %12s | %-20s | %-5s", "MÃ", "TÊN MÓN", "GIÁ", "MÔ TẢ", "DANH MỤC"));
		System.out.println("-".repeat(90));
        qlf.getList().forEach(f -> System.out.println(f));
        
        System.out.printf("\nUpdated: \n");
        Food u1 = qlf.updateFood("F004", "CocaCola", 15000.0, "Không calo", cat1);
        System.out.println(u1 != null ? u1 : "Không tìm thấy");
        System.out.printf("\nCurrent food list: \n");
		System.out.println("-".repeat(90));
		System.out.println(String.format("%-5s | %-20s | %12s | %-20s | %-5s", "MÃ", "TÊN MÓN", "GIÁ", "MÔ TẢ", "DANH MỤC"));
		System.out.println("-".repeat(90));
        qlf.getList().forEach(f -> System.out.println(f));
        
        System.out.printf("\nRemove: \n");
        if(qlf.removeFood("F001")) {
        	System.out.println("Đã xóa thành công !");
        } else {
        	System.out.println("Xóa không thành công. Do không tìm thấy !");
        }
        System.out.printf("\nCurrent food list: \n");
		System.out.println("-".repeat(90));
		System.out.println(String.format("%-5s | %-20s | %12s | %-20s | %-5s", "MÃ", "TÊN MÓN", "GIÁ", "MÔ TẢ", "DANH MỤC"));
		System.out.println("-".repeat(90));
        qlf.getList().forEach(f -> System.out.println(f));
	}
}

