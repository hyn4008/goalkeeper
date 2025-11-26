package com.nyung.goalkeeper.controller;

import java.util.Scanner;

public class MainController {
	
	public static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		
		// 1. 시작 화면 : 로그인, 회원가입, 프로그램 종료
		UserController userController = new UserController();
		Integer user_id = userController.execute();  // 로그인 여부
		
		// 2. 메인 화면 : 지출 관리, 목표 관리
		if (user_id != null) {
			boolean isStop = false;

			ExpenseController expenseController = new ExpenseController(user_id);
			GoalController goalController = new GoalController(user_id);

			while(!isStop) {
				System.out.println("----------------------------------------------");
				System.out.println("  GoalKeeper와 함께 자산을 관리해요 ✧⁺⸜₍ᐢ.𓂂.ᐢ₎⸝⁺✧ ");
				System.out.println("----------------------------------------------");
			    System.out.println(" 1. 지출 관리");
			    System.out.println(" 2. 목표 관리");
			    System.out.println(" 3. 프로그램 종료");
			    System.out.print(" 선택 ▶ ");
			    int menu = sc.nextInt();

			    switch(menu) {
			        case 1 -> expenseController.execute();
			        case 2 -> goalController.execute();
			        case 3 -> isStop = true;
			        default -> System.out.println(" ❎잘못된 번호입니다. 다시 선택해주세요");
			    }
			}
			System.out.println(" ✅프로그램을 종료합니다.");
		}
	}
}
