package com.nyung.goalkeeper.controller;

import java.util.Scanner;

import com.nyung.goalkeeper.service.UserService;
import com.nyung.goalkeeper.view.UserView;

public class UserController {

	public static Scanner sc = new Scanner(System.in);
	static UserService userService = new UserService();

	public Integer execute() {
		Integer user_id = null;
		boolean isStop = false;
		
		while (!isStop) {
			UserView.menu();
			int job = sc.nextInt();

			switch (job) {
			case 1 -> {
				// 로그인
				System.out.print(" ID  ▶ ");
				String id = sc.next();
				System.out.print(" PW  ▶ ");
				String password = sc.next();
				
				user_id = userService.login(id, password);
				if (user_id == null) {
					System.out.println(" ❎잘못된 아이디 또는 비밀번호입니다.");
				}
				else {
					System.out.println(" ✅로그인에 성공하였습니다.");
					isStop = true;
				}
			}
			case 2 -> {
				// 회원가입
				System.out.print(" ID  ▶ ");
				String id = sc.next();
				System.out.print(" PW  ▶ ");
				String password = sc.next();
				System.out.print(" 이름 ▶ ");
				String name = sc.next();
				
				// ID 중복 체크
				int isExist = userService.checkId(id);
				if (isExist == 1) {
					System.out.println(" ❎이미 존재하는 ID입니다.");
				}
				else {
					// 회원가입
					int isOk = userService.signUp(id, password, name);
					if (isOk == 0) {
						System.out.println(" ❎회원가입에 실패하였습니다.");
					}
					else {
						System.out.println(" ✅회원가입에 성공하였습니다.");
					}
				}
				
			}
			case 3 -> {
				isStop = true;
			}
			default -> {
				System.out.println(" ❎잘못된 번호입니다. 다시 선택해주세요");
			}
			}
		}
		
		return user_id;
	}
}
